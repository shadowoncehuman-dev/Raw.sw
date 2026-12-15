package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nh5 {
    public final Class a;
    public final Class b;

    public nh5(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static nh5 a(Class cls) {
        return new nh5(mh5.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nh5.class != obj.getClass()) {
            return false;
        }
        nh5 nh5Var = (nh5) obj;
        if (this.b.equals(nh5Var.b)) {
            return this.a.equals(nh5Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == mh5.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
