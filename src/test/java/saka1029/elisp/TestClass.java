package saka1029.elisp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static saka1029.elisp.Common.*;
import static saka1029.elisp.DecLisp.*;

public class TestClass {

    @Test
    public void testToString() {
        Env env = defaultEnv();
        assertEquals("(method (x) (+ x 1))", eval(env, "(method (x) (+ x 1))").toString());
    }

    @Test
    public void testClass() {
        Env env = defaultEnv();
        env.define(sym("obj"), eval(env, "(class (define v 3) (define add (method (x) (+ x v))))"));
        assertEquals("{add=(method (x) (+ x v)), v=3}", env.get(sym("obj")).toString());
        assertEquals(dec(3), eval(env, "(obj . v)"));
        assertEquals(dec(5), eval(env, "(obj add 2)"));
    }

    @Test
    public void testClass2() {
        Env env = defaultEnv();
        eval(env, """
            (define my-account (class
                (define balance 0)
                (define deposit (method (a) (set balance (+ balance a))))))""");
        // eval(env, "(define my-account (bank-account)");
        assertEquals(dec(0), eval(env, "(my-account . balance)"));
        assertEquals(dec(10), eval(env, "(my-account deposit 10)"));
        assertEquals(dec(10), eval(env, "(my-account . balance)"));
    }

    @Test 
    public void testEval() {
        Env env = defaultEnv();
        Env obj = new Env(env);
        obj.define(sym("five"), eval(env, "(method () 5)"));            // インスタンスメソッド定義
        obj.define(sym("seven"), eval(env, "7"));                       // インスタンス変数定義
        obj.define(sym("add"), eval(env, "(method (x) (+ x seven))"));  // インスタンス変数参照
        env.define(sym("object"), obj);
        assertEquals(dec(5), eval(env, "(object five)"));
        assertEquals(dec(7), eval(env, "(object . seven)"));
        assertEquals(dec(10), eval(env, "(object add 3)"));
        assertEquals(dec(10), eval(env, "(object + seven 3)"));         // 大域関数参照
        assertEquals(dec(70), eval(env, "(object set seven 70)"));
    }

}
