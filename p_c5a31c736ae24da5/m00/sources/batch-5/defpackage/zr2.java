package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zr2 extends or0 {
    public or0[] q0 = new or0[4];
    public int r0 = 0;

    public final void R(int i, v28 v28Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            or0 or0Var = this.q0[i2];
            ArrayList arrayList2 = v28Var.a;
            if (!arrayList2.contains(or0Var)) {
                arrayList2.add(or0Var);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            ej2.k(this.q0[i3], i, arrayList, v28Var);
        }
    }

    public void S() {
    }
}
