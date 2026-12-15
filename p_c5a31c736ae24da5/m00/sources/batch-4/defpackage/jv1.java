package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jv1 {
    public final iv1 a;
    public final ek8 b;
    public final pj2 c;

    public jv1(iv1 iv1Var, ek8 ek8Var, pj2 pj2Var) {
        this.a = iv1Var;
        this.b = ek8Var;
        this.c = pj2Var;
    }

    public final void a(iv1 iv1Var, String str) {
        boolean zEquals;
        str.getClass();
        if (iv1Var == this.a) {
            ek8 ek8Var = this.b;
            if (ek8Var instanceof gv1) {
                zEquals = true;
            } else {
                if (!(ek8Var instanceof hv1)) {
                    c82.b();
                    return;
                }
                zEquals = ((hv1) ek8Var).H.equals(str);
            }
            if (zEquals) {
                this.c.invoke();
            }
        }
    }
}
