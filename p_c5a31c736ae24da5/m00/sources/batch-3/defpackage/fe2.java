package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fe2 extends uu5 implements m66, UIManagerListener, ViewTreeObserver.OnPreDrawListener {
    public final s93 A;
    public boolean B;
    public final l82 x;
    public ee2 y;
    public final w93 z;

    public fe2(Context context, l82 l82Var) {
        super(context);
        this.x = l82Var;
        this.z = new w93(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.A = new s93(this);
        }
    }

    private final EventDispatcher getEventDispatcher() {
        z97 themedReactContext = getThemedReactContext();
        themedReactContext.getClass();
        return t73.n(themedReactContext);
    }

    private final z97 getThemedReactContext() {
        Context context = getContext();
        context.getClass();
        return (z97) context;
    }

    public final void a(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            this.z.d(motionEvent, eventDispatcher, getThemedReactContext());
            s93 s93Var = this.A;
            if (s93Var != null) {
                s93Var.c(view, motionEvent, eventDispatcher);
            }
        }
    }

    public final void b(View view, MotionEvent motionEvent) {
        if (getEventDispatcher() != null) {
            w93 w93Var = this.z;
            w93Var.getClass();
            w93Var.d = false;
        }
        s93 s93Var = this.A;
        if (s93Var != null) {
            s93Var.f = -1;
        }
    }

    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
        this.B = false;
    }

    public final void didMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    public final ee2 getContentSizeChangeDelegate$react_native_screens_release() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        z97 themedReactContext = getThemedReactContext();
        themedReactContext.getClass();
        UIManager uIManagerT = t73.t(themedReactContext);
        if (uIManagerT != null) {
            uIManagerT.addUIManagerEventListener(this);
        } else {
            a66.m("[RNScreens] UIManager must not be null");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
        z97 themedReactContext = getThemedReactContext();
        themedReactContext.getClass();
        UIManager uIManagerT = t73.t(themedReactContext);
        if (uIManagerT != null) {
            uIManagerT.removeUIManagerEventListener(this);
        } else {
            a66.m("[RNScreens] UIManager must not be null");
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        s93 s93Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null && (s93Var = this.A) != null) {
            s93Var.b(motionEvent, eventDispatcher, false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        s93 s93Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null && (s93Var = this.A) != null) {
            s93Var.b(motionEvent, eventDispatcher, true);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            this.z.c(motionEvent, eventDispatcher, getThemedReactContext());
            s93 s93Var = this.A;
            if (s93Var != null) {
                s93Var.b(motionEvent, eventDispatcher, true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        return !this.B;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.B = true;
        this.x.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = getEventDispatcher();
        if (eventDispatcher != null) {
            this.z.c(motionEvent, eventDispatcher, getThemedReactContext());
            s93 s93Var = this.A;
            if (s93Var != null) {
                s93Var.b(motionEvent, eventDispatcher, false);
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        view.getClass();
        super.onViewAdded(view);
        ge2 ge2Var = view instanceof ge2 ? (ge2) view : null;
        if (ge2Var != null) {
            ge2Var.setContentSizeChangeDelegate(this.y);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        view.getClass();
        super.onViewRemoved(view);
        ge2 ge2Var = view instanceof ge2 ? (ge2) view : null;
        if (ge2Var != null) {
            ge2Var.setContentSizeChangeDelegate(null);
        }
    }

    public final void setContentSizeChangeDelegate$react_native_screens_release(ee2 ee2Var) {
        this.y = ee2Var;
    }

    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
    }

    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }
}
