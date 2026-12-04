package saka1029.elisp;

public interface Applicable extends Expr {

    Expr apply(Expr args, Env env);

}
