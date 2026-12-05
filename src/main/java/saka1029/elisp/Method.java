package saka1029.elisp;

import static saka1029.elisp.Common.*;

public record Method( Expr parms, Expr body) implements Applicable {

    @Override
    public Expr apply(Expr args, Env env) {
        Env newEnv = new Env(env);
        parms.pairlis(args.evlis(env), newEnv);
        return progn(body, newEnv);
    }

    @Override
    public final String toString() {
        return cons(sym("method"), cons(parms, body)).toString();
    }

}
