package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ki7 {
    public final List a;

    public ki7(yf5 yf5Var) {
        yf5Var.getClass();
        List list = yf5Var.z;
        if ((yf5Var.y & 1) == 1) {
            int i = yf5Var.A;
            list.getClass();
            ArrayList arrayList = new ArrayList(il0.j0(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    hl0.c0();
                    throw null;
                }
                sf5 sf5VarG = (sf5) obj;
                if (i2 >= i) {
                    sf5VarG.getClass();
                    rf5 rf5VarR = sf5.r(sf5VarG);
                    rf5VarR.A |= 2;
                    rf5VarR.C = true;
                    sf5VarG = rf5VarR.g();
                    if (!sf5VarG.b()) {
                        throw new pl7();
                    }
                }
                arrayList.add(sf5VarG);
                i2 = i3;
            }
            list = arrayList;
        }
        list.getClass();
        this.a = list;
    }

    public boolean a(y58 y58Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            wq0 wq0Var = (wq0) obj;
            wq0Var.getClass();
            if (wq0Var.b(y58Var) && wq0Var.c(wq0Var.a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            fa2.m().a(h58.a, "Work " + y58Var.a + " constrained by " + gl0.H0(arrayList, null, null, null, g52.A, 31));
        }
        return arrayList.isEmpty();
    }

    public sf5 b(int i) {
        return (sf5) this.a.get(i);
    }

    public ki7(r57 r57Var) {
        r57Var.getClass();
        lz lzVar = new lz((lr0) r57Var.y, 0);
        lz lzVar2 = new lz((mz) r57Var.z);
        lz lzVar3 = new lz((lr0) r57Var.B, 4);
        lr0 lr0Var = (lr0) r57Var.A;
        this.a = hl0.T(new wq0[]{lzVar, lzVar2, lzVar3, new lz(lr0Var, 2), new lz(lr0Var, 3), new wm4(lr0Var), new qm4(lr0Var)});
    }
}
