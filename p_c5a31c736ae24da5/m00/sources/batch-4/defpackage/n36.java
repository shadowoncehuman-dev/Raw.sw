package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n36 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public n36(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n36)) {
            return false;
        }
        n36 n36Var = (n36) obj;
        return this.a == n36Var.a && this.b == n36Var.b && this.c == n36Var.c && this.d == n36Var.d && this.e == n36Var.e && this.f == n36Var.f && this.g == n36Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + d37.d(this.f, d37.d(this.e, d37.d(this.d, d37.d(this.c, d37.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = dr0.n(this.a, "ResolvedAudioConfig(sampleRate=", this.b, ", channelCount=", ", channelConfig=");
        dr0.r(sbN, this.c, ", audioEncoding=", this.d, ", bytesPerSample=");
        dr0.r(sbN, this.e, ", bufferSize=", this.f, ", readSize=");
        return dr0.l(sbN, this.g, ")");
    }
}
