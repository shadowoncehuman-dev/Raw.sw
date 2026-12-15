package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hd6 {
    public static final List a = hl0.T(Application.class, yc6.class);
    public static final List b = hl0.S(yc6.class);

    public static final Constructor a(Class cls, List list) {
        list.getClass();
        a3 a3VarP = ua1.p(cls.getConstructors());
        while (a3VarP.hasNext()) {
            Constructor constructor = (Constructor) a3VarP.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listX0 = zk.x0(parameterTypes);
            if (list.equals(listX0)) {
                return constructor;
            }
            if (list.size() == listX0.size() && listX0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final tx7 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (tx7) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            a66.h(pa3.i("Failed to access ", cls), e);
            return null;
        } catch (InstantiationException e2) {
            a66.h(pa3.k("A ", " cannot be instantiated.", cls), e2);
            return null;
        } catch (InvocationTargetException e3) {
            a66.h(pa3.i("An exception happened in constructor of ", cls), e3.getCause());
            return null;
        }
    }
}
