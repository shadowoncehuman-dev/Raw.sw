package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gt7 {
    public final ok a;
    public final ok b;
    public final ok c;

    public gt7(ok okVar, ok okVar2, ok okVar3) {
        this.a = okVar;
        this.b = okVar2;
        this.c = okVar3;
    }

    public abstract ht7 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ok okVar = this.c;
        Class cls2 = (Class) okVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        okVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        ok okVar = this.a;
        Method method = (Method) okVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, gt7.class.getClassLoader()).getDeclaredMethod("read", gt7.class);
        okVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        ok okVar = this.b;
        Method method = (Method) okVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, gt7.class);
        okVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((ht7) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((ht7) this).e.readParcelable(ht7.class.getClassLoader());
    }

    public final it7 h() {
        String string = ((ht7) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (it7) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            a66.h("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            a66.h("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            a66.h("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            a66.h("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((ht7) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((ht7) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(it7 it7Var) {
        if (it7Var == null) {
            ((ht7) this).e.writeString(null);
            return;
        }
        try {
            ((ht7) this).e.writeString(b(it7Var.getClass()).getName());
            ht7 ht7VarA = a();
            try {
                d(it7Var.getClass()).invoke(null, it7Var, ht7VarA);
                Parcel parcel = ht7VarA.e;
                int i = ht7VarA.i;
                if (i >= 0) {
                    int i2 = ht7VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                a66.h("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                a66.h("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                a66.h("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                a66.h("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            a66.h(it7Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
