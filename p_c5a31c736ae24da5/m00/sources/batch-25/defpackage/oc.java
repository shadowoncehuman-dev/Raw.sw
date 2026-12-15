package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oc implements sb0 {
    public final Class a;
    public final ArrayList b;
    public final mc c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public oc(Class cls, ArrayList arrayList, mc mcVar, nc ncVar, List list) {
        cls.getClass();
        list.getClass();
        this.a = cls;
        this.b = arrayList;
        this.c = mcVar;
        this.d = list;
        ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.e = arrayList2;
        List list2 = this.d;
        ArrayList arrayList3 = new ArrayList(il0.j0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            returnType.getClass();
            Class<?> cls2 = (Class) by5.c.get(returnType);
            if (cls2 != null) {
                returnType = cls2;
            }
            arrayList3.add(returnType);
        }
        this.f = arrayList3;
        List list3 = this.d;
        ArrayList arrayList4 = new ArrayList(il0.j0(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.g = arrayList4;
        if (this.c == mc.y && ncVar == nc.x) {
            ArrayList arrayList5 = this.b;
            arrayList5.getClass();
            ArrayList arrayList6 = new ArrayList(il0.j0(arrayList5, 10));
            boolean z = false;
            for (Object obj : arrayList5) {
                boolean z2 = true;
                if (!z && t73.d(obj, "value")) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList6.add(obj);
                }
            }
            if (arrayList6.isEmpty()) {
                return;
            }
            c82.r("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            throw null;
        }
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

    /* JADX WARN: Code duplicated, block: B:35:0x008d */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3 */
    /* JADX WARN: Code duplicated, block: B:49:0x0114 */
    /* JADX WARN: Code duplicated, block: B:52:0x013c */
    /* JADX WARN: Code duplicated, block: B:58:0x0091 */
    public final Object call(Object[] objArr) {
        Object obj;
        Class cls;
        nh3 nh3VarB;
        String strE;
        jz5 jz5Var;
        String strE2;
        objArr.getClass();
        ArrayList arrayList = this.e;
        if (arrayList.size() != objArr.length) {
            StringBuilder sb = new StringBuilder("Callable expects ");
            sb.append(arrayList.size());
            sb.append(" arguments, but ");
            p70.s(dr0.l(sb, objArr.length, " were provided."));
            return null;
        }
        ArrayList arrayList2 = new ArrayList(objArr.length);
        int length = objArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.b;
            if (i >= length) {
                return to.e(this.a, x14.a0(gl0.h1(arrayList3, arrayList2)), this.d);
            }
            Object array = objArr[i];
            int i3 = i2 + 1;
            ArrayList arrayList4 = this.f;
            if (array == null && this.c == mc.x) {
                array = this.g.get(i2);
            } else {
                Class cls2 = (Class) arrayList4.get(i2);
                if (array instanceof Class) {
                    array = null;
                } else {
                    if (array instanceof nh3) {
                        array = yh7.q((nh3) array);
                    } else {
                        if (array instanceof Object[]) {
                            Object[] objArr2 = (Object[]) array;
                            if (objArr2 instanceof Class[]) {
                                obj = null;
                            } else if (objArr2 instanceof nh3[]) {
                                nh3[] nh3VarArr = (nh3[]) array;
                                ArrayList arrayList5 = new ArrayList(nh3VarArr.length);
                                for (nh3 nh3Var : nh3VarArr) {
                                    arrayList5.add(yh7.q(nh3Var));
                                }
                                obj = null;
                                array = arrayList5.toArray(new Class[0]);
                            } else {
                                obj = null;
                                array = objArr2;
                            }
                            array = obj;
                        }
                        if (!cls2.isInstance(array)) {
                            array = obj;
                        }
                    }
                    obj = null;
                    if (!cls2.isInstance(array)) {
                        array = obj;
                    }
                }
                if (array == null) {
                    String str = (String) arrayList3.get(i2);
                    cls = (Class) arrayList4.get(i2);
                    if (t73.d(cls, Class.class)) {
                        nh3VarB = iz5.a.b(nh3.class);
                    } else if (cls.isArray() || !t73.d(cls.getComponentType(), Class.class)) {
                        nh3VarB = iz5.a.b(cls);
                    } else {
                        nh3VarB = iz5.a.b(nh3[].class);
                    }
                    strE = nh3VarB.e();
                    jz5Var = iz5.a;
                    if (t73.d(strE, jz5Var.b(Object[].class).e())) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(nh3VarB.e());
                        sb2.append('<');
                        Class<?> componentType = yh7.q(nh3VarB).getComponentType();
                        componentType.getClass();
                        sb2.append(jz5Var.b(componentType).e());
                        sb2.append('>');
                        strE2 = sb2.toString();
                    } else {
                        strE2 = nh3VarB.e();
                    }
                    throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + strE2);
                }
                arrayList2.add(array);
                i++;
                i2 = i3;
            }
            if (array == null) {
                String str2 = (String) arrayList3.get(i2);
                cls = (Class) arrayList4.get(i2);
                if (t73.d(cls, Class.class)) {
                    nh3VarB = iz5.a.b(nh3.class);
                } else if (cls.isArray()) {
                    nh3VarB = iz5.a.b(cls);
                } else {
                    nh3VarB = iz5.a.b(cls);
                }
                strE = nh3VarB.e();
                jz5Var = iz5.a;
                if (t73.d(strE, jz5Var.b(Object[].class).e())) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(nh3VarB.e());
                    sb3.append('<');
                    Class<?> componentType2 = yh7.q(nh3VarB).getComponentType();
                    componentType2.getClass();
                    sb3.append(jz5Var.b(componentType2).e());
                    sb3.append('>');
                    strE2 = sb3.toString();
                } else {
                    strE2 = nh3VarB.e();
                }
                throw new IllegalArgumentException("Argument #" + i2 + ' ' + str2 + " is not of the required type " + strE2);
            }
            arrayList2.add(array);
            i++;
            i2 = i3;
        }
    }

    public final Type getReturnType() {
        return this.a;
    }

    public /* synthetic */ oc(Class cls, ArrayList arrayList, mc mcVar) {
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, mcVar, nc.y, arrayList2);
    }
}
