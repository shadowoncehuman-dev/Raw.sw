package com.swmansion.reanimated;

import android.content.ContentResolver;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.soloader.SoLoader;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.reanimated.css.CSSPlatformTransitionsManager;
import com.swmansion.reanimated.keyboard.KeyboardAnimationManager;
import com.swmansion.reanimated.keyboard.KeyboardWorkletWrapper;
import com.swmansion.reanimated.nativeProxy.AnimationFrameCallback;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import com.swmansion.reanimated.nativeProxy.SensorSetter;
import com.swmansion.reanimated.nativeProxy.SynchronousPropsBufferParser;
import com.swmansion.reanimated.pseudoSelectors.ExtraWindowObserverBridge;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import com.swmansion.reanimated.sensor.ReanimatedSensorContainer;
import com.swmansion.reanimated.sensor.ReanimatedSensorType;
import defpackage.dr0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n*\u0002ª\u0001\b\u0016\u0018\u0000 ¼\u00012\u00020\u0001:\u0002¼\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086 ¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ" +
    "\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020 H\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0004¢\u0006\u0004\b%\u0010\nJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020&2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J/\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00102\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0010H\u0007¢\u0006\u0004\b6\u00107JO\u0010@\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00102\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u00020:2\u0006\u0010/\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u0012H\u0007¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\b2\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u0010H\u0007¢\u0006\u0004\bB\u0010\u001fJ\u001f\u0010E\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u0010H\u0007¢\u0006\u0004\bE\u0010\u001fJ\u000f\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u00020IH\u0007¢\u0006\u0004\bK\u0010LJ'\u0010Q\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u00102\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0010H\u0007¢\u0006\u0004\bT\u00107J'\u0010Y\u001a\u00020\u00102\u0006\u0010V\u001a\u00020U2\u0006\u0010W\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\u0012H\u0007¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\b2\u0006\u0010[\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\\\u00107J\u000f\u0010]\u001a\u00020\u0012H\u0007¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\bH\u0007¢\u0006\u0004\b_\u0010\nJ(\u0010e\u001a\u00020\u000b2\u0006" +
    "\u0010`\u001a\u00020F2\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020cH\u0082 ¢\u0006\u0004\be\u0010fJ \u0010g\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\bg\u0010\u0014J\u0010\u0010h\u001a\u00020\bH\u0082 ¢\u0006\u0004\bh\u0010\nJ\u0010\u0010i\u001a\u00020\bH\u0082 ¢\u0006\u0004\bi\u0010\nJ\u0010\u0010j\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\bj\u0010^J\u0010\u0010k\u001a\u00020\bH\u0082 ¢\u0006\u0004\bk\u0010\nJ\u0010\u0010l\u001a\u00020\bH\u0082 ¢\u0006\u0004\bl\u0010\nJ\u0010\u0010m\u001a\u00020\bH\u0082 ¢\u0006\u0004\bm\u0010\nJ,\u0010r\u001a\u00028\u0000\"\u0004\b\u0000\u0010n2\u0006\u0010o\u001a\u00028\u00002\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000pH\u0082\b¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\bH\u0002¢\u0006\u0004\bt\u0010\nJ\u000f\u0010u\u001a\u00020\bH\u0002¢\u0006\u0004\bu\u0010\nR$\u0010v\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001a\u0010|\u001a\u00020c8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR&\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u0080\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001a\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0094\u0001\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010" +
    "\u0095\u0001R\u0019\u0010\u0096\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u0098\u0001\u001a\u00020\u00108\u0002X\u0082D¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R<\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000e2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000e8\u0004@EX\u0084\u000e¢\u0006\u001e\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u0012\u0005\b \u0001\u0010\n\u001a\u0005\b\u009d\u0001\u0010$\"\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001e\u0010§\u0001\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u000f\n\u0006\b§\u0001\u0010¨\u0001\u0012\u0005\b©\u0001\u0010\nR\u001f\u0010«\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b«\u0001\u0010¬\u0001\u0012\u0005\b\u00ad\u0001\u0010\nR \u0010²\u0001\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R+\u0010¸\u0001\u001a\r ´\u0001*\u0005\u0018\u00010³\u00010³\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010¯\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R#\u0010»\u0001\u001a\u0005\u0018\u00010³\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0001\u0010¯\u0001\u001a\u0006\bº\u0001\u0010·\u0001¨\u0006½\u0001"}, d2 = {"Lcom/swmansion/reanimated/NativeProxy;", "", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "Lcom/swmansion/reanimated/NodesManager;", "nodesManager", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/swmansion/reanimated/NodesManager;)V", "", "installJSIBindings", "()V", "Lcom/facebook/jni/HybridData;", "getHybridData", "()Lcom/facebook/jni/HybridData;", "", "eventName", "", "emitterReactTag", "", "isAnyHandlerWaitingForEvent", "(Ljava/lang/String;I)Z", "performOperations", "performNonLayoutOperations", "invalidate", "tag", "selector", "Lcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;",
    "callback", "attachPseudoSelector", "(IILcom/swmansion/reanimated/nativeProxy/PseudoSelectorCallback;)V", "detachPseudoSelector", "(II)V", "Lcom/swmansion/reanimated/nativeProxy/AnimationFrameCallback;", "requestRender", "(Lcom/swmansion/reanimated/nativeProxy/AnimationFrameCallback;)V", "getReanimatedJavaVersion", "()Ljava/lang/String;", "checkCppVersion", "", "tags", "preserveMountedTags", "([I)Z", "intBuffer", "", "doubleBuffer", "synchronouslyUpdateUIProps", "([I[D)V", "easingId", "easingType", "", "easingPointsX", "easingPointsY", "cssDefineEasing", "(II[F[F)V", "cssUndefineEasing", "(I)V", "viewTag", "propertyId", "", "fromValue", "toValue", "durationMs", "startTimestampMs", "persistent", "cssAnimateTransition", "(IIDDDDIZ)Z", "cssRemoveTransition", "handlerTag", "newState", "setGestureState", "", "getAnimationTimestamp", "()J", "Lcom/swmansion/reanimated/nativeProxy/EventHandler;", "handler", "registerEventHandler", "(Lcom/swmansion/reanimated/nativeProxy/EventHandler;)V", "sensorType", "interval", "Lcom/swmansion/reanimated/nativeProxy/SensorSetter;", "setter", "registerSensor", "(IILcom/swmansion/reanimated/nativeProxy/SensorSetter;)I", "sensorId", "unregisterSensor", "Lcom/swmansion/reanimated/keyboard/KeyboardWorkletWrapper;", "keyboardWorkletWrapper", "isStatusBarTranslucent", "isNavigationBarTranslucent", "subscribeForKeyboardEvents", "(Lcom/swmansion/reanimated/keyboard/KeyboardWorkletWrapper;ZZ)I", "listenerId", "unsubscribeFromKeyboardEvents", "getIsReducedMotion", "()Z", "maybeFlushUIUpdatesQueue", "jsContext", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "jsCallInvokerHolder", "Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "initHybrid", "(JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;Lcom/facebook/react/fabric/FabricUIManager;)Lcom/facebook/jni/HybridData;", "isAnyHandlerWaitingForEventCpp", "performOperationsCpp", "performNonLayoutOperationsCpp", "hasSynchronousWritesTracker", "rewriteSynchronousProps", "invalidateCpp", "toggleSlowAnimationsOnUIRuntime",
    "T", "fallback", "Lkotlin/Function0;", "block", "ifNotInvalidated", "(Ljava/lang/Object;Lpj2;)Ljava/lang/Object;", "toggleSlowAnimations", "addDevMenuOption", "mNodesManager", "Lcom/swmansion/reanimated/NodesManager;", "getMNodesManager", "()Lcom/swmansion/reanimated/NodesManager;", "setMNodesManager", "(Lcom/swmansion/reanimated/NodesManager;)V", "mFabricUIManager", "Lcom/facebook/react/fabric/FabricUIManager;", "getMFabricUIManager", "()Lcom/facebook/react/fabric/FabricUIManager;", "Ljava/lang/ref/WeakReference;", "mContext", "Ljava/lang/ref/WeakReference;", "getMContext", "()Ljava/lang/ref/WeakReference;", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorContainer;", "reanimatedSensorContainer", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorContainer;", "Lpm2;", "gestureHandlerStateManager", "Lpm2;", "Lcom/swmansion/reanimated/keyboard/KeyboardAnimationManager;", "keyboardAnimationManager", "Lcom/swmansion/reanimated/keyboard/KeyboardAnimationManager;", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager;", "pseudoSelectorManager", "Lcom/swmansion/reanimated/pseudoSelectors/PseudoSelectorManager;", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager;", "cssPlatformTransitionsManager", "Lcom/swmansion/reanimated/css/CSSPlatformTransitionsManager;", "firstUptime", "J", "slowAnimationsEnabled", "Z", "animationsDragFactor", "I", "value", "cppVersion", "Ljava/lang/String;", "getCppVersion", "setCppVersion", "(Ljava/lang/String;)V", "getCppVersion$annotations", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mInvalidated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "mNativeStateLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "com/swmansion/reanimated/NativeProxy$mountListener$1", "mountListener", "Lcom/swmansion/reanimated/NativeProxy$mountListener$1;", "getMountListener$annotations", "mountingManager$delegate", "Lkotlin/Lazy;", "getMountingManager",
    "()Ljava/lang/Object;", "mountingManager", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "updatePropsSynchronouslyMethod$delegate", "getUpdatePropsSynchronouslyMethod", "()Ljava/lang/reflect/Method;", "updatePropsSynchronouslyMethod", "getViewExistsMethod$delegate", "getGetViewExistsMethod", "getViewExistsMethod", "Companion", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NativeProxy {
    private final int animationsDragFactor;
    private String cppVersion;
    private final CSSPlatformTransitionsManager cssPlatformTransitionsManager;
    private long firstUptime;
    private final pm2 gestureHandlerStateManager;

    /* JADX INFO: renamed from: getViewExistsMethod$delegate, reason: from kotlin metadata */
    private final Lazy getViewExistsMethod;
    private final KeyboardAnimationManager keyboardAnimationManager;
    private final WeakReference<ReactApplicationContext> mContext;
    private final FabricUIManager mFabricUIManager;
    private final HybridData mHybridData;
    private final AtomicBoolean mInvalidated;
    private final ReentrantReadWriteLock mNativeStateLock;
    private NodesManager mNodesManager;
    private final NativeProxy$mountListener$1 mountListener;

    /* JADX INFO: renamed from: mountingManager$delegate, reason: from kotlin metadata */
    private final Lazy mountingManager;
    private final PseudoSelectorManager pseudoSelectorManager;
    private final ReanimatedSensorContainer reanimatedSensorContainer;
    private boolean slowAnimationsEnabled;

    /* JADX INFO: renamed from: updatePropsSynchronouslyMethod$delegate, reason: from kotlin metadata */
    private final Lazy updatePropsSynchronouslyMethod;

    /* JADX INFO: renamed from: com.swmansion.reanimated.NativeProxy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends yk2 implements pj2 {
        public AnonymousClass1(Object obj) {
            super(0, obj, NativeProxy.class, "getAnimationTimestamp", "getAnimationTimestamp()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: from bridge method before code generation */
        public final Long m47invoke() {
            return Long.valueOf(((NativeProxy) ((hb0) this).receiver).getAnimationTimestamp());
        }
    }

    static {
        SoLoader.m("reanimated");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.swmansion.reanimated.NativeProxy$mountListener$1] */
    public NativeProxy(ReactApplicationContext reactApplicationContext, NodesManager nodesManager) {
        reactApplicationContext.getClass();
        nodesManager.getClass();
        this.firstUptime = SystemClock.uptimeMillis();
        this.animationsDragFactor = 10;
        this.mInvalidated = new AtomicBoolean(false);
        this.mNativeStateLock = new ReentrantReadWriteLock();
        this.mountListener = new UIManagerListener() { // from class: com.swmansion.reanimated.NativeProxy$mountListener$1
            public void didDispatchMountItems(UIManager uiManager) {
                uiManager.getClass();
            }

            public void didMountItems(UIManager uiManager) {
                uiManager.getClass();
                NativeProxy nativeProxy = this.this$0;
                ReentrantReadWriteLock.ReadLock lock = nativeProxy.mNativeStateLock.readLock();
                if (lock.tryLock()) {
                    try {
                        if (nativeProxy.mInvalidated.get()) {
                            return;
                        }
                        nativeProxy.rewriteSynchronousProps();
                    } finally {
                        lock.unlock();
                    }
                }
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
        this.mountingManager = new z47(new gk4(this, 0));
        this.updatePropsSynchronouslyMethod = new z47(new gk4(this, 1));
        this.getViewExistsMethod = new z47(new gk4(this, 2));
        reactApplicationContext.assertOnJSQueueThread();
        WeakReference<ReactApplicationContext> weakReference = new WeakReference<>(reactApplicationContext);
        this.mContext = weakReference;
        this.reanimatedSensorContainer = new ReanimatedSensorContainer(weakReference);
        this.keyboardAnimationManager = new KeyboardAnimationManager(weakReference);
        addDevMenuOption();
        try {
            rj5 rj5Var = RNGestureHandlerModule.Companion;
            if (reactApplicationContext.getNativeModule(RNGestureHandlerModule.class) != null) {
                throw new ClassCastException();
            }
        } catch (ClassCastException | ClassNotFoundException unused) {
        }
        this.mNodesManager = nodesManager;
        UIManager uIManagerT = t73.t(reactApplicationContext);
        uIManagerT.getClass();
        FabricUIManager fabricUIManager = (FabricUIManager) uIManagerT;
        this.mFabricUIManager = fabricUIManager;
        this.pseudoSelectorManager = new PseudoSelectorManager(fabricUIManager, this.mContext);
        this.cssPlatformTransitionsManager = new CSSPlatformTransitionsManager(fabricUIManager, this.mContext, new AnonymousClass1(this));
        CallInvokerHolder jSCallInvokerHolder = reactApplicationContext.getJSCallInvokerHolder();
        jSCallInvokerHolder.getClass();
        JavaScriptContextHolder javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder();
        javaScriptContextHolder.getClass();
        this.mHybridData = initHybrid(javaScriptContextHolder.get(), (CallInvokerHolderImpl) jSCallInvokerHolder, fabricUIManager);
        if (hasSynchronousWritesTracker()) {
            fabricUIManager.addUIManagerEventListener(this.mountListener);
        }
    }

    private final void addDevMenuOption() {
        ReactApplicationContext reactApplicationContext = this.mContext.get();
        reactApplicationContext.getClass();
        DevMenuUtils.addDevMenuOption(reactApplicationContext, new jf4(5, this));
    }

    private final Method getGetViewExistsMethod() {
        return (Method) this.getViewExistsMethod.getValue();
    }

    private final Object getMountingManager() {
        Object value = this.mountingManager.getValue();
        value.getClass();
        return value;
    }

    private final Method getUpdatePropsSynchronouslyMethod() {
        return (Method) this.updatePropsSynchronouslyMethod.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method getViewExistsMethod_delegate$lambda$12(NativeProxy nativeProxy) {
        Object z46Var;
        try {
            z46Var = nativeProxy.getMountingManager().getClass().getMethod("getViewExists", Integer.TYPE);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        return (Method) z46Var;
    }

    private final native boolean hasSynchronousWritesTracker();

    private final <T> T ifNotInvalidated(T fallback, pj2 block) {
        ReentrantReadWriteLock.ReadLock lock = this.mNativeStateLock.readLock();
        if (!lock.tryLock()) {
            return fallback;
        }
        try {
            return this.mInvalidated.get() ? fallback : (T) block.invoke();
        } finally {
            lock.unlock();
        }
    }

    private final native HybridData initHybrid(long jsContext, CallInvokerHolderImpl jsCallInvokerHolder, FabricUIManager fabricUIManager);

    private final native void invalidateCpp();

    private final native boolean isAnyHandlerWaitingForEventCpp(String eventName, int emitterReactTag);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object mountingManager_delegate$lambda$7(NativeProxy nativeProxy) throws NoSuchFieldException {
        Field declaredField = FabricUIManager.class.getDeclaredField("mMountingManager");
        declaredField.setAccessible(true);
        return declaredField.get(nativeProxy.mFabricUIManager);
    }

    private final native void performNonLayoutOperationsCpp();

    private final native void performOperationsCpp();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean registerEventHandler$lambda$14(NativeProxy nativeProxy) {
        NodesManager nodesManager = nativeProxy.mNodesManager;
        nodesManager.getClass();
        return nodesManager.isInDrawPass$react_native_reanimated_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerEventHandler$lambda$15(NativeProxy nativeProxy, pj2 pj2Var) {
        pj2Var.getClass();
        ReentrantReadWriteLock.ReadLock lock = nativeProxy.mNativeStateLock.readLock();
        if (lock.tryLock()) {
            try {
                if (!nativeProxy.mInvalidated.get()) {
                    pj2Var.invoke();
                }
            } finally {
                lock.unlock();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void rewriteSynchronousProps();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synchronouslyUpdateUIProps$lambda$13(NativeProxy nativeProxy, int i, JavaOnlyMap javaOnlyMap) {
        javaOnlyMap.getClass();
        try {
            Method getViewExistsMethod = nativeProxy.getGetViewExistsMethod();
            if (getViewExistsMethod != null ? t73.d(getViewExistsMethod.invoke(nativeProxy.getMountingManager(), Integer.valueOf(i)), Boolean.FALSE) : false) {
                return Unit.INSTANCE;
            }
            nativeProxy.getUpdatePropsSynchronouslyMethod().invoke(nativeProxy.getMountingManager(), Integer.valueOf(i), javaOnlyMap);
            return Unit.INSTANCE;
        } catch (Exception e) {
            Throwable e2 = e;
            Throwable cause = e2.getCause();
            if (cause != null) {
                e2 = cause;
            }
            Log.w(ExtraWindowObserverBridge.TAG, "synchronouslyUpdateUIProps failed for tag " + i + ": " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleSlowAnimations() {
        boolean z = this.slowAnimationsEnabled;
        this.slowAnimationsEnabled = !z;
        if (!z) {
            this.firstUptime = SystemClock.uptimeMillis();
        }
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        nodesManager.enableSlowAnimations(this.slowAnimationsEnabled, this.animationsDragFactor);
        this.cssPlatformTransitionsManager.enableSlowAnimations(this.slowAnimationsEnabled, this.animationsDragFactor);
        ReentrantReadWriteLock.ReadLock lock = this.mNativeStateLock.readLock();
        if (lock.tryLock()) {
            try {
                if (this.mInvalidated.get()) {
                    return;
                }
                toggleSlowAnimationsOnUIRuntime();
            } finally {
                lock.unlock();
            }
        }
    }

    private final native void toggleSlowAnimationsOnUIRuntime();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method updatePropsSynchronouslyMethod_delegate$lambda$10(NativeProxy nativeProxy) {
        Method[] methods = nativeProxy.getMountingManager().getClass().getMethods();
        methods.getClass();
        for (Method method : methods) {
            String name = method.getName();
            name.getClass();
            if (u17.h0(name, "updatePropsSynchronously", false) && method.getParameterTypes().length == 2) {
                method.setAccessible(true);
                return method;
            }
        }
        a66.k("Array contains no element matching the predicate.");
        return null;
    }

    public final void attachPseudoSelector(int tag, int selector, PseudoSelectorCallback callback) {
        callback.getClass();
        this.pseudoSelectorManager.attach(tag, selector, callback);
    }

    public final void checkCppVersion() {
        if (this.cppVersion == null) {
            of7.n("[Reanimated] Java side failed to resolve C++ code version. See https://docs.swmansion.com/react-native-reanimated/docs/guides/troubleshooting#java-side-failed-to-resolve-c-code-version for more information.");
            return;
        }
        String reanimatedJavaVersion = getReanimatedJavaVersion();
        if (t73.d(this.cppVersion, reanimatedJavaVersion)) {
            return;
        }
        of7.n(dr0.k("[Reanimated] Mismatch between Java code version and C++ code version (", reanimatedJavaVersion, " vs. ", this.cppVersion, " respectively). See https://docs.swmansion.com/react-native-reanimated/docs/guides/troubleshooting#mismatch-between-java-code-version-and-c-code-version for more information."));
    }

    public final boolean cssAnimateTransition(int viewTag, int propertyId, double fromValue, double toValue, double durationMs, double startTimestampMs, int easingId, boolean persistent) {
        return this.cssPlatformTransitionsManager.animateTransition(viewTag, propertyId, fromValue, toValue, durationMs, startTimestampMs, easingId, persistent);
    }

    public final void cssDefineEasing(int easingId, int easingType, float[] easingPointsX, float[] easingPointsY) {
        easingPointsX.getClass();
        easingPointsY.getClass();
        this.cssPlatformTransitionsManager.defineEasing(easingId, easingType, easingPointsX, easingPointsY);
    }

    public final void cssRemoveTransition(int viewTag, int propertyId) {
        this.cssPlatformTransitionsManager.removeTransition(viewTag, propertyId);
    }

    public final void cssUndefineEasing(int easingId) {
        this.cssPlatformTransitionsManager.undefineEasing(easingId);
    }

    public final void detachPseudoSelector(int tag, int selector) {
        this.pseudoSelectorManager.detach(tag, selector);
    }

    public final long getAnimationTimestamp() {
        if (!this.slowAnimationsEnabled) {
            return SystemClock.uptimeMillis();
        }
        return ((SystemClock.uptimeMillis() - this.firstUptime) / ((long) this.animationsDragFactor)) + this.firstUptime;
    }

    public final String getCppVersion() {
        return this.cppVersion;
    }

    /* JADX INFO: renamed from: getHybridData, reason: from getter */
    public final HybridData getMHybridData() {
        return this.mHybridData;
    }

    public final boolean getIsReducedMotion() {
        ReactApplicationContext reactApplicationContext = this.mContext.get();
        reactApplicationContext.getClass();
        ContentResolver contentResolver = reactApplicationContext.getContentResolver();
        contentResolver.getClass();
        String string = Settings.Global.getString(contentResolver, "transition_animation_scale");
        return (string != null ? Float.parseFloat(string) : 1.0f) == 0.0f;
    }

    public final WeakReference<ReactApplicationContext> getMContext() {
        return this.mContext;
    }

    public final FabricUIManager getMFabricUIManager() {
        return this.mFabricUIManager;
    }

    public final NodesManager getMNodesManager() {
        return this.mNodesManager;
    }

    public final String getReanimatedJavaVersion() {
        return BuildConfig.REANIMATED_VERSION_JAVA;
    }

    public final native void installJSIBindings();

    public final void invalidate() {
        if (this.mInvalidated.getAndSet(true)) {
            return;
        }
        this.mFabricUIManager.removeUIManagerEventListener(this.mountListener);
        this.pseudoSelectorManager.invalidate();
        this.cssPlatformTransitionsManager.invalidate();
        ReentrantReadWriteLock reentrantReadWriteLock = this.mNativeStateLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.mHybridData.isValid()) {
                invalidateCpp();
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final boolean isAnyHandlerWaitingForEvent(String eventName, int emitterReactTag) {
        eventName.getClass();
        ReentrantReadWriteLock.ReadLock lock = this.mNativeStateLock.readLock();
        if (!lock.tryLock()) {
            return false;
        }
        try {
            if (this.mInvalidated.get()) {
                return false;
            }
            return isAnyHandlerWaitingForEventCpp(eventName, emitterReactTag);
        } finally {
            lock.unlock();
        }
    }

    public final void maybeFlushUIUpdatesQueue() {
        UiThreadUtil.assertOnUiThread();
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        if (nodesManager.isAnimationRunning()) {
            return;
        }
        NodesManager nodesManager2 = this.mNodesManager;
        nodesManager2.getClass();
        nodesManager2.performOperationsRespectingDrawPass$react_native_reanimated_release();
    }

    public final void performNonLayoutOperations() {
        ReentrantReadWriteLock.ReadLock lock = this.mNativeStateLock.readLock();
        if (lock.tryLock()) {
            try {
                if (this.mInvalidated.get()) {
                    return;
                }
                performNonLayoutOperationsCpp();
            } finally {
                lock.unlock();
            }
        }
    }

    public final void performOperations() {
        ReentrantReadWriteLock.ReadLock lock = this.mNativeStateLock.readLock();
        if (lock.tryLock()) {
            try {
                if (this.mInvalidated.get()) {
                    return;
                }
                performOperationsCpp();
            } finally {
                lock.unlock();
            }
        }
    }

    public final boolean preserveMountedTags(int[] tags) {
        tags.getClass();
        if (!UiThreadUtil.isOnUiThread()) {
            return false;
        }
        int length = tags.length;
        for (int i = 0; i < length; i++) {
            try {
                if (this.mFabricUIManager.resolveView(tags[i]) == null) {
                    tags[i] = -1;
                }
            } catch (bz2 unused) {
                tags[i] = -1;
            }
        }
        return true;
    }

    public final void registerEventHandler(EventHandler handler) {
        handler.getClass();
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        handler.setMCustomEventNamesResolver(nodesManager.getMCustomEventNamesResolver());
        handler.setInDrawPassProvider$react_native_reanimated_release(new gk4(this, 3));
        handler.setNativeCallGuard$react_native_reanimated_release(new i1(15, this));
        NodesManager nodesManager2 = this.mNodesManager;
        nodesManager2.getClass();
        nodesManager2.registerEventHandler(handler);
    }

    public final int registerSensor(int sensorType, int interval, SensorSetter setter) {
        setter.getClass();
        return this.reanimatedSensorContainer.registerSensor(ReanimatedSensorType.INSTANCE.getInstanceById(sensorType), interval, setter);
    }

    public final void requestRender(final AnimationFrameCallback callback) {
        callback.getClass();
        NodesManager.OnAnimationFrame onAnimationFrame = new NodesManager.OnAnimationFrame() { // from class: com.swmansion.reanimated.NativeProxy$requestRender$guardedCallback$1
            @Override // com.swmansion.reanimated.NodesManager.OnAnimationFrame
            public void onAnimationFrame(double timestampMs) {
                NativeProxy nativeProxy = this.this$0;
                AnimationFrameCallback animationFrameCallback = callback;
                ReentrantReadWriteLock.ReadLock lock = nativeProxy.mNativeStateLock.readLock();
                if (lock.tryLock()) {
                    try {
                        if (nativeProxy.mInvalidated.get()) {
                            return;
                        }
                        animationFrameCallback.onAnimationFrame(timestampMs);
                    } finally {
                        lock.unlock();
                    }
                }
            }
        };
        UiThreadUtil.assertOnUiThread();
        NodesManager nodesManager = this.mNodesManager;
        nodesManager.getClass();
        nodesManager.postOnAnimation(onAnimationFrame);
    }

    public final void setCppVersion(String str) {
        this.cppVersion = str;
    }

    public final void setMNodesManager(NodesManager nodesManager) {
        this.mNodesManager = nodesManager;
    }

    public final int subscribeForKeyboardEvents(KeyboardWorkletWrapper keyboardWorkletWrapper, boolean isStatusBarTranslucent, boolean isNavigationBarTranslucent) {
        keyboardWorkletWrapper.getClass();
        return this.keyboardAnimationManager.subscribeForKeyboardUpdates(keyboardWorkletWrapper, isStatusBarTranslucent, isNavigationBarTranslucent);
    }

    public final void synchronouslyUpdateUIProps(int[] intBuffer, double[] doubleBuffer) {
        intBuffer.getClass();
        doubleBuffer.getClass();
        this.cssPlatformTransitionsManager.onPropsWrittenSynchronously();
        SynchronousPropsBufferParser.INSTANCE.parse(intBuffer, doubleBuffer, new l82(3, this));
    }

    public final void unregisterSensor(int sensorId) {
        this.reanimatedSensorContainer.unregisterSensor(sensorId);
    }

    public final void unsubscribeFromKeyboardEvents(int listenerId) {
        this.keyboardAnimationManager.unsubscribeFromKeyboardUpdates(listenerId);
    }

    public static /* synthetic */ void getCppVersion$annotations() {
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    private static /* synthetic */ void getMountListener$annotations() {
    }

    public final void setGestureState(int handlerTag, int newState) {
    }
}
