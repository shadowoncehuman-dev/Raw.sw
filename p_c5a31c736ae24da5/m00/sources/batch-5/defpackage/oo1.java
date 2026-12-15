package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oo1 implements hj1 {
    public final so4 A;
    public volatile d74 B = new d74(null, 12, null);
    public final int x;
    public final i37 y;
    public final String z;

    public oo1(int i, l71 l71Var, String str, so4 so4Var) {
        this.x = i;
        this.A = so4Var;
        this.y = l71Var;
        this.z = str;
    }

    public final s32 a(String str, qp6 qp6Var) {
        return e().a(str, qp6Var);
    }

    public final boolean b(String str, qp6 qp6Var) {
        return e().b(str, qp6Var);
    }

    public final void c() {
        try {
            e().c();
        } catch (IOException e) {
            g12.e(oo1.class, "purgeUnexpectedResources", e);
        }
    }

    public final void d() throws d82 {
        File file = new File((File) this.y.get(), this.z);
        try {
            zj4.z(file);
            String absolutePath = file.getAbsolutePath();
            g12.a.getClass();
            if (vo4.l(3)) {
                vo4.o(oo1.class.getSimpleName(), 3, g12.k("Created cache directory %s", new Object[]{absolutePath}));
            }
            this.B = new d74(file, 12, new hb(file, this.x, this.A));
        } catch (d82 e) {
            this.A.getClass();
            throw e;
        }
    }

    public final synchronized hj1 e() {
        hj1 hj1Var;
        File file;
        d74 d74Var = this.B;
        if (((hj1) d74Var.y) == null || (file = (File) d74Var.z) == null || !file.exists()) {
            if (((hj1) this.B.y) != null && ((File) this.B.z) != null) {
                t73.j((File) this.B.z);
            }
            d();
        }
        hj1Var = (hj1) this.B.y;
        hj1Var.getClass();
        return hj1Var;
    }

    public final long f(c81 c81Var) {
        return e().f(c81Var);
    }

    public final Collection g() {
        return e().g();
    }

    public final boolean isExternal() {
        try {
            return e().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    public final void j() {
        e().j();
    }

    public final t58 l(Object obj, String str) {
        return e().l(obj, str);
    }

    public final long remove(String str) {
        return e().remove(str);
    }
}
