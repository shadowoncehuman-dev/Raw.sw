package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ti2 implements Closeable {
    public static final Lazy A;
    public static final Lazy B;
    public static final String[] y = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] z = new String[0];
    public final SQLiteDatabase x;

    static {
        u7 u7Var = new u7(16);
        fq3 fq3Var = fq3.y;
        A = ej2.A(fq3Var, u7Var);
        B = ej2.A(fq3Var, new u7(17));
    }

    public ti2(SQLiteDatabase sQLiteDatabase) {
        this.x = sQLiteDatabase;
    }

    public final void B(String str, Object[] objArr) {
        this.x.execSQL(str, objArr);
    }

    public final Cursor G(x37 x37Var) {
        final ri2 ri2Var = new ri2(x37Var);
        Cursor cursorRawQueryWithFactory = this.x.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: si2
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                x37 x37Var2 = ri2Var.x;
                sQLiteQuery.getClass();
                x37Var2.i(new zi2(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, x37Var.e(), z, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final void J() {
        this.x.setTransactionSuccessful();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.close();
    }

    public final void e() {
        this.x.beginTransaction();
    }

    public final void i() {
        this.x.beginTransactionNonExclusive();
    }

    public final boolean isOpen() {
        return this.x.isOpen();
    }

    public final boolean j0() {
        return this.x.inTransaction();
    }

    public final aj2 p(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.x.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new aj2(sQLiteStatementCompileStatement);
    }

    public final void q() {
        this.x.endTransaction();
    }

    public final void w(String str) {
        this.x.execSQL(str);
    }
}
