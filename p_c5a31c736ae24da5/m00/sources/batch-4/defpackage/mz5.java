package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mz5 extends vl8 {
    public final Method f = Class.class.getMethod("isRecord", null);
    public final Method g;
    public final Method h;
    public final Method i;

    public mz5() throws NoSuchMethodException {
        Method method = Class.class.getMethod("getRecordComponents", null);
        this.g = method;
        Class<?> componentType = method.getReturnType().getComponentType();
        this.h = componentType.getMethod("getName", null);
        this.i = componentType.getMethod("getType", null);
    }

    @Override // defpackage.vl8
    public final boolean B(Class cls) {
        try {
            return ((Boolean) this.f.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            a66.h("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return false;
        }
    }

    @Override // defpackage.vl8
    public final Method k(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            a66.h("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return null;
        }
    }

    @Override // defpackage.vl8
    public final Constructor l(Class cls) {
        try {
            Object[] objArr = (Object[]) this.g.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = (Class) this.i.invoke(objArr[i], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            a66.h("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return null;
        }
    }

    @Override // defpackage.vl8
    public final String[] v(Class cls) {
        try {
            Object[] objArr = (Object[]) this.g.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = (String) this.h.invoke(objArr[i], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            a66.h("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
            return null;
        }
    }
}
