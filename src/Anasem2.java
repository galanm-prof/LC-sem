import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Anasem2 extends AnasintBaseVisitor<Void> {

    private final SemanticErrorReporter reporter;

    // Decision 1: context_memory — contextId -> (varName -> initLine)
    private final Map<Integer, Map<String, Integer>> context_memory = new HashMap<>();

    // Track which contexts exist (for quick membership checks)
    private final Set<Integer> declaredContexts = new HashSet<>();

    // Active context while visiting assignments
    private Integer currentContext = null;

    // Decision 2: default_context
    private Integer default_context = null;

    public Anasem2(SemanticErrorReporter reporter) {
        this.reporter = reporter;
    }

    // program: contexts default expressions EOF;
    @Override
    public Void visitProgram(Anasint.ProgramContext ctx) {
        visit(ctx.contexts());   // collect contexts + variables first
        visit(ctx.default_());   // record/validate default context
        visit(ctx.expressions()); // then validate usages
        return null;
    }

    // context: CONTEXT NUMBER assignments;
    @Override
    public Void visitContext(Anasint.ContextContext ctx) {
        int ctxId = Integer.parseInt(ctx.NUMBER().getText());
        declaredContexts.add(ctxId);
        context_memory.computeIfAbsent(ctxId, k -> new HashMap<>());

        Integer prev = currentContext;
        currentContext = ctxId;
        visit(ctx.assignments());
        currentContext = prev;

        return null;
    }

    // assignment: VARIABLE ASSIGN NUMBER SEMICOLON;
    @Override
    public Void visitAssignment(Anasint.AssignmentContext ctx) {
        if (currentContext == null) return null; // grammar ensures this is inside a context
        String var = ctx.VARIABLE().getText();
        int line = ctx.getStart().getLine();

        Map<String, Integer> vars = context_memory.get(currentContext);
        if (vars.containsKey(var)) {
            // (3.1) Reinitialized variable in a context
            reporter.report(String.format("Error: variable %s reinitialized in context %d", var, currentContext));
        } else {
            vars.put(var, line);
        }
        return null;
    }

    // default: DEFAULT NUMBER;
    @Override
    public Void visitDefault(Anasint.DefaultContext ctx) {
        int defId = Integer.parseInt(ctx.NUMBER().getText());
        default_context = defId;

        // (3.2) Non-existent default context
        if (!declaredContexts.contains(defId)) {
            reporter.report(String.format("Error: default context %d does not exist", defId));
        }
        return null;
    }

    // expression2: VARIABLE OPENBRACKET NUMBER CLOSEDBRACKET #VarCtxt
    @Override
    public Void visitVarCtxt(Anasint.VarCtxtContext ctx) {
        String varName = ctx.VARIABLE().getText();
        int refCtxId = Integer.parseInt(ctx.NUMBER().getText());
        int line = ctx.getStart().getLine();

        // (3.3) Referenced context must exist
        if (!declaredContexts.contains(refCtxId)) {
            reporter.report(String.format(
                    "Error: context %d does not exist for variable %s on line %d",
                    refCtxId, varName, line
            ));
            return null; // avoid cascading "uninitialized" when the context itself is invalid
        }

        // (3.4) Variable must be initialized in that context
        Map<String, Integer> vars = context_memory.get(refCtxId);
        if (vars == null || !vars.containsKey(varName)) {
            reporter.report(String.format(
                    "Error: variable %s{%d} not initialized on line %d",
                    varName, refCtxId, line
            ));
        }
        return null;
    }

    // expression2: VARIABLE #Var (default context)
    @Override
    public Void visitVar(Anasint.VarContext ctx) {
        String varName = ctx.VARIABLE().getText();
        int line = ctx.getStart().getLine();

        // If default context is invalid, we've already reported it; skip to avoid noisy cascades.
        if (default_context == null || !declaredContexts.contains(default_context)) {
            return null;
        }

        Map<String, Integer> vars = context_memory.get(default_context);
        if (vars == null || !vars.containsKey(varName)) {
            reporter.report(String.format("Error: variable %s not initialized on line %d", varName, line));
        }
        return null;
    }

    // Pass-throughs
    @Override public Void visitNum(Anasint.NumContext ctx) { return null; }
    @Override public Void visitParExp(Anasint.ParExpContext ctx) { return super.visitParExp(ctx); }
}