package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.SparseBooleanArray;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class u74 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ u74(yh yhVar, pu puVar, int i, Runnable runnable) {
        this.z = yhVar;
        this.A = puVar;
        this.y = i;
        this.B = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.B;
        int i2 = this.y;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case 0:
                List list = (List) obj2;
                r64 r64Var = (r64) obj;
                l74 l74Var = ((x74) ((qi2) obj3).A).g;
                if (i2 == -1) {
                    l74Var.t.w0(list);
                } else {
                    l74Var.t.W(i2, list);
                }
                new SparseBooleanArray().append(20, true);
                l74Var.p(r64Var);
                return;
            default:
                yh yhVar = (yh) obj3;
                pu puVar = (pu) obj2;
                Runnable runnable = (Runnable) obj;
                b86 b86Var = (b86) yhVar.f;
                try {
                    try {
                        b86 b86Var2 = (b86) yhVar.c;
                        Objects.requireNonNull(b86Var2);
                        b86Var.B(new yp7(b86Var2, 1));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) yhVar.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            b86Var.B(new w51(yhVar, i2, puVar));
                        } else {
                            yhVar.e(puVar, i2);
                        }
                        break;
                    } catch (x47 unused) {
                        ((n21) yhVar.d).E(puVar, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }

    public /* synthetic */ u74(qi2 qi2Var, int i, List list, r64 r64Var) {
        this.z = qi2Var;
        this.y = i;
        this.A = list;
        this.B = r64Var;
    }
}
