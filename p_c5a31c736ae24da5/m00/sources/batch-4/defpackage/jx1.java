package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class jx1 implements mt3 {
    public final /* synthetic */ int x;
    public final /* synthetic */ v45 y;

    public /* synthetic */ jx1(v45 v45Var, int i) {
        this.x = i;
        this.y = v45Var;
    }

    public final void invoke(Object obj) {
        int i = this.x;
        v45 v45Var = this.y;
        o55 o55Var = (o55) obj;
        switch (i) {
            case 0:
                o55Var.A((zd7) v45Var.i.B);
                break;
            case 1:
                o55Var.g(v45Var.g);
                o55Var.n(v45Var.g);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                o55Var.J(v45Var.e, v45Var.l);
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                o55Var.u(v45Var.e);
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                o55Var.o(v45Var.m, v45Var.l);
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                o55Var.e(v45Var.n);
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                o55Var.Q(v45Var.m());
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                o55Var.L(v45Var.o);
                break;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                o55Var.B(v45Var.f);
                break;
            default:
                o55Var.c(v45Var.f);
                break;
        }
    }
}
