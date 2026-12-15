package defpackage;

import android.content.Context;
import android.os.AsyncTask;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l25 extends s06 {
    public final r57 a;

    public l25(Context context) {
        context.getClass();
        kg1 kg1Var = new kg1(context, new bj4(2));
        this.a = new r57(kg1Var, context, kg1Var.b);
    }

    @Override // defpackage.s06
    public final void q() {
        r57 r57Var = this.a;
        if (((CxxInspectorPackagerConnection) r57Var.B) != null) {
            g12.s("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new pq5(2, r57Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
