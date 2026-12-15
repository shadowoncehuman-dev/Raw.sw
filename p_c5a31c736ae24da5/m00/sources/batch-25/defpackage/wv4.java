package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wv4 implements xa0 {
    public final yv4 A;
    public final zt0 B;
    public volatile boolean C;
    public qv5 D;
    public Throwable E;
    public boolean F;
    public final s26 x;
    public final Object y;
    public final Object[] z;

    public wv4(s26 s26Var, Object obj, Object[] objArr, yv4 yv4Var, zt0 zt0Var) {
        this.x = s26Var;
        this.y = obj;
        this.z = objArr;
        this.A = yv4Var;
        this.B = zt0Var;
    }

    public final boolean G() {
        boolean z = true;
        if (this.C) {
            return true;
        }
        synchronized (this) {
            try {
                qv5 qv5Var = this.D;
                if (qv5Var == null || !qv5Var.M) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final qv5 a() {
        jv2 jv2VarH;
        s26 s26Var = this.x;
        un2[] un2VarArr = s26Var.k;
        Object[] objArr = this.z;
        int length = objArr.length;
        if (length != un2VarArr.length) {
            p70.s(dr0.l(d37.l("Argument count (", length, ") doesn't match expected count ("), un2VarArr.length, ")"));
            return null;
        }
        m26 m26Var = new m26(s26Var.d, s26Var.c, s26Var.e, s26Var.f, s26Var.g, s26Var.h, s26Var.i, s26Var.j);
        if (s26Var.l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            un2VarArr[i].c(m26Var, objArr[i]);
        }
        iv2 iv2Var = m26Var.d;
        if (iv2Var != null) {
            jv2VarH = iv2Var.b();
        } else {
            String str = m26Var.c;
            jv2 jv2Var = m26Var.b;
            jv2VarH = jv2Var.h(str);
            if (jv2VarH == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(jv2Var);
                String str2 = m26Var.c;
                sb.append(", Relative: ");
                sb.append(str2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        k26 wv0Var = m26Var.k;
        if (wv0Var == null) {
            vd2 vd2Var = m26Var.j;
            if (vd2Var != null) {
                wv0Var = new wd2(vd2Var.a, vd2Var.b);
            } else {
                xh4 xh4Var = m26Var.i;
                if (xh4Var != null) {
                    wv0Var = xh4Var.b();
                } else if (m26Var.h) {
                    wv0Var = k26.create(null, new byte[0]);
                }
            }
        }
        t94 t94Var = m26Var.g;
        rr5 rr5Var = m26Var.f;
        if (t94Var != null) {
            if (wv0Var != null) {
                wv0Var = new wv0(wv0Var, 4, t94Var);
            } else {
                rr5Var.G("Content-Type", t94Var.a);
            }
        }
        nc1 nc1Var = m26Var.e;
        nc1Var.getClass();
        nc1Var.y = jv2VarH;
        nc1Var.A = rr5Var.K().c();
        nc1Var.m(m26Var.a, wv0Var);
        nc1Var.q(u83.class, new u83(s26Var.a, this.y, s26Var.b, arrayList));
        sa6 sa6VarC = nc1Var.c();
        yv4 yv4Var = this.A;
        yv4Var.getClass();
        return new qv5(yv4Var, sa6VarC, false);
    }

    public final ya0 b() throws IOException {
        qv5 qv5Var = this.D;
        if (qv5Var != null) {
            return qv5Var;
        }
        Throwable th = this.E;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            qv5 qv5VarA = a();
            this.D = qv5VarA;
            return qv5VarA;
        } catch (IOException | Error | RuntimeException e) {
            vl8.M(e);
            this.E = e;
            throw e;
        }
    }

    public final l46 c(m46 m46Var) throws IOException {
        o46 o46Var = m46Var.D;
        k46 k46VarP = m46Var.p();
        k46VarP.g = new vv4(o46Var.w(), o46Var.q());
        m46 m46VarA = k46VarP.a();
        int i = m46VarA.A;
        if (i < 200 || i >= 300) {
            try {
                v50 v50Var = new v50();
                o46Var.B().U(v50Var);
                wv5 wv5Var = new wv5(o46Var.w(), o46Var.q(), v50Var, 1);
                if (m46VarA.i()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                l46 l46Var = new l46(m46VarA, null, wv5Var);
                o46Var.close();
                return l46Var;
            } catch (Throwable th) {
                o46Var.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            o46Var.close();
            if (m46VarA.i()) {
                return new l46(m46VarA, null, null);
            }
            p70.s("rawResponse must be successful response");
            return null;
        }
        x32 x32Var = new x32(o46Var);
        try {
            Object objI = this.B.i(x32Var);
            if (m46VarA.i()) {
                return new l46(m46VarA, objI, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = (IOException) x32Var.B;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    public final void cancel() {
        qv5 qv5Var;
        this.C = true;
        synchronized (this) {
            qv5Var = this.D;
        }
        if (qv5Var != null) {
            qv5Var.cancel();
        }
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final xa0 m36clone() {
        return new wv4(this.x, this.y, this.z, this.A, this.B);
    }

    public final void i(ib0 ib0Var) {
        qv5 qv5Var;
        Throwable th;
        synchronized (this) {
            try {
                if (this.F) {
                    throw new IllegalStateException("Already executed.");
                }
                this.F = true;
                qv5Var = this.D;
                th = this.E;
                if (qv5Var == null && th == null) {
                    try {
                        qv5 qv5VarA = a();
                        this.D = qv5VarA;
                        qv5Var = qv5VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        vl8.M(th);
                        this.E = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            ib0Var.P(this, th);
            return;
        }
        if (this.C) {
            qv5Var.cancel();
        }
        qv5Var.d(new d74(this, 25, ib0Var));
    }

    public final synchronized sa6 q0() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return ((qv5) b()).y;
    }

    public final Object clone() {
        return new wv4(this.x, this.y, this.z, this.A, this.B);
    }
}
