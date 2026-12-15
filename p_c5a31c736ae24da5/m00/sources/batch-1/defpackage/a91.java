package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a91 implements gu3 {
    public at2 A;
    public long B;
    public long C;
    public long D;
    public long E;
    public boolean F;
    public IOException G;
    public boolean H;
    public final /* synthetic */ b91 I;
    public final Uri x;
    public final t58 y = new t58("DefaultHlsPlaylistTracker:MediaPlaylist", 2);
    public final w21 z;

    public a91(b91 b91Var, Uri uri) {
        this.I = b91Var;
        this.x = uri;
        this.z = ((t21) b91Var.x.y).m();
    }

    public static boolean a(a91 a91Var, long j) {
        a91Var.E = SystemClock.elapsedRealtime() + j;
        Uri uri = a91Var.x;
        b91 b91Var = a91Var.I;
        if (!uri.equals(b91Var.H)) {
            return true;
        }
        List list = b91Var.G.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            a91 a91Var2 = (a91) b91Var.A.get(((dt2) list.get(i)).a);
            a91Var2.getClass();
            if (jElapsedRealtime > a91Var2.E) {
                Uri uri2 = a91Var2.x;
                b91Var.H = uri2;
                a91Var2.f(b91Var.b(uri2));
                return true;
            }
        }
        return false;
    }

    public final Uri b() {
        at2 at2Var = this.A;
        Uri uri = this.x;
        if (at2Var != null) {
            zs2 zs2Var = at2Var.v;
            if (zs2Var.a != -9223372036854775807L || zs2Var.e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                at2 at2Var2 = this.A;
                if (at2Var2.v.e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(at2Var2.k + ((long) at2Var2.r.size())));
                    at2 at2Var3 = this.A;
                    if (at2Var3.n != -9223372036854775807L) {
                        e33 e33Var = at2Var3.s;
                        int size = e33Var.size();
                        if (!e33Var.isEmpty() && ((vs2) sn2.m(e33Var)).J) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                zs2 zs2Var2 = this.A.v;
                if (zs2Var2.a != -9223372036854775807L) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", zs2Var2.b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z) {
        f(z ? b() : this.x);
    }

    public final void d(Uri uri) {
        b91 b91Var = this.I;
        c15 c15VarA = b91Var.y.a(b91Var.G, this.A);
        Map map = Collections.EMPTY_MAP;
        t78.o(uri, "The uri must be set.");
        d15 d15Var = new d15(this.z, new f31(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, c15VarA);
        this.y.Q(d15Var, this, b91Var.z.t(d15Var.z));
    }

    @Override // defpackage.gu3
    public final void e(iu3 iu3Var, long j, long j2, boolean z) {
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        b91 b91Var = this.I;
        b91Var.z.getClass();
        b91Var.C.G(au3Var, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void f(Uri uri) {
        this.E = 0L;
        if (this.F) {
            return;
        }
        t58 t58Var = this.y;
        if (t58Var.M() || t58Var.I()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.D;
        if (jElapsedRealtime >= j) {
            d(uri);
        } else {
            this.F = true;
            this.I.E.postDelayed(new e(this, 18, uri), j - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0248 */
    /* JADX WARN: Code duplicated, block: B:102:0x024a */
    /* JADX WARN: Code duplicated, block: B:103:0x024c */
    /* JADX WARN: Code duplicated, block: B:105:0x0257 */
    /* JADX WARN: Code duplicated, block: B:106:0x025b */
    /* JADX WARN: Code duplicated, block: B:109:0x026f */
    /* JADX WARN: Code duplicated, block: B:111:0x0277 */
    /* JADX WARN: Code duplicated, block: B:117:? */
    /* JADX WARN: Code duplicated, block: B:24:0x0057 */
    /* JADX WARN: Code duplicated, block: B:26:0x005b */
    /* JADX WARN: Code duplicated, block: B:28:0x005f */
    /* JADX WARN: Code duplicated, block: B:29:0x0067 */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:36:0x00da */
    /* JADX WARN: Code duplicated, block: B:38:0x00de */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff */
    /* JADX WARN: Code duplicated, block: B:45:0x0106 */
    /* JADX WARN: Code duplicated, block: B:47:0x0109 */
    /* JADX WARN: Code duplicated, block: B:49:0x010e */
    /* JADX WARN: Code duplicated, block: B:51:0x0115 */
    /* JADX WARN: Code duplicated, block: B:55:0x011e */
    /* JADX WARN: Code duplicated, block: B:56:0x0126 */
    /* JADX WARN: Code duplicated, block: B:58:0x012a */
    /* JADX WARN: Code duplicated, block: B:59:0x012d */
    /* JADX WARN: Code duplicated, block: B:61:0x0130 */
    /* JADX WARN: Code duplicated, block: B:62:0x0132 */
    /* JADX WARN: Code duplicated, block: B:64:0x013e */
    /* JADX WARN: Code duplicated, block: B:65:0x0145 */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 */
    /* JADX WARN: Code duplicated, block: B:72:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:74:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:76:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:81:0x01d2 */
    /* JADX WARN: Code duplicated, block: B:82:0x01dc */
    /* JADX WARN: Code duplicated, block: B:84:0x01e0 */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2 */
    /* JADX WARN: Code duplicated, block: B:87:0x01fa */
    /* JADX WARN: Code duplicated, block: B:89:0x020d */
    /* JADX WARN: Code duplicated, block: B:91:0x0214 */
    /* JADX WARN: Code duplicated, block: B:93:0x0218 */
    /* JADX WARN: Code duplicated, block: B:96:0x022d */
    /* JADX WARN: Code duplicated, block: B:99:0x0243 */
    public final void g(at2 at2Var, au3 au3Var) {
        boolean z;
        long j;
        e33 e33Var;
        long j2;
        boolean z2;
        at2 at2Var2;
        long j3;
        long j4;
        e33 e33Var2;
        int size;
        int i;
        xs2 xs2Var;
        long j5;
        long j6;
        long j7;
        at2 at2Var3;
        int i2;
        int i3;
        e33 e33Var3;
        xs2 xs2Var2;
        int i4;
        at2 at2Var4;
        IOException iOException;
        Uri uri;
        long size2;
        at2 at2Var5;
        IOException lt2Var;
        boolean z3;
        sw swVar;
        Iterator it;
        at2 at2Var6;
        zs2 zs2Var;
        long j8;
        long j9;
        Iterator it2;
        int size3;
        int size4;
        int size5;
        at2 at2Var7 = this.A;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.B = jElapsedRealtime;
        b91 b91Var = this.I;
        CopyOnWriteArrayList copyOnWriteArrayList = b91Var.B;
        if (at2Var7 != null) {
            long j10 = at2Var.k;
            long j11 = at2Var7.k;
            z = j10 > j11 || (j10 >= j11 && ((size3 = at2Var.r.size() - at2Var7.r.size()) == 0 ? (size4 = at2Var.s.size()) > (size5 = at2Var7.s.size()) || (size4 == size5 && at2Var.o && !at2Var7.o) : size3 > 0));
            j = at2Var.k;
            e33Var = at2Var.r;
            j2 = 0;
            if (z) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                z2 = true;
                if (at2Var.p) {
                    j6 = at2Var.h;
                } else {
                    at2Var2 = b91Var.I;
                    if (at2Var2 != null) {
                        j3 = at2Var2.h;
                    } else {
                        j3 = 0;
                    }
                    if (at2Var7 == null) {
                        long j12 = at2Var7.h;
                        j4 = at2Var7.k;
                        e33Var2 = at2Var7.r;
                        size = e33Var2.size();
                        i = (int) (j - j4);
                        if (i < e33Var2.size()) {
                            xs2Var = (xs2) e33Var2.get(i);
                        } else {
                            xs2Var = null;
                        }
                        if (xs2Var != null) {
                            j5 = ((ys2) xs2Var).B;
                        } else {
                            if (size == j - j4) {
                                j5 = at2Var7.u;
                            }
                            if (at2Var.i) {
                                i4 = at2Var.j;
                            } else {
                                at2Var3 = b91Var.I;
                                if (at2Var3 != null) {
                                    i2 = at2Var3.j;
                                } else {
                                    i2 = 0;
                                }
                                if (at2Var7 == null) {
                                    i3 = (int) (j - at2Var7.k);
                                    e33Var3 = at2Var7.r;
                                    if (i3 < e33Var3.size()) {
                                        xs2Var2 = (xs2) e33Var3.get(i3);
                                    } else {
                                        xs2Var2 = null;
                                    }
                                    if (xs2Var2 != null) {
                                        i2 = (at2Var7.j + ((ys2) xs2Var2).A) - ((ys2) ((xs2) e33Var.get(0))).A;
                                    }
                                }
                                i4 = i2;
                            }
                            iOException = null;
                            at2Var4 = new at2(at2Var.d, at2Var.a, at2Var.b, at2Var.e, at2Var.g, j7, true, i4, at2Var.k, at2Var.l, at2Var.m, at2Var.n, at2Var.c, at2Var.o, at2Var.p, at2Var.q, e33Var, at2Var.s, at2Var.v, at2Var.t, at2Var.w);
                        }
                        j6 = j12 + j5;
                    }
                    j7 = j3;
                    if (at2Var.i) {
                        i4 = at2Var.j;
                    } else {
                        at2Var3 = b91Var.I;
                        if (at2Var3 != null) {
                            i2 = at2Var3.j;
                        } else {
                            i2 = 0;
                        }
                        if (at2Var7 == null) {
                            i3 = (int) (j - at2Var7.k);
                            e33Var3 = at2Var7.r;
                            if (i3 < e33Var3.size()) {
                                xs2Var2 = (xs2) e33Var3.get(i3);
                            } else {
                                xs2Var2 = null;
                            }
                            if (xs2Var2 != null) {
                                i2 = (at2Var7.j + ((ys2) xs2Var2).A) - ((ys2) ((xs2) e33Var.get(0))).A;
                            }
                        }
                        i4 = i2;
                    }
                    iOException = null;
                    at2Var4 = new at2(at2Var.d, at2Var.a, at2Var.b, at2Var.e, at2Var.g, j7, true, i4, at2Var.k, at2Var.l, at2Var.m, at2Var.n, at2Var.c, at2Var.o, at2Var.p, at2Var.q, e33Var, at2Var.s, at2Var.v, at2Var.t, at2Var.w);
                }
                j7 = j6;
                if (at2Var.i) {
                    i4 = at2Var.j;
                } else {
                    at2Var3 = b91Var.I;
                    if (at2Var3 != null) {
                        i2 = at2Var3.j;
                    } else {
                        i2 = 0;
                    }
                    if (at2Var7 == null) {
                        i3 = (int) (j - at2Var7.k);
                        e33Var3 = at2Var7.r;
                        if (i3 < e33Var3.size()) {
                            xs2Var2 = (xs2) e33Var3.get(i3);
                        } else {
                            xs2Var2 = null;
                        }
                        if (xs2Var2 != null) {
                            i2 = (at2Var7.j + ((ys2) xs2Var2).A) - ((ys2) ((xs2) e33Var.get(0))).A;
                        }
                    }
                    i4 = i2;
                }
                iOException = null;
                at2Var4 = new at2(at2Var.d, at2Var.a, at2Var.b, at2Var.e, at2Var.g, j7, true, i4, at2Var.k, at2Var.l, at2Var.m, at2Var.n, at2Var.c, at2Var.o, at2Var.p, at2Var.q, e33Var, at2Var.s, at2Var.v, at2Var.t, at2Var.w);
            } else {
                if (at2Var.o) {
                    z2 = true;
                    at2Var4 = at2Var7;
                } else if (at2Var7.o) {
                    at2Var4 = at2Var7;
                    copyOnWriteArrayList = copyOnWriteArrayList;
                    iOException = null;
                    z2 = true;
                } else {
                    z2 = true;
                    at2Var4 = new at2(at2Var7.d, at2Var7.a, at2Var7.b, at2Var7.e, at2Var7.g, at2Var7.h, at2Var7.i, at2Var7.j, at2Var7.k, at2Var7.l, at2Var7.m, at2Var7.n, at2Var7.c, true, at2Var7.p, at2Var7.q, at2Var7.r, at2Var7.s, at2Var7.v, at2Var7.t, at2Var7.w);
                }
                iOException = null;
            }
            this.A = at2Var4;
            uri = this.x;
            if (at2Var4 != at2Var7) {
                this.G = iOException;
                this.C = jElapsedRealtime;
                if (uri.equals(b91Var.H)) {
                    if (b91Var.I == null) {
                        b91Var.J = !at2Var4.o;
                        b91Var.K = at2Var4.h;
                    }
                    b91Var.I = at2Var4;
                    b91Var.F.z(at2Var4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((jt2) it2.next()).a();
                }
            } else if (!at2Var4.o) {
                size2 = at2Var.k + ((long) at2Var.r.size());
                at2Var5 = this.A;
                if (size2 < at2Var5.k) {
                    lt2Var = new kt2();
                    z3 = z2;
                } else {
                    if (jElapsedRealtime - this.C > sq7.c0(at2Var5.m) * 3.5d) {
                        lt2Var = new lt2();
                    } else {
                        lt2Var = iOException;
                    }
                    z3 = false;
                }
                if (lt2Var != null) {
                    this.G = lt2Var;
                    swVar = new sw(z2 ? 1 : 0, 12, lt2Var);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((jt2) it.next()).b(uri, swVar, z3);
                    }
                }
            }
            at2Var6 = this.A;
            zs2Var = at2Var6.v;
            j8 = at2Var6.m;
            if (!zs2Var.e) {
                if (at2Var6 == at2Var7) {
                    j9 = at2Var6.n;
                    if (j9 != -9223372036854775807L) {
                        j2 = j9 / 2;
                    } else {
                        j8 /= 2;
                    }
                }
                this.D = (sq7.c0(j2) + jElapsedRealtime) - au3Var.e;
                if (this.A.o) {
                }
                if (!uri.equals(b91Var.H) || this.H) {
                    f(b());
                }
                return;
            }
            if (at2Var6 == at2Var7) {
                j8 /= 2;
            }
            j2 = j8;
            this.D = (sq7.c0(j2) + jElapsedRealtime) - au3Var.e;
            if (this.A.o) {
                if (uri.equals(b91Var.H)) {
                }
                f(b());
            }
        }
        at2Var.getClass();
        j = at2Var.k;
        e33Var = at2Var.r;
        j2 = 0;
        if (z) {
            if (at2Var.o) {
                z2 = true;
                at2Var4 = at2Var7;
            } else if (at2Var7.o) {
                at2Var4 = at2Var7;
                copyOnWriteArrayList = copyOnWriteArrayList;
                iOException = null;
                z2 = true;
            } else {
                z2 = true;
                at2Var4 = new at2(at2Var7.d, at2Var7.a, at2Var7.b, at2Var7.e, at2Var7.g, at2Var7.h, at2Var7.i, at2Var7.j, at2Var7.k, at2Var7.l, at2Var7.m, at2Var7.n, at2Var7.c, true, at2Var7.p, at2Var7.q, at2Var7.r, at2Var7.s, at2Var7.v, at2Var7.t, at2Var7.w);
            }
            iOException = null;
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList;
            z2 = true;
            if (at2Var.p) {
                j6 = at2Var.h;
            } else {
                at2Var2 = b91Var.I;
                if (at2Var2 != null) {
                    j3 = at2Var2.h;
                } else {
                    j3 = 0;
                }
                if (at2Var7 == null) {
                    long j13 = at2Var7.h;
                    j4 = at2Var7.k;
                    e33Var2 = at2Var7.r;
                    size = e33Var2.size();
                    i = (int) (j - j4);
                    if (i < e33Var2.size()) {
                        xs2Var = (xs2) e33Var2.get(i);
                    } else {
                        xs2Var = null;
                    }
                    if (xs2Var != null) {
                        j5 = ((ys2) xs2Var).B;
                    } else {
                        if (size == j - j4) {
                            j5 = at2Var7.u;
                        }
                        if (at2Var.i) {
                            i4 = at2Var.j;
                        } else {
                            at2Var3 = b91Var.I;
                            if (at2Var3 != null) {
                                i2 = at2Var3.j;
                            } else {
                                i2 = 0;
                            }
                            if (at2Var7 == null) {
                                i3 = (int) (j - at2Var7.k);
                                e33Var3 = at2Var7.r;
                                if (i3 < e33Var3.size()) {
                                    xs2Var2 = (xs2) e33Var3.get(i3);
                                } else {
                                    xs2Var2 = null;
                                }
                                if (xs2Var2 != null) {
                                    i2 = (at2Var7.j + ((ys2) xs2Var2).A) - ((ys2) ((xs2) e33Var.get(0))).A;
                                }
                            }
                            i4 = i2;
                        }
                        iOException = null;
                        at2Var4 = new at2(at2Var.d, at2Var.a, at2Var.b, at2Var.e, at2Var.g, j7, true, i4, at2Var.k, at2Var.l, at2Var.m, at2Var.n, at2Var.c, at2Var.o, at2Var.p, at2Var.q, e33Var, at2Var.s, at2Var.v, at2Var.t, at2Var.w);
                    }
                    j6 = j13 + j5;
                }
                j7 = j3;
                if (at2Var.i) {
                    i4 = at2Var.j;
                } else {
                    at2Var3 = b91Var.I;
                    if (at2Var3 != null) {
                        i2 = at2Var3.j;
                    } else {
                        i2 = 0;
                    }
                    if (at2Var7 == null) {
                        i3 = (int) (j - at2Var7.k);
                        e33Var3 = at2Var7.r;
                        if (i3 < e33Var3.size()) {
                            xs2Var2 = (xs2) e33Var3.get(i3);
                        } else {
                            xs2Var2 = null;
                        }
                        if (xs2Var2 != null) {
                            i2 = (at2Var7.j + ((ys2) xs2Var2).A) - ((ys2) ((xs2) e33Var.get(0))).A;
                        }
                    }
                    i4 = i2;
                }
                iOException = null;
                at2Var4 = new at2(at2Var.d, at2Var.a, at2Var.b, at2Var.e, at2Var.g, j7, true, i4, at2Var.k, at2Var.l, at2Var.m, at2Var.n, at2Var.c, at2Var.o, at2Var.p, at2Var.q, e33Var, at2Var.s, at2Var.v, at2Var.t, at2Var.w);
            }
            j7 = j6;
            if (at2Var.i) {
                i4 = at2Var.j;
            } else {
                at2Var3 = b91Var.I;
                if (at2Var3 != null) {
                    i2 = at2Var3.j;
                } else {
                    i2 = 0;
                }
                if (at2Var7 == null) {
                    i3 = (int) (j - at2Var7.k);
                    e33Var3 = at2Var7.r;
                    if (i3 < e33Var3.size()) {
                        xs2Var2 = (xs2) e33Var3.get(i3);
                    } else {
                        xs2Var2 = null;
                    }
                    if (xs2Var2 != null) {
                        i2 = (at2Var7.j + ((ys2) xs2Var2).A) - ((ys2) ((xs2) e33Var.get(0))).A;
                    }
                }
                i4 = i2;
            }
            iOException = null;
            at2Var4 = new at2(at2Var.d, at2Var.a, at2Var.b, at2Var.e, at2Var.g, j7, true, i4, at2Var.k, at2Var.l, at2Var.m, at2Var.n, at2Var.c, at2Var.o, at2Var.p, at2Var.q, e33Var, at2Var.s, at2Var.v, at2Var.t, at2Var.w);
        }
        this.A = at2Var4;
        uri = this.x;
        if (at2Var4 != at2Var7) {
            this.G = iOException;
            this.C = jElapsedRealtime;
            if (uri.equals(b91Var.H)) {
                if (b91Var.I == null) {
                    b91Var.J = !at2Var4.o;
                    b91Var.K = at2Var4.h;
                }
                b91Var.I = at2Var4;
                b91Var.F.z(at2Var4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((jt2) it2.next()).a();
            }
        } else if (!at2Var4.o) {
            size2 = at2Var.k + ((long) at2Var.r.size());
            at2Var5 = this.A;
            if (size2 < at2Var5.k) {
                lt2Var = new kt2();
                z3 = z2;
            } else {
                if (jElapsedRealtime - this.C > sq7.c0(at2Var5.m) * 3.5d) {
                    lt2Var = new lt2();
                } else {
                    lt2Var = iOException;
                }
                z3 = false;
            }
            if (lt2Var != null) {
                this.G = lt2Var;
                swVar = new sw(z2 ? 1 : 0, 12, lt2Var);
                it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((jt2) it.next()).b(uri, swVar, z3);
                }
            }
        }
        at2Var6 = this.A;
        zs2Var = at2Var6.v;
        j8 = at2Var6.m;
        if (!zs2Var.e) {
            if (at2Var6 == at2Var7) {
                j9 = at2Var6.n;
                if (j9 != -9223372036854775807L) {
                    j2 = j9 / 2;
                } else {
                    j8 /= 2;
                }
            }
            this.D = (sq7.c0(j2) + jElapsedRealtime) - au3Var.e;
            if (this.A.o) {
                if (uri.equals(b91Var.H)) {
                }
                f(b());
            }
        }
        if (at2Var6 == at2Var7) {
            j8 /= 2;
        }
        j2 = j8;
        this.D = (sq7.c0(j2) + jElapsedRealtime) - au3Var.e;
        if (this.A.o) {
            if (uri.equals(b91Var.H)) {
            }
            f(b());
        }
    }

    @Override // defpackage.gu3
    public final void j(iu3 iu3Var, long j, long j2) {
        d15 d15Var = (d15) iu3Var;
        ft2 ft2Var = (ft2) d15Var.C;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        au3 au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        if (ft2Var instanceof at2) {
            g((at2) ft2Var, au3Var);
            this.I.C.H(au3Var, 4);
        } else {
            b15 b15VarB = b15.b("Loaded playlist has unexpected type.", null);
            this.G = b15VarB;
            this.I.C.K(au3Var, 4, b15VarB, true);
        }
        this.I.z.getClass();
    }

    @Override // defpackage.gu3
    public final void m(iu3 iu3Var, long j, long j2, int i) {
        au3 au3Var;
        d15 d15Var = (d15) iu3Var;
        if (i == 0) {
            long j3 = d15Var.x;
            au3Var = new au3(d15Var.y, j);
        } else {
            long j4 = d15Var.x;
            f31 f31Var = d15Var.y;
            h07 h07Var = d15Var.A;
            au3Var = new au3(f31Var, h07Var.z, h07Var.A, j, j2, h07Var.y);
        }
        this.I.C.M(au3Var, d15Var.z, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // defpackage.gu3
    public final x53 w(iu3 iu3Var, long j, long j2, IOException iOException, int i) {
        d15 d15Var = (d15) iu3Var;
        long j3 = d15Var.x;
        int i2 = d15Var.z;
        f31 f31Var = d15Var.y;
        h07 h07Var = d15Var.A;
        Uri uri = h07Var.z;
        au3 au3Var = new au3(f31Var, uri, h07Var.A, j, j2, h07Var.y);
        boolean z = uri.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof gt2;
        x53 x53Var = t58.C;
        b91 b91Var = this.I;
        if (z || z2) {
            int i3 = iOException instanceof av2 ? ((av2) iOException).z : Integer.MAX_VALUE;
            if (z2 || i3 == 400 || i3 == 503) {
                this.D = SystemClock.elapsedRealtime();
                c(false);
                qi2 qi2Var = b91Var.C;
                String str = sq7.a;
                qi2Var.K(au3Var, i2, iOException, true);
                return x53Var;
            }
        }
        sw swVar = new sw(i, 12, iOException);
        Iterator it = b91Var.B.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((jt2) it.next()).b(this.x, swVar, false);
        }
        wo4 wo4Var = b91Var.z;
        if (z3) {
            wo4Var.getClass();
            long jU = wo4.u(swVar);
            x53Var = jU != -9223372036854775807L ? new x53(0, jU, false) : t58.D;
        }
        boolean zA = x53Var.a();
        b91Var.C.K(au3Var, i2, iOException, !zA);
        if (!zA) {
            wo4Var.getClass();
        }
        return x53Var;
    }
}
