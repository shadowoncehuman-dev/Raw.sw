package defpackage;

import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class va5 extends mw4 implements br3, wa5 {
    public final yx6 A;
    public boolean B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va5(StackScreenFragment stackScreenFragment, yx6 yx6Var) {
        super(false);
        yx6Var.getClass();
        this.A = yx6Var;
        this.B = false;
        ((uf2) stackScreenFragment).m0.a(this);
    }

    public final void b() {
        yx6 yx6Var = this.A;
        Log.i("RNScreens", "PreventNativeDismissCallback called for screen " + yx6Var.getScreenKey());
        cy6 eventEmitter$react_native_screens_release = yx6Var.getEventEmitter$react_native_screens_release();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new ay6("topNativeDismissPrevented", t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, "onNativeDismissPrevented"));
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        int i = ua5.a[uq3Var.ordinal()];
        yx6 yx6Var = this.A;
        if (i == 1) {
            yx6Var.setPreventNativeDismissChangeObserver$react_native_screens_release(this);
            return;
        }
        if (i == 2) {
            h();
            return;
        }
        if (i == 3) {
            g(false);
        } else {
            if (i != 4) {
                return;
            }
            gr3Var.j().f(this);
            yx6Var.setPreventNativeDismissChangeObserver$react_native_screens_release(null);
        }
    }

    public final void h() {
        boolean z = false;
        if (this.B) {
            xx6 xx6Var = this.A.z;
            wj3 wj3Var = yx6.J[0];
            xx6Var.getClass();
            wj3Var.getClass();
            if (((Boolean) ((bv4) xx6Var).a).booleanValue()) {
                z = true;
            }
        }
        g(z);
    }
}
