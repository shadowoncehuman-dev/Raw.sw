package com.facebook.react.fabric.mounting;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewManager;
import defpackage.a66;
import defpackage.ak4;
import defpackage.bs5;
import defpackage.bv0;
import defpackage.bz2;
import defpackage.c82;
import defpackage.g14;
import defpackage.u53;
import defpackage.xq7;
import defpackage.zz6;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 ©\u00012\u00020\u0001:\u0006ª\u0001«\u0001©\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0002H\u0007¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0002H\u0007¢\u0006\u0004\b%\u0010$J" +
    "C\u00102\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0017H\u0001¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b5\u00104J\u001d\u00106\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b6\u00104J)\u00109\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u000107H\u0007¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010<H\u0007¢\u0006\u0004\b>\u0010?J'\u0010>\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010;\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010@J\u001d\u0010B\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\u0002¢\u0006\u0004\bB\u0010CJO\u0010J\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00022\u0006\u0010H\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u0002H\u0007¢\u0006\u0004\bJ\u0010KJ7\u0010P\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010L\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u0002H\u0007¢\u0006\u0004\bP\u0010QJ7\u0010V\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u00022\u0006\u0010S\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u00022\u0006\u0010U\u001a\u00020\u0002H\u0007¢\u0006\u0004\bV\u0010QJ!\u0010W\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\b\u0010,\u001a\u0004" +
    "\u0018\u00010+H\u0007¢\u0006\u0004\bW\u0010XJ\u001f\u0010\\\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020-H\u0001¢\u0006\u0004\bZ\u0010[J'\u0010_\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010]\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\u0017H\u0007¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0002H\u0007¢\u0006\u0004\ba\u0010bJ9\u0010c\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010/\u001a\u00020\u0017H\u0007¢\u0006\u0004\bc\u0010dJ\u0019\u0010g\u001a\u0004\u0018\u00010-2\u0006\u0010(\u001a\u00020\u0002H\u0001¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0002H\u0007¢\u0006\u0004\bh\u0010iJ\u001f\u0010l\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010k\u001a\u00020jH\u0007¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u0013¢\u0006\u0004\bn\u0010 JA\u0010w\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010o\u001a\u00020&2\u0006\u0010p\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u00010q2\u0006\u0010r\u001a\u00020\u00022\u0006\u0010t\u001a\u00020sH\u0001¢\u0006\u0004\bu\u0010vJ\u0015\u0010x\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\bx\u0010bJ\u0015\u0010y\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\by\u0010bJ\u000f\u0010z\u001a\u00020\u0013H\u0003¢\u0006\u0004\bz\u0010 JC\u0010{\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0017H\u0003¢\u0006\u0004\b{\u00101J'\u00106\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\u0006\u0010|\u001a\u00020\u0017H\u0003¢\u0006\u0004\b6\u0010}J\u001a\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020~H\u0003¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c" +
    "\u0010\u0082\u0001\u001a\u0004\u0018\u00010~2\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u0088\u0001\u0010\u008a\u0001R*\u0010\u008b\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0089\u0001\u001a\u0006\b\u008b\u0001\u0010\u008a\u0001R.\u0010\u008c\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0005\u0010\u0099\u0001R\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u009a\u0001R+\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u0003\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u000e\n\u0005\b\t\u0010\u009c\u0001\u0012\u0005\b\u009d\u0001\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000b\u0010\u009e\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u009f" +
    "\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010¡\u0001R\u001e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001R\"\u0010¥\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R+\u0010¨\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010§\u00010¤\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010¦\u0001¨\u0006¬\u0001"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager;", "", "", "surfaceId", "Lu93;", "jsResponderHandler", "Lgx7;", "viewManagerRegistry", "Lcom/facebook/react/uimanager/RootViewManager;", "rootViewManager", "Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "mountItemExecutor", "Lz97;", "reactContext", "<init>", "(ILu93;Lgx7;Lcom/facebook/react/uimanager/RootViewManager;Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;Lz97;)V", "Landroid/view/View;", "rootView", "themedReactContext", "", "attachRootView", "(Landroid/view/View;Lz97;)V", "tag", "", "getViewExists", "(I)Z", "Lcom/facebook/react/fabric/mounting/mountitems/MountItem;", "item", "scheduleMountItemOnViewAttach$ReactAndroid", "(Lcom/facebook/react/fabric/mounting/mountitems/MountItem;)V", "scheduleMountItemOnViewAttach", "stopSurface", "()V", "parentTag", "index", "addViewAt", "(III)V", "removeViewAt", "", "componentName", "reactTag", "Lcom/facebook/react/bridge/ReadableMap;", "props", "Lzz6;", "stateWrapper", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "eventEmitterWrapper", "isLayoutable", "createView$ReactAndroid", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;Lzz6;Lcom/facebook/react/fabric/events/EventEmitterWrapper;Z)V", "createView", "storeSynchronousMountPropsOverride", "(ILcom/facebook/react/bridge/ReadableMap;)V", "updatePropsSynchronously", "updateProps", "Lg14;", "params", "experimental_prefetchResources", "(ILjava/lang/String;Lg14;)V",
    "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "commandArgs", "receiveCommand", "(IILcom/facebook/react/bridge/ReadableArray;)V", "(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "eventType", "sendAccessibilityEvent", "(II)V", "x", "y", "width", "height", "displayType", "layoutDirection", "updateLayout", "(IIIIIIII)V", "left", "top", "right", "bottom", "updatePadding", "(IIIII)V", "overflowInsetLeft", "overflowInsetTop", "overflowInsetRight", "overflowInsetBottom", "updateOverflowInset", "updateState", "(ILzz6;)V", "eventEmitter", "updateEventEmitter$ReactAndroid", "(ILcom/facebook/react/fabric/events/EventEmitterWrapper;)V", "updateEventEmitter", "initialReactTag", "blockNativeResponder", "setJSResponder", "(IIZ)V", "deleteView", "(I)V", "preallocateView", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;Lzz6;Z)V", "getEventEmitter$ReactAndroid", "(I)Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "getEventEmitter", "getView", "(I)Landroid/view/View;", "Landroid/graphics/Bitmap;", "bitmap", "applyViewSnapshot", "(ILandroid/graphics/Bitmap;)V", "printSurfaceState", "eventName", "canCoalesceEvent", "Lcom/facebook/react/bridge/WritableMap;", "eventCategory", "", "eventTimestamp", "dispatchEvent$ReactAndroid", "(ILjava/lang/String;ZLcom/facebook/react/bridge/WritableMap;IJ)V", "dispatchEvent", "markActiveTouchForTag", "sweepActiveTouchForTag", "executeMountItemsOnViewAttach", "createViewUnsafe", "shouldSkipSynchronousMountPropsOverride", "(ILcom/facebook/react/bridge/ReadableMap;Z)V", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "viewState", "onViewStateDeleted", "(Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;)V", "getNullableViewState", "(I)Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "I", "getSurfaceId", "()I", "value", "isStopped", "Z", "()Z", "isRootViewAttached", "context", "Lz97;", "getContext", "()Lz97;", "Lfi4;", "tagToViewState", "Lfi4;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
    "registryLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/Queue;", "onViewAttachMountItems", "Ljava/util/Queue;", "Lu93;", "Lgx7;", "Lcom/facebook/react/uimanager/ViewManager;", "Lcom/facebook/react/uimanager/ViewManager;", "getRootViewManager$annotations", "Lcom/facebook/react/fabric/mounting/MountingManager$MountItemExecutor;", "", "erroneouslyReaddedReactTags", "Ljava/util/Set;", "viewsWithActiveTouches", "viewsToDeleteAfterTouchFinishes", "Lrt6;", "tagSetForStoppedSurface", "Lrt6;", "", "tagToSynchronousMountProps", "Companion", "ViewState", "PendingViewEvent", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class SurfaceMountingManager {
    private static final String PROP_OPACITY = "opacity";
    private static final String PROP_TRANSFORM = "transform";
    private z97 context;
    private final Set<Integer> erroneouslyReaddedReactTags;
    private volatile boolean isRootViewAttached;
    private volatile boolean isStopped;
    private u93 jsResponderHandler;
    private MountingManager.MountItemExecutor mountItemExecutor;
    private final Queue<MountItem> onViewAttachMountItems;
    private final ReentrantReadWriteLock registryLock;
    private ViewManager<View, ?> rootViewManager;
    private final int surfaceId;
    private rt6 tagSetForStoppedSurface;
    private final rt6 tagToSynchronousMountProps;
    private final fi4 tagToViewState;
    private final gx7 viewManagerRegistry;
    private final Set<Integer> viewsToDeleteAfterTouchFinishes;
    private final Set<Integer> viewsWithActiveTouches;
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "SurfaceMountingManager";
    private static final boolean SHOW_CHANGED_VIEW_HIERARCHIES = false;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$PendingViewEvent;", "", "eventName", "", "params", "Lcom/facebook/react/bridge/WritableMap;", "eventCategory", "", "canCoalesceEvent", "", "eventTimestamp", "", "<init>", "(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;IZJ)V", "dispatch", "", "eventEmitter", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class PendingViewEvent {
        private final boolean canCoalesceEvent;
        private final int eventCategory;
        private final String eventName;
        private final long eventTimestamp;
        private final WritableMap params;

        public PendingViewEvent(String str, WritableMap writableMap, int i, boolean z, long j) {
            str.getClass();
            this.eventName = str;
            this.params = writableMap;
            this.eventCategory = i;
            this.canCoalesceEvent = z;
            this.eventTimestamp = j;
        }

        public final void dispatch(EventEmitterWrapper eventEmitter) {
            eventEmitter.getClass();
            boolean z = this.canCoalesceEvent;
            String str = this.eventName;
            if (z) {
                eventEmitter.dispatchUnique(str, this.params, this.eventTimestamp);
            } else {
                eventEmitter.dispatch(str, this.params, this.eventCategory, this.eventTimestamp);
            }
        }
    }

    public SurfaceMountingManager(int i, u93 u93Var, gx7 gx7Var, RootViewManager rootViewManager, MountingManager.MountItemExecutor mountItemExecutor, z97 z97Var) {
        u93Var.getClass();
        gx7Var.getClass();
        rootViewManager.getClass();
        mountItemExecutor.getClass();
        z97Var.getClass();
        this.surfaceId = i;
        this.context = z97Var;
        fi4 fi4Var = new fi4();
        fi4Var.a = qs5.d;
        fi4Var.b = n63.a;
        fi4Var.c = u53.e;
        fi4Var.d(6);
        this.tagToViewState = fi4Var;
        this.registryLock = new ReentrantReadWriteLock();
        this.onViewAttachMountItems = new ArrayDeque();
        this.jsResponderHandler = u93Var;
        this.viewManagerRegistry = gx7Var;
        this.rootViewManager = rootViewManager;
        this.mountItemExecutor = mountItemExecutor;
        this.erroneouslyReaddedReactTags = new HashSet();
        this.viewsWithActiveTouches = new HashSet();
        this.viewsToDeleteAfterTouchFinishes = new HashSet();
        this.tagToSynchronousMountProps = new rt6(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addViewAt$lambda$10(int i, int i2, int i3, View view) {
        String str = TAG;
        StringBuilder sbN = dr0.n(i, "addViewAt: [", i2, "] -> [", "] idx: ");
        sbN.append(i3);
        sbN.append(" AFTER");
        g12.g(str, sbN.toString());
        Companion.logViewHierarchy((ViewGroup) view, false);
    }

    private final void createViewUnsafe(String componentName, int reactTag, ReadableMap props, zz6 stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean isLayoutable) {
        Trace.beginSection(xq7.V("SurfaceMountingManager::createViewUnsafe(" + componentName + ")"));
        try {
            ot5 ot5Var = new ot5(props);
            ViewState viewState = new ViewState(reactTag, null, null, false, 14, null);
            viewState.setCurrentProps(ot5Var);
            viewState.setStateWrapper(stateWrapper);
            viewState.setEventEmitter(eventEmitterWrapper);
            ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                this.tagToViewState.f(reactTag, viewState);
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                if (isLayoutable) {
                    gx7 gx7Var = this.viewManagerRegistry;
                    ViewManager viewManagerA = gx7Var != null ? gx7Var.a(componentName) : null;
                    viewManagerA.getClass();
                    z97 z97Var = this.context;
                    if (z97Var == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    u93 u93Var = this.jsResponderHandler;
                    ViewManager viewManager = viewManagerA;
                    viewState.setView(viewManager.createView(reactTag, z97Var, ot5Var, stateWrapper, u93Var));
                    viewState.setViewManager(viewManager);
                }
                Trace.endSection();
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeMountItemsOnViewAttach() {
        MountingManager.MountItemExecutor mountItemExecutor = this.mountItemExecutor;
        if (mountItemExecutor != null) {
            mountItemExecutor.executeItems(this.onViewAttachMountItems);
        } else {
            a66.m("Required value was null.");
        }
    }

    private final ViewState getNullableViewState(int reactTag) {
        ReentrantReadWriteLock.ReadLock lock = this.registryLock.readLock();
        lock.lock();
        try {
            return (ViewState) this.tagToViewState.c(reactTag);
        } finally {
            lock.unlock();
        }
    }

    private final void onViewStateDeleted(ViewState viewState) {
        zz6 stateWrapper = viewState.getStateWrapper();
        if (stateWrapper != null) {
            stateWrapper.destroyState();
        }
        viewState.setStateWrapper(null);
        EventEmitterWrapper eventEmitter = viewState.getEventEmitter();
        if (eventEmitter != null) {
            eventEmitter.destroy();
        }
        viewState.setEventEmitter(null);
        ViewManager<View, ?> viewManager = viewState.getViewManager();
        if (viewState.getIsRoot() || viewManager == null) {
            return;
        }
        View view = viewState.getView();
        if (view != null) {
            viewManager.onDropViewInstance(view);
        } else {
            a66.m("Required value was null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeViewAt$lambda$12(int i, int i2, wx5 wx5Var, View view) {
        String str = TAG;
        int i3 = wx5Var.x;
        StringBuilder sbN = dr0.n(i, "removeViewAt: [", i2, "] -> [", "] idx: ");
        sbN.append(i3);
        sbN.append(" AFTER");
        g12.g(str, sbN.toString());
        Companion.logViewHierarchy((ViewGroup) view, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:85:0x0190 */
    public static final void stopSurface$lambda$7(SurfaceMountingManager surfaceMountingManager) throws Throwable {
        Throwable th;
        int i;
        ReentrantReadWriteLock.WriteLock writeLock;
        int i2;
        int i3;
        long j;
        gx7 gx7Var;
        ArrayList arrayList;
        if (ak4.c.enableViewRecycling() && (gx7Var = surfaceMountingManager.viewManagerRegistry) != null) {
            int i4 = surfaceMountingManager.surfaceId;
            synchronized (gx7Var) {
                arrayList = new ArrayList(gx7Var.x.values());
            }
            fx7 fx7Var = new fx7(i4, arrayList);
            if (UiThreadUtil.isOnUiThread()) {
                fx7Var.invoke();
            } else {
                UiThreadUtil.runOnUiThread(new ex7(2, fx7Var));
            }
        }
        rt6 rt6Var = new rt6(0);
        surfaceMountingManager.tagSetForStoppedSurface = rt6Var;
        ReentrantReadWriteLock reentrantReadWriteLock = surfaceMountingManager.registryLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i5 = 0; i5 < readHoldCount; i5++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock.writeLock();
        writeLock2.lock();
        try {
            ArrayList arrayList2 = new ArrayList(surfaceMountingManager.tagToViewState.e);
            fi4 fi4Var = surfaceMountingManager.tagToViewState;
            int[] iArr = fi4Var.b;
            Object[] objArr = fi4Var.c;
            long[] jArr = fi4Var.a;
            int length = jArr.length - 2;
            try {
                if (length >= 0) {
                    int i6 = 0;
                    long j2 = 255;
                    while (true) {
                        try {
                            long j3 = jArr[i6];
                            i3 = 7;
                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                j = j2;
                                int i9 = 0;
                                while (i9 < i8) {
                                    if ((j3 & j) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        int i11 = iArr[i10];
                                        ViewState viewState = (ViewState) objArr[i10];
                                        SurfaceMountingManagerKt.set(rt6Var, i11, surfaceMountingManager);
                                        arrayList2.add(viewState);
                                    }
                                    j3 >>= i7;
                                    i9++;
                                    i7 = i7;
                                    writeLock2 = writeLock2;
                                }
                                writeLock = writeLock2;
                                if (i8 != i7) {
                                    break;
                                }
                            } else {
                                writeLock = writeLock2;
                                j = j2;
                            }
                            if (i6 == length) {
                                break;
                            }
                            i6++;
                            j2 = j;
                            writeLock2 = writeLock;
                        } catch (Throwable th2) {
                            th = th2;
                            writeLock = writeLock2;
                            i = 0;
                            for (i2 = i; i2 < readHoldCount; i2++) {
                                lock.lock();
                            }
                            writeLock.unlock();
                            throw th;
                        }
                    }
                } else {
                    writeLock = writeLock2;
                    i3 = 7;
                    j = 255;
                }
                fi4 fi4Var2 = surfaceMountingManager.tagToViewState;
                try {
                    fi4Var2.e = 0;
                    long[] jArr2 = fi4Var2.a;
                    if (jArr2 != qs5.d) {
                        zk.a0(jArr2);
                        long[] jArr3 = fi4Var2.a;
                        int i12 = fi4Var2.d;
                        int i13 = i12 >> 3;
                        long j4 = j << ((i12 & 7) << 3);
                        jArr3[i13] = (jArr3[i13] & (~j4)) | j4;
                    }
                    i = 0;
                    try {
                        zk.Z(fi4Var2.c, null, 0, fi4Var2.d);
                        int i14 = fi4Var2.d;
                        fi4Var2.f = (i14 == i3 ? 6 : i14 - (i14 / 8)) - fi4Var2.e;
                        for (int i15 = 0; i15 < readHoldCount; i15++) {
                            lock.lock();
                        }
                        writeLock.unlock();
                        Iterator it = arrayList2.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            surfaceMountingManager.onViewStateDeleted((ViewState) next);
                        }
                        surfaceMountingManager.jsResponderHandler = null;
                        surfaceMountingManager.rootViewManager = null;
                        surfaceMountingManager.mountItemExecutor = null;
                        surfaceMountingManager.context = null;
                        surfaceMountingManager.onViewAttachMountItems.clear();
                        rt6 rt6Var2 = surfaceMountingManager.tagToSynchronousMountProps;
                        int i16 = rt6Var2.A;
                        Object[] objArr2 = rt6Var2.z;
                        for (int i17 = 0; i17 < i16; i17++) {
                            objArr2[i17] = null;
                        }
                        rt6Var2.A = 0;
                        rt6Var2.x = false;
                        g12.g(TAG, "Surface [" + surfaceMountingManager.surfaceId + "] was stopped on SurfaceMountingManager.");
                    } catch (Throwable th3) {
                        th = th3;
                        while (i2 < readHoldCount) {
                            lock.lock();
                        }
                        writeLock.unlock();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = 0;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            i = 0;
            writeLock = writeLock2;
        }
    }

    private final void updateProps(int reactTag, ReadableMap props, boolean shouldSkipSynchronousMountPropsOverride) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for updateProps")));
            return;
        }
        if (ak4.c.overrideBySynchronousMountPropsAtMountingAndroid() && !shouldSkipSynchronousMountPropsOverride && this.tagToSynchronousMountProps.a(reactTag)) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.merge(props);
            Object objB = this.tagToSynchronousMountProps.b(reactTag);
            if (objB == null) {
                a66.m("Required value was null.");
                return;
            } else {
                Companion.overridePropsReadableMap((Map) objB, writableNativeMap);
                nullableViewState.setCurrentProps(new ot5(writableNativeMap));
            }
        } else {
            nullableViewState.setCurrentProps(new ot5(props));
        }
        View view = nullableViewState.getView();
        if (view == null) {
            return;
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager != null) {
            viewManager.updateProperties(view, nullableViewState.getCurrentProps());
        } else {
            a66.m("Required value was null.");
        }
    }

    public final void addViewAt(int parentTag, int tag, int index) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(parentTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag: [", parentTag, "] for addViewAt")));
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            of7.g(pa3.g(parentTag, "Unable to find parentView for tag "));
            return;
        }
        if (!(view instanceof ViewGroup)) {
            String simpleName = view.getClass().getSimpleName();
            StringBuilder sb = new StringBuilder("Unable to add a view into a non-ViewGroup ");
            sb.append(simpleName);
            sb.append(" when inserting [");
            sb.append(tag);
            sb.append("] into parent [");
            String strL = dr0.l(sb, parentTag, "]");
            g12.g(TAG, strL);
            a66.m(strL);
            return;
        }
        ViewState nullableViewState2 = getNullableViewState(tag);
        if (nullableViewState2 == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag: [", tag, "] for addViewAt")));
            return;
        }
        View view2 = nullableViewState2.getView();
        if (view2 == null) {
            throw new IllegalStateException(("Unable to find view for viewState " + nullableViewState2 + " and tag " + tag).toString());
        }
        boolean z = SHOW_CHANGED_VIEW_HIERARCHIES;
        if (z) {
            String str = TAG;
            StringBuilder sbN = dr0.n(tag, "addViewAt: [", parentTag, "] -> [", "] idx: ");
            sbN.append(index);
            sbN.append(" BEFORE");
            g12.g(str, sbN.toString());
            Companion.logViewHierarchy((ViewGroup) view, false);
        }
        ViewParent parent = view2.getParent();
        if (parent != null) {
            boolean z2 = parent instanceof ViewGroup;
            int id = z2 ? ((ViewGroup) parent).getId() : -1;
            String str2 = TAG;
            String simpleName2 = parent.getClass().getSimpleName();
            String simpleName3 = view2.getClass().getSimpleName();
            StringBuilder sbN2 = dr0.n(tag, "addViewAt: cannot insert view [", parentTag, "] into parent [", "]: View already has a parent: [");
            sbN2.append(id);
            sbN2.append("] Parent: ");
            sbN2.append(simpleName2);
            sbN2.append(" View: ");
            sbN2.append(simpleName3);
            ReactSoftExceptionLogger.logSoftException(str2, new IllegalStateException(sbN2.toString()));
            if (z2) {
                ((ViewGroup) parent).removeView(view2);
            }
            this.erroneouslyReaddedReactTags.add(Integer.valueOf(tag));
        }
        try {
            Companion.getViewGroupManager(nullableViewState).addView(view, view2, index);
            if (z) {
                UiThreadUtil.runOnUiThread(new d47(tag, parentTag, index, view));
            }
        } catch (IllegalStateException e) {
            StringBuilder sbN3 = dr0.n(tag, "addViewAt: failed to insert view [", parentTag, "] into parent [", "] at index ");
            sbN3.append(index);
            throw new IllegalStateException(sbN3.toString(), e);
        } catch (IndexOutOfBoundsException e2) {
            StringBuilder sbN4 = dr0.n(tag, "addViewAt: failed to insert view [", parentTag, "] into parent [", "] at index ");
            sbN4.append(index);
            throw new IllegalStateException(sbN4.toString(), e2);
        }
    }

    public final void applyViewSnapshot(int tag, Bitmap bitmap) {
        View view;
        bitmap.getClass();
        ViewState nullableViewState = getNullableViewState(tag);
        if (nullableViewState == null || (view = nullableViewState.getView()) == null) {
            return;
        }
        Resources resources = view.getResources();
        resources.getClass();
        view.setBackground(new BitmapDrawable(resources, bitmap));
    }

    public final void attachRootView(final View rootView, z97 themedReactContext) {
        rootView.getClass();
        themedReactContext.getClass();
        this.context = themedReactContext;
        if (this.isStopped) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to attach root view to a stopped surface"));
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            fi4 fi4Var = this.tagToViewState;
            int i3 = this.surfaceId;
            fi4Var.f(i3, new ViewState(i3, rootView, this.rootViewManager, true));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            final z97 z97Var = this.context;
            if (z97Var == null) {
                a66.m("Required value was null.");
                return;
            }
            GuardedRunnable guardedRunnable = new GuardedRunnable(z97Var) { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager$attachRootView$runnable$1
                @Override // com.facebook.react.bridge.GuardedRunnable
                public void runGuarded() {
                    if (this.this$0.getIsStopped()) {
                        return;
                    }
                    if (rootView.getId() == this.this$0.getSurfaceId()) {
                        ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new bz2(bv0.g("Race condition in addRootView detected. Trying to set an id of [", this.this$0.getSurfaceId(), "] on the RootView, but that id has already been set. ")));
                    } else if (rootView.getId() != -1) {
                        g12.g(SurfaceMountingManager.TAG, dr0.f(rootView.getId(), "Trying to add RootTag to RootView that already has a tag: existing tag: [", this.this$0.getSurfaceId(), "] new tag: [", "]"));
                        ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new bz2("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
                    }
                    rootView.setId(this.this$0.getSurfaceId());
                    View view = rootView;
                    if (view instanceof ps5) {
                        ((ps5) view).setRootViewTag(this.this$0.getSurfaceId());
                    }
                    this.this$0.executeMountItemsOnViewAttach();
                    this.this$0.isRootViewAttached = true;
                }
            };
            if (UiThreadUtil.isOnUiThread()) {
                guardedRunnable.run();
            } else {
                UiThreadUtil.runOnUiThread(guardedRunnable);
            }
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void createView$ReactAndroid(String componentName, int reactTag, ReadableMap props, zz6 stateWrapper, EventEmitterWrapper eventEmitterWrapper, boolean isLayoutable) {
        componentName.getClass();
        props.getClass();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if ((nullableViewState != null ? nullableViewState.getView() : null) != null) {
            return;
        }
        createViewUnsafe(componentName, reactTag, props, stateWrapper, eventEmitterWrapper, isLayoutable);
    }

    public final void deleteView(int reactTag) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        if (ak4.c.overrideBySynchronousMountPropsAtMountingAndroid() && this.tagToSynchronousMountProps.a(reactTag)) {
            rt6 rt6Var = this.tagToSynchronousMountProps;
            int iC = u53.c(rt6Var.A, reactTag, rt6Var.y);
            if (iC >= 0) {
                Object[] objArr = rt6Var.z;
                Object obj = objArr[iC];
                Object obj2 = eo7.d;
                if (obj != obj2) {
                    objArr[iC] = obj2;
                    rt6Var.x = true;
                }
            }
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for deleteView")));
            return;
        }
        if (this.viewsWithActiveTouches.contains(Integer.valueOf(reactTag))) {
            this.viewsToDeleteAfterTouchFinishes.add(Integer.valueOf(reactTag));
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            onViewStateDeleted(nullableViewState);
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void dispatchEvent$ReactAndroid(int reactTag, String eventName, boolean canCoalesceEvent, WritableMap params, int eventCategory, long eventTimestamp) {
        eventName.getClass();
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            String str = TAG;
            Integer numValueOf = Integer.valueOf(reactTag);
            g12.a.getClass();
            if (vo4.l(4)) {
                str.getClass();
                vo4.o(str, 4, g12.k("Unable to invoke event: %s for reactTag: %d", new Object[]{eventName, numValueOf}));
                return;
            }
            return;
        }
        EventEmitterWrapper eventEmitter = nullableViewState.getEventEmitter();
        if (eventEmitter == null) {
            synchronized (nullableViewState) {
                try {
                    eventEmitter = nullableViewState.getEventEmitter();
                    if (eventEmitter == null) {
                        Queue<PendingViewEvent> pendingEventQueue = nullableViewState.getPendingEventQueue();
                        if (pendingEventQueue == null) {
                            pendingEventQueue = new LinkedList<>();
                            nullableViewState.setPendingEventQueue(pendingEventQueue);
                        }
                        pendingEventQueue.add(new PendingViewEvent(eventName, params, eventCategory, canCoalesceEvent, eventTimestamp));
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        EventEmitterWrapper eventEmitterWrapper = eventEmitter;
        if (nullableViewState.getPendingEventQueue() != null) {
            synchronized (nullableViewState) {
            }
            nullableViewState.getPendingEventQueue();
        }
        if (canCoalesceEvent) {
            eventEmitterWrapper.dispatchUnique(eventName, params, eventTimestamp);
        } else {
            eventEmitterWrapper.dispatch(eventName, params, eventCategory, eventTimestamp);
        }
    }

    public final void experimental_prefetchResources(int surfaceId, String componentName, g14 params) {
        gx7 gx7Var;
        componentName.getClass();
        if (this.isStopped || (gx7Var = this.viewManagerRegistry) == null) {
            return;
        }
        ViewManager viewManagerA = gx7Var.a(componentName);
        z97 z97Var = this.context;
        if (z97Var != null) {
            viewManagerA.experimental_prefetchResources(surfaceId, z97Var, params);
        } else {
            a66.m("Required value was null.");
        }
    }

    public final z97 getContext() {
        return this.context;
    }

    public final EventEmitterWrapper getEventEmitter$ReactAndroid(int reactTag) {
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState != null) {
            return nullableViewState.getEventEmitter();
        }
        return null;
    }

    public final int getSurfaceId() {
        return this.surfaceId;
    }

    public final View getView(int reactTag) {
        View view;
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState != null && (view = nullableViewState.getView()) != null) {
            return view;
        }
        int i = this.surfaceId;
        boolean z = this.isStopped;
        boolean z2 = this.isRootViewAttached;
        StringBuilder sbN = dr0.n(reactTag, "Unable to find view for tag ", i, ". Surface ", " stopped: ");
        sbN.append(z);
        sbN.append(", rootViewAttached: ");
        sbN.append(z2);
        throw new bz2(sbN.toString());
    }

    public final boolean getViewExists(int tag) {
        rt6 rt6Var = this.tagSetForStoppedSurface;
        if (rt6Var != null && rt6Var.a(tag)) {
            return true;
        }
        ReentrantReadWriteLock.ReadLock lock = this.registryLock.readLock();
        lock.lock();
        try {
            return this.tagToViewState.a(tag);
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: isRootViewAttached, reason: from getter */
    public final boolean getIsRootViewAttached() {
        return this.isRootViewAttached;
    }

    /* JADX INFO: renamed from: isStopped, reason: from getter */
    public final boolean getIsStopped() {
        return this.isStopped;
    }

    public final void markActiveTouchForTag(int reactTag) {
        this.viewsWithActiveTouches.add(Integer.valueOf(reactTag));
    }

    public final void preallocateView(String componentName, int reactTag, ReadableMap props, zz6 stateWrapper, boolean isLayoutable) {
        componentName.getClass();
        props.getClass();
        UiThreadUtil.assertOnUiThread();
        if (!this.isStopped && getNullableViewState(reactTag) == null) {
            createViewUnsafe(componentName, reactTag, props, stateWrapper, null, isLayoutable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6 */
    public final void printSurfaceState() {
        g12.g(TAG, "Views created for surface " + this.surfaceId + ":");
        ReentrantReadWriteLock.ReadLock lock = this.registryLock.readLock();
        lock.lock();
        try {
            fi4 fi4Var = this.tagToViewState;
            Object[] objArr = fi4Var.c;
            long[] jArr = fi4Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8;
                        int i3 = 8 - ((~(i - length)) >>> 31);
                        int i4 = 0;
                        while (i4 < i3) {
                            if ((255 & j) < 128) {
                                ViewState viewState = (ViewState) objArr[(i << 3) + i4];
                                ViewManager<View, ?> viewManager = viewState.getViewManager();
                                String name = viewManager != null ? viewManager.getName() : null;
                                View view = viewState.getView();
                                View view2 = view != null ? (View) view.getParent() : null;
                                Integer numValueOf = view2 != null ? Integer.valueOf(view2.getId()) : null;
                                g12.g(TAG, "<" + name + " id=" + viewState.getReactTag() + " parentTag=" + numValueOf + " isRoot=" + viewState.getIsRoot() + " />");
                            }
                            j >>= i2;
                            i4++;
                            i2 = i2;
                        }
                        if (i3 != i2) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        } finally {
            lock.unlock();
        }
    }

    public final void receiveCommand(int reactTag, String commandId, ReadableArray commandArgs) {
        commandId.getClass();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            throw new RetryableMountingLayerException("Unable to find viewState for tag " + reactTag + " for commandId " + commandId);
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager == null) {
            throw new RetryableMountingLayerException(pa3.g(reactTag, "Unable to find viewState manager for tag "));
        }
        View view = nullableViewState.getView();
        if (view == null) {
            throw new RetryableMountingLayerException(pa3.g(reactTag, "Unable to find viewState view for tag "));
        }
        viewManager.receiveCommand(view, commandId, commandArgs);
    }

    public final void removeViewAt(int tag, int parentTag, int index) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        if (this.erroneouslyReaddedReactTags.contains(Integer.valueOf(tag))) {
            ReactSoftExceptionLogger.logSoftException(TAG, new bz2(bv0.g("removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [", tag, "]")));
            return;
        }
        ViewState nullableViewState = getNullableViewState(parentTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag: [", parentTag, "] for removeViewAt")));
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            of7.g(pa3.g(parentTag, "Unable to find parentView for tag "));
            return;
        }
        if (!(view instanceof ViewGroup)) {
            String str = TAG;
            String simpleName = view.getClass().getSimpleName();
            StringBuilder sb = new StringBuilder("Unable to remove a view from a non-ViewGroup ");
            sb.append(simpleName);
            sb.append(" when removing [");
            sb.append(tag);
            sb.append("] from parent [");
            ReactSoftExceptionLogger.logSoftException(str, new ReactNoCrashSoftException(dr0.l(sb, parentTag, "]")));
            return;
        }
        int i = 0;
        if (SHOW_CHANGED_VIEW_HIERARCHIES) {
            String str2 = TAG;
            StringBuilder sbN = dr0.n(tag, "removeViewAt: [", parentTag, "] -> [", "] idx: ");
            sbN.append(index);
            sbN.append(" BEFORE");
            g12.g(str2, sbN.toString());
            Companion.logViewHierarchy((ViewGroup) view, false);
        }
        hy2 viewGroupManager = Companion.getViewGroupManager(nullableViewState);
        View childAt = viewGroupManager.getChildAt(view, index);
        int id = childAt != null ? childAt.getId() : -1;
        wx5 wx5Var = new wx5();
        wx5Var.x = index;
        if (id != tag) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                } else if (viewGroup.getChildAt(i).getId() == tag) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                String str3 = TAG;
                StringBuilder sbN2 = dr0.n(tag, "removeViewAt: [", parentTag, "] -> [", "] @");
                sbN2.append(index);
                sbN2.append(": view already removed from parent! Children in parent: ");
                sbN2.append(childCount);
                g12.g(str3, sbN2.toString());
                return;
            }
            Companion.logViewHierarchy(viewGroup, true);
            String str4 = TAG;
            StringBuilder sbN3 = dr0.n(tag, "Tried to remove view [", parentTag, "] of parent [", "] at index ");
            dr0.r(sbN3, index, ", but got view tag ", id, " - actual index of view: ");
            sbN3.append(i);
            ReactSoftExceptionLogger.logSoftException(str4, new ReactNoCrashSoftException(sbN3.toString()));
            wx5Var.x = i;
        }
        try {
            viewGroupManager.removeViewAt(view, wx5Var.x);
            if (SHOW_CHANGED_VIEW_HIERARCHIES) {
                UiThreadUtil.runOnUiThread(new eh5(tag, parentTag, wx5Var, view));
            }
        } catch (RuntimeException e) {
            int childCount2 = viewGroupManager.getChildCount(view);
            ViewGroup viewGroup2 = (ViewGroup) view;
            Companion.logViewHierarchy(viewGroup2, true);
            c82.m(dr0.l(dr0.n(wx5Var.x, "Cannot remove child at index ", viewGroup2.getId(), " from parent ViewGroup [", "], only "), childCount2, " children in parent. Warning: childCount may be incorrect!"), e);
        }
    }

    public final void scheduleMountItemOnViewAttach$ReactAndroid(MountItem item) {
        item.getClass();
        this.onViewAttachMountItems.add(item);
    }

    public final void sendAccessibilityEvent(int reactTag, int eventType) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        View view = nullableViewState != null ? nullableViewState.getView() : null;
        if (view == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for sendAccessibilityEvent")));
        } else {
            view.sendAccessibilityEvent(eventType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void setJSResponder(int reactTag, int initialReactTag, boolean blockNativeResponder) {
        try {
            UiThreadUtil.assertOnUiThread();
            if (this.isStopped) {
                return;
            }
            u93 u93Var = this.jsResponderHandler;
            if (u93Var == null) {
                return;
            }
            if (!blockNativeResponder) {
                u93Var.a = initialReactTag;
                ViewParent viewParent = u93Var.b;
                if (viewParent != null) {
                    viewParent.requestDisallowInterceptTouchEvent(false);
                }
                u93Var.b = null;
                return;
            }
            ViewState nullableViewState = getNullableViewState(reactTag);
            View view = nullableViewState != null ? nullableViewState.getView() : 0;
            if (view == 0) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException("Unable to find viewState for tag " + reactTag + " for setJSResponder"));
                return;
            }
            if (initialReactTag != reactTag && (view instanceof ViewParent)) {
                ViewParent viewParent2 = (ViewParent) view;
                u93Var.a = initialReactTag;
                ViewParent viewParent3 = u93Var.b;
                if (viewParent3 != null) {
                    viewParent3.requestDisallowInterceptTouchEvent(false);
                }
                u93Var.b = null;
                viewParent2.requestDisallowInterceptTouchEvent(true);
                u93Var.b = viewParent2;
                return;
            }
            if (nullableViewState.getIsRoot()) {
                SoftAssertions.assertUnreachable("Cannot block native responder on [" + reactTag + "] that is a root view");
            }
            ViewParent parent = view.getParent();
            u93Var.a = initialReactTag;
            ViewParent viewParent4 = u93Var.b;
            if (viewParent4 != null) {
                viewParent4.requestDisallowInterceptTouchEvent(false);
            }
            u93Var.b = null;
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                u93Var.b = parent;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086 */
    /* JADX WARN: Code duplicated, block: B:27:0x0088 */
    /* JADX WARN: Code duplicated, block: B:39:0x008b */
    public final void stopSurface() {
        g12.g(TAG, "Stopping surface [" + this.surfaceId + "]");
        if (this.isStopped) {
            return;
        }
        this.isStopped = true;
        ReentrantReadWriteLock.ReadLock lock = this.registryLock.readLock();
        lock.lock();
        try {
            fi4 fi4Var = this.tagToViewState;
            Object[] objArr = fi4Var.c;
            long[] jArr = fi4Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                ViewState viewState = (ViewState) objArr[(i << 3) + i3];
                                zz6 stateWrapper = viewState.getStateWrapper();
                                if (stateWrapper != null) {
                                    stateWrapper.destroyState();
                                }
                                viewState.setStateWrapper(null);
                                EventEmitterWrapper eventEmitter = viewState.getEventEmitter();
                                if (eventEmitter != null) {
                                    eventEmitter.destroy();
                                }
                                viewState.setEventEmitter(null);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            lock.unlock();
            h35 h35Var = new h35(22, this);
            if (UiThreadUtil.isOnUiThread()) {
                h35Var.run();
            } else {
                UiThreadUtil.runOnUiThread(h35Var);
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final void storeSynchronousMountPropsOverride(int reactTag, ReadableMap props) {
        props.getClass();
        if (ak4.c.overrideBySynchronousMountPropsAtMountingAndroid()) {
            Companion companion = Companion;
            Map animatedPropsMap = companion.getAnimatedPropsMap(props);
            Map linkedHashMap = (Map) this.tagToSynchronousMountProps.b(reactTag);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            companion.clearAnimatedNullPropsMapKeys(props, linkedHashMap);
            linkedHashMap.putAll(animatedPropsMap);
            boolean zIsEmpty = linkedHashMap.isEmpty();
            rt6 rt6Var = this.tagToSynchronousMountProps;
            if (!zIsEmpty) {
                SurfaceMountingManagerKt.set(rt6Var, reactTag, linkedHashMap);
                return;
            }
            int iC = u53.c(rt6Var.A, reactTag, rt6Var.y);
            if (iC >= 0) {
                Object[] objArr = rt6Var.z;
                Object obj = objArr[iC];
                Object obj2 = eo7.d;
                if (obj != obj2) {
                    objArr[iC] = obj2;
                    rt6Var.x = true;
                }
            }
        }
    }

    public final void sweepActiveTouchForTag(int reactTag) {
        this.viewsWithActiveTouches.remove(Integer.valueOf(reactTag));
        if (this.viewsToDeleteAfterTouchFinishes.contains(Integer.valueOf(reactTag))) {
            this.viewsToDeleteAfterTouchFinishes.remove(Integer.valueOf(reactTag));
            deleteView(reactTag);
        }
    }

    public final void updateEventEmitter$ReactAndroid(int reactTag, EventEmitterWrapper eventEmitter) {
        eventEmitter.getClass();
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.registryLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            fi4 fi4Var = this.tagToViewState;
            Object objC = fi4Var.c(reactTag);
            if (objC == null) {
                ViewState viewState = new ViewState(reactTag, null, null, false, 14, null);
                fi4Var.f(reactTag, viewState);
                objC = viewState;
            }
            ViewState viewState2 = (ViewState) objC;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            EventEmitterWrapper eventEmitter2 = viewState2.getEventEmitter();
            synchronized (viewState2) {
                try {
                    viewState2.setEventEmitter(eventEmitter);
                    Queue<PendingViewEvent> pendingEventQueue = viewState2.getPendingEventQueue();
                    if (pendingEventQueue != null) {
                        Iterator<T> it = pendingEventQueue.iterator();
                        while (it.hasNext()) {
                            ((PendingViewEvent) it.next()).dispatch(eventEmitter);
                        }
                    }
                    viewState2.setPendingEventQueue(null);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (t73.d(eventEmitter2, eventEmitter) || eventEmitter2 == null) {
                return;
            }
            eventEmitter2.destroy();
        } catch (Throwable th2) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007f */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 */
    /* JADX WARN: Code duplicated, block: B:39:0x008d */
    /* JADX WARN: Code duplicated, block: B:41:? */
    public final void updateLayout(int reactTag, int parentTag, int x, int y, int width, int height, int displayType, int layoutDirection) {
        View view;
        hy2 hy2Var;
        int i;
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for updateLayout")));
            return;
        }
        if (nullableViewState.getIsRoot() || (view = nullableViewState.getView()) == null) {
            return;
        }
        int i2 = 1;
        if (layoutDirection == 1) {
            i2 = 0;
        } else if (layoutDirection != 2) {
            i2 = 2;
        }
        view.setLayoutDirection(i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        ViewParent parent = view.getParent();
        if (parent instanceof m66) {
            parent.requestLayout();
        }
        ViewState nullableViewState2 = getNullableViewState(parentTag);
        if (nullableViewState2 != null) {
            if (nullableViewState2.getViewManager() != null) {
                NativeModule viewManager = nullableViewState2.getViewManager();
                viewManager.getClass();
                hy2Var = (hy2) viewManager;
            }
            if (hy2Var != null || !hy2Var.needsCustomLayoutForChildren()) {
                view.layout(x, y, width + x, height + y);
            }
            i = displayType == 0 ? 4 : 0;
            if (view.getVisibility() != i) {
                view.setVisibility(i);
            }
        }
        ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", parentTag, " for updateLayout")));
        hy2Var = null;
        if (hy2Var != null) {
            view.layout(x, y, width + x, height + y);
        } else {
            view.layout(x, y, width + x, height + y);
        }
        if (displayType == 0) {
        }
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public final void updateOverflowInset(int reactTag, int overflowInsetLeft, int overflowInsetTop, int overflowInsetRight, int overflowInsetBottom) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for updateOverflowInset")));
            return;
        }
        if (nullableViewState.getIsRoot()) {
            return;
        }
        KeyEvent.Callback view = nullableViewState.getView();
        if (view == null) {
            of7.g(pa3.g(reactTag, "Unable to find View for tag: "));
        } else if (view instanceof bs5) {
            ((bs5) view).setOverflowInset(overflowInsetLeft, overflowInsetTop, overflowInsetRight, overflowInsetBottom);
        }
    }

    public final void updatePadding(int reactTag, int left, int top, int right, int bottom) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for updatePadding")));
            return;
        }
        if (nullableViewState.getIsRoot()) {
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            of7.g(pa3.g(reactTag, "Unable to find View for tag: "));
            return;
        }
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager != null) {
            viewManager.setPadding(view, left, top, right, bottom);
        } else {
            jf4.i(nullableViewState, "Unable to find ViewManager for view: ");
        }
    }

    public final void updatePropsSynchronously(int reactTag, ReadableMap props) {
        props.getClass();
        updateProps(reactTag, props, true);
    }

    public final void updateState(int reactTag, zz6 stateWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(bv0.g("Unable to find viewState for tag ", reactTag, " for updateState")));
            return;
        }
        zz6 stateWrapper2 = nullableViewState.getStateWrapper();
        nullableViewState.setStateWrapper(stateWrapper);
        ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
        if (viewManager == null) {
            of7.g(pa3.g(reactTag, "Unable to find ViewManager for tag: "));
            return;
        }
        View view = nullableViewState.getView();
        if (view == null) {
            a66.m("Required value was null.");
            return;
        }
        Object objUpdateState = viewManager.updateState(view, nullableViewState.getCurrentProps(), stateWrapper);
        if (objUpdateState != null) {
            viewManager.updateExtraData(view, objUpdateState);
        }
        if (stateWrapper2 != null) {
            stateWrapper2.destroyState();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010!¨\u0006&"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "recurse", "", "logViewHierarchy", "(Landroid/view/ViewGroup;Z)V", "", "", "patchMap", "Lcom/facebook/react/bridge/WritableMap;", "outputReadableMap", "overridePropsReadableMap", "(Ljava/util/Map;Lcom/facebook/react/bridge/WritableMap;)V", "Lcom/facebook/react/bridge/ReadableMap;",
        "readableMap", "", "getAnimatedPropsMap", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;", "outputMap", "clearAnimatedNullPropsMapKeys", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)V", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "viewState", "Lhy2;", "Landroid/view/View;", "getViewGroupManager", "(Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;)Lhy2;", "TAG", "Ljava/lang/String;", "SHOW_CHANGED_VIEW_HIERARCHIES", "Z", "PROP_TRANSFORM", "PROP_OPACITY", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearAnimatedNullPropsMapKeys(ReadableMap readableMap, Map<String, Object> outputMap) {
            if (readableMap.hasKey(SurfaceMountingManager.PROP_TRANSFORM) && readableMap.getType(SurfaceMountingManager.PROP_TRANSFORM) == ReadableType.Null) {
                outputMap.remove(SurfaceMountingManager.PROP_TRANSFORM);
            }
            if (readableMap.hasKey(SurfaceMountingManager.PROP_OPACITY) && readableMap.getType(SurfaceMountingManager.PROP_OPACITY) == ReadableType.Null) {
                outputMap.remove(SurfaceMountingManager.PROP_OPACITY);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> getAnimatedPropsMap(ReadableMap readableMap) {
            ReadableArray array;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (readableMap.hasKey(SurfaceMountingManager.PROP_TRANSFORM) && readableMap.getType(SurfaceMountingManager.PROP_TRANSFORM) == ReadableType.Array && (array = readableMap.getArray(SurfaceMountingManager.PROP_TRANSFORM)) != null) {
                ArrayList arrayList = new ArrayList(array.size());
                int size = array.size();
                for (int i = 0; i < size; i++) {
                    ReadableMap map = array.getMap(i);
                    if (map != null) {
                        arrayList.add(map.toHashMap());
                    }
                }
                linkedHashMap.put(SurfaceMountingManager.PROP_TRANSFORM, arrayList);
            }
            if (readableMap.hasKey(SurfaceMountingManager.PROP_OPACITY) && readableMap.getType(SurfaceMountingManager.PROP_OPACITY) == ReadableType.Number) {
                linkedHashMap.put(SurfaceMountingManager.PROP_OPACITY, Double.valueOf(readableMap.getDouble(SurfaceMountingManager.PROP_OPACITY)));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final hy2 getViewGroupManager(ViewState viewState) {
            NativeModule viewManager = viewState.getViewManager();
            if (viewManager != null) {
                return (hy2) viewManager;
            }
            jf4.i(viewState, "Unable to find ViewManager for view: ");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logViewHierarchy(ViewGroup parent, boolean recurse) {
            int id = parent.getId();
            g12.g(SurfaceMountingManager.TAG, "  <ViewGroup tag=" + id + " class=" + parent.getClass() + ">");
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                String str = SurfaceMountingManager.TAG;
                int id2 = parent.getChildAt(i).getId();
                Class<?> cls = parent.getChildAt(i).getClass();
                StringBuilder sbN = dr0.n(i, "     <View idx=", id2, " tag=", " class=");
                sbN.append(cls);
                sbN.append(">");
                g12.g(str, sbN.toString());
            }
            g12.g(SurfaceMountingManager.TAG, "  </ViewGroup tag=" + id + ">");
            if (recurse) {
                g12.g(SurfaceMountingManager.TAG, "Displaying Ancestors:");
                for (ViewParent parent2 = parent.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                    ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    int id3 = viewGroup != null ? viewGroup.getId() : -1;
                    g12.g(SurfaceMountingManager.TAG, "<ViewParent tag=" + id3 + " class=" + parent2.getClass() + ">");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void overridePropsReadableMap(Map<String, ? extends Object> patchMap, WritableMap outputReadableMap) {
            for (Map.Entry<String, ? extends Object> entry : patchMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (outputReadableMap.hasKey(key)) {
                    if (t73.d(key, SurfaceMountingManager.PROP_TRANSFORM)) {
                        ReadableType type = outputReadableMap.getType(key);
                        if (type == ReadableType.Array || type == ReadableType.Null) {
                            boolean z = value instanceof List;
                        }
                        WritableNativeArray writableNativeArray = new WritableNativeArray();
                        value.getClass();
                        for (Object obj : (List) value) {
                            if (obj instanceof Map) {
                                WritableNativeMap writableNativeMap = new WritableNativeMap();
                                for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                                    String str = (String) entry2.getKey();
                                    Object value2 = entry2.getValue();
                                    if (value2 instanceof String) {
                                        writableNativeMap.putString(str, (String) value2);
                                    } else if (value2 instanceof Number) {
                                        writableNativeMap.putDouble(str, ((Number) value2).doubleValue());
                                    }
                                }
                                writableNativeArray.pushMap(writableNativeMap);
                            }
                        }
                        outputReadableMap.putArray(key, writableNativeArray);
                    } else if (t73.d(key, SurfaceMountingManager.PROP_OPACITY)) {
                        ReadableType type2 = outputReadableMap.getType(key);
                        if (type2 == ReadableType.Number || type2 == ReadableType.Null) {
                            boolean z2 = value instanceof Number;
                        }
                        value.getClass();
                        outputReadableMap.putDouble(key, ((Number) value).doubleValue());
                    }
                }
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u0003\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\t\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$ViewState;", "", "", "reactTag",
        "Landroid/view/View;", "view", "Lcom/facebook/react/uimanager/ViewManager;", "viewManager", "", "isRoot", "<init>", "(ILandroid/view/View;Lcom/facebook/react/uimanager/ViewManager;Z)V", "", "toString", "()Ljava/lang/String;", "I", "getReactTag", "()I", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "Lcom/facebook/react/uimanager/ViewManager;", "getViewManager", "()Lcom/facebook/react/uimanager/ViewManager;", "setViewManager", "(Lcom/facebook/react/uimanager/ViewManager;)V", "Z", "()Z", "Lot5;", "currentProps", "Lot5;", "getCurrentProps", "()Lot5;", "setCurrentProps", "(Lot5;)V", "Lzz6;", "stateWrapper", "Lzz6;", "getStateWrapper", "()Lzz6;", "setStateWrapper", "(Lzz6;)V", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "eventEmitter", "Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "getEventEmitter", "()Lcom/facebook/react/fabric/events/EventEmitterWrapper;", "setEventEmitter", "(Lcom/facebook/react/fabric/events/EventEmitterWrapper;)V", "Ljava/util/Queue;", "Lcom/facebook/react/fabric/mounting/SurfaceMountingManager$PendingViewEvent;", "pendingEventQueue", "Ljava/util/Queue;", "getPendingEventQueue", "()Ljava/util/Queue;", "setPendingEventQueue", "(Ljava/util/Queue;)V", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class ViewState {
        private ot5 currentProps;
        private volatile EventEmitterWrapper eventEmitter;
        private final boolean isRoot;
        private volatile Queue<PendingViewEvent> pendingEventQueue;
        private final int reactTag;
        private zz6 stateWrapper;
        private View view;
        private ViewManager<View, ?> viewManager;

        public /* synthetic */ ViewState(int i, View view, ViewManager viewManager, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : view, (i2 & 4) != 0 ? null : viewManager, (i2 & 8) != 0 ? false : z);
        }

        public final ot5 getCurrentProps() {
            return this.currentProps;
        }

        public final EventEmitterWrapper getEventEmitter() {
            return this.eventEmitter;
        }

        public final Queue<PendingViewEvent> getPendingEventQueue() {
            return this.pendingEventQueue;
        }

        public final int getReactTag() {
            return this.reactTag;
        }

        public final zz6 getStateWrapper() {
            return this.stateWrapper;
        }

        public final View getView() {
            return this.view;
        }

        public final ViewManager<View, ?> getViewManager() {
            return this.viewManager;
        }

        /* JADX INFO: renamed from: isRoot, reason: from getter */
        public final boolean getIsRoot() {
            return this.isRoot;
        }

        public final void setCurrentProps(ot5 ot5Var) {
            this.currentProps = ot5Var;
        }

        public final void setEventEmitter(EventEmitterWrapper eventEmitterWrapper) {
            this.eventEmitter = eventEmitterWrapper;
        }

        public final void setPendingEventQueue(Queue<PendingViewEvent> queue) {
            this.pendingEventQueue = queue;
        }

        public final void setStateWrapper(zz6 zz6Var) {
            this.stateWrapper = zz6Var;
        }

        public final void setView(View view) {
            this.view = view;
        }

        public final void setViewManager(ViewManager<View, ?> viewManager) {
            this.viewManager = viewManager;
        }

        public String toString() {
            ViewManager<View, ?> viewManager = this.viewManager;
            boolean z = viewManager == null;
            return "ViewState [" + this.reactTag + "] - isRoot: " + this.isRoot + " - props: " + this.currentProps + " - viewManager: " + viewManager + " - isLayoutOnly: " + z;
        }

        public ViewState(int i, View view, ViewManager<View, ?> viewManager, boolean z) {
            this.reactTag = i;
            this.view = view;
            this.viewManager = viewManager;
            this.isRoot = z;
        }
    }

    private static /* synthetic */ void getRootViewManager$annotations() {
    }

    public final void receiveCommand(int reactTag, int commandId, ReadableArray commandArgs) {
        if (this.isStopped) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(reactTag);
        if (nullableViewState != null) {
            ViewManager<View, ?> viewManager = nullableViewState.getViewManager();
            if (viewManager != null) {
                View view = nullableViewState.getView();
                if (view != null) {
                    viewManager.receiveCommand(view, commandId, commandArgs);
                    return;
                }
                throw new RetryableMountingLayerException(pa3.g(reactTag, "Unable to find viewState view for tag "));
            }
            throw new RetryableMountingLayerException(pa3.g(reactTag, "Unable to find viewManager for tag "));
        }
        throw new RetryableMountingLayerException(bv0.f("Unable to find viewState for tag ", reactTag, commandId, " for commandId "));
    }

    public final void updateProps(int reactTag, ReadableMap props) {
        props.getClass();
        updateProps(reactTag, props, false);
    }
}
