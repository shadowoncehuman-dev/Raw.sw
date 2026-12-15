package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class uq7 {
    public static final nf2 a = new nf2("kotlin.jvm.JvmStatic");

    public static final mh3 a(jh3 jh3Var) {
        mh3 mh3Var = jh3Var instanceof mh3 ? (mh3) jh3Var : null;
        if (mh3Var != null) {
            return mh3Var;
        }
        mi3 mi3VarB = b(jh3Var);
        return mi3VarB != null ? mi3VarB : c(jh3Var);
    }

    public static final mi3 b(Object obj) {
        mi3 mi3Var = obj instanceof mi3 ? (mi3) obj : null;
        if (mi3Var != null) {
            return mi3Var;
        }
        xk2 xk2Var = obj instanceof xk2 ? (xk2) obj : null;
        jh3 jh3VarCompute = xk2Var != null ? xk2Var.compute() : null;
        if (jh3VarCompute instanceof mi3) {
            return (mi3) jh3VarCompute;
        }
        return null;
    }

    public static final dk3 c(Object obj) {
        dk3 dk3Var = obj instanceof dk3 ? (dk3) obj : null;
        if (dk3Var != null) {
            return dk3Var;
        }
        xd5 xd5Var = obj instanceof xd5 ? (xd5) obj : null;
        jh3 jh3VarCompute = xd5Var != null ? xd5Var.compute() : null;
        if (jh3VarCompute instanceof dk3) {
            return (dk3) jh3VarCompute;
        }
        return null;
    }

    public static final List d(db0 db0Var) {
        Annotation annotationI;
        db0Var.getClass();
        cd<rc> annotations = db0Var.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (rc rcVar : annotations) {
            dt6 dt6VarE = rcVar.e();
            if (dt6VarE instanceof ay5) {
                annotationI = ((ay5) dt6VarE).x;
            } else if (dt6VarE instanceof s76) {
                qy5 qy5Var = ((s76) dt6VarE).x;
                cy5 cy5Var = qy5Var instanceof cy5 ? (cy5) qy5Var : null;
                annotationI = cy5Var != null ? cy5Var.a : null;
            } else {
                annotationI = i(rcVar);
            }
            if (annotationI != null) {
                arrayList.add(annotationI);
            }
        }
        return l(arrayList);
    }

    public static final Object e(Type type) {
        type.getClass();
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (cls.equals(Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (cls.equals(Character.TYPE)) {
                    return (char) 0;
                }
                if (cls.equals(Byte.TYPE)) {
                    return (byte) 0;
                }
                if (cls.equals(Short.TYPE)) {
                    return (short) 0;
                }
                if (cls.equals(Integer.TYPE)) {
                    return 0;
                }
                if (cls.equals(Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (cls.equals(Long.TYPE)) {
                    return 0L;
                }
                if (cls.equals(Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (cls.equals(Void.TYPE)) {
                    a66.m("Parameter with void type is illegal");
                    return null;
                }
                of7.m(type, "Unknown primitive: ");
            }
        }
        return null;
    }

    public static final db0 f(Class cls, ul2 ul2Var, wi4 wi4Var, ki7 ki7Var, g00 g00Var, Function2 function2) {
        List list;
        cls.getClass();
        ul2Var.getClass();
        wi4Var.getClass();
        g00Var.getClass();
        r76 r76VarA = kf4.a(cls);
        if (ul2Var instanceof af5) {
            list = ((af5) ul2Var).F;
        } else {
            if (!(ul2Var instanceof if5)) {
                c82.q(ul2Var, "Unsupported message: ");
                return null;
            }
            list = ((if5) ul2Var).F;
        }
        List list2 = list;
        df1 df1Var = r76VarA.a;
        nf4 nf4Var = (nf4) df1Var.b;
        et7 et7Var = et7.b;
        list2.getClass();
        return (db0) function2.invoke(new ea4(new yh(df1Var, wi4Var, nf4Var, ki7Var, et7Var, g00Var, null, null, list2)), ul2Var);
    }

    public static final so3 g(fb0 fb0Var) {
        fb0Var.getClass();
        if (fb0Var.Q() == null) {
            return null;
        }
        f51 f51VarH = fb0Var.h();
        f51VarH.getClass();
        return ((if4) f51VarH).N();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class h(ClassLoader classLoader, uh0 uh0Var, int i) {
        uh0Var.getClass();
        String str = gb3.a;
        uh0 uh0VarG = gb3.g(uh0Var.a().a);
        if (uh0VarG == null) {
            uh0VarG = uh0Var;
        }
        if (!uh0VarG.equals(uh0Var)) {
            classLoader = by5.d(Unit.class);
        }
        String str2 = uh0VarG.a.a.a;
        String str3 = uh0VarG.b.a.a;
        if (t73.d(str2, "kotlin")) {
            switch (str3.hashCode()) {
                case -901856463:
                    if (str3.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str3.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str3.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str3.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str3.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str3.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str3.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str3.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str3.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("[");
            }
            sb.append("L");
        }
        if (str2.length() > 0) {
            sb.append(str2.concat("."));
        }
        sb.append(u17.e0(str3, '.', '$'));
        if (i > 0) {
            sb.append(";");
        }
        try {
            return Class.forName(sb.toString(), false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Annotation i(rc rcVar) {
        if4 if4VarD = af1.d(rcVar);
        Class clsJ = if4VarD != null ? j(if4VarD) : null;
        if (clsJ == null) {
            clsJ = null;
        }
        if (clsJ == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = rcVar.g().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            vi4 vi4Var = (vi4) entry.getKey();
            pq0 pq0Var = (pq0) entry.getValue();
            ClassLoader classLoader = clsJ.getClassLoader();
            classLoader.getClass();
            Object objK = k(pq0Var, classLoader);
            Pair pair = objK != null ? new Pair(vi4Var.b(), objK) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapA0 = x14.a0(arrayList);
        Set setKeySet = mapA0.keySet();
        ArrayList arrayList2 = new ArrayList(il0.j0(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(clsJ.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) to.e(clsJ, mapA0, arrayList2);
    }

    public static final Class j(if4 if4Var) {
        if4Var.getClass();
        dt6 dt6VarE = if4Var.e();
        dt6VarE.getClass();
        if (dt6VarE instanceof on3) {
            return ((on3) dt6VarE).x.a;
        }
        if (dt6VarE instanceof s76) {
            qy5 qy5Var = ((s76) dt6VarE).x;
            qy5Var.getClass();
            return ((my5) qy5Var).a;
        }
        uh0 uh0VarF = af1.f(if4Var);
        if (uh0VarF == null) {
            return null;
        }
        return h(by5.d(if4Var.getClass()), uh0VarF, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object k(pq0 pq0Var, ClassLoader classLoader) {
        vn3 vn3Var;
        Class clsH;
        if (pq0Var instanceof ad) {
            return i((rc) ((pq0) ((ad) pq0Var)).a);
        }
        int i = 0;
        if (pq0Var instanceof xk) {
            xk xkVar = (xk) pq0Var;
            vi7 vi7Var = xkVar instanceof vi7 ? (vi7) xkVar : null;
            if (vi7Var != null && (vn3Var = vi7Var.c) != null) {
                Object obj = ((pq0) xkVar).a;
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(k((pq0) it.next(), classLoader));
                }
                vi4 vi4Var = gn3.e;
                li0 li0VarA = vn3Var.L().a();
                db5 db5VarS = li0VarA == null ? null : gn3.s(li0VarA);
                switch (db5VarS == null ? -1 : tq7.a[db5VarS.ordinal()]) {
                    case -1:
                        if (!gn3.z(vn3Var)) {
                            jf4.i(vn3Var, "Not an array type: ");
                            return null;
                        }
                        vn3 vn3VarB = ((ei7) gl0.R0(vn3Var.z())).b();
                        vn3VarB.getClass();
                        li0 li0VarA2 = vn3VarB.L().a();
                        if4 if4Var = li0VarA2 instanceof if4 ? (if4) li0VarA2 : null;
                        if (if4Var == null) {
                            c82.q(vn3VarB, "Not a class type: ");
                            return null;
                        }
                        if (gn3.H(vn3VarB)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                obj2.getClass();
                                strArr[i] = obj2;
                                i++;
                            }
                            return strArr;
                        }
                        if (gn3.b(if4Var, uy6.Q)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i < size2) {
                                Object obj3 = arrayList.get(i);
                                obj3.getClass();
                                clsArr[i] = obj3;
                                i++;
                            }
                            return clsArr;
                        }
                        uh0 uh0VarF = af1.f(if4Var);
                        if (uh0VarF != null && (clsH = h(classLoader, uh0VarF, 0)) != null) {
                            Object objNewInstance = Array.newInstance((Class<?>) clsH, ((List) obj).size());
                            objNewInstance.getClass();
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i < size3) {
                                objArr[i] = arrayList.get(i);
                                i++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        c82.b();
                        return null;
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i < size4) {
                            Object obj4 = arrayList.get(i);
                            obj4.getClass();
                            zArr[i] = ((Boolean) obj4).booleanValue();
                            i++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i < size5) {
                            Object obj5 = arrayList.get(i);
                            obj5.getClass();
                            cArr[i] = ((Character) obj5).charValue();
                            i++;
                        }
                        return cArr;
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i < size6) {
                            Object obj6 = arrayList.get(i);
                            obj6.getClass();
                            bArr[i] = ((Byte) obj6).byteValue();
                            i++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i < size7) {
                            Object obj7 = arrayList.get(i);
                            obj7.getClass();
                            sArr[i] = ((Short) obj7).shortValue();
                            i++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i < size8) {
                            Object obj8 = arrayList.get(i);
                            obj8.getClass();
                            iArr[i] = ((Integer) obj8).intValue();
                            i++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i < size9) {
                            Object obj9 = arrayList.get(i);
                            obj9.getClass();
                            fArr[i] = ((Float) obj9).floatValue();
                            i++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i < size10) {
                            Object obj10 = arrayList.get(i);
                            obj10.getClass();
                            jArr[i] = ((Long) obj10).longValue();
                            i++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i < size11) {
                            Object obj11 = arrayList.get(i);
                            obj11.getClass();
                            dArr[i] = ((Double) obj11).doubleValue();
                            i++;
                        }
                        return dArr;
                }
            }
        } else if (pq0Var instanceof zs1) {
            Pair pair = (Pair) ((pq0) ((zs1) pq0Var)).a;
            uh0 uh0Var = (uh0) pair.x;
            vi4 vi4Var2 = (vi4) pair.y;
            Class clsH2 = h(classLoader, uh0Var, 0);
            if (clsH2 != null) {
                return Enum.valueOf(clsH2, vi4Var2.b());
            }
        } else {
            if (!(pq0Var instanceof yh3)) {
                if ((pq0Var instanceof bu1) || (pq0Var instanceof vq4)) {
                    return null;
                }
                return pq0Var.b();
            }
            xh3 xh3Var = (xh3) ((pq0) ((yh3) pq0Var)).a;
            if (xh3Var instanceof wh3) {
                xh0 xh0Var = ((wh3) xh3Var).a;
                return h(classLoader, xh0Var.a, xh0Var.b);
            }
            if (!(xh3Var instanceof vh3)) {
                c82.b();
                return null;
            }
            li0 li0VarA3 = ((vh3) xh3Var).a.L().a();
            if4 if4Var2 = li0VarA3 instanceof if4 ? (if4) li0VarA3 : null;
            if (if4Var2 != null) {
                return j(if4Var2);
            }
        }
        return null;
    }

    public static final List l(ArrayList arrayList) throws IllegalAccessException, InvocationTargetException {
        List listS;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (yh7.q(yh7.m((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Annotation annotation = (Annotation) it2.next();
                        Class clsQ = yh7.q(yh7.m(annotation));
                        if (!clsQ.getSimpleName().equals("Container") || clsQ.getAnnotation(x16.class) == null) {
                            listS = hl0.S(annotation);
                        } else {
                            Object objInvoke = clsQ.getDeclaredMethod("value", null).invoke(annotation, null);
                            objInvoke.getClass();
                            listS = Arrays.asList((Annotation[]) objInvoke);
                            listS.getClass();
                        }
                        ml0.n0(arrayList2, listS);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }
}
