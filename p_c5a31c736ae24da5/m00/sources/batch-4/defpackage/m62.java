package defpackage;

import android.net.Uri;
import android.util.Log;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m62 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ n62 y;

    public /* synthetic */ m62(n62 n62Var, int i) {
        this.x = i;
        this.y = n62Var;
    }

    public final Object invoke() {
        int i = this.x;
        n62 n62Var = this.y;
        switch (i) {
            case 0:
                return Uri.fromFile(n62Var.getAppContext().h()) + "/";
            case 1:
                return Uri.fromFile(n62Var.getAppContext().c()) + "/";
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                try {
                    n62.d(n62Var, n62Var.getAppContext().h());
                    n62.d(n62Var, n62Var.getAppContext().c());
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.INSTANCE;
            default:
                try {
                    zj4.j(n62Var.d, new pf4());
                    break;
                } catch (IllegalStateException unused) {
                    Log.e(o62.a, "The scope does not have a job in it");
                }
                return Unit.INSTANCE;
        }
    }
}
