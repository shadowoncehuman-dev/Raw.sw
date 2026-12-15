package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class om3 {
    public final ArrayList a;

    public om3(pm3 pm3Var) {
        this.a = new ArrayList(1);
    }

    public synchronized x36 a(Class cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            y36 y36Var = (y36) this.a.get(i);
            if (y36Var.a.isAssignableFrom(cls)) {
                return y36Var.b;
            }
        }
        return null;
    }

    public om3() {
        this.a = new ArrayList();
    }
}
