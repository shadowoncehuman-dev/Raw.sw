package defpackage;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.reactnativecommunity.asyncstorage.AsyncStorageModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mm extends GuardedAsyncTask {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ ReadableArray b;
    public final /* synthetic */ AsyncStorageModule c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm(AsyncStorageModule asyncStorageModule, ReactApplicationContext reactApplicationContext, Callback callback, ReadableArray readableArray) {
        super(reactApplicationContext);
        this.c = asyncStorageModule;
        this.a = callback;
        this.b = readableArray;
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        WritableMap writableMapT;
        ReadableArray readableArray = this.b;
        AsyncStorageModule asyncStorageModule = this.c;
        boolean zB = AsyncStorageModule.b(asyncStorageModule);
        Callback callback = this.a;
        if (!zB) {
            callback.invoke(new Object[]{un2.t("Database Error")});
            return;
        }
        try {
            try {
                AsyncStorageModule.a(asyncStorageModule).p().beginTransaction();
                for (int i = 0; i < readableArray.size(); i += 999) {
                    int iMin = Math.min(readableArray.size() - i, 999);
                    SQLiteDatabase sQLiteDatabaseP = AsyncStorageModule.a(asyncStorageModule).p();
                    String strB = tn2.b(iMin);
                    String[] strArr = new String[iMin];
                    for (int i2 = 0; i2 < iMin; i2++) {
                        strArr[i2] = readableArray.getString(i + i2);
                    }
                    sQLiteDatabaseP.delete("catalystLocalStorage", strB, strArr);
                }
                AsyncStorageModule.a(asyncStorageModule).p().setTransactionSuccessful();
                try {
                    AsyncStorageModule.a(asyncStorageModule).p().endTransaction();
                    writableMapT = null;
                } catch (Exception e) {
                    g12.t("ReactNative", e.getMessage(), e);
                    writableMapT = un2.t(e.getMessage());
                }
            } catch (Throwable th) {
                try {
                    AsyncStorageModule.a(asyncStorageModule).p().endTransaction();
                } catch (Exception e2) {
                    g12.t("ReactNative", e2.getMessage(), e2);
                    un2.t(e2.getMessage());
                }
                throw th;
            }
        } catch (Exception e3) {
            g12.t("ReactNative", e3.getMessage(), e3);
            writableMapT = un2.t(e3.getMessage());
            try {
                AsyncStorageModule.a(asyncStorageModule).p().endTransaction();
            } catch (Exception e4) {
                g12.t("ReactNative", e4.getMessage(), e4);
            }
        }
        if (writableMapT != null) {
            callback.invoke(new Object[]{writableMapT});
        } else {
            callback.invoke(new Object[0]);
        }
    }
}
