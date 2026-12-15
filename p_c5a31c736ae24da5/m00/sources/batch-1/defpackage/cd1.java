package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.imageutils.JfifUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cd1 implements hd1, y47 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ long z;

    public /* synthetic */ cd1(yh yhVar, Iterable iterable, pu puVar, long j) {
        this.x = 2;
        this.y = yhVar;
        this.B = iterable;
        this.A = puVar;
        this.z = j;
    }

    @Override // defpackage.hd1
    public ScheduledFuture a(r21 r21Var) {
        int i = this.x;
        Object obj = this.A;
        long j = this.z;
        Object obj2 = this.B;
        gd1 gd1Var = (gd1) this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return gd1Var.y.schedule(new fd1(gd1Var, (Runnable) obj2, r21Var, 1), j, (TimeUnit) obj);
            default:
                return gd1Var.y.schedule(new j60(gd1Var, (Callable) obj2, r21Var, 1), j, (TimeUnit) obj);
        }
    }

    @Override // defpackage.y47
    public Object k() {
        yh yhVar = (yh) this.y;
        Iterable iterable = (Iterable) this.B;
        pu puVar = (pu) this.A;
        b86 b86Var = (b86) yhVar.c;
        b86Var.getClass();
        if (iterable.iterator().hasNext()) {
            String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(b86.G(iterable));
            SQLiteDatabase sQLiteDatabaseE = b86Var.e();
            sQLiteDatabaseE.beginTransaction();
            try {
                sQLiteDatabaseE.compileStatement(strConcat).execute();
                Cursor cursorRawQuery = sQLiteDatabaseE.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        b86Var.w(cursorRawQuery.getInt(0), zw3.C, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseE.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseE.setTransactionSuccessful();
                sQLiteDatabaseE.endTransaction();
            } catch (Throwable th2) {
                sQLiteDatabaseE.endTransaction();
                throw th2;
            }
        }
        b86Var.p(new j84(((ck4) yhVar.g).i() + this.z, puVar));
        return null;
    }

    public /* synthetic */ cd1(gd1 gd1Var, Object obj, long j, TimeUnit timeUnit, int i) {
        this.x = i;
        this.y = gd1Var;
        this.B = obj;
        this.z = j;
        this.A = timeUnit;
    }
}
