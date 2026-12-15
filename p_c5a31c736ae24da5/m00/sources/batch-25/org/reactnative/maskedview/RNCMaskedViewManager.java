package org.reactnative.maskedview;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RNCMaskedViewManager extends ViewGroupManager<hi5> {
    private static final String REACT_CLASS = "RNCMaskedView";

    public hi5 createViewInstance(z97 z97Var) {
        hi5 hi5Var = new hi5(z97Var);
        hi5Var.x = null;
        hi5Var.y = false;
        hi5Var.B = 2;
        hi5Var.z = new Paint(1);
        hi5Var.A = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        return hi5Var;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @ls5(name = "androidRenderingMode")
    public void setAndroidRenderingMode(hi5 hi5Var, String str) {
        if (str != null) {
            hi5Var.setRenderingMode(str);
        }
    }
}
