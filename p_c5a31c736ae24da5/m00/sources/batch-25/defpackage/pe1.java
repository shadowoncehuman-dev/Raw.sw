package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pe1 {
    public static final so4 c = new so4(21);
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final pe1 m;
    public static final pe1 n;
    public static final pe1 o;
    public static final pe1 p;
    public static final pe1 q;
    public static final ArrayList r;
    public static final ArrayList s;
    public final List a;
    public final int b;

    static {
        oe1 oe1Var;
        int i2 = d;
        int i3 = i2 << 1;
        e = i2;
        int i4 = i2 << 2;
        f = i3;
        int i5 = i2 << 3;
        g = i4;
        int i6 = i2 << 4;
        h = i5;
        int i7 = i2 << 5;
        i = i6;
        j = i7;
        d = i2 << 7;
        int i8 = (i2 << 6) - 1;
        k = i8;
        int i9 = i2 | i3 | i4;
        l = i9;
        m = new pe1(i8);
        n = new pe1(i6 | i7);
        new pe1(i2);
        new pe1(i3);
        new pe1(i4);
        o = new pe1(i9);
        new pe1(i5);
        p = new pe1(i6);
        q = new pe1(i7);
        new pe1(i3 | i6 | i7);
        Field[] fields = pe1.class.getFields();
        fields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            oe1 oe1Var2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            pe1 pe1Var = obj instanceof pe1 ? (pe1) obj : null;
            if (pe1Var != null) {
                int i10 = pe1Var.b;
                String name = field2.getName();
                name.getClass();
                oe1Var2 = new oe1(i10, name);
            }
            if (oe1Var2 != null) {
                arrayList2.add(oe1Var2);
            }
        }
        r = arrayList2;
        Field[] fields2 = pe1.class.getFields();
        fields2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (t73.d(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            obj3.getClass();
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                name2.getClass();
                oe1Var = new oe1(iIntValue, name2);
            } else {
                oe1Var = null;
            }
            if (oe1Var != null) {
                arrayList5.add(oe1Var);
            }
        }
        s = arrayList5;
    }

    public pe1(int i2, List list) {
        list.getClass();
        this.a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i2 &= ~((ne1) it.next()).a();
        }
        this.b = i2;
    }

    public final boolean a(int i2) {
        return (this.b & i2) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!pe1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        pe1 pe1Var = (pe1) obj;
        return t73.d(this.a, pe1Var.a) && this.b == pe1Var.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        Object next;
        Iterator it = r.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((oe1) next).a != this.b);
        oe1 oe1Var = (oe1) next;
        String strH0 = oe1Var != null ? oe1Var.b : null;
        if (strH0 == null) {
            ArrayList arrayList = new ArrayList();
            for (oe1 oe1Var2 : s) {
                String str = a(oe1Var2.a) ? oe1Var2.b : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strH0 = gl0.H0(arrayList, " | ", null, null, null, 62);
        }
        StringBuilder sbN = bv0.n("DescriptorKindFilter(", strH0, ", ");
        sbN.append(this.a);
        sbN.append(')');
        return sbN.toString();
    }

    public /* synthetic */ pe1(int i2) {
        this(i2, dr1.x);
    }
}
