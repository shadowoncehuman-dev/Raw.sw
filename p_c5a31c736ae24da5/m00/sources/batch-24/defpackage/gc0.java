package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gc0 extends cc0 implements o40 {
    public final Object[] g;

    /* JADX WARN: Illegal instructions before constructor call */
    public gc0(Method method, Object[] objArr) {
        Collection collectionS;
        method.getClass();
        objArr.getClass();
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        int length = objArr.length;
        if (length < 0) {
            p70.q(bv0.g("Requested element count ", length, " is less than zero."));
            throw null;
        }
        int length2 = genericParameterTypes.length - length;
        length2 = length2 < 0 ? 0 : length2;
        if (length2 < 0) {
            p70.q(bv0.g("Requested element count ", length2, " is less than zero."));
            throw null;
        }
        if (length2 == 0) {
            collectionS = dr1.x;
        } else {
            int length3 = genericParameterTypes.length;
            if (length2 >= length3) {
                collectionS = zk.x0(genericParameterTypes);
            } else if (length2 == 1) {
                collectionS = hl0.S(genericParameterTypes[length3 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length2);
                for (int i = length3 - length2; i < length3; i++) {
                    arrayList.add(genericParameterTypes[i]);
                }
                collectionS = arrayList;
            }
        }
        super(method, false, (Type[]) collectionS.toArray(new Type[0]));
        this.g = objArr;
    }

    @Override // defpackage.cc0, defpackage.sb0
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        o90 o90Var = new o90(2);
        o90Var.d(this.g);
        o90Var.d(objArr);
        ArrayList arrayList = o90Var.b;
        return f(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
