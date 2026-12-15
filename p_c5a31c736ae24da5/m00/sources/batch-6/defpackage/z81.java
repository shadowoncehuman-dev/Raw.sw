package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z81 implements jt2 {
    public final /* synthetic */ b91 x;

    public z81(b91 b91Var) {
        this.x = b91Var;
    }

    public final void a() {
        this.x.B.remove(this);
    }

    public final boolean b(Uri uri, sw swVar, boolean z) {
        a91 a91Var;
        b91 b91Var = this.x;
        HashMap map = b91Var.A;
        if (b91Var.I == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            et2 et2Var = b91Var.G;
            String str = sq7.a;
            List list = et2Var.e;
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                a91 a91Var2 = (a91) map.get(((dt2) list.get(i2)).a);
                if (a91Var2 != null && jElapsedRealtime < a91Var2.E) {
                    i++;
                }
            }
            x53 x53VarP = b91Var.z.p(new zt3(1, 0, b91Var.G.e.size(), i), swVar);
            if (x53VarP != null && x53VarP.x == 2 && (a91Var = (a91) map.get(uri)) != null) {
                return a91.a(a91Var, x53VarP.y);
            }
        }
        return false;
    }
}
