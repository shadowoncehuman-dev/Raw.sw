package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t67 {
    public final String a;
    public final int b;
    public final f67 c;

    public t67(String str, int i, f67 f67Var) {
        this.a = str;
        this.b = i;
        this.c = f67Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t67)) {
            return false;
        }
        t67 t67Var = (t67) obj;
        return this.a.equals(t67Var.a) && this.b == t67Var.b && this.c == t67Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + d37.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TabsNavigationStateUpdateRequest(selectedScreenKey=" + this.a + ", baseProvenance=" + this.b + ", actionOrigin=" + this.c + ")";
    }
}
