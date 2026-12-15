package io.sentry.react;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k implements mu1 {
    public final EventDispatcher a;
    public final /* synthetic */ uf2 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ l d;

    public k(l lVar, EventDispatcher eventDispatcher, uf2 uf2Var, View view) {
        this.d = lVar;
        this.b = uf2Var;
        this.c = view;
        this.a = eventDispatcher;
    }

    public final void onEventDispatch(ku1 ku1Var) {
        if ("topAppear".equals(ku1Var.getEventName())) {
            this.a.a(this);
            l lVar = this.d;
            lVar.d.remove(this.b);
            io.sentry.android.core.internal.util.k.b(this.c, lVar.b, lVar.a);
        }
    }
}
