package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m32 implements w02 {
    public final int a() {
        return 3;
    }

    public final int b(db0 db0Var, db0 db0Var2, if4 if4Var) {
        db0Var.getClass();
        db0Var2.getClass();
        if (!(db0Var2 instanceof rd5) || !(db0Var instanceof rd5)) {
            return 3;
        }
        rd5 rd5Var = (rd5) db0Var2;
        rd5 rd5Var2 = (rd5) db0Var;
        if (!t73.d(rd5Var.getName(), rd5Var2.getName())) {
            return 3;
        }
        if (j93.A(rd5Var) && j93.A(rd5Var2)) {
            return 1;
        }
        return (j93.A(rd5Var) || j93.A(rd5Var2)) ? 2 : 3;
    }
}
