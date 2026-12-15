package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fc0 extends cc0 implements o40 {
    public final boolean g;
    public final Object h;

    /* JADX WARN: Illegal instructions before constructor call */
    public fc0(Method method, boolean z, Object obj) {
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : zk.Y(genericParameterTypes, 1, genericParameterTypes.length)));
        this.g = z;
        this.h = obj;
    }

    @Override // defpackage.cc0, defpackage.sb0
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        o90 o90Var = new o90(2);
        o90Var.b(this.h);
        o90Var.d(objArr);
        ArrayList arrayList = o90Var.b;
        return f(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
