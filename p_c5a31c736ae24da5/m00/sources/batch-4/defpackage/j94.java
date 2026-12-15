package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j94 implements Runnable {
    public final /* synthetic */ b64 A;
    public final /* synthetic */ int x;
    public final /* synthetic */ n94 y;
    public final /* synthetic */ Pair z;

    public /* synthetic */ j94(n94 n94Var, Pair pair, b64 b64Var, int i) {
        this.x = i;
        this.y = n94Var;
        this.z = pair;
        this.A = b64Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        b64 b64Var = this.A;
        Pair pair = this.z;
        n94 n94Var = this.y;
        switch (i) {
            case 0:
                y61 y61Var = (y61) n94Var.y.i;
                int iIntValue = ((Integer) pair.first).intValue();
                z84 z84Var = (z84) pair.second;
                z84Var.getClass();
                y61Var.j(iIntValue, z84Var, b64Var);
                break;
            default:
                ((y61) n94Var.y.i).i(((Integer) pair.first).intValue(), (z84) pair.second, b64Var);
                break;
        }
    }
}
