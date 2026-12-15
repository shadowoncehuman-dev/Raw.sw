package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wf1 {
    public static final /* synthetic */ wj3[] j;
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final dw3 d;
    public final dw3 e;
    public final t52 f;
    public final gw3 g;
    public final gw3 h;
    public final /* synthetic */ xf1 i;

    static {
        vd5 vd5Var = new vd5(wf1.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
        jz5 jz5Var = iz5.a;
        j = new wj3[]{jz5Var.f(vd5Var), dr0.d(wf1.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, jz5Var)};
    }

    public wf1(xf1 xf1Var, List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.i = xf1Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            vi4 vi4VarU = yh7.u((wi4) xf1Var.b.b, ((af5) ((s3) obj)).C);
            Object arrayList = linkedHashMap.get(vi4VarU);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(vi4VarU, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.a = a(linkedHashMap);
        xf1 xf1Var2 = this.i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : list2) {
            vi4 vi4VarU2 = yh7.u((wi4) xf1Var2.b.b, ((if5) ((s3) obj2)).C);
            Object arrayList2 = linkedHashMap2.get(vi4VarU2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(vi4VarU2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.b = a(linkedHashMap2);
        ((pr2) ((df1) this.i.b.a).c).getClass();
        xf1 xf1Var3 = this.i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : list3) {
            vi4 vi4VarU3 = yh7.u((wi4) xf1Var3.b.b, ((uf5) ((s3) obj3)).B);
            Object arrayList3 = linkedHashMap3.get(vi4VarU3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(vi4VarU3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.c = a(linkedHashMap3);
        int i = 0;
        this.d = ((iw3) ((df1) this.i.b.a).a).b(new uf1(this, i));
        int i2 = 1;
        this.e = ((iw3) ((df1) this.i.b.a).a).b(new uf1(this, i2));
        this.f = ((iw3) ((df1) this.i.b.a).a).c(new uf1(this, 2));
        xf1 xf1Var4 = this.i;
        iw3 iw3Var = (iw3) ((df1) xf1Var4.b.a).a;
        vf1 vf1Var = new vf1(this, xf1Var4, i);
        iw3Var.getClass();
        this.g = new gw3(iw3Var, vf1Var);
        xf1 xf1Var5 = this.i;
        iw3 iw3Var2 = (iw3) ((df1) xf1Var5.b.a).a;
        vf1 vf1Var2 = new vf1(this, xf1Var5, i2);
        iw3Var2.getClass();
        this.h = new gw3(iw3Var2, vf1Var2);
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<s3> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(il0.j0(iterable, 10));
            for (s3 s3Var : iterable) {
                int iA = s3Var.a();
                int iQ = z40.q(iA) + iA;
                if (iQ > 4096) {
                    iQ = 4096;
                }
                z40 z40VarB = z40.B(byteArrayOutputStream, iQ);
                z40VarB.c0(iA);
                s3Var.f(z40VarB);
                z40VarB.O();
                arrayList.add(Unit.INSTANCE);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }
}
