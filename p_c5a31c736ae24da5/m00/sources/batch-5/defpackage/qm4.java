package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qm4 extends wq0 {
    public static final String c = fa2.r("NetworkMeteredCtrlr");
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm4(lr0 lr0Var) {
        super(lr0Var);
        lr0Var.getClass();
        this.b = 7;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b(y58 y58Var) {
        return y58Var.j.a == 5;
    }

    public final boolean c(Object obj) {
        on4 on4Var = (on4) obj;
        on4Var.getClass();
        boolean z = on4Var.a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z && on4Var.c) ? false : true;
        }
        fa2.m().a(c, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !z;
    }
}
