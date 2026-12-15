package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gb3 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final uh0 e;
    public static final nf2 f;
    public static final uh0 g;
    public static final HashMap h;
    public static final HashMap i;
    public static final HashMap j;
    public static final HashMap k;
    public static final HashMap l;
    public static final HashMap m;
    public static final List n;

    static {
        StringBuilder sb = new StringBuilder();
        zk2 zk2Var = zk2.c;
        sb.append(zk2Var.a);
        sb.append('.');
        sb.append(zk2Var.b);
        a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        al2 al2Var = al2.c;
        sb2.append(al2Var.a);
        sb2.append('.');
        sb2.append(al2Var.b);
        b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        cl2 cl2Var = cl2.c;
        sb3.append(cl2Var.a);
        sb3.append('.');
        sb3.append(cl2Var.b);
        c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        bl2 bl2Var = bl2.c;
        sb4.append(bl2Var.a);
        sb4.append('.');
        sb4.append(bl2Var.b);
        d = sb4.toString();
        uh0 uh0VarL = yh7.L(new nf2("kotlin.jvm.functions.FunctionN"));
        e = uh0VarL;
        f = uh0VarL.a();
        g = ry6.u;
        d(Class.class);
        h = new HashMap();
        i = new HashMap();
        j = new HashMap();
        k = new HashMap();
        l = new HashMap();
        m = new HashMap();
        uh0 uh0VarL2 = yh7.L(uy6.B);
        nf2 nf2Var = uy6.J;
        nf2 nf2Var2 = uh0VarL2.a;
        fb3 fb3Var = new fb3(d(Iterable.class), uh0VarL2, new uh0(nf2Var2, qj8.B(nf2Var, nf2Var2), false));
        uh0 uh0VarL3 = yh7.L(uy6.A);
        nf2 nf2Var3 = uy6.I;
        nf2 nf2Var4 = uh0VarL3.a;
        fb3 fb3Var2 = new fb3(d(Iterator.class), uh0VarL3, new uh0(nf2Var4, qj8.B(nf2Var3, nf2Var4), false));
        uh0 uh0VarL4 = yh7.L(uy6.C);
        nf2 nf2Var5 = uy6.K;
        nf2 nf2Var6 = uh0VarL4.a;
        fb3 fb3Var3 = new fb3(d(Collection.class), uh0VarL4, new uh0(nf2Var6, qj8.B(nf2Var5, nf2Var6), false));
        uh0 uh0VarL5 = yh7.L(uy6.D);
        nf2 nf2Var7 = uy6.L;
        nf2 nf2Var8 = uh0VarL5.a;
        fb3 fb3Var4 = new fb3(d(List.class), uh0VarL5, new uh0(nf2Var8, qj8.B(nf2Var7, nf2Var8), false));
        uh0 uh0VarL6 = yh7.L(uy6.F);
        nf2 nf2Var9 = uy6.N;
        nf2 nf2Var10 = uh0VarL6.a;
        fb3 fb3Var5 = new fb3(d(Set.class), uh0VarL6, new uh0(nf2Var10, qj8.B(nf2Var9, nf2Var10), false));
        uh0 uh0VarL7 = yh7.L(uy6.E);
        nf2 nf2Var11 = uy6.M;
        nf2 nf2Var12 = uh0VarL7.a;
        fb3 fb3Var6 = new fb3(d(ListIterator.class), uh0VarL7, new uh0(nf2Var12, qj8.B(nf2Var11, nf2Var12), false));
        nf2 nf2Var13 = uy6.G;
        uh0 uh0VarL8 = yh7.L(nf2Var13);
        nf2 nf2Var14 = uy6.O;
        nf2 nf2Var15 = uh0VarL8.a;
        fb3 fb3Var7 = new fb3(d(Map.class), uh0VarL8, new uh0(nf2Var15, qj8.B(nf2Var14, nf2Var15), false));
        uh0 uh0VarD = yh7.L(nf2Var13).d(uy6.H.a.f());
        nf2 nf2Var16 = uy6.P;
        nf2 nf2Var17 = uh0VarD.a;
        List<fb3> listT = hl0.T(new fb3[]{fb3Var, fb3Var2, fb3Var3, fb3Var4, fb3Var5, fb3Var6, fb3Var7, new fb3(d(Map.Entry.class), uh0VarD, new uh0(nf2Var17, qj8.B(nf2Var16, nf2Var17), false))});
        n = listT;
        c(Object.class, uy6.a);
        c(String.class, uy6.f);
        c(CharSequence.class, uy6.e);
        b(Throwable.class, uy6.k);
        c(Cloneable.class, uy6.c);
        c(Number.class, uy6.i);
        b(Comparable.class, uy6.l);
        c(Enum.class, uy6.j);
        b(Annotation.class, uy6.s);
        for (fb3 fb3Var8 : listT) {
            uh0 uh0Var = fb3Var8.a;
            uh0 uh0Var2 = fb3Var8.b;
            uh0 uh0Var3 = fb3Var8.c;
            a(uh0Var, uh0Var2);
            i.put(uh0Var3.a().a, uh0Var);
            l.put(uh0Var3, uh0Var2);
            m.put(uh0Var2, uh0Var3);
            nf2 nf2VarA = uh0Var2.a();
            nf2 nf2VarA2 = uh0Var3.a();
            j.put(uh0Var3.a().a, nf2VarA);
            k.put(nf2VarA.a, nf2VarA2);
        }
        for (jg3 jg3Var : jg3.values()) {
            nf2 nf2Var18 = jg3Var.A;
            if (nf2Var18 == null) {
                jg3.a(15);
                throw null;
            }
            uh0 uh0Var4 = new uh0(nf2Var18.b(), nf2Var18.a.f());
            db5 db5VarC = jg3Var.c();
            db5VarC.getClass();
            nf2 nf2VarA3 = vy6.l.a(db5VarC.x);
            a(uh0Var4, new uh0(nf2VarA3.b(), nf2VarA3.a.f()));
        }
        for (uh0 uh0Var5 : um0.a) {
            nf2 nf2Var19 = new nf2("kotlin.jvm.internal." + uh0Var5.f().b() + "CompanionObject");
            a(new uh0(nf2Var19.b(), nf2Var19.a.f()), uh0Var5.d(cu6.b));
        }
        for (int i2 = 0; i2 < 23; i2++) {
            nf2 nf2Var20 = new nf2(pa3.g(i2, "kotlin.jvm.functions.Function"));
            a(new uh0(nf2Var20.b(), nf2Var20.a.f()), new uh0(vy6.l, vi4.e("Function" + i2)));
            i.put(new nf2(dr0.m(new StringBuilder(), b, i2)).a, g);
        }
        for (int i3 = 0; i3 < 22; i3++) {
            bl2 bl2Var2 = bl2.c;
            i.put(new nf2((bl2Var2.a + '.' + bl2Var2.b) + i3).a, g);
        }
        nf2 nf2Var21 = new nf2("kotlin.concurrent.atomics.AtomicInt");
        uh0 uh0VarD2 = d(AtomicInteger.class);
        HashMap map = i;
        map.put(nf2Var21.a, uh0VarD2);
        map.put(new nf2("kotlin.concurrent.atomics.AtomicLong").a, d(AtomicLong.class));
        map.put(new nf2("kotlin.concurrent.atomics.AtomicBoolean").a, d(AtomicBoolean.class));
        map.put(new nf2("kotlin.concurrent.atomics.AtomicReference").a, d(AtomicReference.class));
        map.put(new nf2("kotlin.concurrent.atomics.AtomicIntArray").a, d(AtomicIntegerArray.class));
        map.put(new nf2("kotlin.concurrent.atomics.AtomicLongArray").a, d(AtomicLongArray.class));
        map.put(new nf2("kotlin.concurrent.atomics.AtomicArray").a, d(AtomicReferenceArray.class));
        map.put(uy6.b.g().a, d(Void.class));
    }

    public static void a(uh0 uh0Var, uh0 uh0Var2) {
        h.put(uh0Var.a().a, uh0Var2);
        i.put(uh0Var2.a().a, uh0Var);
    }

    public static void b(Class cls, nf2 nf2Var) {
        uh0 uh0VarD = d(cls);
        nf2Var.getClass();
        a(uh0VarD, new uh0(nf2Var.b(), nf2Var.a.f()));
    }

    public static void c(Class cls, of2 of2Var) {
        b(cls, of2Var.g());
    }

    public static uh0 d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return d(declaringClass).d(vi4.e(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        nf2 nf2Var = new nf2(canonicalName);
        return new uh0(nf2Var.b(), nf2Var.a.f());
    }

    public static boolean e(of2 of2Var, String str) {
        Integer numY;
        String str2 = of2Var.a;
        if (u17.h0(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            if (!m17.F0(strSubstring, '0') && (numY = t17.Y(strSubstring)) != null && numY.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    public static uh0 f(nf2 nf2Var) {
        nf2Var.getClass();
        return (uh0) h.get(nf2Var.a);
    }

    public static uh0 g(of2 of2Var) {
        of2Var.getClass();
        if (e(of2Var, a) || e(of2Var, c)) {
            return e;
        }
        return (e(of2Var, b) || e(of2Var, d)) ? g : (uh0) i.get(of2Var);
    }
}
