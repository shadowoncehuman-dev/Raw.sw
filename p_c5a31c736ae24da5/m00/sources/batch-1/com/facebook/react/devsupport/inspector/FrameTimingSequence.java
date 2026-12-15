package com.facebook.react.devsupport.inspector;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class FrameTimingSequence {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final byte[] e;
    public final long f;

    public FrameTimingSequence(int i, int i2, long j, long j2, byte[] bArr, long j3) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameTimingSequence)) {
            return false;
        }
        FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
        return this.a == frameTimingSequence.a && this.b == frameTimingSequence.b && this.c == frameTimingSequence.c && this.d == frameTimingSequence.d && t73.d(this.e, frameTimingSequence.e) && this.f == frameTimingSequence.f;
    }

    public final int hashCode() {
        int iF = d37.f(d37.f(d37.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
        byte[] bArr = this.e;
        return Long.hashCode(this.f) + ((iF + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.e);
        StringBuilder sbN = dr0.n(this.a, "FrameTimingSequence(id=", this.b, ", threadId=", ", beginTimestamp=");
        sbN.append(this.c);
        sbN.append(", endTimestamp=");
        sbN.append(this.d);
        sbN.append(", screenshot=");
        sbN.append(string);
        sbN.append(", vsyncIntervalNanos=");
        sbN.append(this.f);
        sbN.append(")");
        return sbN.toString();
    }
}
