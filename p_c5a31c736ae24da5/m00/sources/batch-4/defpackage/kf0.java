package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kf0 extends if0 {
    public final char x;
    public final char y;

    public kf0(char c, char c2) {
        this.x = c;
        this.y = c2;
    }

    public final boolean c(char c) {
        return c == this.x || c == this.y;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + mf0.a(this.x) + mf0.a(this.y) + "\")";
    }
}
