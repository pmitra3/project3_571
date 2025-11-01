package simplf; 

class Environment {
    private final Environment enclosing;
    private AssocList values = null;
    Environment() {
        this.enclosing = null;
    }

    Environment(Environment enclosing) {
        this.enclosing = enclosing;
    }

    void define(Token varToken, String name, Object value) {
        // Prepend new binding
        values = new AssocList(name, value, values);
    }

    void assign(Token name, Object value) {
        AssocList cur = values;
        while (cur != null) {
            if (cur.name.equals(name.lexeme)) {
                cur.value = value;
                return;
            }
            cur = cur.next;
        }
        if (enclosing != null) {
            enclosing.assign(name, value);
            return;
        }
        throw new RuntimeError(name, "Undefined variable '" + name.lexeme + "'.");
    }

    Object get(Token name) {
        AssocList cur = values;
        while (cur != null) {
            if (cur.name.equals(name.lexeme)) {
                return cur.value;
            }
            cur = cur.next;
        }
        if (enclosing != null) {
            return enclosing.get(name);
        }
        throw new RuntimeError(name, "Undefined variable '" + name.lexeme + "'.");
    }
}

