package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fl2 {
    public static final fl2 c = new fl2(hl0.T(new dl2[]{zk2.c, cl2.c, al2.c, bl2.c}));
    public final List a;
    public final LinkedHashMap b;

    public fl2(List list) {
        this.a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            nf2 nf2Var = ((dl2) obj).a;
            Object arrayList = linkedHashMap.get(nf2Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(nf2Var, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.b = linkedHashMap;
    }

    public final el2 a(nf2 nf2Var, String str) {
        Integer numValueOf;
        nf2Var.getClass();
        str.getClass();
        List<dl2> list = (List) this.b.get(nf2Var);
        if (list == null) {
            return null;
        }
        for (dl2 dl2Var : list) {
            int i = 0;
            if (u17.h0(str, dl2Var.b, false)) {
                String strSubstring = str.substring(dl2Var.b.length());
                if (strSubstring.length() == 0) {
                    numValueOf = null;
                    break;
                }
                int length = strSubstring.length();
                int i2 = 0;
                while (true) {
                    if (i >= length) {
                        numValueOf = Integer.valueOf(i2);
                        break;
                    }
                    int iCharAt = strSubstring.charAt(i) - '0';
                    if (iCharAt < 0 || iCharAt >= 10) {
                        numValueOf = null;
                        break;
                    }
                    i2 = (i2 * 10) + iCharAt;
                    i++;
                }
                if (numValueOf != null) {
                    return new el2(dl2Var, numValueOf.intValue());
                }
            }
        }
        return null;
    }
}
