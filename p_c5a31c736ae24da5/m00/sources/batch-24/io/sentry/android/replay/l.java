package io.sentry.android.replay;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.e1;
import io.sentry.h4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class l implements h4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ yx5 y;

    public /* synthetic */ l(int i, yx5 yx5Var) {
        this.x = i;
        this.y = yx5Var;
    }

    @Override // io.sentry.h4
    public final void l(e1 e1Var) {
        int i = this.x;
        yx5 yx5Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                int i2 = ReplayIntegration.N;
                e1Var.getClass();
                String strO = e1Var.O();
                yx5Var.x = strO != null ? m17.H0(strO, '.') : null;
                break;
            default:
                e1Var.getClass();
                yx5Var.x = new ArrayList(e1Var.y());
                break;
        }
    }
}
