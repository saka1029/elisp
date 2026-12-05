package saka1029.elisp;

import static saka1029.elisp.Common.*;

public record Constructor(Expr parms, Expr body, Env env) implements Procedure {

    @Override
    public Expr apply(Expr evaled) {
        Env newEnv = new Env(env);
        parms.pairlis(evaled, newEnv);
        progn(body, newEnv);
        return newEnv;
    }

    @Override
    public final String toString() {
        return cons(sym("constructor"), cons(parms, body)).toString();
    }

}
