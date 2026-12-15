package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ga1 implements y84 {
    public final ea1 a;
    public t21 b;
    public v60 c;
    public wo4 d;
    public final long e;
    public final long f;
    public final long g;
    public final float h;
    public final float i;
    public boolean j;

    public ga1(s58 s58Var, r81 r81Var) {
        this.b = s58Var;
        v60 v60Var = new v60(21);
        this.c = v60Var;
        ea1 ea1Var = new ea1(r81Var, v60Var);
        this.a = ea1Var;
        if (s58Var != ea1Var.d) {
            ea1Var.d = s58Var;
            ea1Var.b.clear();
            ea1Var.c.clear();
        }
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -9223372036854775807L;
        this.h = -3.4028235E38f;
        this.i = -3.4028235E38f;
        this.j = true;
    }

    public static y84 f(Class cls, t21 t21Var) {
        try {
            return (y84) cls.getConstructor(t21.class).newInstance(t21Var);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public final void a(v60 v60Var) {
        this.c = v60Var;
        ea1 ea1Var = this.a;
        ea1Var.f = v60Var;
        r81 r81Var = ea1Var.a;
        synchronized (r81Var) {
            r81Var.z = v60Var;
        }
        Iterator it = ea1Var.c.values().iterator();
        while (it.hasNext()) {
            ((y84) it.next()).a(v60Var);
        }
    }

    public final void b() {
        ea1 ea1Var = this.a;
        ea1Var.getClass();
        synchronized (ea1Var.a) {
        }
    }

    public final void c(boolean z) {
        this.j = z;
        ea1 ea1Var = this.a;
        ea1Var.e = z;
        r81 r81Var = ea1Var.a;
        synchronized (r81Var) {
            r81Var.y = z;
        }
        Iterator it = ea1Var.c.values().iterator();
        while (it.hasNext()) {
            ((y84) it.next()).c(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b94 d(y54 y54Var) {
        int iH;
        int i;
        k81 k81VarX;
        an1 an1Var;
        List list;
        long j;
        Uri uri;
        String str;
        n54 n54Var;
        String str2;
        y54 y54Var2 = y54Var;
        y54Var2.b.getClass();
        String scheme = y54Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean zEquals = Objects.equals(y54Var2.b.b, "application/x-image-uri");
        u54 u54Var = y54Var2.b;
        if (zEquals) {
            long j2 = u54Var.h;
            String str3 = sq7.a;
            throw null;
        }
        Uri uri2 = u54Var.a;
        String str4 = u54Var.b;
        boolean z = true;
        if (str4 != null) {
            switch (str4) {
                case "application/x-mpegURL":
                    iH = 2;
                    break;
                case "application/vnd.ms-sstr+xml":
                    iH = 1;
                    break;
                case "application/dash+xml":
                    iH = 0;
                    break;
                case "application/x-rtsp":
                    iH = 3;
                    break;
                default:
                    iH = 4;
                    break;
            }
        } else {
            iH = sq7.H(uri2);
        }
        if (y54Var2.b.h != -9223372036854775807L) {
            r81 r81Var = this.a.a;
            synchronized (r81Var) {
                r81Var.A = 1;
            }
            r81 r81Var2 = this.a.a;
            synchronized (r81Var2) {
                r81Var2.B = 1;
            }
        }
        try {
            y84 y84VarA = this.a.a(iH);
            s54 s54VarA = y54Var2.c.a();
            t54 t54Var = y54Var2.c;
            if (t54Var.a == -9223372036854775807L) {
                s54VarA.a = this.e;
            }
            if (t54Var.d == -3.4028235E38f) {
                s54VarA.d = this.h;
            }
            if (t54Var.e == -3.4028235E38f) {
                s54VarA.e = this.i;
            }
            if (t54Var.b == -9223372036854775807L) {
                s54VarA.b = this.f;
            }
            if (t54Var.c == -9223372036854775807L) {
                s54VarA.c = this.g;
            }
            t54 t54Var2 = new t54(s54VarA);
            if (t54Var2.equals(y54Var2.c)) {
                z = true;
                i = 0;
            } else {
                jj2 jj2Var = new jj2();
                List list2 = Collections.EMPTY_LIST;
                e33 e33Var = g06.B;
                v54 v54Var = v54.d;
                q54 q54Var = y54Var2.e;
                o54 o54Var = new o54();
                o54Var.a = ((p54) q54Var).b;
                o54Var.b = ((p54) q54Var).d;
                o54Var.c = ((p54) q54Var).e;
                o54Var.d = ((p54) q54Var).f;
                o54Var.e = ((p54) q54Var).g;
                o54Var.f = ((p54) q54Var).h;
                String str5 = y54Var2.a;
                d64 d64Var = y54Var2.d;
                y54Var2.c.a();
                v54 v54Var2 = y54Var2.f;
                u54 u54Var2 = y54Var2.b;
                if (u54Var2 != null) {
                    String str6 = u54Var2.f;
                    String str7 = u54Var2.b;
                    Uri uri3 = u54Var2.a;
                    List list3 = u54Var2.e;
                    e33Var = u54Var2.g;
                    i = 0;
                    r54 r54Var = u54Var2.c;
                    jj2 jj2VarA = r54Var != null ? r54Var.a() : new jj2();
                    n54 n54Var2 = u54Var2.d;
                    j = u54Var2.h;
                    jj2Var = jj2VarA;
                    n54Var = n54Var2;
                    str = str7;
                    uri = uri3;
                    list = list3;
                    str2 = str6;
                } else {
                    i = 0;
                    list = list2;
                    j = -9223372036854775807L;
                    uri = null;
                    str = null;
                    n54Var = null;
                    str2 = null;
                }
                e33 e33Var2 = e33Var;
                s54 s54VarA2 = t54Var2.a();
                t78.s((((Uri) jj2Var.e) == null || ((UUID) jj2Var.d) != null) ? 1 : i);
                u54 u54Var3 = uri != null ? new u54(uri, str, ((UUID) jj2Var.d) != null ? new r54(jj2Var) : null, n54Var, list, str2, e33Var2, j) : null;
                if (str5 == null) {
                    str5 = "";
                }
                String str8 = str5;
                q54 q54Var2 = new q54(o54Var);
                t54 t54Var3 = new t54(s54VarA2);
                if (d64Var == null) {
                    d64Var = d64.K;
                }
                y54Var2 = new y54(str8, q54Var2, u54Var3, t54Var3, d64Var, v54Var2);
            }
            b94 b94VarD = y84VarA.d(y54Var2);
            e33 e33Var3 = y54Var2.b.g;
            if (!e33Var3.isEmpty()) {
                b94[] b94VarArr = new b94[e33Var3.size() + 1];
                b94VarArr[i] = b94VarD;
                for (int i2 = i; i2 < e33Var3.size(); i2++) {
                    if (this.j) {
                        te2 te2Var = new te2();
                        te2Var.m = je4.p(((x54) e33Var3.get(i2)).b);
                        te2Var.d = ((x54) e33Var3.get(i2)).c;
                        te2Var.e = ((x54) e33Var3.get(i2)).d;
                        te2Var.f = ((x54) e33Var3.get(i2)).e;
                        te2Var.b = ((x54) e33Var3.get(i2)).f;
                        te2Var.a = ((x54) e33Var3.get(i2)).g;
                        ue2 ue2Var = new ue2(te2Var);
                        m60 m60Var = new m60(this, 5, ue2Var);
                        t21 t21Var = this.b;
                        k84 k84Var = new k84(7, m60Var);
                        Object obj = new Object();
                        wo4 wo4Var = new wo4(20);
                        if (this.c.e(ue2Var)) {
                            te2 te2VarA = ue2Var.a();
                            te2VarA.m = je4.p("application/x-media3-cues");
                            te2VarA.j = ue2Var.n;
                            te2VarA.K = this.c.o(ue2Var);
                            ue2Var = new ue2(te2VarA);
                        }
                        ue2 ue2Var2 = ue2Var;
                        wo4 wo4Var2 = this.d;
                        wo4 wo4Var3 = wo4Var2 != null ? wo4Var2 : wo4Var;
                        int i3 = i2 + 1;
                        String string = ((x54) e33Var3.get(i2)).a.toString();
                        o54 o54Var2 = new o54();
                        jj2 jj2Var2 = new jj2();
                        List list4 = Collections.EMPTY_LIST;
                        g06 g06Var = g06.B;
                        s54 s54Var = new s54();
                        v54 v54Var3 = v54.d;
                        Uri uri4 = string == null ? null : Uri.parse(string);
                        t78.s((((Uri) jj2Var2.e) == null || ((UUID) jj2Var2.d) != null) ? z : i);
                        u54 u54Var4 = uri4 != null ? new u54(uri4, null, ((UUID) jj2Var2.d) != null ? new r54(jj2Var2) : null, null, list4, null, g06Var, -9223372036854775807L) : null;
                        y54 y54Var3 = new y54("", new q54(o54Var2), u54Var4, new t54(s54Var), d64.K, v54Var3);
                        u54Var4.getClass();
                        y54Var3.b.getClass();
                        r54 r54Var2 = y54Var3.b.c;
                        if (r54Var2 == null) {
                            an1Var = an1.a;
                        } else {
                            synchronized (obj) {
                                try {
                                    k81VarX = !r54Var2.equals(null) ? t58.x(r54Var2) : null;
                                    k81VarX.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            an1Var = k81VarX;
                        }
                        b94VarArr[i3] = new vc5(y54Var3, t21Var, k84Var, an1Var, wo4Var3, 1048576, ue2Var2);
                    } else {
                        t21 t21Var2 = this.b;
                        t21Var2.getClass();
                        wo4 wo4Var4 = new wo4(20);
                        wo4 wo4Var5 = this.d;
                        if (wo4Var5 != null) {
                            wo4Var4 = wo4Var5;
                        }
                        b94VarArr[i2 + 1] = new tq6((x54) e33Var3.get(i2), t21Var2, wo4Var4);
                    }
                }
                b94VarD = new mc4(b94VarArr);
            }
            q54 q54Var3 = y54Var2.e;
            if (((p54) q54Var3).b != 0 || ((p54) q54Var3).d != Long.MIN_VALUE || ((p54) q54Var3).f) {
                qj0 qj0Var = new qj0(b94VarD);
                long j3 = ((p54) q54Var3).b;
                t78.g(j3 >= 0 ? z : i);
                t78.s(!qj0Var.h);
                qj0Var.b = j3;
                long j4 = ((p54) q54Var3).d;
                t78.s(!qj0Var.h);
                qj0Var.c = j4;
                boolean z2 = !((p54) q54Var3).g;
                t78.s(!qj0Var.h);
                qj0Var.d = z2;
                boolean z3 = ((p54) q54Var3).e;
                t78.s(!qj0Var.h);
                qj0Var.e = z3;
                boolean z4 = ((p54) q54Var3).f;
                t78.s(!qj0Var.h);
                qj0Var.f = z4;
                boolean z5 = ((p54) q54Var3).h;
                t78.s(!qj0Var.h);
                qj0Var.g = z5;
                qj0Var.h = z;
                b94VarD = new tj0(qj0Var);
            }
            y54Var2.b.getClass();
            if (y54Var2.b.d == null) {
                return b94VarD;
            }
            q40.I("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return b94VarD;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public final /* bridge */ /* synthetic */ y84 e(wo4 wo4Var) {
        g(wo4Var);
        return this;
    }

    public final void g(wo4 wo4Var) {
        t78.o(wo4Var, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.d = wo4Var;
        ea1 ea1Var = this.a;
        ea1Var.g = wo4Var;
        Iterator it = ea1Var.c.values().iterator();
        while (it.hasNext()) {
            ((y84) it.next()).e(wo4Var);
        }
    }

    public ga1(Context context, r81 r81Var) {
        this(new s58(context, 10), r81Var);
    }

    public ga1(Context context) {
        this(new s58(context, 10), new r81());
    }
}
