package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class px7 extends rx7 {
    public final double e;

    public px7(ls5 ls5Var, Method method, double d) {
        super(ls5Var, "number", method);
        this.e = d;
    }

    public final Object a(Object obj, Context context) {
        return Double.valueOf(obj == null ? this.e : ((Double) obj).doubleValue());
    }

    public px7(ms5 ms5Var, Method method, int i, double d) {
        super(ms5Var, "number", method, i);
        this.e = d;
    }
}
