# class in lisp

## EnvをLispオブジェクト(Expr)とする
EnvがExprを実装することで、EnvはLispオブジェクトとして
処理することが可能となる。
Envはそのオブジェクト固有のメソッドおよびインスタンス変数を
保持することができる。
```
public class Env implements Expr
```
Envクラスはevalメソッドを実装する必要があるが、これは以下のように定義する。
```
@Override
public Expr eval(Env env) {
    return this;
}
```

## メソッド呼び出し
メソッド呼び出しは以下のように記述する。
```
(ENV METHOD ARG...)
```
1. ENVの環境においてMETHODを取り出す。
1. METHODにARG...を適用する。
これはConsクラスのevalメソッドとして実装する。
```
@Override
public Expr eval(Env env) {
    Expr head = car.eval(env);
    if (head instanceof Env obj)            // (Object Variable) or (Object Method Arg...)
        return cdr.eval(obj);
    else if (head instanceof Applicable app)    // (Applicable Arg...)
        return app.apply(cdr, env);
    else
        throw new DecLispException("cannot apply '%s' to '%s'", head, cdr);
}
```

## インスタンス変数の参照
インスタンス変数は以下のように参照する。
```
(ENV . VARIABLE)
```
点対を使うのは、上記の式のcdrがENVの環境で評価されるようにするためである。

## クラス定義
クラス定義はメソッド定義やインスタンス変数定義を含むEnvを返すメソッドの定義によって行う。
```
ENV.define(sym("class"), (Applicable) (args, e) -> 
        new Clazz(args, e)
    , VT.special, "", "新しいenvを返す。");
```
Clazzは以下のように定義する。
```
public record Clazz(Expr body, Env env) implements Applicable {

    @Override
    public Expr apply(Expr args, Env env) {
        Env newEnv = new Env(env);
        progn(body, newEnv);
        return newEnv;
    }

    @Override
    public final String toString() {
        return cons(sym("class"), body).toString();
    }
}
```
これにより、オブジェクトは以下のように定義することができる。
```
(define bank-account (class
    (define balance 0)
    (define deposit (lambda (n) (set balance (+ balance n))))  ))
(bank-account . balance)    # 残高表示
(bank-account deposit 100)  # 100円預け入れ
```
depositメソッドの定義は以下のように記述することもできる。
```
    (define (deposit n) (set balance (+ balance n)))
```


## method式の導入