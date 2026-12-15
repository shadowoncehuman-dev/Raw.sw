package defpackage;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uf1 implements Function1 {
    public final /* synthetic */ int x;
    public final wf1 y;

    public /* synthetic */ uf1(wf1 wf1Var, int i) {
        this.x = i;
        this.y = wf1Var;
    }

    public final Object invoke(Object obj) {
        bf1 bf1Var;
        int i = this.x;
        Collection<if5> collectionW = dr1.x;
        wf1 wf1Var = this.y;
        switch (i) {
            case 0:
                vi4 vi4Var = (vi4) obj;
                vi4Var.getClass();
                LinkedHashMap linkedHashMap = wf1Var.a;
                pg3 pg3Var = af5.W;
                pg3Var.getClass();
                xf1 xf1Var = wf1Var.i;
                byte[] bArr = (byte[]) linkedHashMap.get(vi4Var);
                if (bArr != null) {
                    collectionW = ij6.W(ij6.S(new s4(pg3Var, new ByteArrayInputStream(bArr), xf1Var, 2)));
                }
                ArrayList arrayList = new ArrayList(collectionW.size());
                for (af5 af5Var : collectionW) {
                    ea4 ea4Var = (ea4) xf1Var.b.i;
                    af5Var.getClass();
                    ag1 ag1VarE = ea4Var.e(af5Var);
                    if (!xf1Var.r(ag1VarE)) {
                        ag1VarE = null;
                    }
                    if (ag1VarE != null) {
                        arrayList.add(ag1VarE);
                    }
                }
                xf1Var.j(vi4Var, arrayList);
                return vl8.c(arrayList);
            case 1:
                vi4 vi4Var2 = (vi4) obj;
                vi4Var2.getClass();
                LinkedHashMap linkedHashMap2 = wf1Var.b;
                pg3 pg3Var2 = if5.a0;
                pg3Var2.getClass();
                xf1 xf1Var2 = wf1Var.i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(vi4Var2);
                if (bArr2 != null) {
                    collectionW = ij6.W(ij6.S(new s4(pg3Var2, new ByteArrayInputStream(bArr2), xf1Var2, 2)));
                }
                ArrayList arrayList2 = new ArrayList(collectionW.size());
                for (if5 if5Var : collectionW) {
                    ea4 ea4Var2 = (ea4) xf1Var2.b.i;
                    if5Var.getClass();
                    arrayList2.add(ea4Var2.f(if5Var, false));
                }
                xf1Var2.k(vi4Var2, arrayList2);
                return vl8.c(arrayList2);
            default:
                vi4 vi4Var3 = (vi4) obj;
                vi4Var3.getClass();
                yh yhVar = wf1Var.i.b;
                byte[] bArr3 = (byte[]) wf1Var.c.get(vi4Var3);
                if (bArr3 == null) {
                    return null;
                }
                uf5 uf5Var = (uf5) uf5.N.a(new ByteArrayInputStream(bArr3), (q02) ((df1) yhVar.a).p);
                if (uf5Var == null) {
                    return null;
                }
                ea4 ea4Var3 = (ea4) yhVar.i;
                yh yhVar2 = ea4Var3.a;
                wi4 wi4Var = (wi4) yhVar2.b;
                ki7 ki7Var = (ki7) yhVar2.d;
                List<he5> list = uf5Var.H;
                list.getClass();
                ArrayList arrayList3 = new ArrayList(il0.j0(list, 10));
                for (he5 he5Var : list) {
                    ba5 ba5Var = ea4Var3.b;
                    he5Var.getClass();
                    arrayList3.add(ba5Var.A0(he5Var, wi4Var));
                }
                cd edVar = arrayList3.isEmpty() ? pr2.y : new ed(0, arrayList3);
                gg5 gg5Var = (gg5) ya2.d.c(uf5Var.A);
                switch (gg5Var == null ? -1 : og5.b[gg5Var.ordinal()]) {
                    case 1:
                        bf1Var = cf1.d;
                        bf1Var.getClass();
                        break;
                    case 2:
                        bf1Var = cf1.a;
                        bf1Var.getClass();
                        break;
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        bf1Var = cf1.b;
                        bf1Var.getClass();
                        break;
                    case 4:
                        bf1Var = cf1.c;
                        bf1Var.getClass();
                        break;
                    case 5:
                        bf1Var = cf1.e;
                        bf1Var.getClass();
                        break;
                    case 6:
                        bf1Var = cf1.f;
                        bf1Var.getClass();
                        break;
                    default:
                        bf1Var = cf1.a;
                        bf1Var.getClass();
                        break;
                }
                bg1 bg1Var = new bg1((iw3) ((df1) yhVar2.a).a, (f51) yhVar2.c, edVar, yh7.u(wi4Var, uf5Var.B), bf1Var, uf5Var, (wi4) yhVar2.b, ki7Var, (et7) yhVar2.e, (pf1) yhVar2.g);
                List list2 = uf5Var.C;
                list2.getClass();
                oc7 oc7Var = (oc7) yh.b(yhVar2, bg1Var, list2).h;
                bg1Var.m1(gl0.b1(((Map) oc7Var.h).values()), oc7Var.d(l70.O(uf5Var, ki7Var), false), oc7Var.d(l70.j(uf5Var, ki7Var), false));
                return bg1Var;
        }
    }
}
