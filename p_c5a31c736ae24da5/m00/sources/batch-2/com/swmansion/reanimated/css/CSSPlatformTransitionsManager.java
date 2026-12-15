package com.swmansion.reanimated.css;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.fabric.FabricUIManager;
import defpackage.dr0;
import defpackage.ec;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000±\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001N\b\u0000\u0018\u00002\u00020\u0001:\u0004efghB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u001cJ\u0019\u0010&\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'JM\u00100\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$2\u0006\u0010(\u001a\u00020$2" +
    "\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\u0018¢\u0006\u0004\b0\u00101J\u001d\u00104\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020$¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000e¢\u0006\u0004\b6\u0010\u001cJ\u001d\u00107\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010(\u001a\u00020$¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000e¢\u0006\u0004\b9\u0010\u001cJ-\u0010>\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020$2\u0006\u0010:\u001a\u00020$2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020$¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010BR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010CR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010DR0\u0010H\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020F0Ej\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020F`G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bO\u0010P\u0012\u0004\bQ\u0010\u001cR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010MR0\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150Vj\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015`W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ" +
    "\u0010MR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\f0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R \u0010c\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006i"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager;", "", "Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lkotlin/Function0;", "", "getAnimationTimestamp", "<init>", "(Lcom/facebook/react/fabric/FabricUIManager;Ljava/lang/ref/WeakReference;Lpj2;)V", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;", "command", "", "executeCommand", "(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;)V", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "key", "removeNow", "(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;)V", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Start;", "beginStart", "(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Start;)V", "", "startIfMounted", "(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Start;)Z", "scheduleRetry", "()V", "Landroid/view/View;", "view", "start", "(Landroid/view/View;Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Start;)V", "onPreDraw", "()Z", "repairClobberedValues", "", "viewTag", "viewForTag", "(I)Landroid/view/View;", "propertyId", "", "fromValue", "toValue", "durationMs", "startTimestampMs", "easingId", "persistent", "animateTransition", "(IIDDDDIZ)Z", "slowAnimationsEnabled", "animationsDragFactor", "enableSlowAnimations", "(ZI)V", "invalidate", "removeTransition", "(II)V", "onPropsWrittenSynchronously", "easingType", "", "easingPointsX", "easingPointsY", "defineEasing", "(II[F[F)V", "undefineEasing", "(I)V", "Lcom/facebook/react/fabric/FabricUIManager;",
    "Ljava/lang/ref/WeakReference;", "Lpj2;", "Ljava/util/HashMap;", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$RunningTransition;", "Lkotlin/collections/HashMap;", "animators", "Ljava/util/HashMap;", "slowAnimationsDragFactor", "D", "reactWroteSinceLastDraw", "Z", "com/swmansion/reanimated/css/CSSPlatformTransitionsManager$mountListener$1", "mountListener", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$mountListener$1;", "getMountListener$annotations", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionReconciler;", "reconciler", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionReconciler;", "invalidated", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "pendingStarts", "Ljava/util/LinkedHashMap;", "retryScheduled", "Lcom/swmansion/reanimated/css/MainThreadCommandQueue;", "commands", "Lcom/swmansion/reanimated/css/MainThreadCommandQueue;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/animation/TimeInterpolator;", "easings", "Ljava/util/concurrent/ConcurrentHashMap;", "Key", "RunningTransition", "Command", "HoldThenEase", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CSSPlatformTransitionsManager {
    private final HashMap<Key, RunningTransition> animators;
    private final MainThreadCommandQueue<Command> commands;
    private final ConcurrentHashMap<Integer, TimeInterpolator> easings;
    private final FabricUIManager fabricUIManager;
    private final pj2 getAnimationTimestamp;
    private volatile boolean invalidated;
    private final Handler mainHandler;
    private final CSSPlatformTransitionsManager$mountListener$1 mountListener;
    private final LinkedHashMap<Key, Command.Start> pendingStarts;
    private final WeakReference<ReactApplicationContext> reactContext;
    private boolean reactWroteSinceLastDraw;
    private final CSSPlatformTransitionReconciler reconciler;
    private boolean retryScheduled;
    private double slowAnimationsDragFactor;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$HoldThenEase;", "Landroid/animation/TimeInterpolator;", "delayFraction", "", "inner", "<init>", "(FLandroid/animation/TimeInterpolator;)V", "getInterpolation", "input", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HoldThenEase implements TimeInterpolator {
        private final float delayFraction;
        private final TimeInterpolator inner;

        public HoldThenEase(float f, TimeInterpolator timeInterpolator) {
            timeInterpolator.getClass();
            this.delayFraction = f;
            this.inner = timeInterpolator;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float input) {
            float f = this.delayFraction;
            if (input < f) {
                return 0.0f;
            }
            if (f >= 1.0f) {
                return 1.0f;
            }
            return this.inner.getInterpolation((input - f) / (1.0f - f));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "", "viewTag", "", "propertyId", "<init>", "(II)V", "getViewTag", "()I", "getPropertyId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Key {
        private final int propertyId;
        private final int viewTag;

        public Key(int i, int i2) {
            this.viewTag = i;
            this.propertyId = i2;
        }

        public static /* synthetic */ Key copy$default(Key key, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = key.viewTag;
            }
            if ((i3 & 2) != 0) {
                i2 = key.propertyId;
            }
            return key.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getViewTag() {
            return this.viewTag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPropertyId() {
            return this.propertyId;
        }

        public final Key copy(int viewTag, int propertyId) {
            return new Key(viewTag, propertyId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return this.viewTag == key.viewTag && this.propertyId == key.propertyId;
        }

        public final int getPropertyId() {
            return this.propertyId;
        }

        public final int getViewTag() {
            return this.viewTag;
        }

        public int hashCode() {
            return Integer.hashCode(this.propertyId) + (Integer.hashCode(this.viewTag) * 31);
        }

        public String toString() {
            return dr0.f(this.viewTag, "Key(viewTag=", this.propertyId, ", propertyId=", ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0016\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$RunningTransition;", "", "animator", "Landroid/animation/ObjectAnimator;", "writer", "Lcom/swmansion/reanimated/css/CSSPropertyWriter;", "startValue", "", "<init>", "(Landroid/animation/ObjectAnimator;Lcom/swmansion/reanimated/css/CSSPropertyWriter;F)V", "getAnimator", "()Landroid/animation/ObjectAnimator;", "getWriter", "()Lcom/swmansion/reanimated/css/CSSPropertyWriter;", "getStartValue", "()F", "heldValue", "getHeldValue", "()Ljava/lang/Float;", "setHeldValue", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "currentValue", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RunningTransition {
        private final ObjectAnimator animator;
        private Float heldValue;
        private final float startValue;
        private final CSSPropertyWriter writer;

        public RunningTransition(ObjectAnimator objectAnimator, CSSPropertyWriter cSSPropertyWriter, float f) {
            objectAnimator.getClass();
            cSSPropertyWriter.getClass();
            this.animator = objectAnimator;
            this.writer = cSSPropertyWriter;
            this.startValue = f;
        }

        public final float currentValue() {
            Float f = this.heldValue;
            if (f != null) {
                return f.floatValue();
            }
            if (!this.animator.isRunning()) {
                return this.startValue;
            }
            Object animatedValue = this.animator.getAnimatedValue();
            animatedValue.getClass();
            return ((Float) animatedValue).floatValue();
        }

        public final ObjectAnimator getAnimator() {
            return this.animator;
        }

        public final Float getHeldValue() {
            return this.heldValue;
        }

        public final float getStartValue() {
            return this.startValue;
        }

        public final CSSPropertyWriter getWriter() {
            return this.writer;
        }

        public final void setHeldValue(Float f) {
            this.heldValue = f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.facebook.react.bridge.UIManagerListener, com.swmansion.reanimated.css.CSSPlatformTransitionsManager$mountListener$1] */
    public CSSPlatformTransitionsManager(FabricUIManager fabricUIManager, WeakReference<ReactApplicationContext> weakReference, pj2 pj2Var) {
        fabricUIManager.getClass();
        weakReference.getClass();
        pj2Var.getClass();
        this.fabricUIManager = fabricUIManager;
        this.reactContext = weakReference;
        this.getAnimationTimestamp = pj2Var;
        this.animators = new HashMap<>();
        this.slowAnimationsDragFactor = 1.0d;
        this.reactWroteSinceLastDraw = true;
        ?? r2 = new UIManagerListener() { // from class: com.swmansion.reanimated.css.CSSPlatformTransitionsManager$mountListener$1
            public void didDispatchMountItems(UIManager uiManager) {
                uiManager.getClass();
            }

            public void didMountItems(UIManager uiManager) {
                uiManager.getClass();
                this.this$0.reactWroteSinceLastDraw = true;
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
        this.mountListener = r2;
        fabricUIManager.addUIManagerEventListener(r2);
        this.reconciler = new CSSPlatformTransitionReconciler(new CSSPlatformTransitionsManager$reconciler$1(this));
        this.pendingStarts = new LinkedHashMap<>();
        this.commands = new MainThreadCommandQueue<>(new CSSPlatformTransitionsManager$commands$1(this));
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.easings = new ConcurrentHashMap<>();
    }

    private final void beginStart(Command.Start command) {
        if (startIfMounted(command) || ((Number) this.getAnimationTimestamp.invoke()).longValue() >= command.getEndTimestampMs()) {
            this.pendingStarts.remove(command.getKey());
        } else {
            this.pendingStarts.put(command.getKey(), command);
            scheduleRetry();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeCommand(Command command) {
        if (this.invalidated) {
            return;
        }
        if (command instanceof Command.Start) {
            beginStart((Command.Start) command);
        } else if (command instanceof Command.Remove) {
            removeNow(((Command.Remove) command).getKey());
        } else {
            c82.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidate$lambda$1(CSSPlatformTransitionsManager cSSPlatformTransitionsManager) {
        cSSPlatformTransitionsManager.pendingStarts.clear();
        Collection<RunningTransition> collectionValues = cSSPlatformTransitionsManager.animators.values();
        collectionValues.getClass();
        List listB1 = gl0.b1(collectionValues);
        cSSPlatformTransitionsManager.animators.clear();
        Iterator it = listB1.iterator();
        while (it.hasNext()) {
            ((RunningTransition) it.next()).getAnimator().cancel();
        }
        cSSPlatformTransitionsManager.reconciler.invalidate();
        cSSPlatformTransitionsManager.easings.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onPreDraw() {
        this.commands.drain();
        repairClobberedValues();
        return !this.invalidated;
    }

    private final void removeNow(Key key) {
        ObjectAnimator animator;
        this.pendingStarts.remove(key);
        RunningTransition runningTransitionRemove = this.animators.remove(key);
        if (runningTransitionRemove == null || (animator = runningTransitionRemove.getAnimator()) == null) {
            return;
        }
        animator.cancel();
    }

    private final void repairClobberedValues() {
        if (this.reactWroteSinceLastDraw) {
            this.reactWroteSinceLastDraw = false;
            Collection<RunningTransition> collectionValues = this.animators.values();
            collectionValues.getClass();
            for (RunningTransition runningTransition : collectionValues) {
                Object target = runningTransition.getAnimator().getTarget();
                View view = target instanceof View ? (View) target : null;
                if (view != null) {
                    float fCurrentValue = runningTransition.currentValue();
                    if (!runningTransition.getWriter().matches(view, fCurrentValue)) {
                        runningTransition.getWriter().setValue(view, fCurrentValue);
                    }
                }
            }
        }
    }

    private final void scheduleRetry() {
        if (this.retryScheduled) {
            return;
        }
        this.retryScheduled = true;
        Choreographer.getInstance().postFrameCallback(new ec(1, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleRetry$lambda$2(CSSPlatformTransitionsManager cSSPlatformTransitionsManager, long j) {
        cSSPlatformTransitionsManager.retryScheduled = false;
        if (cSSPlatformTransitionsManager.invalidated) {
            cSSPlatformTransitionsManager.pendingStarts.clear();
            return;
        }
        long jLongValue = ((Number) cSSPlatformTransitionsManager.getAnimationTimestamp.invoke()).longValue();
        Iterator<Map.Entry<Key, Command.Start>> it = cSSPlatformTransitionsManager.pendingStarts.entrySet().iterator();
        while (it.hasNext()) {
            Command.Start value = it.next().getValue();
            value.getClass();
            Command.Start start = value;
            if (cSSPlatformTransitionsManager.startIfMounted(start) || jLongValue >= start.getEndTimestampMs()) {
                it.remove();
            }
        }
        if (cSSPlatformTransitionsManager.pendingStarts.isEmpty()) {
            return;
        }
        cSSPlatformTransitionsManager.scheduleRetry();
    }

    private final void start(View view, final Command.Start command) {
        ObjectAnimator animator;
        final Key key = command.getKey();
        CSSPropertyWriter writer = command.getWriter();
        double durationMs = command.getDurationMs();
        TimeInterpolator interpolator = command.getInterpolator();
        RunningTransition runningTransitionRemove = this.animators.remove(key);
        float fResumeFrom = runningTransitionRemove != null ? writer.resumeFrom(view) : (float) command.getFromValue();
        if (runningTransitionRemove != null && (animator = runningTransitionRemove.getAnimator()) != null) {
            animator.cancel();
        }
        double dLongValue = ((Number) this.getAnimationTimestamp.invoke()).longValue() - command.getStartTimestampMs();
        if (dLongValue < durationMs) {
            writer.setValue(view, fResumeFrom);
        }
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, writer, fResumeFrom, (float) command.getToValue());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.swmansion.reanimated.css.CSSPlatformTransitionsManager.start.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                animation.getClass();
                RunningTransition runningTransition = (RunningTransition) CSSPlatformTransitionsManager.this.animators.get(key);
                if (runningTransition != null && runningTransition.getAnimator() == animation) {
                    if (!command.getPersistent()) {
                        CSSPlatformTransitionsManager.this.animators.remove(key);
                        return;
                    }
                    Object animatedValue = objectAnimatorOfFloat.getAnimatedValue();
                    animatedValue.getClass();
                    runningTransition.setHeldValue((Float) animatedValue);
                }
            }
        });
        double d = dLongValue < 0.0d ? -dLongValue : 0.0d;
        double d2 = d + durationMs;
        long scale = (long) ((this.slowAnimationsDragFactor * d2) / ((double) command.getScale()));
        if (scale < 1) {
            scale = 1;
        }
        objectAnimatorOfFloat.setDuration(scale);
        if (d > 0.0d) {
            interpolator = new HoldThenEase((float) (d / d2), interpolator);
        }
        objectAnimatorOfFloat.setInterpolator(interpolator);
        if (dLongValue > 0.0d && durationMs > 0.0d) {
            objectAnimatorOfFloat.setCurrentFraction(j93.g((float) (dLongValue / durationMs), 0.0f, 1.0f));
        }
        objectAnimatorOfFloat.start();
        this.animators.put(key, new RunningTransition(objectAnimatorOfFloat, writer, fResumeFrom));
        this.reconciler.track(view);
    }

    private final boolean startIfMounted(Command.Start command) {
        View viewViewForTag = viewForTag(command.getKey().getViewTag());
        if (viewViewForTag == null) {
            return false;
        }
        start(viewViewForTag, command);
        return true;
    }

    private final View viewForTag(int viewTag) {
        try {
            return this.fabricUIManager.resolveView(viewTag);
        } catch (bz2 unused) {
            return null;
        }
    }

    public final boolean animateTransition(int viewTag, int propertyId, double fromValue, double toValue, double durationMs, double startTimestampMs, int easingId, boolean persistent) {
        CSSPropertyWriter cSSPropertyWriterCssPropertyWriterFor;
        TimeInterpolator timeInterpolator;
        ReactApplicationContext reactApplicationContext;
        if (this.invalidated || (cSSPropertyWriterCssPropertyWriterFor = CSSPropertyWriterKt.cssPropertyWriterFor(propertyId, fromValue, toValue)) == null || (timeInterpolator = this.easings.get(Integer.valueOf(easingId))) == null || (reactApplicationContext = this.reactContext.get()) == null) {
            return false;
        }
        float fEffectiveScale = DurationScale.INSTANCE.effectiveScale(reactApplicationContext);
        if (fEffectiveScale <= 0.0f) {
            return false;
        }
        Pair<Double, Double> pairAnimatorEndpoints = cSSPropertyWriterCssPropertyWriterFor.animatorEndpoints(fromValue, toValue);
        this.commands.enqueue(new Command.Start(new Key(viewTag, propertyId), cSSPropertyWriterCssPropertyWriterFor, ((Number) pairAnimatorEndpoints.x).doubleValue(), ((Number) pairAnimatorEndpoints.y).doubleValue(), durationMs, startTimestampMs, timeInterpolator, fEffectiveScale, persistent));
        return true;
    }

    public final void defineEasing(int easingId, int easingType, float[] easingPointsX, float[] easingPointsY) {
        easingPointsX.getClass();
        easingPointsY.getClass();
        this.easings.put(Integer.valueOf(easingId), CSSEasing.INSTANCE.interpolator(easingType, easingPointsX, easingPointsY));
    }

    public final void enableSlowAnimations(boolean slowAnimationsEnabled, int animationsDragFactor) {
        this.slowAnimationsDragFactor = slowAnimationsEnabled ? animationsDragFactor : 1.0d;
    }

    public final void invalidate() {
        this.invalidated = true;
        this.fabricUIManager.removeUIManagerEventListener(this.mountListener);
        this.mainHandler.post(new ta(5, this));
    }

    public final void onPropsWrittenSynchronously() {
        this.reactWroteSinceLastDraw = true;
    }

    public final void removeTransition(int viewTag, int propertyId) {
        if (this.invalidated) {
            return;
        }
        this.commands.enqueue(new Command.Remove(new Key(viewTag, propertyId)));
    }

    public final void undefineEasing(int easingId) {
        this.easings.remove(Integer.valueOf(easingId));
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;", "", "<init>", "()V", "key", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "getKey", "()Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "Start", "Remove", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Remove;", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Start;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Command {

        /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Remove;", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;", "key", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "<init>", "(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;)V", "getKey", "()Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Remove extends Command {
            private final Key key;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Remove(Key key) {
                super(null);
                key.getClass();
                this.key = key;
            }

            @Override // com.swmansion.reanimated.css.CSSPlatformTransitionsManager.Command
            public Key getKey() {
                return this.key;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010\u0018¨\u0006$"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command$Start;", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Command;", "key", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "writer", "Lcom/swmansion/reanimated/css/CSSPropertyWriter;", "fromValue", "", "toValue", "durationMs", "startTimestampMs", "interpolator", "Landroid/animation/TimeInterpolator;", "scale", "", "persistent", "", "<init>", "(Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;Lcom/swmansion/reanimated/css/CSSPropertyWriter;DDDDLandroid/animation/TimeInterpolator;FZ)V",
            "getKey", "()Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager$Key;", "getWriter", "()Lcom/swmansion/reanimated/css/CSSPropertyWriter;", "getFromValue", "()D", "getToValue", "getDurationMs", "getStartTimestampMs", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "getScale", "()F", "getPersistent", "()Z", "endTimestampMs", "getEndTimestampMs", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Start extends Command {
            private final double durationMs;
            private final double fromValue;
            private final TimeInterpolator interpolator;
            private final Key key;
            private final boolean persistent;
            private final float scale;
            private final double startTimestampMs;
            private final double toValue;
            private final CSSPropertyWriter writer;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Start(Key key, CSSPropertyWriter cSSPropertyWriter, double d, double d2, double d3, double d4, TimeInterpolator timeInterpolator, float f, boolean z) {
                super(null);
                key.getClass();
                cSSPropertyWriter.getClass();
                timeInterpolator.getClass();
                this.key = key;
                this.writer = cSSPropertyWriter;
                this.fromValue = d;
                this.toValue = d2;
                this.durationMs = d3;
                this.startTimestampMs = d4;
                this.interpolator = timeInterpolator;
                this.scale = f;
                this.persistent = z;
            }

            public final double getDurationMs() {
                return this.durationMs;
            }

            public final double getEndTimestampMs() {
                return this.startTimestampMs + this.durationMs;
            }

            public final double getFromValue() {
                return this.fromValue;
            }

            public final TimeInterpolator getInterpolator() {
                return this.interpolator;
            }

            @Override // com.swmansion.reanimated.css.CSSPlatformTransitionsManager.Command
            public Key getKey() {
                return this.key;
            }

            public final boolean getPersistent() {
                return this.persistent;
            }

            public final float getScale() {
                return this.scale;
            }

            public final double getStartTimestampMs() {
                return this.startTimestampMs;
            }

            public final double getToValue() {
                return this.toValue;
            }

            public final CSSPropertyWriter getWriter() {
                return this.writer;
            }
        }

        public /* synthetic */ Command(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Key getKey();

        private Command() {
        }
    }

    private static /* synthetic */ void getMountListener$annotations() {
    }
}
