package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ko2 implements df4 {
    public final /* synthetic */ int a;
    public final yv4 b;

    public /* synthetic */ ko2(yv4 yv4Var, int i) {
        this.a = i;
        this.b = yv4Var;
    }

    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                ((io2) obj).getClass();
                break;
            default:
                break;
        }
        return true;
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        int i3 = this.a;
        yv4 yv4Var = this.b;
        switch (i3) {
            case 0:
                final io2 io2Var = (io2) obj;
                io2Var.getClass();
                hy4Var.getClass();
                xv4 xv4VarA = yv4Var.a();
                xv4VarA.c.add(new w63() { // from class: jo2
                    public final m46 a(vv5 vv5Var) {
                        m46 m46VarB = vv5Var.b(vv5Var.e);
                        k46 k46VarP = m46VarB.p();
                        o46 o46Var = m46VarB.D;
                        if (o46Var != null) {
                            k46VarP.g = new jc5(o46Var, new js(22, io2Var));
                            return k46VarP.a();
                        }
                        p70.s("Required value was null.");
                        return null;
                    }
                });
                yv4 yv4Var2 = new yv4(xv4VarA);
                go2 go2Var = io2Var.a;
                return new cf4(go2Var, new gw4(yv4Var2, go2Var));
            default:
                go2 go2Var2 = (go2) obj;
                return new cf4(go2Var2, new gw4(yv4Var, go2Var2));
        }
    }
}
