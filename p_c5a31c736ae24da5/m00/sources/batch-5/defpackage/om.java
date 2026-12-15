package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.reactnativecommunity.asyncstorage.AsyncStorageModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class om extends GuardedAsyncTask {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ AsyncStorageModule b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om(AsyncStorageModule asyncStorageModule, ReactApplicationContext reactApplicationContext, Callback callback) {
        super(reactApplicationContext);
        this.b = asyncStorageModule;
        this.a = callback;
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        AsyncStorageModule.a(this.b).i();
        try {
            rn5 rn5VarA = AsyncStorageModule.a(this.b);
            synchronized (rn5VarA) {
                rn5VarA.p().delete("catalystLocalStorage", null, null);
            }
            this.a.invoke(new Object[0]);
        } catch (Exception e) {
            g12.t("ReactNative", e.getMessage(), e);
            this.a.invoke(new Object[]{un2.t(e.getMessage())});
        }
    }
}
