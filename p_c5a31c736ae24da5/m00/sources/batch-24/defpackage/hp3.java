package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hp3 extends pz4 {
    public static final /* synthetic */ wj3[] K;
    public final wy5 E;
    public final fk6 F;
    public final gw3 G;
    public final ig3 H;
    public final bw3 I;
    public final cd J;

    static {
        vd5 vd5Var = new vd5(hp3.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        jz5 jz5Var = iz5.a;
        K = new wj3[]{jz5Var.f(vd5Var), dr0.d(hp3.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, jz5Var)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hp3(fk6 fk6Var, wy5 wy5Var) {
        fk6Var.getClass();
        ua3 ua3Var = (ua3) fk6Var.x;
        super(ua3Var.o, wy5Var.a);
        this.E = wy5Var;
        fk6 fk6VarD = ml6.d(fk6Var, this, null, 6);
        this.F = fk6VarD;
        ((pr2) ua3Var.d.c().c).getClass();
        td4 td4Var = td4.g;
        ua3 ua3Var2 = (ua3) fk6VarD.x;
        iw3 iw3Var = ua3Var2.a;
        gp3 gp3Var = new gp3(this, 0);
        iw3Var.getClass();
        this.G = new gw3(iw3Var, gp3Var);
        this.H = new ig3(fk6VarD, wy5Var, this);
        gp3 gp3Var2 = new gp3(this, 1);
        iw3Var.getClass();
        this.I = new bw3(iw3Var, gp3Var2);
        this.J = ua3Var2.v.y ? pr2.y : ve2.y(fk6VarD, wy5Var);
        iw3Var.a(new gp3(this, 2));
    }

    @Override // defpackage.oz4
    public final ja4 I() {
        return this.H;
    }

    @Override // defpackage.pz4, defpackage.i51, defpackage.h51
    public final dt6 e() {
        return new j18(21, this);
    }

    @Override // defpackage.jc
    public final cd getAnnotations() {
        return this.J;
    }

    @Override // defpackage.pz4, defpackage.g51
    public final String toString() {
        return "Lazy Java package fragment: " + this.C + " of module " + ((ua3) this.F.x).o;
    }
}
