package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x83 implements rf0 {
    public static final x83 b = new x83(0);
    public static final x83 c = new x83(1);
    public final /* synthetic */ int a;

    public /* synthetic */ x83(int i) {
        this.a = i;
    }

    public final boolean a(qa3 qa3Var) {
        bq6 bq6VarF;
        switch (this.a) {
            case 0:
                bs7 bs7Var = (bs7) qa3Var.K().get(1);
                ta4 ta4Var = qz5.d;
                bs7Var.getClass();
                int i = af1.a;
                nf4 nf4VarD = ye1.d(bs7Var);
                nf4VarD.getClass();
                ta4Var.getClass();
                if4 if4VarS = qx4.s(nf4VarD, uy6.R);
                if (if4VarS == null) {
                    bq6VarF = null;
                } else {
                    zg7.y.getClass();
                    zg7 zg7Var = zg7.z;
                    List parameters = if4VarS.o().getParameters();
                    parameters.getClass();
                    Object objR0 = gl0.R0(parameters);
                    objR0.getClass();
                    bq6VarF = l70.F(zg7Var, if4VarS, hl0.S(new xy6((ai7) objR0)));
                }
                if (bq6VarF == null) {
                    return false;
                }
                vn3 type = bs7Var.getType();
                type.getClass();
                return xn3.a.b(bq6VarF, oi7.h(type, false));
            default:
                List<bs7> listK = qa3Var.K();
                listK.getClass();
                if (!listK.isEmpty()) {
                    for (bs7 bs7Var2 : listK) {
                        bs7Var2.getClass();
                        if (af1.a(bs7Var2) || bs7Var2.H != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    public final String b(qa3 qa3Var) {
        switch (this.a) {
            case 0:
                break;
        }
        return pb6.E(this, qa3Var);
    }

    public final String getDescription() {
        switch (this.a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
