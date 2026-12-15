package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class eb {
    public static final s58 a = s58.n(new String[]{"a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa", "rx", "ry"});
    public static final s58 b = s58.n(new String[]{"k"});

    public static void a(ya yaVar, zy3 zy3Var) {
        Float fValueOf = Float.valueOf(0.0f);
        List list = (List) ((ko8) yaVar).y;
        if (list.isEmpty()) {
            list.add(new gl3(zy3Var, fValueOf, fValueOf, null, 0.0f, Float.valueOf(zy3Var.m)));
        } else if (((gl3) list.get(0)).b == null) {
            list.set(0, new gl3(zy3Var, fValueOf, fValueOf, null, 0.0f, Float.valueOf(zy3Var.m)));
        }
    }

    public static boolean b(ya yaVar) {
        if (yaVar != null) {
            return yaVar.t0() && ((Float) ((gl3) ((List) ((ko8) yaVar).y).get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0121 */
    public static db c(af3 af3Var, zy3 zy3Var) {
        xa xaVar;
        boolean z = af3Var.p() == 3;
        if (z) {
            af3Var.l();
        }
        za zaVarA = null;
        fb fbVarB = null;
        ya yaVarW = null;
        xa xaVar2 = null;
        ya yaVarW2 = null;
        ya yaVarW3 = null;
        ya yaVarW4 = null;
        ya yaVarW5 = null;
        ya yaVarW6 = null;
        xa xaVarY = null;
        ya yaVarW7 = null;
        ya yaVarW8 = null;
        while (af3Var.hasNext()) {
            switch (af3Var.w(a)) {
                case 0:
                    af3Var.l();
                    while (af3Var.hasNext()) {
                        if (af3Var.w(b) != 0) {
                            af3Var.B();
                            af3Var.x();
                        } else {
                            zaVarA = ab.a(af3Var, zy3Var);
                        }
                    }
                    af3Var.j();
                    break;
                case 1:
                    fbVarB = ab.b(af3Var, zy3Var);
                    break;
                case 2:
                    xaVar2 = new xa(4, jl3.a(af3Var, zy3Var, 1.0f, o71.K, false));
                    break;
                case 3:
                    yaVarW6 = ek8.w(af3Var, zy3Var, false);
                    a(yaVarW6, zy3Var);
                    break;
                case 4:
                    yaVarW = ek8.w(af3Var, zy3Var, false);
                    a(yaVarW, zy3Var);
                    break;
                case 5:
                    xaVarY = ek8.y(af3Var, zy3Var);
                    break;
                case 6:
                    yaVarW7 = ek8.w(af3Var, zy3Var, false);
                    break;
                case 7:
                    yaVarW8 = ek8.w(af3Var, zy3Var, false);
                    break;
                case 8:
                    yaVarW2 = ek8.w(af3Var, zy3Var, false);
                    break;
                case 9:
                    yaVarW3 = ek8.w(af3Var, zy3Var, false);
                    break;
                case 10:
                    yaVarW4 = ek8.w(af3Var, zy3Var, false);
                    a(yaVarW4, zy3Var);
                    break;
                case 11:
                    yaVarW5 = ek8.w(af3Var, zy3Var, false);
                    a(yaVarW5, zy3Var);
                    break;
                default:
                    af3Var.B();
                    af3Var.x();
                    break;
            }
        }
        if (z) {
            af3Var.j();
        }
        if (zaVarA == null || (zaVarA.t0() && ((PointF) ((gl3) zaVarA.x.get(0)).b).equals(0.0f, 0.0f))) {
            zaVarA = null;
        }
        fb fbVar = (fbVarB == null || (!(fbVarB instanceof bb) && fbVarB.t0() && ((PointF) ((gl3) fbVarB.r0().get(0)).b).equals(0.0f, 0.0f))) ? null : fbVarB;
        ya yaVar = b(yaVarW) ? null : yaVarW;
        if (xaVar2 == null) {
            xaVar = null;
        } else {
            if (xaVar2.t0()) {
                ld6 ld6Var = (ld6) ((gl3) ((List) ((ko8) xaVar2).y).get(0)).b;
                if (ld6Var.a == 1.0f && ld6Var.b == 1.0f) {
                    xaVar = null;
                }
            }
            xaVar = xaVar2;
        }
        return new db(zaVarA, fbVar, xaVar, yaVar, xaVarY, yaVarW7, yaVarW8, (yaVarW2 == null || (yaVarW2.t0() && ((Float) ((gl3) ((List) ((ko8) yaVarW2).y).get(0)).b).floatValue() == 0.0f)) ? null : yaVarW2, (yaVarW3 == null || (yaVarW3.t0() && ((Float) ((gl3) ((List) ((ko8) yaVarW3).y).get(0)).b).floatValue() == 0.0f)) ? null : yaVarW3, b(yaVarW4) ? null : yaVarW4, b(yaVarW5) ? null : yaVarW5, b(yaVarW6) ? null : yaVarW6);
    }
}
