package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.reactnativecommunity.asyncstorage.AsyncStorageModule;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class km extends GuardedAsyncTask {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ ReadableArray b;
    public final /* synthetic */ AsyncStorageModule c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km(AsyncStorageModule asyncStorageModule, ReactApplicationContext reactApplicationContext, Callback callback, ReadableArray readableArray) {
        super(reactApplicationContext);
        this.c = asyncStorageModule;
        this.a = callback;
        this.b = readableArray;
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        AsyncStorageModule asyncStorageModule = this.c;
        boolean zB = AsyncStorageModule.b(asyncStorageModule);
        Callback callback = this.a;
        if (!zB) {
            callback.invoke(new Object[]{un2.t("Database Error"), null});
            return;
        }
        String[] strArr = {"key", "value"};
        HashSet<String> hashSet = new HashSet();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        int i = 0;
        while (true) {
            ReadableArray readableArray = this.b;
            if (i >= readableArray.size()) {
                callback.invoke(new Object[]{null, writableArrayCreateArray});
                return;
            }
            int iMin = Math.min(readableArray.size() - i, 999);
            SQLiteDatabase sQLiteDatabaseP = AsyncStorageModule.a(asyncStorageModule).p();
            String strB = tn2.b(iMin);
            String[] strArr2 = new String[iMin];
            for (int i2 = 0; i2 < iMin; i2++) {
                strArr2[i2] = readableArray.getString(i + i2);
            }
            ReadableArray readableArray2 = readableArray;
            Cursor cursorQuery = sQLiteDatabaseP.query("catalystLocalStorage", strArr, strB, strArr2, null, null, null);
            hashSet.clear();
            try {
                try {
                    if (cursorQuery.getCount() != readableArray2.size()) {
                        int i3 = i;
                        while (i3 < i + iMin) {
                            ReadableArray readableArray3 = readableArray2;
                            hashSet.add(readableArray3.getString(i3));
                            i3++;
                            readableArray2 = readableArray3;
                        }
                    }
                    if (cursorQuery.moveToFirst()) {
                        do {
                            WritableArray writableArrayCreateArray2 = Arguments.createArray();
                            writableArrayCreateArray2.pushString(cursorQuery.getString(0));
                            writableArrayCreateArray2.pushString(cursorQuery.getString(1));
                            writableArrayCreateArray.pushArray(writableArrayCreateArray2);
                            hashSet.remove(cursorQuery.getString(0));
                        } while (cursorQuery.moveToNext());
                    }
                    cursorQuery.close();
                    for (String str : hashSet) {
                        WritableArray writableArrayCreateArray3 = Arguments.createArray();
                        writableArrayCreateArray3.pushString(str);
                        writableArrayCreateArray3.pushNull();
                        writableArrayCreateArray.pushArray(writableArrayCreateArray3);
                    }
                    hashSet.clear();
                    i += 999;
                } catch (Exception e) {
                    g12.t("ReactNative", e.getMessage(), e);
                    callback.invoke(new Object[]{un2.t(e.getMessage()), null});
                    cursorQuery.close();
                    return;
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
    }
}
