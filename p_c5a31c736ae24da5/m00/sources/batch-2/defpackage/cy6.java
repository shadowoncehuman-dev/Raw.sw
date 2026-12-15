package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cy6 extends kx implements yv7 {
    @Override // defpackage.yv7
    public final void a() {
        ((EventDispatcher) ((kx) this).c).e(new ay6("topDidDisappear", t73.r((ReactContext) ((kx) this).b), ((kx) this).a, "onDidDisappear"));
    }

    @Override // defpackage.yv7
    public final void b() {
        ((EventDispatcher) ((kx) this).c).e(new ay6("topDidAppear", t73.r((ReactContext) ((kx) this).b), ((kx) this).a, "onDidAppear"));
    }

    @Override // defpackage.yv7
    public final void c() {
        ((EventDispatcher) ((kx) this).c).e(new ay6("topWillAppear", t73.r((ReactContext) ((kx) this).b), ((kx) this).a, "onWillAppear"));
    }

    @Override // defpackage.yv7
    public final void d() {
        ((EventDispatcher) ((kx) this).c).e(new ay6("topWillDisappear", t73.r((ReactContext) ((kx) this).b), ((kx) this).a, "onWillDisappear"));
    }
}
