package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ha0 implements w63 {
    public final /* synthetic */ int a;
    public final Object b;

    public ha0(ReactApplicationContext reactApplicationContext) {
        this.a = 3;
        this.b = new WeakReference(reactApplicationContext);
    }

    public static m46 b(sa6 sa6Var) {
        Charset charsetForName;
        ArrayList arrayList = new ArrayList(20);
        sa6Var.getClass();
        Pattern pattern = t94.d;
        t94 t94VarM = ej2.m("text/plain");
        Charset charset = qf0.a;
        String strA = t94VarM.a("charset");
        if (strA == null) {
            charsetForName = null;
        } else {
            try {
                charsetForName = Charset.forName(strA);
            } catch (IllegalArgumentException unused) {
                charsetForName = null;
            }
        }
        if (charsetForName == null) {
            try {
                t94VarM = ej2.m(t94VarM + "; charset=utf-8");
            } catch (IllegalArgumentException unused2) {
                t94VarM = null;
            }
        } else {
            charset = charsetForName;
        }
        t94 t94Var = t94VarM;
        v50 v50Var = new v50();
        charset.getClass();
        if (14 > "File not found".length()) {
            StringBuilder sbL = d37.l("endIndex > string.length: ", 14, " > ");
            sbL.append("File not found".length());
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        if (charset.equals(qf0.a)) {
            v50Var.K0(0, 14, "File not found");
        } else {
            byte[] bytes = "File not found".substring(0, 14).getBytes(charset);
            bytes.getClass();
            v50Var.write(bytes, 0, bytes.length);
        }
        return new m46(sa6Var, vg5.z, "File not found", 404, null, new fr2((String[]) arrayList.toArray(new String[0])), new wv5(t94Var, v50Var.y, v50Var, 1), null, null, null, 0L, 0L, null);
    }

    public static int e(m46 m46Var, int i) {
        String strA = m46Var.C.a("Retry-After");
        if (strA == null) {
            strA = null;
        }
        if (strA == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strA).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strA);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:306:0x06ff */
    /* JADX WARN: Code duplicated, block: B:335:0x0776 */
    /* JADX WARN: Code duplicated, block: B:336:0x0778 */
    /* JADX WARN: Code duplicated, block: B:337:0x077c */
    /* JADX WARN: Code duplicated, block: B:338:0x077e */
    /* JADX WARN: Code duplicated, block: B:340:0x0783 */
    /* JADX WARN: Code duplicated, block: B:341:0x0785 */
    /* JADX WARN: Code duplicated, block: B:343:0x07ab */
    /* JADX WARN: Code duplicated, block: B:353:0x07de */
    /* JADX WARN: Code duplicated, block: B:423:0x09bd */
    /* JADX WARN: Code duplicated, block: B:440:0x0a0a */
    /* JADX WARN: Code duplicated, block: B:462:0x0a92 */
    /* JADX WARN: Code duplicated, block: B:464:0x0aa1 */
    /* JADX WARN: Code duplicated, block: B:509:0x0ac1 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w63
    public final m46 a(vv5 vv5Var) throws w22 {
        m46 m46Var;
        int i;
        long j;
        long time;
        Date dateA;
        Date dateA2;
        Date dateA3;
        String str;
        String str2;
        String str3;
        be1 be1Var;
        long j2;
        long time2;
        String string;
        String str4;
        String str5;
        be1 be1Var2;
        int i2;
        hb hbVar;
        o46 o46Var;
        m46 m46VarA;
        String str6;
        hb hbVar2;
        m46 m46VarA2;
        cj2 cj2VarP;
        cj2 cj2VarP2;
        o46 o46Var2;
        m46 m46Var2;
        boolean z;
        o46 o46Var3;
        t94 t94VarM;
        m46 m46Var3;
        sa6 sa6Var;
        t94 t94VarM2;
        m46 m46VarB;
        boolean z2;
        SSLSocketFactory sSLSocketFactory;
        uv4 uv4Var;
        he0 he0Var;
        switch (this.a) {
            case BinaryTag.BOOLEAN /* 0 */:
                x90 x90Var = (x90) this.b;
                if (x90Var != null) {
                    sa6 sa6Var2 = vv5Var.e;
                    sa6Var2.getClass();
                    jv2 jv2Var = (jv2) sa6Var2.y;
                    try {
                        cj1 cj1VarQ = x90Var.x.q(ve2.q(jv2Var));
                        if (cj1VarQ == null) {
                            m46Var2 = null;
                        } else {
                            try {
                                v90 v90Var = new v90((at6) cj1VarQ.z.get(0));
                                fr2 fr2Var = v90Var.b;
                                String str7 = v90Var.c;
                                jv2 jv2Var2 = v90Var.a;
                                fr2 fr2Var2 = v90Var.g;
                                String strA = fr2Var2.a("Content-Type");
                                String strA2 = fr2Var2.a("Content-Length");
                                nc1 nc1Var = new nc1(5);
                                jv2Var2.getClass();
                                nc1Var.y = jv2Var2;
                                nc1Var.m(str7, null);
                                fr2Var.getClass();
                                nc1Var.A = fr2Var.c();
                                sa6 sa6VarC = nc1Var.c();
                                new ArrayList(20);
                                vg5 vg5Var = v90Var.d;
                                vg5Var.getClass();
                                int i3 = v90Var.e;
                                String str8 = v90Var.f;
                                str8.getClass();
                                rr5 rr5VarC = fr2Var2.c();
                                u90 u90Var = new u90(cj1VarQ, strA, strA2);
                                sq2 sq2Var = v90Var.h;
                                long j3 = v90Var.i;
                                long j4 = v90Var.j;
                                if (i3 < 0) {
                                    of7.g(pa3.g(i3, "code < 0: "));
                                    return null;
                                }
                                fr2 fr2VarK = rr5VarC.K();
                                m46Var2 = new m46(sa6VarC, vg5Var, str8, i3, sq2Var, fr2VarK, u90Var, null, null, null, j3, j4, null);
                                if (jv2Var2.equals(jv2Var) && str7.equals((String) sa6Var2.z)) {
                                    Set setE = ve2.E(fr2VarK);
                                    if (!setE.isEmpty()) {
                                        Iterator it = setE.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String str9 = (String) it.next();
                                                if (!fr2Var.g(str9).equals(((fr2) sa6Var2.A).g(str9))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                o46 o46Var4 = m46Var2.D;
                                if (o46Var4 != null) {
                                    rq7.c(o46Var4);
                                }
                                m46Var2 = null;
                            } catch (IOException unused) {
                                rq7.c(cj1VarQ);
                            }
                        }
                    } catch (IOException unused2) {
                    }
                    m46Var = m46Var2;
                } else {
                    m46Var = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                sa6 sa6Var3 = vv5Var.e;
                sa6Var3.getClass();
                if (m46Var != null) {
                    j = m46Var.H;
                    time = m46Var.I;
                    fr2 fr2Var3 = m46Var.C;
                    int size = fr2Var3.size();
                    int i4 = 0;
                    dateA = null;
                    dateA2 = null;
                    dateA3 = null;
                    str = null;
                    str2 = null;
                    str3 = null;
                    int iX = -1;
                    while (i4 < size) {
                        String strB = fr2Var3.b(i4);
                        String strF = fr2Var3.f(i4);
                        long j5 = jCurrentTimeMillis;
                        if (u17.b0(strB, "Date", true)) {
                            dateA3 = s41.a(strF);
                            str3 = strF;
                        } else if (u17.b0(strB, "Expires", true)) {
                            dateA = s41.a(strF);
                        } else if (u17.b0(strB, "Last-Modified", true)) {
                            dateA2 = s41.a(strF);
                            str2 = strF;
                        } else if (u17.b0(strB, "ETag", true)) {
                            str = strF;
                        } else if (u17.b0(strB, "Age", true)) {
                            iX = rq7.x(-1, strF);
                        }
                        i4++;
                        jCurrentTimeMillis = j5;
                    }
                    i = iX;
                } else {
                    i = -1;
                    j = 0;
                    time = 0;
                    dateA = null;
                    dateA2 = null;
                    dateA3 = null;
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                long j6 = jCurrentTimeMillis;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (m46Var == null) {
                    be1Var = new be1(sa6Var3, 7, null);
                } else {
                    jv2 jv2Var3 = (jv2) sa6Var3.y;
                    fr2 fr2Var4 = (fr2) sa6Var3.A;
                    if (!(jv2Var3.j && m46Var.B == null) && tn2.q(m46Var, sa6Var3)) {
                        aa0 aa0VarC = (aa0) sa6Var3.D;
                        if (aa0VarC == null) {
                            int i5 = aa0.n;
                            aa0VarC = ej2.C((fr2) sa6Var3.A);
                            sa6Var3.D = aa0VarC;
                        }
                        if (!aa0VarC.a && fr2Var4.a("If-Modified-Since") == null && fr2Var4.a("If-None-Match") == null) {
                            aa0 aa0VarE = m46Var.e();
                            long jMax = dateA3 != null ? Math.max(0L, time - dateA3.getTime()) : 0L;
                            if (i != -1) {
                                jMax = Math.max(jMax, timeUnit.toMillis(i));
                            }
                            long j7 = jMax + (time - j) + (j6 - time);
                            int i6 = m46Var.e().c;
                            if (i6 != -1) {
                                time2 = timeUnit.toMillis(i6);
                                j2 = 0;
                            } else if (dateA != null) {
                                if (dateA3 != null) {
                                    time = dateA3.getTime();
                                }
                                time2 = dateA.getTime() - time;
                                if (time2 <= 0) {
                                    time2 = 0;
                                }
                                j2 = 0;
                            } else if (dateA2 == null) {
                                j2 = 0;
                                time2 = j2;
                            } else {
                                List list = ((jv2) m46Var.x.y).g;
                                if (list == null) {
                                    string = null;
                                } else {
                                    StringBuilder sb = new StringBuilder();
                                    wo4.B(sb, list);
                                    string = sb.toString();
                                }
                                if (string == null) {
                                    long time3 = (dateA3 != null ? dateA3.getTime() : j) - dateA2.getTime();
                                    j2 = 0;
                                    if (time3 > 0) {
                                        time2 = time3 / 10;
                                    } else {
                                        time2 = j2;
                                    }
                                } else {
                                    j2 = 0;
                                    time2 = j2;
                                }
                            }
                            int i7 = aa0VarC.c;
                            if (i7 != -1) {
                                time2 = Math.min(time2, timeUnit.toMillis(i7));
                            }
                            int i8 = aa0VarC.i;
                            long millis = i8 != -1 ? timeUnit.toMillis(i8) : j2;
                            long millis2 = (aa0VarE.g || (i2 = aa0VarC.h) == -1) ? j2 : timeUnit.toMillis(i2);
                            if (!aa0VarE.a) {
                                long j8 = j7 + millis;
                                if (j8 < millis2 + time2) {
                                    k46 k46VarP = m46Var.p();
                                    if (j8 >= time2) {
                                        k46VarP.f.G("Warning", "110 HttpURLConnection \"Response is stale\"");
                                    }
                                    if (j7 > 86400000 && m46Var.e().c == -1 && dateA == null) {
                                        k46VarP.f.G("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                    }
                                    be1Var2 = new be1(null, 7, k46VarP.a());
                                    be1Var = be1Var2;
                                } else if (str != null) {
                                    str5 = "If-None-Match";
                                    str4 = str;
                                    rr5 rr5VarC2 = fr2Var4.c();
                                    str4.getClass();
                                    rr5VarC2.I(str5, str4);
                                    nc1 nc1VarS0 = sa6Var3.s0();
                                    nc1VarS0.A = rr5VarC2.K().c();
                                    be1Var2 = new be1(nc1VarS0.c(), 7, m46Var);
                                    be1Var = be1Var2;
                                } else if (dateA2 != null) {
                                    str4 = str2;
                                    str5 = "If-Modified-Since";
                                    rr5 rr5VarC3 = fr2Var4.c();
                                    str4.getClass();
                                    rr5VarC3.I(str5, str4);
                                    nc1 nc1VarS1 = sa6Var3.s0();
                                    nc1VarS1.A = rr5VarC3.K().c();
                                    be1Var2 = new be1(nc1VarS1.c(), 7, m46Var);
                                    be1Var = be1Var2;
                                } else if (dateA3 != null) {
                                    str4 = str3;
                                    str5 = "If-Modified-Since";
                                    rr5 rr5VarC4 = fr2Var4.c();
                                    str4.getClass();
                                    rr5VarC4.I(str5, str4);
                                    nc1 nc1VarS2 = sa6Var3.s0();
                                    nc1VarS2.A = rr5VarC4.K().c();
                                    be1Var2 = new be1(nc1VarS2.c(), 7, m46Var);
                                    be1Var = be1Var2;
                                } else {
                                    be1Var = new be1(sa6Var3, 7, null);
                                }
                            } else if (str != null) {
                                str5 = "If-None-Match";
                                str4 = str;
                                rr5 rr5VarC5 = fr2Var4.c();
                                str4.getClass();
                                rr5VarC5.I(str5, str4);
                                nc1 nc1VarS3 = sa6Var3.s0();
                                nc1VarS3.A = rr5VarC5.K().c();
                                be1Var2 = new be1(nc1VarS3.c(), 7, m46Var);
                                be1Var = be1Var2;
                            } else if (dateA2 != null) {
                                str4 = str2;
                                str5 = "If-Modified-Since";
                                rr5 rr5VarC6 = fr2Var4.c();
                                str4.getClass();
                                rr5VarC6.I(str5, str4);
                                nc1 nc1VarS4 = sa6Var3.s0();
                                nc1VarS4.A = rr5VarC6.K().c();
                                be1Var2 = new be1(nc1VarS4.c(), 7, m46Var);
                                be1Var = be1Var2;
                            } else if (dateA3 != null) {
                                str4 = str3;
                                str5 = "If-Modified-Since";
                                rr5 rr5VarC7 = fr2Var4.c();
                                str4.getClass();
                                rr5VarC7.I(str5, str4);
                                nc1 nc1VarS5 = sa6Var3.s0();
                                nc1VarS5.A = rr5VarC7.K().c();
                                be1Var2 = new be1(nc1VarS5.c(), 7, m46Var);
                                be1Var = be1Var2;
                            } else {
                                be1Var = new be1(sa6Var3, 7, null);
                            }
                        } else {
                            be1Var = new be1(sa6Var3, 7, null);
                        }
                    } else {
                        be1Var = new be1(sa6Var3, 7, null);
                    }
                }
                if (((sa6) be1Var.y) == null) {
                    hbVar = null;
                } else {
                    aa0 aa0VarC2 = (aa0) sa6Var3.D;
                    if (aa0VarC2 == null) {
                        int i9 = aa0.n;
                        aa0VarC2 = ej2.C((fr2) sa6Var3.A);
                        sa6Var3.D = aa0VarC2;
                    }
                    if (aa0VarC2.j) {
                        hbVar = null;
                        be1Var = new be1(null, 7, null);
                    } else {
                        hbVar = null;
                    }
                }
                sa6 sa6Var4 = (sa6) be1Var.y;
                m46 m46Var4 = (m46) be1Var.z;
                x90 x90Var2 = (x90) this.b;
                if (x90Var2 != null) {
                    synchronized (x90Var2) {
                    }
                }
                if (m46Var != null && m46Var4 == null && (o46Var2 = m46Var.D) != null) {
                    rq7.c(o46Var2);
                }
                if (sa6Var4 == null && m46Var4 == null) {
                    ArrayList arrayList = new ArrayList(20);
                    sa6 sa6Var5 = vv5Var.e;
                    sa6Var5.getClass();
                    return new m46(sa6Var5, vg5.z, "Unsatisfiable Request (only-if-cached)", 504, null, new fr2((String[]) arrayList.toArray(new String[0])), rq7.c, null, null, null, -1L, System.currentTimeMillis(), null);
                }
                if (sa6Var4 == null) {
                    m46Var4.getClass();
                    k46 k46VarP2 = m46Var4.p();
                    m46 m46VarG = uo4.g(m46Var4);
                    k46.b("cacheResponse", m46VarG);
                    k46VarP2.i = m46VarG;
                    return k46VarP2.a();
                }
                try {
                    m46 m46VarB2 = vv5Var.b(sa6Var4);
                    if (m46Var4 == null) {
                        k46 k46VarP3 = m46VarB2.p();
                        m46 m46VarG2 = uo4.g(m46Var4);
                        k46.b("cacheResponse", m46VarG2);
                        k46VarP3.i = m46VarG2;
                        m46 m46VarG3 = uo4.g(m46VarB2);
                        k46.b("networkResponse", m46VarG3);
                        k46VarP3.h = m46VarG3;
                        m46VarA = k46VarP3.a();
                        if (((x90) this.b) != null) {
                            if (ev2.a(m46VarA) || !tn2.q(m46VarA, sa6Var4)) {
                                str6 = (String) sa6Var4.z;
                                str6.getClass();
                                if (str6.equals("POST") || str6.equals("PATCH") || str6.equals("PUT") || str6.equals("DELETE") || str6.equals("MOVE")) {
                                    try {
                                        ((x90) this.b).e(sa6Var4);
                                        break;
                                    } catch (IOException unused3) {
                                    }
                                }
                            } else {
                                x90 x90Var3 = (x90) this.b;
                                x90Var3.getClass();
                                sa6 sa6Var6 = m46VarA.x;
                                String str10 = (String) sa6Var6.z;
                                str10.getClass();
                                try {
                                    if (str10.equals("POST") || str10.equals("PATCH") || str10.equals("PUT") || str10.equals("DELETE") || str10.equals("MOVE")) {
                                        x90Var3.e(sa6Var6);
                                        hbVar2 = hbVar;
                                    } else if (str10.equals("GET") && !ve2.E(m46VarA.C).contains("*")) {
                                        v90 v90Var2 = new v90(m46VarA);
                                        try {
                                            ej1 ej1Var = x90Var3.x;
                                            String strQ = ve2.q((jv2) sa6Var6.y);
                                            wz5 wz5Var = ej1.P;
                                            cj2VarP = ej1Var.p(-1L, strQ);
                                            if (cj2VarP == 0) {
                                                hbVar2 = hbVar;
                                            } else {
                                                try {
                                                    v90Var2.c(cj2VarP);
                                                    hbVar2 = new hb(x90Var3, cj2VarP);
                                                } catch (IOException unused4) {
                                                    if (cj2VarP != 0) {
                                                        cj2VarP.a();
                                                    }
                                                    hbVar2 = hbVar;
                                                }
                                            }
                                        } catch (IOException unused5) {
                                            cj2VarP = hbVar;
                                        }
                                    } else {
                                        hbVar2 = hbVar;
                                    }
                                    break;
                                } catch (IOException unused6) {
                                }
                                if (hbVar2 != null) {
                                    w90 w90Var = (w90) hbVar2.A;
                                    o46 o46Var5 = m46VarA.D;
                                    o46Var5.getClass();
                                    q60 q60VarB = o46Var5.B();
                                    w90Var.getClass();
                                    ga0 ga0Var = new ga0(q60VarB, hbVar2, new lv5(w90Var));
                                    String strA3 = m46VarA.C.a("Content-Type");
                                    Object obj = strA3 == null ? hbVar : strA3;
                                    long jQ = m46VarA.D.q();
                                    k46 k46VarP4 = m46VarA.p();
                                    k46VarP4.g = new wv5(obj, jQ, new mv5(ga0Var), 0);
                                    m46VarA2 = k46VarP4.a();
                                }
                            }
                        }
                        return m46VarA;
                    }
                    if (m46VarB2.A != 304) {
                        o46 o46Var6 = m46Var4.D;
                        if (o46Var6 != null) {
                            rq7.c(o46Var6);
                        }
                        k46 k46VarP5 = m46VarB2.p();
                        m46 m46VarG4 = uo4.g(m46Var4);
                        k46.b("cacheResponse", m46VarG4);
                        k46VarP5.i = m46VarG4;
                        m46 m46VarG5 = uo4.g(m46VarB2);
                        k46.b("networkResponse", m46VarG5);
                        k46VarP5.h = m46VarG5;
                        m46VarA = k46VarP5.a();
                        if (((x90) this.b) != null) {
                            if (ev2.a(m46VarA)) {
                                str6 = (String) sa6Var4.z;
                                str6.getClass();
                                if (str6.equals("POST")) {
                                    try {
                                        ((x90) this.b).e(sa6Var4);
                                        break;
                                    } catch (IOException unused7) {
                                    }
                                } else {
                                    try {
                                        ((x90) this.b).e(sa6Var4);
                                        break;
                                    } catch (IOException unused8) {
                                    }
                                }
                            } else {
                                str6 = (String) sa6Var4.z;
                                str6.getClass();
                                if (str6.equals("POST")) {
                                    try {
                                        ((x90) this.b).e(sa6Var4);
                                        break;
                                    } catch (IOException unused9) {
                                    }
                                } else {
                                    try {
                                        ((x90) this.b).e(sa6Var4);
                                        break;
                                    } catch (IOException unused10) {
                                    }
                                }
                            }
                        }
                        return m46VarA;
                    }
                    k46 k46VarP6 = m46Var4.p();
                    fr2 fr2Var5 = m46Var4.C;
                    fr2 fr2Var6 = m46VarB2.C;
                    ArrayList arrayList2 = new ArrayList(20);
                    int size2 = fr2Var5.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        String strB2 = fr2Var5.b(i10);
                        String strF2 = fr2Var5.f(i10);
                        if ((!"Warning".equalsIgnoreCase(strB2) || !u17.h0(strF2, "1", false)) && ("Content-Length".equalsIgnoreCase(strB2) || "Content-Encoding".equalsIgnoreCase(strB2) || "Content-Type".equalsIgnoreCase(strB2) || !uo4.o(strB2) || fr2Var6.a(strB2) == null)) {
                            strB2.getClass();
                            strF2.getClass();
                            arrayList2.add(strB2);
                            arrayList2.add(m17.O0(strF2).toString());
                        }
                    }
                    int size3 = fr2Var6.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        String strB3 = fr2Var6.b(i11);
                        if (!"Content-Length".equalsIgnoreCase(strB3) && !"Content-Encoding".equalsIgnoreCase(strB3) && !"Content-Type".equalsIgnoreCase(strB3) && uo4.o(strB3)) {
                            String strF3 = fr2Var6.f(i11);
                            strB3.getClass();
                            strF3.getClass();
                            arrayList2.add(strB3);
                            arrayList2.add(m17.O0(strF3).toString());
                        }
                    }
                    String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                    rr5 rr5Var = new rr5(18);
                    ml0.m0((ArrayList) rr5Var.y, strArr);
                    k46VarP6.f = rr5Var;
                    k46VarP6.k = m46VarB2.H;
                    k46VarP6.l = m46VarB2.I;
                    m46 m46VarG6 = uo4.g(m46Var4);
                    k46.b("cacheResponse", m46VarG6);
                    k46VarP6.i = m46VarG6;
                    m46 m46VarG7 = uo4.g(m46VarB2);
                    k46.b("networkResponse", m46VarG7);
                    k46VarP6.h = m46VarG7;
                    m46VarA2 = k46VarP6.a();
                    o46 o46Var7 = m46VarB2.D;
                    o46Var7.getClass();
                    o46Var7.close();
                    x90 x90Var4 = (x90) this.b;
                    x90Var4.getClass();
                    synchronized (x90Var4) {
                    }
                    ((x90) this.b).getClass();
                    v90 v90Var3 = new v90(m46VarA2);
                    o46 o46Var8 = m46Var4.D;
                    o46Var8.getClass();
                    cj1 cj1Var = ((u90) o46Var8).y;
                    try {
                        cj2VarP2 = cj1Var.A.p(cj1Var.y, cj1Var.x);
                        if (cj2VarP2 != 0) {
                            try {
                                v90Var3.c(cj2VarP2);
                                cj2VarP2.b();
                                break;
                            } catch (IOException unused11) {
                                if (cj2VarP2 != 0) {
                                    try {
                                        cj2VarP2.a();
                                        break;
                                    } catch (IOException unused12) {
                                    }
                                }
                            }
                        }
                    } catch (IOException unused13) {
                        cj2VarP2 = hbVar;
                    }
                    return m46VarA2;
                } catch (Throwable th) {
                    if (m46Var != null && (o46Var = m46Var.D) != null) {
                        rq7.c(o46Var);
                    }
                    throw th;
                }
            case 1:
                du0 du0Var = (du0) this.b;
                sa6 sa6Var7 = vv5Var.e;
                nc1 nc1VarS6 = sa6Var7.s0();
                jv2 jv2Var4 = (jv2) sa6Var7.y;
                fr2 fr2Var7 = (fr2) sa6Var7.A;
                k26 k26Var = (k26) sa6Var7.B;
                if (k26Var != null) {
                    t94 t94VarContentType = k26Var.contentType();
                    if (t94VarContentType != null) {
                        nc1VarS6.l("Content-Type", t94VarContentType.a);
                    }
                    long jContentLength = k26Var.contentLength();
                    if (jContentLength != -1) {
                        nc1VarS6.l("Content-Length", String.valueOf(jContentLength));
                        ((rr5) nc1VarS6.A).S("Transfer-Encoding");
                    } else {
                        nc1VarS6.l("Transfer-Encoding", "chunked");
                        ((rr5) nc1VarS6.A).S("Content-Length");
                    }
                }
                if (fr2Var7.a("Host") == null) {
                    nc1VarS6.l("Host", rq7.v(jv2Var4, false));
                }
                if (fr2Var7.a("Connection") == null) {
                    nc1VarS6.l("Connection", "Keep-Alive");
                }
                if (fr2Var7.a("Accept-Encoding") == null && fr2Var7.a("Range") == null) {
                    nc1VarS6.l("Accept-Encoding", "gzip");
                    z = true;
                } else {
                    z = false;
                }
                List listB = du0Var.B(jv2Var4);
                if (!listB.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it2 = listB.iterator();
                    int i12 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            hl0.c0();
                            throw null;
                        }
                        cu0 cu0Var = (cu0) next;
                        Iterator it3 = it2;
                        if (i12 > 0) {
                            sb2.append("; ");
                        }
                        sb2.append(cu0Var.a);
                        sb2.append('=');
                        sb2.append(cu0Var.b);
                        it2 = it3;
                        i12 = i13;
                    }
                    nc1VarS6.l("Cookie", sb2.toString());
                }
                if (fr2Var7.a("User-Agent") == null) {
                    nc1VarS6.l("User-Agent", "okhttp/4.12.0");
                }
                m46 m46VarB3 = vv5Var.b(nc1VarS6.c());
                fr2 fr2Var8 = m46VarB3.C;
                ev2.b(du0Var, jv2Var4, fr2Var8);
                k46 k46VarP7 = m46VarB3.p();
                k46VarP7.a = sa6Var7;
                if (z) {
                    String strA4 = fr2Var8.a("Content-Encoding");
                    if (strA4 == null) {
                        strA4 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strA4) && ev2.a(m46VarB3) && (o46Var3 = m46VarB3.D) != null) {
                        bq2 bq2Var = new bq2(o46Var3.B());
                        rr5 rr5VarC8 = fr2Var8.c();
                        rr5VarC8.S("Content-Encoding");
                        rr5VarC8.S("Content-Length");
                        k46VarP7.f = rr5VarC8.K().c();
                        String strA5 = fr2Var8.a("Content-Type");
                        k46VarP7.g = new wv5(strA5 == null ? null : strA5, -1L, new mv5(bq2Var), 0);
                    }
                }
                return k46VarP7.a();
            case BinaryTag.INT /* 2 */:
                m46 m46VarB4 = vv5Var.b(vv5Var.e);
                k46 k46VarP8 = m46VarB4.p();
                k46VarP8.g = new f62(m46VarB4.D, (qp1) this.b);
                return k46VarP8.a();
            case BinaryTag.LONG /* 3 */:
                vg5 vg5Var2 = vg5.z;
                sa6 sa6Var8 = vv5Var.e;
                String string2 = ((jv2) sa6Var8.y).i;
                int iQ0 = m17.q0(string2, "http://filesystem.local", 0, false, 2);
                if (iQ0 >= 0) {
                    int i14 = 23 + iQ0;
                    if (i14 < iQ0) {
                        jf4.k(dr0.f(i14, "End index (", iQ0, ") is less than start index (", ")."));
                        return null;
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append((CharSequence) string2, 0, iQ0);
                    sb3.append((CharSequence) "file://");
                    sb3.append((CharSequence) string2, i14, string2.length());
                    string2 = sb3.toString();
                }
                if (!u17.h0(string2, "file://", false)) {
                    return vv5Var.b(sa6Var8);
                }
                if (!u17.h0(string2, "file:///android_asset/", false)) {
                    File file = new File(string2.substring(7));
                    if (!file.exists()) {
                        return b(sa6Var8);
                    }
                    mv5 mv5Var = new mv5(new vm(new FileInputStream(file), nb7.d));
                    String name = file.getName();
                    name.getClass();
                    String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(name);
                    if (strGuessContentTypeFromName == null) {
                        strGuessContentTypeFromName = "application/octet-stream";
                    }
                    Pattern pattern = t94.d;
                    try {
                        t94VarM = ej2.m(strGuessContentTypeFromName);
                    } catch (IllegalArgumentException unused14) {
                        t94VarM = null;
                    }
                    if (t94VarM == null) {
                        Pattern pattern2 = t94.d;
                        t94VarM = ej2.m("application/octet-stream");
                    }
                    m46Var3 = new m46(sa6Var8, vg5Var2, "OK", 200, null, new fr2((String[]) new ArrayList(20).toArray(new String[0])), new wv5(t94VarM, file.length(), mv5Var, 1), null, null, null, 0L, 0L, null);
                    break;
                } else {
                    String strZ0 = m17.z0(string2, "file:///android_asset/");
                    Context context = (Context) ((WeakReference) this.b).get();
                    if (context == null) {
                        throw new w22("The Android context has been lost", null);
                    }
                    try {
                        InputStream inputStreamOpen = context.getAssets().open(strZ0);
                        inputStreamOpen.getClass();
                        mv5 mv5Var2 = new mv5(q40.E(inputStreamOpen));
                        String strGuessContentTypeFromName2 = URLConnection.guessContentTypeFromName(strZ0);
                        if (strGuessContentTypeFromName2 == null) {
                            strGuessContentTypeFromName2 = "application/octet-stream";
                        }
                        Pattern pattern3 = t94.d;
                        try {
                            t94VarM2 = ej2.m(strGuessContentTypeFromName2);
                        } catch (IllegalArgumentException unused15) {
                            t94VarM2 = null;
                        }
                        if (t94VarM2 == null) {
                            Pattern pattern4 = t94.d;
                            t94VarM2 = ej2.m("application/octet-stream");
                        }
                        sa6Var = sa6Var8;
                        try {
                            m46Var3 = new m46(sa6Var, vg5Var2, "OK", 200, null, new fr2((String[]) new ArrayList(20).toArray(new String[0])), new wv5(t94VarM2, -1L, mv5Var2, 1), null, null, null, 0L, 0L, null);
                        } catch (IOException unused16) {
                            return b(sa6Var);
                        }
                    } catch (IOException unused17) {
                        sa6Var = sa6Var8;
                    }
                    break;
                }
                return m46Var3;
            case BinaryTag.FLOAT /* 4 */:
                ArrayList arrayList3 = ((dr5) this.b).O;
                sa6 sa6Var9 = vv5Var.e;
                arrayList3.add(((jv2) sa6Var9.y).i);
                return vv5Var.b(sa6Var9);
            default:
                sa6 sa6Var10 = vv5Var.e;
                qv5 qv5Var = vv5Var.a;
                List listO0 = dr1.x;
                m46 m46Var5 = null;
                int i15 = 0;
                sa6 sa6VarC2 = sa6Var10;
                while (true) {
                    boolean z3 = true;
                    while (true) {
                        sa6VarC2.getClass();
                        if (qv5Var.I == null) {
                            synchronized (qv5Var) {
                                try {
                                    if (qv5Var.K) {
                                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                    }
                                    if (qv5Var.J) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (z3) {
                                qp1 qp1Var = qv5Var.A;
                                jv2 jv2Var5 = (jv2) sa6VarC2.y;
                                yv4 yv4Var = qv5Var.x;
                                if (jv2Var5.j) {
                                    SSLSocketFactory sSLSocketFactory2 = yv4Var.N;
                                    if (sSLSocketFactory2 != null) {
                                        uv4Var = yv4Var.R;
                                        he0Var = yv4Var.S;
                                        sSLSocketFactory = sSLSocketFactory2;
                                    } else {
                                        a66.m("CLEARTEXT-only client");
                                    }
                                } else {
                                    sSLSocketFactory = null;
                                    uv4Var = null;
                                    he0Var = null;
                                }
                                qv5Var.F = new gw1(qp1Var, new u8(jv2Var5.d, jv2Var5.e, yv4Var.I, yv4Var.M, sSLSocketFactory, uv4Var, he0Var, yv4Var.L, yv4Var.J, yv4Var.Q, yv4Var.P, yv4Var.K), qv5Var, qv5Var.B);
                            }
                            try {
                                if (qv5Var.M) {
                                    throw new IOException("Canceled");
                                }
                                try {
                                    m46VarB = vv5Var.b(sa6VarC2);
                                } catch (j76 e) {
                                    boolean zD = d(e.y, qv5Var, sa6VarC2, false);
                                    IOException iOException = e.x;
                                    if (!zD) {
                                        iOException.getClass();
                                        Iterator it4 = listO0.iterator();
                                        while (it4.hasNext()) {
                                            hl0.d(iOException, (Exception) it4.next());
                                        }
                                        throw iOException;
                                    }
                                    listO0 = gl0.O0(listO0, iOException);
                                    qv5Var.f(true);
                                    z3 = false;
                                } catch (IOException e2) {
                                    if (!d(e2, qv5Var, sa6VarC2, !(e2 instanceof yp0))) {
                                        Iterator it5 = listO0.iterator();
                                        while (it5.hasNext()) {
                                            hl0.d(e2, (Exception) it5.next());
                                        }
                                        throw e2;
                                    }
                                    listO0 = gl0.O0(listO0, e2);
                                    qv5Var.f(true);
                                    z3 = false;
                                }
                            } catch (Throwable th3) {
                                qv5Var.f(true);
                                throw th3;
                            }
                        } else {
                            a66.m("Check failed.");
                        }
                        z3 = false;
                        break;
                    }
                    if (m46Var5 != null) {
                        k46 k46VarP9 = m46VarB.p();
                        k46 k46VarP10 = m46Var5.p();
                        k46VarP10.g = null;
                        m46 m46VarA3 = k46VarP10.a();
                        if (m46VarA3.D != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        k46VarP9.j = m46VarA3;
                        m46VarB = k46VarP9.a();
                    }
                    m46Var5 = m46VarB;
                    ew1 ew1Var = qv5Var.I;
                    sa6VarC2 = c(m46Var5, ew1Var);
                    if (sa6VarC2 == null) {
                        if (ew1Var != null && ew1Var.a) {
                            if (qv5Var.H) {
                                throw new IllegalStateException("Check failed.");
                            }
                            qv5Var.H = true;
                            qv5Var.C.j();
                        }
                        z2 = false;
                    } else {
                        z2 = false;
                        k26 k26Var2 = (k26) sa6VarC2.B;
                        if (k26Var2 == null || !k26Var2.isOneShot()) {
                            o46 o46Var9 = m46Var5.D;
                            if (o46Var9 != null) {
                                rq7.c(o46Var9);
                            }
                            i15++;
                            if (i15 > 20) {
                                throw new ProtocolException("Too many follow-up requests: " + i15);
                            }
                            qv5Var.f(true);
                        }
                    }
                    qv5Var.f(z2);
                    return m46Var5;
                }
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x013f */
    /* JADX WARN: Code duplicated, block: B:106:0x0141 */
    /* JADX WARN: Code duplicated, block: B:109:0x014b */
    /* JADX WARN: Code duplicated, block: B:112:0x0170 */
    /* JADX WARN: Code duplicated, block: B:76:0x00df */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:95:0x0122 */
    /* JADX WARN: Code duplicated, block: B:99:0x012e */
    public sa6 c(m46 m46Var, ew1 ew1Var) throws ProtocolException {
        yv4 yv4Var;
        String strA;
        sa6 sa6Var;
        jv2 jv2VarH;
        nc1 nc1VarS0;
        boolean z;
        k26 k26Var;
        m46 m46Var2;
        uv5 uv5Var;
        i76 i76Var = (ew1Var == null || (uv5Var = (uv5) ew1Var.g) == null) ? null : uv5Var.b;
        int i = m46Var.A;
        sa6 sa6Var2 = m46Var.x;
        String str = (String) sa6Var2.z;
        if (i == 307 || i == 308) {
            yv4Var = (yv4) this.b;
            if (yv4Var.E) {
                strA = m46Var.C.a("Location");
                if (strA == null) {
                    strA = null;
                }
                sa6Var = m46Var.x;
                if (strA != null && (jv2VarH = ((jv2) sa6Var.y).h(strA)) != null && (t73.d(jv2VarH.a, ((jv2) sa6Var.y).a) || yv4Var.F)) {
                    nc1VarS0 = sa6Var.s0();
                    if (v05.W(str)) {
                        int i2 = m46Var.A;
                        z = !str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                        if (!str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                            nc1VarS0.m(str, z ? (k26) sa6Var.B : null);
                        } else {
                            nc1VarS0.m("GET", null);
                        }
                        if (!z) {
                            ((rr5) nc1VarS0.A).S("Transfer-Encoding");
                            ((rr5) nc1VarS0.A).S("Content-Length");
                            ((rr5) nc1VarS0.A).S("Content-Type");
                        }
                    }
                    if (!rq7.a((jv2) sa6Var.y, jv2VarH)) {
                        ((rr5) nc1VarS0.A).S("Authorization");
                    }
                    nc1VarS0.y = jv2VarH;
                    return nc1VarS0.c();
                }
            }
        } else {
            if (i == 401) {
                ((yv4) this.b).D.getClass();
                return null;
            }
            if (i == 421) {
                k26 k26Var2 = (k26) sa6Var2.B;
                if ((k26Var2 == null || !k26Var2.isOneShot()) && ew1Var != null && !t73.d(((gw1) ew1Var.e).b.i.d, ((uv5) ew1Var.g).b.a.i.d)) {
                    uv5 uv5Var2 = (uv5) ew1Var.g;
                    synchronized (uv5Var2) {
                        uv5Var2.k = true;
                    }
                    return m46Var.x;
                }
            } else if (i == 503) {
                m46 m46Var3 = m46Var.G;
                if ((m46Var3 == null || m46Var3.A != 503) && e(m46Var, Integer.MAX_VALUE) == 0) {
                    return m46Var.x;
                }
            } else {
                if (i == 407) {
                    i76Var.getClass();
                    if (i76Var.b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    ((yv4) this.b).L.getClass();
                    return null;
                }
                if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            yv4Var = (yv4) this.b;
                            if (yv4Var.E) {
                                strA = m46Var.C.a("Location");
                                if (strA == null) {
                                    strA = null;
                                }
                                sa6Var = m46Var.x;
                                if (strA != null) {
                                    nc1VarS0 = sa6Var.s0();
                                    if (v05.W(str)) {
                                        int i3 = m46Var.A;
                                        if (str.equals("PROPFIND")) {
                                        }
                                        if (str.equals("PROPFIND")) {
                                            nc1VarS0.m(str, z ? (k26) sa6Var.B : null);
                                        } else {
                                            nc1VarS0.m(str, z ? (k26) sa6Var.B : null);
                                        }
                                        if (!z) {
                                            ((rr5) nc1VarS0.A).S("Transfer-Encoding");
                                            ((rr5) nc1VarS0.A).S("Content-Length");
                                            ((rr5) nc1VarS0.A).S("Content-Type");
                                        }
                                    }
                                    if (!rq7.a((jv2) sa6Var.y, jv2VarH)) {
                                        ((rr5) nc1VarS0.A).S("Authorization");
                                    }
                                    nc1VarS0.y = jv2VarH;
                                    return nc1VarS0.c();
                                }
                            }
                        default:
                            return null;
                    }
                } else if (((yv4) this.b).C && (((k26Var = (k26) sa6Var2.B) == null || !k26Var.isOneShot()) && (((m46Var2 = m46Var.G) == null || m46Var2.A != 408) && e(m46Var, 0) <= 0))) {
                    return m46Var.x;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0055 */
    /* JADX WARN: Code duplicated, block: B:40:0x005a */
    /* JADX WARN: Code duplicated, block: B:42:0x005d */
    /* JADX WARN: Code duplicated, block: B:53:0x0072 */
    /* JADX WARN: Code duplicated, block: B:55:0x0074 */
    /* JADX WARN: Code duplicated, block: B:66:0x008f */
    /* JADX WARN: Code duplicated, block: B:67:0x0091 */
    /* JADX WARN: Code duplicated, block: B:68:0x0093 */
    /* JADX WARN: Code duplicated, block: B:70:0x0097 */
    /* JADX WARN: Code duplicated, block: B:73:0x009e */
    /* JADX WARN: Code duplicated, block: B:79:0x00aa */
    /* JADX WARN: Code duplicated, block: B:80:0x006e */
    public boolean d(IOException iOException, qv5 qv5Var, sa6 sa6Var, boolean z) {
        gw1 gw1Var;
        int i;
        boolean zE;
        i76 i76Var;
        sw swVar;
        iv2 iv2Var;
        uv5 uv5Var;
        k26 k26Var;
        if (!((yv4) this.b).C || ((z && (((k26Var = (k26) sa6Var.B) != null && k26Var.isOneShot()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            gw1Var = qv5Var.F;
            gw1Var.getClass();
            i = gw1Var.g;
            if (i != 0) {
                if (gw1Var.j != null) {
                    zE = true;
                } else {
                    i76Var = null;
                    if (i <= 1) {
                        synchronized (uv5Var) {
                            if (uv5Var.l != 0) {
                                i76Var = uv5Var.b;
                            }
                        }
                    }
                    if (i76Var != null) {
                        gw1Var.j = i76Var;
                    } else {
                        swVar = gw1Var.e;
                        zE = swVar != null ? iv2Var.e() : iv2Var.e();
                    }
                    zE = true;
                }
            } else if (gw1Var.j != null) {
                zE = true;
            } else {
                i76Var = null;
                if (i <= 1) {
                    synchronized (uv5Var) {
                        if (uv5Var.l != 0) {
                            i76Var = uv5Var.b;
                        }
                    }
                }
                if (i76Var != null) {
                    gw1Var.j = i76Var;
                } else {
                    swVar = gw1Var.e;
                    if (swVar != null) {
                    }
                }
                zE = true;
            }
            if (!zE) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z) {
            gw1Var = qv5Var.F;
            gw1Var.getClass();
            i = gw1Var.g;
            if (i != 0 && gw1Var.h == 0 && gw1Var.i == 0) {
                zE = false;
            } else if (gw1Var.j != null) {
                zE = true;
            } else {
                i76Var = null;
                if (i <= 1 && gw1Var.h <= 1 && gw1Var.i <= 0 && (uv5Var = gw1Var.c.G) != null) {
                    synchronized (uv5Var) {
                        if (uv5Var.l != 0 && rq7.a(uv5Var.b.a.i, gw1Var.b.i)) {
                            i76Var = uv5Var.b;
                        }
                    }
                }
                if (i76Var != null) {
                    gw1Var.j = i76Var;
                } else {
                    swVar = gw1Var.e;
                    if ((swVar != null || !swVar.t()) && (iv2Var = gw1Var.f) != null) {
                    }
                }
                zE = true;
            }
            if (!zE) {
                return true;
            }
        }
        return false;
    }

    public ha0(du0 du0Var) {
        this.a = 1;
        du0Var.getClass();
        this.b = du0Var;
    }

    public /* synthetic */ ha0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public ha0(yv4 yv4Var) {
        this.a = 5;
        yv4Var.getClass();
        this.b = yv4Var;
    }
}
