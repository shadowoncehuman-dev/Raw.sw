package defpackage;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fe8 extends gf8 {
    public final ok A;
    public long B;
    public final ok z;

    public fe8(ni8 ni8Var) {
        super(ni8Var);
        this.A = new ok(0);
        this.z = new ok(0);
    }

    public final void h1(long j, String str) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (str == null || str.length() == 0) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Ad unit id must be a non-empty string");
        } else {
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.p1(new fa8(this, str, j, 0));
        }
    }

    public final void i1(long j, String str) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (str == null || str.length() == 0) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Ad unit id must be a non-empty string");
        } else {
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.p1(new fa8(this, str, j, 1));
        }
    }

    public final void j1(long j) {
        wl8 wl8Var = ((ni8) ((ko8) this).y).I;
        ni8.f(wl8Var);
        pl8 pl8VarM1 = wl8Var.m1(false);
        ok okVar = this.z;
        for (String str : (kk) okVar.keySet()) {
            l1(str, j - ((Long) okVar.get(str)).longValue(), pl8VarM1);
        }
        if (!okVar.isEmpty()) {
            k1(j - this.B, pl8VarM1);
        }
        m1(j);
    }

    public final void k1(long j, pl8 pl8Var) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (pl8Var == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.b("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.L.c(Long.valueOf(j), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            qp8.X1(pl8Var, bundle, true);
            fl8 fl8Var = ni8Var.J;
            ni8.f(fl8Var);
            fl8Var.n1("am", "_xa", bundle);
        }
    }

    public final void l1(String str, long j, pl8 pl8Var) {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        if (pl8Var == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.b("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                yg8 yg8Var2 = ni8Var.C;
                ni8.g(yg8Var2);
                yg8Var2.L.c(Long.valueOf(j), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            qp8.X1(pl8Var, bundle, true);
            fl8 fl8Var = ni8Var.J;
            ni8.f(fl8Var);
            fl8Var.n1("am", "_xu", bundle);
        }
    }

    public final void m1(long j) {
        ok okVar = this.z;
        Iterator it = ((kk) okVar.keySet()).iterator();
        while (it.hasNext()) {
            okVar.put((String) it.next(), Long.valueOf(j));
        }
        if (okVar.isEmpty()) {
            return;
        }
        this.B = j;
    }
}
