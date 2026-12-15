package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tb6 {
    public final sb6 a;
    public final sb6 b;
    public final sb6 c;
    public final sb6 d;

    public tb6(sb6 sb6Var, sb6 sb6Var2, sb6 sb6Var3, sb6 sb6Var4) {
        this.a = sb6Var;
        this.b = sb6Var2;
        this.c = sb6Var3;
        this.d = sb6Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb6)) {
            return false;
        }
        tb6 tb6Var = (tb6) obj;
        return this.a == tb6Var.a && this.b == tb6Var.b && this.c == tb6Var.c && this.d == tb6Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewEdges(top=" + this.a + ", right=" + this.b + ", bottom=" + this.c + ", left=" + this.d + ")";
    }
}
