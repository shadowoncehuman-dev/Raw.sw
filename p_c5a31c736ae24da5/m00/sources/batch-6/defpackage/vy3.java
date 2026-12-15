package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vy3 implements Runnable {
    public final /* synthetic */ ry3 A;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ vy3(boolean z, int i, int i2, ry3 ry3Var) {
        this.x = z;
        this.y = i;
        this.z = i2;
        this.A = ry3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ry3 ry3Var = this.A;
        oz3 oz3Var = ry3Var.E;
        boolean z = this.x;
        if (z) {
            int i = this.y;
            int i2 = this.z;
            if (i > i2) {
                oz3Var.s(i2, i);
                if (ry3Var.getSpeed() > 0.0f) {
                    zz3 zz3Var = oz3Var.y;
                    zz3Var.A = -zz3Var.A;
                }
            } else {
                oz3Var.s(i, i2);
                if (ry3Var.getSpeed() < 0.0f) {
                    zz3 zz3Var2 = oz3Var.y;
                    zz3Var2.A = -zz3Var2.A;
                }
            }
        } else {
            zy3 composition = ry3Var.getComposition();
            Integer numValueOf = composition != null ? Integer.valueOf((int) composition.l) : null;
            zy3 composition2 = ry3Var.getComposition();
            Integer numValueOf2 = composition2 != null ? Integer.valueOf((int) composition2.m) : null;
            int minFrame = (int) ry3Var.getMinFrame();
            int maxFrame = (int) ry3Var.getMaxFrame();
            if (numValueOf != null && numValueOf2 != null && (minFrame != numValueOf.intValue() || maxFrame != numValueOf2.intValue())) {
                oz3Var.s(numValueOf.intValue(), numValueOf2.intValue());
            }
        }
        WeakHashMap weakHashMap = nw7.a;
        if (!ry3Var.isAttachedToWindow()) {
            ry3Var.addOnAttachStateChangeListener(new wy3(ry3Var, z));
        } else if (z) {
            ry3Var.e();
        } else {
            ry3Var.K.add(py3.C);
            oz3Var.o();
        }
    }
}
