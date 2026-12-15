package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ug4 extends w50 {
    public final ArrayList A;
    public final ArrayList B;
    public final long z;

    public ug4(int i, long j) {
        super(i, 2);
        this.z = j;
        this.A = new ArrayList();
        this.B = new ArrayList();
    }

    public final String toString() {
        return w50.g(((w50) this).y) + " leaves: " + Arrays.toString(this.A.toArray()) + " containers: " + Arrays.toString(this.B.toArray());
    }

    public final ug4 x(int i) {
        ArrayList arrayList = this.B;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ug4 ug4Var = (ug4) arrayList.get(i2);
            if (((w50) ug4Var).y == i) {
                return ug4Var;
            }
        }
        return null;
    }

    public final vg4 y(int i) {
        ArrayList arrayList = this.A;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vg4 vg4Var = (vg4) arrayList.get(i2);
            if (((w50) vg4Var).y == i) {
                return vg4Var;
            }
        }
        return null;
    }
}
