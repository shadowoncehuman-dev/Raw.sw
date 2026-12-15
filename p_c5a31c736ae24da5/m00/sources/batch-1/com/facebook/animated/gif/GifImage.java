package com.facebook.animated.gif;

import android.graphics.Bitmap;
import defpackage.ak4;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class GifImage {
    public static volatile boolean b;
    public Bitmap.Config a = null;
    private long mNativeContext;

    public GifImage(long j) {
        this.mNativeContext = j;
    }

    public static GifImage a(ByteBuffer byteBuffer, hz2 hz2Var) {
        c();
        byteBuffer.rewind();
        hz2Var.getClass();
        GifImage gifImageNativeCreateFromDirectByteBuffer = nativeCreateFromDirectByteBuffer(byteBuffer, Integer.MAX_VALUE, false);
        gifImageNativeCreateFromDirectByteBuffer.a = hz2Var.b;
        return gifImageNativeCreateFromDirectByteBuffer;
    }

    public static GifImage b(long j, int i, hz2 hz2Var) {
        c();
        q58.s(Boolean.valueOf(j != 0));
        hz2Var.getClass();
        GifImage gifImageNativeCreateFromNativeMemory = nativeCreateFromNativeMemory(j, i, Integer.MAX_VALUE, false);
        gifImageNativeCreateFromNativeMemory.a = hz2Var.b;
        return gifImageNativeCreateFromNativeMemory;
    }

    public static synchronized void c() {
        if (!b) {
            b = true;
            ak4.t("gifimage");
        }
    }

    private static native GifImage nativeCreateFromDirectByteBuffer(ByteBuffer byteBuffer, int i, boolean z);

    private static native GifImage nativeCreateFromFileDescriptor(int i, int i2, boolean z);

    private static native GifImage nativeCreateFromNativeMemory(long j, int i, int i2, boolean z);

    private native void nativeDispose();

    private native void nativeFinalize();

    private native int nativeGetDuration();

    private native GifFrame nativeGetFrame(int i);

    private native int nativeGetFrameCount();

    private native int[] nativeGetFrameDurations();

    private native int nativeGetHeight();

    private native int nativeGetLoopCount();

    private native int nativeGetSizeInBytes();

    private native int nativeGetWidth();

    private native boolean nativeIsAnimated();

    public final GifFrame d(int i) {
        return nativeGetFrame(i);
    }

    public final int e() {
        return nativeGetFrameCount();
    }

    public final int[] f() {
        return nativeGetFrameDurations();
    }

    public final void finalize() {
        nativeFinalize();
    }

    public final kb g(int i) {
        GifFrame gifFrameNativeGetFrame = nativeGetFrame(i);
        try {
            int iE = gifFrameNativeGetFrame.e();
            int iF = gifFrameNativeGetFrame.f();
            int iD = gifFrameNativeGetFrame.d();
            int iC = gifFrameNativeGetFrame.c();
            int iB = gifFrameNativeGetFrame.b();
            int i2 = 1;
            if (iB != 0 && iB != 1) {
                int i3 = 2;
                if (iB == 2) {
                    i2 = i3;
                } else {
                    i3 = 3;
                    if (iB == 3) {
                        i2 = i3;
                    }
                }
            }
            kb kbVar = new kb();
            kbVar.a = iE;
            kbVar.b = iF;
            kbVar.c = iD;
            kbVar.d = iC;
            kbVar.e = i2;
            return kbVar;
        } finally {
            gifFrameNativeGetFrame.a();
        }
    }

    public final int h() {
        return nativeGetHeight();
    }

    public final int i() {
        int iNativeGetLoopCount = nativeGetLoopCount();
        if (iNativeGetLoopCount == -1) {
            return 1;
        }
        if (iNativeGetLoopCount != 0) {
            return iNativeGetLoopCount + 1;
        }
        return 0;
    }

    public final int j() {
        return nativeGetSizeInBytes();
    }

    public final int k() {
        return nativeGetWidth();
    }

    public GifImage() {
    }
}
