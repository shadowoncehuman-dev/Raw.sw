package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jl3 {
    public static final s58 a = s58.n(new String[]{"k"});

    public static ArrayList a(se3 se3Var, zy3 zy3Var, float f, cs7 cs7Var, boolean z) {
        se3 se3Var2;
        zy3 zy3Var2;
        float f2;
        cs7 cs7Var2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (se3Var.p() == 6) {
            zy3Var.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        se3Var.l();
        while (se3Var.hasNext()) {
            if (se3Var.w(a) != 0) {
                se3Var.x();
            } else if (se3Var.p() == 1) {
                se3Var.t0();
                if (se3Var.p() == 7) {
                    se3 se3Var3 = se3Var;
                    zy3 zy3Var3 = zy3Var;
                    float f3 = f;
                    cs7 cs7Var3 = cs7Var;
                    boolean z3 = z;
                    gl3 gl3VarB = il3.b(se3Var3, zy3Var3, f3, cs7Var3, false, z3);
                    se3Var2 = se3Var3;
                    zy3Var2 = zy3Var3;
                    f2 = f3;
                    cs7Var2 = cs7Var3;
                    z2 = z3;
                    arrayList.add(gl3VarB);
                } else {
                    se3Var2 = se3Var;
                    zy3Var2 = zy3Var;
                    f2 = f;
                    cs7Var2 = cs7Var;
                    z2 = z;
                    while (se3Var2.hasNext()) {
                        arrayList.add(il3.b(se3Var2, zy3Var2, f2, cs7Var2, true, z2));
                    }
                }
                se3Var2.n0();
                se3Var = se3Var2;
                zy3Var = zy3Var2;
                f = f2;
                cs7Var = cs7Var2;
                z = z2;
            } else {
                se3 se3Var4 = se3Var;
                arrayList.add(il3.b(se3Var4, zy3Var, f, cs7Var, false, z));
                se3Var = se3Var4;
            }
        }
        se3Var.j();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            gl3 gl3Var = (gl3) arrayList.get(i2);
            i2++;
            gl3 gl3Var2 = (gl3) arrayList.get(i2);
            gl3Var.h = Float.valueOf(gl3Var2.g);
            if (gl3Var.c == null && (obj = gl3Var2.b) != null) {
                gl3Var.c = obj;
                if (gl3Var instanceof t15) {
                    ((t15) gl3Var).d();
                }
            }
        }
        gl3 gl3Var3 = (gl3) arrayList.get(i);
        if ((gl3Var3.b == null || gl3Var3.c == null) && arrayList.size() > 1) {
            arrayList.remove(gl3Var3);
        }
    }
}
