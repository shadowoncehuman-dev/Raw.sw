package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m67 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, UIManagerListener {
    public static final /* synthetic */ wj3[] E = {iz5.a.d(new ji4(m67.class, "nativeContainerBackgroundColor", "getNativeContainerBackgroundColor()Ljava/lang/Integer;", 0))};
    public boolean A;
    public final k67 B;
    public n67 C;
    public final p30 D;
    public final z97 x;
    public final ArrayList y;
    public final zp0 z;

    public m67(z97 z97Var) {
        super(z97Var);
        this.x = z97Var;
        this.y = new ArrayList();
        sw4 sw4Var = new sw4(0, this, m67.class, "forceSubtreeMeasureAndLayoutPass", "forceSubtreeMeasureAndLayoutPass()V", 0, 3);
        zp0 zp0Var = new zp0();
        zp0Var.z = this;
        zp0Var.A = sw4Var;
        this.z = zp0Var;
        k67 k67Var = new k67(z97Var);
        k67Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.B = k67Var;
        this.D = new p30(6, this);
        addView(k67Var);
        t46 t46Var = k67Var.K;
        ArrayList arrayList = t46Var.a;
        if (t46Var.b || arrayList.contains(this)) {
            a66.m("[RNScreens] Failed to register TabsHost as navigation state observer");
            throw null;
        }
        arrayList.add(this);
        UIManager uIManagerT = t73.t(z97Var);
        if (uIManagerT != null) {
            uIManagerT.addUIManagerEventListener(this);
        } else {
            a66.m("[RNScreens] UIManager must not be null");
            throw null;
        }
    }

    public final void a() {
        zp0 zp0Var = this.z;
        if (zp0Var != null) {
            if (!this.A) {
                if (zp0Var.x) {
                    return;
                }
                zp0Var.x = true;
                ((m67) zp0Var.z).post(new h35(24, zp0Var));
                return;
            }
            if (zp0Var.y) {
                return;
            }
            zp0Var.y = true;
            jn5 jn5Var = jn5.f;
            if (jn5Var == null) {
                a66.m("ReactChoreographer needs to be initialized.");
            } else {
                jn5Var.b(in5.NATIVE_ANIMATED_MODULE, new ec(4, zp0Var));
            }
        }
    }

    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.B.f();
    }

    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // android.view.View
    public final void forceLayout() {
        super.forceLayout();
        a();
    }

    public final vl0 getColorScheme$react_native_screens_release() {
        return this.B.getColorScheme$react_native_screens_release();
    }

    public final n67 getEventEmitter$react_native_screens_release() {
        n67 n67Var = this.C;
        if (n67Var != null) {
            return n67Var;
        }
        t73.J("eventEmitter");
        throw null;
    }

    public final Integer getNativeContainerBackgroundColor() {
        wj3 wj3Var = E[0];
        p30 p30Var = this.D;
        p30Var.getClass();
        wj3Var.getClass();
        return (Integer) ((bv4) p30Var).a;
    }

    public final z97 getReactContext() {
        return this.x;
    }

    public final boolean getRejectStaleNavigationStateUpdates$react_native_screens_release() {
        return this.B.getRejectStaleNavigationStateUpdates$react_native_screens_release();
    }

    public final boolean getTabBarHidden() {
        return this.B.getTabBarHidden$react_native_screens_release();
    }

    public final boolean getTabBarRespectsIMEInsets() {
        return this.B.getTabBarRespectsIMEInsets$react_native_screens_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getId();
        getViewTreeObserver().addOnPreDrawListener(this);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.A = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.A = true;
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        a();
    }

    public final void setColorScheme$react_native_screens_release(vl0 vl0Var) {
        vl0Var.getClass();
        this.B.setColorScheme$react_native_screens_release(vl0Var);
    }

    public final void setEventEmitter$react_native_screens_release(n67 n67Var) {
        n67Var.getClass();
        this.C = n67Var;
    }

    public final void setNativeContainerBackgroundColor(Integer num) {
        this.D.c(E[0], num);
    }

    public final void setRejectStaleNavigationStateUpdates$react_native_screens_release(boolean z) {
        this.B.setRejectStaleNavigationStateUpdates$react_native_screens_release(z);
    }

    public final void setTabBarHidden(boolean z) {
        this.B.setTabBarHidden$react_native_screens_release(z);
    }

    public final void setTabBarRespectsIMEInsets(boolean z) {
        this.B.setTabBarRespectsIMEInsets$react_native_screens_release(z);
    }

    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
    }
}
