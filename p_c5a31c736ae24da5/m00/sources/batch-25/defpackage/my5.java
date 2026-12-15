package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class my5 extends qy5 implements aa3, ea3, kb3 {
    public final Class a;

    public my5(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    public final cy5 a(nf2 nf2Var) {
        Annotation[] declaredAnnotations;
        nf2Var.getClass();
        Class cls = this.a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return t78.w(declaredAnnotations, nf2Var);
    }

    public final List b() {
        Field[] declaredFields = this.a.getDeclaredFields();
        declaredFields.getClass();
        return ij6.W(new se7(new a92(zk.Q(declaredFields), false, jy5.x), ky5.x));
    }

    public final nf2 c() {
        return by5.a(this.a).a();
    }

    public final List d() {
        Method[] declaredMethods = this.a.getDeclaredMethods();
        declaredMethods.getClass();
        return ij6.W(new se7(new a92(zk.Q(declaredMethods), true, new z45(2, this)), ly5.x));
    }

    public final vi4 e() {
        Class cls = this.a;
        return cls.isAnonymousClass() ? vi4.e(m17.I0(cls.getName(), ".")) : vi4.e(cls.getSimpleName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof my5) {
            return t73.d(this.a, ((my5) obj).a);
        }
        return false;
    }

    public final ArrayList f() {
        Class cls = this.a;
        cls.getClass();
        r57 r57Var = u53.o;
        if (r57Var == null) {
            try {
                r57Var = new r57(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 13);
            } catch (NoSuchMethodException unused) {
                r57Var = new r57(null, null, null, null, 13);
            }
            u53.o = r57Var;
        }
        Method method = (Method) r57Var.B;
        Object[] objArr = method != null ? (Object[]) method.invoke(cls, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new yy5(obj));
        }
        return arrayList;
    }

    public final boolean g() throws IllegalAccessException, InvocationTargetException {
        Class cls = this.a;
        cls.getClass();
        r57 r57Var = u53.o;
        Boolean bool = null;
        if (r57Var == null) {
            try {
                r57Var = new r57(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 13);
            } catch (NoSuchMethodException unused) {
                r57Var = new r57(null, null, null, null, 13);
            }
            u53.o = r57Var;
        }
        Method method = (Method) r57Var.A;
        if (method != null) {
            Object objInvoke = method.invoke(cls, null);
            objInvoke.getClass();
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? dr1.x : t78.x(declaredAnnotations);
    }

    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new az5(typeVariable));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return my5.class.getName() + ": " + this.a;
    }
}
