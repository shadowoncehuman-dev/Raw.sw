package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import expo.modules.notifications.service.NotificationsService;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i64 implements z9 {
    public int A;
    public boolean B;
    public final Context a;
    public final na1 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics.Builder k;
    public int l;
    public u45 o;
    public qi2 p;
    public qi2 q;
    public qi2 r;
    public ue2 s;
    public ue2 t;
    public ue2 u;
    public boolean v;
    public int w;
    public boolean x;
    public int y;
    public int z;
    public final Executor b = vv.r();
    public final jb7 f = new jb7();
    public final hb7 g = new hb7();
    public final HashMap i = new HashMap();
    public final HashMap h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public i64(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        na1 na1Var = new na1();
        this.c = na1Var;
        na1Var.d = this;
    }

    @Override // defpackage.z9
    public final void a(nv7 nv7Var) {
        qi2 qi2Var = this.p;
        if (qi2Var != null) {
            ue2 ue2Var = (ue2) qi2Var.z;
            if (ue2Var.v == -1) {
                te2 te2VarA = ue2Var.a();
                te2VarA.t = nv7Var.a;
                te2VarA.u = nv7Var.b;
                this.p = new qi2(new ue2(te2VarA), qi2Var.y, (String) qi2Var.A, 11);
            }
        }
    }

    @Override // defpackage.z9
    public final void b(int i) {
        if (i == 1) {
            this.v = true;
        }
        this.l = i;
    }

    @Override // defpackage.z9
    public final void c(u45 u45Var) {
        this.o = u45Var;
    }

    @Override // defpackage.z9
    public final void d(b64 b64Var) {
        this.w = b64Var.a;
    }

    @Override // defpackage.z9
    public final void e(f61 f61Var) {
        this.y += f61Var.g;
        this.z += f61Var.e;
    }

    @Override // defpackage.z9
    public final void f(y9 y9Var, int i, long j) {
        z84 z84Var = y9Var.d;
        if (z84Var != null) {
            String strC = this.c.c(y9Var.b, z84Var);
            HashMap map = this.i;
            Long l = (Long) map.get(strC);
            HashMap map2 = this.h;
            Long l2 = (Long) map2.get(strC);
            map.put(strC, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strC, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // defpackage.z9
    public final void h(y9 y9Var, b64 b64Var) {
        z84 z84Var = y9Var.d;
        if (z84Var == null) {
            return;
        }
        ue2 ue2Var = b64Var.c;
        ue2Var.getClass();
        int i = b64Var.d;
        kb7 kb7Var = y9Var.b;
        z84Var.getClass();
        qi2 qi2Var = new qi2(ue2Var, i, this.c.c(kb7Var, z84Var), 11);
        int i2 = b64Var.b;
        if (i2 != 0) {
            if (i2 == 1) {
                this.q = qi2Var;
                return;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.r = qi2Var;
                return;
            }
        }
        this.p = qi2Var;
    }

    /* JADX WARN: Code duplicated, block: B:251:0x0420 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [qi2] */
    /* JADX WARN: Type inference failed for: r8v41 */
    @Override // defpackage.z9
    public final void i(q55 q55Var, d74 d74Var) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        jl jlVar;
        jl jlVar2;
        int i5;
        jl jlVar3;
        int i6;
        int i7;
        int i8;
        ?? r8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        i64 i64Var;
        ue2 ue2Var;
        rm1 rm1Var;
        int i12;
        if (((ua2) d74Var.y).a.size() == 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            boolean z3 = true;
            if (i13 >= ((ua2) d74Var.y).a.size()) {
                break;
            }
            int iB = ((ua2) d74Var.y).b(i13);
            y9 y9Var = (y9) ((SparseArray) d74Var.z).get(iB);
            y9Var.getClass();
            na1 na1Var = this.c;
            if (iB == 0) {
                synchronized (na1Var) {
                    try {
                        na1Var.d.getClass();
                        kb7 kb7Var = na1Var.e;
                        na1Var.e = y9Var.b;
                        Iterator it = na1Var.c.values().iterator();
                        while (it.hasNext()) {
                            ma1 ma1Var = (ma1) it.next();
                            if (!ma1Var.b(kb7Var, na1Var.e) || ma1Var.a(y9Var)) {
                                it.remove();
                                if (ma1Var.a.equals(na1Var.f)) {
                                    na1Var.a(ma1Var);
                                }
                                if (ma1Var.e) {
                                    na1Var.d.m(y9Var, ma1Var.a);
                                }
                            }
                        }
                        na1Var.d(y9Var);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iB == 11) {
                int i14 = this.l;
                synchronized (na1Var) {
                    try {
                        na1Var.d.getClass();
                        if (i14 != 0) {
                            z3 = false;
                        }
                        Iterator it2 = na1Var.c.values().iterator();
                        while (it2.hasNext()) {
                            ma1 ma1Var2 = (ma1) it2.next();
                            if (ma1Var2.a(y9Var)) {
                                it2.remove();
                                boolean zEquals = ma1Var2.a.equals(na1Var.f);
                                if (zEquals) {
                                    na1Var.a(ma1Var2);
                                }
                                if (ma1Var2.e) {
                                    if (z3 && zEquals) {
                                        boolean z4 = ma1Var2.f;
                                    }
                                    na1Var.d.m(y9Var, ma1Var2.a);
                                }
                            }
                        }
                        na1Var.d(y9Var);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                na1Var.e(y9Var);
            }
            i13++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d74Var.y(0)) {
            y9 y9Var2 = (y9) ((SparseArray) d74Var.z).get(0);
            y9Var2.getClass();
            if (this.k != null) {
                l(y9Var2.b, y9Var2.d);
            }
        }
        if (d74Var.y(2) && this.k != null) {
            c33 c33VarM = q55Var.d0().a.m(0);
            loop3: while (true) {
                if (!c33VarM.hasNext()) {
                    rm1Var = null;
                    break;
                }
                yd7 yd7Var = (yd7) c33VarM.next();
                for (int i15 = 0; i15 < yd7Var.a; i15++) {
                    if (yd7Var.e[i15] && (rm1Var = yd7Var.b.d[i15].r) != null) {
                        break loop3;
                    }
                }
            }
            if (rm1Var != null) {
                PlaybackMetrics.Builder builder = this.k;
                String str = sq7.a;
                PlaybackMetrics.Builder builderJ = g64.j(builder);
                int i16 = 0;
                while (true) {
                    if (i16 >= rm1Var.A) {
                        i12 = 1;
                        break;
                    }
                    UUID uuid = rm1Var.x[i16].y;
                    if (uuid.equals(a90.d)) {
                        i12 = 3;
                        break;
                    } else if (uuid.equals(a90.e)) {
                        i12 = 2;
                        break;
                    } else {
                        if (uuid.equals(a90.c)) {
                            i12 = 6;
                            break;
                        }
                        i16++;
                    }
                }
                builderJ.setDrmType(i12);
            }
        }
        if (d74Var.y(1011)) {
            this.A++;
        }
        u45 u45Var = this.o;
        if (u45Var == null) {
            i2 = 4;
            i7 = 1;
            i8 = 2;
            i6 = 7;
            i4 = 13;
            i3 = 8;
        } else {
            int i17 = u45Var.x;
            Context context = this.a;
            boolean z5 = this.w == 4;
            if (i17 == 1001) {
                jlVar = new jl(20, 0);
                i4 = 13;
                i2 = 4;
                i3 = 8;
            } else {
                if (u45Var instanceof fx1) {
                    fx1 fx1Var = (fx1) u45Var;
                    z = fx1Var.G == 1;
                    i = fx1Var.K;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = u45Var.getCause();
                cause.getClass();
                int i18 = 27;
                if (!(cause instanceof IOException)) {
                    i2 = 4;
                    i3 = 8;
                    if (z && (i == 0 || i == 1)) {
                        jlVar = new jl(35, 0);
                        i4 = 13;
                    } else if (z && i == 3) {
                        jlVar = new jl(15, 0);
                        i4 = 13;
                    } else if (z && i == 2) {
                        jlVar = new jl(23, 0);
                        i4 = 13;
                    } else if (cause instanceof m44) {
                        i4 = 13;
                        jlVar2 = new jl(13, sq7.y(((m44) cause).A));
                        jlVar = jlVar2;
                    } else {
                        i4 = 13;
                        if (cause instanceof k44) {
                            jlVar = new jl(14, ((k44) cause).x);
                        } else if (cause instanceof OutOfMemoryError) {
                            jlVar = new jl(14, 0);
                        } else if (cause instanceof kr) {
                            jlVar = new jl(17, 0);
                        } else if (cause instanceof mr) {
                            jlVar2 = new jl(18, ((mr) cause).x);
                            jlVar = jlVar2;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (sq7.x(errorCode)) {
                                case 6002:
                                    i18 = 24;
                                    break;
                                case 6003:
                                    i18 = 28;
                                    break;
                                case 6004:
                                    i18 = 25;
                                    break;
                                case 6005:
                                    i18 = 26;
                                    break;
                            }
                            jlVar2 = new jl(i18, errorCode);
                            jlVar = jlVar2;
                        } else {
                            jlVar = new jl(22, 0);
                        }
                    }
                } else if (cause instanceof av2) {
                    jlVar3 = new jl(5, ((av2) cause).z);
                    jlVar = jlVar3;
                    i4 = 13;
                    i2 = 4;
                    i3 = 8;
                } else if ((cause instanceof zu2) || (cause instanceof b15)) {
                    i5 = 8;
                    i2 = 4;
                    jlVar = new jl(z5 ? 10 : 11, 0);
                    i3 = i5;
                    i4 = 13;
                } else {
                    boolean z6 = cause instanceof yu2;
                    if (!z6 && !(cause instanceof mk7)) {
                        if (i17 == 1002) {
                            jlVar = new jl(21, 0);
                        } else if (cause instanceof sm1) {
                            Throwable cause2 = cause.getCause();
                            cause2.getClass();
                            if (cause2 instanceof MediaDrm.MediaDrmStateException) {
                                int iY = sq7.y(((MediaDrm.MediaDrmStateException) cause2).getDiagnosticInfo());
                                switch (sq7.x(iY)) {
                                    case 6002:
                                        i18 = 24;
                                        break;
                                    case 6003:
                                        i18 = 28;
                                        break;
                                    case 6004:
                                        i18 = 25;
                                        break;
                                    case 6005:
                                        i18 = 26;
                                        break;
                                }
                                jlVar3 = new jl(i18, iY);
                                jlVar = jlVar3;
                            } else if (cause2 instanceof MediaDrmResetException) {
                                jlVar = new jl(27, 0);
                            } else if (cause2 instanceof NotProvisionedException) {
                                jlVar = new jl(24, 0);
                            } else if (cause2 instanceof DeniedByServerException) {
                                jlVar = new jl(29, 0);
                            } else if (cause2 instanceof jn7) {
                                jlVar = new jl(23, 0);
                            } else {
                                jlVar = cause2 instanceof i81 ? new jl(28, 0) : new jl(30, 0);
                            }
                        } else if ((cause instanceof t32) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            Throwable cause4 = cause3.getCause();
                            jlVar = ((cause4 instanceof ErrnoException) && ((ErrnoException) cause4).errno == OsConstants.EACCES) ? new jl(32, 0) : new jl(31, 0);
                        } else {
                            jlVar = new jl(9, 0);
                        }
                        i4 = 13;
                        i2 = 4;
                        i3 = 8;
                    } else if (wn4.b(context).c() == 1) {
                        jlVar = new jl(3, 0);
                        i4 = 13;
                        i2 = 4;
                        i3 = 8;
                    } else {
                        Throwable cause5 = cause.getCause();
                        if (cause5 instanceof UnknownHostException) {
                            jlVar = new jl(6, 0);
                            i4 = 13;
                            i2 = 4;
                            i3 = 8;
                        } else if (cause5 instanceof SocketTimeoutException) {
                            jlVar = new jl(7, 0);
                            i4 = 13;
                            i2 = 4;
                            i3 = 8;
                        } else if (z6 && ((yu2) cause).y == 1) {
                            i2 = 4;
                            jlVar = new jl(4, 0);
                            i4 = 13;
                            i3 = 8;
                        } else {
                            i2 = 4;
                            i5 = 8;
                            jlVar = new jl(8, 0);
                            i3 = i5;
                            i4 = 13;
                        }
                    }
                }
            }
            i6 = 7;
            this.b.execute(new j03(this, 7, h64.i().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(jlVar.a).setSubErrorCode(jlVar.b).setException(u45Var).build()));
            i7 = 1;
            this.B = true;
            this.o = null;
            i8 = 2;
        }
        if (d74Var.y(i8)) {
            zd7 zd7VarD0 = q55Var.d0();
            boolean zA = zd7VarD0.a(i8);
            boolean zA2 = zd7VarD0.a(i7);
            boolean zA3 = zd7VarD0.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    ue2Var = null;
                } else {
                    ue2Var = null;
                    if (!Objects.equals(this.s, null)) {
                        int i19 = this.s == null ? 1 : 0;
                        this.s = null;
                        n(1, jElapsedRealtime, null, i19);
                    }
                }
                if (!zA2 && !Objects.equals(this.t, ue2Var)) {
                    int i20 = this.t == null ? 1 : 0;
                    this.t = ue2Var;
                    n(0, jElapsedRealtime, ue2Var, i20);
                }
                if (!zA3 && !Objects.equals(this.u, ue2Var)) {
                    int i21 = this.u == null ? 1 : 0;
                    this.u = ue2Var;
                    n(2, jElapsedRealtime, ue2Var, i21);
                }
                r8 = ue2Var;
            } else {
                i6 = i6;
                r8 = 0;
            }
        } else {
            i6 = i6;
            r8 = 0;
        }
        if (j(this.p)) {
            qi2 qi2Var = this.p;
            ue2 ue2Var2 = (ue2) qi2Var.z;
            if (ue2Var2.v != -1) {
                int i22 = qi2Var.y;
                if (!Objects.equals(this.s, ue2Var2)) {
                    int i23 = (this.s == null && i22 == 0) ? 1 : i22;
                    this.s = ue2Var2;
                    n(1, jElapsedRealtime, ue2Var2, i23);
                }
                this.p = r8;
            }
        }
        if (j(this.q)) {
            qi2 qi2Var2 = this.q;
            ue2 ue2Var3 = (ue2) qi2Var2.z;
            int i24 = qi2Var2.y;
            if (!Objects.equals(this.t, ue2Var3)) {
                int i25 = (this.t == null && i24 == 0) ? 1 : i24;
                this.t = ue2Var3;
                n(0, jElapsedRealtime, ue2Var3, i25);
            }
            this.q = r8;
        }
        if (j(this.r)) {
            qi2 qi2Var3 = this.r;
            ue2 ue2Var4 = (ue2) qi2Var3.z;
            int i26 = qi2Var3.y;
            if (!Objects.equals(this.u, ue2Var4)) {
                int i27 = (this.u == null && i26 == 0) ? 1 : i26;
                this.u = ue2Var4;
                n(2, jElapsedRealtime, ue2Var4, i27);
            }
            this.r = r8;
        }
        switch (wn4.b(this.a).c()) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                i9 = 0;
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                i9 = 9;
                break;
            case 2:
                i9 = 2;
                break;
            case 3:
                i9 = i2;
                break;
            case 4:
                i9 = 5;
                break;
            case 5:
                i9 = 6;
                break;
            case 6:
            case 8:
            default:
                i9 = 1;
                break;
            case 7:
                i9 = 3;
                break;
            case 9:
                i9 = i3;
                break;
            case 10:
                i9 = i6;
                break;
        }
        if (i9 != this.n) {
            this.n = i9;
            i10 = 6;
            this.b.execute(new j03(this, 6, h64.h().setNetworkType(i9).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
        } else {
            i10 = 6;
        }
        if (q55Var.b0() != 2) {
            this.v = false;
        }
        if (q55Var.R() == null) {
            this.x = false;
            i11 = 10;
        } else {
            i11 = 10;
            if (d74Var.y(10)) {
                this.x = true;
            }
        }
        int iB0 = q55Var.b0();
        if (this.v) {
            i10 = 5;
            z2 = true;
        } else if (this.x) {
            i10 = i4;
            z2 = true;
        } else if (iB0 == i2) {
            i10 = 11;
            z2 = true;
        } else if (iB0 == 2) {
            int i28 = this.m;
            if (i28 == 0 || i28 == 2 || i28 == 12) {
                i10 = 2;
            } else if (!q55Var.m()) {
                i10 = i6;
            } else if (q55Var.v0() != 0) {
                i10 = i11;
            }
            z2 = true;
        } else if (iB0 == 3) {
            i10 = q55Var.m() ? q55Var.v0() != 0 ? 9 : 3 : i2;
            z2 = true;
        } else {
            z2 = true;
            i10 = (iB0 != 1 || this.m == 0) ? this.m : 12;
        }
        if (this.m != i10) {
            this.m = i10;
            this.B = z2;
            this.b.execute(new j03(this, 9, n82.k().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build()));
        }
        if (d74Var.y(1028)) {
            na1 na1Var2 = this.c;
            y9 y9Var3 = (y9) ((SparseArray) d74Var.z).get(1028);
            y9Var3.getClass();
            synchronized (na1Var2) {
                try {
                    String str2 = na1Var2.f;
                    if (str2 != null) {
                        ma1 ma1Var3 = (ma1) na1Var2.c.get(str2);
                        ma1Var3.getClass();
                        na1Var2.a(ma1Var3);
                    }
                    Iterator it3 = na1Var2.c.values().iterator();
                    while (it3.hasNext()) {
                        ma1 ma1Var4 = (ma1) it3.next();
                        it3.remove();
                        if (ma1Var4.e && (i64Var = na1Var2.d) != null) {
                            i64Var.m(y9Var3, ma1Var4.a);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final boolean j(qi2 qi2Var) {
        String str;
        if (qi2Var == null) {
            return false;
        }
        String str2 = (String) qi2Var.A;
        na1 na1Var = this.c;
        synchronized (na1Var) {
            str = na1Var.f;
        }
        return str2.equals(str);
    }

    public final void k() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = (Long) this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.b.execute(new j03(this, 8, this.k.build()));
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    public final void l(kb7 kb7Var, z84 z84Var) {
        PlaybackMetrics.Builder builder = this.k;
        if (z84Var == null) {
            return;
        }
        int iB = kb7Var.b(z84Var.a);
        if (iB == -1) {
            return;
        }
        hb7 hb7Var = this.g;
        int iH = 0;
        kb7Var.f(iB, hb7Var, false);
        int i = hb7Var.c;
        jb7 jb7Var = this.f;
        kb7Var.n(i, jb7Var);
        u54 u54Var = jb7Var.b.b;
        if (u54Var != null) {
            Uri uri = u54Var.a;
            String str = u54Var.b;
            if (str != null) {
                switch (str) {
                    case "application/x-mpegURL":
                        iH = 2;
                        break;
                    case "application/vnd.ms-sstr+xml":
                        iH = 1;
                        break;
                    case "application/dash+xml":
                        break;
                    case "application/x-rtsp":
                        iH = 3;
                        break;
                    default:
                        iH = 4;
                        break;
                }
            } else {
                iH = sq7.H(uri);
            }
            if (iH == 0) {
                iH = 3;
            } else if (iH != 1) {
                iH = iH != 2 ? 1 : 4;
            } else {
                iH = 5;
            }
        }
        builder.setStreamType(iH);
        if (jb7Var.l != -9223372036854775807L && !jb7Var.j && !jb7Var.h && !jb7Var.a()) {
            builder.setMediaDurationMillis(sq7.c0(jb7Var.l));
        }
        builder.setPlaybackType(jb7Var.a() ? 2 : 1);
        this.B = true;
    }

    public final void m(y9 y9Var, String str) {
        z84 z84Var = y9Var.d;
        if ((z84Var == null || !z84Var.b()) && str.equals(this.j)) {
            k();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    public final void n(int i, long j, ue2 ue2Var, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = g64.p(i).setTimeSinceCreatedMillis(j - this.e);
        if (ue2Var != null) {
            n82.y(timeSinceCreatedMillis);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            n82.s(timeSinceCreatedMillis, i3);
            String str = ue2Var.m;
            if (str != null) {
                n82.t(timeSinceCreatedMillis, str);
            }
            String str2 = ue2Var.n;
            if (str2 != null) {
                n82.A(timeSinceCreatedMillis, str2);
            }
            String str3 = ue2Var.k;
            if (str3 != null) {
                n82.C(timeSinceCreatedMillis, str3);
            }
            int i4 = ue2Var.j;
            if (i4 != -1) {
                n82.z(timeSinceCreatedMillis, i4);
            }
            int i5 = ue2Var.u;
            if (i5 != -1) {
                n82.B(timeSinceCreatedMillis, i5);
            }
            int i6 = ue2Var.v;
            if (i6 != -1) {
                n82.D(timeSinceCreatedMillis, i6);
            }
            int i7 = ue2Var.F;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = ue2Var.G;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = ue2Var.d;
            if (str4 != null) {
                String str5 = sq7.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = ue2Var.y;
            if (f != -1.0f) {
                n82.r(timeSinceCreatedMillis, f);
            }
        } else {
            n82.q(timeSinceCreatedMillis);
        }
        this.B = true;
        this.b.execute(new j03(this, 5, n82.l(timeSinceCreatedMillis)));
    }
}
