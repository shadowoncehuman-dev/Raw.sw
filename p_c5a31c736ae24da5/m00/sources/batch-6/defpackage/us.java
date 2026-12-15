package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class us extends f66 {
    public final /* synthetic */ dc6 d;

    public us(t58 t58Var, dc6 dc6Var) {
        this.d = dc6Var;
    }

    public final void w(int i, CharSequence charSequence) {
        String strG;
        charSequence.getClass();
        switch (i) {
            case 1:
                strG = "Hardware unavailable";
                break;
            case 2:
                strG = "Unable to process";
                break;
            case 3:
                strG = "Timeout";
                break;
            case 4:
                strG = "No space";
                break;
            case 5:
            case 6:
            default:
                strG = bv0.g("Unknown error (code: ", i, ")");
                break;
            case 7:
                strG = "Lockout";
                break;
            case 8:
                strG = "Vendor error";
                break;
            case 9:
                strG = "Lockout permanent";
                break;
            case 10:
            case 13:
                strG = "User canceled the authentication";
                break;
            case 11:
                strG = "No biometrics enrolled";
                break;
            case 12:
                strG = "Hardware not present";
                break;
            case 14:
                strG = "No device credential";
                break;
        }
        this.d.resumeWith(new z46(new rs(strG + ". " + ((Object) charSequence), 0)));
    }

    public final void x(t00 t00Var) {
        t00Var.getClass();
        this.d.resumeWith(t00Var);
    }
}
