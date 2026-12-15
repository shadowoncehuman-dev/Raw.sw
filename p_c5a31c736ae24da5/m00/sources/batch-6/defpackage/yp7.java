package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class yp7 implements y47 {
    public final /* synthetic */ int x;
    public final /* synthetic */ b86 y;

    public /* synthetic */ yp7(b86 b86Var, int i) {
        this.x = i;
        this.y = b86Var;
    }

    public final Object k() {
        int i = this.x;
        b86 b86Var = this.y;
        switch (i) {
            case 0:
                b86Var.getClass();
                int i2 = xi0.e;
                fk6 fk6Var = new fk6();
                fk6Var.y = null;
                fk6Var.z = new ArrayList();
                fk6Var.A = null;
                fk6Var.x = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseE = b86Var.e();
                sQLiteDatabaseE.beginTransaction();
                try {
                    xi0 xi0Var = (xi0) b86.J(sQLiteDatabaseE.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new fm(b86Var, map, fk6Var, 12));
                    sQLiteDatabaseE.setTransactionSuccessful();
                    return xi0Var;
                } finally {
                    sQLiteDatabaseE.endTransaction();
                }
            default:
                long jI = b86Var.y.i() - b86Var.A.d;
                SQLiteDatabase sQLiteDatabaseE2 = b86Var.e();
                sQLiteDatabaseE2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jI)};
                    Cursor cursorRawQuery = sQLiteDatabaseE2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            b86Var.w(cursorRawQuery.getInt(0), zw3.z, cursorRawQuery.getString(1));
                        } catch (Throwable th) {
                            cursorRawQuery.close();
                            throw th;
                        }
                    }
                    cursorRawQuery.close();
                    int iDelete = sQLiteDatabaseE2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseE2.setTransactionSuccessful();
                    sQLiteDatabaseE2.endTransaction();
                    return Integer.valueOf(iDelete);
                } catch (Throwable th2) {
                    sQLiteDatabaseE2.endTransaction();
                    throw th2;
                }
        }
    }
}
