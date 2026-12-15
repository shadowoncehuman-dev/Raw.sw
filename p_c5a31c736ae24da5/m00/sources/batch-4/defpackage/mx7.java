package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mx7 extends rx7 {
    public final boolean e;

    public mx7(ls5 ls5Var, Method method, boolean z) {
        super(ls5Var, "boolean", method);
        this.e = z;
    }

    @Override // defpackage.rx7
    public final Object a(Object obj, Context context) {
        return obj == null ? this.e : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
    }
}
