package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class rj3 extends dk3 implements oj3 {
    public final Lazy K;
    public final Lazy L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(hi3 hi3Var, String str, String str2, Object obj) {
        super(hi3Var, str, str2, null, obj);
        str.getClass();
        str2.getClass();
        pj3 pj3Var = new pj3(this, 0);
        fq3 fq3Var = fq3.y;
        this.K = ej2.A(fq3Var, pj3Var);
        this.L = ej2.A(fq3Var, new pj3(this, 1));
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final qj3 m22b() {
        return (qj3) this.K.getValue();
    }

    public final Object get(Object obj) {
        return ((qj3) this.K.getValue()).call(new Object[]{obj});
    }

    public final Object invoke(Object obj) {
        return get(obj);
    }

    public final ak3 y() {
        return (qj3) this.K.getValue();
    }

    public final ak3 b() {
        return (qj3) this.K.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(hi3 hi3Var, rd5 rd5Var) {
        super(hi3Var, rd5Var);
        rd5Var.getClass();
        pj3 pj3Var = new pj3(this, 0);
        fq3 fq3Var = fq3.y;
        this.K = ej2.A(fq3Var, pj3Var);
        this.L = ej2.A(fq3Var, new pj3(this, 1));
    }
}
