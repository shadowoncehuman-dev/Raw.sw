package defpackage;

import android.util.Log;
import com.facebook.react.fabric.ViewTransitionSnapshotManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ex7 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ ex7(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ((dx7) obj).invoke();
                break;
            case 1:
                ((dx7) obj).invoke();
                break;
            case 2:
                ((fx7) obj).invoke();
                break;
            case 3:
                ViewTransitionSnapshotManager.b((ViewTransitionSnapshotManager) obj);
                break;
            case 4:
                f58 f58Var = (f58) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + f58Var.a.getAction() + " finishing.");
                f58Var.b.d(null);
                break;
            default:
                fk6 fk6Var = (fk6) obj;
                ((b86) fk6Var.A).B(new k84(24, fk6Var));
                break;
        }
    }
}
