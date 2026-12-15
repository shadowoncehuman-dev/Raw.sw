package defpackage;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.util.Base64;
import android.view.Surface;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.network.NetworkingModule;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bn implements h44, jb0 {
    public final Object A;
    public final Object B;
    public final Object C;
    public int x;
    public boolean y;
    public final Object z;

    public bn(MediaCodec mediaCodec, HandlerThread handlerThread, j44 j44Var, n21 n21Var) {
        this.z = mediaCodec;
        this.A = new en(handlerThread);
        this.B = j44Var;
        this.C = n21Var;
        this.x = 0;
    }

    public static void f(bn bnVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        n21 n21Var;
        LoudnessCodecController loudnessCodecController;
        en enVar = (en) bnVar.A;
        MediaCodec mediaCodec = (MediaCodec) bnVar.z;
        HandlerThread handlerThread = enVar.b;
        t78.s(enVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(enVar, handler);
        enVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        ((j44) bnVar.B).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (n21Var = (n21) bnVar.C) != null && ((loudnessCodecController = (LoudnessCodecController) n21Var.z) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            t78.s(((HashSet) n21Var.x).add(mediaCodec));
        }
        bnVar.x = 1;
    }

    public static String n(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.h44
    public void a() {
        n21 n21Var;
        n21 n21Var2;
        try {
            if (this.x == 1) {
                ((j44) this.B).shutdown();
                en enVar = (en) this.A;
                synchronized (enVar.a) {
                    enVar.m = true;
                    enVar.b.quit();
                    enVar.a();
                }
            }
            this.x = 2;
            if (this.y) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    ((MediaCodec) this.z).stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (n21Var2 = (n21) this.C) != null) {
                    n21Var2.D((MediaCodec) this.z);
                }
                ((MediaCodec) this.z).release();
                this.y = true;
            }
        } catch (Throwable th) {
            if (!this.y) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        ((MediaCodec) this.z).stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (n21Var = (n21) this.C) != null) {
                        n21Var.D((MediaCodec) this.z);
                    }
                    ((MediaCodec) this.z).release();
                    this.y = true;
                }
            }
            throw th;
        }
    }

    @Override // defpackage.h44
    public void b(int i, hp0 hp0Var, long j, int i2) {
        ((j44) this.B).b(i, hp0Var, j, i2);
    }

    @Override // defpackage.h44
    public void c(Bundle bundle) {
        ((j44) this.B).c(bundle);
    }

    @Override // defpackage.h44
    public void d(int i, int i2, long j, int i3) {
        ((j44) this.B).d(i, i2, j, i3);
    }

    @Override // defpackage.h44
    public void e(int i) {
        ((MediaCodec) this.z).releaseOutputBuffer(i, false);
    }

    @Override // defpackage.h44
    public void flush() {
        ((j44) this.B).flush();
        ((MediaCodec) this.z).flush();
        en enVar = (en) this.A;
        synchronized (enVar.a) {
            enVar.l++;
            Handler handler = enVar.c;
            String str = sq7.a;
            handler.post(new ta(2, enVar));
        }
        ((MediaCodec) this.z).start();
    }

    @Override // defpackage.h44
    public void g(j03 j03Var) {
        en enVar = (en) this.A;
        e eVar = new e(this, 4, j03Var);
        synchronized (enVar.a) {
            enVar.b();
            eVar.run();
        }
    }

    @Override // defpackage.h44
    public MediaFormat h() {
        MediaFormat mediaFormat;
        en enVar = (en) this.A;
        synchronized (enVar.a) {
            try {
                mediaFormat = enVar.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.h44
    public void i() {
        ((MediaCodec) this.z).detachOutputSurface();
    }

    @Override // defpackage.h44
    public void j(int i, long j) {
        ((MediaCodec) this.z).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.h44
    public int k() {
        ((j44) this.B).a();
        en enVar = (en) this.A;
        synchronized (enVar.a) {
            try {
                enVar.b();
                int i = -1;
                if (enVar.l > 0 || enVar.m) {
                    return -1;
                }
                zg0 zg0Var = enVar.d;
                int i2 = zg0Var.a;
                int i3 = zg0Var.b;
                if (!(i2 == i3)) {
                    if (i2 == i3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i = ((int[]) zg0Var.c)[i2];
                    zg0Var.a = (i2 + 1) & zg0Var.d;
                }
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h44
    public int l(MediaCodec.BufferInfo bufferInfo) {
        ((j44) this.B).a();
        en enVar = (en) this.A;
        synchronized (enVar.a) {
            try {
                enVar.b();
                if (enVar.l > 0 || enVar.m) {
                    return -1;
                }
                zg0 zg0Var = enVar.e;
                int i = zg0Var.a;
                int i2 = zg0Var.b;
                if (i == i2) {
                    return -1;
                }
                if (i == i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i3 = ((int[]) zg0Var.c)[i];
                zg0Var.a = zg0Var.d & (i + 1);
                if (i3 >= 0) {
                    enVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) enVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    enVar.h = (MediaFormat) enVar.g.remove();
                }
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h44
    public void m(int i) {
        ((MediaCodec) this.z).setVideoScalingMode(i);
    }

    @Override // defpackage.h44
    public ByteBuffer o(int i) {
        return ((MediaCodec) this.z).getInputBuffer(i);
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        int i = this.x;
        NetworkingModule networkingModule = (NetworkingModule) this.z;
        if (NetworkingModule.access$getShuttingDown$p(networkingModule)) {
            return;
        }
        NetworkingModule.access$removeRequest(networkingModule, i);
        String message = iOException.getMessage();
        if (message == null) {
            message = "Error while executing request: ".concat(iOException.getClass().getSimpleName());
        }
        q58.z0((ReactApplicationContext) this.A, i, (String) this.B, message, iOException);
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        t94 t94Var;
        t94 t94VarM;
        fr2 fr2Var = m46Var.C;
        String str = (String) this.C;
        Object obj = this.A;
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        String str2 = (String) this.B;
        int i = this.x;
        o46 wv5Var = m46Var.D;
        sa6 sa6Var = m46Var.x;
        NetworkingModule networkingModule = (NetworkingModule) this.z;
        if (NetworkingModule.access$getShuttingDown$p(networkingModule)) {
            return;
        }
        NetworkingModule.access$removeRequest(networkingModule, i);
        q58.B0((ReactApplicationContext) obj, this.x, str2, ((jv2) sa6Var.y).i, m46Var.A, q58.s0(fr2Var), wv5Var != null ? wv5Var.q() : 0L);
        try {
            try {
                if (wv5Var == null) {
                    q58.z0(reactApplicationContext, i, str2, "Response body is null", null);
                    return;
                }
                String strA = fr2Var.a("Content-Encoding");
                if (strA == null) {
                    strA = null;
                }
                if ("gzip".equalsIgnoreCase(strA)) {
                    bq2 bq2Var = new bq2(wv5Var.B());
                    String strA2 = fr2Var.a("Content-Type");
                    if (strA2 == null) {
                        strA2 = null;
                    }
                    if (strA2 != null) {
                        Pattern pattern = t94.d;
                        try {
                            t94VarM = ej2.m(strA2);
                        } catch (IllegalArgumentException unused) {
                            t94VarM = null;
                        }
                        t94Var = t94VarM;
                    } else {
                        t94Var = null;
                    }
                    wv5Var = new wv5(t94Var, -1L, new mv5(bq2Var), 1);
                }
                for (ao4 ao4Var : NetworkingModule.access$getResponseHandlers$p(networkingModule)) {
                    ((h20) ao4Var).getClass();
                    str.getClass();
                    if (str.equals("blob")) {
                        byte[] bArrI = wv5Var.i();
                        q58.u0(reactApplicationContext, i, str2, ((h20) ao4Var).a(bArrI), bArrI);
                        q58.A0(reactApplicationContext, i, str2, wv5Var.q());
                        return;
                    }
                }
                if (this.y && t73.d(str, "text")) {
                    NetworkingModule.access$readWithProgress(networkingModule, i, str2, wv5Var);
                    q58.A0(reactApplicationContext, i, str2, wv5Var.q());
                    return;
                }
                String strG = "";
                if (t73.d(str, "text")) {
                    try {
                        strG = wv5Var.G();
                    } catch (IOException e) {
                        if (!u17.b0((String) sa6Var.z, "HEAD", true)) {
                            q58.z0(reactApplicationContext, i, str2, e.getMessage(), e);
                        }
                    }
                } else if (t73.d(str, "base64")) {
                    strG = Base64.encodeToString(wv5Var.i(), 2);
                }
                q58.v0(reactApplicationContext, i, str2, strG, str);
                q58.A0(reactApplicationContext, i, str2, wv5Var.q());
            } catch (IOException e2) {
                q58.z0(reactApplicationContext, i, str2, e2.getMessage(), e2);
            }
        } catch (OutOfMemoryError unused2) {
            q58.z0(reactApplicationContext, i, str2, "Out of memory while processing network response", null);
        }
    }

    @Override // defpackage.h44
    public void p(Surface surface) {
        ((MediaCodec) this.z).setOutputSurface(surface);
    }

    @Override // defpackage.h44
    public boolean q(rr5 rr5Var) {
        en enVar = (en) this.A;
        synchronized (enVar.a) {
            enVar.o = rr5Var;
        }
        return true;
    }

    @Override // defpackage.h44
    public ByteBuffer r(int i) {
        return ((MediaCodec) this.z).getOutputBuffer(i);
    }

    @Override // defpackage.h44
    public void s(ArrayList arrayList) {
        ym.D((MediaCodec) this.z, arrayList);
    }

    @Override // defpackage.h44
    public void t(x44 x44Var, Handler handler) {
        ((MediaCodec) this.z).setOnFrameRenderedListener(new zm(this, x44Var, 0), handler);
    }

    @Override // defpackage.h44
    public void u(ArrayList arrayList) {
        ym.s((MediaCodec) this.z, arrayList);
    }

    public bn(NetworkingModule networkingModule, int i, ReactApplicationContext reactApplicationContext, String str, String str2, boolean z) {
        this.z = networkingModule;
        this.x = i;
        this.A = reactApplicationContext;
        this.B = str;
        this.C = str2;
        this.y = z;
    }
}
