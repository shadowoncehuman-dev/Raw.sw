package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.facebook.imageutils.JfifUtil;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b38 extends ej2 {
    public final /* synthetic */ int j;
    public final /* synthetic */ d38 k;

    public /* synthetic */ b38(d38 d38Var, int i) {
        this.j = i;
        this.k = d38Var;
    }

    @Override // defpackage.dy7
    public final void c() {
        View view;
        int i = this.j;
        d38 d38Var = this.k;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (d38Var.s && (view = d38Var.k) != null) {
                    view.setTranslationY(0.0f);
                    d38Var.h.setTranslationY(0.0f);
                }
                d38Var.h.setVisibility(8);
                d38Var.h.setTransitioning(false);
                d38Var.w = null;
                d74 d74Var = d38Var.o;
                if (d74Var != null) {
                    d74Var.V(d38Var.n);
                    d38Var.n = null;
                    d38Var.o = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = d38Var.g;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = nw7.a;
                    actionBarOverlayLayout.requestApplyInsets();
                }
                break;
            default:
                d38Var.w = null;
                d38Var.h.requestLayout();
                break;
        }
    }
}
