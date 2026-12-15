package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gm2 implements Cloneable {
    public ph4 x;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final gm2 clone() {
        try {
            return (gm2) super.clone();
        } catch (CloneNotSupportedException e) {
            c82.o(e);
            return null;
        }
    }

    public final boolean b(Object obj) {
        if (obj instanceof gm2) {
            return hl0.h(this.x, ((gm2) obj).x);
        }
        return false;
    }

    public final int c() {
        ph4 ph4Var = this.x;
        if (ph4Var != null) {
            return ph4Var.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gm2) && b(obj);
    }

    public final int hashCode() {
        return c();
    }
}
