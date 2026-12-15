package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ui3 extends rj3 implements si3 {
    public final Lazy M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(hi3 hi3Var, String str, String str2, Object obj) {
        super(hi3Var, str, str2, obj);
        str.getClass();
        str2.getClass();
        this.M = ej2.A(fq3.y, new o4(23, this));
    }

    @Override // defpackage.si3
    public final ti3 c() {
        return (ti3) this.M.getValue();
    }

    public final ck3 c() {
        return (ti3) this.M.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(hi3 hi3Var, rd5 rd5Var) {
        super(hi3Var, rd5Var);
        rd5Var.getClass();
        this.M = ej2.A(fq3.y, new o4(23, this));
    }
}
