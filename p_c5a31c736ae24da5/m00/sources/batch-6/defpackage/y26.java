package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y26 implements eq0 {
    public final dk8 a;
    public final /* synthetic */ z26 b;

    public y26(z26 z26Var, dk8 dk8Var) {
        this.b = z26Var;
        this.a = dk8Var;
    }

    public final void a(boolean z) {
        if (z) {
            synchronized (this.b) {
                dk8 dk8Var = this.a;
                for (h26 h26Var : hl0.M((Set) dk8Var.z)) {
                    if (!h26Var.isComplete() && !h26Var.isCleared()) {
                        h26Var.clear();
                        if (dk8Var.y) {
                            ((HashSet) dk8Var.A).add(h26Var);
                        } else {
                            h26Var.begin();
                        }
                    }
                }
            }
        }
    }
}
