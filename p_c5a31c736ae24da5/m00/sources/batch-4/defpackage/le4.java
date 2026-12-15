package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class le4 {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int c(int i) {
        return Math.max(0, Math.min(255, i));
    }

    public static int d(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void e(dm6 dm6Var, Path path) {
        Path path2;
        path.reset();
        PointF pointF = dm6Var.b;
        ArrayList arrayList = dm6Var.a;
        path.moveTo(pointF.x, pointF.y);
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = a;
        pointF2.set(f, f2);
        int i = 0;
        while (i < arrayList.size()) {
            jy0 jy0Var = (jy0) arrayList.get(i);
            PointF pointF3 = jy0Var.a;
            PointF pointF4 = jy0Var.b;
            PointF pointF5 = jy0Var.c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (dm6Var.c) {
            path3.close();
        }
    }

    public static float f(float f, float f2, float f3) {
        return dr0.a(f2, f, f3, f);
    }

    public static void g(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2, zk3 zk3Var) {
        if (xk3Var.a(i, zk3Var.getName())) {
            String name = zk3Var.getName();
            xk3 xk3Var3 = new xk3(xk3Var2);
            xk3Var3.a.add(name);
            xk3 xk3Var4 = new xk3(xk3Var3);
            xk3Var4.b = zk3Var;
            arrayList.add(xk3Var4);
        }
    }
}
