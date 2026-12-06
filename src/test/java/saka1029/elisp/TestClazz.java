package saka1029.elisp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static saka1029.elisp.Common.*;
import static saka1029.elisp.DecLisp.*;

public class TestClazz {

    // @Test
    // public void testClazz() {
    //     Env env = defaultEnv();
    //     env.define(sym("class"), eval(env, """
    //         (class
    //             (define v 3)
    //             (define add (lambda (x) (+ x v))))"""));
    //     env.define(sym("object"), eval(env, "(class)"));
    //     assertEquals("{add=(closure (x) (+ x v)), v=3}", env.get(sym("object")).toString());
    //     assertEquals(dec(3), eval(env, "(object . v)"));
    //     assertEquals(dec(5), eval(env, "(object add 2)"));
    // }

    @Test
    public void testClazz2() {
        Env env = defaultEnv();
        eval(env, """
            (define Bank-account (class
                (define balance 0)
                (define deposit (lambda (a) (set balance (+ balance a))))))""");
        eval(env, "(define my-account (Bank-account))");
        System.out.println("my-account=" + env.get(sym("my-account")));
        assertEquals(dec(0), eval(env, "(my-account . balance)"));
        assertEquals(dec(10), eval(env, "(my-account deposit 10)"));
        assertEquals(dec(10), eval(env, "(my-account . balance)"));
        assertEquals(dec(20), eval(env, "(my-account deposit 10)"));
        assertEquals(dec(20), eval(env, "(my-account . balance)"));
    }

    // @Test 
    // public void testEval() {
    //     Env env = defaultEnv();
    //     Env obj = new Env(env);
    //     obj.define(sym("five"), eval(env, "(lambda () 5)"));            // インスタンスメソッド定義
    //     obj.define(sym("seven"), eval(env, "7"));                       // インスタンス変数定義
    //     obj.define(sym("add"), eval(env, "(lambda (x) (+ x seven))"));  // インスタンス変数参照
    //     env.define(sym("object"), obj);
    //     assertEquals(dec(5), eval(env, "(object five)"));
    //     assertEquals(dec(7), eval(env, "(object . seven)"));
    //     assertEquals(dec(10), eval(env, "(object add 3)"));
    //     assertEquals(dec(10), eval(env, "(object + seven 3)"));         // 大域関数参照
    //     assertEquals(dec(70), eval(env, "(object set seven 70)"));
    // }

}
