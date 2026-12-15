package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nf6 extends bv4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ of6 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public nf6(of6 of6Var, int i) {
        this.b = i;
        switch (i) {
            case 1:
                Boolean bool = Boolean.TRUE;
                this.c = of6Var;
                super(bool);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool2 = Boolean.TRUE;
                this.c = of6Var;
                super(bool2);
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Boolean bool3 = Boolean.TRUE;
                this.c = of6Var;
                super(bool3);
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                Boolean bool4 = Boolean.FALSE;
                this.c = of6Var;
                super(bool4);
                break;
            default:
                Boolean bool5 = Boolean.FALSE;
                this.c = of6Var;
                super(bool5);
                break;
        }
    }

    public final void a(wj3 wj3Var, Object obj, Object obj2) {
        int i = this.b;
        of6 of6Var = this.c;
        wj3Var.getClass();
        switch (i) {
            case 0:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && of6Var.c0) {
                    of6Var.getToolbar().requestApplyInsets();
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && of6Var.c0) {
                    of6Var.getToolbar().requestApplyInsets();
                    break;
                }
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && of6Var.c0) {
                    of6Var.getToolbar().requestApplyInsets();
                    break;
                }
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && of6Var.c0) {
                    of6Var.getToolbar().requestApplyInsets();
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue() != ((Boolean) obj2).booleanValue() && of6Var.c0) {
                    of6Var.getToolbar().requestApplyInsets();
                    break;
                }
                break;
        }
    }
}
