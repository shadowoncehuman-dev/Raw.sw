package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class y76 implements z76, y47 {
    public final /* synthetic */ long x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ y76(long j, Object obj, Object obj2) {
        this.y = obj;
        this.z = obj2;
        this.x = j;
    }

    public Object apply(Object obj) {
        String str = (String) this.y;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i = ((zw3) this.z).x;
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
        try {
            boolean z = cursorRawQuery.getCount() > 0;
            cursorRawQuery.close();
            long j = this.x;
            if (z) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public Object k() {
        yh yhVar = (yh) this.y;
        pu puVar = (pu) this.z;
        b86 b86Var = (b86) yhVar.c;
        long jI = ((ck4) yhVar.g).i() + this.x;
        b86Var.getClass();
        b86Var.p(new j84(jI, puVar));
        return null;
    }
}
