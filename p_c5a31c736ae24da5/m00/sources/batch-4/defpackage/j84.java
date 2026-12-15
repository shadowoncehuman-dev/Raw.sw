package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j84 implements v84, z76 {
    public final /* synthetic */ long x;
    public final /* synthetic */ Object y;

    public /* synthetic */ j84(long j, pu puVar) {
        this.x = j;
        this.y = puVar;
    }

    public Object apply(Object obj) {
        pu puVar = (pu) this.y;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.x));
        String str = puVar.a;
        hb5 hb5Var = puVar.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(kb5.a(hb5Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(kb5.a(hb5Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        return l74Var.q(r64Var, e33.o((y54) this.y), 0, this.x);
    }

    public /* synthetic */ j84(y54 y54Var, long j) {
        this.y = y54Var;
        this.x = j;
    }
}
