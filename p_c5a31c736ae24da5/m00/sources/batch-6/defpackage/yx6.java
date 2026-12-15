package defpackage;

import android.view.ViewGroup;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yx6 extends ViewGroup implements rg2, lg6, fs0 {
    public static final /* synthetic */ wj3[] J;
    public boolean A;
    public WeakReference B;
    public final xx6 C;
    public String D;
    public final wl6 E;
    public qw6 F;
    public WeakReference G;
    public cy6 H;
    public wa5 I;
    public final z97 x;
    public final d68 y;
    public final xx6 z;

    static {
        ji4 ji4Var = new ji4(yx6.class, "isPreventNativeDismissEnabled", "isPreventNativeDismissEnabled$react_native_screens_release()Z", 0);
        jz5 jz5Var = iz5.a;
        J = new wj3[]{jz5Var.d(ji4Var), pa3.e(yx6.class, "activityMode", "getActivityMode()Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreen$ActivityMode;", 0, jz5Var)};
    }

    public yx6(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
        this.y = new d68(8);
        this.z = new xx6(this, 0);
        this.B = new WeakReference(null);
        this.C = new xx6(this, 1);
        this.E = new wl6(true);
    }

    public final void a(jg6 jg6Var, ViewGroup viewGroup) {
        d68 d68Var = this.y;
        d68Var.getClass();
        d68Var.z = new WeakReference(viewGroup);
    }

    public final void b(es0 es0Var) {
        this.y.I(es0Var);
    }

    public final void c(es0 es0Var) {
        d68 d68Var = this.y;
        d68Var.getClass();
        d68Var.y = new WeakReference(es0Var);
    }

    public final wx6 getActivityMode() {
        wj3 wj3Var = J[1];
        xx6 xx6Var = this.C;
        xx6Var.getClass();
        wj3Var.getClass();
        return (wx6) ((bv4) xx6Var).a;
    }

    public uf2 getAssociatedFragment() {
        uf2 uf2VarB;
        try {
            uf2VarB = kg2.B(this);
        } catch (IllegalStateException unused) {
            uf2VarB = null;
        }
        if (uf2VarB == null) {
            return null;
        }
        if (uf2VarB instanceof StackScreenFragment) {
            return uf2VarB;
        }
        of7.g("[RNScreens] Unexpected fragment type: ".concat(uf2VarB.getClass().getSimpleName()));
        return null;
    }

    public final cy6 getEventEmitter$react_native_screens_release() {
        cy6 cy6Var = this.H;
        if (cy6Var != null) {
            return cy6Var;
        }
        t73.J("eventEmitter");
        throw null;
    }

    public final qw6 getHeaderConfig$react_native_screens_release() {
        return this.F;
    }

    public final wa5 getPreventNativeDismissChangeObserver$react_native_screens_release() {
        return this.I;
    }

    public final String getScreenKey() {
        return this.D;
    }

    public final WeakReference<ux6> getStackHost$react_native_screens_release() {
        return this.B;
    }

    public final zz6 getStateWrapper$react_native_screens_release() {
        return (zz6) this.E.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wl6.e(this.E, getResources().getDisplayMetrics().density, Integer.valueOf(i3 - i), Integer.valueOf(i4 - i2), null, null, 24);
    }

    public final void setActivityMode(wx6 wx6Var) {
        wx6Var.getClass();
        this.C.c(J[1], wx6Var);
    }

    public final void setEventEmitter$react_native_screens_release(cy6 cy6Var) {
        cy6Var.getClass();
        this.H = cy6Var;
    }

    public final void setNativelyDismissed$react_native_screens_release(boolean z) {
        if (z) {
            this.A = true;
        } else {
            p70.s("[RNScreens] Natively dismissed StackScreen must remain dismissed.");
        }
    }

    public final void setPreventNativeDismissChangeObserver$react_native_screens_release(wa5 wa5Var) {
        this.I = wa5Var;
    }

    public final void setPreventNativeDismissEnabled$react_native_screens_release(boolean z) {
        this.z.c(J[0], Boolean.valueOf(z));
    }

    public final void setScreenKey(String str) {
        if (this.D == null) {
            this.D = str;
        } else {
            p70.s("[RNScreens] StackScreen can't change its screenKey.");
        }
    }

    public final void setStackHost$react_native_screens_release(WeakReference<ux6> weakReference) {
        weakReference.getClass();
        this.B = weakReference;
    }

    public final void setStateWrapper$react_native_screens_release(zz6 zz6Var) {
        this.E.g = zz6Var;
    }
}
