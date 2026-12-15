package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class di3 implements Function1 {
    public final /* synthetic */ int x;
    public static final di3 y = new di3(0);
    public static final di3 z = new di3(1);
    public static final di3 A = new di3(2);
    public static final di3 B = new di3(3);
    public static final di3 C = new di3(4);
    public static final di3 D = new di3(5);
    public static final di3 E = new di3(6);
    public static final di3 F = new di3(7);
    public static final di3 G = new di3(8);
    public static final di3 H = new di3(9);
    public static final di3 I = new di3(10);
    public static final di3 J = new di3(11);
    public static final di3 K = new di3(12);
    public static final di3 L = new di3(13);
    public static final di3 M = new di3(14);
    public static final di3 N = new di3(15);
    public static final di3 O = new di3(16);
    public static final di3 P = new di3(17);
    public static final di3 Q = new di3(18);
    public static final di3 R = new di3(19);
    public static final di3 S = new di3(20);
    public static final di3 T = new di3(21);
    public static final di3 U = new di3(22);
    public static final di3 V = new di3(23);
    public static final di3 W = new di3(24);
    public static final di3 X = new di3(25);
    public static final di3 Y = new di3(26);
    public static final di3 Z = new di3(27);
    public static final di3 a0 = new di3(28);
    public static final di3 b0 = new di3(29);

    public /* synthetic */ di3(int i) {
        this.x = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        bq6 bq6VarZ;
        ln7 ln7VarJ;
        vn3 returnType;
        uh0 uh0VarF;
        vn3 returnType2;
        boolean zB = false;
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                rd5 rd5Var = (rd5) obj;
                wz5 wz5Var = hi3.x;
                rd5Var.getClass();
                return se1.e.w(rd5Var) + " | " + t76.b(rd5Var).b();
            case 1:
                tk2 tk2Var = (tk2) obj;
                wz5 wz5Var2 = hi3.x;
                tk2Var.getClass();
                return se1.e.w(tk2Var) + " | " + t76.c(tk2Var).c();
            case BinaryTag.INT /* 2 */:
                Pair pair = (Pair) obj;
                pair.getClass();
                return ((String) pair.x) + " = " + ((im3) pair.y);
            case BinaryTag.LONG /* 3 */:
                uy5 uy5Var = (uy5) obj;
                int i = fp3.v;
                uy5Var.getClass();
                return Boolean.valueOf(!Modifier.isStatic(uy5Var.b().getModifiers()));
            case BinaryTag.FLOAT /* 4 */:
                wp6 wp6Var = (wp6) obj;
                wj3[] wj3VarArr = rp3.m;
                wp6Var.getClass();
                return wp6Var;
            case BinaryTag.DOUBLE /* 5 */:
                uy5 uy5Var2 = (uy5) obj;
                int i2 = tp3.p;
                uy5Var2.getClass();
                return Boolean.valueOf(Modifier.isStatic(uy5Var2.b().getModifiers()));
            case BinaryTag.LIST /* 6 */:
                ja4 ja4Var = (ja4) obj;
                int i3 = tp3.p;
                ja4Var.getClass();
                return ja4Var.g();
            case BinaryTag.MAP /* 7 */:
                int i4 = tp3.p;
                li0 li0VarA = ((vn3) obj).L().a();
                if (li0VarA instanceof if4) {
                    return (if4) li0VarA;
                }
                return null;
            case 8:
                pr2 pr2Var = pr2.F;
                ((vi4) obj).getClass();
                return Boolean.TRUE;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                tk2 tk2Var2 = (tk2) obj;
                List list = wx4.a;
                tk2Var2.getClass();
                List listK = tk2Var2.K();
                listK.getClass();
                bs7 bs7Var = (bs7) gl0.K0(listK);
                if (bs7Var == null || af1.a(bs7Var) || bs7Var.H != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                tk2 tk2Var3 = (tk2) obj;
                List list2 = wx4.a;
                tk2Var3.getClass();
                f51 f51VarH = tk2Var3.h();
                f51VarH.getClass();
                if (f51VarH instanceof if4) {
                    vi4 vi4Var = gn3.e;
                    if (gn3.b((if4) f51VarH, uy6.a)) {
                        return null;
                    }
                }
                Collection collectionI = tk2Var3.i();
                collectionI.getClass();
                if (!collectionI.isEmpty()) {
                    Iterator it = collectionI.iterator();
                    while (it.hasNext()) {
                        f51 f51VarH2 = ((tk2) it.next()).h();
                        f51VarH2.getClass();
                        if (f51VarH2 instanceof if4) {
                            vi4 vi4Var2 = gn3.e;
                            if (gn3.b((if4) f51VarH2, uy6.a)) {
                                return null;
                            }
                        }
                    }
                }
                f51 f51VarH3 = tk2Var3.h();
                if4 if4Var = f51VarH3 instanceof if4 ? (if4) f51VarH3 : null;
                if (if4Var != null) {
                    if (!a53.e(if4Var)) {
                        if4Var = null;
                    }
                    if (if4Var != null && (bq6VarZ = if4Var.Z()) != null && (ln7VarJ = ml6.J(bq6VarZ)) != null && (returnType = tk2Var3.getReturnType()) != null && t73.d(((g51) tk2Var3).getName(), xx4.d)) {
                        vi4 vi4Var3 = gn3.e;
                        if ((gn3.C(returnType, uy6.h) || gn3.F(returnType)) && tk2Var3.K().size() == 1) {
                            vn3 type = ((bs7) tk2Var3.K().get(0)).getType();
                            type.getClass();
                            if (t73.d(ml6.J(type), ln7VarJ) && tk2Var3.a0().isEmpty() && tk2Var3.U() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("must override ''equals()'' in Any");
                f51 f51VarH4 = tk2Var3.h();
                f51VarH4.getClass();
                if (a53.e(f51VarH4)) {
                    se1 se1Var = se1.d;
                    f51 f51VarH5 = tk2Var3.h();
                    f51VarH5.getClass();
                    bq6 bq6VarZ2 = ((if4) f51VarH5).Z();
                    bq6VarZ2.getClass();
                    sb.append(" or define ''equals(other: " + se1Var.W(ml6.J(bq6VarZ2)) + "): Boolean''");
                }
                return sb.toString();
            case 11:
                tk2 tk2Var4 = (tk2) obj;
                List list3 = wx4.a;
                tk2Var4.getClass();
                so3 so3VarQ = tk2Var4.Q();
                if (so3VarQ == null) {
                    so3VarQ = tk2Var4.U();
                }
                if (so3VarQ != null) {
                    vn3 returnType3 = tk2Var4.getReturnType();
                    if (returnType3 != null ? xn3.a.b(returnType3, so3VarQ.getType()) : false) {
                        return null;
                    }
                    dw5 dw5VarJ1 = so3VarQ.j1();
                    dw5VarJ1.getClass();
                    if (dw5VarJ1 instanceof v33) {
                        if4 if4Var2 = ((v33) dw5VarJ1).x;
                        if (if4Var2.A() && (uh0VarF = af1.f(if4Var2)) != null) {
                            nf4 nf4VarD = ye1.d(if4Var2);
                            nf4VarD.getClass();
                            li0 li0VarT = qx4.t(nf4VarD, uh0VarF);
                            bg1 bg1Var = li0VarT instanceof bg1 ? (bg1) li0VarT : null;
                            if (bg1Var != null && (returnType2 = tk2Var4.getReturnType()) != null) {
                                zB = xn3.a.b(returnType2, bg1Var.k1());
                            }
                        }
                    }
                    if (zB) {
                        return null;
                    }
                }
                return "receiver must be a supertype of the return type";
            case 12:
                oz4 oz4Var = (oz4) obj;
                oz4Var.getClass();
                return ((pz4) oz4Var).C;
            case 13:
                String str = (String) obj;
                str.getClass();
                return "(raw) ".concat(str);
            case 14:
                ParameterizedType parameterizedType = (ParameterizedType) obj;
                List list4 = by5.a;
                parameterizedType.getClass();
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 15:
                ParameterizedType parameterizedType2 = (ParameterizedType) obj;
                List list5 = by5.a;
                parameterizedType2.getClass();
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                actualTypeArguments.getClass();
                return zk.Q(actualTypeArguments);
            case 16:
                return Boolean.valueOf(((Class) obj).getSimpleName().length() == 0);
            case 17:
                String simpleName = ((Class) obj).getSimpleName();
                if (!vi4.f(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return vi4.e(simpleName);
                }
                return null;
            case 18:
                se1 se1Var2 = oz5.a;
                vn3 type2 = ((bs7) obj).getType();
                type2.getClass();
                return oz5.a.W(type2);
            case 19:
                se1 se1Var3 = oz5.a;
                vn3 type3 = ((bs7) obj).getType();
                type3.getClass();
                return oz5.a.W(type3);
            case 20:
                gn3 gn3Var = (gn3) obj;
                k56 k56Var = k56.c;
                gn3Var.getClass();
                return gn3Var.t(db5.BOOLEAN);
            case 21:
                gn3 gn3Var2 = (gn3) obj;
                l56 l56Var = l56.c;
                gn3Var2.getClass();
                return gn3Var2.t(db5.INT);
            case 22:
                gn3 gn3Var3 = (gn3) obj;
                m56 m56Var = m56.c;
                gn3Var3.getClass();
                return gn3Var3.x();
            case 23:
                Class cls = (Class) obj;
                cls.getClass();
                return by5.b(cls);
            case 24:
                String str2 = (String) obj;
                str2.getClass();
                return str2.length() > 1 ? d37.i(';', "L", str2) : str2;
            case 25:
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                so3 so3VarU = fb0Var.U();
                so3VarU.getClass();
                return so3VarU.getType();
            case 26:
                fb0 fb0Var2 = (fb0) obj;
                fb0Var2.getClass();
                vn3 returnType4 = fb0Var2.getReturnType();
                returnType4.getClass();
                return returnType4;
            case 27:
                ln7 ln7Var = (ln7) obj;
                ln7Var.getClass();
                return Boolean.valueOf(ln7Var instanceof fm5);
            case 28:
                li0 li0VarA2 = ((ln7) obj).L().a();
                if (li0VarA2 == null) {
                    return Boolean.FALSE;
                }
                vi4 name = li0VarA2.getName();
                nf2 nf2Var = gb3.f;
                if (t73.d(name, nf2Var.a.f()) && t73.d(af1.c(li0VarA2), nf2Var)) {
                    zB = true;
                }
                return Boolean.valueOf(zB);
            default:
                fb0 fb0Var3 = (fb0) obj;
                fb0Var3.getClass();
                return Boolean.valueOf(eo7.q(af1.i(fb0Var3)));
        }
    }
}
