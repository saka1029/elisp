package saka1029.elisp;

import static org.junit.Assert.*;
import static saka1029.elisp.Common.*;
import static saka1029.elisp.DecLisp.*;

import java.util.NoSuchElementException;

import org.junit.Test;

public class TestCons {

    @Test
    public void testCons() {
        assertEquals("(1)", cons(dec(1), Nil.NIL).toString());
        assertEquals("(1 2)", cons(dec(1), cons(dec(2), Nil.NIL)).toString());
        assertEquals("(1 . 2)", cons(dec(1), dec(2)).toString());
        var iter = read("(1 2)").iterator();
        assertTrue(iter.hasNext()); assertEquals(dec(1), iter.next());
        assertTrue(iter.hasNext()); assertEquals(dec(2), iter.next());
        assertFalse(iter.hasNext());
        try {
            iter.next();
            fail();
        } catch (NoSuchElementException x) {
            assertEquals(null, x.getMessage());
        }
    }

    @Test 
    public void testEval() {
        Env env = defaultEnv();
        env.define(sym("a"), Nil.NIL);
        try {
            eval(env, "(car (a 1))");
            fail();
        } catch (DecLispException x) {
            assertEquals("cannot apply '()' to '(1)'", x.getMessage());
        }
    }

    @Test 
    public void testEvalEnv() {
        Env env = defaultEnv();
        Env obj = new Env(env);
        obj.define(sym("five"), list(sym("lambda"), list(), dec(5)).eval(env));
        obj.define(sym("seven"), dec(7).eval(env));
        assertEquals(dec(5), list(obj, sym("five")).eval(env));
        assertEquals(dec(7), cons(obj, sym("seven")).eval(env));
    }

}
