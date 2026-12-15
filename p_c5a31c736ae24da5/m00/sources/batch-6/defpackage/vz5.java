package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vz5 implements sg7 {
    public final Object A;
    public final /* synthetic */ int x = 1;
    public final Object y;
    public final Object z;

    public vz5(jm4 jm4Var, jw1 jw1Var, fl0 fl0Var) {
        List list = Collections.EMPTY_LIST;
        this.y = jm4Var;
        this.z = jw1Var;
        this.A = list;
    }

    public final rg7 a(vp2 vp2Var, li7 li7Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                Class cls = li7Var.a;
                if (!Object.class.isAssignableFrom(cls)) {
                    return null;
                }
                List list = Collections.EMPTY_LIST;
                ek8.r();
                return nz5.a.B(cls) ? new uz5(cls, b(vp2Var, li7Var, cls, true)) : new tz5(((jm4) obj).j(li7Var), b(vp2Var, li7Var, cls, false));
            default:
                Class cls2 = li7Var.a;
                if (cls2 == ((Class) obj) || cls2 == ((Class) this.z)) {
                    return (rg7) this.A;
                }
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:46:0x00df */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:59:0x0112 */
    /* JADX WARN: Code duplicated, block: B:62:0x0123 */
    /* JADX WARN: Code duplicated, block: B:63:0x012c */
    /* JADX WARN: Code duplicated, block: B:66:0x0131 */
    /* JADX WARN: Code duplicated, block: B:67:0x0134 */
    /* JADX WARN: Code duplicated, block: B:69:0x0137 */
    /* JADX WARN: Code duplicated, block: B:73:0x015b */
    /* JADX WARN: Code duplicated, block: B:84:0x018c */
    /* JADX WARN: Code duplicated, block: B:87:0x017c */
    /* JADX WARN: Code duplicated, block: B:90:0x015c */
    public LinkedHashMap b(vp2 vp2Var, li7 li7Var, Class cls, boolean z) {
        Method methodK;
        Field[] fieldArr;
        List listSingletonList;
        List list;
        int size;
        rz5 rz5Var;
        int i;
        List list2;
        int i2;
        int i3;
        rz5 rz5Var2;
        boolean z2;
        li7 li7Var2;
        Class cls2;
        boolean z3;
        int modifiers;
        boolean z4;
        rz5 rz5Var3;
        tc3 tc3Var;
        rg7 rg7VarC;
        boolean z5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            li7 li7Var3 = li7Var;
            Class cls3 = cls;
            while (true) {
                Type type = li7Var3.b;
                if (cls3 == Object.class) {
                    break;
                }
                Field[] declaredFields = cls3.getDeclaredFields();
                if (cls3 != cls && declaredFields.length > 0) {
                    List list3 = Collections.EMPTY_LIST;
                    ek8.r();
                }
                int length = declaredFields.length;
                boolean z6 = false;
                int i4 = 0;
                while (i4 < length) {
                    int i5 = length;
                    Field field = declaredFields[i4];
                    boolean zC = this.c(field, true);
                    boolean zC2 = this.c(field, z6);
                    if (zC || zC2) {
                        if (!z) {
                            methodK = null;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            zC2 = z6;
                            methodK = null;
                        } else {
                            methodK = nz5.a.k(cls3, field);
                            nz5.e(methodK);
                            if (methodK.getAnnotation(ak6.class) != null && field.getAnnotation(ak6.class) == null) {
                                throw new wd3(dr0.j("@SerializedName on ", nz5.d(methodK, z6), " is not supported"));
                            }
                        }
                        if (methodK == null) {
                            nz5.e(field);
                        }
                        boolean z7 = true;
                        Type typeA0 = hl0.a0(type, cls3, field.getGenericType(), new HashMap());
                        ak6 ak6Var = (ak6) field.getAnnotation(ak6.class);
                        if (ak6Var == null) {
                            listSingletonList = Collections.singletonList(field.getName());
                            fieldArr = declaredFields;
                        } else {
                            String strValue = ak6Var.value();
                            String[] strArrAlternate = ak6Var.alternate();
                            fieldArr = declaredFields;
                            if (strArrAlternate.length == 0) {
                                listSingletonList = Collections.singletonList(strValue);
                            } else {
                                ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
                                arrayList.add(strValue);
                                Collections.addAll(arrayList, strArrAlternate);
                                list = arrayList;
                            }
                            size = list.size();
                            rz5Var = null;
                            i = 0;
                            list2 = list;
                            while (i < size) {
                                String str = (String) list2.get(i);
                                if (i != 0) {
                                    zC = false;
                                }
                                int i6 = i4;
                                boolean z8 = zC2;
                                li7Var2 = new li7(typeA0);
                                List list4 = list2;
                                cls2 = li7Var2.a;
                                if (cls2 == null && cls2.isPrimitive()) {
                                    z3 = z7;
                                } else {
                                    z3 = false;
                                }
                                modifiers = field.getModifiers();
                                if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                                    z4 = false;
                                } else {
                                    z4 = z7;
                                }
                                rz5Var3 = rz5Var;
                                tc3Var = (tc3) field.getAnnotation(tc3.class);
                                int i7 = size;
                                if (tc3Var != null) {
                                    rg7VarC = fl0.b((jm4) this.y, vp2Var, li7Var2, tc3Var);
                                } else {
                                    rg7VarC = null;
                                }
                                int i8 = i;
                                if (rg7VarC != null) {
                                    z5 = z7;
                                } else {
                                    z5 = false;
                                }
                                if (rg7VarC == null) {
                                    rg7VarC = vp2Var.c(li7Var2);
                                }
                                boolean z9 = z7;
                                Type type2 = typeA0;
                                boolean z10 = zC;
                                rz5Var = (rz5) linkedHashMap.put(str, new rz5(str, field, z10, z8, methodK, z5, rg7VarC, vp2Var, li7Var2, z3, z4));
                                if (rz5Var3 == null) {
                                    rz5Var = rz5Var3;
                                }
                                i = i8 + 1;
                                this = this;
                                vp2Var = vp2Var;
                                zC = z10;
                                zC2 = z8;
                                methodK = methodK;
                                typeA0 = type2;
                                i4 = i6;
                                list2 = list4;
                                i5 = i5;
                                z7 = z9;
                                size = i7;
                            }
                            i2 = i4;
                            i3 = i5;
                            rz5Var2 = rz5Var;
                            z2 = false;
                            if (rz5Var2 == null) {
                                throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + rz5Var2.a + "'; conflict is caused by fields " + nz5.c(rz5Var2.b) + " and " + nz5.c(field));
                            }
                        }
                        list = listSingletonList;
                        size = list.size();
                        rz5Var = null;
                        i = 0;
                        list2 = list;
                        while (i < size) {
                            String str2 = (String) list2.get(i);
                            if (i != 0) {
                                zC = false;
                            }
                            int i9 = i4;
                            boolean z11 = zC2;
                            li7Var2 = new li7(typeA0);
                            List list5 = list2;
                            cls2 = li7Var2.a;
                            if (cls2 == null) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            modifiers = field.getModifiers();
                            if (Modifier.isStatic(modifiers)) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            rz5Var3 = rz5Var;
                            tc3Var = (tc3) field.getAnnotation(tc3.class);
                            int i10 = size;
                            if (tc3Var != null) {
                                rg7VarC = fl0.b((jm4) this.y, vp2Var, li7Var2, tc3Var);
                            } else {
                                rg7VarC = null;
                            }
                            int i11 = i;
                            if (rg7VarC != null) {
                                z5 = z7;
                            } else {
                                z5 = false;
                            }
                            if (rg7VarC == null) {
                                rg7VarC = vp2Var.c(li7Var2);
                            }
                            boolean z12 = z7;
                            Type type3 = typeA0;
                            boolean z13 = zC;
                            rz5Var = (rz5) linkedHashMap.put(str2, new rz5(str2, field, z13, z11, methodK, z5, rg7VarC, vp2Var, li7Var2, z3, z4));
                            if (rz5Var3 == null) {
                                rz5Var = rz5Var3;
                            }
                            i = i11 + 1;
                            this = this;
                            vp2Var = vp2Var;
                            zC = z13;
                            zC2 = z11;
                            methodK = methodK;
                            typeA0 = type3;
                            i4 = i9;
                            list2 = list5;
                            i5 = i5;
                            z7 = z12;
                            size = i10;
                        }
                        i2 = i4;
                        i3 = i5;
                        rz5Var2 = rz5Var;
                        z2 = false;
                        if (rz5Var2 == null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + rz5Var2.a + "'; conflict is caused by fields " + nz5.c(rz5Var2.b) + " and " + nz5.c(field));
                        }
                    } else {
                        fieldArr = declaredFields;
                        z2 = z6;
                        i2 = i4;
                        i3 = i5;
                    }
                    i4 = i2 + 1;
                    this = this;
                    vp2Var = vp2Var;
                    declaredFields = fieldArr;
                    length = i3;
                    z6 = z2;
                }
                li7Var3 = new li7(hl0.a0(type, cls3, cls3.getGenericSuperclass(), new HashMap()));
                cls3 = li7Var3.a;
            }
        }
        return linkedHashMap;
    }

    public boolean c(Field field, boolean z) {
        jw1 jw1Var = (jw1) this.z;
        Class<?> type = field.getType();
        jw1Var.getClass();
        if (jw1.c(type)) {
            return false;
        }
        jw1Var.b(z);
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || jw1.c(field.getType())) {
            return false;
        }
        List list = z ? jw1Var.x : jw1Var.y;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        return true;
    }

    public String toString() {
        switch (this.x) {
            case 1:
                return "Factory[type=" + ((Class) this.z).getName() + "+" + ((Class) this.y).getName() + ",adapter=" + ((rg7) this.A) + "]";
            default:
                return super.toString();
        }
    }

    public vz5(Class cls, Class cls2, rg7 rg7Var) {
        this.y = cls;
        this.z = cls2;
        this.A = rg7Var;
    }
}
