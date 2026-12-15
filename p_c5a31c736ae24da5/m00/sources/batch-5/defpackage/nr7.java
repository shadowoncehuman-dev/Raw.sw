package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nr7 extends tx {
    public final Object i;

    public nr7(s58 s58Var, Object obj) {
        super(Collections.EMPTY_LIST);
        j(s58Var);
        this.i = obj;
    }

    public final float b() {
        return 1.0f;
    }

    public final Object e() {
        s58 s58Var = ((tx) this).e;
        Object obj = this.i;
        float f = ((tx) this).d;
        return s58Var.k(0.0f, 0.0f, obj, obj, f, f, f);
    }

    public final Object f(gl3 gl3Var, float f) {
        return e();
    }

    public final void h() {
        if (((tx) this).e != null) {
            super.h();
        }
    }

    public final void i(float f) {
        ((tx) this).d = f;
    }
}
