package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.aw4;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = fa2.r("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        fa2 fa2VarM = fa2.m();
        String str = a;
        fa2VarM.a(str, "Requesting diagnostics");
        try {
            o58 o58VarA = o58.a(context);
            nx4 nx4VarB = new aw4(DiagnosticsWorker.class).b();
            o58VarA.getClass();
            List listSingletonList = Collections.singletonList(nx4VarB);
            if (listSingletonList.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new i58(o58VarA, null, listSingletonList).a();
        } catch (IllegalStateException e) {
            fa2.m().l(str, "WorkManager is not initialized", e);
        }
    }
}
