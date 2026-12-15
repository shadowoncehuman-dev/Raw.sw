package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class nj3 extends dk3 implements kj3 {
    public final Lazy K;
    public final Lazy L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj3(hi3 hi3Var, String str, String str2, Object obj) {
        super(hi3Var, str, str2, null, obj);
        str.getClass();
        str2.getClass();
        lj3 lj3Var = new lj3(this, 0);
        fq3 fq3Var = fq3.y;
        this.K = ej2.A(fq3Var, lj3Var);
        this.L = ej2.A(fq3Var, new lj3(this, 1));
    }

    @Override // defpackage.kj3
    public final mj3 b() {
        return (mj3) this.K.getValue();
    }

    public final Object invoke() {
        return ((mj3) this.K.getValue()).call(new Object[0]);
    }

    public final ak3 y() {
        return (mj3) this.K.getValue();
    }

    public final ak3 b() {
        return (mj3) this.K.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj3(hi3 hi3Var, rd5 rd5Var) {
        super(hi3Var, rd5Var);
        rd5Var.getClass();
        lj3 lj3Var = new lj3(this, 0);
        fq3 fq3Var = fq3.y;
        this.K = ej2.A(fq3Var, lj3Var);
        this.L = ej2.A(fq3Var, new lj3(this, 1));
    }
}
