package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h66 extends w50 {
    public final List A;
    public final w50 B;
    public final String C;
    public final String D;
    public h41 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h66(h41 h41Var, w50 w50Var, String str, String str2) {
        super(w50Var.y, 4);
        h41Var.getClass();
        this.A = h41Var.e;
        this.z = h41Var;
        this.B = w50Var;
        this.C = str;
        this.D = str2;
    }

    public final void q(ti2 ti2Var) throws IOException {
        Cursor cursorG = ti2Var.G(new zp6("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"));
        try {
            boolean z = false;
            if (cursorG.moveToFirst() && cursorG.getInt(0) == 0) {
                z = true;
            }
            cursorG.close();
            w50 w50Var = this.B;
            w50Var.b(ti2Var);
            if (!z) {
                y8 y8VarW = w50Var.w(ti2Var);
                if (!y8VarW.b) {
                    a66.e(y8VarW.c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = ti2Var.x;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + this.C + "')");
            w50Var.q(ti2Var);
            List list = this.A;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((oi0) it.next()).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(cursorG, th);
                throw th2;
            }
        }
    }

    public final void r(ti2 ti2Var, int i, int i2) throws IOException {
        v(ti2Var, i, i2);
    }

    public final void s(ti2 ti2Var) throws IOException {
        Cursor cursorG = ti2Var.G(new zp6("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
        try {
            boolean z = cursorG.moveToFirst() && cursorG.getInt(0) != 0;
            cursorG.close();
            w50 w50Var = this.B;
            String str = this.C;
            if (z) {
                Cursor cursorG2 = ti2Var.G(new zp6("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorG2.moveToFirst() ? cursorG2.getString(0) : null;
                    cursorG2.close();
                    if (!str.equals(string) && !this.D.equals(string)) {
                        a66.m(pa3.l("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", str, ", found: ", string));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(cursorG2, th);
                        throw th2;
                    }
                }
            } else {
                y8 y8VarW = w50Var.w(ti2Var);
                if (!y8VarW.b) {
                    a66.e(y8VarW.c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
                w50Var.t(ti2Var);
                SQLiteDatabase sQLiteDatabase = ti2Var.x;
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')");
            }
            w50Var.s(ti2Var);
            List list = this.A;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((oi0) it.next()).a(ti2Var);
                }
            }
            this.z = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                qj8.f(cursorG, th3);
                throw th4;
            }
        }
    }

    public final void v(ti2 ti2Var, int i, int i2) throws IOException {
        SQLiteDatabase sQLiteDatabase = ti2Var.x;
        h41 h41Var = this.z;
        w50 w50Var = this.B;
        if (h41Var != null) {
            d66 d66Var = h41Var.d;
            d66Var.getClass();
            List<ge4> listL = ak4.l(d66Var, i, i2);
            if (listL != null) {
                w50Var.u(ti2Var);
                for (ge4 ge4Var : listL) {
                    ge4Var.getClass();
                    ge4Var.a(ti2Var);
                }
                y8 y8VarW = w50Var.w(ti2Var);
                if (!y8VarW.b) {
                    a66.e(y8VarW.c, "Migration didn't properly handle: ");
                    return;
                }
                w50Var.t(ti2Var);
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + this.C + "')");
                return;
            }
        }
        h41 h41Var2 = this.z;
        if (h41Var2 == null || ak4.s(h41Var2, i, i2)) {
            a66.m(dr0.f(i, "A migration from ", i2, " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
            return;
        }
        if (h41Var2.s) {
            Cursor cursorG = ti2Var.G(new zp6("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'"));
            try {
                ms3 ms3VarB = hl0.B();
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(0);
                    string.getClass();
                    if (!u17.h0(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        ms3VarB.add(new Pair(string, Boolean.valueOf(t73.d(cursorG.getString(1), "view"))));
                    }
                }
                ms3 ms3VarI = hl0.i(ms3VarB);
                cursorG.close();
                ListIterator listIterator = ms3VarI.listIterator(0);
                while (true) {
                    ks3 ks3Var = (ks3) listIterator;
                    if (!ks3Var.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) ks3Var.next();
                    String str = (String) pair.x;
                    if (((Boolean) pair.y).booleanValue()) {
                        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(cursorG, th);
                    throw th2;
                }
            }
        } else {
            w50Var.f(ti2Var);
        }
        List list = this.A;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((oi0) it.next()).getClass();
            }
        }
        w50Var.b(ti2Var);
    }

    public final void p(ti2 ti2Var) {
    }
}
