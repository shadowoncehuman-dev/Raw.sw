package defpackage;

import android.content.res.Configuration;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bg2 implements ds0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kg2 b;

    public /* synthetic */ bg2(kg2 kg2Var, int i) {
        this.a = i;
        this.b = kg2Var;
    }

    @Override // defpackage.ds0
    public final void accept(Object obj) {
        int i = this.a;
        kg2 kg2Var = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Configuration configuration = (Configuration) obj;
                if (kg2Var.N()) {
                    kg2Var.i(false, configuration);
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (kg2Var.N() && num.intValue() == 80) {
                    kg2Var.m(false);
                    break;
                }
                break;
            case 2:
                rh4 rh4Var = (rh4) obj;
                if (kg2Var.N()) {
                    boolean z = rh4Var.a;
                    kg2Var.n(false);
                }
                break;
            default:
                x35 x35Var = (x35) obj;
                if (kg2Var.N()) {
                    kg2Var.s(x35Var.a, false);
                }
                break;
        }
    }
}
