package io.sentry.react.replay;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@iq5(name = "RNSentryReplayMask")
public class RNSentryReplayMaskManager extends ViewGroupManager<a> implements jx7 {
    private final fl5 delegate = new fl5(this);

    public a createViewInstance(z97 z97Var) {
        return new a(z97Var);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return "RNSentryReplayMask";
    }

    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }
}
