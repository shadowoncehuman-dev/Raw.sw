package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pr7 implements sb0 {
    public final boolean a;
    public final sb0 b;
    public final Member c;
    public final zu4 d;
    public final l63[] e;
    public final boolean f;

    /* JADX WARN: Code duplicated, block: B:130:0x0269 */
    /* JADX WARN: Code duplicated, block: B:167:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:25:0x006e */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc */
    /* JADX WARN: Code duplicated, block: B:61:0x011c */
    /* JADX WARN: Code duplicated, block: B:96:0x01bd */
    public pr7(fb0 fb0Var, sb0 sb0Var, boolean z) {
        Class clsF;
        Method declaredMethod;
        zu4 zu4Var;
        List listS;
        ArrayList arrayList;
        Iterator it;
        fb0Var.getClass();
        this.a = z;
        boolean z2 = false;
        if (sb0Var instanceof fc0) {
            so3 so3VarU = fb0Var.U();
            so3VarU = so3VarU == null ? fb0Var.Q() : so3VarU;
            vn3 type = so3VarU != null ? so3VarU.getType() : null;
            if (type != null && a53.f(type)) {
                if (z) {
                    List listK = fb0Var.K();
                    listK.getClass();
                    if (!listK.isEmpty()) {
                        Iterator it2 = listK.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((bs7) it2.next()).k1()) {
                                    ArrayList arrayListS = x78.s(bj2.b(type));
                                    arrayListS.getClass();
                                    arrayList = new ArrayList(il0.j0(arrayListS, 10));
                                    it = arrayListS.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((fc0) sb0Var).h, null));
                                    }
                                    sb0Var = new gc0((Method) ((ic0) ((cc0) sb0Var)).a, arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    ArrayList arrayListS2 = x78.s(bj2.b(type));
                    arrayListS2.getClass();
                    arrayList = new ArrayList(il0.j0(arrayListS2, 10));
                    it = arrayListS2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((fc0) sb0Var).h, null));
                    }
                    sb0Var = new gc0((Method) ((ic0) ((cc0) sb0Var)).a, arrayList.toArray(new Object[0]));
                }
            }
        }
        this.b = sb0Var;
        this.c = sb0Var.b();
        vn3 returnType = fb0Var.getReturnType();
        returnType.getClass();
        boolean z3 = fb0Var instanceof tk2;
        if (z3 && ((tk2) fb0Var).isSuspend()) {
            bq6 bq6VarG = a53.g(returnType);
            vn3 vn3VarH = bq6VarG != null ? ji7.d(returnType).h(bq6VarG, fs7.z) : null;
            if (vn3VarH == null || !gn3.G(vn3VarH)) {
                clsF = x78.F(returnType);
                if (clsF != null) {
                    try {
                        declaredMethod = clsF.getDeclaredMethod("box-impl", x78.r(clsF, fb0Var).getReturnType());
                        declaredMethod.getClass();
                    } catch (NoSuchMethodException unused) {
                        a66.b(clsF, " (calling ", fb0Var, "No box method found in inline class: ");
                        throw null;
                    }
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
        } else {
            clsF = x78.F(returnType);
            if (clsF != null) {
                try {
                    declaredMethod = clsF.getDeclaredMethod("box-impl", x78.r(clsF, fb0Var).getReturnType());
                    declaredMethod.getClass();
                } catch (NoSuchMethodException unused2) {
                    a66.b(clsF, " (calling ", fb0Var, "No box method found in inline class: ");
                    throw null;
                }
            } else {
                declaredMethod = null;
            }
        }
        if (a53.a(fb0Var)) {
            zu4Var = new zu4(l63.A, new List[0], declaredMethod);
        } else {
            int i = -1;
            if ((!(sb0Var instanceof fc0) || ((fc0) sb0Var).g) && !(sb0Var instanceof gc0)) {
                if (fb0Var instanceof as0) {
                    if (!(sb0Var instanceof o40)) {
                        i = 0;
                    }
                } else if (fb0Var.Q() == null || (sb0Var instanceof o40)) {
                    i = 0;
                } else {
                    f51 f51VarH = fb0Var.h();
                    f51VarH.getClass();
                    if (a53.e(f51VarH)) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                }
            }
            int i2 = sb0Var instanceof gc0 ? -((gc0) sb0Var).g.length : i;
            Member memberB = sb0Var.b();
            ArrayList arrayList2 = new ArrayList();
            so3 so3VarU2 = fb0Var.U();
            vn3 type2 = so3VarU2 != null ? so3VarU2.getType() : null;
            if (type2 != null) {
                arrayList2.add(type2);
            } else if (fb0Var instanceof as0) {
                if4 if4VarT = ((as0) fb0Var).t();
                if4VarT.getClass();
                if (if4VarT.B()) {
                    f51 f51VarH2 = if4VarT.h();
                    f51VarH2.getClass();
                    arrayList2.add(((if4) f51VarH2).Z());
                }
            } else {
                f51 f51VarH3 = fb0Var.h();
                f51VarH3.getClass();
                if (f51VarH3 instanceof if4) {
                    if4 if4Var = (if4) f51VarH3;
                    if (a53.e(if4Var)) {
                        if (memberB == null) {
                            arrayList2.add(if4Var.Z());
                        } else {
                            Class<?> declaringClass = memberB.getDeclaringClass();
                            if (declaringClass == null ? false : !iz5.a.b(declaringClass).i()) {
                                bq6 bq6VarZ = if4Var.Z();
                                bq6VarZ.getClass();
                                arrayList2.add(oi7.h(bq6VarZ, true));
                            } else {
                                arrayList2.add(if4Var.Z());
                            }
                        }
                    }
                }
            }
            List listK2 = fb0Var.K();
            listK2.getClass();
            Iterator it3 = listK2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((bs7) it3.next()).getType());
            }
            Iterator it4 = arrayList2.iterator();
            int size = 0;
            while (it4.hasNext()) {
                ArrayList arrayListS3 = x78.s(bj2.b((vn3) it4.next()));
                size += arrayListS3 != null ? arrayListS3.size() : 1;
            }
            int i3 = size + i2 + (this.a ? ((size + 31) / 32) + 1 : 0) + ((z3 && ((tk2) fb0Var).isSuspend()) ? 1 : 0);
            boolean z4 = this.a;
            if (a().size() != i3) {
                StringBuilder sb = new StringBuilder("Inconsistent number of parameters in the descriptor and Java reflection object: ");
                sb.append(this.b.a().size());
                sb.append(" != ");
                sb.append(i3);
                sb.append("\nCalling: ");
                sb.append(fb0Var);
                List listA = this.b.a();
                sb.append("\nParameter types: ");
                sb.append(listA);
                sb.append(")\nDefault: ");
                sb.append(z4);
                throw new rn3(sb.toString());
            }
            l63 l63VarY = j93.Y(Math.max(i, 0), arrayList2.size() + i);
            List[] listArr = new List[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = l63VarY.x;
                if (i4 > l63VarY.y || i5 > i4) {
                    listS = null;
                } else {
                    bq6 bq6VarB = bj2.b((vn3) arrayList2.get(i4 - i));
                    listS = x78.s(bq6VarB);
                    if (listS == null) {
                        Class clsF2 = x78.F(bq6VarB);
                        if (clsF2 != null) {
                            listS = hl0.S(x78.r(clsF2, fb0Var));
                        } else {
                            listS = null;
                        }
                    }
                }
                listArr[i4] = listS;
            }
            zu4Var = new zu4(l63VarY, listArr, declaredMethod);
        }
        this.d = zu4Var;
        ms3 ms3VarB = hl0.B();
        sb0 sb0Var2 = this.b;
        int length = sb0Var2 instanceof gc0 ? ((gc0) sb0Var2).g.length : sb0Var2 instanceof fc0 ? 1 : 0;
        if (length > 0) {
            ms3VarB.add(j93.Y(0, length));
        }
        List[] listArr2 = (List[]) zu4Var.z;
        int length2 = listArr2.length;
        int i6 = 0;
        while (i6 < length2) {
            List list = listArr2[i6];
            int size2 = (list != null ? list.size() : 1) + length;
            ms3VarB.add(j93.Y(length, size2));
            i6++;
            length = size2;
        }
        this.e = (l63[]) hl0.i(ms3VarB).toArray(new l63[0]);
        Iterable iterable = (l63) this.d.y;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it5 = iterable.iterator();
            while (true) {
                k63 k63Var = (k63) it5;
                if (!k63Var.z) {
                    break;
                }
                List list2 = ((List[]) this.d.z)[k63Var.nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z2 = true;
                    break;
                }
            }
        }
        this.f = z2;
    }

    public final List a() {
        return this.b.a();
    }

    public final Member b() {
        return this.c;
    }

    public final boolean c() {
        return this.b instanceof dc0;
    }

    public final Object call(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objE;
        Object objE2;
        objArr.getClass();
        zu4 zu4Var = this.d;
        l63 l63Var = (l63) zu4Var.y;
        List[] listArr = (List[]) zu4Var.z;
        Method method = (Method) zu4Var.A;
        boolean zIsEmpty = l63Var.isEmpty();
        int i = l63Var.y;
        int i2 = l63Var.x;
        if (!zIsEmpty) {
            if (this.f) {
                ms3 ms3Var = new ms3(objArr.length);
                for (int i3 = 0; i3 < i2; i3++) {
                    ms3Var.add(objArr[i3]);
                }
                if (i2 <= i) {
                    while (true) {
                        List<Method> list = listArr[i2];
                        Object obj = objArr[i2];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    returnType.getClass();
                                    objE2 = uq7.e(returnType);
                                }
                                ms3Var.add(objE2);
                            }
                        } else {
                            ms3Var.add(obj);
                        }
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
                int i4 = i + 1;
                int length = objArr.length - 1;
                if (i4 <= length) {
                    while (true) {
                        ms3Var.add(objArr[i4]);
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                    }
                }
                objArr = hl0.i(ms3Var).toArray(new Object[0]);
            } else {
                int length2 = objArr.length;
                Object[] objArr2 = new Object[length2];
                for (int i5 = 0; i5 < length2; i5++) {
                    if (i5 > i || i2 > i5) {
                        objE = objArr[i5];
                    } else {
                        List list2 = listArr[i5];
                        Method method3 = list2 != null ? (Method) gl0.R0(list2) : null;
                        objE = objArr[i5];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                returnType2.getClass();
                                objE = uq7.e(returnType2);
                            }
                        }
                    }
                    objArr2[i5] = objE;
                }
                objArr = objArr2;
            }
        }
        Object objCall = this.b.call(objArr);
        return (objCall == ov0.x || method == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    public final l63 d(int i) {
        l63[] l63VarArr = this.e;
        if (i >= 0 && i < l63VarArr.length) {
            return l63VarArr[i];
        }
        if (l63VarArr.length == 0) {
            return new l63(i, i, 1);
        }
        int length = ((l63) zk.l0(l63VarArr)).y + 1 + (i - l63VarArr.length);
        return new l63(length, length, 1);
    }

    public final Type getReturnType() {
        return this.b.getReturnType();
    }
}
