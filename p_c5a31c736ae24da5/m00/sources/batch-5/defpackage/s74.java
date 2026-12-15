package defpackage;

import android.os.RemoteException;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class s74 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ int x = 1;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ s74(x74 x74Var, jk6 jk6Var, int i, y74 y74Var, w74 w74Var) {
        this.z = x74Var;
        this.A = jk6Var;
        this.y = i;
        this.B = y74Var;
        this.C = w74Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.C;
        Object obj2 = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        switch (i) {
            case 0:
                x74 x74Var = (x74) obj4;
                jk6 jk6Var = (jk6) obj3;
                y74 y74Var = (y74) obj2;
                w74 w74Var = (w74) obj;
                if (!x74Var.g.j()) {
                    boolean zIsActive = ((y64) x74Var.k.y).a.isActive();
                    int i2 = this.y;
                    if (!zIsActive) {
                        StringBuilder sb = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb.append(jk6Var == null ? Integer.valueOf(i2) : jk6Var.b);
                        sb.append(", pid=");
                        sb.append(y74Var.a.b);
                        q40.I("MediaSessionLegacyStub", sb.toString());
                    } else {
                        r64 r64VarK = x74Var.K(y74Var);
                        r57 r57Var = x74Var.f;
                        if (jk6Var != null) {
                            if (!r57Var.O(r64VarK, jk6Var)) {
                            }
                        } else if (!r57Var.N(r64VarK, i2)) {
                        }
                        try {
                            w74Var.c(r64VarK);
                        } catch (RemoteException e) {
                            q40.J("MediaSessionLegacyStub", "Exception in " + r64VarK, e);
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                Pair pair = (Pair) obj3;
                ((y61) ((n94) obj4).y.i).P(((Integer) pair.first).intValue(), (z84) pair.second, (au3) obj2, (b64) obj, this.y);
                break;
        }
    }

    public /* synthetic */ s74(n94 n94Var, Pair pair, au3 au3Var, b64 b64Var, int i) {
        this.z = n94Var;
        this.A = pair;
        this.B = au3Var;
        this.C = b64Var;
        this.y = i;
    }
}
