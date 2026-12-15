package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m90 implements g90 {
    public final boolean a;
    public final String b;

    public m90(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean a(q96 q96Var) {
        int i;
        boolean z = this.a;
        String strO = this.b;
        if (z && strO == null) {
            strO = q96Var.o();
        }
        o96 o96Var = ((s96) q96Var).b;
        if (o96Var != null) {
            Iterator it = o96Var.a().iterator();
            i = 0;
            while (it.hasNext()) {
                q96 q96Var2 = (q96) ((s96) it.next());
                if (strO == null || q96Var2.o().equals(strO)) {
                    i++;
                }
            }
        } else {
            i = 1;
        }
        return i == 1;
    }

    public final String toString() {
        return this.a ? dr0.j("only-of-type <", this.b, ">") : "only-child";
    }
}
