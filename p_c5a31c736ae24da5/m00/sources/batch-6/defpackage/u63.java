package defpackage;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.intent.IntentModule;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u63 implements LifecycleEventListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ u63(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final void onHostDestroy() {
        switch (this.x) {
            case 0:
            case 1:
                break;
            default:
                ar3 ar3Var = (ar3) ((WeakReference) this.y).get();
                if (ar3Var != null) {
                    ar3Var.onHostDestroy();
                }
                break;
        }
    }

    public final void onHostPause() {
        switch (this.x) {
            case 0:
            case 1:
                break;
            default:
                ar3 ar3Var = (ar3) ((WeakReference) this.y).get();
                if (ar3Var != null) {
                    ar3Var.onHostPause();
                }
                break;
        }
    }

    public final void onHostResume() {
        switch (this.x) {
            case 0:
                IntentModule.access$getReactApplicationContext((IntentModule) this.y).removeLifecycleEventListener(this);
                IntentModule intentModule = (IntentModule) this.y;
                synchronized (intentModule) {
                    ArrayList arrayList = new ArrayList(IntentModule.access$getPendingOpenURLPromises$p(intentModule));
                    IntentModule.access$getPendingOpenURLPromises$p(intentModule).clear();
                    IntentModule.access$setInitialURLListener$p(intentModule, null);
                    Iterator it = arrayList.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        Promise promise = (Promise) it.next();
                        promise.getClass();
                        intentModule.getInitialURL(promise);
                    }
                }
                return;
            case 1:
                if (yq5.e) {
                    ((Promise) this.y).resolve(null);
                }
                yq5.b.removeLifecycleEventListener(this);
                return;
            default:
                ar3 ar3Var = (ar3) ((WeakReference) this.y).get();
                if (ar3Var != null) {
                    ar3Var.onHostResume();
                    return;
                }
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
