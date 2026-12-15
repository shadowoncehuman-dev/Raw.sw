package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o10 {
    public final Uri a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final Exception g;

    public o10(Uri uri, Bitmap bitmap, int i, int i2, boolean z, boolean z2, Exception exc) {
        this.a = uri;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
        this.g = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o10)) {
            return false;
        }
        o10 o10Var = (o10) obj;
        return this.a.equals(o10Var.a) && t73.d(this.b, o10Var.b) && this.c == o10Var.c && this.d == o10Var.d && this.e == o10Var.e && this.f == o10Var.f && t73.d(this.g, o10Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Bitmap bitmap = this.b;
        int iC = bv0.c(bv0.c(d37.d(this.d, d37.d(this.c, (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31), 31), 31, this.e), 31, this.f);
        Exception exc = this.g;
        return iC + (exc != null ? exc.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(uri=");
        sb.append(this.a);
        sb.append(", bitmap=");
        sb.append(this.b);
        sb.append(", loadSampleSize=");
        dr0.r(sb, this.c, ", degreesRotated=", this.d, ", flipHorizontally=");
        sb.append(this.e);
        sb.append(", flipVertically=");
        sb.append(this.f);
        sb.append(", error=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
