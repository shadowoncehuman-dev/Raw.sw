package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hy4 implements rk3 {
    public final sa0 b = new sa0(0);

    public final void b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            sa0 sa0Var = this.b;
            if (i >= ((np6) sa0Var).z) {
                return;
            }
            dy4 dy4Var = (dy4) sa0Var.f(i);
            Object objJ = this.b.j(i);
            cy4 cy4Var = dy4Var.b;
            if (dy4Var.d == null) {
                dy4Var.d = dy4Var.c.getBytes(rk3.a);
            }
            cy4Var.b(dy4Var.d, objJ, messageDigest);
            i++;
        }
    }

    public final Object c(dy4 dy4Var) {
        sa0 sa0Var = this.b;
        return sa0Var.containsKey(dy4Var) ? sa0Var.get(dy4Var) : dy4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hy4) {
            return this.b.equals(((hy4) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }
}
