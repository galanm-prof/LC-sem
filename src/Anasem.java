import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// Visitor return type is Void because we only collect diagnostics as side effects.
public class Anasem extends AnasintBaseVisitor<Void> {

    private final SemanticErrorReporter reporter;

    // Context id -> (varName -> initLine)
    private final Map<Integer, Map<String, Integer>> contextInits = new HashMap<>();

    // Set of all declared contexts (by id)
    private final Set<Integer> declaredContexts = new HashSet<>();

    // Tracks which context we're currently reading assignments for.
    private Integer currentContext = null;

    // Default context id (from `DEFAULT <NUMBER>`)
    private Integer defaultContextId = null;

    public Anasem(SemanticErrorReporter reporter) {
        this.reporter = reporter;
    }

    // program: contexts default expressions EOF;
    @Override
    public Void visitProgram(Anasint.ProgramContext ctx) {
        // Visit contexts first (collect variables and the set of declared contexts)
        visit(ctx.contexts());

        // Visit default (check its existence right away)
        visit(ctx.default_());

        // Then walk expressions to perform usage checks
        visit(ctx.expressions());

        return null;
    }

    // contexts: (context)+;
    @Override
    public Void visitContexts(Anasint.ContextsContext ctx) {
        return super.visitContexts(ctx); // delegates to visitContext(...) repeatedly
    }

    // context: CONTEXT NUMBER assignments;
    @Override
    public Void visitContext(Anasint.ContextContext ctx) {
        int ctxId = Integer.parseInt(ctx.NUMBER().getText());
        declaredContexts.add(ctxId);

        // Prepare storage for this context
        contextInits.computeIfAbsent(ctxId, k -> new HashMap<>());

        // Assignments inside this context
        Integer prev = currentContext;
        currentContext = ctxId;
        visit(ctx.assignments());
        currentContext = prev;

        return null;
    }

    // assignments: (assignment)+;
    @Override
    public Void visitAssignments(Anasint.AssignmentsContext ctx) {
        return super.visitAssignments(ctx);
    }

    // assignment: VARIABLE ASSIGN NUMBER SEMICOLON;
    @Override
    public Void visitAssignment(Anasint.AssignmentContext ctx) {
        if (currentContext == null) {
            // Should never happen with the given grammar, but guard anyway.
            return null;
        }

        String var = ctx.VARIABLE().getText();
        int line = ctx.getStart().getLine();

        Map<String, Integer> vars = contextInits.get(currentContext);
        if (vars.containsKey(var)) {
            // Rule (1): re-initialization within the same context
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
        defaultContextId = defId;

        // Rule (2): default must reference an existing context
        if (!declaredContexts.contains(defId)) {
            reporter.report(String.format("Error: default context %d does not exist", defId));
        }
        return null;
    }

    // expressions: EXPRESSIONS (expression SEMICOLON)*;
    @Override
    public Void visitExpressions(Anasint.ExpressionsContext ctx) {
        return super.visitExpressions(ctx);
    }

    // --- Expression leaves (labeled alternatives in expression2) ---

    // expression2: VARIABLE OPENBRACKET NUMBER CLOSEDBRACKET #VarCtxt
    @Override
    public Void visitVarCtxt(Anasint.VarCtxtContext ctx) {
        String varName = ctx.VARIABLE().getText();
        int refCtxId = Integer.parseInt(ctx.NUMBER().getText());
        int line = ctx.getStart().getLine();

        // Rule (3): referencing a non-existent context
        if (!declaredContexts.contains(refCtxId)) {
            reporter.report(String.format("Error: context %d does not exist for variable %s on line %d",
                    refCtxId, varName, line));
            return null; // don't cascade to "uninitialized" when the context itself is invalid
        }

        // Rule (4): variable must be initialized in the referenced context
        Map<String, Integer> vars = contextInits.get(refCtxId);
        if (vars == null || !vars.containsKey(varName)) {
            reporter.report(String.format("Error: variable %s{%d} not initialized on line %d",
                    varName, refCtxId, line));
        }

        return null;
    }

    // expression2: VARIABLE #Var
    @Override
    public Void visitVar(Anasint.VarContext ctx) {
        String varName = ctx.VARIABLE().getText();
        int line = ctx.getStart().getLine();

        // If default context is invalid or missing, we've already reported that error.
        // To avoid duplicate/noisy diagnostics, skip further checks when default is bad.
        if (defaultContextId == null || !declaredContexts.contains(defaultContextId)) {
            return null;
        }

        // Rule (4) for default context
        Map<String, Integer> vars = contextInits.get(defaultContextId);
        if (vars == null || !vars.containsKey(varName)) {
            reporter.report(String.format("Error: variable %s not initialized on line %d", varName, line));
        }
        return null;
    }

    // Passthroughs for numbers and parenthesized expressions
    @Override
    public Void visitNum(Anasint.NumContext ctx) {
        return null;
    }

    @Override
    public Void visitParExp(Anasint.ParExpContext ctx) {
        return super.visitParExp(ctx);
    }
}