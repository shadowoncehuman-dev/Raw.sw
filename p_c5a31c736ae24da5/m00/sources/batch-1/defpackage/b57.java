package defpackage;

import android.app.AlertDialog;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b57 implements h44, tc8, qt0 {
    public final Object x;
    public final Object y;

    public b57(MediaCodec mediaCodec, n21 n21Var) {
        this.x = mediaCodec;
        this.y = n21Var;
        if (Build.VERSION.SDK_INT < 35 || n21Var == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) n21Var.z;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            t78.s(((HashSet) n21Var.x).add(mediaCodec));
        }
    }

    public static zg7 v(List list) {
        return list.isEmpty() ? zg7.z : new zg7(list);
    }

    public void A(cz6 cz6Var, int i) {
        cz6Var.getClass();
        ((fk6) this.y).w(new l07((sb5) this.x, cz6Var, false, i));
    }

    @Override // defpackage.h44
    public void a() {
        n21 n21Var = (n21) this.y;
        MediaCodec mediaCodec = (MediaCodec) this.x;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && n21Var != null) {
                n21Var.D(mediaCodec);
            }
            mediaCodec.release();
        }
    }

    @Override // defpackage.h44
    public void b(int i, hp0 hp0Var, long j, int i2) {
        ((MediaCodec) this.x).queueSecureInputBuffer(i, 0, (MediaCodec.CryptoInfo) hp0Var.i, j, i2);
    }

    @Override // defpackage.h44
    public void c(Bundle bundle) {
        ((MediaCodec) this.x).setParameters(bundle);
    }

    @Override // defpackage.h44
    public void d(int i, int i2, long j, int i3) {
        ((MediaCodec) this.x).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.h44
    public void e(int i) {
        ((MediaCodec) this.x).releaseOutputBuffer(i, false);
    }

    @Override // defpackage.qt0
    public Object f(p77 p77Var) {
        Bundle bundle;
        k76 k76Var = (k76) this.x;
        Bundle bundle2 = (Bundle) this.y;
        k76Var.getClass();
        return (p77Var.g() && (bundle = (Bundle) p77Var.e()) != null && bundle.containsKey("google.messenger")) ? k76Var.a(bundle2).k(af8.z, so4.L) : p77Var;
    }

    @Override // defpackage.h44
    public void flush() {
        ((MediaCodec) this.x).flush();
    }

    @Override // defpackage.h44
    public MediaFormat h() {
        return ((MediaCodec) this.x).getOutputFormat();
    }

    @Override // defpackage.h44
    public void i() {
        ((MediaCodec) this.x).detachOutputSurface();
    }

    @Override // defpackage.h44
    public void j(int i, long j) {
        ((MediaCodec) this.x).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.h44
    public int k() {
        return ((MediaCodec) this.x).dequeueInputBuffer(0L);
    }

    @Override // defpackage.h44
    public int l(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = ((MediaCodec) this.x).dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // defpackage.h44
    public void m(int i) {
        ((MediaCodec) this.x).setVideoScalingMode(i);
    }

    @Override // defpackage.tc8
    public fk6 n(vb8 vb8Var) {
        fk6 fk6VarX = ((fk6) this.x).X();
        fk6VarX.a0((String) this.y, vb8Var);
        return fk6VarX;
    }

    @Override // defpackage.h44
    public ByteBuffer o(int i) {
        return ((MediaCodec) this.x).getInputBuffer(i);
    }

    @Override // defpackage.h44
    public void p(Surface surface) {
        ((MediaCodec) this.x).setOutputSurface(surface);
    }

    @Override // defpackage.h44
    public ByteBuffer r(int i) {
        return ((MediaCodec) this.x).getOutputBuffer(i);
    }

    @Override // defpackage.h44
    public void s(ArrayList arrayList) {
        y66.v((MediaCodec) this.x, arrayList);
    }

    @Override // defpackage.h44
    public void t(x44 x44Var, Handler handler) {
        ((MediaCodec) this.x).setOnFrameRenderedListener(new zm(this, x44Var, 1), handler);
    }

    @Override // defpackage.h44
    public void u(ArrayList arrayList) {
        y66.p((MediaCodec) this.x, arrayList);
    }

    public View w(int i, int i2, int i3, int i4) {
        kb kbVar = (kb) this.y;
        zv7 zv7Var = (zv7) this.x;
        int i5 = zv7Var.i();
        int iL = zv7Var.l();
        int i6 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewN = zv7Var.n(i);
            int iF = zv7Var.f(viewN);
            int iQ = zv7Var.q(viewN);
            kbVar.b = i5;
            kbVar.c = iL;
            kbVar.d = iF;
            kbVar.e = iQ;
            if (i3 != 0) {
                kbVar.a = i3;
                if (kbVar.a()) {
                    return viewN;
                }
            }
            if (i4 != 0) {
                kbVar.a = i4;
                if (kbVar.a()) {
                    view = viewN;
                }
            }
            i += i6;
        }
        return view;
    }

    public int x(String str) {
        int andIncrement;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.x;
        concurrentHashMap.getClass();
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    andIncrement = num2.intValue();
                } else {
                    andIncrement = ((AtomicInteger) this.y).getAndIncrement();
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(andIncrement));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return andIncrement;
    }

    public boolean y(View view) {
        kb kbVar = (kb) this.y;
        zv7 zv7Var = (zv7) this.x;
        int i = zv7Var.i();
        int iL = zv7Var.l();
        int iF = zv7Var.f(view);
        int iQ = zv7Var.q(view);
        kbVar.b = i;
        kbVar.c = iL;
        kbVar.d = iF;
        kbVar.e = iQ;
        kbVar.a = 24579;
        return kbVar.a();
    }

    public void z(cz6 cz6Var, dz6 dz6Var) {
        ((fk6) this.y).w(new cr0((sb5) this.x, cz6Var, dz6Var));
    }

    public b57(e98 e98Var, AlertDialog alertDialog) {
        this.y = e98Var;
        this.x = alertDialog;
    }

    public b57(sb5 sb5Var, fk6 fk6Var) {
        sb5Var.getClass();
        fk6Var.getClass();
        this.x = sb5Var;
        this.y = fk6Var;
    }

    public b57() {
        this.x = new ConcurrentHashMap();
        this.y = new AtomicInteger(0);
    }

    public /* synthetic */ b57(Object obj, Object obj2) {
        this.x = obj;
        this.y = obj2;
    }

    public b57(zv7 zv7Var) {
        this.x = zv7Var;
        kb kbVar = new kb();
        kbVar.a = 0;
        this.y = kbVar;
    }
}
