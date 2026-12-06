package saka1029.elisp;

import static saka1029.elisp.Common.*;

public record Clazz(Expr parms, Expr body, Env env) implements Applicable {

    @Override
    public Expr apply(Expr args, Env env) {
        Env newEnv = new Env(env);
        parms.pairlis(args.evlis(env), newEnv);
        progn(body, newEnv);
        return newEnv;
    }

    @Override
    public final String toString() {
        return cons(sym("class"), body).toString();
    }
}