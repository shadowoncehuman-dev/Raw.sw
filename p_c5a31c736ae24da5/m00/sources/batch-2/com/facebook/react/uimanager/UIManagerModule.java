package com.facebook.react.uimanager;

import android.os.Trace;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import defpackage.cx7;
import defpackage.qs5;
import defpackage.rj7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = UIManagerModule.NAME)
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 ¹\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u00ad\u0001§\u0001º\u0001B!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u001f\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010" +
    "\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020\u0010H\u0017¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0017¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010\u00102\u0006\u0010,\u001a\u00020\u0010H\u0017¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0017H\u0016¢\u0006\u0004\b/\u0010\u0019J!\u00103\u001a\u00020\b\"\b\b\u0000\u00101*\u0002002\u0006\u00102\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J+\u00103\u001a\u00020\b\"\b\b\u0000\u00101*\u0002002\u0006\u00102\u001a\u00028\u00002\b\u00109\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b3\u0010:JE\u0010>\u001a\u00020\b\"\n\b\u0000\u00101*\u0004\u0018\u0001002\u0006\u00102\u001a\u00028\u00002\u0006\u0010;\u001a\u00020\u00102\b\u00109\u001a\u0004\u0018\u00010'2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\bH\u0017¢\u0006\u0004\bC\u0010AJ'\u0010G\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010HJ7\u0010M\u001a\u00020\u00172\u0006\u0010D\u001a\u00020\b2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0014H\u0016¢\u0006\u0004\bQ\u0010RJ1\u0010T\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u000105H\u0017" +
    "¢\u0006\u0004\bT\u0010UJ)\u0010V\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u000105H\u0017¢\u0006\u0004\bV\u0010WJI\u0010_\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\b2\b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010[\u001a\u0004\u0018\u00010Y2\b\u0010\\\u001a\u0004\u0018\u00010Y2\b\u0010]\u001a\u0004\u0018\u00010Y2\b\u0010^\u001a\u0004\u0018\u00010YH\u0017¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\b2\u0006\u0010a\u001a\u00020YH\u0017¢\u0006\u0004\bb\u0010cJ\u001f\u0010f\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010e\u001a\u00020dH\u0017¢\u0006\u0004\bf\u0010gJ\u001f\u0010h\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010e\u001a\u00020dH\u0017¢\u0006\u0004\bh\u0010gJ/\u0010l\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\b2\u0006\u0010i\u001a\u00020\b2\u0006\u0010j\u001a\u00020d2\u0006\u0010k\u001a\u00020dH\u0017¢\u0006\u0004\bl\u0010mJ'\u0010o\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010n\u001a\u00020Y2\u0006\u0010e\u001a\u00020dH\u0017¢\u0006\u0004\bo\u0010pJ'\u0010r\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010q\u001a\u00020\b2\u0006\u0010e\u001a\u00020dH\u0017¢\u0006\u0004\br\u0010sJ\u001f\u0010v\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010u\u001a\u00020tH\u0017¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u0017H\u0017¢\u0006\u0004\bx\u0010\u0019J)\u0010|\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010z\u001a\u00020y2\b\u0010{\u001a\u0004\u0018\u00010YH\u0017¢\u0006\u0004\b|\u0010}J)\u0010~\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010z\u001a\u00020\b2\b\u0010{\u001a\u0004\u0018\u00010YH\u0017¢\u0006\u0004\b~\u0010\u007fJ*\u0010~\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010z\u001a\u00020\u00102\b\u0010{\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0005\b~\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00172\u0007\u0010\u0081\u0001\u001a" +
    "\u00020tH\u0017¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J-\u0010\u0087\u0001\u001a\u00020\u00172\u0007\u0010\u0084\u0001\u001a\u0002052\u0007\u0010\u0085\u0001\u001a\u00020d2\u0007\u0010\u0086\u0001\u001a\u00020dH\u0017¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\"\u0010\u008a\u0001\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0007\u0010\u0089\u0001\u001a\u00020\bH\u0017¢\u0006\u0005\b\u008a\u0001\u0010!J\u001c\u0010\u008d\u0001\u001a\u00020\u00172\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0017¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\u00172\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0017¢\u0006\u0006\b\u008f\u0001\u0010\u008e\u0001J\u001c\u0010\u0092\u0001\u001a\u00020\u00172\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001c\u0010\u0094\u0001\u001a\u00020\u00172\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0093\u0001J\u001a\u0010\u0095\u0001\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0017¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0097\u0001\u0010AJ<\u0010\u009b\u0001\u001a\u00020\u00172\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\b2\u0007\u0010\u009a\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u009b\u0001\u0010NJ\u001c\u0010\u009c\u0001\u001a\u0004\u0018\u0001002\u0006\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J-\u0010\u009f\u0001\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J5\u0010\u009f\u0001\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0006\b\u009f\u0001" +
    "\u0010¡\u0001R#\u0010¢\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R#\u0010¤\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010£\u0001R\u0017\u0010¥\u0001\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001f\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030\u0090\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001f\u0010±\u0001\u001a\u00030\u00ad\u00018VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b°\u0001\u0010\u0019\u001a\u0006\b®\u0001\u0010¯\u0001R#\u0010´\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0005\u0012\u00030²\u00010\u00138VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u0016R\u0018\u0010¸\u0001\u001a\u00030µ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001¨\u0006»\u0001"}, d2 = {"Lcom/facebook/react/uimanager/UIManagerModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/UIManager;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lhx7;", "viewManagerResolver", "", "minTimeLeftInFrameForNonBatchedOperationMs", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lhx7;I)V", "", "Lcom/facebook/react/uimanager/ViewManager;", "viewManagersList", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;I)V", "", "getName", "()Ljava/lang/String;", "", "", "getConstants", "()Ljava/util/Map;", "", "initialize", "()V", "onHostResume", "onHostPause", "onHostDestroy", "invalidate", "surfaceId", "reactTag", "markActiveTouchForTag", "(II)V", "sweepActiveTouchForTag", "Lgx7;", "getViewManagerRegistry_DO_NOT_USE", "()Lgx7;", "viewManagerName", "Lcom/facebook/react/bridge/WritableMap;", "getConstantsForViewManager",
    "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "getDefaultEventTypes", "()Lcom/facebook/react/bridge/WritableMap;", "eventName", "resolveCustomDirectEventName", "(Ljava/lang/String;)Ljava/lang/String;", "profileNextBatch", "Landroid/view/View;", "T", "rootView", "addRootView", "(Landroid/view/View;)I", "Lcom/facebook/react/bridge/ReadableMap;", "props", "synchronouslyUpdateViewOnUIThread", "(ILcom/facebook/react/bridge/ReadableMap;)V", "initialProps", "(Landroid/view/View;Lcom/facebook/react/bridge/WritableMap;)I", "moduleName", "widthMeasureSpec", "heightMeasureSpec", "startSurface", "(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;II)I", "stopSurface", "(I)V", "rootViewTag", "removeRootView", "nodeViewTag", "newWidth", "newHeight", "updateNodeSize", "(III)V", "top", "left", "bottom", "right", "updateInsetsPadding", "(IIIII)V", "tag", "data", "setViewLocalData", "(ILjava/lang/Object;)V", "className", "createView", "(ILjava/lang/String;ILcom/facebook/react/bridge/ReadableMap;)V", "updateView", "(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "viewTag", "Lcom/facebook/react/bridge/ReadableArray;", "moveFrom", "moveTo", "addChildTags", "addAtIndices", "removeFrom", "manageChildren", "(ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "childrenTags", "setChildren", "(ILcom/facebook/react/bridge/ReadableArray;)V", "Lcom/facebook/react/bridge/Callback;", "callback", "measure", "(ILcom/facebook/react/bridge/Callback;)V", "measureInWindow", "ancestorTag", "errorCallback", "successCallback", "measureLayout", "(IILcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Callback;)V", "point", "findSubviewIn", "(ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Callback;)V", "ancestorReactTag", "viewIsDescendantOf", "(IILcom/facebook/react/bridge/Callback;)V", "", "blockNativeResponder",
    "setJSResponder", "(IZ)V", "clearJSResponder", "Lcom/facebook/react/bridge/Dynamic;", "commandId", "commandArgs", "dispatchViewManagerCommand", "(ILcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/ReadableArray;)V", "dispatchCommand", "(IILcom/facebook/react/bridge/ReadableArray;)V", "(ILjava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "enabled", "setLayoutAnimationEnabledExperimental", "(Z)V", "config", "success", "error", "configureNextLayoutAnimation", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Callback;)V", "eventType", "sendAccessibilityEvent", "Loj7;", "block", "addUIBlock", "(Loj7;)V", "prependUIBlock", "Lcom/facebook/react/bridge/UIManagerListener;", "listener", "addUIManagerEventListener", "(Lcom/facebook/react/bridge/UIManagerListener;)V", "removeUIManagerEventListener", "resolveRootTagFromReactTag", "(I)I", "invalidateNodeLayout", "rootTag", "offsetX", "offsetY", "updateRootLayoutSpecs", "resolveView", "(I)Landroid/view/View;", "event", "receiveEvent", "(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "mModuleConstants", "Ljava/util/Map;", "mCustomDirectEvents", "mViewManagerRegistry", "Lgx7;", "Lsj7;", "mMemoryTrimCallback", "Lsj7;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mUIManagerListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lrj7;", "getDirectEventNamesResolver", "()Lrj7;", "getDirectEventNamesResolver$annotations", "directEventNamesResolver", "", "getPerformanceCounters", "performanceCounters", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "getEventDispatcher", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "Companion", "qj7", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UIManagerModule extends ReactContextBaseJavaModule implements LifecycleEventListener, UIManager {
    public static final qj7 Companion = new qj7();
    private static final boolean DEBUG;
    public static final String NAME = "UIManager";
    public static final String TAG = "UIManagerModule";
    private final Map<String, Object> mCustomDirectEvents;
    private final sj7 mMemoryTrimCallback;
    private final Map<String, Object> mModuleConstants;
    private final CopyOnWriteArrayList<UIManagerListener> mUIManagerListeners;
    private final gx7 mViewManagerRegistry;

    static {
        sn5.c.getClass();
        DEBUG = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIManagerModule(ReactApplicationContext reactApplicationContext, hx7 hx7Var, int i) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        hx7Var.getClass();
        this.mMemoryTrimCallback = new sj7();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        sn2.t(reactApplicationContext);
        Companion.getClass();
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.TRUE.toString());
        Trace.beginSection(xq7.V("CreateUIManagerConstants"));
        try {
            LinkedHashMap linkedHashMapW = j93.w(hx7Var);
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            this.mModuleConstants = linkedHashMapW;
            this.mCustomDirectEvents = tj7.b;
            this.mViewManagerRegistry = new gx7(hx7Var);
            reactApplicationContext.addLifecycleEventListener(this);
        } catch (Throwable th) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            throw th;
        }
    }

    public static final Map<String, Object> createConstants(List<? extends ViewManager<?, ?>> list, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Companion.getClass();
        return qj7.a(list, map, map2);
    }

    public <T extends View> int addRootView(T rootView, WritableMap initialProps) {
        rootView.getClass();
        Trace.beginSection(xq7.V("UIManagerModule.addRootView"));
        int iP = qs5.p();
        Trace.endSection();
        return iP;
    }

    public void addUIBlock(oj7 block) {
        block.getClass();
    }

    public void addUIManagerEventListener(UIManagerListener listener) {
        listener.getClass();
        this.mUIManagerListeners.add(listener);
    }

    @ReactMethod
    public void configureNextLayoutAnimation(ReadableMap config, Callback success, Callback error) {
        config.getClass();
        success.getClass();
        error.getClass();
    }

    @ReactMethod
    public void createView(int tag, String className, int rootViewTag, ReadableMap props) {
        className.getClass();
        if (DEBUG) {
            g12.a("ReactNative", "(UIManager.createView) tag: " + tag + ", class: " + className + ", props: " + props);
            sn5.c.getClass();
        }
    }

    public void dispatchCommand(int reactTag, String commandId, ReadableArray commandArgs) {
        commandId.getClass();
    }

    @ReactMethod
    public void dispatchViewManagerCommand(int reactTag, Dynamic commandId, ReadableArray commandArgs) {
        String strAsString;
        commandId.getClass();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        UIManager uIManagerT = t73.t(reactApplicationContext);
        if (uIManagerT == null) {
            return;
        }
        if (commandId.getType() == ReadableType.Number) {
            uIManagerT.dispatchCommand(reactTag, commandId.asInt(), commandArgs);
        } else {
            if (commandId.getType() != ReadableType.String || (strAsString = commandId.asString()) == null) {
                return;
            }
            uIManagerT.dispatchCommand(reactTag, strAsString, commandArgs);
        }
    }

    @ReactMethod
    public void findSubviewIn(int reactTag, ReadableArray point, Callback callback) {
        point.getClass();
        callback.getClass();
    }

    public Map<String, Object> getConstants() {
        return this.mModuleConstants;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getConstantsForViewManager(String viewManagerName) {
        ViewManager viewManagerB;
        viewManagerName.getClass();
        gx7 gx7Var = this.mViewManagerRegistry;
        synchronized (gx7Var) {
            viewManagerB = (ViewManager) gx7Var.x.get(viewManagerName);
            if (viewManagerB == null) {
                viewManagerB = gx7Var.y != null ? gx7Var.b(viewManagerName) : null;
            }
        }
        if (viewManagerB == null) {
            return null;
        }
        qj7 qj7Var = Companion;
        Map<String, Object> map = this.mCustomDirectEvents;
        qj7Var.getClass();
        return qj7.b(viewManagerB, map);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getDefaultEventTypes() {
        return Arguments.makeNativeMap(x14.U(new Pair[]{new Pair("bubblingEventTypes", tj7.a), new Pair("directEventTypes", tj7.b)}));
    }

    public rj7 getDirectEventNamesResolver() {
        return new jv6(this);
    }

    public EventDispatcher getEventDispatcher() {
        return to4.z;
    }

    public String getName() {
        return NAME;
    }

    public Map<String, Long> getPerformanceCounters() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: getViewManagerRegistry_DO_NOT_USE, reason: from getter */
    public gx7 getMViewManagerRegistry() {
        return this.mViewManagerRegistry;
    }

    public void initialize() {
        getReactApplicationContext().registerComponentCallbacks(this.mMemoryTrimCallback);
        getReactApplicationContext().registerComponentCallbacks(this.mViewManagerRegistry);
    }

    public void invalidate() {
        super.invalidate();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        reactApplicationContext.unregisterComponentCallbacks(this.mMemoryTrimCallback);
        reactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        cx7.a();
    }

    @ReactMethod
    public void manageChildren(int viewTag, ReadableArray moveFrom, ReadableArray moveTo, ReadableArray addChildTags, ReadableArray addAtIndices, ReadableArray removeFrom) {
        if (DEBUG) {
            g12.a("ReactNative", "(UIManager.manageChildren) tag: " + viewTag + ", moveFrom: " + moveFrom + ", moveTo: " + moveTo + ", addTags: " + addChildTags + ", atIndices: " + addAtIndices + ", removeFrom: " + removeFrom);
            sn5.c.getClass();
        }
    }

    @ReactMethod
    public void measure(int reactTag, Callback callback) {
        callback.getClass();
    }

    @ReactMethod
    public void measureInWindow(int reactTag, Callback callback) {
        callback.getClass();
    }

    @ReactMethod
    public void measureLayout(int tag, int ancestorTag, Callback errorCallback, Callback successCallback) {
        errorCallback.getClass();
        successCallback.getClass();
    }

    public void prependUIBlock(oj7 block) {
        block.getClass();
    }

    public void receiveEvent(int reactTag, String eventName, WritableMap event) {
        eventName.getClass();
        receiveEvent(-1, reactTag, eventName, event);
    }

    public void removeUIManagerEventListener(UIManagerListener listener) {
        listener.getClass();
        this.mUIManagerListeners.remove(listener);
    }

    public String resolveCustomDirectEventName(String eventName) {
        eventName.getClass();
        Object obj = this.mCustomDirectEvents.get(eventName);
        Map map = obj instanceof Map ? (Map) obj : null;
        return map != null ? (String) map.get("registrationName") : eventName;
    }

    public int resolveRootTagFromReactTag(int reactTag) {
        if (reactTag % 10 == 1) {
            return reactTag;
        }
        return 0;
    }

    public View resolveView(int reactTag) {
        UiThreadUtil.assertOnUiThread();
        return null;
    }

    @ReactMethod
    public void sendAccessibilityEvent(int reactTag, int eventType) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        UIManager uIManagerT = t73.t(reactApplicationContext);
        if (uIManagerT != null) {
            uIManagerT.sendAccessibilityEvent(reactTag, eventType);
        }
    }

    @ReactMethod
    public void setChildren(int viewTag, ReadableArray childrenTags) {
        childrenTags.getClass();
        if (DEBUG) {
            g12.a("ReactNative", "(UIManager.setChildren) tag: " + viewTag + ", children: " + childrenTags);
            sn5.c.getClass();
        }
    }

    public void setViewLocalData(int tag, Object data) {
        data.getClass();
    }

    public <T extends View> int startSurface(T rootView, String moduleName, WritableMap initialProps, int widthMeasureSpec, int heightMeasureSpec) {
        moduleName.getClass();
        throw new UnsupportedOperationException();
    }

    public void stopSurface(int surfaceId) {
        throw new UnsupportedOperationException();
    }

    public void synchronouslyUpdateViewOnUIThread(int reactTag, ReadableMap props) {
        props.getClass();
    }

    @ReactMethod
    public void updateView(int tag, String className, ReadableMap props) {
        className.getClass();
        if (DEBUG) {
            g12.a("ReactNative", "(UIManager.updateView) tag: " + tag + ", class: " + className + ", props: " + props);
            sn5.c.getClass();
        }
    }

    @ReactMethod
    public void viewIsDescendantOf(int reactTag, int ancestorReactTag, Callback callback) {
        callback.getClass();
    }

    public void dispatchCommand(int reactTag, int commandId, ReadableArray commandArgs) {
    }

    public void receiveEvent(int surfaceId, int reactTag, String eventName, WritableMap event) {
        eventName.getClass();
    }

    public static /* synthetic */ void getDirectEventNamesResolver$annotations() {
    }

    public <T extends View> int addRootView(T rootView) {
        rootView.getClass();
        return addRootView(rootView, null);
    }

    @ReactMethod
    public void clearJSResponder() {
    }

    public void onHostDestroy() {
    }

    public void onHostPause() {
    }

    public void onHostResume() {
    }

    public void profileNextBatch() {
    }

    public void invalidateNodeLayout(int tag) {
    }

    @ReactMethod
    public void removeRootView(int rootViewTag) {
    }

    @ReactMethod
    public void setLayoutAnimationEnabledExperimental(boolean enabled) {
    }

    public void markActiveTouchForTag(int surfaceId, int reactTag) {
    }

    @ReactMethod
    public void setJSResponder(int reactTag, boolean blockNativeResponder) {
    }

    public void sweepActiveTouchForTag(int surfaceId, int reactTag) {
    }

    public static final WritableMap getConstantsForViewManager(ViewManager<?, ?> viewManager, Map<String, ? extends Object> map) {
        Companion.getClass();
        return qj7.b(viewManager, map);
    }

    public void updateNodeSize(int nodeViewTag, int newWidth, int newHeight) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIManagerModule(ReactApplicationContext reactApplicationContext, List<? extends ViewManager<?, ?>> list, int i) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        list.getClass();
        this.mMemoryTrimCallback = new sj7();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        sn2.t(reactApplicationContext);
        HashMap map = new HashMap();
        this.mCustomDirectEvents = map;
        Companion.getClass();
        this.mModuleConstants = qj7.a(list, null, map);
        this.mViewManagerRegistry = new gx7(list);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    public void updateInsetsPadding(int nodeViewTag, int top, int left, int bottom, int right) {
    }

    public void updateRootLayoutSpecs(int rootTag, int widthMeasureSpec, int heightMeasureSpec, int offsetX, int offsetY) {
    }
}
