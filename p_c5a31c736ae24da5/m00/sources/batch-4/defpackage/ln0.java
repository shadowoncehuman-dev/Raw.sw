package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ln0 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ xf2 y;

    public /* synthetic */ ln0(xf2 xf2Var, int i) {
        this.x = i;
        this.y = xf2Var;
    }

    public final Object invoke() {
        int i = this.x;
        final xf2 xf2Var = this.y;
        switch (i) {
            case 0:
                xf2Var.reportFullyDrawn();
                return Unit.INSTANCE;
            case 1:
                return new oj2(((un0) xf2Var).C, new ln0(xf2Var, 0));
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new gd6(xf2Var.getApplication(), xf2Var, xf2Var.getIntent() != null ? xf2Var.getIntent().getExtras() : null);
            default:
                final int i2 = 1;
                tw4 tw4Var = new tw4(new Runnable() { // from class: mn0
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        xf2 xf2Var2 = xf2Var;
                        switch (i3) {
                            case 0:
                                xf2Var2.invalidateOptionsMenu();
                                break;
                            default:
                                un0.i(xf2Var2);
                                break;
                        }
                    }
                });
                if (Build.VERSION.SDK_INT >= 33) {
                    if (t73.d(Looper.myLooper(), Looper.getMainLooper())) {
                        ((tn0) xf2Var).x.a(new rh(tw4Var, 1, xf2Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new e(xf2Var, 11, tw4Var));
                    }
                }
                return tw4Var;
        }
    }
}
