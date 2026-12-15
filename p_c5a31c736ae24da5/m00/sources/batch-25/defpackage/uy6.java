package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class uy6 {
    public static final nf2 A;
    public static final nf2 B;
    public static final nf2 C;
    public static final nf2 D;
    public static final nf2 E;
    public static final nf2 F;
    public static final nf2 G;
    public static final nf2 H;
    public static final nf2 I;
    public static final nf2 J;
    public static final nf2 K;
    public static final nf2 L;
    public static final nf2 M;
    public static final nf2 N;
    public static final nf2 O;
    public static final nf2 P;
    public static final of2 Q;
    public static final uh0 R;
    public static final uh0 S;
    public static final uh0 T;
    public static final uh0 U;
    public static final uh0 V;
    public static final nf2 W;
    public static final nf2 X;
    public static final nf2 Y;
    public static final nf2 Z;
    public static final nf2 a0;
    public static final nf2 b0;
    public static final nf2 c0;
    public static final of2 d;
    public static final HashSet d0;
    public static final of2 e;
    public static final HashSet e0;
    public static final of2 f;
    public static final HashMap f0;
    public static final of2 g;
    public static final HashMap g0;
    public static final of2 h;
    public static final of2 i;
    public static final of2 j;
    public static final nf2 k;
    public static final nf2 l;
    public static final nf2 m;
    public static final nf2 n;
    public static final nf2 o;
    public static final nf2 p;
    public static final nf2 q;
    public static final nf2 r;
    public static final nf2 s;
    public static final nf2 t;
    public static final nf2 u;
    public static final nf2 v;
    public static final nf2 w;
    public static final nf2 x;
    public static final nf2 y;
    public static final nf2 z;
    public static final of2 a = d("Any").a;
    public static final of2 b = d("Nothing").a;
    public static final of2 c = d("Cloneable").a;

    static {
        d("Suppress");
        d = d("Unit").a;
        e = d("CharSequence").a;
        f = d("String").a;
        g = d("Array").a;
        h = d("Boolean").a;
        d("Char");
        d("Byte");
        d("Short");
        d("Int");
        d("Long");
        d("Float");
        d("Double");
        i = d("Number").a;
        j = d("Enum").a;
        d("Function");
        k = d("Throwable");
        l = d("Comparable");
        nf2 nf2Var = vy6.o;
        nf2Var.a(vi4.e("IntRange"));
        nf2Var.a(vi4.e("LongRange"));
        m = d("Deprecated");
        d("DeprecatedSinceKotlin");
        n = d("DeprecationLevel");
        o = d("ReplaceWith");
        p = d("ExtensionFunctionType");
        q = d("ContextFunctionTypeParams");
        nf2 nf2VarD = d("ParameterName");
        r = nf2VarD;
        yh7.L(nf2VarD);
        s = d("Annotation");
        nf2 nf2VarA = a("Target");
        t = nf2VarA;
        yh7.L(nf2VarA);
        u = a("AnnotationTarget");
        v = a("AnnotationRetention");
        nf2 nf2VarA2 = a("Retention");
        w = nf2VarA2;
        yh7.L(nf2VarA2);
        yh7.L(a("Repeatable"));
        x = a("MustBeDocumented");
        y = d("UnsafeVariance");
        d("PublishedApi");
        vy6.p.a(vi4.e("AccessibleLateinitPropertyLiteral"));
        nf2 nf2Var2 = new nf2("kotlin.internal.PlatformDependent");
        z = nf2Var2;
        yh7.L(nf2Var2);
        A = b("Iterator");
        B = b("Iterable");
        C = b("Collection");
        D = b("List");
        E = b("ListIterator");
        F = b("Set");
        nf2 nf2VarB = b("Map");
        G = nf2VarB;
        H = nf2VarB.a(vi4.e("Entry"));
        I = b("MutableIterator");
        J = b("MutableIterable");
        K = b("MutableCollection");
        L = b("MutableList");
        M = b("MutableListIterator");
        N = b("MutableSet");
        nf2 nf2VarB2 = b("MutableMap");
        O = nf2VarB2;
        P = nf2VarB2.a(vi4.e("MutableEntry"));
        Q = e("KClass");
        e("KType");
        e("KCallable");
        e("KProperty0");
        e("KProperty1");
        e("KProperty2");
        e("KMutableProperty0");
        e("KMutableProperty1");
        e("KMutableProperty2");
        of2 of2VarE = e("KProperty");
        e("KMutableProperty");
        R = yh7.L(of2VarE.g());
        e("KDeclarationContainer");
        e("findAssociatedObject");
        nf2 nf2VarD2 = d("UByte");
        nf2 nf2VarD3 = d("UShort");
        nf2 nf2VarD4 = d("UInt");
        nf2 nf2VarD5 = d("ULong");
        S = yh7.L(nf2VarD2);
        T = yh7.L(nf2VarD3);
        U = yh7.L(nf2VarD4);
        V = yh7.L(nf2VarD5);
        W = d("UByteArray");
        X = d("UShortArray");
        Y = d("UIntArray");
        Z = d("ULongArray");
        c("AtomicInt");
        c("AtomicLong");
        c("AtomicBoolean");
        c("AtomicReference");
        a0 = c("AtomicIntArray");
        b0 = c("AtomicLongArray");
        c0 = c("AtomicArray");
        int length = db5.values().length;
        HashSet hashSet = new HashSet(length < 3 ? 3 : (length / 3) + length + 1);
        for (db5 db5Var : db5.values()) {
            hashSet.add(db5Var.x);
        }
        d0 = hashSet;
        int length2 = db5.values().length;
        HashSet hashSet2 = new HashSet(length2 < 3 ? 3 : (length2 / 3) + length2 + 1);
        for (db5 db5Var2 : db5.values()) {
            hashSet2.add(db5Var2.y);
        }
        e0 = hashSet2;
        int length3 = db5.values().length;
        HashMap map = new HashMap(length3 < 3 ? 3 : (length3 / 3) + length3 + 1);
        for (db5 db5Var3 : db5.values()) {
            String strB = db5Var3.x.b();
            strB.getClass();
            map.put(d(strB).a, db5Var3);
        }
        f0 = map;
        int length4 = db5.values().length;
        HashMap map2 = new HashMap(length4 >= 3 ? (length4 / 3) + length4 + 1 : 3);
        for (db5 db5Var4 : db5.values()) {
            String strB2 = db5Var4.y.b();
            strB2.getClass();
            map2.put(d(strB2).a, db5Var4);
        }
        g0 = map2;
    }

    public static nf2 a(String str) {
        return vy6.m.a(vi4.e(str));
    }

    public static nf2 b(String str) {
        return vy6.n.a(vi4.e(str));
    }

    public static nf2 c(String str) {
        return vy6.q.a(vi4.e(str));
    }

    public static nf2 d(String str) {
        return vy6.l.a(vi4.e(str));
    }

    public static final of2 e(String str) {
        return vy6.i.a(vi4.e(str)).a;
    }
}
