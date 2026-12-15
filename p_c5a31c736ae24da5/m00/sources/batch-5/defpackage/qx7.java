package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qx7 extends rx7 {
    public final float e;

    public qx7(ls5 ls5Var, Method method, float f) {
        super(ls5Var, "number", method);
        this.e = f;
    }

    public final Object a(Object obj, Context context) {
        return Float.valueOf(obj == null ? this.e : (float) ((Double) obj).doubleValue());
    }

    public qx7(ms5 ms5Var, Method method, int i, float f) {
        super(ms5Var, "number", method, i);
        this.e = f;
    }
}
