package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lo6 implements dn5 {
    public final WeakReference a;

    public lo6(Context context) {
        context.getClass();
        qm5 qm5Var = context instanceof qm5 ? (qm5) context : null;
        if (qm5Var != null) {
            this.a = new WeakReference(qm5Var);
        } else {
            p70.s("The `activityContext` argument of SharingReactActivityLifecycleListener must be a ReactActivity");
            throw null;
        }
    }

    public final void onCreate(Activity activity, Bundle bundle) {
        if ((activity != null ? activity.getIntent() : null) != null) {
            Intent intent = activity.getIntent();
            intent.getClass();
            if (sn2.v(intent)) {
                tn2.g = new Intent(activity.getIntent());
                Uri uriO = sn2.o((qm5) activity);
                if (uriO != null) {
                    activity.getIntent().setAction("android.intent.action.VIEW");
                    activity.getIntent().setData(uriO);
                }
            }
        }
    }

    public final boolean onNewIntent(Intent intent) {
        so5 so5Var;
        qm5 qm5Var = (qm5) this.a.get();
        if (qm5Var != null && intent != null && sn2.v(intent)) {
            tn2.g = intent;
            tn5 reactDelegate = qm5Var.W.getReactDelegate();
            ReactContext reactContextC = (reactDelegate == null || (so5Var = reactDelegate.f) == null) ? null : ((ReactHostImpl) so5Var).c();
            DeviceEventManagerModule deviceEventManagerModule = reactContextC != null ? (DeviceEventManagerModule) reactContextC.getNativeModule(DeviceEventManagerModule.class) : null;
            Uri uriO = sn2.o(qm5Var);
            if (uriO != null && deviceEventManagerModule != null) {
                deviceEventManagerModule.emitNewIntentReceived(uriO);
            }
        }
        return false;
    }
}
