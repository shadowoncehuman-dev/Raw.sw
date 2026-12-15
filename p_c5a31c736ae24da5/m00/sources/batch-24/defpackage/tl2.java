package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class tl2 extends ql2 implements rc4 {
    public o32 y = o32.c;
    public boolean z;

    public final void f(ul2 ul2Var) {
        qr6 qr6Var;
        if (!this.z) {
            this.y = this.y.b();
            this.z = true;
        }
        o32 o32Var = this.y;
        o32 o32Var2 = ul2Var.x;
        o32Var.getClass();
        int i = 0;
        while (true) {
            int size = o32Var2.a.y.size();
            qr6Var = o32Var2.a;
            if (i >= size) {
                break;
            }
            o32Var.g((Map.Entry) qr6Var.y.get(i));
            i++;
        }
        Iterator it = qr6Var.c().iterator();
        while (it.hasNext()) {
            o32Var.g((Map.Entry) it.next());
        }
    }
}
