package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class w92 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ FirebaseMessaging y;

    public /* synthetic */ w92(FirebaseMessaging firebaseMessaging, int i) {
        this.x = i;
        this.y = firebaseMessaging;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        FirebaseMessaging firebaseMessaging = this.y;
        switch (i) {
            case 0:
                if (firebaseMessaging.e.t()) {
                    firebaseMessaging.k();
                }
                break;
            default:
                Context context = firebaseMessaging.b;
                ua1.n(context);
                ve2.D(context, firebaseMessaging.c, firebaseMessaging.j());
                if (firebaseMessaging.j()) {
                    firebaseMessaging.i();
                }
                break;
        }
    }
}
