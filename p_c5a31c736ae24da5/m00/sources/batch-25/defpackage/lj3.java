package defpackage;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lj3 implements pj2 {
    public final /* synthetic */ int x;
    public final nj3 y;

    public /* synthetic */ lj3(nj3 nj3Var, int i) {
        this.x = i;
        this.y = nj3Var;
    }

    public final Object invoke() throws zy2 {
        int i = this.x;
        nj3 nj3Var = this.y;
        switch (i) {
            case 0:
                return new mj3(nj3Var);
            default:
                Object objV = nj3Var.v();
                try {
                    Object obj = dk3.J;
                    Object objW = nj3Var.u() ? nj3Var.w() : null;
                    if (objW == obj) {
                        objW = null;
                    }
                    nj3Var.u();
                    AccessibleObject accessibleObject = objV != null ? (AccessibleObject) objV : null;
                    if (accessibleObject != null) {
                        accessibleObject.setAccessible(lq7.A(nj3Var));
                    }
                    if (objV == null) {
                        return null;
                    }
                    if (objV instanceof Field) {
                        return ((Field) objV).get(objW);
                    }
                    if (!(objV instanceof Method)) {
                        throw new AssertionError("delegate field/method " + objV + " neither field nor method");
                    }
                    int length = ((Method) objV).getParameterTypes().length;
                    if (length == 0) {
                        return ((Method) objV).invoke(null, null);
                    }
                    if (length == 1) {
                        Method method = (Method) objV;
                        if (objW == null) {
                            Class<?> cls = ((Method) objV).getParameterTypes()[0];
                            cls.getClass();
                            objW = uq7.e(cls);
                        }
                        return method.invoke(null, objW);
                    }
                    if (length == 2) {
                        Method method2 = (Method) objV;
                        Class<?> cls2 = ((Method) objV).getParameterTypes()[1];
                        cls2.getClass();
                        return method2.invoke(null, objW, uq7.e(cls2));
                    }
                    throw new AssertionError("delegate method " + objV + " should take 0, 1, or 2 parameters");
                } catch (IllegalAccessException e) {
                    throw new zy2("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e);
                }
        }
    }
}
