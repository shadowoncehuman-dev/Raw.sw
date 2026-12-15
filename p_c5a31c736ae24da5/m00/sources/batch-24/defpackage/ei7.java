package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ei7 {
    public abstract fs7 a();

    public abstract vn3 b();

    public abstract boolean c();

    public abstract ei7 d(bo3 bo3Var);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei7)) {
            return false;
        }
        ei7 ei7Var = (ei7) obj;
        return c() == ei7Var.c() && a() == ei7Var.a() && b().equals(ei7Var.b());
    }

    public final int hashCode() {
        int iHashCode = a().hashCode();
        if (oi7.m(b())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == fs7.z) {
            return b().toString();
        }
        return a() + " " + b();
    }
}
