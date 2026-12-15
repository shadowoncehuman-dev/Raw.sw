package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a53 {
    public static final /* synthetic */ int a = 0;

    static {
        nf2 nf2Var = new nf2("kotlin.jvm.JvmInline");
        nf2Var.b();
        vi4 vi4VarF = nf2Var.a.f();
        nf2 nf2Var2 = nf2.c;
        oc8.E(vi4VarF).a.c();
        new nf2("kotlin.jvm.JvmName");
    }

    public static final boolean a(fb0 fb0Var) {
        qr7 qr7VarK0;
        fb0Var.getClass();
        if (!(fb0Var instanceof ud5)) {
            return false;
        }
        rd5 rd5VarJ1 = ((ud5) fb0Var).j1();
        rd5VarJ1.getClass();
        if (rd5VarJ1.U() != null) {
            return false;
        }
        f51 f51VarH = rd5VarJ1.h();
        if4 if4Var = f51VarH instanceof if4 ? (if4) f51VarH : null;
        if (if4Var == null || (qr7VarK0 = if4Var.k0()) == null) {
            return false;
        }
        vi4 name = rd5VarJ1.getName();
        name.getClass();
        return qr7VarK0.a(name);
    }

    public static final boolean b(f51 f51Var) {
        f51Var.getClass();
        return (f51Var instanceof if4) && (((if4) f51Var).k0() instanceof z43);
    }

    public static final boolean c(f51 f51Var) {
        f51Var.getClass();
        return (f51Var instanceof if4) && (((if4) f51Var).k0() instanceof jh4);
    }

    public static final boolean d(ds7 ds7Var) {
        if (ds7Var.U() != null) {
            return false;
        }
        f51 f51VarH = ds7Var.h();
        vi4 vi4Var = null;
        if4 if4Var = f51VarH instanceof if4 ? (if4) f51VarH : null;
        if (if4Var != null) {
            int i = af1.a;
            qr7 qr7VarK0 = if4Var.k0();
            z43 z43Var = qr7VarK0 instanceof z43 ? (z43) qr7VarK0 : null;
            if (z43Var != null) {
                vi4Var = z43Var.a;
            }
        }
        return t73.d(vi4Var, ds7Var.getName());
    }

    public static final boolean e(f51 f51Var) {
        f51Var.getClass();
        return b(f51Var) || c(f51Var);
    }

    public static final boolean f(vn3 vn3Var) {
        vn3Var.getClass();
        li0 li0VarA = vn3Var.L().a();
        return (li0VarA == null || !c(li0VarA) || oi7.e(vn3Var)) ? false : true;
    }

    public static final bq6 g(vn3 vn3Var) {
        vn3Var.getClass();
        li0 li0VarA = vn3Var.L().a();
        if4 if4Var = li0VarA instanceof if4 ? (if4) li0VarA : null;
        if (if4Var != null) {
            int i = af1.a;
            qr7 qr7VarK0 = if4Var.k0();
            z43 z43Var = qr7VarK0 instanceof z43 ? (z43) qr7VarK0 : null;
            if (z43Var != null) {
                return (bq6) z43Var.b;
            }
        }
        return null;
    }
}
