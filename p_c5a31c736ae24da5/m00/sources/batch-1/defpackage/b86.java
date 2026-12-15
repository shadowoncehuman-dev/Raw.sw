package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b86 implements Closeable {
    public static final yr1 C = new yr1("proto");
    public final yt A;
    public final Provider B;
    public final wd6 x;
    public final ck4 y;
    public final ck4 z;

    public b86(ck4 ck4Var, ck4 ck4Var2, yt ytVar, wd6 wd6Var, Provider provider) {
        this.x = wd6Var;
        this.y = ck4Var;
        this.z = ck4Var2;
        this.A = ytVar;
        this.B = provider;
    }

    public static String G(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((hu) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object J(Cursor cursor, z76 z76Var) {
        try {
            return z76Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static Long i(SQLiteDatabase sQLiteDatabase, pu puVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(puVar.a, String.valueOf(kb5.a(puVar.c))));
        byte[] bArr = puVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public final Object B(y47 y47Var) {
        SQLiteDatabase sQLiteDatabaseE = e();
        ck4 ck4Var = this.z;
        long jI = ck4Var.i();
        while (true) {
            try {
                sQLiteDatabaseE.beginTransaction();
                try {
                    Object objK = y47Var.k();
                    sQLiteDatabaseE.setTransactionSuccessful();
                    return objK;
                } finally {
                    sQLiteDatabaseE.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (ck4Var.i() >= ((long) this.A.c) + jI) {
                    throw new x47("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.close();
    }

    public final SQLiteDatabase e() {
        wd6 wd6Var = this.x;
        Objects.requireNonNull(wd6Var);
        ck4 ck4Var = this.z;
        long jI = ck4Var.i();
        while (true) {
            try {
                return wd6Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (ck4Var.i() >= ((long) this.A.c) + jI) {
                    throw new x47("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object p(z76 z76Var) {
        SQLiteDatabase sQLiteDatabaseE = e();
        sQLiteDatabaseE.beginTransaction();
        try {
            Object objApply = z76Var.apply(sQLiteDatabaseE);
            sQLiteDatabaseE.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseE.endTransaction();
        }
    }

    public final ArrayList q(SQLiteDatabase sQLiteDatabase, pu puVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long lI = i(sQLiteDatabase, puVar);
        if (lI == null) {
            return arrayList;
        }
        J(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lI.toString()}, null, null, null, String.valueOf(i)), new fm(this, arrayList, puVar, 11));
        return arrayList;
    }

    public final void w(long j, zw3 zw3Var, String str) {
        p(new y76(j, str, zw3Var));
    }
}
