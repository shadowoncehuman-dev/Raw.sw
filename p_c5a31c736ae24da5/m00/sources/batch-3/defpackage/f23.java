package defpackage;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f23 {
    public static final HashSet o = new HashSet();
    public Uri a;
    public c23 b;
    public int c;
    public k36 d;
    public u66 e;
    public hz2 f;
    public b23 g;
    public boolean h;
    public boolean i;
    public gb5 j;
    public g95 k;
    public z80 l;
    public il1 m;
    public Boolean n;

    public static f23 b(d23 d23Var) {
        f23 f23VarD = d(d23Var.b);
        f23VarD.f = d23Var.g;
        f23VarD.l = d23Var.j;
        f23VarD.g = d23Var.a;
        f23VarD.i = d23Var.a();
        f23VarD.b = d23Var.l;
        f23VarD.c = d23Var.m;
        f23VarD.k = d23Var.p;
        f23VarD.h = d23Var.e;
        f23VarD.j = d23Var.k;
        f23VarD.d = d23Var.h;
        f23VarD.e = d23Var.i;
        f23VarD.m = d23Var.q;
        f23VarD.n = d23Var.r;
        return f23VarD;
    }

    public static boolean c(Uri uri) {
        HashSet hashSet = o;
        if (hashSet == null || uri == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(uri.getScheme())) {
                return true;
            }
        }
        return false;
    }

    public static f23 d(Uri uri) {
        f23 f23Var = new f23();
        f23Var.a = null;
        f23Var.b = c23.y;
        f23Var.c = 0;
        f23Var.d = null;
        f23Var.e = null;
        f23Var.f = hz2.c;
        f23Var.g = b23.y;
        f23Var.h = false;
        f23Var.i = false;
        f23Var.j = gb5.A;
        f23Var.k = null;
        f23Var.l = null;
        f23Var.m = null;
        f23Var.n = Boolean.FALSE;
        uri.getClass();
        f23Var.a = uri;
        return f23Var;
    }

    public final d23 a() {
        Uri uri = this.a;
        if (uri == null) {
            throw new e23("Source must be set!");
        }
        if ("res".equals(dq7.b(uri))) {
            if (!this.a.isAbsolute()) {
                throw new e23("Resource URI path must be absolute.");
            }
            if (this.a.getPath().isEmpty()) {
                throw new e23("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new e23("Resource URI path must be a resource id.");
            }
        }
        if (!"asset".equals(dq7.b(this.a)) || this.a.isAbsolute()) {
            return new d23(this);
        }
        throw new e23("Asset URI path must be absolute.");
    }
}
