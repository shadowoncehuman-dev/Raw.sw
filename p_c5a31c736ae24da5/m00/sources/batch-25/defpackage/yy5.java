package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class yy5 extends uy5 {
    public final Object a;

    public yy5(Object obj) {
        obj.getClass();
        this.a = obj;
    }

    @Override // defpackage.uy5
    public final Member b() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.a;
        obj.getClass();
        d68 d68Var = q23.i;
        Method method = null;
        if (d68Var == null) {
            Class<?> cls = obj.getClass();
            try {
                d68Var = new d68(cls.getMethod("getType", null), 17, cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                d68Var = new d68(null, 17, null);
            }
            q23.i = d68Var;
        }
        Method method2 = (Method) d68Var.z;
        if (method2 != null) {
            Object objInvoke = method2.invoke(obj, null);
            objInvoke.getClass();
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final zy5 f() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.a;
        obj.getClass();
        d68 d68Var = q23.i;
        Class cls = null;
        if (d68Var == null) {
            Class<?> cls2 = obj.getClass();
            try {
                d68Var = new d68(cls2.getMethod("getType", null), 17, cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                d68Var = new d68(null, 17, null);
            }
            q23.i = d68Var;
        }
        Method method = (Method) d68Var.y;
        if (method != null) {
            Object objInvoke = method.invoke(obj, null);
            objInvoke.getClass();
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new oy5(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
