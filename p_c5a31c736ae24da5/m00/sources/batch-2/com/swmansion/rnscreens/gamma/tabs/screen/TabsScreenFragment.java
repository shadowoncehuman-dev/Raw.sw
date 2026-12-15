package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenFragment;", "Luf2;", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsScreenFragment extends uf2 {
    public final v67 t0;
    public final int u0;

    public TabsScreenFragment(v67 v67Var) {
        v67Var.getClass();
        this.t0 = v67Var;
        this.u0 = vw7.a.a();
    }

    public final View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return this.t0;
    }

    public final void K() {
        x67 eventEmitter$react_native_screens_release = this.t0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new c77(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, 0));
        ((uf2) this).c0 = true;
    }

    public final void N() {
        x67 eventEmitter$react_native_screens_release = this.t0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new r20(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, 27));
        ((uf2) this).c0 = true;
    }

    public final void P() {
        x67 eventEmitter$react_native_screens_release = this.t0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new r20(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, 29));
        ((uf2) this).c0 = true;
    }

    public final void Q() {
        x67 eventEmitter$react_native_screens_release = this.t0.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new r20(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, 28));
        ((uf2) this).c0 = true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        ((uf2) this).c0 = true;
        v67 v67Var = this.t0;
        v67Var.getClass();
        w67 w67Var = (w67) v67Var.y.get();
        if (w67Var != null) {
            ((k67) w67Var).onConfigurationChanged(configuration);
        }
    }
}
