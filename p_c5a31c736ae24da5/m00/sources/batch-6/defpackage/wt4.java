package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class wt4 {
    public static final vt4 Companion = new vt4();
    public final ys4 a;

    public /* synthetic */ wt4(int i, ys4 ys4Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = ys4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wt4) && t73.d(this.a, ((wt4) obj).a);
    }

    public final int hashCode() {
        ys4 ys4Var = this.a;
        if (ys4Var == null) {
            return 0;
        }
        return ys4Var.hashCode();
    }

    public final String toString() {
        return "OTServiceResponse(partialSuccess=" + this.a + ")";
    }
}
