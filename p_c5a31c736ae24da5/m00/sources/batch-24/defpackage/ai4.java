package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ai4 implements Closeable {
    public static final gy4 E;
    public int A;
    public boolean B;
    public boolean C;
    public vm D;
    public final q60 x;
    public final x80 y;
    public final x80 z;

    static {
        x80 x80Var = x80.A;
        E = bj2.n(new x80[]{pr2.j("\r\n"), pr2.j("--"), pr2.j(" "), pr2.j("\t")});
    }

    public ai4(o46 o46Var) throws ProtocolException {
        String strA;
        o46Var.getClass();
        q60 q60VarB = o46Var.B();
        t94 t94VarW = o46Var.w();
        if (t94VarW == null || (strA = t94VarW.a("boundary")) == null) {
            throw new ProtocolException("expected the Content-Type to have a boundary parameter");
        }
        q60VarB.getClass();
        this.x = q60VarB;
        v50 v50Var = new v50();
        v50Var.L0("--");
        v50Var.L0(strA);
        this.y = v50Var.t(v50Var.y);
        v50 v50Var2 = new v50();
        v50Var2.L0("\r\n--");
        v50Var2.L0(strA);
        this.z = v50Var2.t(v50Var2.y);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.B) {
            return;
        }
        this.B = true;
        this.D = null;
        this.x.close();
    }

    public final long e(long j) {
        x80 x80Var = this.z;
        long jC = x80Var.c();
        q60 q60Var = this.x;
        q60Var.w0(jC);
        v50 v50VarF = q60Var.f();
        v50VarF.getClass();
        x80Var.getClass();
        byte[] bArr = g.a;
        long jA = g.a(v50VarF, x80Var, 0L, Long.MAX_VALUE, x80Var.c());
        return jA == -1 ? Math.min(j, (q60Var.f().y - ((long) x80Var.c())) + 1) : Math.min(j, jA);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d */
    /* JADX WARN: Code duplicated, block: B:56:0x0031 */
    /* JADX WARN: Code duplicated, block: B:57:? */
    public final o42 i() throws ProtocolException {
        long jE;
        if (this.B) {
            a66.m("closed");
            return null;
        }
        if (this.C) {
            return null;
        }
        int i = this.A;
        q60 q60Var = this.x;
        if (i == 0) {
            x80 x80Var = this.y;
            if (q60Var.r(0L, x80Var)) {
                q60Var.skip(x80Var.c());
            } else {
                while (true) {
                    jE = e(8192L);
                    if (jE != 0) {
                        break;
                    }
                    q60Var.skip(jE);
                }
                q60Var.skip(this.z.c());
            }
        } else {
            while (true) {
                jE = e(8192L);
                if (jE != 0) {
                    break;
                    break;
                }
                q60Var.skip(jE);
            }
            q60Var.skip(this.z.c());
        }
        boolean z = false;
        while (true) {
            int iH = q60Var.H(E);
            if (iH == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iH == 0) {
                this.A++;
                rr5 rr5Var = new rr5(18);
                long length = 262144;
                while (true) {
                    String strO = q60Var.O(length);
                    length -= (long) strO.length();
                    if (strO.length() == 0) {
                        fr2 fr2VarK = rr5Var.K();
                        vm vmVar = new vm(this);
                        this.D = vmVar;
                        return new o42(fr2VarK, new mv5(vmVar), 1);
                    }
                    rr5Var.H(strO);
                }
            } else {
                if (iH == 1) {
                    if (z) {
                        throw new ProtocolException("unexpected characters after boundary");
                    }
                    if (this.A == 0) {
                        throw new ProtocolException("expected at least 1 part");
                    }
                    this.C = true;
                    return null;
                }
                if (iH == 2 || iH == 3) {
                    z = true;
                }
            }
        }
    }
}
