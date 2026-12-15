package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class li3 implements pj2 {
    public final /* synthetic */ int x;
    public final mi3 y;

    public /* synthetic */ li3(mi3 mi3Var, int i) {
        this.x = i;
        this.y = mi3Var;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:155:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:156:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:158:0x00ae */
    /* JADX WARN: Code duplicated, block: B:159:0x00ae */
    /* JADX WARN: Code duplicated, block: B:160:? */
    /* JADX WARN: Code duplicated, block: B:26:0x0090 */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:31:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:82:0x0216 */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00e8, please report this as an issue */
    public final Object invoke() {
        ic0 ic0VarW;
        GenericDeclaration declaredConstructor;
        ic0 ic0VarW2;
        f51 f51VarH;
        Member memberB;
        on1 on1Var;
        Object next;
        List listK;
        Iterator it;
        tk2 tk2Var;
        int i = this.x;
        mi3 mi3Var = this.y;
        Object objO = null;
        switch (i) {
            case 0:
                uh0 uh0Var = t76.a;
                tk2 tk2VarR = mi3Var.r();
                hi3 hi3Var = mi3Var.D;
                hj7 hj7VarC = t76.c(tk2VarR);
                boolean z = hj7VarC instanceof bg3;
                mc mcVar = mc.y;
                if (z) {
                    if (mi3Var.t()) {
                        Class clsA = hi3Var.a();
                        List parameters = mi3Var.getParameters();
                        ArrayList arrayList = new ArrayList(il0.j0(parameters, 10));
                        Iterator it2 = parameters.iterator();
                        while (it2.hasNext()) {
                            String name = ((hj3) it2.next()).getName();
                            name.getClass();
                            arrayList.add(name);
                        }
                        return new oc(clsA, arrayList, mcVar);
                    }
                    String str = ((bg3) hj7VarC).h.f;
                    hi3Var.getClass();
                    str.getClass();
                    Class clsA2 = hi3Var.a();
                    try {
                        Class[] clsArr = (Class[]) ((ArrayList) hi3Var.w(str, false).y).toArray(new Class[0]);
                        objO = clsA2.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                        break;
                    } catch (NoSuchMethodException unused) {
                    }
                } else if (hj7VarC instanceof cg3) {
                    tk2 tk2VarR2 = mi3Var.r();
                    f51 f51VarH2 = tk2VarR2.h();
                    f51VarH2.getClass();
                    if (a53.c(f51VarH2) && (tk2VarR2 instanceof as0) && ((as0) tk2VarR2).s()) {
                        tk2 tk2VarR3 = mi3Var.r();
                        String str2 = ((cg3) hj7VarC).h.f;
                        List listK2 = mi3Var.r().K();
                        listK2.getClass();
                        return new or7(tk2VarR3, hi3Var, str2, listK2);
                    }
                    eg3 eg3Var = ((cg3) hj7VarC).h;
                    objO = hi3Var.o(eg3Var.e, eg3Var.f);
                } else if (hj7VarC instanceof ag3) {
                    objO = ((ag3) hj7VarC).h;
                    objO.getClass();
                } else {
                    if (!(hj7VarC instanceof zf3)) {
                        if (!(hj7VarC instanceof yf3)) {
                            c82.b();
                            return null;
                        }
                        List list = ((yf3) hj7VarC).h;
                        Class clsA3 = hi3Var.a();
                        ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((Method) it3.next()).getName());
                        }
                        return new oc(clsA3, arrayList2, mcVar, nc.x, list);
                    }
                    objO = ((zf3) hj7VarC).h;
                    objO.getClass();
                }
                if (objO instanceof Constructor) {
                    ic0VarW = mi3Var.v((Constructor) objO, mi3Var.r(), false);
                } else {
                    if (!(objO instanceof Method)) {
                        throw new rn3("Could not compute caller for function: " + mi3Var.r() + " (member = " + objO + ')');
                    }
                    Method method = (Method) objO;
                    if (!Modifier.isStatic(method.getModifiers())) {
                        ic0VarW = mi3Var.u() ? new dc0(method, x78.g(mi3Var.F, mi3Var.r())) : new hc0(6, 0, method, false);
                    } else if (((ko8) mi3Var.r()).getAnnotations().w(uq7.a) != null) {
                        ic0VarW = mi3Var.u() ? new ec0(method, false, 4) : new hc0(4, 1, method, true);
                    } else {
                        ic0VarW = mi3Var.w(method, false);
                    }
                }
                return x78.i(mi3Var.r(), ic0VarW, false);
            default:
                uh0 uh0Var2 = t76.a;
                tk2 tk2VarR4 = mi3Var.r();
                hi3 hi3Var2 = mi3Var.D;
                hj7 hj7VarC2 = t76.c(tk2VarR4);
                if (!(hj7VarC2 instanceof cg3)) {
                    boolean z2 = hj7VarC2 instanceof bg3;
                    mc mcVar2 = mc.x;
                    if (z2) {
                        if (mi3Var.t()) {
                            Class clsA4 = hi3Var2.a();
                            List parameters2 = mi3Var.getParameters();
                            ArrayList arrayList3 = new ArrayList(il0.j0(parameters2, 10));
                            Iterator it4 = parameters2.iterator();
                            while (it4.hasNext()) {
                                String name2 = ((hj3) it4.next()).getName();
                                name2.getClass();
                                arrayList3.add(name2);
                            }
                            return new oc(clsA4, arrayList3, mcVar2);
                        }
                        String str3 = ((bg3) hj7VarC2).h.f;
                        hi3Var2.getClass();
                        str3.getClass();
                        Class clsA5 = hi3Var2.a();
                        ArrayList arrayList4 = new ArrayList();
                        hi3.g(arrayList4, (ArrayList) hi3Var2.w(str3, false).y, true);
                        try {
                            Class[] clsArr2 = (Class[]) arrayList4.toArray(new Class[0]);
                            declaredConstructor = clsA5.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = null;
                        }
                    } else if (hj7VarC2 instanceof yf3) {
                        List list2 = ((yf3) hj7VarC2).h;
                        Class clsA6 = hi3Var2.a();
                        ArrayList arrayList5 = new ArrayList(il0.j0(list2, 10));
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            arrayList5.add(((Method) it5.next()).getName());
                        }
                        return new oc(clsA6, arrayList5, mcVar2, nc.x, list2);
                    }
                    declaredConstructor = null;
                    break;
                } else {
                    tk2 tk2VarR5 = mi3Var.r();
                    f51 f51VarH3 = tk2VarR5.h();
                    f51VarH3.getClass();
                    if (a53.c(f51VarH3) && (tk2VarR5 instanceof as0) && ((as0) tk2VarR5).s()) {
                        throw new rn3(mi3Var.r().h() + " cannot have default arguments");
                    }
                    tk2 tk2VarR6 = mi3Var.r();
                    List listK3 = tk2VarR6.K();
                    listK3.getClass();
                    if (listK3.isEmpty()) {
                        f51VarH = tk2VarR6.h();
                        f51VarH.getClass();
                        if (a53.e(f51VarH)) {
                            memberB = mi3Var.o().b();
                            memberB.getClass();
                            if (Modifier.isStatic(memberB.getModifiers())) {
                                on1Var = new on1(af1.j(tk2VarR6));
                                while (true) {
                                    if (on1Var.hasNext()) {
                                        next = on1Var.next();
                                        listK = ((fb0) next).K();
                                        listK.getClass();
                                        if (listK.isEmpty()) {
                                            it = listK.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    continue;
                                                } else if (((bs7) it.next()).k1()) {
                                                }
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                if (next instanceof tk2) {
                                }
                            }
                        }
                    } else {
                        Iterator it6 = listK3.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                f51VarH = tk2VarR6.h();
                                f51VarH.getClass();
                                if (a53.e(f51VarH)) {
                                    memberB = mi3Var.o().b();
                                    memberB.getClass();
                                    if (Modifier.isStatic(memberB.getModifiers())) {
                                        on1Var = new on1(af1.j(tk2VarR6));
                                        while (true) {
                                            if (on1Var.hasNext()) {
                                                next = on1Var.next();
                                                listK = ((fb0) next).K();
                                                listK.getClass();
                                                if (listK.isEmpty()) {
                                                    it = listK.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            continue;
                                                        } else if (((bs7) it.next()).k1()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        tk2Var = next instanceof tk2 ? (tk2) next : null;
                                    }
                                }
                            } else if (((bs7) it6.next()).k1()) {
                            }
                        }
                    }
                    if (tk2Var != null) {
                        eg3 eg3Var2 = ((cg3) t76.c(tk2Var)).h;
                        declaredConstructor = hi3Var2.n(eg3Var2.e, eg3Var2.f, true);
                    } else {
                        eg3 eg3Var3 = ((cg3) hj7VarC2).h;
                        String str4 = eg3Var3.e;
                        String str5 = eg3Var3.f;
                        Member memberB2 = mi3Var.o().b();
                        memberB2.getClass();
                        declaredConstructor = hi3Var2.n(str4, str5, !Modifier.isStatic(memberB2.getModifiers()));
                    }
                }
                if (declaredConstructor instanceof Constructor) {
                    ic0VarW2 = mi3Var.v((Constructor) declaredConstructor, mi3Var.r(), true);
                } else if (!(declaredConstructor instanceof Method)) {
                    ic0VarW2 = null;
                } else if (((ko8) mi3Var.r()).getAnnotations().w(uq7.a) != null) {
                    f51 f51VarH4 = mi3Var.r().h();
                    f51VarH4.getClass();
                    if (((if4) f51VarH4).o0()) {
                        ic0VarW2 = mi3Var.w((Method) declaredConstructor, mi3Var.o().c());
                    } else {
                        Method method2 = (Method) declaredConstructor;
                        ic0VarW2 = mi3Var.u() ? new ec0(method2, false, 4) : new hc0(4, 1, method2, true);
                    }
                } else {
                    ic0VarW2 = mi3Var.w((Method) declaredConstructor, mi3Var.o().c());
                }
                if (ic0VarW2 != null) {
                    return x78.i(mi3Var.r(), ic0VarW2, true);
                }
                return null;
        }
    }
}
