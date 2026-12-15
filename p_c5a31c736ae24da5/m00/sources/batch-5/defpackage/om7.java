package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class om7 extends tm7 {
    public final /* synthetic */ Method b;
    public final /* synthetic */ Object c;

    public om7(Method method, Object obj) {
        this.b = method;
        this.c = obj;
    }

    @Override // defpackage.tm7
    public final Object a(Class cls) {
        String strG = jm4.g(cls);
        if (strG == null) {
            return this.b.invoke(this.c, cls);
        }
        p70.g("UnsafeAllocator is used for non-instantiable type: ".concat(strG));
        return null;
    }
}
