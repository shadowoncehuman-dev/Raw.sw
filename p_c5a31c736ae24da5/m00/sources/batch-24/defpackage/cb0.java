package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cb0 implements w63 {
    public final boolean a;

    public cb0(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:132:0x01f8 */
    /* JADX WARN: Code duplicated, block: B:74:0x00fc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object, k46] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [k46] */
    @Override // defpackage.w63
    public final m46 a(vv5 vv5Var) throws IOException {
        IOException e;
        Object objF;
        fw1 fw1Var;
        IOException iOException;
        ?? F;
        m46 m46VarA;
        IOException iOException2;
        boolean z;
        ew1 ew1Var = vv5Var.d;
        ew1Var.getClass();
        fw1 fw1Var2 = (fw1) ew1Var.f;
        uv5 uv5Var = (uv5) ew1Var.g;
        vu1 vu1Var = (vu1) ew1Var.d;
        qv5 qv5Var = (qv5) ew1Var.c;
        sa6 sa6Var = vv5Var.e;
        k26 k26Var = (k26) sa6Var.B;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        try {
            try {
                vu1Var.l(qv5Var);
                fw1Var2.d(sa6Var);
                vu1Var.k(qv5Var, sa6Var);
                try {
                    if (!v05.W((String) sa6Var.z) || k26Var == null) {
                        fw1Var = fw1Var2;
                        iOException2 = null;
                        qv5Var.h(ew1Var, true, false, null);
                        objF = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(((fr2) sa6Var.A).a("Expect"))) {
                                    try {
                                        fw1Var2.g();
                                        objF = ew1Var.f(true);
                                        try {
                                            vu1Var.o(qv5Var);
                                            z = false;
                                        } catch (IOException e2) {
                                            e = e2;
                                            fw1Var = fw1Var2;
                                            if (e instanceof yp0) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e3) {
                                        vu1Var.getClass();
                                        ew1Var.g(e3);
                                        throw e3;
                                    }
                                } else {
                                    z = true;
                                    objF = null;
                                }
                                if (objF == null) {
                                    try {
                                        if (k26Var.isDuplex()) {
                                            try {
                                                fw1Var2.g();
                                                k26Var.writeTo(new lv5(ew1Var.c(sa6Var, true)));
                                            } catch (IOException e4) {
                                                vu1Var.getClass();
                                                ew1Var.g(e4);
                                                throw e4;
                                            }
                                        } else {
                                            lv5 lv5Var = new lv5(ew1Var.c(sa6Var, false));
                                            k26Var.writeTo(lv5Var);
                                            lv5Var.close();
                                        }
                                        fw1Var = fw1Var2;
                                    } catch (IOException e5) {
                                        e = e5;
                                        fw1Var = fw1Var2;
                                        z2 = z;
                                        if (e instanceof yp0) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                } else {
                                    fw1Var = fw1Var2;
                                    try {
                                        qv5Var.h(ew1Var, true, false, null);
                                        if (uv5Var.g == null) {
                                            z2 = false;
                                        }
                                        if (!z2) {
                                            fw1Var.f().k();
                                        }
                                    } catch (IOException e6) {
                                        e = e6;
                                        z2 = z;
                                        if (e instanceof yp0) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                }
                                z2 = z;
                                iOException2 = null;
                            } catch (IOException e7) {
                                e = e7;
                                fw1Var = fw1Var2;
                                objF = null;
                                if (e instanceof yp0) {
                                    throw e;
                                }
                                throw e;
                            }
                        } catch (IOException e8) {
                            e = e8;
                        }
                    }
                    try {
                        if (k26Var == null || !k26Var.isDuplex()) {
                            try {
                                fw1Var.b();
                            } catch (IOException e9) {
                                ew1Var.g(e9);
                                throw e9;
                            }
                        }
                        F = objF;
                        iOException = iOException2;
                    } catch (IOException e10) {
                        e = e10;
                        if ((e instanceof yp0) || !ew1Var.b) {
                            throw e;
                        }
                        Object obj = objF;
                        iOException = e;
                        F = obj;
                    }
                } catch (IOException e11) {
                    e = e11;
                    fw1Var = fw1Var2;
                    fw1Var2 = null;
                    objF = fw1Var2;
                    if (e instanceof yp0) {
                        throw e;
                    }
                    throw e;
                }
            } catch (IOException e12) {
                vu1Var.getClass();
                ew1Var.g(e12);
                throw e12;
            }
        } catch (IOException e13) {
            e = e13;
        }
        try {
            if (F == 0) {
                F = ew1Var.f(false);
                F.getClass();
                if (z2) {
                    vu1Var.o(qv5Var);
                    z2 = false;
                }
            }
            ((k46) F).a = sa6Var;
            ((k46) F).e = uv5Var.e;
            ((k46) F).k = jCurrentTimeMillis;
            ((k46) F).l = System.currentTimeMillis();
            m46 m46VarA2 = F.a();
            int i = m46VarA2.A;
            if (i == 100 || (102 <= i && i < 200)) {
                k46 k46VarF = ew1Var.f(false);
                k46VarF.getClass();
                if (z2) {
                    vu1Var.o(qv5Var);
                }
                k46VarF.a = sa6Var;
                k46VarF.e = uv5Var.e;
                k46VarF.k = jCurrentTimeMillis;
                k46VarF.l = System.currentTimeMillis();
                m46VarA2 = k46VarF.a();
                i = m46VarA2.A;
            }
            vu1Var.n(qv5Var, m46VarA2);
            if (this.a && i == 101) {
                k46 k46VarP = m46VarA2.p();
                k46VarP.g = rq7.c;
                m46VarA = k46VarP.a();
            } else {
                k46 k46VarP2 = m46VarA2.p();
                k46VarP2.g = ew1Var.e(m46VarA2);
                m46VarA = k46VarP2.a();
            }
            sa6 sa6Var2 = m46VarA.x;
            sa6Var2.getClass();
            if ("close".equalsIgnoreCase(((fr2) sa6Var2.A).a("Connection"))) {
                fw1Var.f().k();
            } else {
                String strA = m46VarA.C.a("Connection");
                if (strA == null) {
                    strA = null;
                }
                if ("close".equalsIgnoreCase(strA)) {
                    fw1Var.f().k();
                }
            }
            if (i == 204 || i == 205) {
                o46 o46Var = m46VarA.D;
                if ((o46Var != null ? o46Var.q() : -1L) > 0) {
                    StringBuilder sb = new StringBuilder("HTTP ");
                    sb.append(i);
                    sb.append(" had non-zero Content-Length: ");
                    o46 o46Var2 = m46VarA.D;
                    sb.append(o46Var2 != null ? Long.valueOf(o46Var2.q()) : null);
                    throw new ProtocolException(sb.toString());
                }
            }
            return m46VarA;
        } catch (IOException e14) {
            if (iOException == null) {
                throw e14;
            }
            hl0.d(iOException, e14);
            throw iOException;
        }
    }
}
