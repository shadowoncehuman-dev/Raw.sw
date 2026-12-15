package com.facebook.imagepipeline.nativecode;

import defpackage.l23;
import defpackage.m23;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NativeJpegTranscoderFactory implements m23 {
    public final int a;
    public final boolean b;
    public final boolean c;

    public NativeJpegTranscoderFactory(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.m23
    public l23 createImageTranscoder(sz2 sz2Var, boolean z) {
        if (sz2Var != i91.a) {
            return null;
        }
        NativeJpegTranscoder nativeJpegTranscoder = new NativeJpegTranscoder();
        nativeJpegTranscoder.x = z;
        nativeJpegTranscoder.y = this.a;
        nativeJpegTranscoder.z = this.b;
        if (this.c) {
            zj4.p();
        }
        return nativeJpegTranscoder;
    }
}
