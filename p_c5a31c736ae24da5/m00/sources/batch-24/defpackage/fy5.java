package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fy5 extends dy5 {
    public final Object[] b;

    public fy5(vi4 vi4Var, Object[] objArr) {
        super(vi4Var);
        this.b = objArr;
    }

    public final ArrayList a() {
        dy5 ny5Var;
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            obj.getClass();
            Class<?> cls = obj.getClass();
            List list = by5.a;
            if (Enum.class.isAssignableFrom(cls)) {
                ny5Var = new ry5(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                ny5Var = new ey5(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                ny5Var = new fy5(null, (Object[]) obj);
            } else {
                ny5Var = obj instanceof Class ? new ny5(null, (Class) obj) : new ty5(null, obj);
            }
            arrayList.add(ny5Var);
        }
        return arrayList;
    }
}
