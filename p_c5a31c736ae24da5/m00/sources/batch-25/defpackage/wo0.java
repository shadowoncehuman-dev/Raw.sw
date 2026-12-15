package defpackage;

import com.squareup.zstd.okio.OkioZstd;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wo0 implements w63 {
    public static final wo0 b = new wo0(0);
    public static final wo0 c = new wo0(1);
    public static final wo0 d = new wo0(2);
    public final /* synthetic */ int a;

    public /* synthetic */ wo0(int i) {
        this.a = i;
    }

    public final m46 a(vv5 vv5Var) {
        o46 o46Var;
        String str;
        mv5 mv5Var;
        o46 o46Var2;
        mv5 mv5Var2;
        switch (this.a) {
            case 0:
                sa6 sa6Var = vv5Var.e;
                sa6Var.getClass();
                if (((fr2) sa6Var.A).a("Accept-Encoding") != null) {
                    return vv5Var.b(sa6Var);
                }
                nc1 nc1VarS0 = sa6Var.s0();
                nc1VarS0.l("Accept-Encoding", "zstd, br, gzip");
                m46 m46VarB = vv5Var.b(nc1VarS0.c());
                if (!ev2.a(m46VarB) || (o46Var = m46VarB.D) == null) {
                    return m46VarB;
                }
                String strA = m46VarB.C.a("Content-Encoding");
                str = strA != null ? strA : null;
                if (str == null) {
                    return m46VarB;
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 3152) {
                    if (iHashCode != 3189082) {
                        if (iHashCode != 3748713 || !lowerCase.equals("zstd")) {
                            return m46VarB;
                        }
                        at6 at6VarZstdDecompress = OkioZstd.zstdDecompress(o46Var.B());
                        at6VarZstdDecompress.getClass();
                        mv5Var = new mv5(at6VarZstdDecompress);
                    } else {
                        if (!lowerCase.equals("gzip")) {
                            return m46VarB;
                        }
                        mv5Var = new mv5(new bq2(o46Var.B()));
                    }
                } else {
                    if (!lowerCase.equals("br")) {
                        return m46VarB;
                    }
                    mv5Var = new mv5(q40.E(new m50(o46Var.B().n())));
                }
                mv5 mv5Var3 = mv5Var;
                k46 k46VarP = m46VarB.p();
                k46VarP.f.S("Content-Encoding");
                k46VarP.f.S("Content-Length");
                k46VarP.g = new wv5(o46Var.w(), -1L, mv5Var3, 1);
                return k46VarP.a();
            case 1:
                qv5 qv5Var = vv5Var.a;
                synchronized (qv5Var) {
                    try {
                        if (!qv5Var.L) {
                            throw new IllegalStateException("released");
                        }
                        if (qv5Var.K) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (qv5Var.J) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                gw1 gw1Var = qv5Var.F;
                gw1Var.getClass();
                yv4 yv4Var = qv5Var.x;
                yv4Var.getClass();
                try {
                    ew1 ew1Var = new ew1(qv5Var, qv5Var.B, gw1Var, gw1Var.a(vv5Var.f, vv5Var.g, vv5Var.h, yv4Var.C, !t73.d((String) vv5Var.e.z, "GET")).j(yv4Var, vv5Var));
                    qv5Var.I = ew1Var;
                    qv5Var.N = ew1Var;
                    synchronized (qv5Var) {
                        qv5Var.J = true;
                        qv5Var.K = true;
                    }
                    if (!qv5Var.M) {
                        return vv5.a(vv5Var, 0, ew1Var, null, 61).b(vv5Var.e);
                    }
                    c82.l("Canceled");
                    return null;
                } catch (j76 e) {
                    gw1Var.b(e.y);
                    throw e;
                } catch (IOException e2) {
                    gw1Var.b(e2);
                    throw new j76(e2);
                }
            default:
                sa6 sa6VarC = vv5Var.e;
                sa6VarC.getClass();
                if (((fr2) sa6VarC.A).a("Accept-Encoding") == null) {
                    nc1 nc1VarS1 = sa6VarC.s0();
                    nc1VarS1.l("Accept-Encoding", "zstd, br, gzip");
                    sa6VarC = nc1VarS1.c();
                }
                m46 m46VarB2 = vv5Var.b(sa6VarC);
                if (!ev2.a(m46VarB2) || (o46Var2 = m46VarB2.D) == null) {
                    return m46VarB2;
                }
                String strA2 = m46VarB2.C.a("Content-Encoding");
                str = strA2 != null ? strA2 : null;
                if (str == null) {
                    return m46VarB2;
                }
                String lowerCase2 = str.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                int iHashCode2 = lowerCase2.hashCode();
                if (iHashCode2 != 3152) {
                    if (iHashCode2 != 3189082) {
                        if (iHashCode2 != 3748713 || !lowerCase2.equals("zstd")) {
                            return m46VarB2;
                        }
                        at6 at6VarZstdDecompress2 = OkioZstd.zstdDecompress(o46Var2.B());
                        at6VarZstdDecompress2.getClass();
                        mv5Var2 = new mv5(at6VarZstdDecompress2);
                    } else {
                        if (!lowerCase2.equals("gzip")) {
                            return m46VarB2;
                        }
                        mv5Var2 = new mv5(new bq2(o46Var2.B()));
                    }
                } else {
                    if (!lowerCase2.equals("br")) {
                        return m46VarB2;
                    }
                    mv5Var2 = new mv5(q40.E(new m50(o46Var2.B().n())));
                }
                mv5 mv5Var4 = mv5Var2;
                k46 k46VarP2 = m46VarB2.p();
                k46VarP2.f.S("Content-Encoding");
                k46VarP2.f.S("Content-Length");
                k46VarP2.g = new wv5(o46Var2.w(), -1L, mv5Var4, 1);
                return k46VarP2.a();
        }
    }
}
