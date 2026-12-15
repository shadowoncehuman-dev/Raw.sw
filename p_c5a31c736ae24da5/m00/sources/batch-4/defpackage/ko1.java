package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ko1 extends pb6 {
    public final /* synthetic */ int l;

    public /* synthetic */ ko1(int i) {
        this.l = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb6
    public final float B(ym6 ym6Var) {
        switch (this.l) {
            case 0:
                return ((View) ym6Var).getAlpha();
            case 1:
                return ((View) ym6Var).getScaleX();
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return ((View) ym6Var).getScaleY();
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ((View) ym6Var).getRotation();
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return ((View) ym6Var).getRotationX();
            default:
                return ((View) ym6Var).getRotationY();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pb6
    public final void R(ym6 ym6Var, float f) {
        switch (this.l) {
            case 0:
                ((View) ym6Var).setAlpha(f);
                break;
            case 1:
                ((View) ym6Var).setScaleX(f);
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                ((View) ym6Var).setScaleY(f);
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                ((View) ym6Var).setRotation(f);
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ((View) ym6Var).setRotationX(f);
                break;
            default:
                ((View) ym6Var).setRotationY(f);
                break;
        }
    }
}
