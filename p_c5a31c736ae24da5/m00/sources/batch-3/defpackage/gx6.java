package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gx6 implements ix6 {
    public final ox6 a;

    public gx6(ox6 ox6Var) {
        this.a = ox6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gx6) && this.a.equals(((gx6) obj).a);
    }

    @Override // defpackage.ix6
    public final ox6 getItem() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MenuItem(item=" + this.a + ")";
    }
}
