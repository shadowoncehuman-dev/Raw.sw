package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class og8 extends ag8 {
    public static final String[] C = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};
    public final cc8 A;
    public boolean B;

    public og8(ni8 ni8Var) {
        super(ni8Var);
        this.A = new cc8(this, ((ni8) ((ko8) this).y).x);
    }

    public final boolean j1() {
        return false;
    }

    public final void k1() {
        int iDelete;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        try {
            SQLiteDatabase sQLiteDatabaseM1 = m1();
            if (sQLiteDatabaseM1 == null || (iDelete = sQLiteDatabaseM1.delete("messages", null, null)) <= 0) {
                return;
            }
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.L.c(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(e, "Error resetting local analytics data. error");
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0070 */
    public final boolean l1() {
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        if (!this.B && ni8Var.x.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseM1 = m1();
                            if (sQLiteDatabaseM1 != null) {
                                sQLiteDatabaseM1.beginTransaction();
                                sQLiteDatabaseM1.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseM1.setTransactionSuccessful();
                                sQLiteDatabaseM1.endTransaction();
                                sQLiteDatabaseM1.close();
                                return true;
                            }
                            this.B = true;
                        } catch (SQLiteException e) {
                            if (0 != 0 && sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.D.c(e, "Error deleting app launch break from local database");
                            this.B = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteDatabaseLockedException unused) {
                        SystemClock.sleep(i);
                        i += 20;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    } catch (SQLiteFullException e2) {
                        yg8 yg8Var2 = ni8Var.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.c(e2, "Error deleting app launch break from local database");
                        this.B = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                    throw th;
                }
            }
            yg8 yg8Var3 = ni8Var.C;
            ni8.g(yg8Var3);
            yg8Var3.G.b("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final SQLiteDatabase m1() {
        if (this.B) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.A.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.B = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0170 */
    /* JADX WARN: Code duplicated, block: B:124:0x0170 */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:78:0x0139 */
    /* JADX WARN: Code duplicated, block: B:88:0x0150 */
    /* JADX WARN: Code duplicated, block: B:95:0x016a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v17 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v21 */
    /* JADX WARN: Type inference failed for: r20v22 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    public final boolean n1(byte[] bArr, int i) throws Throwable {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseM1;
        SQLiteException e;
        boolean z;
        Cursor cursorRawQuery;
        SQLiteFullException e2;
        boolean z2;
        boolean z3;
        ni8 ni8Var = (ni8) ((ko8) this).y;
        f1();
        boolean z4 = false;
        z4 = false;
        if (!this.B) {
            qb8 qb8Var = ni8Var.A;
            yg8 yg8Var = ni8Var.C;
            wf8 wf8Var = xf8.b1;
            Cursor cursor = null;
            cursor = null;
            uq8 uq8VarK1 = qb8Var.q1(null, wf8Var) ? ni8Var.l().k1(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i));
            contentValues.put("entry", bArr);
            if (ni8Var.A.q1(null, wf8Var) && uq8VarK1 != null) {
                contentValues.put("app_version", uq8VarK1.z);
                contentValues.put("app_version_int", Long.valueOf(uq8VarK1.G));
            }
            int i2 = 5;
            int i3 = 5;
            int i4 = 0;
            ?? r20 = i;
            while (i4 < i2) {
                try {
                    try {
                        sQLiteDatabaseM1 = m1();
                        try {
                            if (sQLiteDatabaseM1 == null) {
                                this.B = true;
                            } else {
                                sQLiteDatabaseM1.beginTransaction();
                                cursorRawQuery = sQLiteDatabaseM1.rawQuery("select count(1) from messages", null);
                                long j = 0;
                                try {
                                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                                        j = cursorRawQuery.getLong(z4 ? 1 : 0);
                                    }
                                    try {
                                        try {
                                            if (j >= 100000) {
                                                ni8.g(yg8Var);
                                                yg8Var.D.b("Data loss, local db full");
                                                long j2 = 100001 - j;
                                                long jDelete = sQLiteDatabaseM1.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j2)});
                                                if (jDelete != j2) {
                                                    ni8.g(yg8Var);
                                                    a20 a20Var = yg8Var.D;
                                                    z = z4 ? 1 : 0;
                                                    try {
                                                        r20 = 1;
                                                        a20Var.e(Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete), "Different delete count than expected in local db. expected, received, difference");
                                                        z = z;
                                                        r20 = r20;
                                                    } catch (SQLiteFullException e3) {
                                                        e2 = e3;
                                                        z3 = z;
                                                        r20 = 1;
                                                        z = z3;
                                                        ni8.g(yg8Var);
                                                        yg8Var.D.c(e2, "Error writing entry; local database full");
                                                        this.B = true;
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM1 != null) {
                                                            sQLiteDatabaseM1.close();
                                                        }
                                                        i4++;
                                                        z4 = z ? 1 : 0;
                                                        i2 = 5;
                                                        r20 = r20;
                                                    } catch (SQLiteException e4) {
                                                        e = e4;
                                                        z2 = z;
                                                        r20 = 1;
                                                        z = z2;
                                                        if (sQLiteDatabaseM1 != null && sQLiteDatabaseM1.inTransaction()) {
                                                            sQLiteDatabaseM1.endTransaction();
                                                        }
                                                        ni8.g(yg8Var);
                                                        yg8Var.D.c(e, "Error writing entry to local database");
                                                        this.B = r20;
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                        if (sQLiteDatabaseM1 != null) {
                                                            sQLiteDatabaseM1.close();
                                                        }
                                                        i4++;
                                                        z4 = z ? 1 : 0;
                                                        i2 = 5;
                                                        r20 = r20;
                                                    }
                                                } else {
                                                    z = z4 ? 1 : 0;
                                                    r20 = 1;
                                                }
                                            } else {
                                                z = z4 ? 1 : 0;
                                                r20 = 1;
                                            }
                                            sQLiteDatabaseM1.insertOrThrow("messages", null, contentValues);
                                            sQLiteDatabaseM1.setTransactionSuccessful();
                                            sQLiteDatabaseM1.endTransaction();
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            sQLiteDatabaseM1.close();
                                            return r20;
                                        } catch (SQLiteDatabaseLockedException unused) {
                                            SystemClock.sleep(i3);
                                            i3 += 20;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabaseM1 != null) {
                                                sQLiteDatabaseM1.close();
                                            }
                                            i4++;
                                            z4 = z ? 1 : 0;
                                            i2 = 5;
                                            r20 = r20;
                                        }
                                    } catch (SQLiteFullException e5) {
                                        e2 = e5;
                                        z = z;
                                        r20 = r20;
                                        ni8.g(yg8Var);
                                        yg8Var.D.c(e2, "Error writing entry; local database full");
                                        this.B = true;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM1 != null) {
                                            sQLiteDatabaseM1.close();
                                        }
                                        i4++;
                                        z4 = z ? 1 : 0;
                                        i2 = 5;
                                        r20 = r20;
                                    } catch (SQLiteException e6) {
                                        e = e6;
                                        z = z;
                                        r20 = r20;
                                        if (sQLiteDatabaseM1 != null) {
                                            sQLiteDatabaseM1.endTransaction();
                                        }
                                        ni8.g(yg8Var);
                                        yg8Var.D.c(e, "Error writing entry to local database");
                                        this.B = r20;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM1 != null) {
                                            sQLiteDatabaseM1.close();
                                        }
                                        i4++;
                                        z4 = z ? 1 : 0;
                                        i2 = 5;
                                        r20 = r20;
                                    }
                                } catch (SQLiteDatabaseLockedException unused2) {
                                    z = z4 ? 1 : 0;
                                } catch (SQLiteFullException e7) {
                                    e2 = e7;
                                    z3 = z4 ? 1 : 0;
                                } catch (SQLiteException e8) {
                                    e = e8;
                                    z2 = z4 ? 1 : 0;
                                }
                            }
                        } catch (SQLiteDatabaseLockedException unused3) {
                            z = z4 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e9) {
                            e2 = e9;
                            z = z4 ? 1 : 0;
                            r20 = 1;
                            cursorRawQuery = null;
                        } catch (SQLiteException e10) {
                            e = e10;
                            z = z4 ? 1 : 0;
                            r20 = 1;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabaseM1 != null) {
                                sQLiteDatabaseM1.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursorRawQuery;
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z = z4 ? 1 : 0;
                    sQLiteDatabaseM1 = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e11) {
                    e2 = e11;
                    z = z4 ? 1 : 0;
                    sQLiteDatabaseM1 = null;
                    cursorRawQuery = null;
                    r20 = r20;
                } catch (SQLiteException e12) {
                    e = e12;
                    z = z4 ? 1 : 0;
                    r20 = 1;
                    sQLiteDatabaseM1 = null;
                    cursorRawQuery = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabaseM1 = null;
                }
            }
            boolean z5 = z4 ? 1 : 0;
            ni8.g(yg8Var);
            yg8Var.L.b("Failed to write entry to local database");
            return z5;
        }
        return z4;
    }
}
