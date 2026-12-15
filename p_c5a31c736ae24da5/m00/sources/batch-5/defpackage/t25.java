package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t25 {
    public final int a;
    public final boolean b;

    public t25(int i, boolean z) {
        if (i == 0) {
            throw null;
        }
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t25)) {
            return false;
        }
        t25 t25Var = (t25) obj;
        return this.a == t25Var.a && this.b == t25Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (bv0.y(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PermissionsResponse(status=");
        int i = this.a;
        if (i == 1) {
            str = "GRANTED";
        } else if (i != 2) {
            str = i != 3 ? "null" : "DENIED";
        } else {
            str = "UNDETERMINED";
        }
        sb.append(str);
        sb.append(", canAskAgain=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
