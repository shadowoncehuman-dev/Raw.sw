package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lx3 {
    public final List a;

    public lx3(List list) {
        this.a = list;
    }

    public final void a(String str) {
        str.getClass();
        b(ix3.Error, str, null);
    }

    public final void b(ix3 ix3Var, String str, Throwable th) {
        ix3.y.getClass();
        switch (ix3Var.ordinal()) {
            case 0:
            case 1:
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
            case ma5.STRING_FIELD_NUMBER /* 5 */:
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((k93) it.next()).a(ix3Var, str, th);
                }
                break;
            default:
                c82.b();
                break;
        }
    }
}
