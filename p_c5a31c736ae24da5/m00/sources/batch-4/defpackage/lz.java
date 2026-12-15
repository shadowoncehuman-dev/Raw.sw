package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lz extends wq0 {
    public final /* synthetic */ int b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz(lr0 lr0Var, int i) {
        super(lr0Var);
        this.b = i;
        lr0Var.getClass();
        switch (i) {
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                super(lr0Var);
                this.c = 7;
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                super(lr0Var);
                this.c = 7;
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                super(lr0Var);
                this.c = 9;
                break;
            default:
                this.c = 6;
                break;
        }
    }

    @Override // defpackage.wq0
    public final int a() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                break;
        }
        return this.c;
    }

    @Override // defpackage.wq0
    public final boolean b(y58 y58Var) {
        switch (this.b) {
            case 0:
                return y58Var.j.b;
            case 1:
                return y58Var.j.d;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return y58Var.j.a == 2;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                int i = y58Var.j.a;
                if (i != 3) {
                    return Build.VERSION.SDK_INT >= 30 && i == 6;
                }
                return true;
            default:
                return y58Var.j.e;
        }
    }

    @Override // defpackage.wq0
    public final boolean c(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                on4 on4Var = (on4) obj;
                on4Var.getClass();
                int i = Build.VERSION.SDK_INT;
                boolean z = on4Var.a;
                if (i >= 26) {
                    if (z && on4Var.b) {
                        return false;
                    }
                } else if (z) {
                    return false;
                }
                return true;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                on4 on4Var2 = (on4) obj;
                on4Var2.getClass();
                return !on4Var2.a || on4Var2.c;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz(mz mzVar) {
        super(mzVar);
        this.b = 1;
        mzVar.getClass();
        this.c = 5;
    }
}
