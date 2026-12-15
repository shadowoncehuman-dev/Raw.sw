package defpackage;

import io.sentry.a2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class bm8 extends uk8 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb;
    protected co8 zzc;

    public bm8() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = co8.f;
    }

    public static bm8 k(Class cls) {
        Map map = zzd;
        bm8 bm8Var = (bm8) map.get(cls);
        if (bm8Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                bm8Var = (bm8) map.get(cls);
            } catch (ClassNotFoundException e) {
                c82.m("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (bm8Var != null) {
            return bm8Var;
        }
        bm8 bm8Var2 = (bm8) ((bm8) lo8.e(cls)).n(6);
        if (bm8Var2 != null) {
            map.put(cls, bm8Var2);
            return bm8Var2;
        }
        a2.f();
        return null;
    }

    public static void l(Class cls, bm8 bm8Var) {
        bm8Var.f();
        zzd.put(cls, bm8Var);
    }

    public static Object m(Method method, bm8 bm8Var, Object... objArr) {
        try {
            return method.invoke(bm8Var, objArr);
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

    @Override // defpackage.uk8
    public final int b(pn8 pn8Var) {
        if (e()) {
            int iH = pn8Var.h(this);
            if (iH >= 0) {
                return iH;
            }
            of7.f(String.valueOf(iH).length() + 42, iH);
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iH2 = pn8Var.h(this);
        if (iH2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iH2;
            return iH2;
        }
        of7.f(String.valueOf(iH2).length() + 42, iH2);
        return 0;
    }

    public final void d(hl8 hl8Var) {
        pn8 pn8VarA = ln8.c.a(getClass());
        jv6 jv6Var = hl8Var.a;
        if (jv6Var == null) {
            jv6Var = new jv6();
            Charset charset = jm8.a;
            jv6Var.x = hl8Var;
            hl8Var.a = jv6Var;
        }
        pn8VarA.e(this, jv6Var);
    }

    public final boolean e() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ln8.c.a(getClass()).d(this, (bm8) obj);
    }

    public final void f() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final xl8 g() {
        return (xl8) n(5);
    }

    public final xl8 h() {
        xl8 xl8Var = (xl8) n(5);
        xl8Var.e(this);
        return xl8Var;
    }

    public final int hashCode() {
        if (e()) {
            return ln8.c.a(getClass()).b(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iB = ln8.c.a(getClass()).b(this);
        this.zza = iB;
        return iB;
    }

    public final void i() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final int j() {
        if (e()) {
            int iH = ln8.c.a(getClass()).h(this);
            if (iH >= 0) {
                return iH;
            }
            of7.f(String.valueOf(iH).length() + 42, iH);
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iH2 = ln8.c.a(getClass()).h(this);
        if (iH2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iH2;
            return iH2;
        }
        of7.f(String.valueOf(iH2).length() + 42, iH2);
        return 0;
    }

    public abstract Object n(int i);

    public final String toString() {
        String string = super.toString();
        char[] cArr = en8.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        en8.b(this, sb, 0);
        return sb.toString();
    }
}
