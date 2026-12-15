package defpackage;

import android.database.Cursor;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.reactnativecommunity.asyncstorage.AsyncStorageModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pm extends GuardedAsyncTask {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ AsyncStorageModule b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm(AsyncStorageModule asyncStorageModule, ReactApplicationContext reactApplicationContext, Callback callback) {
        super(reactApplicationContext);
        this.b = asyncStorageModule;
        this.a = callback;
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        AsyncStorageModule asyncStorageModule = this.b;
        boolean zB = AsyncStorageModule.b(asyncStorageModule);
        Callback callback = this.a;
        if (!zB) {
            callback.invoke(new Object[]{un2.t("Database Error"), null});
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Cursor cursorQuery = AsyncStorageModule.a(asyncStorageModule).p().query("catalystLocalStorage", new String[]{"key"}, null, null, null, null, null);
        try {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        writableArrayCreateArray.pushString(cursorQuery.getString(0));
                    } while (cursorQuery.moveToNext());
                }
                cursorQuery.close();
                callback.invoke(new Object[]{null, writableArrayCreateArray});
            } catch (Exception e) {
                g12.t("ReactNative", e.getMessage(), e);
                callback.invoke(new Object[]{un2.t(e.getMessage()), null});
                cursorQuery.close();
            }
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }
}
