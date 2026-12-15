package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rt5 extends ps5 {
    public final qt5 N;
    public final w93 O;
    public final s93 P;
    public final fa2 Q;
    public boolean R;
    public int S;
    public int T;

    public rt5(Context context, qt5 qt5Var) {
        super(context);
        this.N = qt5Var;
        this.O = new w93(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.P = new s93(this);
        }
        if (ak4.c.enableKeyEvents()) {
            fa2 fa2Var = new fa2();
            fa2Var.x = -1;
            this.Q = fa2Var;
        }
    }

    private final Point getViewportOffset() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
            WeakHashMap weakHashMap = nw7.a;
            h48 h48VarA = gw7.a(this);
            if (h48VarA != null) {
                n53 n53VarH = h48VarA.a.h(129);
                n53VarH.getClass();
                iArr[0] = iArr[0] - n53VarH.a;
                iArr[1] = iArr[1] - n53VarH.b;
            }
        }
        return new Point(iArr[0], iArr[1]);
    }

    @Override // defpackage.ps5
    public final void a(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        s93 s93Var;
        qt5 qt5Var = this.N;
        ReactHostImpl reactHostImplA = qt5Var.a();
        if (reactHostImplA != null) {
            ReactInstance reactInstance = reactHostImplA.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = to4.z;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        ReactHostImpl reactHostImplA2 = qt5Var.a();
        this.O.d(motionEvent, eventDispatcher, reactHostImplA2 != null ? reactHostImplA2.c() : null);
        if (view == null || (s93Var = this.P) == null) {
            return;
        }
        s93Var.c(view, motionEvent, eventDispatcher);
    }

    @Override // defpackage.ps5
    public final void b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        ReactHostImpl reactHostImplA = this.N.a();
        if (reactHostImplA != null) {
            ReactInstance reactInstance = reactHostImplA.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = to4.z;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        w93 w93Var = this.O;
        w93Var.getClass();
        w93Var.d = false;
        s93 s93Var = this.P;
        if (s93Var != null) {
            s93Var.f = -1;
        }
    }

    @Override // defpackage.ps5
    public final void d(KeyEvent keyEvent) {
        EventDispatcher eventDispatcher;
        fa2 fa2Var = this.Q;
        if (fa2Var == null) {
            if (ak4.c.enableKeyEvents()) {
                g12.s("ReactSurfaceView", "Unable to dispatch key events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        qt5 qt5Var = this.N;
        ReactHostImpl reactHostImplA = qt5Var.a();
        if (reactHostImplA != null) {
            ReactInstance reactInstance = reactHostImplA.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = to4.z;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            g12.s("ReactSurfaceView", "Unable to dispatch key events to JS as the React instance has not been attached");
            return;
        }
        int surfaceId = qt5Var.a.getSurfaceId();
        if (fa2Var.x == -1) {
            return;
        }
        int action = keyEvent.getAction();
        if (action == 0) {
            eventDispatcher.e(new tk3(surfaceId, keyEvent, fa2Var.x));
        } else {
            if (action != 1) {
                return;
            }
            eventDispatcher.e(new cl3(surfaceId, keyEvent, fa2Var.x));
        }
    }

    @Override // defpackage.ps5
    public final void e(MotionEvent motionEvent, boolean z) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        s93 s93Var = this.P;
        if (s93Var == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                g12.s("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        ReactHostImpl reactHostImplA = this.N.a();
        if (reactHostImplA != null) {
            ReactInstance reactInstance = reactHostImplA.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = to4.z;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher != null) {
            s93Var.b(motionEvent, eventDispatcher, z);
        } else {
            g12.s("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
        }
    }

    @Override // defpackage.ps5
    public final void f(MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        qt5 qt5Var = this.N;
        ReactHostImpl reactHostImplA = qt5Var.a();
        if (reactHostImplA != null) {
            ReactInstance reactInstance = reactHostImplA.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = to4.z;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            g12.s("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
        } else {
            ReactHostImpl reactHostImplA2 = qt5Var.a();
            this.O.c(motionEvent, eventDispatcher, reactHostImplA2 != null ? reactHostImplA2.c() : null);
        }
    }

    @Override // defpackage.ps5
    public final void g(StackOverflowError stackOverflowError) {
        String string = Objects.toString(stackOverflowError.getMessage(), "");
        string.getClass();
        bz2 bz2Var = new bz2(string, stackOverflowError);
        bz2Var.x = this;
        ReactHostImpl reactHostImplA = this.N.a();
        if (reactHostImplA == null) {
            throw bz2Var;
        }
        reactHostImplA.g(bz2Var);
    }

    @Override // defpackage.ps5
    public ReactContext getCurrentReactContext() {
        ReactHostImpl reactHostImplA;
        qt5 qt5Var = this.N;
        if (qt5Var.a() == null || (reactHostImplA = qt5Var.a()) == null) {
            return null;
        }
        return reactHostImplA.c();
    }

    @Override // defpackage.ps5
    public String getJSModuleName() {
        return this.N.a.getModuleName();
    }

    public final qt5 getSurface$ReactAndroid() {
        return this.N;
    }

    @Override // defpackage.ps5
    public final boolean h() {
        qt5 qt5Var = this.N;
        if (qt5Var.a() == null) {
            return false;
        }
        ReactHostImpl reactHostImplA = qt5Var.a();
        return (reactHostImplA != null ? reactHostImplA.c() : null) != null;
    }

    @Override // defpackage.ps5
    public final boolean i() {
        ReactHostImpl reactHostImplA;
        qt5 qt5Var = this.N;
        return (qt5Var.a() == null || (reactHostImplA = qt5Var.a()) == null || reactHostImplA.j == null) ? false : true;
    }

    @Override // defpackage.ps5
    public final boolean k() {
        return this.N.a() != null;
    }

    @Override // defpackage.ps5, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (ak4.c.enableKeyEvents()) {
            fa2 fa2Var = this.Q;
            if (!z) {
                if (fa2Var != null) {
                    fa2Var.x = -1;
                }
            } else {
                View focusedChild = getFocusedChild();
                Integer numValueOf = focusedChild != null ? Integer.valueOf(focusedChild.getId()) : null;
                if (numValueOf == null || fa2Var == null) {
                    return;
                }
                fa2Var.x = numValueOf.intValue();
            }
        }
    }

    @Override // defpackage.ps5, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.R && z) {
            Point viewportOffset = getViewportOffset();
            this.N.b(this.S, this.T, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // defpackage.ps5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int size2;
        Trace.beginSection(xq7.V("ReactSurfaceView.onMeasure"));
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                iMax = Math.max(iMax, childAt.getPaddingRight() + childAt.getPaddingLeft() + childAt.getMeasuredWidth() + childAt.getLeft());
            }
            size = iMax;
        } else {
            size = View.MeasureSpec.getSize(i);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int iMax2 = 0;
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = getChildAt(i4);
                iMax2 = Math.max(iMax2, childAt2.getPaddingBottom() + childAt2.getPaddingTop() + childAt2.getMeasuredHeight() + childAt2.getTop());
            }
            size2 = iMax2;
        } else {
            size2 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, size2);
        this.R = true;
        this.S = i;
        this.T = i2;
        Point viewportOffset = getViewportOffset();
        this.N.b(i, i2, viewportOffset.x, viewportOffset.y);
        Trace.endSection();
    }

    @Override // defpackage.ps5, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        fa2 fa2Var;
        super.requestChildFocus(view, view2);
        if (ak4.c.enableKeyEvents()) {
            Integer numValueOf = view2 != null ? Integer.valueOf(view2.getId()) : null;
            if (numValueOf == null || (fa2Var = this.Q) == null) {
                return;
            }
            fa2Var.x = numValueOf.intValue();
        }
    }

    @Override // defpackage.ps5, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }
}
