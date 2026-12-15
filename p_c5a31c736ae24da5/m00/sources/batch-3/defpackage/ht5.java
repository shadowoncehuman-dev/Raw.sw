package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.ScrollEndedListeners;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ht5 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static int c = 250;
    public static boolean d;

    public static final void a(FrameLayout frameLayout) {
        Iterator it = b.iterator();
        it.getClass();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                q80.b();
                return;
            }
        }
    }

    public static final void b(FrameLayout frameLayout) {
        Iterator it = a.iterator();
        it.getClass();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                q80.b();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(ViewGroup viewGroup, eg6 eg6Var, float f, float f2, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        eg6 eg6Var2 = eg6.A;
        if (!z && eg6Var == eg6Var2) {
            at5 at5Var = (at5) viewGroup;
            if (at5Var.getScrollEventThrottle() >= Math.max(17L, jCurrentTimeMillis - at5Var.getLastScrollDispatchTime())) {
                return;
            }
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        Iterator it = gl0.b1(a).iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                q80.b();
                return;
            }
        }
        Context context = viewGroup.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int iR = t73.r(reactContext);
        EventDispatcher eventDispatcherN = t73.n(reactContext);
        d95 d95Var = dg6.k;
        eventDispatcherN.e(vl8.F(iR, viewGroup.getId(), eg6Var, viewGroup.getScrollX(), viewGroup.getScrollY(), f, f2, childAt.getWidth(), childAt.getHeight(), viewGroup.getWidth(), viewGroup.getHeight()));
        if (eg6Var == eg6Var2) {
            ((at5) viewGroup).setLastScrollDispatchTime(jCurrentTimeMillis);
        }
    }

    public static final void d(FrameLayout frameLayout, int i, int i2) {
        c(frameLayout, eg6.B, i, i2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View e(FrameLayout frameLayout, View view, int i) {
        FabricUIManager fabricUIManager;
        Integer numFindNextFocusableElement;
        Context context = frameLayout.getContext();
        context.getClass();
        UIManager uIManagerT = t73.t((ReactContext) context);
        if (uIManagerT == null || (numFindNextFocusableElement = (fabricUIManager = (FabricUIManager) uIManagerT).findNextFocusableElement(frameLayout.getId(), view.getId(), i)) == null) {
            return null;
        }
        int iIntValue = numFindNextFocusableElement.intValue();
        int[] relativeAncestorList = fabricUIManager.getRelativeAncestorList(frameLayout.getChildAt(0).getId(), iIntValue);
        if (relativeAncestorList == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(relativeAncestorList.length));
        for (int i2 : relativeAncestorList) {
            linkedHashSet.add(Integer.valueOf(i2));
        }
        linkedHashSet.add(numFindNextFocusableElement);
        ((ln5) frameLayout).updateClippingRect(linkedHashSet);
        return frameLayout.findViewById(iIntValue);
    }

    public static final int f(Context context) {
        if (!d) {
            d = true;
            try {
                et5 et5Var = new et5(context);
                et5Var.a = 250;
                et5Var.startScroll(0, 0, 0, 0);
                c = et5Var.a;
            } catch (Throwable unused) {
            }
        }
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int g(FrameLayout frameLayout, int i, int i2, int i3) {
        ft5 reactScrollViewScrollState = ((bt5) frameLayout).getReactScrollViewScrollState();
        return (!reactScrollViewScrollState.f || (reactScrollViewScrollState.e && ((i2 - i) * (i3 != 0 ? i3 / Math.abs(i3) : 0) > 0))) ? i2 : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(FrameLayout frameLayout, zz6 zz6Var) {
        ReadableNativeMap stateData;
        bt5 bt5Var = (bt5) frameLayout;
        if (bt5Var.getReactScrollViewScrollState().h || (stateData = zz6Var.getStateData()) == null) {
            return;
        }
        int iE = (int) ak4.E((float) stateData.getDouble("contentOffsetLeft"));
        int iE2 = (int) ak4.E((float) stateData.getDouble("contentOffsetTop"));
        int iE3 = (int) ak4.E((float) stateData.getDouble("scrollAwayPaddingTop"));
        int iE4 = (int) ak4.E((float) stateData.getDouble("scrollAwayPaddingBottom"));
        ft5 reactScrollViewScrollState = bt5Var.getReactScrollViewScrollState();
        Point point = reactScrollViewScrollState.a;
        Point point2 = reactScrollViewScrollState.d;
        boolean z = reactScrollViewScrollState.e;
        boolean z2 = reactScrollViewScrollState.f;
        float f = reactScrollViewScrollState.g;
        boolean z3 = reactScrollViewScrollState.h;
        point.getClass();
        point2.getClass();
        ft5 ft5Var = new ft5(point, iE3, iE4, point2, z, z2, f, z3);
        point2.set(iE, iE2);
        bt5Var.setReactScrollViewScrollState(ft5Var);
    }

    public static final void i(ViewGroup viewGroup) {
        ScrollEndedListeners scrollEndedListeners;
        Context context = viewGroup.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (scrollEndedListeners = reactContext.getScrollEndedListeners()) == null) {
            return;
        }
        scrollEndedListeners.notifyScrollEnded(viewGroup);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
    
        if (r3.equals("auto") == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int j(java.lang.String r3) {
        /*
            r0 = 1
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()
            r2 = -1414557169(0xffffffffabaf920f, float:-1.2475037E-12)
            if (r1 == r2) goto L2b
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L22
            r2 = 104712844(0x63dca8c, float:3.5695757E-35)
            if (r1 == r2) goto L17
            goto L33
        L17:
            java.lang.String r1 = "never"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L20
            goto L33
        L20:
            r3 = 2
            return r3
        L22:
            java.lang.String r1 = "auto"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L33
            goto L41
        L2b:
            java.lang.String r1 = "always"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3f
        L33:
            java.lang.String r1 = "wrong overScrollMode: "
            java.lang.String r3 = r1.concat(r3)
            java.lang.String r1 = "ReactNative"
            defpackage.g12.s(r1, r3)
            return r0
        L3f:
            r3 = 0
            return r3
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht5.j(java.lang.String):int");
    }

    public static final int k(String str) {
        if (str == null) {
            return 0;
        }
        if ("start".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("center".equalsIgnoreCase(str)) {
            return 2;
        }
        if ("end".equals(str)) {
            return 3;
        }
        g12.s("ReactNative", "wrong snap alignment value: ".concat(str));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Point l(FrameLayout frameLayout, int i, int i2, int i3, int i4) {
        ft5 reactScrollViewScrollState = ((bt5) frameLayout).getReactScrollViewScrollState();
        OverScroller overScroller = new OverScroller(frameLayout.getContext());
        overScroller.setFriction(1.0f - reactScrollViewScrollState.g);
        int width = (frameLayout.getWidth() - frameLayout.getPaddingStart()) - frameLayout.getPaddingEnd();
        int height = (frameLayout.getHeight() - frameLayout.getPaddingBottom()) - frameLayout.getPaddingTop();
        Point point = reactScrollViewScrollState.a;
        overScroller.fling(g(frameLayout, frameLayout.getScrollX(), point.x, i), g(frameLayout, frameLayout.getScrollY(), point.y, i2), i, i2, 0, i3, 0, i4, width / 2, height / 2);
        return new Point(overScroller.getFinalX(), overScroller.getFinalY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(FrameLayout frameLayout, int i, int i2) {
        zs5 zs5Var = (zs5) frameLayout;
        ValueAnimator flingAnimator = zs5Var.getFlingAnimator();
        if (flingAnimator.getListeners() == null || flingAnimator.getListeners().size() == 0) {
            zs5Var.getFlingAnimator().addListener(new gt5(frameLayout, 1));
        }
        ((bt5) frameLayout).getReactScrollViewScrollState().a.set(i, i2);
        int scrollX = frameLayout.getScrollX();
        int scrollY = frameLayout.getScrollY();
        if (scrollX != i) {
            zs5Var.a(scrollX, i);
        }
        if (scrollY != i2) {
            zs5Var.a(scrollY, i2);
        }
    }

    public static final void n(ViewGroup viewGroup) {
        o(viewGroup, viewGroup.getScrollX(), viewGroup.getScrollY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(ViewGroup viewGroup, int i, int i2) {
        dt5 dt5Var = (dt5) viewGroup;
        if (dt5Var.getStateWrapper() == null) {
            return;
        }
        bt5 bt5Var = (bt5) viewGroup;
        ft5 reactScrollViewScrollState = bt5Var.getReactScrollViewScrollState();
        reactScrollViewScrollState.h = true;
        Point point = reactScrollViewScrollState.d;
        if (point.equals(i, i2)) {
            return;
        }
        point.set(i, i2);
        ft5 reactScrollViewScrollState2 = bt5Var.getReactScrollViewScrollState();
        int i3 = reactScrollViewScrollState2.b;
        int i4 = reactScrollViewScrollState2.c;
        Point point2 = reactScrollViewScrollState2.d;
        int i5 = point2.x;
        int i6 = point2.y;
        zz6 stateWrapper = dt5Var.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("contentOffsetLeft", ak4.A(i5));
            writableNativeMap.putDouble("contentOffsetTop", ak4.A(i6));
            writableNativeMap.putDouble("scrollAwayPaddingTop", ak4.A(i3));
            writableNativeMap.putDouble("scrollAwayPaddingBottom", ak4.A(i4));
            stateWrapper.updateState(writableNativeMap);
        }
    }
}
