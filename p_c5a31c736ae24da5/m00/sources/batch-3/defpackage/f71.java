package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import io.sentry.a2;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f71 {
    public static final AtomicInteger c0 = new AtomicInteger();
    public long A;
    public long B;
    public long C;
    public int D;
    public boolean E;
    public boolean F;
    public long G;
    public float H;
    public ByteBuffer I;
    public int J;
    public ByteBuffer K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public qu S;
    public AudioDeviceInfo T;
    public int U;
    public boolean V;
    public long W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final Context a;
    public long a0;
    public final t58 b;
    public Handler b0;
    public final ue0 c;
    public final zf7 d;
    public final yb7 e;
    public final xb7 f;
    public final g06 g;
    public final ArrayDeque h;
    public int i;
    public b71 j;
    public final e71 k;
    public final e71 l;
    public g75 m;
    public pm4 n;
    public c71 o;
    public c71 p;
    public sq q;
    public ks r;
    public a71 s;
    public hs t;
    public yn u;
    public d71 v;
    public d71 w;
    public b55 x;
    public boolean y;
    public long z;

    public f71(u9 u9Var) {
        int iT;
        Context context = (Context) u9Var.x;
        this.a = context.getApplicationContext();
        this.u = yn.i;
        this.b = (t58) u9Var.z;
        this.i = 0;
        this.r = (ks) u9Var.B;
        ue0 ue0Var = new ue0();
        this.c = ue0Var;
        zf7 zf7Var = new zf7();
        zf7Var.m = sq7.b;
        this.d = zf7Var;
        this.e = new yb7();
        this.f = new xb7();
        this.g = e33.r(zf7Var, ue0Var);
        this.H = 1.0f;
        this.Q = 0;
        this.S = new qu();
        b55 b55Var = b55.d;
        this.w = new d71(b55Var, 0L, 0L);
        this.x = b55Var;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new e71();
        this.l = new e71();
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && (iT = is.t(context)) != 0 && iT != -1) {
            i = iT;
        }
        this.U = i;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c0 */
    public static int i(ByteBuffer byteBuffer, int i) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((ej2.r(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    String str = sq7.a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i6 = (iReverseBytes >>> 19) & 3) == 1 || (i7 = (iReverseBytes >>> 17) & 3) == 0) {
                        i5 = -1;
                    } else {
                        int i14 = (iReverseBytes >>> 12) & 15;
                        int i15 = (iReverseBytes >>> 10) & 3;
                        if (i14 == 0 || i14 == 15 || i15 == 3) {
                            i5 = -1;
                        } else {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        a66.i();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                        }
                    }
                    if (i5 != -1) {
                        return i5;
                    }
                    a66.i();
                    return 0;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i16 = iPosition2;
                            while (true) {
                                if (i16 <= iLimit) {
                                    String str2 = sq7.a;
                                    int iReverseBytes2 = byteBuffer.getInt(i16 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i8 = i16 - iPosition2;
                                    } else {
                                        i16++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return ua1.C(new be0(bArr, 16)).c;
                        case 18:
                            break;
                        default:
                            a66.m(pa3.g(i, "Unexpected audio encoding: "));
                            return 0;
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return a51.b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition4 = byteBuffer.position();
        byte b5 = byteBuffer.get(iPosition4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                b = byteBuffer.get(iPosition4 + 5);
            } else {
                i3 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 6);
            }
            i4 = b2 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (byteBuffer.get(iPosition4 + 5) & 1) << 6;
        b = byteBuffer.get(iPosition4 + 4);
        i4 = b & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    public final void a(long j) {
        b55 b55Var;
        boolean z;
        boolean zV = v();
        t58 t58Var = this.b;
        if (zV) {
            b55Var = b55.d;
        } else {
            if (this.V || !c71.a(this.p)) {
                b55Var = b55.d;
            } else {
                int i = ((ue2) this.p.c).H;
                b55Var = this.x;
                xs6 xs6Var = (xs6) t58Var.A;
                float f = b55Var.a;
                xs6Var.getClass();
                t78.g(f > 0.0f);
                if (xs6Var.c != f) {
                    xs6Var.c = f;
                    xs6Var.i = true;
                }
                float f2 = b55Var.b;
                t78.g(f2 > 0.0f);
                if (xs6Var.d != f2) {
                    xs6Var.d = f2;
                    xs6Var.i = true;
                }
            }
            this.x = b55Var;
        }
        b55 b55Var2 = b55Var;
        if (this.V || !c71.a(this.p)) {
            z = false;
        } else {
            int i2 = ((ue2) this.p.c).H;
            z = this.y;
            ((lp6) t58Var.z).o = z;
        }
        this.y = z;
        this.h.add(new d71(b55Var2, Math.max(0L, j), sq7.U(((lq) this.p.e).b, j())));
        sq sqVar = (sq) this.p.f;
        this.q = sqVar;
        sqVar.a();
        pm4 pm4Var = this.n;
        if (pm4Var != null) {
            boolean z2 = this.y;
            d74 d74Var = ((i44) pm4Var.y).g1;
            Handler handler = (Handler) d74Var.y;
            if (handler != null) {
                handler.post(new ir(d74Var, z2, 0));
            }
        }
    }

    public final hs b(lq lqVar) throws kr {
        try {
            return this.r.a(lqVar);
        } catch (jq e) {
            kr krVar = new kr(lqVar.b, lqVar.c, lqVar.a, lqVar.f, (ue2) this.p.c, lqVar.e, e);
            pm4 pm4Var = this.n;
            if (pm4Var == null) {
                throw krVar;
            }
            pm4Var.s(krVar);
            throw krVar;
        }
    }

    public final void c(ue2 ue2Var, int[] iArr) {
        sq sqVar;
        ue2 ue2Var2;
        int i;
        int iT;
        if (this.s == null && this.a != null) {
            a71 a71Var = new a71(this);
            this.s = a71Var;
            ks ksVar = this.r;
            ksVar.f();
            if (ksVar.e == null) {
                pt3 pt3Var = new pt3(Thread.currentThread());
                ksVar.e = pt3Var;
                pt3Var.i = false;
            }
            ksVar.e.a(a71Var);
        }
        String str = ue2Var.n;
        int i2 = ue2Var.F;
        int i3 = ue2Var.H;
        if ("audio/raw".equals(str)) {
            t78.g(sq7.J(i3));
            int iT2 = sq7.t(i3) * i2;
            b33 b33Var = new b33(4);
            b33Var.e(this.g);
            b33Var.c(this.e);
            b33Var.d((wq[]) this.b.y);
            sqVar = new sq(b33Var.g());
            if (sqVar.equals(this.q)) {
                sqVar = this.q;
            }
            int i4 = ue2Var.I;
            int i5 = ue2Var.J;
            zf7 zf7Var = this.d;
            zf7Var.i = i4;
            zf7Var.j = i5;
            this.c.i = iArr;
            tq tqVar = new tq(ue2Var.G, i2, i3);
            try {
                e33 e33Var = sqVar.a;
                if (tqVar.equals(tq.e)) {
                    throw new vq(tqVar);
                }
                for (int i6 = 0; i6 < e33Var.size(); i6++) {
                    wq wqVar = (wq) e33Var.get(i6);
                    tq tqVarI = wqVar.i(tqVar);
                    if (wqVar.e()) {
                        t78.s(!tqVarI.equals(tq.e));
                        tqVar = tqVarI;
                    }
                }
                int i7 = tqVar.b;
                int i8 = tqVar.c;
                te2 te2VarA = ue2Var.a();
                te2VarA.G = i8;
                te2VarA.F = tqVar.a;
                te2VarA.E = i7;
                ue2Var2 = new ue2(te2VarA);
                i = iT2;
                iT = sq7.t(i8) * i7;
            } catch (vq e) {
                throw new jr(e, ue2Var);
            }
        } else {
            sqVar = new sq(g06.B);
            ue2Var2 = ue2Var;
            i = -1;
            iT = -1;
        }
        sq sqVar2 = sqVar;
        gq gqVarG = g(ue2Var2);
        ue2 ue2Var3 = gqVarG.a;
        try {
            lq lqVarC = this.r.c(gqVarG);
            boolean z = lqVarC.e;
            if (lqVarC.a == 0) {
                throw new jr("Invalid output encoding (isOffload=" + z + ")", ue2Var3);
            }
            if (lqVarC.c == 0) {
                throw new jr("Invalid output channel config (isOffload=" + z + ")", ue2Var3);
            }
            this.X = false;
            c71 c71Var = new c71(ue2Var, ue2Var2, i, iT, lqVarC, sqVar2);
            if (n()) {
                this.o = c71Var;
            } else {
                this.p = c71Var;
            }
        } catch (fq e2) {
            throw new jr(e2, ue2Var);
        }
    }

    public final void d(long j) throws mr {
        pm4 pm4Var;
        yx1 yx1Var;
        if (this.K == null) {
            return;
        }
        e71 e71Var = this.l;
        if (((Exception) e71Var.c) != null && (c0.get() > 0 || SystemClock.elapsedRealtime() < e71Var.b)) {
            return;
        }
        int iRemaining = this.K.remaining();
        boolean z = false;
        try {
            boolean zD = this.t.d(this.J, j, this.K);
            this.W = SystemClock.elapsedRealtime();
            e71Var.c = null;
            e71Var.a = -9223372036854775807L;
            e71Var.b = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.Y = false;
                }
                if (this.O && (pm4Var = this.n) != null && !zD && !this.Y && (yx1Var = ((i44) pm4Var.y).g0) != null) {
                    yx1Var.a.q0 = true;
                }
            }
            if (c71.a(this.p)) {
                this.B += (long) (iRemaining - this.K.remaining());
            }
            if (zD) {
                if (!c71.a(this.p)) {
                    t78.s(this.K == this.I);
                    this.C = (((long) this.D) * ((long) this.J)) + this.C;
                }
                this.K = null;
            }
        } catch (eq e) {
            boolean z2 = e.y;
            if (z2) {
                if (j() > 0) {
                    z = true;
                } else if (this.t.c()) {
                    if (((lq) this.p.e).e) {
                        this.X = true;
                    }
                    z = true;
                }
            }
            mr mrVar = new mr(e.x, (ue2) this.p.c, z);
            pm4 pm4Var2 = this.n;
            if (pm4Var2 != null) {
                pm4Var2.s(mrVar);
            }
            if (z2) {
                throw mrVar;
            }
            e71Var.e(mrVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 */
    public final boolean e() throws mr {
        ByteBuffer byteBuffer;
        if (!this.q.d()) {
            d(Long.MIN_VALUE);
            if (this.K == null) {
                return true;
            }
            return false;
        }
        sq sqVar = this.q;
        if (sqVar.d() && !sqVar.d) {
            sqVar.d = true;
            ((wq) sqVar.b.get(0)).j();
        }
        q(Long.MIN_VALUE);
        if (!this.q.c() || ((byteBuffer = this.K) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void f() {
        if (n()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.Y = false;
            this.D = 0;
            this.w = new d71(this.x, 0L, 0L);
            this.G = 0L;
            this.v = null;
            this.h.clear();
            this.I = null;
            this.J = 0;
            this.K = null;
            this.M = false;
            this.L = false;
            this.N = false;
            this.d.o = 0L;
            sq sqVar = (sq) this.p.f;
            this.q = sqVar;
            sqVar.a();
            this.j = null;
            c71 c71Var = this.o;
            if (c71Var != null) {
                this.p = c71Var;
                this.o = null;
            }
            c0.incrementAndGet();
            hs hsVar = this.t;
            if (hsVar.e.d.getPlayState() == 3) {
                hsVar.a.pause();
            }
            if (Build.VERSION.SDK_INT >= 29 && hsVar.c()) {
                n21 n21Var = hsVar.h;
                n21Var.getClass();
                ((hs) n21Var.z).a.unregisterStreamEventCallback((gs) n21Var.y);
                ((Handler) n21Var.x).removeCallbacksAndMessages(null);
            }
            fk6 fk6Var = hsVar.d;
            if (fk6Var != null) {
                AudioTrack audioTrack = (AudioTrack) fk6Var.x;
                ds dsVar = (ds) fk6Var.A;
                dsVar.getClass();
                audioTrack.removeOnRoutingChangedListener(dsVar);
                fk6Var.A = null;
                hsVar.d = null;
            }
            AudioTrack audioTrack2 = hsVar.a;
            pt3 pt3Var = hsVar.i;
            Handler handlerP = sq7.p(null);
            synchronized (hs.r) {
                try {
                    if (hs.s == null) {
                        hs.s = Executors.newSingleThreadScheduledExecutor(new gc(3));
                    }
                    hs.t++;
                    hs.s.schedule(new cs(audioTrack2, handlerP, pt3Var, 0), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.t = null;
        }
        e71 e71Var = this.l;
        e71Var.c = null;
        e71Var.a = -9223372036854775807L;
        e71Var.b = -9223372036854775807L;
        e71 e71Var2 = this.k;
        e71Var2.c = null;
        e71Var2.a = -9223372036854775807L;
        e71Var2.b = -9223372036854775807L;
        this.Z = 0L;
        this.a0 = 0L;
        Handler handler = this.b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final gq g(ue2 ue2Var) {
        gq gqVar = new gq(ue2Var);
        gqVar.b = this.u;
        gqVar.d = this.i != 0;
        gqVar.c = this.T;
        gqVar.e = this.Q;
        gqVar.g = this.V;
        gqVar.h = -1;
        gqVar.f = this.U;
        return new gq(gqVar);
    }

    public final int h(ue2 ue2Var) {
        boolean z;
        if (!sq7.J(ue2Var.H) || ue2Var.H == 2) {
            z = false;
        } else {
            te2 te2VarA = ue2Var.a();
            te2VarA.G = 2;
            ue2Var = new ue2(te2VarA);
            z = true;
        }
        int i = this.r.b(g(ue2Var)).d;
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long j() {
        if (!c71.a(this.p)) {
            return this.C;
        }
        long j = this.B;
        long j2 = this.p.b;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b6 */
    /* JADX WARN: Code duplicated, block: B:104:0x01c1 */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0 */
    /* JADX WARN: Code duplicated, block: B:109:0x01df */
    /* JADX WARN: Code duplicated, block: B:111:0x01e4 */
    /* JADX WARN: Code duplicated, block: B:113:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:117:0x0208 */
    /* JADX WARN: Code duplicated, block: B:120:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:53:0x00d9 */
    /* JADX WARN: Code duplicated, block: B:56:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:62:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff */
    /* JADX WARN: Code duplicated, block: B:68:0x0107 */
    /* JADX WARN: Code duplicated, block: B:75:0x0120 */
    /* JADX WARN: Code duplicated, block: B:78:0x0128 */
    /* JADX WARN: Code duplicated, block: B:79:0x012d */
    /* JADX WARN: Code duplicated, block: B:81:0x0137 */
    /* JADX WARN: Code duplicated, block: B:82:0x0144 */
    /* JADX WARN: Code duplicated, block: B:85:0x015e */
    /* JADX WARN: Code duplicated, block: B:89:0x016f */
    /* JADX WARN: Code duplicated, block: B:93:0x018c */
    /* JADX WARN: Code duplicated, block: B:96:0x0194 */
    /* JADX WARN: Code duplicated, block: B:98:0x01a4 */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0119, code lost:
    
        if (r5 == 0) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(int r21, long r22, java.nio.ByteBuffer r24) throws mr, kr {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f71.k(int, long, java.nio.ByteBuffer):boolean");
    }

    public final boolean l() {
        if (!n()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.t.c() && this.N) {
            return false;
        }
        long j = j();
        long jA = this.t.a();
        hs hsVar = this.t;
        hsVar.getClass();
        return j > sq7.W(jA, (long) hsVar.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01b2 */
    /* JADX WARN: Code duplicated, block: B:73:? */
    public final boolean m() throws kr {
        hs hsVarB;
        n21 n21Var;
        e71 e71Var = this.k;
        if (((Exception) e71Var.c) != null && (c0.get() > 0 || SystemClock.elapsedRealtime() < e71Var.b)) {
            return false;
        }
        try {
            hsVarB = b((lq) this.p.e);
        } catch (kr e) {
            lq lqVar = (lq) this.p.e;
            if (lqVar.f > 1000000) {
                kq kqVarA = lqVar.a();
                kqVarA.f = 1000000;
                lq lqVar2 = new lq(kqVarA);
                try {
                    hsVarB = b(lqVar2);
                    c71 c71Var = this.p;
                    this.p = new c71((ue2) c71Var.c, (ue2) c71Var.d, c71Var.a, c71Var.b, lqVar2, (sq) c71Var.f);
                } catch (kr e2) {
                    e.addSuppressed(e2);
                    if (!((lq) this.p.e).e) {
                        throw e;
                    }
                    this.X = true;
                    throw e;
                }
            }
            if (!((lq) this.p.e).e) {
                throw e;
            }
            this.X = true;
            throw e;
        }
        this.t = hsVarB;
        b71 b71Var = new b71(this, (lq) this.p.e);
        this.j = b71Var;
        hsVarB.i.a(b71Var);
        if (this.t.c()) {
            c71 c71Var2 = this.p;
            if (((lq) c71Var2.e).k) {
                hs hsVar = this.t;
                ue2 ue2Var = (ue2) c71Var2.c;
                int i = ue2Var.I;
                int i2 = ue2Var.J;
                if (Build.VERSION.SDK_INT < 29) {
                    hsVar.getClass();
                } else {
                    hsVar.a.setOffloadDelayPadding(i, i2);
                }
            }
        }
        g75 g75Var = this.m;
        if (g75Var != null) {
            hs hsVar2 = this.t;
            hsVar2.getClass();
            if (Build.VERSION.SDK_INT >= 31) {
                LogSessionId logSessionIdA = g75Var.a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    ym.r(hsVar2.a, logSessionIdA);
                }
            }
        }
        if (n()) {
            this.t.a.setVolume(this.H);
        }
        this.S.getClass();
        AudioDeviceInfo audioDeviceInfo = this.T;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.F = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        boolean z = audioSessionId != this.Q;
        this.Q = audioSessionId;
        pm4 pm4Var = this.n;
        if (pm4Var != null) {
            int i3 = ((lq) this.p.e).a;
            to4 to4Var = new to4(14);
            d74 d74Var = ((i44) pm4Var.y).g1;
            Handler handler = (Handler) d74Var.y;
            if (handler != null) {
                handler.post(new hr(d74Var, to4Var, 7));
            }
            if (z) {
                this.R = true;
                c71 c71Var3 = this.p;
                kq kqVarA2 = ((lq) c71Var3.e).a();
                kqVarA2.h = this.Q;
                this.p = new c71((ue2) c71Var3.c, (ue2) c71Var3.d, c71Var3.a, c71Var3.b, new lq(kqVarA2), (sq) c71Var3.f);
                c71 c71Var4 = this.o;
                if (c71Var4 != null) {
                    kq kqVarA3 = ((lq) c71Var4.e).a();
                    kqVarA3.h = this.Q;
                    this.o = new c71((ue2) c71Var4.c, (ue2) c71Var4.d, c71Var4.a, c71Var4.b, new lq(kqVarA3), (sq) c71Var4.f);
                }
                pm4 pm4Var2 = this.n;
                int i4 = this.Q;
                i44 i44Var = (i44) pm4Var2.y;
                if (Build.VERSION.SDK_INT >= 35 && (n21Var = i44Var.i1) != null) {
                    n21Var.F(i4);
                }
                d74 d74Var2 = i44Var.g1;
                Handler handler2 = (Handler) d74Var2.y;
                if (handler2 != null) {
                    handler2.post(new po(i4, 1, d74Var2));
                }
            }
        }
        return true;
    }

    public final boolean n() {
        return this.t != null;
    }

    public final void o() {
        this.O = true;
        if (n()) {
            hs hsVar = this.t;
            ls lsVar = hsVar.e;
            if (lsVar.u != -9223372036854775807L) {
                lsVar.b.getClass();
                lsVar.u = sq7.O(SystemClock.elapsedRealtime());
            }
            lsVar.j = sq7.U(lsVar.e, lsVar.a());
            lsVar.h.a(0);
            if (!hsVar.j || hsVar.c()) {
                hsVar.a.play();
            }
        }
    }

    public final void p() {
        if (this.M) {
            return;
        }
        this.M = true;
        if (this.t.c()) {
            this.N = false;
        }
        hs hsVar = this.t;
        if (hsVar.j) {
            return;
        }
        hsVar.j = true;
        ls lsVar = hsVar.e;
        long jB = hsVar.b();
        lsVar.w = lsVar.a();
        lsVar.b.getClass();
        lsVar.u = sq7.O(SystemClock.elapsedRealtime());
        lsVar.x = jB;
        hsVar.a.stop();
        hsVar.o = 0;
    }

    public final void q(long j) throws mr {
        ByteBuffer byteBuffer;
        d(j);
        if (this.K != null) {
            return;
        }
        if (!this.q.d()) {
            ByteBuffer byteBuffer2 = this.I;
            if (byteBuffer2 != null) {
                u(byteBuffer2);
                d(j);
                return;
            }
            return;
        }
        while (!this.q.c()) {
            do {
                sq sqVar = this.q;
                if (sqVar.d()) {
                    ByteBuffer byteBuffer3 = sqVar.c[sqVar.b()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        sqVar.e(wq.a);
                        byteBuffer = sqVar.c[sqVar.b()];
                    }
                } else {
                    byteBuffer = wq.a;
                }
                if (byteBuffer.hasRemaining()) {
                    u(byteBuffer);
                    d(j);
                } else {
                    ByteBuffer byteBuffer4 = this.I;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    sq sqVar2 = this.q;
                    ByteBuffer byteBuffer5 = this.I;
                    if (sqVar2.d() && !sqVar2.d) {
                        sqVar2.e(byteBuffer5);
                    }
                }
            } while (this.K == null);
            return;
        }
    }

    public final void r() {
        if (this.p != null) {
            c71 c71Var = this.o;
            if (c71Var != null) {
                this.p = c71Var;
                this.o = null;
            }
            try {
                lq lqVarC = this.r.c(g((ue2) this.p.d));
                c71 c71Var2 = this.p;
                this.p = new c71((ue2) c71Var2.c, (ue2) c71Var2.d, c71Var2.a, c71Var2.b, lqVarC, (sq) c71Var2.f);
            } catch (fq e) {
                throw new IllegalStateException(new jr(e, (ue2) this.p.c));
            }
        }
        f();
    }

    public final void s() {
        f();
        c33 c33VarM = this.g.m(0);
        while (c33VarM.hasNext()) {
            ((wq) c33VarM.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        sq sqVar = this.q;
        if (sqVar != null) {
            e33 e33Var = sqVar.a;
            for (int i = 0; i < e33Var.size(); i++) {
                wq wqVar = (wq) e33Var.get(i);
                uq uqVar = uq.b;
                wqVar.flush();
                wqVar.reset();
            }
            sqVar.b.clear();
            sqVar.c = new ByteBuffer[0];
            tq tqVar = tq.e;
            sqVar.d = false;
        }
        this.O = false;
        this.X = false;
    }

    public final void t() {
        if (n()) {
            hs hsVar = this.t;
            b55 b55Var = this.x;
            AudioTrack audioTrack = hsVar.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(b55Var.a).setPitch(b55Var.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                q40.J("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            ls lsVar = hsVar.e;
            lsVar.i = audioTrack.getPlaybackParams().getSpeed();
            lsVar.h.a(0);
            lsVar.k = 0L;
            lsVar.t = 0;
            lsVar.s = 0;
            lsVar.l = 0L;
            lsVar.y = -9223372036854775807L;
            lsVar.z = -9223372036854775807L;
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new b55(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e */
    /* JADX WARN: Code duplicated, block: B:47:0x0149 */
    /* JADX WARN: Code duplicated, block: B:49:0x014c */
    /* JADX WARN: Code duplicated, block: B:51:0x014f */
    /* JADX WARN: Code duplicated, block: B:52:0x0151 */
    /* JADX WARN: Code duplicated, block: B:54:0x0155 */
    /* JADX WARN: Code duplicated, block: B:56:0x0159 */
    /* JADX WARN: Code duplicated, block: B:58:0x015d */
    /* JADX WARN: Code duplicated, block: B:60:0x0161 */
    /* JADX WARN: Code duplicated, block: B:63:0x017d */
    /* JADX WARN: Code duplicated, block: B:64:0x0190 */
    /* JADX WARN: Code duplicated, block: B:65:0x019d */
    /* JADX WARN: Code duplicated, block: B:66:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:68:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:69:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:70:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:71:0x01df */
    /* JADX WARN: Code duplicated, block: B:81:0x0179 */
    /* JADX WARN: Code duplicated, block: B:82:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:84:0x0061 */
    public final void u(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i;
        byte b;
        int i2;
        int i3;
        int i4;
        t78.s(this.K == null);
        if (byteBuffer.hasRemaining()) {
            if (c71.a(this.p)) {
                int iW = (int) sq7.W(sq7.O(20L), ((lq) this.p.e).b, 1000000L, RoundingMode.UP);
                long j = j();
                long j2 = iW;
                if (j >= j2) {
                    byteBufferOrder = byteBuffer;
                } else {
                    c71 c71Var = this.p;
                    int i5 = ((lq) c71Var.e).a;
                    int i6 = c71Var.b;
                    int i7 = (int) j;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < iW) {
                        if (i5 != 2) {
                            if (i5 == 3) {
                                i3 = (byteBuffer.get() & 255) << 24;
                            } else if (i5 == 4) {
                                float fI = sq7.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i3 = (int) (fI < 0.0f ? (-fI) * (-2.1474836E9f) : fI * 2.1474836E9f);
                            } else if (i5 != 21) {
                                if (i5 == 22) {
                                    i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b = byteBuffer.get();
                                } else if (i5 == 268435456) {
                                    i = (byteBuffer.get() & 255) << 24;
                                    i2 = (byteBuffer.get() & 255) << 16;
                                } else if (i5 == 1342177280) {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i2 = (byteBuffer.get() & 255) << 8;
                                } else if (i5 != 1610612736) {
                                    a2.f();
                                    return;
                                } else {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i2 = byteBuffer.get() & 255;
                                }
                                i3 = i | i2;
                            } else {
                                i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            }
                            i4 = (int) ((((long) i3) * ((long) i7)) / j2);
                            if (i5 != 2) {
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 3) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 4) {
                                if (i5 != 21) {
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i5 != 22) {
                                    byteBufferOrder.put((byte) i4);
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i5 != 268435456) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                } else if (i5 != 1342177280) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                } else {
                                    if (i5 == 1610612736) {
                                        a2.f();
                                        return;
                                    }
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) i4);
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i6) {
                                i7++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        i4 = (int) ((((long) i3) * ((long) i7)) / j2);
                        if (i5 != 2) {
                            byteBufferOrder.put((byte) (i4 >> 16));
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i5 != 3) {
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i5 != 4) {
                            if (i5 != 21) {
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 22) {
                                byteBufferOrder.put((byte) i4);
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 268435456) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                            } else if (i5 != 1342177280) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                            } else {
                                if (i5 == 1610612736) {
                                    a2.f();
                                    return;
                                }
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) i4);
                            }
                        } else if (i4 < 0) {
                            byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i6) {
                            i7++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            } else {
                byteBufferOrder = byteBuffer;
            }
            this.K = byteBufferOrder;
        }
    }

    public final boolean v() {
        c71 c71Var = this.p;
        return c71Var != null && ((lq) c71Var.e).j;
    }
}
