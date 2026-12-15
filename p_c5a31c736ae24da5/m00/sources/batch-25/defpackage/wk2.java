package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wk2 extends wp6 {
    public wk2(f51 f51Var, wk2 wk2Var, int i, boolean z) {
        super(f51Var, wk2Var, pr2.y, xx4.g, i, dt6.l);
        ((vk2) this).K = true;
        ((vk2) this).S = z;
        ((vk2) this).T = false;
    }

    public final boolean E() {
        return false;
    }

    public final boolean isExternal() {
        return false;
    }

    public final boolean isInline() {
        return false;
    }

    public final vk2 l1(int i, cd cdVar, f51 f51Var, tk2 tk2Var, vi4 vi4Var, dt6 dt6Var) {
        f51Var.getClass();
        if (i == 0) {
            throw null;
        }
        cdVar.getClass();
        return new wk2(f51Var, (wk2) tk2Var, i, ((vk2) this).S);
    }

    public final vk2 m1(uk2 uk2Var) {
        vi4 vi4Var;
        Pair pair;
        wk2 wk2Var = (wk2) super.m1(uk2Var);
        if (wk2Var == null) {
            return null;
        }
        List listK = wk2Var.K();
        listK.getClass();
        if (listK.isEmpty()) {
            return wk2Var;
        }
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            vn3 type = ((bs7) it.next()).getType();
            type.getClass();
            if (to.g(type) != null) {
                List listK2 = wk2Var.K();
                listK2.getClass();
                ArrayList arrayList = new ArrayList(il0.j0(listK2, 10));
                Iterator it2 = listK2.iterator();
                while (it2.hasNext()) {
                    vn3 type2 = ((bs7) it2.next()).getType();
                    type2.getClass();
                    arrayList.add(to.g(type2));
                }
                int size = wk2Var.K().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List listK3 = wk2Var.K();
                    listK3.getClass();
                    ArrayList arrayListH1 = gl0.h1(arrayList, listK3);
                    if (arrayListH1.isEmpty()) {
                        return wk2Var;
                    }
                    Iterator it3 = arrayListH1.iterator();
                    do {
                        if (!it3.hasNext()) {
                            return wk2Var;
                        }
                        pair = (Pair) it3.next();
                    } while (t73.d((vi4) pair.x, ((bs7) pair.y).getName()));
                }
                List<bs7> listK4 = wk2Var.K();
                listK4.getClass();
                ArrayList arrayList2 = new ArrayList(il0.j0(listK4, 10));
                for (bs7 bs7Var : listK4) {
                    vi4 name = bs7Var.getName();
                    name.getClass();
                    int i = bs7Var.D;
                    int i2 = i - size;
                    if (i2 >= 0 && (vi4Var = (vi4) arrayList.get(i2)) != null) {
                        name = vi4Var;
                    }
                    arrayList2.add(bs7Var.j1(wk2Var, name, i));
                }
                uk2 uk2VarP1 = wk2Var.p1(ji7.b);
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        if (((vi4) it4.next()) == null) {
                        }
                    }
                    z = false;
                }
                uk2VarP1.S = Boolean.valueOf(z);
                uk2VarP1.D = arrayList2;
                uk2VarP1.B = wk2Var.v1();
                vk2 vk2VarM1 = super.m1(uk2VarP1);
                vk2VarM1.getClass();
                return vk2VarM1;
            }
        }
        return wk2Var;
    }
}
