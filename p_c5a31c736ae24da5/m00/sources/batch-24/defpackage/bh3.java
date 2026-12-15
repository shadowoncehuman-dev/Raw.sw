package defpackage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bh3 {
    public static final q02 a;

    static {
        q02 q02Var = new q02();
        q02Var.a(ah3.a);
        q02Var.a(ah3.b);
        q02Var.a(ah3.c);
        q02Var.a(ah3.d);
        q02Var.a(ah3.e);
        q02Var.a(ah3.f);
        q02Var.a(ah3.g);
        q02Var.a(ah3.h);
        q02Var.a(ah3.i);
        q02Var.a(ah3.j);
        q02Var.a(ah3.k);
        q02Var.a(ah3.l);
        q02Var.a(ah3.m);
        q02Var.a(ah3.n);
        a = q02Var;
    }

    public static eg3 a(ne5 ne5Var, wi4 wi4Var, ki7 ki7Var) {
        String strH0;
        ne5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        wl2 wl2Var = ah3.a;
        wl2Var.getClass();
        sg3 sg3Var = (sg3) x78.o(ne5Var, wl2Var);
        String string = (sg3Var == null || (sg3Var.y & 1) != 1) ? "<init>" : wi4Var.getString(sg3Var.z);
        if (sg3Var == null || (sg3Var.y & 2) != 2) {
            List<ag5> list = ne5Var.B;
            list.getClass();
            ArrayList arrayList = new ArrayList(il0.j0(list, 10));
            for (ag5 ag5Var : list) {
                ag5Var.getClass();
                String strE = e(l70.N(ag5Var, ki7Var), wi4Var);
                if (strE == null) {
                    return null;
                }
                arrayList.add(strE);
            }
            strH0 = gl0.H0(arrayList, "", "(", ")V", null, 56);
        } else {
            strH0 = wi4Var.getString(sg3Var.A);
        }
        return new eg3(string, strH0);
    }

    public static dg3 b(if5 if5Var, wi4 wi4Var, ki7 ki7Var, boolean z) {
        String strE;
        if5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        wl2 wl2Var = ah3.d;
        wl2Var.getClass();
        ug3 ug3Var = (ug3) x78.o(if5Var, wl2Var);
        if (ug3Var != null) {
            rg3 rg3Var = (ug3Var.y & 1) == 1 ? ug3Var.z : null;
            if (rg3Var != null || !z) {
                int i = (rg3Var == null || (rg3Var.y & 1) != 1) ? if5Var.C : rg3Var.z;
                if (rg3Var == null || (rg3Var.y & 2) != 2) {
                    strE = e(l70.D(if5Var, ki7Var), wi4Var);
                    if (strE == null) {
                        return null;
                    }
                } else {
                    strE = wi4Var.getString(rg3Var.A);
                }
                return new dg3(wi4Var.getString(i), strE);
            }
        }
        return null;
    }

    public static eg3 c(af5 af5Var, wi4 wi4Var, ki7 ki7Var) {
        String strConcat;
        af5Var.getClass();
        wi4Var.getClass();
        ki7Var.getClass();
        wl2 wl2Var = ah3.b;
        wl2Var.getClass();
        sg3 sg3Var = (sg3) x78.o(af5Var, wl2Var);
        int i = (sg3Var == null || (sg3Var.y & 1) != 1) ? af5Var.C : sg3Var.z;
        if (sg3Var == null || (sg3Var.y & 2) != 2) {
            List listU = hl0.U(l70.w(af5Var, ki7Var));
            List<ag5> list = af5Var.M;
            list.getClass();
            ArrayList arrayList = new ArrayList(il0.j0(list, 10));
            for (ag5 ag5Var : list) {
                ag5Var.getClass();
                arrayList.add(l70.N(ag5Var, ki7Var));
            }
            ArrayList arrayListN0 = gl0.N0(listU, arrayList);
            ArrayList arrayList2 = new ArrayList(il0.j0(arrayListN0, 10));
            Iterator it = arrayListN0.iterator();
            while (it.hasNext()) {
                String strE = e((sf5) it.next(), wi4Var);
                if (strE == null) {
                    return null;
                }
                arrayList2.add(strE);
            }
            String strE2 = e(l70.C(af5Var, ki7Var), wi4Var);
            if (strE2 == null) {
                return null;
            }
            strConcat = gl0.H0(arrayList2, "", "(", ")", null, 56).concat(strE2);
        } else {
            strConcat = wi4Var.getString(sg3Var.A);
        }
        return new eg3(wi4Var.getString(i), strConcat);
    }

    public static final boolean d(if5 if5Var) {
        if5Var.getClass();
        va2 va2Var = wf3.a;
        Object objK = if5Var.k(ah3.e);
        objK.getClass();
        return va2Var.d(((Number) objK).intValue()).booleanValue();
    }

    public static String e(sf5 sf5Var, wi4 wi4Var) {
        if (sf5Var.p()) {
            return yh0.b(wi4Var.G(sf5Var.F));
        }
        return null;
    }

    public static final Pair f(String[] strArr, String[] strArr2) throws l83 {
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(y00.a(strArr));
        gg3 gg3VarG = g(byteArrayInputStream, strArr2);
        pg3 pg3Var = ke5.j0;
        pg3Var.getClass();
        rk0 rk0Var = new rk0(byteArrayInputStream);
        s3 s3Var = (s3) pg3Var.b(rk0Var, a);
        try {
            rk0Var.a(0);
            if (s3Var.b()) {
                return new Pair(gg3VarG, (ke5) s3Var);
            }
            l83 l83Var = new l83(new pl7().getMessage());
            l83Var.x = s3Var;
            throw l83Var;
        } catch (l83 e) {
            e.x = s3Var;
            throw e;
        }
    }

    public static gg3 g(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        zg3 zg3Var = (zg3) zg3.E.a(byteArrayInputStream, a);
        zg3Var.getClass();
        return new gg3(zg3Var, strArr);
    }

    public static final Pair h(String[] strArr, String[] strArr2) {
        strArr.getClass();
        strArr2.getClass();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(y00.a(strArr));
        gg3 gg3VarG = g(byteArrayInputStream, strArr2);
        pg3 pg3Var = ef5.I;
        pg3Var.getClass();
        rk0 rk0Var = new rk0(byteArrayInputStream);
        s3 s3Var = (s3) pg3Var.b(rk0Var, a);
        try {
            rk0Var.a(0);
            if (s3Var.b()) {
                return new Pair(gg3VarG, (ef5) s3Var);
            }
            l83 l83Var = new l83(new pl7().getMessage());
            l83Var.x = s3Var;
            throw l83Var;
        } catch (l83 e) {
            e.x = s3Var;
            throw e;
        }
    }
}
