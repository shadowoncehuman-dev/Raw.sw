package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class bx implements rt0, pv0, Serializable {
    private final rt0<Object> completion;

    public bx(rt0 rt0Var) {
        this.completion = rt0Var;
    }

    public rt0<Unit> create(rt0<?> rt0Var) {
        rt0Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public pv0 getCallerFrame() {
        rt0<Object> rt0Var = this.completion;
        if (rt0Var instanceof pv0) {
            return (pv0) rt0Var;
        }
        return null;
    }

    public final rt0<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        y41 y41Var = (y41) getClass().getAnnotation(y41.class);
        String str = null;
        if (y41Var == null || y41Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? y41Var.l()[iIntValue] : -1;
        n21 n21Var = ua1.b;
        n21 n21Var2 = ua1.c;
        if (n21Var2 == null) {
            try {
                n21 n21Var3 = new n21(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                ua1.c = n21Var3;
                n21Var2 = n21Var3;
            } catch (Exception unused2) {
                ua1.c = n21Var;
                n21Var2 = n21Var;
            }
        }
        if (n21Var2 != n21Var && (method = (Method) n21Var2.x) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) n21Var2.y) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) n21Var2.z;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = y41Var.c();
        } else {
            strC = str + '/' + y41Var.c();
        }
        return new StackTraceElement(strC, y41Var.m(), y41Var.f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.rt0
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            bx bxVar = (bx) r2;
            rt0<Object> rt0Var = bxVar.completion;
            rt0Var.getClass();
            try {
                obj = bxVar.invokeSuspend(obj);
                if (obj == ov0.x) {
                    return;
                }
            } catch (Throwable th) {
                obj = new z46(th);
            }
            bxVar.releaseIntercepted();
            if (!(rt0Var instanceof bx)) {
                rt0Var.resumeWith(obj);
                return;
            }
            r2 = rt0Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public rt0<Unit> create(Object obj, rt0<?> rt0Var) {
        rt0Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
