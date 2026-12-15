package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ff0 extends mf0 {
    public final mf0 x;
    public final mf0 y;

    public ff0(mf0 mf0Var, mf0 mf0Var2) {
        mf0Var.getClass();
        this.x = mf0Var;
        mf0Var2.getClass();
        this.y = mf0Var2;
    }

    public final boolean apply(Object obj) {
        return c(((Character) obj).charValue());
    }

    @Override // defpackage.mf0
    public final boolean c(char c) {
        return this.x.c(c) && this.y.c(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.x + ", " + this.y + ")";
    }
}
