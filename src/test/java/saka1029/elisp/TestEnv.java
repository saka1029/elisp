package saka1029.elisp;

import static org.junit.Assert.*;
import static saka1029.elisp.Common.*;
import static saka1029.elisp.DecLisp.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

public class TestEnv {

    @Test 
    public void testEnv() {
        Env env = new Env();
        env.define(sym("A"), dec(3));
        assertEquals(dec(3), env.get(sym("A")));
        env.set(sym("A"), dec(7));
        assertEquals(dec(7), env.get(sym("A")));
        assertEquals("{}", new Env(env).toString());
        try {
            assertEquals(dec(3), env.get(sym("F")));
            fail();
        } catch (DecLispException x) {
        }
        try {
            env.set(sym("F"), dec(999));
            fail();
        } catch (DecLispException x) {
        }
    }

    @Test 
    public void testSortedHelp() {
        Env env = new Env();
        env.define(sym("b"), Nil.NIL, VT.procedure, "args", "text");
        env = new Env(env);
        env.define(sym("z"), Nil.NIL, VT.procedure, "args", "text");
        env.define(sym("a"), Nil.NIL, VT.procedure, "args", "text");
        assertEquals(List.of(
            new Help(VT.procedure, sym("a"), "args", "text"),
            new Help(VT.procedure, sym("b"), "args", "text"),
            new Help(VT.procedure, sym("z"), "args", "text")),
            env.sortedHelp());
    }

    @Test 
    public void testPrint() {
        Env env = new Env();
        List<String> out = new ArrayList<>();
        env.out(out::add);
        env.print("output");
        env.println("output");
        assertEquals(List.of("output", "output" + System.lineSeparator()), out);
    }

    @Test 
    public void testEval() {
        Env env = defaultEnv();
        Env obj = new Env(env);
        obj.define(sym("five"), eval(env, "(lambda () 5)"));
        obj.define(sym("seven"), eval(env, "7"));
        obj.define(sym("add"), eval(env, "(lambda (x) (+ x sevel))"));
        env.define(sym("object"), obj);
        assertEquals(dec(5), eval(env, "(object five)"));
        assertEquals(dec(7), eval(env, "(object . seven)"));
        // assertEquals(dec(10), eval(env, "(object add 3)"));
    }
}
