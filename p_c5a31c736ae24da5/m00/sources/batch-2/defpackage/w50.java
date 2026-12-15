package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class w50 {
    public final /* synthetic */ int x;
    public int y;

    public /* synthetic */ w50(int i, int i2) {
        this.x = i2;
        this.y = i;
    }

    public static void c(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = t73.g(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public static String g(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public void a(int i) {
        this.y = i | this.y;
    }

    public abstract void b(ti2 ti2Var);

    public abstract void f(ti2 ti2Var);

    public boolean i(int i) {
        return (this.y & i) == i;
    }

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public abstract void q(ti2 ti2Var);

    public abstract void r(ti2 ti2Var, int i, int i2);

    public abstract void s(ti2 ti2Var);

    public abstract void t(ti2 ti2Var);

    public String toString() {
        switch (this.x) {
            case 2:
                return g(this.y);
            default:
                return super.toString();
        }
    }

    public abstract void u(ti2 ti2Var);

    public abstract void v(ti2 ti2Var, int i, int i2);

    public abstract y8 w(ti2 ti2Var);

    public /* synthetic */ w50() {
        this.x = 0;
    }

    public void p(ti2 ti2Var) {
    }
}
