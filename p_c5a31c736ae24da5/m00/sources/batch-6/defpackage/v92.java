package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class v92 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ FirebaseMessaging y;
    public final /* synthetic */ t77 z;

    public /* synthetic */ v92(FirebaseMessaging firebaseMessaging, t77 t77Var, int i) {
        this.x = i;
        this.y = firebaseMessaging;
        this.z = t77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                FirebaseMessaging firebaseMessaging = this.y;
                t77 t77Var = this.z;
                try {
                    t77Var.b(firebaseMessaging.a());
                    return;
                } catch (Exception e) {
                    t77Var.a(e);
                    return;
                }
            default:
                FirebaseMessaging firebaseMessaging2 = this.y;
                t77 t77Var2 = this.z;
                try {
                    sa6 sa6Var = firebaseMessaging2.c;
                    sa6Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    q23.d(sa6Var.P(sa6Var.I0(hd4.b((l92) sa6Var.y), "*", bundle)));
                    g36 g36VarE = FirebaseMessaging.e(firebaseMessaging2.b);
                    String strF = firebaseMessaging2.f();
                    String strB = hd4.b(firebaseMessaging2.a);
                    synchronized (g36VarE) {
                        String strC = g36.c(strF, strB);
                        SharedPreferences.Editor editorEdit = ((SharedPreferences) g36VarE.x).edit();
                        editorEdit.remove(strC);
                        editorEdit.commit();
                    }
                    t77Var2.b(null);
                    return;
                } catch (Exception e2) {
                    t77Var2.a(e2);
                    return;
                }
        }
    }
}
