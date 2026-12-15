package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cg6 extends ko8 {
    public long[] A;
    public long[] B;
    public long z;

    public static Serializable h1(int i, y05 y05Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(y05Var.u()));
        }
        if (i == 1) {
            return Boolean.valueOf(y05Var.A() == 1);
        }
        if (i == 2) {
            return j1(y05Var);
        }
        if (i != 3) {
            if (i == 8) {
                return i1(y05Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(y05Var.u()));
                y05Var.O(2);
                return date;
            }
            int iE = y05Var.E();
            ArrayList arrayList = new ArrayList(iE);
            for (int i2 = 0; i2 < iE; i2++) {
                Serializable serializableH1 = h1(y05Var.A(), y05Var);
                if (serializableH1 != null) {
                    arrayList.add(serializableH1);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strJ1 = j1(y05Var);
            int iA = y05Var.A();
            if (iA == 9) {
                return map;
            }
            Serializable serializableH2 = h1(iA, y05Var);
            if (serializableH2 != null) {
                map.put(strJ1, serializableH2);
            }
        }
    }

    public static HashMap i1(y05 y05Var) {
        int iE = y05Var.E();
        HashMap map = new HashMap(iE);
        for (int i = 0; i < iE; i++) {
            String strJ1 = j1(y05Var);
            Serializable serializableH1 = h1(y05Var.A(), y05Var);
            if (serializableH1 != null) {
                map.put(strJ1, serializableH1);
            }
        }
        return map;
    }

    public static String j1(y05 y05Var) {
        int iH = y05Var.H();
        int i = y05Var.b;
        y05Var.O(iH);
        return new String(y05Var.a, i, iH);
    }
}
