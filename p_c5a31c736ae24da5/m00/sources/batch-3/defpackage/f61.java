package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f61 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        String str = sq7.a;
        Locale locale = Locale.US;
        StringBuilder sbN = dr0.n(i, "DecoderCounters {\n decoderInits=", i2, ",\n decoderReleases=", "\n queuedInputBuffers=");
        dr0.r(sbN, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        dr0.r(sbN, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        dr0.r(sbN, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        dr0.r(sbN, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        sbN.append(j);
        sbN.append("\n videoFrameProcessingOffsetCount=");
        sbN.append(i11);
        sbN.append("\n}");
        return sbN.toString();
    }
}
