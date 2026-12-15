package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iw1 extends rg7 {
    public rg7 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ vp2 d;
    public final /* synthetic */ li7 e;
    public final /* synthetic */ jw1 f;

    public iw1(jw1 jw1Var, boolean z, boolean z2, vp2 vp2Var, li7 li7Var) {
        this.f = jw1Var;
        this.b = z;
        this.c = z2;
        this.d = vp2Var;
        this.e = li7Var;
    }

    public final Object a(re3 re3Var) {
        if (this.b) {
            re3Var.x();
            return null;
        }
        rg7 rg7Var = this.a;
        if (rg7Var == null) {
            vp2 vp2Var = this.d;
            List list = vp2Var.e;
            sg7 sg7Var = this.f;
            if (!list.contains(sg7Var)) {
                sg7Var = vp2Var.d;
            }
            Iterator it = list.iterator();
            boolean z = false;
            while (true) {
                boolean zHasNext = it.hasNext();
                li7 li7Var = this.e;
                if (!zHasNext) {
                    c82.k(li7Var, "GSON cannot serialize ");
                    return null;
                }
                sg7 sg7Var2 = (sg7) it.next();
                if (z) {
                    rg7 rg7VarA = sg7Var2.a(vp2Var, li7Var);
                    if (rg7VarA != null) {
                        this.a = rg7VarA;
                        rg7Var = rg7VarA;
                        break;
                    }
                } else if (sg7Var2 == sg7Var) {
                    z = true;
                }
            }
        }
        return rg7Var.a(re3Var);
    }

    public final void b(df3 df3Var, Object obj) {
        if (this.c) {
            df3Var.w();
            return;
        }
        rg7 rg7Var = this.a;
        if (rg7Var == null) {
            vp2 vp2Var = this.d;
            List list = vp2Var.e;
            sg7 sg7Var = this.f;
            if (!list.contains(sg7Var)) {
                sg7Var = vp2Var.d;
            }
            Iterator it = list.iterator();
            boolean z = false;
            while (true) {
                boolean zHasNext = it.hasNext();
                li7 li7Var = this.e;
                if (!zHasNext) {
                    c82.k(li7Var, "GSON cannot serialize ");
                    return;
                }
                sg7 sg7Var2 = (sg7) it.next();
                if (z) {
                    rg7 rg7VarA = sg7Var2.a(vp2Var, li7Var);
                    if (rg7VarA != null) {
                        this.a = rg7VarA;
                        rg7Var = rg7VarA;
                        break;
                    }
                } else if (sg7Var2 == sg7Var) {
                    z = true;
                }
            }
        }
        rg7Var.b(df3Var, obj);
    }
}
