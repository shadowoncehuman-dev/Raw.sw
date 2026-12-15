package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ra5 extends ey4 {
    public final Object x;

    public ra5(Object obj) {
        this.x = obj;
    }

    public final Object a() {
        return this.x;
    }

    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ra5) {
            return this.x.equals(((ra5) obj).x);
        }
        return false;
    }

    public final int hashCode() {
        return this.x.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.x + ")";
    }
}
