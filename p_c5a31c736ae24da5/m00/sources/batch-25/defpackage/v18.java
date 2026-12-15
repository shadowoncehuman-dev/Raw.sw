package defpackage;

import java.io.Closeable;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v18 implements Closeable {
    public final boolean A;
    public boolean B;
    public int C;
    public long D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final v50 H;
    public final v50 I;
    public oc4 J;
    public final byte[] K;
    public final q60 x;
    public final bw5 y;
    public final boolean z;

    public v18(q60 q60Var, bw5 bw5Var, boolean z, boolean z2) {
        q60Var.getClass();
        bw5Var.getClass();
        this.x = q60Var;
        this.y = bw5Var;
        this.z = z;
        this.A = z2;
        this.H = new v50();
        this.I = new v50();
        this.K = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        oc4 oc4Var = this.J;
        if (oc4Var != null) {
            oc4Var.close();
        }
    }

    public final void e() throws ProtocolException {
        String strU0;
        short s;
        v18 v18Var;
        w18 w18Var;
        String strG;
        long j = this.D;
        if (j > 0) {
            this.x.C0(this.H, j);
        }
        switch (this.C) {
            case 8:
                v50 v50Var = this.H;
                long j2 = v50Var.y;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                tv5 tv5Var = null;
                if (j2 != 0) {
                    s = v50Var.readShort();
                    strU0 = this.H.u0();
                    if (s < 1000 || s >= 5000) {
                        strG = pa3.g(s, "Code must be in range [1000,5000): ");
                    } else {
                        strG = ((1004 > s || s >= 1007) && (1015 > s || s >= 3000)) ? null : bv0.g("Code ", s, " is reserved and may not be used.");
                    }
                    if (strG != null) {
                        throw new ProtocolException(strG);
                    }
                } else {
                    strU0 = "";
                    s = 1005;
                }
                bw5 bw5Var = this.y;
                bw5Var.getClass();
                if (s == -1) {
                    p70.s("Failed requirement.");
                    return;
                }
                synchronized (bw5Var) {
                    if (bw5Var.r != -1) {
                        throw new IllegalStateException("already closed");
                    }
                    bw5Var.r = s;
                    bw5Var.s = strU0;
                    if (bw5Var.q && bw5Var.o.isEmpty()) {
                        tv5 tv5Var2 = bw5Var.m;
                        bw5Var.m = null;
                        v18Var = bw5Var.i;
                        bw5Var.i = null;
                        w18Var = bw5Var.j;
                        bw5Var.j = null;
                        bw5Var.k.f();
                        tv5Var = tv5Var2;
                    } else {
                        v18Var = null;
                        w18Var = null;
                    }
                }
                try {
                    bw5Var.a.z(bw5Var, s, strU0);
                    if (tv5Var != null) {
                        bw5Var.a.y(bw5Var, s, strU0);
                        break;
                    }
                    if (tv5Var != null) {
                        rq7.c(tv5Var);
                    }
                    if (v18Var != null) {
                        rq7.c(v18Var);
                    }
                    if (w18Var != null) {
                        rq7.c(w18Var);
                    }
                    this.B = true;
                    return;
                } catch (Throwable th) {
                    if (tv5Var != null) {
                        rq7.c(tv5Var);
                    }
                    if (v18Var != null) {
                        rq7.c(v18Var);
                    }
                    if (w18Var != null) {
                        rq7.c(w18Var);
                    }
                    throw th;
                }
            case 9:
                bw5 bw5Var2 = this.y;
                v50 v50Var2 = this.H;
                x80 x80VarT = v50Var2.t(v50Var2.y);
                synchronized (bw5Var2) {
                    try {
                        x80VarT.getClass();
                        if (!bw5Var2.t && (!bw5Var2.q || !bw5Var2.o.isEmpty())) {
                            bw5Var2.n.add(x80VarT);
                            bw5Var2.f();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 10:
                bw5 bw5Var3 = this.y;
                v50 v50Var3 = this.H;
                x80 x80VarT2 = v50Var3.t(v50Var3.y);
                synchronized (bw5Var3) {
                    x80VarT2.getClass();
                    bw5Var3.v = false;
                }
                return;
            default:
                int i = this.C;
                byte[] bArr = rq7.a;
                String hexString = Integer.toHexString(i);
                hexString.getClass();
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    public final void i() throws ProtocolException {
        boolean z;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.B) {
            c82.l("closed");
            return;
        }
        q60 q60Var = this.x;
        long jH = q60Var.timeout().h();
        q60Var.timeout().b();
        try {
            byte b = q60Var.readByte();
            byte[] bArr = rq7.a;
            q60Var.timeout().g(jH, timeUnit);
            int i = b & 15;
            this.C = i;
            boolean z2 = (b & 128) != 0;
            this.E = z2;
            boolean z3 = (b & 8) != 0;
            this.F = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.z) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.G = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = q60Var.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & 127;
            this.D = j;
            if (j == 126) {
                this.D = q60Var.readShort() & 65535;
            } else if (j == 127) {
                long j2 = q60Var.readLong();
                this.D = j2;
                if (j2 < 0) {
                    String hexString = Long.toHexString(this.D);
                    hexString.getClass();
                    throw new ProtocolException("Frame length 0x" + hexString + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.F && this.D > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.K;
                bArr2.getClass();
                q60Var.readFully(bArr2);
            }
        } catch (Throwable th) {
            q60Var.timeout().g(jH, timeUnit);
            throw th;
        }
    }
}
