package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import io.sentry.a2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rd4 extends py implements Handler.Callback {
    public final so4 P;
    public final rx1 Q;
    public final Handler R;
    public final od4 S;
    public u53 T;
    public boolean U;
    public boolean V;
    public long W;
    public jd4 X;
    public long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd4(rx1 rx1Var, Looper looper) {
        Handler handler;
        super(5);
        so4 so4Var = so4.H;
        this.Q = rx1Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = sq7.a;
            handler = new Handler(looper, this);
        }
        this.R = handler;
        this.P = so4Var;
        this.S = new od4(1);
        this.Y = -9223372036854775807L;
    }

    public final int D(ue2 ue2Var) {
        if (this.P.K0(ue2Var)) {
            return py.b(ue2Var.O == 0 ? 4 : 2, 0, 0, 0);
        }
        return py.b(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e */
    public final void G(jd4 jd4Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            fd4[] fd4VarArr = jd4Var.a;
            if (i >= fd4VarArr.length) {
                return;
            }
            ue2 ue2VarA = fd4VarArr[i].a();
            if (ue2VarA != null) {
                so4 so4Var = this.P;
                if (so4Var.K0(ue2VarA)) {
                    u53 u53VarD0 = so4Var.D0(ue2VarA);
                    byte[] bArrC = fd4VarArr[i].c();
                    bArrC.getClass();
                    od4 od4Var = this.S;
                    od4Var.x();
                    od4Var.z(bArrC.length);
                    ((i61) od4Var).B.put(bArrC);
                    od4Var.A();
                    jd4 jd4VarL = u53VarD0.l(od4Var);
                    if (jd4VarL != null) {
                        G(jd4VarL, arrayList);
                    }
                } else {
                    arrayList.add(fd4VarArr[i]);
                }
            } else {
                arrayList.add(fd4VarArr[i]);
            }
            i++;
        }
    }

    public final long H(long j) {
        t78.s(j != -9223372036854775807L);
        t78.s(this.Y != -9223372036854775807L);
        return j - this.Y;
    }

    public final void I(jd4 jd4Var) {
        rx1 rx1Var = this.Q;
        wx1 wx1Var = rx1Var.x;
        d64 d64Var = wx1Var.s0;
        pt3 pt3Var = wx1Var.n;
        c64 c64VarA = d64Var.a();
        int i = 0;
        while (true) {
            fd4[] fd4VarArr = jd4Var.a;
            if (i >= fd4VarArr.length) {
                break;
            }
            fd4VarArr[i].b(c64VarA);
            i++;
        }
        wx1Var.s0 = new d64(c64VarA);
        d64 d64VarV0 = wx1Var.V0();
        if (!d64VarV0.equals(wx1Var.T)) {
            wx1Var.T = d64VarV0;
            pt3Var.c(14, new js(15, rx1Var));
        }
        pt3Var.c(28, new js(16, jd4Var));
        pt3Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            I((jd4) message.obj);
            return true;
        }
        a2.f();
        return false;
    }

    public final String k() {
        return "MetadataRenderer";
    }

    public final boolean m() {
        return this.V;
    }

    public final boolean o() {
        return true;
    }

    public final void p() {
        this.X = null;
        this.T = null;
        this.Y = -9223372036854775807L;
    }

    public final void r(boolean z, boolean z2, long j) {
        this.X = null;
        this.U = false;
        this.V = false;
    }

    public final void w(ue2[] ue2VarArr, long j, long j2, z84 z84Var) {
        this.T = this.P.D0(ue2VarArr[0]);
        jd4 jd4Var = this.X;
        if (jd4Var != null) {
            long j3 = jd4Var.b;
            long j4 = (this.Y + j3) - j2;
            if (j3 != j4) {
                jd4Var = new jd4(j4, jd4Var.a);
            }
            this.X = jd4Var;
        }
        this.Y = j2;
    }

    public final void z(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.U && this.X == null) {
                od4 od4Var = this.S;
                od4Var.x();
                d68 d68Var = ((py) this).z;
                d68Var.l();
                int iY = y(d68Var, od4Var, 0);
                if (iY == -4) {
                    if (od4Var.i(4)) {
                        this.U = true;
                    } else if (((i61) od4Var).D >= ((py) this).I) {
                        od4Var.G = this.W;
                        od4Var.A();
                        u53 u53Var = this.T;
                        String str = sq7.a;
                        jd4 jd4VarL = u53Var.l(od4Var);
                        if (jd4VarL != null) {
                            ArrayList arrayList = new ArrayList(jd4VarL.a.length);
                            G(jd4VarL, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.X = new jd4(H(((i61) od4Var).D), (fd4[]) arrayList.toArray(new fd4[0]));
                            }
                        }
                    }
                } else if (iY == -5) {
                    ue2 ue2Var = (ue2) d68Var.z;
                    ue2Var.getClass();
                    this.W = ue2Var.s;
                }
            }
            jd4 jd4Var = this.X;
            if (jd4Var == null || jd4Var.b > H(j)) {
                z = false;
            } else {
                jd4 jd4Var2 = this.X;
                Handler handler = this.R;
                if (handler != null) {
                    handler.obtainMessage(1, jd4Var2).sendToTarget();
                } else {
                    I(jd4Var2);
                }
                this.X = null;
                z = true;
            }
            if (this.U && this.X == null) {
                this.V = true;
            }
        }
    }
}
