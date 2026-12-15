package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pm7 extends tm7 {
    public final /* synthetic */ Method b;
    public final /* synthetic */ int c;

    public pm7(Method method, int i) {
        this.b = method;
        this.c = i;
    }

    @Override // defpackage.tm7
    public final Object a(Class cls) {
        String strG = jm4.g(cls);
        if (strG == null) {
            return this.b.invoke(null, cls, Integer.valueOf(this.c));
        }
        p70.g("UnsafeAllocator is used for non-instantiable type: ".concat(strG));
        return null;
    }
}
