package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v90 {
    public static final String k;
    public static final String l;
    public final jv2 a;
    public final fr2 b;
    public final String c;
    public final vg5 d;
    public final int e;
    public final String f;
    public final fr2 g;
    public final sq2 h;
    public final long i;
    public final long j;

    static {
        j45 j45Var = j45.a;
        j45.a.getClass();
        k = "OkHttp-Sent-Millis";
        j45.a.getClass();
        l = "OkHttp-Received-Millis";
    }

    public v90(at6 at6Var) throws IOException {
        jv2 jv2VarB;
        at6Var.getClass();
        try {
            mv5 mv5Var = new mv5(at6Var);
            String strO = mv5Var.O(Long.MAX_VALUE);
            try {
                iv2 iv2Var = new iv2(0);
                iv2Var.g(null, strO);
                jv2VarB = iv2Var.b();
            } catch (IllegalArgumentException unused) {
                jv2VarB = null;
            }
            if (jv2VarB == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(strO));
                j45 j45Var = j45.a;
                j45.a.getClass();
                j45.i("cache corruption", 5, iOException);
                throw iOException;
            }
            this.a = jv2VarB;
            this.c = mv5Var.O(Long.MAX_VALUE);
            rr5 rr5Var = new rr5(18);
            int iV = ve2.v(mv5Var);
            for (int i = 0; i < iV; i++) {
                rr5Var.H(mv5Var.O(Long.MAX_VALUE));
            }
            this.b = rr5Var.K();
            qi2 qi2VarY = oc8.y(mv5Var.O(Long.MAX_VALUE));
            this.d = (vg5) qi2VarY.z;
            this.e = qi2VarY.y;
            this.f = (String) qi2VarY.A;
            rr5 rr5Var2 = new rr5(18);
            int iV2 = ve2.v(mv5Var);
            for (int i2 = 0; i2 < iV2; i2++) {
                rr5Var2.H(mv5Var.O(Long.MAX_VALUE));
            }
            String str = k;
            String strN = rr5Var2.N(str);
            String str2 = l;
            String strN2 = rr5Var2.N(str2);
            rr5Var2.S(str);
            rr5Var2.S(str2);
            this.i = strN != null ? Long.parseLong(strN) : 0L;
            this.j = strN2 != null ? Long.parseLong(strN2) : 0L;
            this.g = rr5Var2.K();
            if (t73.d(this.a.a, "https")) {
                String strO2 = mv5Var.O(Long.MAX_VALUE);
                if (strO2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strO2 + '\"');
                }
                this.h = new sq2(!mv5Var.F() ? pb6.n(mv5Var.O(Long.MAX_VALUE)) : wb7.SSL_3_0, ug0.b.m(mv5Var.O(Long.MAX_VALUE)), rq7.w(a(mv5Var)), new rq2(0, rq7.w(a(mv5Var))));
            } else {
                this.h = null;
            }
            at6Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(at6Var, th);
                throw th2;
            }
        }
    }

    public static List a(mv5 mv5Var) throws IOException {
        int iV = ve2.v(mv5Var);
        if (iV == -1) {
            return dr1.x;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(iV);
            for (int i = 0; i < iV; i++) {
                String strO = mv5Var.O(Long.MAX_VALUE);
                v50 v50Var = new v50();
                x80 x80Var = x80.A;
                x80 x80VarG = pr2.g(strO);
                if (x80VarG == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                v50Var.E0(x80VarG);
                arrayList.add(certificateFactory.generateCertificate(new t50(v50Var, 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            c82.l(e.getMessage());
            return null;
        }
    }

    public static void b(lv5 lv5Var, List list) {
        try {
            lv5Var.y0(list.size());
            lv5Var.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                x80 x80Var = x80.A;
                encoded.getClass();
                lv5Var.T(pr2.r(encoded).a());
                lv5Var.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            c82.l(e.getMessage());
        }
    }

    public final void c(cj2 cj2Var) {
        jv2 jv2Var = this.a;
        sq2 sq2Var = this.h;
        fr2 fr2Var = this.g;
        fr2 fr2Var2 = this.b;
        lv5 lv5Var = new lv5(cj2Var.r(0));
        try {
            lv5Var.T(jv2Var.i);
            lv5Var.writeByte(10);
            lv5Var.T(this.c);
            lv5Var.writeByte(10);
            lv5Var.y0(fr2Var2.size());
            lv5Var.writeByte(10);
            int size = fr2Var2.size();
            for (int i = 0; i < size; i++) {
                lv5Var.T(fr2Var2.b(i));
                lv5Var.T(": ");
                lv5Var.T(fr2Var2.f(i));
                lv5Var.writeByte(10);
            }
            vg5 vg5Var = this.d;
            int i2 = this.e;
            String str = this.f;
            vg5Var.getClass();
            str.getClass();
            StringBuilder sb = new StringBuilder();
            if (vg5Var == vg5.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(str);
            lv5Var.T(sb.toString());
            lv5Var.writeByte(10);
            lv5Var.y0(fr2Var.size() + 2);
            lv5Var.writeByte(10);
            int size2 = fr2Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                lv5Var.T(fr2Var.b(i3));
                lv5Var.T(": ");
                lv5Var.T(fr2Var.f(i3));
                lv5Var.writeByte(10);
            }
            lv5Var.T(k);
            lv5Var.T(": ");
            lv5Var.y0(this.i);
            lv5Var.writeByte(10);
            lv5Var.T(l);
            lv5Var.T(": ");
            lv5Var.y0(this.j);
            lv5Var.writeByte(10);
            if (t73.d(jv2Var.a, "https")) {
                lv5Var.writeByte(10);
                sq2Var.getClass();
                lv5Var.T(sq2Var.b.a);
                lv5Var.writeByte(10);
                b(lv5Var, sq2Var.a());
                b(lv5Var, sq2Var.c);
                lv5Var.T(sq2Var.a.x);
                lv5Var.writeByte(10);
            }
            lv5Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(lv5Var, th);
                throw th2;
            }
        }
    }

    public v90(m46 m46Var) {
        fr2 fr2Var;
        sa6 sa6Var = m46Var.x;
        this.a = (jv2) sa6Var.y;
        m46 m46Var2 = m46Var.E;
        m46Var2.getClass();
        fr2 fr2Var2 = (fr2) m46Var2.x.A;
        fr2 fr2Var3 = m46Var.C;
        Set setE = ve2.E(fr2Var3);
        if (setE.isEmpty()) {
            fr2Var = rq7.b;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = fr2Var2.size();
            for (int i = 0; i < size; i++) {
                String strB = fr2Var2.b(i);
                if (setE.contains(strB)) {
                    String strF = fr2Var2.f(i);
                    strB.getClass();
                    strF.getClass();
                    un2.h(strB);
                    un2.i(strF, strB);
                    arrayList.add(strB);
                    arrayList.add(m17.O0(strF).toString());
                }
            }
            fr2Var = new fr2((String[]) arrayList.toArray(new String[0]));
        }
        this.b = fr2Var;
        this.c = (String) sa6Var.z;
        this.d = m46Var.y;
        this.e = m46Var.A;
        this.f = m46Var.z;
        this.g = fr2Var3;
        this.h = m46Var.B;
        this.i = m46Var.H;
        this.j = m46Var.I;
    }
}
