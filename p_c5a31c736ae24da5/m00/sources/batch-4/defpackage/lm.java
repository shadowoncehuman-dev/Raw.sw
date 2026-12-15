package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.reactnativecommunity.asyncstorage.AsyncStorageModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lm extends GuardedAsyncTask {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ ReadableArray b;
    public final /* synthetic */ AsyncStorageModule c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm(AsyncStorageModule asyncStorageModule, ReactApplicationContext reactApplicationContext, Callback callback, ReadableArray readableArray) {
        super(reactApplicationContext);
        this.c = asyncStorageModule;
        this.a = callback;
        this.b = readableArray;
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        WritableMap writableMapT;
        SQLiteDatabase sQLiteDatabaseP;
        ReadableArray readableArray = this.b;
        AsyncStorageModule asyncStorageModule = this.c;
        boolean zB = AsyncStorageModule.b(asyncStorageModule);
        Callback callback = this.a;
        if (!zB) {
            callback.invoke(new Object[]{un2.t("Database Error")});
            return;
        }
        SQLiteStatement sQLiteStatementCompileStatement = AsyncStorageModule.a(asyncStorageModule).p().compileStatement("INSERT OR REPLACE INTO catalystLocalStorage VALUES (?, ?);");
        try {
            try {
                AsyncStorageModule.a(asyncStorageModule).p().beginTransaction();
                for (int i = 0; i < readableArray.size(); i++) {
                    try {
                        if (readableArray.getArray(i).size() != 2) {
                            un2.t("Invalid Value");
                            sQLiteDatabaseP = AsyncStorageModule.a(asyncStorageModule).p();
                        } else if (readableArray.getArray(i).getString(0) == null) {
                            un2.t("Invalid key");
                            sQLiteDatabaseP = AsyncStorageModule.a(asyncStorageModule).p();
                        } else if (readableArray.getArray(i).getString(1) == null) {
                            un2.t("Invalid Value");
                            sQLiteDatabaseP = AsyncStorageModule.a(asyncStorageModule).p();
                        } else {
                            sQLiteStatementCompileStatement.clearBindings();
                            sQLiteStatementCompileStatement.bindString(1, readableArray.getArray(i).getString(0));
                            sQLiteStatementCompileStatement.bindString(2, readableArray.getArray(i).getString(1));
                            sQLiteStatementCompileStatement.execute();
                        }
                        sQLiteDatabaseP.endTransaction();
                        return;
                    } catch (Exception e) {
                        g12.t("ReactNative", e.getMessage(), e);
                        return;
                    }
                }
                AsyncStorageModule.a(asyncStorageModule).p().setTransactionSuccessful();
                try {
                    AsyncStorageModule.a(asyncStorageModule).p().endTransaction();
                    writableMapT = null;
                } catch (Exception e2) {
                    g12.t("ReactNative", e2.getMessage(), e2);
                    writableMapT = un2.t(e2.getMessage());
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
        } catch (Throwable th) {
            try {
                AsyncStorageModule.a(asyncStorageModule).p().endTransaction();
            } catch (Exception e5) {
                g12.t("ReactNative", e5.getMessage(), e5);
                un2.t(e5.getMessage());
            }
            throw th;
        }
    }
}
