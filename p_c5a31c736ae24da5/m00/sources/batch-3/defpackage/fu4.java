package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class fu4 {
    public static final eu4 Companion = new eu4();
    public final int a;
    public final String b;

    public /* synthetic */ fu4(int i, int i2, String str) {
        if (1 != (i & 1)) {
            f66.C(i, 1, du4.a.d());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu4)) {
            return false;
        }
        fu4 fu4Var = (fu4) obj;
        return this.a == fu4Var.a && t73.d(this.b, fu4Var.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "OTSpanStatus(code=" + this.a + ", message=" + this.b + ")";
    }

    public fu4(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
