package defpackage;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cz implements View.OnFocusChangeListener {
    public View.OnFocusChangeListener a;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        View.OnFocusChangeListener onFocusChangeListener = this.a;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
        int iR = t73.r(view.getContext());
        if (iR != -1 && (view.getContext() instanceof z97)) {
            EventDispatcher eventDispatcherN = t73.n((z97) view.getContext());
            if (z) {
                eventDispatcherN.e(new r20(iR, view.getId(), 3));
            } else {
                eventDispatcherN.e(new r20(iR, view.getId(), 0));
            }
        }
    }
}
