package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class n84 implements v84 {
    public final /* synthetic */ int x;
    public final /* synthetic */ v84 y;

    public /* synthetic */ n84(v84 v84Var, int i) {
        this.x = i;
        this.y = v84Var;
    }

    public final Object m(l74 l74Var, r64 r64Var, int i) {
        int i2 = this.x;
        v84 v84Var = this.y;
        switch (i2) {
            case 0:
                if (l74Var != null) {
                    throw new ClassCastException();
                }
                x84.I(null, r64Var, i, v84Var, new nx1(i, 2, r64Var));
                throw null;
            default:
                return x84.I(l74Var, r64Var, i, v84Var, new w51(l74Var, i, r64Var));
        }
    }
}
