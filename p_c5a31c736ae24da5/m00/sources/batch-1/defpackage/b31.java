package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b31 implements w63 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Map d;
    public final /* synthetic */ ConcurrentHashMap.KeySetView e;

    public /* synthetic */ b31(String str, String str2, Context context, Map map, ConcurrentHashMap.KeySetView keySetView) {
        this.a = str;
        this.b = str2;
        this.c = context;
        this.d = map;
        this.e = keySetView;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0148 */
    /* JADX WARN: Code duplicated, block: B:109:0x0135 */
    /* JADX WARN: Code duplicated, block: B:37:0x0105 */
    /* JADX WARN: Code duplicated, block: B:41:0x0119 */
    /* JADX WARN: Code duplicated, block: B:45:0x013b */
    public final m46 a(vv5 vv5Var) {
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        la0 la0Var;
        String str = this.a;
        String strK = this.b;
        Context context = this.c;
        Map map = this.d;
        ConcurrentHashMap.KeySetView keySetView = this.e;
        m46 m46VarB = vv5Var.b(vv5Var.e);
        if (str != null) {
            TreeMap treeMapD = m46VarB.C.d();
            LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(treeMapD.size()));
            for (Map.Entry entry : treeMapD.entrySet()) {
                linkedHashMap.put(entry.getKey(), gl0.H0((Iterable) entry.getValue(), ",", null, null, null, 62));
            }
            int i = m46VarB.A;
            dr1 dr1Var = dr1.x;
            if (i == 200 || i == 206) {
                ArrayList arrayListC = sn2.C(sn2.q(linkedHashMap, "vary"));
                ArrayList<String> arrayListC2 = sn2.C(sn2.q(linkedHashMap, "cache-control"));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String strSubstring : arrayListC2) {
                    int iP0 = m17.p0(strSubstring, '=', 0, 6);
                    if (iP0 >= 0) {
                        strSubstring = strSubstring.substring(0, iP0);
                    }
                    String lowerCase = m17.O0(strSubstring).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase.length() > 0) {
                        linkedHashSet.add(lowerCase);
                    }
                }
                if (arrayListC.isEmpty()) {
                    boolean z = !linkedHashSet.contains("public") || linkedHashSet.contains("must-revalidate") || linkedHashSet.contains("s-maxage");
                    arrayList = new ArrayList(il0.j0(arrayListC, 10));
                    it = arrayListC.iterator();
                    while (it.hasNext()) {
                        String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        arrayList.add(lowerCase2);
                    }
                    arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (!t73.d((String) obj, "*")) {
                            arrayList2.add(obj);
                        }
                    }
                    la0Var = new la0(gl0.V0(gl0.b1(gl0.e1(arrayList2))), true, z);
                } else {
                    Iterator it2 = arrayListC.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (linkedHashSet.contains("public")) {
                            }
                            arrayList = new ArrayList(il0.j0(arrayListC, 10));
                            it = arrayListC.iterator();
                            while (it.hasNext()) {
                                String lowerCase3 = ((String) it.next()).toLowerCase(Locale.ROOT);
                                lowerCase3.getClass();
                                arrayList.add(lowerCase3);
                            }
                            arrayList2 = new ArrayList();
                            while (r7.hasNext()) {
                                if (!t73.d((String) obj, "*")) {
                                    arrayList2.add(obj);
                                }
                            }
                            la0Var = new la0(gl0.V0(gl0.b1(gl0.e1(arrayList2))), true, z);
                        } else if (t73.d(m17.O0((String) it2.next()).toString(), "*")) {
                            la0Var = new la0(dr1Var, false, false);
                        }
                    }
                }
            } else {
                la0Var = new la0(dr1Var, false, false);
            }
            if (strK == null) {
                strK = oa0.a.k(str, map, context);
            }
            String str2 = strK;
            if (keySetView.add(str2)) {
                synchronized (oa0.a) {
                    try {
                        str2.getClass();
                        LinkedHashMap linkedHashMapF = oa0.f(map);
                        List list = la0Var.a;
                        int iQ = y14.Q(il0.j0(list, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ);
                        for (Object obj2 : list) {
                            String str3 = (String) linkedHashMapF.get((String) obj2);
                            if (str3 == null) {
                                str3 = "";
                            }
                            linkedHashMap2.put(obj2, str3);
                        }
                        na0 na0Var = new na0(str2, la0Var.a, linkedHashMap2, oa0.b(linkedHashMapF), la0Var.c, la0Var.b);
                        List listD = oa0.d(context, str);
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : listD) {
                            if (!((na0) obj3).a.equals(str2)) {
                                arrayList3.add(obj3);
                            }
                        }
                        oa0.i(context, str, gl0.O0(arrayList3, na0Var));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (!la0Var.b) {
                lq7.w(str, str2);
                kh khVar = new kh(str, 5, str2);
                o46 o46Var = m46VarB.D;
                if (o46Var != null) {
                    c31 c31Var = new c31(khVar, o46Var.B());
                    k46 k46VarP = m46VarB.p();
                    k46VarP.g = new wv5(o46Var.w(), o46Var.q(), new mv5(c31Var), 1);
                    return k46VarP.a();
                }
            }
        }
        return m46VarB;
    }
}
