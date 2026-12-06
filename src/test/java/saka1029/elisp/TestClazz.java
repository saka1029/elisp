package saka1029.elisp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static saka1029.elisp.Common.*;
import static saka1029.elisp.DecLisp.*;

public class TestClazz {

    @Test
    public void testClazz() {
        Env env = defaultEnv();
        env.define(sym("my-class"), eval(env, """
            (class ()
                (define v 3)
                (define add (lambda (x) (+ x v))))"""));
        env.define(sym("my-object"), eval(env, "(my-class ())"));
        assertEquals("{add=(closure (x) (+ x v)), v=3}", env.get(sym("my-object")).toString());
        assertEquals(dec(3), eval(env, "(my-object . v)"));
        assertEquals(dec(5), eval(env, "(my-object add 2)"));
    }

    @Test
    public void testClazz2() {
        Env env = defaultEnv();
        eval(env, """
            (define Bank-account (class (input)
                (define balance 0)
                (define deposit (lambda (a) (set balance (+ balance a))))))""");
        eval(env, "(define my-account (Bank-account 8))");
        assertEquals("(class (define balance 0) (define deposit (lambda (a) (set balance (+ balance a)))))",
            env.get(sym("Bank-account")).toString());
        assertEquals("{input=8, balance=0, deposit=(closure (a) (set balance (+ balance a)))}",
             env.get(sym("my-account")).toString());
        assertEquals(dec(0), eval(env, "(my-account . balance)"));
        assertEquals(dec(10), eval(env, "(my-account deposit 10)"));
        assertEquals(dec(10), eval(env, "(my-account . balance)"));
        assertEquals(dec(20), eval(env, "(my-account deposit 10)"));
        assertEquals(dec(20), eval(env, "(my-account . balance)"));
        assertEquals(dec(8), eval(env, "(my-account . input)"));
        assertEquals(dec(160), eval(env, "(* (my-account . input) (my-account . balance))"));
    }
}
