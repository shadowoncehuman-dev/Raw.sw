package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class zi2 implements w37 {
    public final SQLiteProgram x;

    public zi2(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.x = sQLiteProgram;
    }

    @Override // defpackage.w37
    public final void C(int i, double d) {
        this.x.bindDouble(i, d);
    }

    @Override // defpackage.w37
    public final void X(byte[] bArr, int i) {
        bArr.getClass();
        this.x.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.close();
    }

    @Override // defpackage.w37
    public final void h(int i, long j) {
        this.x.bindLong(i, j);
    }

    @Override // defpackage.w37
    public final void k(int i) {
        this.x.bindNull(i);
    }

    @Override // defpackage.w37
    public final void u(int i, String str) {
        str.getClass();
        this.x.bindString(i, str);
    }
}
