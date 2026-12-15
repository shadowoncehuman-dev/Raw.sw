package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class li2 {
    public final Bitmap a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final long f;

    public li2(Bitmap bitmap, int i, int i2, long j, long j2, long j3) {
        bitmap.getClass();
        this.a = bitmap;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li2)) {
            return false;
        }
        li2 li2Var = (li2) obj;
        return t73.d(this.a, li2Var.a) && this.b == li2Var.b && this.c == li2Var.c && this.d == li2Var.d && this.e == li2Var.e && this.f == li2Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + d37.f(d37.f(d37.d(this.c, d37.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameData(bitmap=");
        sb.append(this.a);
        sb.append(", frameId=");
        sb.append(this.b);
        sb.append(", threadId=");
        sb.append(this.c);
        sb.append(", beginTimestamp=");
        sb.append(this.d);
        sb.append(", endTimestamp=");
        sb.append(this.e);
        sb.append(", vsyncIntervalNanos=");
        return pa3.m(sb, this.f, ")");
    }
}
