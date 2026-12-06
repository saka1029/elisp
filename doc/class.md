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
ENV.define(sym("clazz"), (Applicable) (args, e) -> 
        new Clazz(car(args), cdr(args), e)
    , VT.special, "", "クラスオブジェクトをを返す。");
```
Clazzは以下のように定義する。
```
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
```
これにより、オブジェクトは以下のように定義することができる。
```
(define Bank-account (class (name balance)
    (define deposit (lambda (n) (set balance (+ balance n))))  ))
(define my-account (Bank-account 0))
(my-account . balance)    # 残高表示
(my-account deposit 100)  # 100円預け入れ
```
`class`の後の`(name balance)`はインスタンス生成時に外部から初期化できるインスタンス名を表している。
`(Bank-account 'sakamoto 0)`はインスタンス変数`balance`をゼロに初期化する。
インスタンス変数を定義する。
`deposit`メソッドは以下のように定義することもできる。
```
    (define (deposit n) (set balance (+ balance n)))
```