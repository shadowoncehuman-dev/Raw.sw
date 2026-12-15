package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ho2 extends go2 {
    public final String i;
    public final String j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho2(String str, hr2 hr2Var, String str2, String str3) {
        super(str, hr2Var);
        str2.getClass();
        this.i = str2;
        this.j = str3;
    }

    @Override // defpackage.go2
    public final String c() {
        return this.i;
    }

    @Override // defpackage.go2
    public final boolean equals(Object obj) {
        boolean z = obj instanceof ho2;
        hr2 hr2Var = this.b;
        if (z) {
            String strC = super.c();
            strC.getClass();
            ho2 ho2Var = (ho2) obj;
            String strC2 = super.c();
            strC2.getClass();
            return strC.equals(strC2) && hr2Var.a().equals(ho2Var.b.a());
        }
        if (!(obj instanceof go2)) {
            return false;
        }
        String strC3 = super.c();
        strC3.getClass();
        go2 go2Var = (go2) obj;
        return strC3.equals(go2Var.c()) && hr2Var.a().equals(go2Var.b.a());
    }

    @Override // defpackage.go2
    public final int hashCode() {
        if (this.k == 0) {
            String strC = super.c();
            strC.getClass();
            int iHashCode = strC.hashCode();
            this.k = iHashCode;
            this.k = this.b.a().hashCode() + (iHashCode * 31);
        }
        return this.k;
    }
}
