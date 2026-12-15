package defpackage;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class u92 implements ix4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ FirebaseMessaging y;

    public /* synthetic */ u92(FirebaseMessaging firebaseMessaging, int i) {
        this.x = i;
        this.y = firebaseMessaging;
    }

    public final void onSuccess(Object obj) {
        int i = this.x;
        FirebaseMessaging firebaseMessaging = this.y;
        switch (i) {
            case 0:
                ve2.D(firebaseMessaging.b, firebaseMessaging.c, firebaseMessaging.j());
                break;
            case 1:
                sc7 sc7Var = (sc7) obj;
                if (firebaseMessaging.e.t()) {
                    sc7Var.f();
                }
                break;
            default:
                hk0 hk0Var = (hk0) obj;
                if (hk0Var != null) {
                    u53.w(hk0Var.x);
                    firebaseMessaging.i();
                }
                break;
        }
    }
}
