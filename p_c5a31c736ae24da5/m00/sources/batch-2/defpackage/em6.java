package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class em6 implements cs7 {
    public static final em6 x = new em6();
    public static final s58 y = s58.n(new String[]{"c", "v", "i", "o"});

    @Override // defpackage.cs7
    public final Object A0(se3 se3Var, float f) {
        if (se3Var.p() == 1) {
            se3Var.t0();
        }
        se3Var.l();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zI = false;
        while (se3Var.hasNext()) {
            int iW = se3Var.w(y);
            if (iW == 0) {
                zI = se3Var.i();
            } else if (iW == 1) {
                arrayListC = bf3.c(se3Var, f);
            } else if (iW == 2) {
                arrayListC2 = bf3.c(se3Var, f);
            } else if (iW != 3) {
                se3Var.B();
                se3Var.x();
            } else {
                arrayListC3 = bf3.c(se3Var, f);
            }
        }
        se3Var.j();
        if (se3Var.p() == 2) {
            se3Var.n0();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            p70.s("Shape data was missing information.");
            return null;
        }
        if (arrayListC.isEmpty()) {
            return new dm6(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i = 1; i < size; i++) {
            PointF pointF2 = (PointF) arrayListC.get(i);
            int i2 = i - 1;
            arrayList.add(new jy0(le4.a((PointF) arrayListC.get(i2), (PointF) arrayListC3.get(i2)), le4.a(pointF2, (PointF) arrayListC2.get(i)), pointF2));
        }
        if (zI) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i3 = size - 1;
            arrayList.add(new jy0(le4.a((PointF) arrayListC.get(i3), (PointF) arrayListC3.get(i3)), le4.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new dm6(pointF, zI, arrayList);
    }
}
