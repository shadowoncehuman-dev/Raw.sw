package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class yb0 extends ic0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public yb0(Field field, boolean z) {
        Type genericType = field.getGenericType();
        genericType.getClass();
        super(field, genericType, z ? field.getDeclaringClass() : null, new Type[0]);
    }

    public Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return ((Field) ((ic0) this).a).get(((ic0) this).c != null ? zk.d0(objArr) : null);
    }
}
