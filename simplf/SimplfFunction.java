package simplf;
 
import java.util.List;
import java.util.ArrayList;

class SimplfFunction implements SimplfCallable {

    private final Stmt.Function declaration;
    private Environment closure;

    SimplfFunction(Stmt.Function declaration, Environment closure) {
        this.declaration = declaration;
        this.closure = closure;
    }

    public void setClosure(Environment environment) {
        this.closure = environment;
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> args) {
        // Create a new environment for the function call with the closure as enclosing
        Environment env = new Environment(closure);

        List<Token> params = declaration.params;
        for (int i = 0; i < params.size(); i++) {
            Token p = params.get(i);
            Object val = null;
            if (i < args.size())
                val = args.get(i);
            env.define(p, p.lexeme, val);
        }

        // Execute function body in the new environment. The executeBlock helper returns
        // the value of the last expression-statement if any, otherwise null.
        return interpreter.executeBlock(declaration.body, env);
    }

    @Override
    public String toString() {
        return "<fn " + (declaration.name == null ? "?" : declaration.name.lexeme) + ">";
    }

}