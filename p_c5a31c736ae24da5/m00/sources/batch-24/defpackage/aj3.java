package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aj3 implements pj2 {
    public final /* synthetic */ int x;
    public final cj3 y;

    public /* synthetic */ aj3(cj3 cj3Var, int i) {
        this.x = i;
        this.y = cj3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    @Override // defpackage.pj2
    public final Object invoke() {
        ?? S;
        List listAsList;
        int i = this.x;
        cj3 cj3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                gz5 gz5Var = cj3Var.c;
                wj3 wj3Var = cj3.g[0];
                dz5 dz5Var = (dz5) gz5Var.invoke();
                if (dz5Var == null) {
                    return ia4.b;
                }
                gz5 gz5Var2 = cj3Var.a;
                wj3 wj3Var2 = ei3.b[0];
                Object objInvoke = gz5Var2.invoke();
                objInvoke.getClass();
                zu4 zu4Var = ((r76) objInvoke).b;
                rf1 rf1Var = (rf1) zu4Var.y;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) zu4Var.A;
                Class cls = dz5Var.a;
                uh0 uh0VarA = by5.a(cls);
                Object obj = concurrentHashMap.get(uh0VarA);
                if (obj == null) {
                    nf2 nf2Var = by5.a(cls).a;
                    fu2 fu2Var = dz5Var.b;
                    hn3 hn3Var = (hn3) fu2Var.c;
                    hn3 hn3Var2 = hn3.MULTIFILE_CLASS;
                    if (hn3Var == hn3Var2) {
                        String[] strArr = (String[]) fu2Var.e;
                        if (hn3Var != hn3Var2) {
                            strArr = null;
                        }
                        if (strArr != null) {
                            listAsList = Arrays.asList(strArr);
                            listAsList.getClass();
                        } else {
                            listAsList = null;
                        }
                        if (listAsList == null) {
                            listAsList = dr1.x;
                        }
                        S = new ArrayList();
                        Iterator it = listAsList.iterator();
                        while (it.hasNext()) {
                            nf2 nf2Var2 = new nf2(tf3.c((String) it.next()).a.replace('/', '.'));
                            nf2 nf2VarB = nf2Var2.b();
                            vi4 vi4VarF = nf2Var2.a.f();
                            nf2 nf2Var3 = nf2.c;
                            of2 of2Var = oc8.E(vi4VarF).a;
                            of2Var.c();
                            pm4 pm4Var = (pm4) zu4Var.z;
                            ((pr2) rf1Var.c().c).getClass();
                            td4.g.getClass();
                            String strE0 = u17.e0(of2Var.a, '.', '$');
                            if (!nf2VarB.a.c()) {
                                strE0 = nf2VarB + '.' + strE0;
                            }
                            no2 no2VarN = pm4Var.n(strE0);
                            dz5 dz5Var2 = no2VarN != null ? (dz5) no2VarN.x : null;
                            if (dz5Var2 != null) {
                                S.add(dz5Var2);
                            }
                        }
                    } else {
                        S = hl0.S(dz5Var);
                    }
                    fr1 fr1Var = new fr1((nf4) rf1Var.c().b, nf2Var, 0);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = S.iterator();
                    while (it2.hasNext()) {
                        yf1 yf1VarA = rf1Var.a(fr1Var, (dz5) it2.next());
                        if (yf1VarA != null) {
                            arrayList.add(yf1VarA);
                        }
                    }
                    ja4 ja4VarF = v05.F("package " + nf2Var + " (" + dz5Var + ')', gl0.b1(arrayList));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(uh0VarA, ja4VarF);
                    obj = objPutIfAbsent == null ? ja4VarF : objPutIfAbsent;
                }
                obj.getClass();
                return (ja4) obj;
            default:
                gz5 gz5Var3 = cj3Var.c;
                wj3 wj3Var3 = cj3.g[0];
                dz5 dz5Var3 = (dz5) gz5Var3.invoke();
                if (dz5Var3 == null) {
                    return null;
                }
                fu2 fu2Var2 = dz5Var3.b;
                String[] strArr2 = (String[]) fu2Var2.e;
                String[] strArr3 = (String[]) fu2Var2.g;
                if (strArr2 == null || strArr3 == null) {
                    return null;
                }
                Pair pairH = bh3.h(strArr2, strArr3);
                return new ag7((gg3) pairH.x, (ef5) pairH.y, (td4) fu2Var2.d);
        }
    }
}
