package saka1029.elisp;

import static saka1029.elisp.Common.*;

public record Clazz(Expr body, Env env) implements Applicable {

    @Override
    public Expr apply(Expr args, Env env) {
        Env newEnv = new Env(env);
        progn(body, newEnv);
        return newEnv;
    }

    // @Override
    // public Expr apply(Expr evaled) {
    //     Env newEnv = new Env(env);
    //     parms.pairlis(evaled, newEnv);
    //     progn(body, newEnv);
    //     return newEnv;
    // }

    @Override
    public final String toString() {
        return cons(sym("class"), body).toString();
    }
}