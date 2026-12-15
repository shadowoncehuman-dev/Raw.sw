package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zp7 implements y47 {
    public final /* synthetic */ int x;
    public final /* synthetic */ yh y;
    public final /* synthetic */ pu z;

    public /* synthetic */ zp7(yh yhVar, pu puVar, int i) {
        this.x = i;
        this.y = yhVar;
        this.z = puVar;
    }

    public final Object k() {
        Boolean bool;
        int i = this.x;
        pu puVar = this.z;
        yh yhVar = this.y;
        switch (i) {
            case 0:
                b86 b86Var = (b86) yhVar.c;
                SQLiteDatabase sQLiteDatabaseE = b86Var.e();
                sQLiteDatabaseE.beginTransaction();
                try {
                    Long lI = b86.i(sQLiteDatabaseE, puVar);
                    if (lI == null) {
                        bool = Boolean.FALSE;
                    } else {
                        Cursor cursorRawQuery = b86Var.e().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lI.toString()});
                        try {
                            Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                            cursorRawQuery.close();
                            bool = boolValueOf;
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    sQLiteDatabaseE.setTransactionSuccessful();
                    sQLiteDatabaseE.endTransaction();
                    return bool;
                } catch (Throwable th2) {
                    sQLiteDatabaseE.endTransaction();
                    throw th2;
                }
            default:
                b86 b86Var2 = (b86) yhVar.c;
                b86Var2.getClass();
                return (Iterable) b86Var2.p(new m60(b86Var2, 19, puVar));
        }
    }
}
