package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class he3 extends nd3 {
    public final is3 x;

    public he3() {
        y94 y94Var = is3.F;
        this.x = new is3(false);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof he3) && ((he3) obj).x.equals(this.x);
        }
        return true;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }
}
