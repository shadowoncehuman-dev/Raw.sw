package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class o84 implements Runnable {
    public final /* synthetic */ l74 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ gw2 C;
    public final /* synthetic */ x84 x;
    public final /* synthetic */ r64 y;
    public final /* synthetic */ jk6 z;

    public /* synthetic */ o84(x84 x84Var, r64 r64Var, jk6 jk6Var, l74 l74Var, int i, gw2 gw2Var) {
        this.x = x84Var;
        this.y = r64Var;
        this.z = jk6Var;
        this.A = l74Var;
        this.B = i;
        this.C = gw2Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        jk6 jk6Var = this.z;
        String str = jk6Var.b;
        l74 l74Var = this.A;
        int i = this.B;
        x84 x84Var = this.x;
        r57 r57Var = x84Var.h;
        r64 r64Var = this.y;
        if (r57Var.J(r64Var)) {
            try {
                lm0 lm0VarD = lm0.d(jk6Var);
                Object obj = lm0VarD.g;
                int i2 = lm0VarD.b;
                if (!lm0VarD.b()) {
                    q40.I("MediaSessionStub", "Can't execute predefined custom command: " + str);
                    x84.O(l74Var, r64Var, i, new vk6(-6));
                    return;
                }
                jk6 jk6Var2 = lm0VarD.a;
                if (jk6Var2 != null) {
                    t78.s(jk6Var2.a == 40010);
                    x84Var.e(this.C, i, null, 40010, new n84(new r84(lm0VarD), 1));
                    return;
                }
                p75 p75Var = l74Var.t;
                if (i2 != 1) {
                    zBooleanValue = false;
                } else if (obj != null) {
                    zBooleanValue = ((Boolean) obj).booleanValue();
                } else if (p75Var.m()) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = true;
                }
                if (zBooleanValue) {
                    x84Var.L(r64Var, i);
                } else if (i2 == 31) {
                    obj.getClass();
                    x84Var.N(r64Var, i, 31, new n84(new m60(new c84((y54) obj, true, 0), 14, new g84(22)), 1));
                } else {
                    x84Var.N(r64Var, i, i2, x84.P(new r84(lm0VarD)));
                }
                r57Var.p(r64Var);
            } catch (RuntimeException e) {
                q40.J("MediaSessionStub", "Failed to convert predefined custom command: " + str, e);
                x84.O(l74Var, r64Var, i, new vk6(-3));
            }
        }
    }
}
