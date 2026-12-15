package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i44 extends o44 implements f44 {
    public final Context f1;
    public final d74 g1;
    public final f71 h1;
    public final n21 i1;
    public int j1;
    public boolean k1;
    public ue2 l1;
    public ue2 m1;
    public long n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public int s1;
    public boolean t1;
    public long u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i44(Context context, g44 g44Var, boolean z, Handler handler, rx1 rx1Var, f71 f71Var) {
        super(context.getApplicationContext(), 1, g44Var, z, 44100.0f);
        n21 n21Var = Build.VERSION.SDK_INT >= 35 ? new n21(25) : null;
        this.f1 = context.getApplicationContext();
        this.h1 = f71Var;
        this.i1 = n21Var;
        this.s1 = -1000;
        this.g1 = new d74(handler, rx1Var, 5, false);
        this.u1 = -9223372036854775807L;
        f71Var.n = new pm4(21, this);
    }

    public final int D0(ue2 ue2Var) {
        dq dqVarA;
        f71 f71Var = this.h1;
        if (f71Var.X) {
            dqVarA = dq.d;
        } else {
            iq iqVarB = f71Var.r.b(f71Var.g(ue2Var));
            cq cqVar = new cq();
            cqVar.a = iqVarB.a;
            cqVar.b = iqVarB.b;
            cqVar.c = iqVarB.c;
            dqVarA = cqVar.a();
        }
        if (!dqVarA.a) {
            return 0;
        }
        int i = dqVarA.b ? 1536 : 512;
        return dqVarA.c ? i | 2048 : i;
    }

    public final void E0() {
        long j;
        long jMax;
        long j2;
        m();
        f71 f71Var = this.h1;
        t58 t58Var = f71Var.b;
        if (!f71Var.n() || f71Var.F) {
            j = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(f71Var.t.a(), sq7.U(((lq) f71Var.p.e).b, f71Var.j()));
            ArrayDeque arrayDeque = f71Var.h;
            while (!arrayDeque.isEmpty() && jMin >= ((d71) arrayDeque.getFirst()).c) {
                f71Var.w = (d71) arrayDeque.remove();
            }
            d71 d71Var = f71Var.w;
            long jW = jMin - d71Var.c;
            long jZ = sq7.z(jW, d71Var.a.a);
            if (arrayDeque.isEmpty()) {
                xs6 xs6Var = (xs6) t58Var.A;
                if (!xs6Var.e()) {
                    j = Long.MIN_VALUE;
                } else if (xs6Var.n >= 1024) {
                    long j3 = xs6Var.m;
                    ws6 ws6Var = xs6Var.j;
                    ws6Var.getClass();
                    long jN = j3 - ((long) (ws6Var.i.n() * (ws6Var.j * ws6Var.b)));
                    int i = xs6Var.h.a;
                    int i2 = xs6Var.g.a;
                    j = Long.MIN_VALUE;
                    long j4 = xs6Var.n;
                    jW = i == i2 ? sq7.W(jW, jN, j4, RoundingMode.DOWN) : sq7.W(jW, jN * ((long) i), j4 * ((long) i2), RoundingMode.DOWN);
                } else {
                    j = Long.MIN_VALUE;
                    jW = (long) (((double) xs6Var.c) * jW);
                }
                d71 d71Var2 = f71Var.w;
                j2 = d71Var2.b + jW;
                d71Var2.d = jW - jZ;
            } else {
                j = Long.MIN_VALUE;
                d71 d71Var3 = f71Var.w;
                j2 = d71Var3.b + jZ + d71Var3.d;
            }
            long j5 = ((lp6) t58Var.z).q;
            jMax = sq7.U(((lq) f71Var.p.e).b, j5) + j2;
            long j6 = f71Var.Z;
            if (j5 > j6) {
                long jU = sq7.U(((lq) f71Var.p.e).b, j5 - j6);
                f71Var.Z = j5;
                f71Var.a0 += jU;
                if (f71Var.b0 == null) {
                    f71Var.b0 = new Handler(Looper.myLooper());
                }
                f71Var.b0.removeCallbacksAndMessages(null);
                f71Var.b0.postDelayed(new ta(15, f71Var), 100L);
            }
        }
        if (jMax != j) {
            if (!this.o1) {
                jMax = Math.max(this.n1, jMax);
            }
            this.n1 = jMax;
            this.o1 = false;
        }
    }

    @Override // defpackage.o44
    public final k61 I(l44 l44Var, ue2 ue2Var, ue2 ue2Var2) {
        k61 k61VarB = l44Var.b(ue2Var, ue2Var2);
        int i = k61VarB.e;
        if (this.f0 == null && y0(ue2Var2)) {
            i |= 32768;
        }
        "OMX.google.raw.decoder".equals(l44Var.a);
        if (ue2Var2.o > this.j1) {
            i |= 64;
        }
        int i2 = i;
        return new k61(l44Var.a, ue2Var, ue2Var2, i2 != 0 ? 0 : k61VarB.d, i2);
    }

    @Override // defpackage.o44
    public final float P(float f, ue2 ue2Var, ue2[] ue2VarArr) {
        int iMax = -1;
        for (ue2 ue2Var2 : ue2VarArr) {
            int i = ue2Var2.G;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b */
    @Override // defpackage.o44
    public final ArrayList Q(p70 p70Var, ue2 ue2Var, boolean z) {
        g06 g06VarG;
        if (ue2Var.n == null) {
            g06VarG = g06.B;
        } else if (this.h1.h(ue2Var) != 0) {
            List listE = s44.e("audio/raw", false, false);
            l44 l44Var = listE.isEmpty() ? null : (l44) listE.get(0);
            if (l44Var != null) {
                g06VarG = e33.o(l44Var);
            } else {
                g06VarG = s44.g(p70Var, ue2Var, z, false);
            }
        } else {
            g06VarG = s44.g(p70Var, ue2Var, z, false);
        }
        HashMap map = s44.a;
        ArrayList arrayList = new ArrayList(g06VarG);
        Collections.sort(arrayList, new bb3(2, new m60(this.f1, 8, ue2Var)));
        return arrayList;
    }

    @Override // defpackage.o44
    public final long R(long j, long j2) {
        long jW;
        f71 f71Var = this.h1;
        boolean z = f71Var.l() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            if (!f71Var.n()) {
                jW = -9223372036854775807L;
            } else if (c71.a(f71Var.p)) {
                jW = sq7.U(((lq) f71Var.p.e).b, f71Var.t.a.getBufferSizeInFrames());
            } else {
                long bufferSizeInFrames = f71Var.t.a.getBufferSizeInFrames();
                int iP = ej2.p(((lq) f71Var.p.e).a);
                t78.s(iP != -2147483647);
                jW = sq7.W(bufferSizeInFrames, 1000000L, iP, RoundingMode.DOWN);
            }
            if (this.r1 && z && jW != -9223372036854775807L) {
                float fMin = Math.min(jW, this.u1 - j);
                b55 b55Var = f71Var.x;
                return Math.max(10000L, (long) ((fMin / (b55Var != null ? b55Var.a : 1.0f)) / 2.0f));
            }
        } else if (z || this.Q0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // defpackage.o44
    public final sa6 T(l44 l44Var, ue2 ue2Var, MediaCrypto mediaCrypto, float f) {
        ue2[] ue2VarArr = ((py) this).G;
        ue2VarArr.getClass();
        String str = l44Var.a;
        "OMX.google.raw.decoder".equals(str);
        int iMax = ue2Var.o;
        String str2 = ue2Var.n;
        int i = ue2Var.F;
        if (ue2VarArr.length != 1) {
            for (ue2 ue2Var2 : ue2VarArr) {
                if (l44Var.b(ue2Var, ue2Var2).d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    iMax = Math.max(iMax, ue2Var2.o);
                }
            }
        }
        this.j1 = iMax;
        this.k1 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = l44Var.c;
        int i2 = this.j1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", i);
        int i3 = ue2Var.G;
        mediaFormat.setInteger("sample-rate", i3);
        ua1.F(mediaFormat, ue2Var.q);
        ua1.s(mediaFormat, "max-input-size", i2);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(str2)) {
            Pair pairB = mk0.b(ue2Var);
            if (pairB != null) {
                ua1.s(mediaFormat, "profile", ((Integer) pairB.first).intValue());
                ua1.s(mediaFormat, "level", ((Integer) pairB.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        te2 te2Var = new te2();
        te2Var.m = je4.p("audio/raw");
        te2Var.E = i;
        te2Var.F = i3;
        te2Var.G = 4;
        if (this.h1.h(new ue2(te2Var)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i4 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.s1));
        }
        G(mediaFormat);
        this.m1 = (!"audio/raw".equals(l44Var.b) || "audio/raw".equals(str2)) ? null : ue2Var;
        return new sa6(l44Var, mediaFormat, ue2Var, null, mediaCrypto, this.i1);
    }

    @Override // defpackage.o44
    public final void U(i61 i61Var) {
        ue2 ue2Var;
        c71 c71Var;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || (ue2Var = i61Var.z) == null || !Objects.equals(ue2Var.n, "audio/opus") || !this.E0) {
            return;
        }
        ByteBuffer byteBuffer = i61Var.E;
        byteBuffer.getClass();
        ue2 ue2Var2 = i61Var.z;
        ue2Var2.getClass();
        int i2 = ue2Var2.I;
        if (byteBuffer.remaining() == 8) {
            int i3 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            f71 f71Var = this.h1;
            hs hsVar = f71Var.t;
            if (hsVar == null || !hsVar.c() || (c71Var = f71Var.p) == null || !((lq) c71Var.e).k) {
                return;
            }
            hs hsVar2 = f71Var.t;
            if (i < 29) {
                hsVar2.getClass();
            } else {
                hsVar2.a.setOffloadDelayPadding(i2, i3);
            }
        }
    }

    public final void a(b55 b55Var) {
        f71 f71Var = this.h1;
        f71Var.getClass();
        f71Var.x = new b55(sq7.i(b55Var.a, 0.1f, 8.0f), sq7.i(b55Var.b, 0.1f, 8.0f));
        if (f71Var.v()) {
            f71Var.t();
            return;
        }
        d71 d71Var = new d71(b55Var, -9223372036854775807L, -9223372036854775807L);
        if (f71Var.n()) {
            f71Var.v = d71Var;
        } else {
            f71Var.w = d71Var;
        }
    }

    @Override // defpackage.o44
    public final void a0(Exception exc) {
        q40.m("MediaCodecAudioRenderer", "Audio codec error", exc);
        d74 d74Var = this.g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new hr(d74Var, exc, 0));
        }
    }

    @Override // defpackage.o44
    public final void b0(long j, String str, long j2) {
        d74 d74Var = this.g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new hr(d74Var, str, j, j2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x008e */
    /* JADX WARN: Code duplicated, block: B:51:0x0092 */
    @Override // defpackage.o44
    public final void c(int i, Object obj) {
        n21 n21Var;
        f71 f71Var = this.h1;
        if (i == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (f71Var.H != fFloatValue) {
                f71Var.H = fFloatValue;
                if (f71Var.n()) {
                    f71Var.t.a.setVolume(f71Var.H);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            yn ynVar = (yn) obj;
            ynVar.getClass();
            if (f71Var.u.equals(ynVar)) {
                return;
            }
            f71Var.u = ynVar;
            if (f71Var.V) {
                return;
            }
            f71Var.r();
            return;
        }
        if (i == 6) {
            qu quVar = (qu) obj;
            quVar.getClass();
            if (f71Var.S.equals(quVar)) {
                return;
            }
            if (f71Var.t != null) {
                f71Var.S.getClass();
            }
            f71Var.S = quVar;
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            f71Var.T = audioDeviceInfo;
            hs hsVar = f71Var.t;
            if (hsVar != null) {
                hsVar.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            h44 h44Var = this.l0;
            if (h44Var != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.s1));
                h44Var.c(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            obj.getClass();
            f71Var.y = ((Boolean) obj).booleanValue();
            d71 d71Var = new d71(f71Var.v() ? b55.d : f71Var.x, -9223372036854775807L, -9223372036854775807L);
            if (f71Var.n()) {
                f71Var.v = d71Var;
                return;
            } else {
                f71Var.w = d71Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (f71Var.R) {
                if (f71Var.Q == iIntValue) {
                    f71Var.R = false;
                    if (f71Var.Q != iIntValue) {
                        f71Var.Q = iIntValue;
                        f71Var.P = iIntValue != 0;
                        f71Var.r();
                    }
                }
            } else if (f71Var.Q != iIntValue) {
                f71Var.Q = iIntValue;
                f71Var.P = iIntValue != 0;
                f71Var.r();
            }
            if (Build.VERSION.SDK_INT < 35 || (n21Var = this.i1) == null) {
                return;
            }
            n21Var.F(iIntValue);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            AtomicInteger atomicInteger = f71.c0;
            if (iIntValue2 == 0 || iIntValue2 == -1) {
                iIntValue2 = -1;
            }
            if (f71Var.U == iIntValue2) {
                return;
            }
            f71Var.U = iIntValue2;
            f71Var.r();
            return;
        }
        if (i != 20) {
            super.c(i, obj);
            return;
        }
        obj.getClass();
        ks ksVar = (ks) obj;
        ks ksVar2 = f71Var.r;
        if (ksVar != ksVar2) {
            ksVar2.d();
            f71Var.r = ksVar;
            a71 a71Var = f71Var.s;
            if (a71Var != null) {
                ksVar.f();
                if (ksVar.e == null) {
                    pt3 pt3Var = new pt3(Thread.currentThread());
                    ksVar.e = pt3Var;
                    pt3Var.i = false;
                }
                ksVar.e.a(a71Var);
            }
            f71Var.r();
        }
    }

    @Override // defpackage.o44
    public final void c0(lk0 lk0Var) {
        d74 d74Var = this.g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new e(d74Var, 7, lk0Var));
        }
    }

    @Override // defpackage.o44
    public final void d0(String str) {
        d74 d74Var = this.g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new hr(d74Var, str, 5));
        }
    }

    public final b55 e() {
        return this.h1.x;
    }

    @Override // defpackage.o44
    public final k61 e0(d68 d68Var) throws fx1 {
        ue2 ue2Var = (ue2) d68Var.z;
        ue2Var.getClass();
        this.l1 = ue2Var;
        k61 k61VarE0 = super.e0(d68Var);
        d74 d74Var = this.g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new hr(d74Var, ue2Var, k61VarE0));
        }
        return k61VarE0;
    }

    public final long f() {
        if (((py) this).E == 2) {
            E0();
        }
        return this.n1;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ea */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0 */
    @Override // defpackage.o44
    public final void f0(ue2 ue2Var, MediaFormat mediaFormat) throws fx1 {
        int iB;
        ue2 ue2Var2 = this.m1;
        boolean z = true;
        int[] iArr = null;
        if (ue2Var2 != null) {
            ue2Var = ue2Var2;
        } else if (this.l0 != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(ue2Var.n)) {
                iB = ue2Var.H;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iB = mediaFormat.getInteger("pcm-encoding");
            } else {
                iB = mediaFormat.containsKey("v-bits-per-sample") ? sq7.B(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            te2 te2Var = new te2();
            te2Var.m = je4.p("audio/raw");
            te2Var.G = iB;
            te2Var.H = ue2Var.I;
            te2Var.I = ue2Var.J;
            te2Var.k = ue2Var.l;
            te2Var.a = ue2Var.a;
            te2Var.b = ue2Var.b;
            te2Var.c = e33.k(ue2Var.c);
            te2Var.d = ue2Var.d;
            te2Var.e = ue2Var.e;
            te2Var.f = ue2Var.f;
            te2Var.E = mediaFormat.getInteger("channel-count");
            te2Var.F = mediaFormat.getInteger("sample-rate");
            ue2Var = new ue2(te2Var);
            if (this.k1) {
                int i = ue2Var.F;
                if (i == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i2 = Build.VERSION.SDK_INT;
            f71 f71Var = this.h1;
            if (i2 >= 29) {
                if (this.E0) {
                    q16 q16Var = ((py) this).A;
                    q16Var.getClass();
                    if (q16Var.a != 0) {
                        q16 q16Var2 = ((py) this).A;
                        q16Var2.getClass();
                        int i3 = q16Var2.a;
                        f71Var.getClass();
                        if (i2 < 29) {
                            z = false;
                        }
                        t78.s(z);
                        f71Var.i = i3;
                    } else {
                        f71Var.getClass();
                        if (i2 >= 29) {
                            z = false;
                        }
                        t78.s(z);
                        f71Var.i = 0;
                    }
                } else {
                    f71Var.getClass();
                    if (i2 >= 29) {
                        z = false;
                    }
                    t78.s(z);
                    f71Var.i = 0;
                }
            }
            f71Var.c(ue2Var, iArr);
        } catch (jr e) {
            throw d(e, e.x, false, 5001);
        }
    }

    public final boolean g() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // defpackage.o44
    public final void g0() {
        this.h1.getClass();
    }

    @Override // defpackage.o44
    public final void i0() {
        this.h1.E = true;
    }

    public final String k() {
        return "MediaCodecAudioRenderer";
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055 */
    /* JADX WARN: Code duplicated, block: B:37:0x0071 */
    @Override // defpackage.o44
    public final boolean l0(long j, long j2, h44 h44Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ue2 ue2Var) throws fx1 {
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            h44Var.getClass();
            h44Var.e(i);
            return true;
        }
        f71 f71Var = this.h1;
        if (z) {
            if (h44Var != null) {
                h44Var.e(i);
            }
            this.U0.f += i3;
            f71Var.E = true;
            return true;
        }
        try {
            if (!f71Var.k(i3, j3, byteBuffer)) {
                this.u1 = j3;
                return false;
            }
            if (h44Var != null) {
                h44Var.e(i);
            }
            this.U0.e += i3;
            return true;
        } catch (kr e) {
            ue2 ue2Var2 = this.l1;
            if (this.E0) {
                q16 q16Var = ((py) this).A;
                q16Var.getClass();
                if (q16Var.a != 0) {
                    i5 = 5004;
                } else {
                    i5 = 5001;
                }
            } else {
                i5 = 5001;
            }
            throw d(e, ue2Var2, e.x, i5);
        } catch (mr e2) {
            if (this.E0) {
                q16 q16Var2 = ((py) this).A;
                q16Var2.getClass();
                if (q16Var2.a != 0) {
                    i4 = 5003;
                } else {
                    i4 = 5002;
                }
            } else {
                i4 = 5002;
            }
            throw d(e2, ue2Var, e2.y, i4);
        }
    }

    public final boolean m() {
        if (!this.Q0) {
            return false;
        }
        f71 f71Var = this.h1;
        if (f71Var.n()) {
            return f71Var.L && !f71Var.l();
        }
        return true;
    }

    public final boolean o() {
        return this.h1.l();
    }

    @Override // defpackage.o44
    public final void o0() throws fx1 {
        try {
            f71 f71Var = this.h1;
            if (!f71Var.L && f71Var.n() && f71Var.e()) {
                f71Var.p();
                f71Var.L = true;
            }
            long j = this.V0.e;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (mr e) {
            throw d(e, e.z, e.y, this.E0 ? 5003 : 5002);
        }
    }

    @Override // defpackage.o44
    public final void p() {
        d74 d74Var = this.g1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            this.h1.f();
            try {
                super.p();
            } finally {
                d74Var.A(this.U0);
            }
        } catch (Throwable th) {
            try {
                super.p();
                throw th;
            } finally {
                d74Var.A(this.U0);
            }
        }
    }

    public final void q(boolean z, boolean z2) {
        f61 f61Var = new f61();
        this.U0 = f61Var;
        d74 d74Var = this.g1;
        Handler handler = (Handler) d74Var.y;
        if (handler != null) {
            handler.post(new hr(d74Var, f61Var, 6));
        }
        q16 q16Var = ((py) this).A;
        q16Var.getClass();
        boolean z3 = q16Var.b;
        f71 f71Var = this.h1;
        if (z3) {
            t78.s(f71Var.P);
            if (!f71Var.V) {
                f71Var.V = true;
                f71Var.r();
            }
        } else if (f71Var.V) {
            f71Var.V = false;
            f71Var.r();
        }
        g75 g75Var = ((py) this).C;
        g75Var.getClass();
        f71Var.m = g75Var;
        j57 j57Var = ((py) this).D;
        j57Var.getClass();
        f71Var.r.f = j57Var;
    }

    @Override // defpackage.o44
    public final void r(boolean z, boolean z2, long j) throws fx1 {
        super.r(z, z2, j);
        this.h1.f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    public final void s() {
        n21 n21Var;
        this.h1.r.d();
        if (Build.VERSION.SDK_INT < 35 || (n21Var = this.i1) == null) {
            return;
        }
        ((HashSet) n21Var.x).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) n21Var.z;
        if (loudnessCodecController != null) {
            aj.g(loudnessCodecController);
        }
    }

    public final void t() {
        f71 f71Var = this.h1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.E0 = false;
                p0();
                n0();
                tm1 tm1Var = this.f0;
                if (tm1Var != null) {
                    tm1Var.c(null);
                }
                this.f0 = null;
                if (this.p1) {
                    this.p1 = false;
                    f71Var.s();
                }
            } catch (Throwable th) {
                tm1 tm1Var2 = this.f0;
                if (tm1Var2 != null) {
                    tm1Var2.c(null);
                }
                this.f0 = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.p1) {
                this.p1 = false;
                f71Var.s();
            }
            throw th2;
        }
    }

    public final void u() {
        this.h1.o();
        this.t1 = true;
    }

    public final void v() {
        E0();
        this.t1 = false;
        f71 f71Var = this.h1;
        f71Var.O = false;
        if (f71Var.n()) {
            hs hsVar = f71Var.t;
            ls lsVar = hsVar.e;
            lsVar.k = 0L;
            lsVar.t = 0;
            lsVar.s = 0;
            lsVar.l = 0L;
            lsVar.y = -9223372036854775807L;
            lsVar.z = -9223372036854775807L;
            if (lsVar.u == -9223372036854775807L) {
                lsVar.h.a(0);
            }
            lsVar.w = lsVar.a();
            if (!hsVar.j || hsVar.c()) {
                hsVar.a.pause();
            }
        }
        this.r1 = false;
    }

    @Override // defpackage.o44
    public final boolean y0(ue2 ue2Var) {
        q16 q16Var = ((py) this).A;
        q16Var.getClass();
        if (q16Var.a != 0) {
            int iD0 = D0(ue2Var);
            if ((iD0 & 512) != 0) {
                q16 q16Var2 = ((py) this).A;
                q16Var2.getClass();
                if (q16Var2.a == 2 || (iD0 & 1024) != 0 || (ue2Var.I == 0 && ue2Var.J == 0)) {
                    return true;
                }
            }
        }
        return this.h1.h(ue2Var) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059 */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad */
    @Override // defpackage.o44
    public final int z0(p70 p70Var, ue2 ue2Var) {
        int iD0;
        g06 g06VarG;
        boolean z;
        boolean z2;
        int iB = py.b(1, 0, 0, 0);
        String str = ue2Var.n;
        String str2 = ue2Var.n;
        if (!je4.k(str)) {
            return py.b(0, 0, 0, 0);
        }
        int i = ue2Var.O;
        boolean z3 = i != 0;
        boolean z4 = i == 0 || i == 2;
        int i2 = 8;
        f71 f71Var = this.h1;
        if (z4) {
            if (z3) {
                List listE = s44.e("audio/raw", false, false);
                if ((listE.isEmpty() ? null : (l44) listE.get(0)) == null) {
                    iD0 = 0;
                }
            }
            iD0 = D0(ue2Var);
            if (f71Var.h(ue2Var) != 0) {
                return py.b(4, 8, 32, iD0);
            }
        } else {
            iD0 = 0;
        }
        if (!"audio/raw".equals(str2) || f71Var.h(ue2Var) != 0) {
            int i3 = ue2Var.F;
            int i4 = ue2Var.G;
            te2 te2Var = new te2();
            te2Var.m = je4.p("audio/raw");
            te2Var.E = i3;
            te2Var.F = i4;
            te2Var.G = 2;
            if (f71Var.h(new ue2(te2Var)) != 0) {
                if (str2 == null) {
                    g06VarG = g06.B;
                } else if (f71Var.h(ue2Var) != 0) {
                    List listE2 = s44.e("audio/raw", false, false);
                    l44 l44Var = listE2.isEmpty() ? null : (l44) listE2.get(0);
                    if (l44Var != null) {
                        g06VarG = e33.o(l44Var);
                    } else {
                        g06VarG = s44.g(p70Var, ue2Var, false, false);
                    }
                } else {
                    g06VarG = s44.g(p70Var, ue2Var, false, false);
                }
                if (!g06VarG.isEmpty()) {
                    if (!z4) {
                        return py.b(2, 0, 0, 0);
                    }
                    l44 l44Var2 = (l44) g06VarG.get(0);
                    Context context = this.f1;
                    boolean zE = l44Var2.e(context, ue2Var);
                    if (!zE) {
                        int i5 = 1;
                        while (true) {
                            if (i5 >= g06VarG.A) {
                                z = zE;
                                z2 = true;
                                break;
                            }
                            l44 l44Var3 = (l44) g06VarG.get(i5);
                            if (l44Var3.e(context, ue2Var)) {
                                z2 = false;
                                l44Var2 = l44Var3;
                                z = true;
                                break;
                            }
                            i5++;
                        }
                    } else {
                        z = zE;
                        z2 = true;
                        break;
                    }
                    int i6 = z ? 4 : 3;
                    if (z && l44Var2.f(ue2Var)) {
                        i2 = 16;
                    }
                    return (l44Var2.g ? 64 : 0) | i6 | i2 | 32 | (z2 ? 128 : 0) | iD0;
                }
            }
        }
        return iB;
    }

    public final f44 j() {
        return this;
    }
}
