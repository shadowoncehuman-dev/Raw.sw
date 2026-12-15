package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t51 {
    public final Class a;
    public final List b;
    public final f46 c;
    public final c95 d;
    public final String e;

    public t51(Class cls, Class cls2, Class cls3, List list, f46 f46Var, c95 c95Var) {
        this.a = cls;
        this.b = list;
        this.c = f46Var;
        this.d = c95Var;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final p36 a(int i, int i2, q21 q21Var, hy4 hy4Var, d68 d68Var) {
        p36 p36VarA;
        oe7 oe7Var;
        int iP;
        x36 x36VarA;
        p36 p36Var;
        boolean z;
        boolean z2;
        Object d21Var;
        String str;
        c95 c95Var = this.d;
        List list = (List) c95Var.f();
        xq7.j(list, "Argument must not be null");
        try {
            p36 p36VarB = b(q21Var, i, i2, hy4Var, list);
            c95Var.c(list);
            s51 s51Var = (s51) d68Var.z;
            u21 u21Var = (u21) d68Var.y;
            r51 r51Var = s51Var.x;
            Class<?> cls = p36VarB.get().getClass();
            if (u21Var != u21.A) {
                oe7 oe7VarE = r51Var.e(cls);
                oe7Var = oe7VarE;
                p36VarA = oe7VarE.a(s51Var.E, p36VarB, s51Var.I, s51Var.J);
            } else {
                p36VarA = p36VarB;
                oe7Var = null;
            }
            if (!p36VarB.equals(p36VarA)) {
                p36VarB.recycle();
            }
            if (r51Var.c.a().d.a(p36VarA.a()) != null) {
                x36VarA = r51Var.c.a().d.a(p36VarA.a());
                if (x36VarA == null) {
                    throw new c06(p36VarA.a());
                }
                iP = x36VarA.p(s51Var.L);
            } else {
                iP = 3;
                x36VarA = null;
            }
            rk3 rk3Var = s51Var.U;
            ArrayList arrayListB = r51Var.b();
            int size = arrayListB.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    p36Var = null;
                    z = false;
                    break;
                }
                p36Var = null;
                if (((cf4) arrayListB.get(i3)).a.equals(rk3Var)) {
                    z = true;
                    break;
                }
                i3++;
            }
            switch (s51Var.K.a) {
                default:
                    if (((!z && u21Var == u21.z) || u21Var == u21.x) && iP == 2) {
                        z2 = true;
                        break;
                    }
                case 0:
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    z2 = false;
                    break;
            }
            if (z2) {
                if (x36VarA == null) {
                    throw new c06(p36VarA.get().getClass());
                }
                int iY = bv0.y(iP);
                if (iY == 0) {
                    d21Var = new d21(s51Var.U, s51Var.F);
                } else {
                    if (iY != 1) {
                        if (iP == 1) {
                            str = "SOURCE";
                        } else if (iP != 2) {
                            str = iP != 3 ? "null" : "NONE";
                        } else {
                            str = "TRANSFORMED";
                        }
                        p70.s("Unknown strategy: ".concat(str));
                        return p36Var;
                    }
                    d21Var = new s36(r51Var.c.a, s51Var.U, s51Var.F, s51Var.I, s51Var.J, oe7Var, cls, s51Var.L);
                }
                pw3 pw3Var = (pw3) pw3.B.f();
                pw3Var.A = false;
                pw3Var.z = true;
                pw3Var.y = p36VarA;
                n21 n21Var = s51Var.C;
                n21Var.x = d21Var;
                n21Var.y = x36VarA;
                n21Var.z = pw3Var;
                p36VarA = pw3Var;
            }
            return this.c.z(p36VarA, hy4Var);
        } catch (Throwable th) {
            c95Var.c(list);
            throw th;
        }
    }

    public final p36 b(q21 q21Var, int i, int i2, hy4 hy4Var, List list) throws yn2 {
        List list2 = this.b;
        int size = list2.size();
        p36 p36VarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            t36 t36Var = (t36) list2.get(i3);
            try {
                if (t36Var.a(q21Var.d(), hy4Var)) {
                    p36VarB = t36Var.b(q21Var.d(), i, i2, hy4Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + t36Var, e);
                }
                list.add(e);
            }
            if (p36VarB != null) {
                break;
            }
        }
        if (p36VarB != null) {
            return p36VarB;
        }
        throw new yn2(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
