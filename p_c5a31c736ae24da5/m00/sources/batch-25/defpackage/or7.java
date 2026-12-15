package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class or7 implements sb0 {
    public final Method a;
    public final Method b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    public or7(tk2 tk2Var, hi3 hi3Var, String str, List list) {
        ?? S;
        hi3Var.getClass();
        str.getClass();
        Method methodO = hi3Var.o("constructor-impl", str);
        methodO.getClass();
        this.a = methodO;
        Method methodO2 = hi3Var.o("box-impl", m17.A0(str, "V").concat(by5.b(hi3Var.a())));
        methodO2.getClass();
        this.b = methodO2;
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            List listS = null;
            if (!it.hasNext()) {
                break;
            }
            vn3 type = ((f05) it.next()).getType();
            type.getClass();
            bq6 bq6VarB = bj2.b(type);
            ArrayList arrayListS = x78.s(bq6VarB);
            if (arrayListS == null) {
                Class clsF = x78.F(bq6VarB);
                if (clsF != null) {
                    listS = hl0.S(x78.r(clsF, tk2Var));
                }
            } else {
                listS = arrayListS;
            }
            arrayList.add(listS);
        }
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                hl0.c0();
                throw null;
            }
            li0 li0VarA = ((f05) obj).getType().L().a();
            li0VarA.getClass();
            if4 if4Var = (if4) li0VarA;
            List list2 = (List) this.c.get(i);
            if (list2 != null) {
                S = new ArrayList(il0.j0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    S.add(((Method) it2.next()).getReturnType());
                }
            } else {
                Class clsJ = uq7.j(if4Var);
                clsJ.getClass();
                S = hl0.S(clsJ);
            }
            arrayList2.add(S);
            i = i2;
        }
        this.d = arrayList2;
        this.e = il0.k0(arrayList2);
    }

    public final List a() {
        return this.e;
    }

    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    public final boolean c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    public final Object call(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        ?? S;
        objArr.getClass();
        ArrayList arrayList = this.c;
        arrayList.getClass();
        int length = objArr.length;
        ArrayList<Pair> arrayList2 = new ArrayList(Math.min(il0.j0(arrayList, 10), length));
        int i = 0;
        for (Object obj : arrayList) {
            if (i >= length) {
                break;
            }
            arrayList2.add(new Pair(objArr[i], obj));
            i++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Pair pair : arrayList2) {
            Object obj2 = pair.x;
            List list = (List) pair.y;
            if (list != null) {
                S = new ArrayList(il0.j0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    S.add(((Method) it.next()).invoke(obj2, null));
                }
            } else {
                S = hl0.S(obj2);
            }
            ml0.n0(arrayList3, S);
        }
        Object[] array = arrayList3.toArray(new Object[0]);
        this.a.invoke(null, Arrays.copyOf(array, array.length));
        return this.b.invoke(null, Arrays.copyOf(array, array.length));
    }

    public final Type getReturnType() {
        Class<?> returnType = this.b.getReturnType();
        returnType.getClass();
        return returnType;
    }
}
