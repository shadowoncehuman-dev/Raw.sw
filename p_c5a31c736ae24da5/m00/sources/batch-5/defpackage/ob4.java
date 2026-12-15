package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ob4 extends FrameLayout implements xk0 {
    public final CollapsibleActionView x;

    /* JADX WARN: Multi-variable type inference failed */
    public ob4(View view) {
        super(view.getContext());
        this.x = (CollapsibleActionView) view;
        addView(view);
    }

    public final void onActionViewCollapsed() {
        this.x.onActionViewCollapsed();
    }

    public final void onActionViewExpanded() {
        this.x.onActionViewExpanded();
    }
}
