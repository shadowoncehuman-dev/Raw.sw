package defpackage;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i11 extends mv {
    public final boolean A;

    public i11(int i, int i2, boolean z, qi2 qi2Var) {
        super(i, i2, qi2Var);
        this.A = z;
    }

    @Override // defpackage.mv
    public final l0 f() {
        boolean z = this.A;
        qi2 qi2Var = this.z;
        int i = this.x;
        int i2 = this.y;
        if (!z) {
            return new lv(4, i, i2, new t01(((rc1) ((or3) qi2Var.z)).i()), 2);
        }
        z zVarU = qi2Var.U();
        return zVarU.a == 1 ? new lv(3, i, i2, zVarU.e(0), 2) : new lv(4, i, i2, g11.a(zVarU), 2);
    }
}
