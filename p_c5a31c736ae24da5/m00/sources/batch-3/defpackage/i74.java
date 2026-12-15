package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i74 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ l74 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i74(l74 l74Var, Looper looper) {
        super(looper);
        this.c = l74Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        RemoteException e;
        int iD;
        l74 l74Var = this.c;
        x84 x84Var = l74Var.g;
        if (message.what != 1) {
            du3.b(message.what, "Invalid message what=");
            return;
        }
        i75 i75VarC = l74Var.s.c(l74Var.t.W0(), l74Var.t.U0(), l74Var.s.k);
        l74Var.s = i75VarC;
        boolean z = this.a;
        boolean z2 = this.b;
        i75 i75VarF = x84Var.f(i75VarC);
        r57 r57Var = x84Var.h;
        e33 e33VarT = r57Var.t();
        for (int i = 0; i < e33VarT.size(); i++) {
            r64 r64Var = (r64) e33VarT.get(i);
            try {
                f40 f40VarD = r57Var.D(r64Var);
                if (f40VarD != null) {
                    iD = f40VarD.d();
                } else if (!l74Var.h(r64Var)) {
                    break;
                } else {
                    iD = 0;
                }
                i75 i75VarC2 = r57Var.C(r64Var);
                if (i75VarC2 == null) {
                    r57Var.B(r64Var);
                    m55 m55VarB = ml6.B(r57Var.q(r64Var), l74Var.t.k());
                    try {
                        q64 q64Var = r64Var.d;
                        q64Var.getClass();
                        try {
                            q64Var.i(iD, i75VarC2 == null ? i75VarF : i75VarC2, m55VarB, z, z2);
                        } catch (DeadObjectException unused) {
                            x84Var.h.Q(r64Var);
                        } catch (RemoteException e2) {
                            e = e2;
                            q40.J("MediaSessionImpl", "Exception in " + r64Var, e);
                        }
                    } catch (DeadObjectException unused2) {
                        r64Var = r64Var;
                    } catch (RemoteException e3) {
                        e = e3;
                        r64Var = r64Var;
                    }
                }
            } catch (DeadObjectException unused3) {
                r64Var = r64Var;
            } catch (RemoteException e4) {
                e = e4;
                r64Var = r64Var;
            }
        }
        this.a = true;
        this.b = true;
    }
}
