package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qh3 implements pj2 {
    public final /* synthetic */ int x;
    public final rh3 y;
    public final uh3 z;

    public qh3(uh3 uh3Var, rh3 rh3Var) {
        this.x = 0;
        this.z = uh3Var;
        this.y = rh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0145 */
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Boolean bool;
        Class[] clsArr;
        ArrayList arrayList;
        Field declaredField;
        int i = this.x;
        int i2 = 0;
        ArrayList arrayList2 = null;
        uh3 uh3Var = this.z;
        rh3 rh3Var = this.y;
        switch (i) {
            case 0:
                Class cls = uh3Var.y;
                ClassLoader classLoaderD = by5.d(cls);
                jm3 jm3Var = (jm3) rh3Var.c.getValue();
                if (jm3Var != null) {
                    ArrayList<String> arrayList3 = jm3Var.l;
                    ArrayList arrayList4 = new ArrayList();
                    for (String str : arrayList3) {
                        str.getClass();
                        Class clsH = uq7.h(classLoaderD, e74.B(str), 0);
                        nh3 nh3VarB = clsH != null ? iz5.a.b(clsH) : null;
                        if (nh3VarB != null) {
                            arrayList4.add(nh3VarB);
                        }
                    }
                    return arrayList4;
                }
                Method method = (Method) u53.s().y;
                if (method == null) {
                    bool = null;
                } else {
                    Object objInvoke = method.invoke(cls, null);
                    objInvoke.getClass();
                    bool = (Boolean) objInvoke;
                }
                if (t73.d(bool, Boolean.TRUE)) {
                    Method method2 = (Method) u53.s().z;
                    if (method2 == null) {
                        clsArr = null;
                    } else {
                        Object objInvoke2 = method2.invoke(cls, null);
                        objInvoke2.getClass();
                        clsArr = (Class[]) objInvoke2;
                    }
                    if (clsArr != null) {
                        arrayList2 = new ArrayList(clsArr.length);
                        int length = clsArr.length;
                        while (i2 < length) {
                            arrayList2.add(yh7.t(clsArr[i2]));
                            i2++;
                        }
                    }
                    if (arrayList2 != null) {
                        return arrayList2;
                    }
                }
                return dr1.x;
            case 1:
                Class cls2 = uh3Var.y;
                jm3 jm3Var2 = (jm3) rh3Var.c.getValue();
                if (jm3Var2 != null) {
                    String str2 = jm3Var2.b;
                    if (str2 == null) {
                        t73.J("name");
                        throw null;
                    }
                    uh0 uh0VarB = e74.B(str2);
                    ClassLoader classLoaderD2 = by5.d(cls2);
                    ArrayList arrayList5 = jm3Var2.i;
                    arrayList = new ArrayList();
                    Iterator it = arrayList5.iterator();
                    while (it.hasNext()) {
                        Class clsH2 = uq7.h(classLoaderD2, uh0VarB.d(vi4.e((String) it.next())), 0);
                        nh3 nh3VarB2 = clsH2 != null ? iz5.a.b(clsH2) : null;
                        if (nh3VarB2 != null) {
                            arrayList.add(nh3VarB2);
                        }
                    }
                } else {
                    Class<?>[] declaredClasses = cls2.getDeclaredClasses();
                    declaredClasses.getClass();
                    arrayList = new ArrayList();
                    int length2 = declaredClasses.length;
                    while (i2 < length2) {
                        Class<?> cls3 = declaredClasses[i2];
                        cls3.getClass();
                        arrayList.add(iz5.a.b(cls3));
                        i2++;
                    }
                }
                return arrayList;
            case 2:
                Class cls4 = uh3Var.y;
                jm3 jm3Var3 = (jm3) rh3Var.c.getValue();
                if (jm3Var3 == null) {
                    return null;
                }
                if (xn.a(jm3Var3) != vh0.OBJECT && xn.a(jm3Var3) != vh0.COMPANION_OBJECT) {
                    return null;
                }
                if (xn.a(jm3Var3) == vh0.COMPANION_OBJECT) {
                    LinkedHashSet linkedHashSet = um0.a;
                    String str3 = jm3Var3.b;
                    if (str3 == null) {
                        t73.J("name");
                        throw null;
                    }
                    if (gl0.w0(linkedHashSet, e74.B(str3).e())) {
                        declaredField = cls4.getDeclaredField("INSTANCE");
                    } else {
                        Class<?> enclosingClass = cls4.getEnclosingClass();
                        String str4 = jm3Var3.b;
                        if (str4 == null) {
                            t73.J("name");
                            throw null;
                        }
                        if (u17.h0(str4, ".", false)) {
                            p70.q("Local class is not supported: ".concat(str4));
                            return null;
                        }
                        declaredField = enclosingClass.getDeclaredField(m17.H0(m17.H0(str4, '/'), '.'));
                    }
                } else {
                    declaredField = cls4.getDeclaredField("INSTANCE");
                }
                Object obj = declaredField.get(null);
                obj.getClass();
                return obj;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                List<ai7> listP0 = rh3Var.b().p0();
                listP0.getClass();
                ArrayList arrayList6 = new ArrayList(il0.j0(listP0, 10));
                for (ai7 ai7Var : listP0) {
                    ai7Var.getClass();
                    arrayList6.add(new ik3(uh3Var, ai7Var));
                }
                return arrayList6;
            default:
                Collection<vn3> collectionB = rh3Var.b().o().b();
                collectionB.getClass();
                ArrayList arrayList7 = new ArrayList(collectionB.size());
                for (vn3 vn3Var : collectionB) {
                    vn3Var.getClass();
                    arrayList7.add(new hk3(vn3Var, new s4(vn3Var, rh3Var, uh3Var, 3)));
                }
                if4 if4VarB = rh3Var.b();
                vi4 vi4Var = gn3.e;
                if (!gn3.b(if4VarB, uy6.a) && !gn3.b(if4VarB, uy6.b)) {
                    if (arrayList7.isEmpty()) {
                        arrayList7.add(new hk3(af1.e(rh3Var.b()).e(), w03.S));
                    } else {
                        Iterator it2 = arrayList7.iterator();
                        while (it2.hasNext()) {
                            wh0 wh0VarQ = ye1.c(((hk3) it2.next()).x).q();
                            wh0VarQ.getClass();
                            if (wh0VarQ == wh0.y || wh0VarQ == wh0.B) {
                            }
                        }
                        arrayList7.add(new hk3(af1.e(rh3Var.b()).e(), w03.S));
                    }
                }
                return vl8.c(arrayList7);
        }
    }

    public /* synthetic */ qh3(rh3 rh3Var, uh3 uh3Var, int i) {
        this.x = i;
        this.y = rh3Var;
        this.z = uh3Var;
    }
}
