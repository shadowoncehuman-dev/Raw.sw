package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cy5 extends qy5 {
    public final Annotation a;

    public cy5(Annotation annotation) {
        annotation.getClass();
        this.a = annotation;
    }

    public final ArrayList b() throws IllegalAccessException, InvocationTargetException {
        dy5 ny5Var;
        Annotation annotation = this.a;
        Method[] declaredMethods = yh7.q(yh7.m(annotation)).getDeclaredMethods();
        declaredMethods.getClass();
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            objInvoke.getClass();
            vi4 vi4VarE = vi4.e(method.getName());
            Class<?> cls = objInvoke.getClass();
            List list = by5.a;
            if (Enum.class.isAssignableFrom(cls)) {
                ny5Var = new ry5(vi4VarE, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                ny5Var = new ey5(vi4VarE, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                ny5Var = new fy5(vi4VarE, (Object[]) objInvoke);
            } else {
                ny5Var = objInvoke instanceof Class ? new ny5(vi4VarE, (Class) objInvoke) : new ty5(vi4VarE, objInvoke);
            }
            arrayList.add(ny5Var);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cy5) {
            return this.a == ((cy5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    public final String toString() {
        return cy5.class.getName() + ": " + this.a;
    }
}
