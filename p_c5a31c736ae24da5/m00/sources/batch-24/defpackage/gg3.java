package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gg3 implements wi4 {
    public static final List A;
    public final String[] x;
    public final Set y;
    public final ArrayList z;

    static {
        String strH0 = gl0.H0(hl0.T(new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), "", null, null, null, 62);
        List listT = hl0.T(new String[]{strH0.concat("/Any"), strH0.concat("/Nothing"), strH0.concat("/Unit"), strH0.concat("/Throwable"), strH0.concat("/Number"), strH0.concat("/Byte"), strH0.concat("/Double"), strH0.concat("/Float"), strH0.concat("/Int"), strH0.concat("/Long"), strH0.concat("/Short"), strH0.concat("/Boolean"), strH0.concat("/Char"), strH0.concat("/CharSequence"), strH0.concat("/String"), strH0.concat("/Comparable"), strH0.concat("/Enum"), strH0.concat("/Array"), strH0.concat("/ByteArray"), strH0.concat("/DoubleArray"), strH0.concat("/FloatArray"), strH0.concat("/IntArray"), strH0.concat("/LongArray"), strH0.concat("/ShortArray"), strH0.concat("/BooleanArray"), strH0.concat("/CharArray"), strH0.concat("/Cloneable"), strH0.concat("/Annotation"), strH0.concat("/collections/Iterable"), strH0.concat("/collections/MutableIterable"), strH0.concat("/collections/Collection"), strH0.concat("/collections/MutableCollection"), strH0.concat("/collections/List"), strH0.concat("/collections/MutableList"), strH0.concat("/collections/Set"), strH0.concat("/collections/MutableSet"), strH0.concat("/collections/Map"), strH0.concat("/collections/MutableMap"), strH0.concat("/collections/Map.Entry"), strH0.concat("/collections/MutableMap.MutableEntry"), strH0.concat("/collections/Iterator"), strH0.concat("/collections/MutableIterator"), strH0.concat("/collections/ListIterator"), strH0.concat("/collections/MutableListIterator")});
        A = listT;
        bl blVarG1 = gl0.g1(listT);
        int iQ = y14.Q(il0.j0(blVarG1, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        Iterator it = blVarG1.iterator();
        while (true) {
            hn1 hn1Var = (hn1) it;
            if (!hn1Var.y.hasNext()) {
                return;
            }
            o43 o43Var = (o43) hn1Var.next();
            linkedHashMap.put((String) o43Var.b, Integer.valueOf(o43Var.a));
        }
    }

    public gg3(zg3 zg3Var, String[] strArr) {
        strArr.getClass();
        List list = zg3Var.z;
        Set setF1 = list.isEmpty() ? ir1.x : gl0.f1(list);
        List<yg3> list2 = zg3Var.y;
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (yg3 yg3Var : list2) {
            int i = yg3Var.z;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(yg3Var);
            }
        }
        arrayList.trimToSize();
        this.x = strArr;
        this.y = setF1;
        this.z = arrayList;
    }

    @Override // defpackage.wi4
    public final String G(int i) {
        return getString(i);
    }

    @Override // defpackage.wi4
    public final boolean S(int i) {
        return this.y.contains(Integer.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f */
    @Override // defpackage.wi4
    public final String getString(int i) {
        String strReplace;
        yg3 yg3Var = (yg3) this.z.get(i);
        int i2 = yg3Var.y;
        if ((i2 & 4) == 4) {
            Object obj = yg3Var.B;
            if (obj instanceof String) {
                strReplace = (String) obj;
            } else {
                w80 w80Var = (w80) obj;
                String strN = w80Var.n();
                if (w80Var.h()) {
                    yg3Var.B = strN;
                }
                strReplace = strN;
            }
        } else if ((i2 & 2) == 2) {
            List list = A;
            int size = list.size();
            int i3 = yg3Var.A;
            if (i3 < 0 || i3 >= size) {
                strReplace = this.x[i];
            } else {
                strReplace = (String) list.get(i3);
            }
        } else {
            strReplace = this.x[i];
        }
        if (yg3Var.D.size() >= 2) {
            List list2 = yg3Var.D;
            list2.getClass();
            Integer num = (Integer) list2.get(0);
            Integer num2 = (Integer) list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strReplace.length()) {
                strReplace = strReplace.substring(num.intValue(), num2.intValue());
            }
        }
        if (yg3Var.F.size() >= 2) {
            List list3 = yg3Var.F;
            list3.getClass();
            Integer num3 = (Integer) list3.get(0);
            Integer num4 = (Integer) list3.get(1);
            strReplace.getClass();
            strReplace = strReplace.replace((char) num3.intValue(), (char) num4.intValue());
            strReplace.getClass();
        }
        xg3 xg3Var = yg3Var.C;
        if (xg3Var == null) {
            xg3Var = xg3.y;
        }
        int iOrdinal = xg3Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                strReplace.getClass();
                strReplace = strReplace.replace('$', '.');
                strReplace.getClass();
            } else {
                if (iOrdinal != 2) {
                    c82.b();
                    return null;
                }
                if (strReplace.length() >= 2) {
                    strReplace = strReplace.substring(1, strReplace.length() - 1);
                }
                strReplace = strReplace.replace('$', '.');
                strReplace.getClass();
            }
        }
        strReplace.getClass();
        return strReplace;
    }
}
