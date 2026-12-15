package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b30 {
    public final Uri a;
    public final int b;
    public final int c;

    public b30(Uri uri, int i, int i2) {
        uri.getClass();
        this.a = uri;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b30)) {
            return false;
        }
        b30 b30Var = (b30) obj;
        return t73.d(this.a, b30Var.a) && this.b == b30Var.b && this.c == b30Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d37.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlurhashModel(uri=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return dr0.l(sb, this.c, ")");
    }
}
