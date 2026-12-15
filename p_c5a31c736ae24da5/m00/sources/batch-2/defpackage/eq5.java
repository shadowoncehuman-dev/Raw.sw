package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eq5 extends uu5 implements m66 {
    public int A;
    public final w93 B;
    public final s93 C;
    public zz6 x;
    public EventDispatcher y;
    public int z;

    public eq5(z97 z97Var) {
        super(z97Var);
        this.B = new w93(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.C = new s93(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z97 getReactContext() {
        Context context = getContext();
        context.getClass();
        return (z97) context;
    }

    @Override // defpackage.m66
    public final void a(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher = this.y;
        if (eventDispatcher != null) {
            this.B.d(motionEvent, eventDispatcher, getReactContext());
            s93 s93Var = this.C;
            if (s93Var != null) {
                s93Var.c(view, motionEvent, eventDispatcher);
            }
        }
    }

    @Override // defpackage.m66
    public final void b(View view, MotionEvent motionEvent) {
        if (this.y != null) {
            w93 w93Var = this.B;
            w93Var.getClass();
            w93Var.d = false;
        }
        s93 s93Var = this.C;
        if (s93Var != null) {
            s93Var.f = -1;
        }
    }

    public final EventDispatcher getEventDispatcher$ReactAndroid() {
        return this.y;
    }

    public final zz6 getStateWrapper$ReactAndroid() {
        return this.x;
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        s93 s93Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.y;
        if (eventDispatcher != null && (s93Var = this.C) != null) {
            s93Var.b(motionEvent, eventDispatcher, false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(R.id.react_test_id);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        s93 s93Var;
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.y;
        if (eventDispatcher != null && (s93Var = this.C) != null) {
            s93Var.b(motionEvent, eventDispatcher, true);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.y;
        if (eventDispatcher != null) {
            this.B.c(motionEvent, eventDispatcher, getReactContext());
            s93 s93Var = this.C;
            if (s93Var != null) {
                s93Var.b(motionEvent, eventDispatcher, true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.z = i;
        this.A = i2;
        float fA = ak4.A(i);
        float fA2 = ak4.A(i2);
        zz6 zz6Var = this.x;
        if (zz6Var == null) {
            getReactContext().runOnNativeModulesQueueThread(new dq5(this, getReactContext()));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putDouble("screenWidth", fA);
        writableNativeMap.putDouble("screenHeight", fA2);
        zz6Var.updateState(writableNativeMap);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        EventDispatcher eventDispatcher = this.y;
        if (eventDispatcher != null) {
            this.B.c(motionEvent, eventDispatcher, getReactContext());
            s93 s93Var = this.C;
            if (s93Var != null) {
                s93Var.b(motionEvent, eventDispatcher, false);
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void setEventDispatcher$ReactAndroid(EventDispatcher eventDispatcher) {
        this.y = eventDispatcher;
    }

    public final void setStateWrapper$ReactAndroid(zz6 zz6Var) {
        this.x = zz6Var;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }
}
