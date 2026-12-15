package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qd3 implements ek3 {
    public static final qd3 a = new qd3();
    public static final rj6 b = l70.a("kotlinx.serialization.json.JsonElement", b85.r, new pj6[0], new w53(6));

    public final void a(sr1 sr1Var, Object obj) {
        md3 md3Var = (md3) obj;
        md3Var.getClass();
        f66.b(sr1Var);
        if (md3Var instanceof me3) {
            sr1Var.f(qe3.a, md3Var);
            return;
        }
        if (md3Var instanceof ge3) {
            sr1Var.f(je3.a, md3Var);
        } else if (md3Var instanceof vc3) {
            sr1Var.f(yc3.a, md3Var);
        } else {
            c82.b();
        }
    }

    public final Object c(d61 d61Var) {
        return f66.c(d61Var).k();
    }

    public final pj6 d() {
        return b;
    }
}
