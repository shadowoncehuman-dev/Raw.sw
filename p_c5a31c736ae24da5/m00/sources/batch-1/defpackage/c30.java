package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c30 implements co2 {
    public final Uri a;
    public final int b;
    public final int c;

    public c30(Uri uri, int i, int i2) {
        uri.getClass();
        this.a = uri;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.co2
    public final Object a() {
        return new b30(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c30)) {
            return false;
        }
        c30 c30Var = (c30) obj;
        return t73.d(this.a, c30Var.a) && this.b == c30Var.b && this.c == c30Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d37.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlurhashModelProvider(uri=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return dr0.l(sb, this.c, ")");
    }
}
