package com.swmansion.rnscreens.gamma.stack.screen;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.cy6;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenFragment;", "Luf2;", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackScreenFragment extends uf2 {
    public final yx6 t0;
    public final boolean u0;
    public va5 v0;
    public boolean w0;

    public StackScreenFragment(yx6 yx6Var, boolean z) {
        yx6Var.getClass();
        this.t0 = yx6Var;
        this.u0 = z;
    }

    public final void C(Bundle bundle) {
        super.C(bundle);
        this.v0 = new va5(this, this.t0);
        tw4 tw4VarA = U().a();
        va5 va5Var = this.v0;
        if (va5Var == null) {
            a66.m("[RNScreens] Attempt to require nullish OnBackPressedCallback");
            return;
        }
        tw4VarA.getClass();
        tw4VarA.b(va5Var);
        sf2 sf2VarN = n();
        Boolean bool = Boolean.TRUE;
        sf2VarN.m = bool;
        n().l = bool;
        n().g = new kr6(5);
        n().i = new kr6(3);
        n().h = new kr6(5);
        n().j = new kr6(3);
    }

    public final View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        return new ww6(V(), this.t0, this.u0);
    }

    public final void G() {
        ((uf2) this).c0 = true;
        yx6 yx6Var = this.t0;
        if (yx6Var.getActivityMode() == wx6.y) {
            yx6Var.setNativelyDismissed$react_native_screens_release(true);
        }
        cy6 eventEmitter$react_native_screens_release = yx6Var.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new by6(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, yx6Var.A));
        va5 va5Var = this.v0;
        if (va5Var == null) {
            a66.m("[RNScreens] Attempt to require nullish OnBackPressedCallback");
        } else {
            va5Var.f();
            this.v0 = null;
        }
    }

    public final void H() {
        View view = ((uf2) this).e0;
        if (!(view instanceof ww6)) {
            jf4.i(view, "[RNScreens] Unexpected fragment view type: ");
            return;
        }
        ww6 ww6Var = (ww6) view;
        ww6Var.E();
        ww6Var.D();
        ww6Var.requestLayout();
        FrameLayout frameLayout = ww6Var.j0;
        yx6 yx6Var = ww6Var.U;
        frameLayout.removeView(yx6Var);
        qw6 qw6Var = ww6Var.W;
        if (qw6Var != null) {
            qw6Var.setConfigurationObserver(null);
        }
        ww6Var.W = null;
        ww6Var.a0 = null;
        yx6Var.G = null;
        ((uf2) this).c0 = true;
    }

    public final void R(View view) {
        view.getClass();
        kh2 kh2Var = ((uf2) this).n0;
        if (kh2Var == null) {
            c82.i(this, " when getView() is null i.e., before onCreateView() or after onDestroyView()", "Can't access the Fragment View's LifecycleOwner for ");
            return;
        }
        yx6 yx6Var = this.t0;
        yx6Var.getClass();
        kh2Var.c();
        new lw5(kh2Var.A, yx6Var.getEventEmitter$react_native_screens_release());
    }
}
