package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class uu3 extends tx7 {
    public static final ng2 d = new ng2(1);
    public final rt6 b = new rt6(0);
    public boolean c = false;

    public final void b() {
        rt6 rt6Var = this.b;
        int iD = rt6Var.d();
        for (int i = 0; i < iD; i++) {
            tu3 tu3Var = (tu3) rt6Var.e(i);
            q98 q98Var = tu3Var.l;
            q98Var.a();
            q98Var.c = true;
            b40 b40Var = tu3Var.n;
            if (b40Var != null) {
                tu3Var.h(b40Var);
            }
            tu3 tu3Var2 = q98Var.a;
            if (tu3Var2 == null) {
                a66.m("No listener register");
                return;
            }
            if (tu3Var2 != tu3Var) {
                p70.s("Attempting to unregister the wrong listener");
                return;
            }
            q98Var.a = null;
            if (b40Var != null) {
                boolean z = b40Var.y;
            }
            q98Var.d = true;
            q98Var.b = false;
            q98Var.c = false;
            q98Var.e = false;
        }
        int i2 = rt6Var.A;
        Object[] objArr = rt6Var.z;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        rt6Var.A = 0;
        rt6Var.x = false;
    }
}
