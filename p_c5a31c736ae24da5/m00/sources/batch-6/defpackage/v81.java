package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class v81 implements yn0 {
    public final /* synthetic */ int x;
    public final /* synthetic */ nh5 y;

    public /* synthetic */ v81(nh5 nh5Var, int i) {
        this.x = i;
        this.y = nh5Var;
    }

    public final Object d(sa6 sa6Var) {
        int i = this.x;
        nh5 nh5Var = this.y;
        switch (i) {
            case 0:
                return new x81((Context) sa6Var.a(Context.class), ((l92) sa6Var.a(l92.class)).f(), sa6Var.b(nh5.a(pr2.class)), sa6Var.e(hc1.class), (Executor) sa6Var.n(nh5Var));
            default:
                return FirebaseMessagingRegistrar.a(nh5Var, sa6Var);
        }
    }
}
