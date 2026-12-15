package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sx implements rx {
    public final List x;
    public gl3 z = null;
    public float A = -1.0f;
    public gl3 y = a(0.0f);

    public sx(List list) {
        this.x = list;
    }

    public final gl3 a(float f) {
        List list = this.x;
        gl3 gl3Var = (gl3) list.get(list.size() - 1);
        if (f >= gl3Var.b()) {
            return gl3Var;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            gl3 gl3Var2 = (gl3) list.get(size);
            if (this.y != gl3Var2 && f >= gl3Var2.b() && f < gl3Var2.a()) {
                return gl3Var2;
            }
        }
        return (gl3) list.get(0);
    }

    public final boolean h(float f) {
        gl3 gl3Var = this.z;
        gl3 gl3Var2 = this.y;
        if (gl3Var == gl3Var2 && this.A == f) {
            return true;
        }
        this.z = gl3Var2;
        this.A = f;
        return false;
    }

    public final boolean isEmpty() {
        return false;
    }

    public final gl3 j() {
        return this.y;
    }

    public final boolean m(float f) {
        gl3 gl3Var = this.y;
        if (f >= gl3Var.b() && f < gl3Var.a()) {
            return !this.y.c();
        }
        this.y = a(f);
        return true;
    }

    public final float v() {
        List list = this.x;
        return ((gl3) list.get(list.size() - 1)).a();
    }

    public final float z() {
        return ((gl3) this.x.get(0)).b();
    }
}
