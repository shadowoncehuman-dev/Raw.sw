package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yh2 {
    public long a = 0L;
    public long b = 0L;
    public long c = 0L;
    public long d = 0L;
    public long e = 0L;
    public long f = 0L;
    public long g = 0L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh2)) {
            return false;
        }
        yh2 yh2Var = (yh2) obj;
        return this.a == yh2Var.a && this.b == yh2Var.b && this.c == yh2Var.c && this.d == yh2Var.d && this.e == yh2Var.e && this.f == yh2Var.f && this.g == yh2Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + d37.f(d37.f(d37.f(d37.f(d37.f(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        long j = this.a;
        long j2 = this.b;
        long j3 = this.c;
        long j4 = this.d;
        long j5 = this.e;
        long j6 = this.f;
        long j7 = this.g;
        StringBuilder sbL = bv0.l(j, "FrameMetricsRecord(totalDurationMs=", ", renderedFrames=");
        sbL.append(j2);
        sbL.append(", expectedFrames=");
        sbL.append(j3);
        sbL.append(", droppedFrames=");
        sbL.append(j4);
        sbL.append(", frozenFrames=");
        sbL.append(j5);
        sbL.append(", slowFrames=");
        sbL.append(j6);
        sbL.append(", freezeTimeMs=");
        sbL.append(j7);
        sbL.append(")");
        return sbL.toString();
    }
}
