package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xi2 extends SQLiteOpenHelper {
    public static final /* synthetic */ int E = 0;
    public final boolean A;
    public boolean B;
    public final ob5 C;
    public boolean D;
    public final Context x;
    public final z98 y;
    public final w50 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi2(Context context, String str, final z98 z98Var, final w50 w50Var, boolean z) {
        super(context, str, null, w50Var.y, new DatabaseErrorHandler() { // from class: ui2
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = xi2.E;
                sQLiteDatabase.getClass();
                z98 z98Var2 = z98Var;
                ti2 ti2Var = (ti2) z98Var2.y;
                if (ti2Var == null || !ti2Var.x.equals(sQLiteDatabase)) {
                    ti2Var = new ti2(sQLiteDatabase);
                    z98Var2.y = ti2Var;
                }
                SQLiteDatabase sQLiteDatabase2 = ti2Var.x;
                w50Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + ti2Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        w50.c(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                w50.c((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                w50.c(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    ti2Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        context.getClass();
        w50Var.getClass();
        this.x = context;
        this.y = z98Var;
        this.z = w50Var;
        this.A = z;
        this.C = new ob5(str == null ? dr0.e() : str, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        ob5 ob5Var = this.C;
        try {
            ob5Var.a(ob5Var.a);
            super.close();
            this.y.y = null;
            this.D = false;
        } finally {
            ob5Var.b();
        }
    }

    public final ti2 e(boolean z) {
        ob5 ob5Var = this.C;
        try {
            ob5Var.a((this.D || getDatabaseName() == null) ? false : true);
            this.B = false;
            SQLiteDatabase sQLiteDatabaseP = p(z);
            if (!this.B) {
                return i(sQLiteDatabaseP);
            }
            close();
            return e(z);
        } finally {
            ob5Var.b();
        }
    }

    public final ti2 i(SQLiteDatabase sQLiteDatabase) {
        z98 z98Var = this.y;
        z98Var.getClass();
        ti2 ti2Var = (ti2) z98Var.y;
        if (ti2Var != null && ti2Var.x.equals(sQLiteDatabase)) {
            return ti2Var;
        }
        ti2 ti2Var2 = new ti2(sQLiteDatabase);
        z98Var.y = ti2Var2;
        return ti2Var2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.B;
        w50 w50Var = this.z;
        if (!z && w50Var.y != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            w50Var.p(i(sQLiteDatabase));
        } catch (Throwable th) {
            throw new vi2(wi2.x, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            this.z.q(i(sQLiteDatabase));
        } catch (Throwable th) {
            throw new vi2(wi2.y, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.B = true;
        try {
            this.z.r(i(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new vi2(wi2.A, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.B) {
            try {
                this.z.s(i(sQLiteDatabase));
            } catch (Throwable th) {
                throw new vi2(wi2.B, th);
            }
        }
        this.D = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.B = true;
        try {
            this.z.v(i(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new vi2(wi2.z, th);
        }
    }

    public final SQLiteDatabase p(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        SQLiteDatabase readableDatabase2;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.D;
        Context context = this.x;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase3 = getReadableDatabase();
            readableDatabase3.getClass();
            return readableDatabase3;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase2 = getWritableDatabase();
                    readableDatabase2.getClass();
                } else {
                    readableDatabase2 = getReadableDatabase();
                    readableDatabase2.getClass();
                }
                return readableDatabase2;
            } catch (Throwable th) {
                Throwable th2 = th;
                if (th2 instanceof vi2) {
                    vi2 vi2Var = (vi2) th2;
                    int iOrdinal = vi2Var.x.ordinal();
                    th2 = vi2Var.y;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th2;
                    }
                    if (iOrdinal != 4) {
                        c82.b();
                        return null;
                    }
                    if (!(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                }
                if (!(th2 instanceof SQLiteException) || databaseName == null || !this.A) {
                    throw th2;
                }
                context.deleteDatabase(databaseName);
                try {
                    if (z) {
                        readableDatabase = getWritableDatabase();
                        readableDatabase.getClass();
                    } else {
                        readableDatabase = getReadableDatabase();
                        readableDatabase.getClass();
                    }
                    return readableDatabase;
                } catch (vi2 e) {
                    throw e.y;
                }
            }
        }
    }
}
