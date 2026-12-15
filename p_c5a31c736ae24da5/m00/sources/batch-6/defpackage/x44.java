package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x44 implements Handler.Callback {
    public final Handler x;
    public final /* synthetic */ y44 y;

    public x44(y44 y44Var, h44 h44Var) {
        this.y = y44Var;
        Handler handlerP = sq7.p(this);
        this.x = handlerP;
        h44Var.t(this, handlerP);
    }

    public final void a(long j) {
        Surface surface;
        y44 y44Var = this.y;
        hv7 hv7Var = y44Var.h1;
        if (this != y44Var.R1 || ((o44) y44Var).l0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            ((o44) y44Var).S0 = true;
            return;
        }
        try {
            y44Var.C0(j);
            nv7 nv7Var = y44Var.M1;
            if (!nv7Var.equals(nv7.d) && !nv7Var.equals(y44Var.N1)) {
                y44Var.N1 = nv7Var;
                hv7Var.a(nv7Var);
            }
            ((o44) y44Var).U0.e++;
            zt7 zt7Var = y44Var.k1;
            boolean z = zt7Var.e != 3;
            zt7Var.e = 3;
            zt7Var.l.getClass();
            zt7Var.g = sq7.O(SystemClock.elapsedRealtime());
            if (z && (surface = y44Var.w1) != null) {
                Handler handler = (Handler) hv7Var.x;
                if (handler != null) {
                    handler.post(new gv7(hv7Var, surface, SystemClock.elapsedRealtime(), 0));
                }
                y44Var.z1 = true;
            }
            y44Var.h0(j);
        } catch (fx1 e) {
            ((o44) y44Var).T0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = sq7.a;
        a(((((long) i) & 4294967295L) << 32) | (4294967295L & ((long) i2)));
        return true;
    }
}
