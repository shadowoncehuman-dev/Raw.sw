package com.swmansion.reanimated.view;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class REASharedTransitionBoundaryManager extends ViewGroupManager<REASharedTransitionBoundaryView> {
    public REASharedTransitionBoundaryView createViewInstance(z97 z97Var) {
        return new REASharedTransitionBoundaryView(z97Var);
    }

    public String getName() {
        return "REASharedTransitionBoundary";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }
}
