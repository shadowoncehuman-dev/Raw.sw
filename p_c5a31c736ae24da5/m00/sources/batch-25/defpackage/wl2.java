package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wl2 {
    public final s3 a;
    public final Object b;
    public final s3 c;
    public final vl2 d;
    public final Method e;

    public wl2(s3 s3Var, Object obj, s3 s3Var2, vl2 vl2Var, Class cls) {
        if (s3Var == null) {
            p70.s("Null containingTypeDefaultInstance");
            throw null;
        }
        if (vl2Var.y == a58.C && s3Var2 == null) {
            p70.s("Null messageDefaultInstance");
            throw null;
        }
        this.a = s3Var;
        this.b = obj;
        this.c = s3Var2;
        this.d = vl2Var;
        if (!x63.class.isAssignableFrom(cls)) {
            this.e = null;
            return;
        }
        try {
            this.e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            a66.h(pa3.n(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e);
            throw null;
        }
    }

    public final Object a(Object obj) {
        if (this.d.y.x != c58.F) {
            return obj;
        }
        try {
            return this.e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e) {
            a66.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            a66.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public final Object b(Object obj) {
        return this.d.y.x == c58.F ? Integer.valueOf(((x63) obj).a()) : obj;
    }
}
