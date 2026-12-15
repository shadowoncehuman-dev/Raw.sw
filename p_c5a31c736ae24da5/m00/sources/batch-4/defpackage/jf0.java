package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jf0 extends if0 {
    public final /* synthetic */ int x;
    public final char y;

    public /* synthetic */ jf0(char c, int i) {
        this.x = i;
        this.y = c;
    }

    public final boolean c(char c) {
        switch (this.x) {
            case 0:
                return c == this.y;
            default:
                return c != this.y;
        }
    }

    public final mf0 d() {
        switch (this.x) {
            case 0:
                return new jf0(this.y, 1);
            default:
                return new jf0(this.y, 0);
        }
    }

    public final String toString() {
        int i = this.x;
        char c = this.y;
        switch (i) {
            case 0:
                return "CharMatcher.is('" + mf0.a(c) + "')";
            default:
                return "CharMatcher.isNot('" + mf0.a(c) + "')";
        }
    }
}
