package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cp3 implements pj2 {
    public final /* synthetic */ int x = 1;
    public final fk6 y;
    public final fp3 z;

    public cp3(fp3 fp3Var, fk6 fk6Var) {
        this.z = fp3Var;
        this.y = fk6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [da3, jh0, vk2] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [fp3] */
    /* JADX WARN: Type inference failed for: r8v6, types: [fp3] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // defpackage.pj2
    public final Object invoke() {
        my5 my5Var;
        if4 if4Var;
        Class cls;
        ArrayList arrayList;
        mi7 mi7Var;
        List listU;
        ?? arrayList2;
        ?? r9;
        ?? r8;
        Pair pair;
        List listD;
        int i = this.x;
        fk6 fk6Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                bd bdVar = pr2.y;
                fp3 fp3Var = this.z;
                my5 my5Var2 = fp3Var.o;
                fk6 fk6Var2 = fp3Var.b;
                if4 if4Var2 = fp3Var.n;
                Constructor<?>[] declaredConstructors = my5Var2.a.getDeclaredConstructors();
                declaredConstructors.getClass();
                boolean z = false;
                List<py5> listW = ij6.W(new se7(new a92(zk.Q(declaredConstructors), false, hy5.x), iy5.x));
                ArrayList arrayList3 = new ArrayList(listW.size());
                for (py5 py5Var : listW) {
                    zo3 zo3VarY = ve2.y(fk6Var2, py5Var);
                    ua3 ua3Var = (ua3) fk6Var2.x;
                    ua3Var.j.getClass();
                    da3 da3VarA1 = da3.A1(if4Var2, zo3VarY, z, v60.r(py5Var));
                    fk6 fk6Var3 = new fk6(ua3Var, new wd7(fk6Var2, da3VarA1, py5Var, if4Var2.p0().size()), (Lazy) fk6Var2.z);
                    Constructor constructor = py5Var.a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    genericParameterTypes.getClass();
                    if (genericParameterTypes.length == 0) {
                        listD = dr1.x;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) zk.Y(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            p70.r(constructor, "Illegal generic signature: ");
                            return null;
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) zk.Y(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
                        }
                        listD = py5Var.d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    b40 b40VarU = rp3.u(fk6Var3, da3VarA1, listD);
                    List listP0 = if4Var2.p0();
                    listP0.getClass();
                    ArrayList typeParameters = py5Var.getTypeParameters();
                    ArrayList arrayList4 = new ArrayList(il0.j0(typeParameters, 10));
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        fp3 fp3Var2 = fp3Var;
                        ai7 ai7VarE = ((ci7) fk6Var3.y).e((az5) it.next());
                        ai7VarE.getClass();
                        arrayList4.add(ai7VarE);
                        fp3Var = fp3Var2;
                    }
                    da3VarA1.y1((List) b40VarU.z, ek8.L(py5Var.e()), gl0.N0(listP0, arrayList4));
                    da3VarA1.r1(false);
                    da3VarA1.s1(b40VarU.y);
                    da3VarA1.t1(if4Var2.Z());
                    ((ua3) fk6Var3.x).g.getClass();
                    arrayList3.add(da3VarA1);
                    fp3Var = fp3Var;
                    z = false;
                }
                fp3 fp3Var3 = fp3Var;
                boolean zG = my5Var2.g();
                Class cls2 = my5Var2.a;
                mi7 mi7Var2 = mi7.y;
                if (zG) {
                    ((ua3) fk6Var2.x).j.getClass();
                    da3 da3VarA2 = da3.A1(if4Var2, bdVar, true, v60.r(my5Var2));
                    ArrayList<yy5> arrayListF = my5Var2.f();
                    ArrayList arrayList5 = new ArrayList(arrayListF.size());
                    boolean z2 = false;
                    Object obj = null;
                    ib3 ib3VarX = ak4.x(mi7Var2, false, null, 6);
                    int i2 = 0;
                    for (yy5 yy5Var : arrayListF) {
                        vn3 vn3VarU = ((t58) fk6Var2.A).U(yy5Var.f(), ib3VarX);
                        mi7 mi7Var3 = mi7Var2;
                        vi4 vi4VarC = yy5Var.c();
                        ((ua3) fk6Var2.x).j.getClass();
                        ArrayList arrayList6 = arrayList5;
                        Class cls3 = cls2;
                        da3 da3Var = da3VarA2;
                        arrayList6.add(new bs7(da3Var, null, i2, bdVar, vi4VarC, vn3VarU, false, false, false, null, v60.r(yy5Var)));
                        arrayList3 = arrayList3;
                        arrayList5 = arrayList6;
                        da3VarA2 = da3Var;
                        i2++;
                        my5Var2 = my5Var2;
                        cls2 = cls3;
                        if4Var2 = if4Var2;
                        ib3VarX = ib3VarX;
                        mi7Var2 = mi7Var3;
                        z2 = false;
                        obj = null;
                    }
                    my5Var = my5Var2;
                    if4Var = if4Var2;
                    cls = cls2;
                    mi7Var = mi7Var2;
                    ArrayList arrayList7 = arrayList5;
                    jh0 jh0Var = da3VarA2;
                    arrayList = arrayList3;
                    jh0Var.s1(z2);
                    bf1 visibility = if4Var.getVisibility();
                    visibility.getClass();
                    if (visibility.equals(ka3.b)) {
                        visibility = ka3.c;
                        visibility.getClass();
                    }
                    jh0Var.x1(arrayList7, visibility);
                    jh0Var.r1(z2);
                    jh0Var.t1(if4Var.Z());
                    String strL = zj4.l(jh0Var, 2);
                    if (arrayList.isEmpty()) {
                        arrayList.add(jh0Var);
                        ((ua3) fk6Var.x).g.getClass();
                    } else {
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                arrayList.add(jh0Var);
                                ((ua3) fk6Var.x).g.getClass();
                            }
                        } while (!zj4.l((jh0) it2.next(), 2).equals(strL));
                    }
                } else {
                    my5Var = my5Var2;
                    if4Var = if4Var2;
                    cls = cls2;
                    arrayList = arrayList3;
                    mi7Var = mi7Var2;
                }
                ((uo4) ((ua3) fk6Var.x).x).getClass();
                if4Var.getClass();
                fk6Var.getClass();
                ra4 ra4Var = ((ua3) fk6Var.x).r;
                if (arrayList.isEmpty()) {
                    boolean zIsAnnotation = cls.isAnnotation();
                    cls.isInterface();
                    if (zIsAnnotation) {
                        ua3 ua3Var2 = (ua3) fk6Var2.x;
                        t58 t58Var = (t58) fk6Var2.A;
                        ua3Var2.j.getClass();
                        if4 if4Var3 = if4Var;
                        ?? A1 = da3.A1(if4Var3, bdVar, true, v60.r(my5Var));
                        if (zIsAnnotation) {
                            List listD2 = my5Var.d();
                            arrayList2 = new ArrayList(listD2.size());
                            ib3 ib3VarX2 = ak4.x(mi7Var, true, null, 6);
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList<vy5> arrayList9 = new ArrayList();
                            for (Object obj2 : listD2) {
                                if (t73.d(((vy5) obj2).c(), gf3.b)) {
                                    arrayList8.add(obj2);
                                } else {
                                    arrayList9.add(obj2);
                                }
                            }
                            arrayList8.size();
                            vy5 vy5Var = (vy5) gl0.D0(arrayList8);
                            if (vy5Var != null) {
                                zy5 zy5VarF = vy5Var.f();
                                if (zy5VarF instanceof gy5) {
                                    gy5 gy5Var = (gy5) zy5VarF;
                                    pair = new Pair(t58Var.T(gy5Var, ib3VarX2, true), t58Var.U(gy5Var.b, ib3VarX2));
                                } else {
                                    pair = new Pair(t58Var.U(zy5VarF, ib3VarX2), null);
                                }
                                ?? r10 = fp3Var3;
                                r10.v(arrayList2, A1, 0, vy5Var, (vn3) pair.x, (vn3) pair.y);
                                r8 = r10;
                            } else {
                                r8 = fp3Var3;
                            }
                            int i3 = vy5Var != null ? 1 : 0;
                            int i4 = 0;
                            for (vy5 vy5Var2 : arrayList9) {
                                r8.v(arrayList2, A1, i4 + i3, vy5Var2, t58Var.U(vy5Var2.f(), ib3VarX2), null);
                                i4++;
                            }
                        } else {
                            arrayList2 = Collections.EMPTY_LIST;
                        }
                        A1.s1(false);
                        bf1 visibility2 = if4Var3.getVisibility();
                        visibility2.getClass();
                        if (visibility2.equals(ka3.b)) {
                            visibility2 = ka3.c;
                            visibility2.getClass();
                        }
                        A1.x1(arrayList2, visibility2);
                        A1.r1(true);
                        A1.t1(if4Var3.Z());
                        ((ua3) fk6Var2.x).g.getClass();
                        r9 = A1;
                    } else {
                        r9 = 0;
                    }
                    listU = hl0.U(r9);
                } else {
                    listU = arrayList;
                }
                return gl0.b1(ra4Var.t(fk6Var, listU));
            default:
                d57 d57Var = ((ua3) fk6Var.x).x;
                if4 if4Var4 = this.z.n;
                ((uo4) d57Var).getClass();
                if4Var4.getClass();
                fk6Var.getClass();
                return gl0.f1(new ArrayList());
        }
    }

    public cp3(fk6 fk6Var, fp3 fp3Var) {
        this.y = fk6Var;
        this.z = fp3Var;
    }
}
