package defpackage;

import android.animation.FloatEvaluator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v02 extends FloatEvaluator {
    public final i1 a;
    public final kj6 b;
    public Number c;
    public Number d;

    public v02(i1 i1Var, kj6 kj6Var) {
        this.a = i1Var;
        this.b = kj6Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f, Number number, Number number2) {
        if (this.c == null) {
            this.c = (Number) this.a.invoke(number);
        }
        Number number3 = this.c;
        if (this.d == null) {
            this.b.invoke(number2);
            this.d = Float.valueOf(0.0f);
        }
        Number number4 = this.d;
        if (number3 == null || number4 == null) {
            return null;
        }
        return super.evaluate(f, number3, number4);
    }
}
