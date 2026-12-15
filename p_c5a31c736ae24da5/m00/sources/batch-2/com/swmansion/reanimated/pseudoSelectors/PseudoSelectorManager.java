package com.swmansion.reanimated.pseudoSelectors;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import defpackage.cs;
import defpackage.d37;
import defpackage.dr0;
import defpackage.eh5;
import defpackage.nn5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001p\u0018\u00002\u00020\u0001:\u0002stB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0014J=\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\f2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004" +
    "\u0018\u00010\u0015\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J;\u0010(\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0&H\u0002¢\u0006\u0004\b(\u0010)J!\u0010.\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u0010/J=\u00108\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u00152\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\f\u00107\u001a\b\u0012\u0004\u0012\u00020\t06H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150:H\u0002¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u0004\u0018\u00010\u00152\u0006\u00101\u001a\u00020\u00152\f\u00107\u001a\b\u0012\u0004\u0012\u00020\t06H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0002¢\u0006\u0004\b?\u0010\u0014J\u0017\u0010@\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\bD\u0010CJ\u001f\u0010E\u001a\u00020 2\u0006\u00101\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u00152\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bI\u0010HJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004" +
    "\bJ\u0010CJ%\u0010K\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00152\f\u00107\u001a\b\u0012\u0004\u0012\u00020\t06H\u0002¢\u0006\u0004\bK\u0010LJ%\u0010N\u001a\u00020 2\u0006\u0010M\u001a\u00020\u00152\f\u00107\u001a\b\u0012\u0004\u0012\u00020\t06H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010R\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020 H\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\u0015H\u0002¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010WR0\u0010[\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020Y0Xj\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020Y`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R0\u0010]\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020Y0Xj\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020Y`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\\R0\u0010`\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0^j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f`_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR0\u0010b\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0^j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f`_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010aR0\u0010c\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0Xj\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\\R0\u0010e\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020d0Xj\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020d`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010\\R\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010j\u001a\u0004" +
    "\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR0\u0010m\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020l0^j\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020l`_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010aR\u0016\u0010n\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager;", "", "Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/fabric/FabricUIManager;Ljava/lang/ref/WeakReference;)V", "", "tag", "selector", "Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;", "callback", "", "attach", "(IILcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;)V", "detach", "(II)V", "invalidate", "()V", "Landroid/view/View;", "view", "attachToView", "(Landroid/view/View;IILcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;)V", "tryResolveView", "(I)Landroid/view/View;", "ensureMountListener", "flushPendingAttaches", "", "key", "Lkotlin/Function1;", "", "isFocused", "attachFocusListener", "(Landroid/view/View;Ljava/lang/String;Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;Lkotlin/jvm/functions/Function1;)V", "attachHover", "(Landroid/view/View;Ljava/lang/String;Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;)V", "", "callbacks", "attachPressSelector", "(Landroid/view/View;Ljava/lang/String;Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;Ljava/util/Map;)V", "Landroid/view/ViewGroup;", "root", "Landroid/view/MotionEvent;", "event", "onWindowPressTouch", "(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V", "windowPressDown", "host", "leaf", "", "rawX", "rawY", "", "hitTags", "beginPress", "(Landroid/view/View;Landroid/view/View;FFLjava/util/List;)V", "", "pressHostsById",
    "()Ljava/util/Map;", "findTouchedLeaf", "(Landroid/view/View;Ljava/util/List;)Landroid/view/View;", "releaseAllHostGestures", "findTouchHost", "(Landroid/view/View;)Landroid/view/View;", "acquireTouchListener", "(Landroid/view/View;)V", "releaseTouchListener", "onHostTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "onHostDown", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "onHostMove", "onHostRelease", "fireDeepestIfHit", "(Landroid/view/View;Ljava/util/List;)V", "ancestor", "hasDeepestDescendantAt", "(Landroid/view/View;Ljava/util/List;)Z", "source", "isActive", "fireActiveCallbacksUpTree", "(Landroid/view/View;Z)V", "isDescendantOf", "(Landroid/view/View;Landroid/view/View;)Z", "Lcom/facebook/react/fabric/FabricUIManager;", "Ljava/lang/ref/WeakReference;", "Ljava/util/HashMap;", "Ljava/lang/Runnable;", "Lkotlin/collections/HashMap;", "detachActions", "Ljava/util/HashMap;", "focusDetachActions", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "activeCallbacks", "Ljava/util/LinkedHashMap;", "deepestCallbacks", "touchHostRefs", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager$HostGesture;", "gestureByHost", "Lcom/swmansion/reanimated/pseudoSelectors/TouchHoverCoordinator;", "hover", "Lcom/swmansion/reanimated/pseudoSelectors/TouchHoverCoordinator;", "Lcom/swmansion/reanimated/pseudoSelectors/ExtraWindowObserverBridge;", "extraWindowBridge", "Lcom/swmansion/reanimated/pseudoSelectors/ExtraWindowObserverBridge;", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager$PendingAttach;", "pendingAttaches", "mountListenerRegistered", "Z", "com/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager$mountListener$1", "mountListener", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager$mountListener$1;", "PendingAttach", "HostGesture", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PseudoSelectorManager {
    private final LinkedHashMap<View, PseudoSelectorCallback> activeCallbacks;
    private final LinkedHashMap<View, PseudoSelectorCallback> deepestCallbacks;
    private final HashMap<String, Runnable> detachActions;
    private ExtraWindowObserverBridge extraWindowBridge;
    private final FabricUIManager fabricUIManager;
    private final HashMap<String, Runnable> focusDetachActions;
    private final HashMap<View, HostGesture> gestureByHost;
    private final TouchHoverCoordinator hover;
    private final PseudoSelectorManager$mountListener$1 mountListener;
    private boolean mountListenerRegistered;
    private final LinkedHashMap<String, PendingAttach> pendingAttaches;
    private final WeakReference<ReactApplicationContext> reactContext;
    private final HashMap<View, Integer> touchHostRefs;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager$HostGesture;", "", "leaf", "Landroid/view/View;", "downX", "", "downY", "<init>", "(Landroid/view/View;FF)V", "getLeaf", "()Landroid/view/View;", "getDownX", "()F", "getDownY", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HostGesture {
        private final float downX;
        private final float downY;
        private final View leaf;

        public HostGesture(View view, float f, float f2) {
            view.getClass();
            this.leaf = view;
            this.downX = f;
            this.downY = f2;
        }

        public final float getDownX() {
            return this.downX;
        }

        public final float getDownY() {
            return this.downY;
        }

        public final View getLeaf() {
            return this.leaf;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager$PendingAttach;", "", "tag", "", "selector", "callback", "Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;", "<init>", "(IILcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;)V", "getTag", "()I", "getSelector", "getCallback", "()Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PendingAttach {
        private final PseudoSelectorCallback callback;
        private final int selector;
        private final int tag;

        public PendingAttach(int i, int i2, PseudoSelectorCallback pseudoSelectorCallback) {
            pseudoSelectorCallback.getClass();
            this.tag = i;
            this.selector = i2;
            this.callback = pseudoSelectorCallback;
        }

        public static /* synthetic */ PendingAttach copy$default(PendingAttach pendingAttach, int i, int i2, PseudoSelectorCallback pseudoSelectorCallback, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = pendingAttach.tag;
            }
            if ((i3 & 2) != 0) {
                i2 = pendingAttach.selector;
            }
            if ((i3 & 4) != 0) {
                pseudoSelectorCallback = pendingAttach.callback;
            }
            return pendingAttach.copy(i, i2, pseudoSelectorCallback);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSelector() {
            return this.selector;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PseudoSelectorCallback getCallback() {
            return this.callback;
        }

        public final PendingAttach copy(int tag, int selector, PseudoSelectorCallback callback) {
            callback.getClass();
            return new PendingAttach(tag, selector, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingAttach)) {
                return false;
            }
            PendingAttach pendingAttach = (PendingAttach) other;
            return this.tag == pendingAttach.tag && this.selector == pendingAttach.selector && t73.d(this.callback, pendingAttach.callback);
        }

        public final PseudoSelectorCallback getCallback() {
            return this.callback;
        }

        public final int getSelector() {
            return this.selector;
        }

        public final int getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.callback.hashCode() + d37.d(this.selector, Integer.hashCode(this.tag) * 31, 31);
        }

        public String toString() {
            int i = this.tag;
            int i2 = this.selector;
            PseudoSelectorCallback pseudoSelectorCallback = this.callback;
            StringBuilder sbN = dr0.n(i, "PendingAttach(tag=", i2, ", selector=", ", callback=");
            sbN.append(pseudoSelectorCallback);
            sbN.append(")");
            return sbN.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$mountListener$1] */
    public PseudoSelectorManager(FabricUIManager fabricUIManager, WeakReference<ReactApplicationContext> weakReference) {
        fabricUIManager.getClass();
        weakReference.getClass();
        this.fabricUIManager = fabricUIManager;
        this.reactContext = weakReference;
        this.detachActions = new HashMap<>();
        this.focusDetachActions = new HashMap<>();
        this.activeCallbacks = new LinkedHashMap<>();
        this.deepestCallbacks = new LinkedHashMap<>();
        this.touchHostRefs = new HashMap<>();
        this.gestureByHost = new HashMap<>();
        this.hover = new TouchHoverCoordinator(new PseudoSelectorManager$hover$1(this));
        UiThreadUtil.runOnUiThread(new bh5(this, 1));
        this.pendingAttaches = new LinkedHashMap<>();
        this.mountListener = new UIManagerListener() { // from class: com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager$mountListener$1
            public void didDispatchMountItems(UIManager uiManager) {
                uiManager.getClass();
            }

            public void didMountItems(UIManager uiManager) {
                uiManager.getClass();
                this.this$0.flushPendingAttaches();
            }

            public void didScheduleMountItems(UIManager uiManager) {
                uiManager.getClass();
            }

            public void willDispatchViewUpdates(UIManager uiManager) {
                uiManager.getClass();
            }

            public void willMountItems(UIManager uiManager) {
                uiManager.getClass();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(PseudoSelectorManager pseudoSelectorManager) {
        ReactApplicationContext reactApplicationContext = pseudoSelectorManager.reactContext.get();
        if (reactApplicationContext != null) {
            ExtraWindowObserverBridge extraWindowObserverBridge = new ExtraWindowObserverBridge(reactApplicationContext, pseudoSelectorManager.hover);
            extraWindowObserverBridge.install();
            pseudoSelectorManager.extraWindowBridge = extraWindowObserverBridge;
        }
    }

    private final void acquireTouchListener(View host) {
        Integer orDefault = this.touchHostRefs.getOrDefault(host, 0);
        orDefault.getClass();
        int iIntValue = orDefault.intValue();
        this.touchHostRefs.put(host, Integer.valueOf(iIntValue + 1));
        if (iIntValue == 0) {
            host.setOnTouchListener(new ch5(this, host));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean acquireTouchListener$lambda$16(PseudoSelectorManager pseudoSelectorManager, View view, View view2, MotionEvent motionEvent) {
        motionEvent.getClass();
        return pseudoSelectorManager.onHostTouch(view, motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$3(PseudoSelectorManager pseudoSelectorManager, int i, int i2, PseudoSelectorCallback pseudoSelectorCallback) {
        View viewTryResolveView = pseudoSelectorManager.tryResolveView(i);
        if (viewTryResolveView != null) {
            pseudoSelectorManager.attachToView(viewTryResolveView, i, i2, pseudoSelectorCallback);
            return;
        }
        pseudoSelectorManager.pendingAttaches.put(i + ":" + i2, new PendingAttach(i, i2, pseudoSelectorCallback));
        pseudoSelectorManager.ensureMountListener();
    }

    private final void attachFocusListener(View view, String key, PseudoSelectorCallback callback, Function1 isFocused) {
        fh5 fh5Var = new fh5(isFocused, new vx5(), callback);
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(fh5Var);
        this.focusDetachActions.put(key, new j03(view, 25, fh5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFocusListener$lambda$6(Function1 function1, vx5 vx5Var, PseudoSelectorCallback pseudoSelectorCallback, View view, View view2) {
        boolean zBooleanValue = ((Boolean) function1.invoke(view2)).booleanValue();
        if (zBooleanValue != vx5Var.x) {
            vx5Var.x = zBooleanValue;
            pseudoSelectorCallback.onSelectorStateChanged(zBooleanValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachFocusListener$lambda$7(View view, ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    private final void attachHover(View view, String key, PseudoSelectorCallback callback) {
        View viewFindTouchHost = findTouchHost(view);
        acquireTouchListener(viewFindTouchHost);
        this.hover.register(view, viewFindTouchHost, callback);
        this.detachActions.put(key, new cs(this, view, viewFindTouchHost, 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachHover$lambda$8(PseudoSelectorManager pseudoSelectorManager, View view, View view2) {
        pseudoSelectorManager.hover.unregister(view, view2);
        pseudoSelectorManager.releaseTouchListener(view2);
    }

    private final void attachPressSelector(View view, String key, PseudoSelectorCallback callback, Map<View, PseudoSelectorCallback> callbacks) {
        View viewFindTouchHost = findTouchHost(view);
        callbacks.put(view, callback);
        acquireTouchListener(viewFindTouchHost);
        this.hover.retainWindowObserver(view);
        this.detachActions.put(key, new np0(callbacks, view, this, viewFindTouchHost, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachPressSelector$lambda$9(Map map, View view, PseudoSelectorManager pseudoSelectorManager, View view2) {
        map.remove(view);
        pseudoSelectorManager.releaseTouchListener(view2);
        pseudoSelectorManager.hover.releaseWindowObserver();
    }

    private final void attachToView(final View view, int tag, int selector, PseudoSelectorCallback callback) {
        String str = tag + ":" + selector;
        if (selector == 0) {
            final int i = 0;
            attachFocusListener(view, str, callback, new Function1() { // from class: dh5
                public final Object invoke(Object obj) {
                    boolean zAttachToView$lambda$4;
                    int i2 = i;
                    View view2 = view;
                    View view3 = (View) obj;
                    switch (i2) {
                        case 0:
                            zAttachToView$lambda$4 = PseudoSelectorManager.attachToView$lambda$4(view2, view3);
                            break;
                        default:
                            zAttachToView$lambda$4 = PseudoSelectorManager.attachToView$lambda$5(view2, view3);
                            break;
                    }
                    return Boolean.valueOf(zAttachToView$lambda$4);
                }
            });
            return;
        }
        final int i2 = 1;
        if (selector == 1) {
            attachFocusListener(view, str, callback, new Function1() { // from class: dh5
                public final Object invoke(Object obj) {
                    boolean zAttachToView$lambda$4;
                    int i3 = i2;
                    View view2 = view;
                    View view3 = (View) obj;
                    switch (i3) {
                        case 0:
                            zAttachToView$lambda$4 = PseudoSelectorManager.attachToView$lambda$4(view2, view3);
                            break;
                        default:
                            zAttachToView$lambda$4 = PseudoSelectorManager.attachToView$lambda$5(view2, view3);
                            break;
                    }
                    return Boolean.valueOf(zAttachToView$lambda$4);
                }
            });
            return;
        }
        if (selector == 2) {
            attachHover(view, str, callback);
        } else if (selector == 3) {
            attachPressSelector(view, str, callback, this.activeCallbacks);
        } else {
            if (selector != 4) {
                return;
            }
            attachPressSelector(view, str, callback, this.deepestCallbacks);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachToView$lambda$4(View view, View view2) {
        return view.hasFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachToView$lambda$5(View view, View view2) {
        return view2 == view;
    }

    private final void beginPress(View host, View leaf, float rawX, float rawY, List<Integer> hitTags) {
        this.gestureByHost.put(host, new HostGesture(leaf, rawX, rawY));
        fireActiveCallbacksUpTree(leaf, true);
        fireDeepestIfHit(leaf, hitTags);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detach$lambda$18(int i, int i2, PseudoSelectorManager pseudoSelectorManager) {
        String str = i + ":" + i2;
        pseudoSelectorManager.pendingAttaches.remove(str);
        Runnable runnableRemove = pseudoSelectorManager.focusDetachActions.remove(str);
        if (runnableRemove != null) {
            runnableRemove.run();
        }
        Runnable runnableRemove2 = pseudoSelectorManager.detachActions.remove(str);
        if (runnableRemove2 != null) {
            runnableRemove2.run();
        }
    }

    private final void ensureMountListener() {
        if (this.mountListenerRegistered) {
            return;
        }
        this.mountListenerRegistered = true;
        this.fabricUIManager.addUIManagerEventListener(this.mountListener);
    }

    private final View findTouchHost(View view) {
        for (Object parent = view.getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
            if (parent instanceof nn5) {
                return (View) parent;
            }
        }
        return view;
    }

    private final View findTouchedLeaf(View host, List<Integer> hitTags) {
        if (!(host instanceof nn5)) {
            return host;
        }
        Integer num = (Integer) gl0.D0(hitTags);
        if (num != null) {
            return tryResolveView(num.intValue());
        }
        return null;
    }

    private final void fireActiveCallbacksUpTree(View source, boolean isActive) {
        PseudoSelectorCallback pseudoSelectorCallback;
        PseudoSelectorCallback pseudoSelectorCallback2 = this.activeCallbacks.get(source);
        if (pseudoSelectorCallback2 != null) {
            pseudoSelectorCallback2.onSelectorStateChanged(isActive);
        }
        for (ViewParent parent = source.getParent(); parent != null; parent = parent.getParent()) {
            if ((parent instanceof View) && (pseudoSelectorCallback = this.activeCallbacks.get(parent)) != null) {
                pseudoSelectorCallback.onSelectorStateChanged(isActive);
            }
        }
    }

    private final void fireDeepestIfHit(View leaf, List<Integer> hitTags) {
        PseudoSelectorCallback pseudoSelectorCallback = this.deepestCallbacks.get(leaf);
        if (pseudoSelectorCallback == null || hasDeepestDescendantAt(leaf, hitTags)) {
            return;
        }
        pseudoSelectorCallback.onSelectorStateChanged(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flushPendingAttaches() {
        if (this.pendingAttaches.isEmpty()) {
            return;
        }
        Iterator<PendingAttach> it = this.pendingAttaches.values().iterator();
        while (it.hasNext()) {
            PendingAttach next = it.next();
            next.getClass();
            PendingAttach pendingAttach = next;
            View viewTryResolveView = tryResolveView(pendingAttach.getTag());
            if (viewTryResolveView != null) {
                it.remove();
                attachToView(viewTryResolveView, pendingAttach.getTag(), pendingAttach.getSelector(), pendingAttach.getCallback());
            }
        }
    }

    private final boolean hasDeepestDescendantAt(View ancestor, List<Integer> hitTags) {
        Set<View> setKeySet = this.deepestCallbacks.keySet();
        setKeySet.getClass();
        if (setKeySet.isEmpty()) {
            return false;
        }
        for (View view : setKeySet) {
            if (view != ancestor && hitTags.contains(Integer.valueOf(view.getId())) && isDescendantOf(view, ancestor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidate$lambda$21(PseudoSelectorManager pseudoSelectorManager) {
        pseudoSelectorManager.fabricUIManager.removeUIManagerEventListener(pseudoSelectorManager.mountListener);
        pseudoSelectorManager.mountListenerRegistered = false;
        ExtraWindowObserverBridge extraWindowObserverBridge = pseudoSelectorManager.extraWindowBridge;
        if (extraWindowObserverBridge != null) {
            extraWindowObserverBridge.uninstall();
        }
        pseudoSelectorManager.extraWindowBridge = null;
        pseudoSelectorManager.hover.uninstall();
        Set<View> setKeySet = pseudoSelectorManager.touchHostRefs.keySet();
        setKeySet.getClass();
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnTouchListener(null);
        }
        pseudoSelectorManager.touchHostRefs.clear();
        pseudoSelectorManager.gestureByHost.clear();
        pseudoSelectorManager.activeCallbacks.clear();
        pseudoSelectorManager.deepestCallbacks.clear();
        pseudoSelectorManager.pendingAttaches.clear();
        Collection<Runnable> collectionValues = pseudoSelectorManager.focusDetachActions.values();
        collectionValues.getClass();
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        pseudoSelectorManager.focusDetachActions.clear();
        pseudoSelectorManager.detachActions.clear();
    }

    private final boolean isDescendantOf(View view, View ancestor) {
        Object parent = view.getParent();
        while (parent != null) {
            if (parent == ancestor) {
                return true;
            }
            View view2 = parent instanceof View ? (View) parent : null;
            parent = view2 != null ? view2.getParent() : null;
        }
        return false;
    }

    private final void onHostDown(View host, MotionEvent event) {
        PseudoSelectorManager pseudoSelectorManager;
        View view;
        List<Integer> listHitTestTagsAt = this.hover.hitTestTagsAt(host, event.getRawX(), event.getRawY());
        View viewFindTouchedLeaf = findTouchedLeaf(host, listHitTestTagsAt);
        if (viewFindTouchedLeaf != null) {
            pseudoSelectorManager = this;
            view = host;
            pseudoSelectorManager.beginPress(view, viewFindTouchedLeaf, event.getRawX(), event.getRawY(), listHitTestTagsAt);
        } else {
            pseudoSelectorManager = this;
            view = host;
        }
        pseudoSelectorManager.hover.recompute(view, event.getRawX(), event.getRawY());
    }

    private final void onHostMove(View host, MotionEvent event) {
        HostGesture hostGesture = this.gestureByHost.get(host);
        if (hostGesture == null) {
            return;
        }
        float rawX = event.getRawX() - hostGesture.getDownX();
        float rawY = event.getRawY() - hostGesture.getDownY();
        float scaledTouchSlop = ViewConfiguration.get(host.getContext()).getScaledTouchSlop();
        if ((rawY * rawY) + (rawX * rawX) > scaledTouchSlop * scaledTouchSlop) {
            onHostRelease(host);
        }
    }

    private final void onHostRelease(View host) {
        View leaf;
        HostGesture hostGestureRemove = this.gestureByHost.remove(host);
        if (hostGestureRemove == null || (leaf = hostGestureRemove.getLeaf()) == null) {
            return;
        }
        fireActiveCallbacksUpTree(leaf, false);
        PseudoSelectorCallback pseudoSelectorCallback = this.deepestCallbacks.get(leaf);
        if (pseudoSelectorCallback != null) {
            pseudoSelectorCallback.onSelectorStateChanged(false);
        }
    }

    private final boolean onHostTouch(View host, MotionEvent event) {
        if (this.hover.isWindowObserved(host)) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6 && event.getPointerId(event.getActionIndex()) == 0) {
                            onHostRelease(host);
                            this.hover.onViewTouchUp(host, event);
                        }
                    } else if (event.findPointerIndex(0) >= 0) {
                        onHostRelease(host);
                        this.hover.onViewTouchCancel(host, event);
                    }
                } else if (event.findPointerIndex(0) >= 0) {
                    onHostMove(host, event);
                }
            } else if (event.findPointerIndex(0) >= 0) {
                onHostRelease(host);
                this.hover.onViewTouchUp(host, event);
            }
        } else if (!this.hover.isGestureSettled(event)) {
            onHostDown(host, event);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWindowPressTouch(ViewGroup root, MotionEvent event) {
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            windowPressDown(root, event);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                Set<View> setKeySet = this.gestureByHost.keySet();
                setKeySet.getClass();
                for (View view : gl0.b1(setKeySet)) {
                    view.getClass();
                    onHostMove(view, event);
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 6 && event.getPointerId(event.getActionIndex()) == 0) {
                    releaseAllHostGestures();
                    return;
                }
                return;
            }
        }
        releaseAllHostGestures();
    }

    private final Map<Integer, View> pressHostsById() {
        Set<View> setKeySet = this.activeCallbacks.keySet();
        setKeySet.getClass();
        Set<View> setKeySet2 = this.deepestCallbacks.keySet();
        setKeySet2.getClass();
        LinkedHashSet<View> linkedHashSetG = ml6.G(setKeySet, setKeySet2);
        ArrayList arrayList = new ArrayList(il0.j0(linkedHashSetG, 10));
        for (View view : linkedHashSetG) {
            view.getClass();
            arrayList.add(findTouchHost(view));
        }
        int iQ = y14.Q(il0.j0(arrayList, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : arrayList) {
            linkedHashMap.put(Integer.valueOf(((View) obj).getId()), obj);
        }
        return linkedHashMap;
    }

    private final void releaseAllHostGestures() {
        Set<View> setKeySet = this.gestureByHost.keySet();
        setKeySet.getClass();
        for (View view : gl0.b1(setKeySet)) {
            view.getClass();
            onHostRelease(view);
        }
    }

    private final void releaseTouchListener(View host) {
        Integer orDefault = this.touchHostRefs.getOrDefault(host, 0);
        orDefault.getClass();
        int iIntValue = orDefault.intValue();
        HashMap<View, Integer> map = this.touchHostRefs;
        if (iIntValue > 1) {
            map.put(host, Integer.valueOf(iIntValue - 1));
            return;
        }
        map.remove(host);
        onHostRelease(host);
        host.setOnTouchListener(null);
    }

    private final View tryResolveView(int tag) {
        try {
            return this.fabricUIManager.resolveView(tag);
        } catch (bz2 unused) {
            return null;
        }
    }

    private final void windowPressDown(ViewGroup root, MotionEvent event) {
        View view;
        View viewFindTouchedLeaf;
        if (root != null) {
            if (this.activeCallbacks.isEmpty() && this.deepestCallbacks.isEmpty()) {
                return;
            }
            Map<Integer, View> mapPressHostsById = pressHostsById();
            List<Integer> listHitTestTagsAt = this.hover.hitTestTagsAt(root, event.getRawX(), event.getRawY());
            Iterator<T> it = listHitTestTagsAt.iterator();
            do {
                if (!it.hasNext()) {
                    view = null;
                    break;
                }
                view = mapPressHostsById.get(Integer.valueOf(((Number) it.next()).intValue()));
            } while (view == null);
            View view2 = view;
            if (view2 == null || this.gestureByHost.containsKey(view2) || (viewFindTouchedLeaf = findTouchedLeaf(view2, listHitTestTagsAt)) == null) {
                return;
            }
            beginPress(view2, viewFindTouchedLeaf, event.getRawX(), event.getRawY(), listHitTestTagsAt);
        }
    }

    public final void attach(int tag, int selector, PseudoSelectorCallback callback) {
        callback.getClass();
        UiThreadUtil.runOnUiThread(new eh5(this, tag, selector, callback));
    }

    public final void detach(int tag, int selector) {
        UiThreadUtil.runOnUiThread(new x50(tag, selector, this));
    }

    public final void invalidate() {
        UiThreadUtil.runOnUiThread(new bh5(this, 0));
    }
}
