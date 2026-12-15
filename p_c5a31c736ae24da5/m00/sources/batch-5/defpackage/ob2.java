package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ob2 extends hl3 {
    public final Object f(gl3 gl3Var, float f) {
        return Float.valueOf(m(gl3Var, f));
    }

    public final float l() {
        return m(((tx) this).c.j(), c());
    }

    public final float m(gl3 gl3Var, float f) {
        float f2;
        Object obj = gl3Var.b;
        Object obj2 = gl3Var.b;
        if (obj == null || gl3Var.c == null) {
            a66.m("Missing values for keyframe.");
            return 0.0f;
        }
        s58 s58Var = ((tx) this).e;
        if (s58Var != null) {
            f2 = f;
            Float f3 = (Float) s58Var.k(gl3Var.g, gl3Var.h.floatValue(), (Float) obj2, (Float) gl3Var.c, f2, d(), ((tx) this).d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        if (gl3Var.i == -3987645.8f) {
            gl3Var.i = ((Float) obj2).floatValue();
        }
        float f4 = gl3Var.i;
        if (gl3Var.j == -3987645.8f) {
            gl3Var.j = ((Float) gl3Var.c).floatValue();
        }
        return le4.f(f4, gl3Var.j, f2);
    }
}
