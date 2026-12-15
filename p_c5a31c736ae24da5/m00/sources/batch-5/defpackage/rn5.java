package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rn5 extends SQLiteOpenHelper {
    public static rn5 A;
    public Context x;
    public SQLiteDatabase y;
    public long z;

    public final synchronized void e() {
        SQLiteDatabase sQLiteDatabase = this.y;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.y.close();
            this.y = null;
        }
    }

    public final synchronized void i() {
        SQLiteDatabase sQLiteDatabase = this.y;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            SQLiteException e = null;
            for (int i = 0; i < 2; i++) {
                try {
                    if (i > 0) {
                        synchronized (this) {
                            e();
                            this.x.deleteDatabase("RKStorage");
                        }
                    }
                    this.y = getWritableDatabase();
                    break;
                } catch (SQLiteException e2) {
                    e = e2;
                    try {
                        Thread.sleep(30L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            SQLiteDatabase sQLiteDatabase2 = this.y;
            if (sQLiteDatabase2 == null) {
                throw e;
            }
            sQLiteDatabase2.setMaximumSize(this.z);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE catalystLocalStorage (key TEXT PRIMARY KEY, value TEXT NOT NULL)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i != i2) {
            synchronized (this) {
                e();
                this.x.deleteDatabase("RKStorage");
            }
            onCreate(sQLiteDatabase);
        }
    }

    public final synchronized SQLiteDatabase p() {
        i();
        return this.y;
    }
}
