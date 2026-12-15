package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yf7 implements hs0, qx {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final int c;
    public final ob2 d;
    public final ob2 e;
    public final ob2 f;

    public yf7(ux uxVar, wm6 wm6Var) {
        this.a = wm6Var.e;
        this.c = wm6Var.a;
        ob2 ob2VarK0 = wm6Var.b.k0();
        this.d = ob2VarK0;
        ob2 ob2VarK1 = wm6Var.c.k0();
        this.e = ob2VarK1;
        ob2 ob2VarK2 = wm6Var.d.k0();
        this.f = ob2VarK2;
        uxVar.e(ob2VarK0);
        uxVar.e(ob2VarK1);
        uxVar.e(ob2VarK2);
        ob2VarK0.a(this);
        ob2VarK1.a(this);
        ob2VarK2.a(this);
    }

    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((qx) arrayList.get(i)).a();
            i++;
        }
    }

    public final void c(qx qxVar) {
        this.b.add(qxVar);
    }

    public final void b(List list, List list2) {
    }
}
