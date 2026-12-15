package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ng4 implements fd4 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ng4(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ng4.class == obj.getClass()) {
            ng4 ng4Var = (ng4) obj;
            if (this.a == ng4Var.a && this.b == ng4Var.b && this.c == ng4Var.c && this.d == ng4Var.d && this.e == ng4Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return g07.r(this.e) + ((g07.r(this.d) + ((g07.r(this.c) + ((g07.r(this.b) + ((g07.r(this.a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.a + ", photoSize=" + this.b + ", photoPresentationTimestampUs=" + this.c + ", videoStartPosition=" + this.d + ", videoSize=" + this.e;
    }
}
