package com.facebook.react.fabric;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.fabric.internal.interop.InteropUIBlockListener;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.facebook.react.fabric.mounting.LayoutMetricsConversions;
import com.facebook.react.fabric.mounting.MountItemDispatcher;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.fabric.mounting.mountitems.BatchMountItem;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItemFactory;
import com.facebook.react.fabric.mounting.mountitems.PrefetchResourcesMountItem;
import com.facebook.react.fabric.mounting.mountitems.PullTransactionMountItem;
import com.facebook.react.fabric.mounting.mountitems.SynchronousMountItem;
import com.facebook.react.internal.interop.InteropEventEmitter;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.PreparedLayout;
import defpackage.a57;
import defpackage.a66;
import defpackage.ak4;
import defpackage.bz2;
import defpackage.jz;
import defpackage.yp2;
import defpackage.zz6;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class FabricUIManager implements UIManager, LifecycleEventListener, UIBlockViewResolver, a57 {
    private static final DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener FABRIC_PERF_LOGGER = new m12();
    public static final boolean IS_DEVELOPMENT_ENVIRONMENT = false;
    public static final String TAG = "FabricUIManager";
    private final jz mBatchEventDispatchedListener;
    private FabricUIManagerBinding mBinding;
    public DevToolsReactPerfLogger mDevToolsReactPerfLogger;
    private final DispatchUIFrameCallback mDispatchUIFrameCallback;
    private final l12 mEventDispatcher;
    private InteropUIBlockListener mInteropUIBlockListener;
    private final MountItemDispatcher mMountItemDispatcher;
    private final MountingManager.MountItemExecutor mMountItemExecutor;
    private final MountingManager mMountingManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final gx7 mViewManagerRegistry;
    private ViewTransitionSnapshotManager mViewTransitionSnapshotManager;
    private final x87 mTextEffectRegistry = new x87();
    private final List<UIManagerListener> mListeners = new CopyOnWriteArrayList();
    private boolean mMountNotificationScheduled = false;
    private List<Integer> mSurfaceIdsWithPendingMountNotification = new ArrayList();
    private final Set<SynchronousEvent> mSynchronousEvents = new HashSet();
    private final ConcurrentLinkedQueue<Integer> mPendingReactRevisionMerges = new ConcurrentLinkedQueue<>();
    private volatile boolean mDestroyed = false;
    private boolean mDriveCxxAnimations = false;
    private long mDispatchViewUpdatesTime = 0L;
    private long mCommitStartTime = 0L;
    private long mLayoutTime = 0L;
    private long mFinishTransactionTime = 0L;
    private long mFinishTransactionCPPTime = 0L;
    private int mCurrentSynchronousCommitNumber = 10000;

    static {
        FabricSoLoader.staticInit();
    }

    public FabricUIManager(ReactApplicationContext reactApplicationContext, gx7 gx7Var, jz jzVar) {
        MountingManager.MountItemExecutor mountItemExecutor = new MountingManager.MountItemExecutor() { // from class: com.facebook.react.fabric.FabricUIManager.1
            @Override // com.facebook.react.fabric.mounting.MountingManager.MountItemExecutor
            public void executeItems(Queue<MountItem> queue) {
                FabricUIManager.this.mMountItemDispatcher.dispatchMountItems(queue);
            }
        };
        this.mMountItemExecutor = mountItemExecutor;
        this.mDispatchUIFrameCallback = new DispatchUIFrameCallback(this, reactApplicationContext);
        this.mReactApplicationContext = reactApplicationContext;
        MountingManager mountingManager = new MountingManager(gx7Var, mountItemExecutor);
        this.mMountingManager = mountingManager;
        this.mMountItemDispatcher = new MountItemDispatcher(mountingManager, new MountItemDispatchListener(this, 0));
        this.mEventDispatcher = new l12(reactApplicationContext, new FabricEventEmitter(this));
        this.mBatchEventDispatchedListener = jzVar;
        reactApplicationContext.addLifecycleEventListener(this);
        this.mViewManagerRegistry = gx7Var;
        reactApplicationContext.registerComponentCallbacks(gx7Var);
    }

    private void captureViewSnapshot(int i, int i2) {
        getViewTransitionSnapshotManager().captureViewSnapshot(i, i2);
    }

    private void clearPendingSnapshots() {
        getViewTransitionSnapshotManager().clearPendingSnapshots();
    }

    private MountItem createIntBufferBatchMountItem(int i, int[] iArr, Object[] objArr, int i2) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        return MountItemFactory.createIntBufferBatchMountItem(i, iArr, objArr, i2);
    }

    private void destroyUnmountedView(int i, int i2) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createDestroyViewMountItem(i, i2));
    }

    private long getEncodedScreenSizeWithoutVerticalInsets(int i) {
        Window window;
        View decorView;
        z97 context = this.mMountingManager.getSurfaceManagerEnforced(i, "getEncodedScreenSizeWithoutVerticalInsets").getContext();
        if (context == null) {
            g12.u(TAG, "Couldn't get context from SurfaceMountingManager for surfaceId %d", new Object[]{Integer.valueOf(i)});
            return 0L;
        }
        Activity currentActivity = context.a.getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            WeakHashMap weakHashMap = nw7.a;
            h48 h48VarA = gw7.a(decorView);
            if (h48VarA != null) {
                n53 n53VarH = h48VarA.a.h(131);
                n53VarH.getClass();
                int i2 = n53VarH.b + n53VarH.d;
                DisplayMetrics displayMetrics = sn2.h;
                if (displayMetrics != null) {
                    float fA = ak4.A(displayMetrics.widthPixels);
                    DisplayMetrics displayMetrics2 = sn2.h;
                    if (displayMetrics2 != null) {
                        return ((long) Float.floatToRawIntBits(ak4.A(displayMetrics2.heightPixels - i2))) | (((long) Float.floatToRawIntBits(fA)) << 32);
                    }
                    a66.m("Required value was null.");
                    return 0L;
                }
                a66.m("Required value was null.");
            }
        }
        return 0L;
    }

    private InteropUIBlockListener getInteropUIBlockListener() {
        if (this.mInteropUIBlockListener == null) {
            InteropUIBlockListener interopUIBlockListener = new InteropUIBlockListener();
            this.mInteropUIBlockListener = interopUIBlockListener;
            addUIManagerEventListener(interopUIBlockListener);
        }
        return this.mInteropUIBlockListener;
    }

    private synchronized ViewTransitionSnapshotManager getViewTransitionSnapshotManager() {
        try {
            if (this.mViewTransitionSnapshotManager == null) {
                this.mViewTransitionSnapshotManager = new ViewTransitionSnapshotManager(this, this.mMountingManager);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mViewTransitionSnapshotManager;
    }

    private boolean isOnMainThread() {
        return UiThreadUtil.isOnUiThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$0(DevToolsReactPerfLogger.FabricCommitPoint fabricCommitPoint) {
        long commitDuration = fabricCommitPoint.getCommitDuration();
        long layoutDuration = fabricCommitPoint.getLayoutDuration();
        long diffDuration = fabricCommitPoint.getDiffDuration();
        long transactionEndDuration = fabricCommitPoint.getTransactionEndDuration();
        long batchExecutionDuration = fabricCommitPoint.getBatchExecutionDuration();
        LongStreamingStats longStreamingStats = DevToolsReactPerfLogger.streamingCommitStats;
        longStreamingStats.add(commitDuration);
        LongStreamingStats longStreamingStats2 = DevToolsReactPerfLogger.streamingLayoutStats;
        longStreamingStats2.add(layoutDuration);
        LongStreamingStats longStreamingStats3 = DevToolsReactPerfLogger.streamingDiffStats;
        longStreamingStats3.add(diffDuration);
        LongStreamingStats longStreamingStats4 = DevToolsReactPerfLogger.streamingTransactionEndStats;
        longStreamingStats4.add(transactionEndDuration);
        LongStreamingStats longStreamingStats5 = DevToolsReactPerfLogger.streamingBatchExecutionStats;
        longStreamingStats5.add(batchExecutionDuration);
        String str = TAG;
        Object[] objArr = {Long.valueOf(fabricCommitPoint.getCommitNumber()), Long.valueOf(commitDuration), Double.valueOf(longStreamingStats.getAverage()), Double.valueOf(longStreamingStats.getMedian()), Long.valueOf(longStreamingStats.getMax()), Long.valueOf(layoutDuration), Double.valueOf(longStreamingStats2.getAverage()), Double.valueOf(longStreamingStats2.getMedian()), Long.valueOf(longStreamingStats2.getMax()), Long.valueOf(diffDuration), Double.valueOf(longStreamingStats3.getAverage()), Double.valueOf(longStreamingStats3.getMedian()), Long.valueOf(longStreamingStats3.getMax()), Long.valueOf(transactionEndDuration), Double.valueOf(longStreamingStats4.getAverage()), Double.valueOf(longStreamingStats4.getMedian()), Long.valueOf(longStreamingStats4.getMax()), Long.valueOf(batchExecutionDuration), Double.valueOf(longStreamingStats5.getAverage()), Double.valueOf(longStreamingStats5.getMedian()), Long.valueOf(longStreamingStats5.getMax())};
        g12.a.getClass();
        if (vo4.l(4)) {
            str.getClass();
            vo4.o(str, 4, g12.k("Statistics of Fabric commit #%d:\n - Total commit time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Layout time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Diffing time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - FinishTransaction (Diffing + JNI serialization): %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Mounting: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n", Arrays.copyOf(objArr, 21)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NativeArray measureLines(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2) {
        NativeModule nativeModuleA = this.mViewManagerRegistry.a("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int iP = yh7.p(this.mReactApplicationContext);
        float fE = ak4.E(f);
        float fE2 = ak4.E(f2);
        nu5 nu5Var = nativeModuleA instanceof nu5 ? (nu5) nativeModuleA : null;
        x87 x87Var = this.mTextEffectRegistry;
        r41 r41Var = n97.a;
        assets.getClass();
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        l78 l78Var = l78.y;
        Layout layoutF = n97.f(assets, iP, readableMapBuffer, readableMapBuffer2, fE, l78Var, fE2, l78Var, nu5Var, x87Var);
        CharSequence text = layoutF.getText();
        text.getClass();
        DisplayMetrics displayMetricsN = sn2.n();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        TextPaint textPaint = new TextPaint(layoutF.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        Rect rect = new Rect();
        int i = 0;
        int i2 = 1;
        textPaint.getTextBounds("T", 0, 1, rect);
        float fHeight = (rect.height() / 100.0f) / displayMetricsN.density;
        Rect rect2 = new Rect();
        textPaint.getTextBounds("x", 0, 1, rect2);
        float fHeight2 = (rect2.height() / 100.0f) / displayMetricsN.density;
        int lineCount = layoutF.getLineCount();
        while (i < lineCount) {
            float lineWidth = (text.length() <= 0 || text.charAt(layoutF.getLineEnd(i) - i2) != '\n') ? layoutF.getLineWidth(i) : layoutF.getLineMax(i);
            Rect rect3 = new Rect();
            layoutF.getLineBounds(i, rect3);
            WritableMap writableMapCreateMap = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            readableMapBuilder.put("x", layoutF.getLineLeft(i) / displayMetricsN.density);
            readableMapBuilder.put("y", rect3.top / displayMetricsN.density);
            readableMapBuilder.put("width", lineWidth / displayMetricsN.density);
            readableMapBuilder.put("height", rect3.height() / displayMetricsN.density);
            readableMapBuilder.put("descender", layoutF.getLineDescent(i) / displayMetricsN.density);
            readableMapBuilder.put("ascender", (-layoutF.getLineAscent(i)) / displayMetricsN.density);
            readableMapBuilder.put("baseline", layoutF.getLineBaseline(i) / displayMetricsN.density);
            readableMapBuilder.put("capHeight", fHeight);
            readableMapBuilder.put("xHeight", fHeight2);
            readableMapBuilder.put("text", text.subSequence(layoutF.getLineStart(i), layoutF.getLineEnd(i)).toString());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i++;
            i2 = 1;
        }
        return (NativeArray) writableArrayCreateArray;
    }

    private void preallocateView(int i, int i2, String str, Object obj, Object obj2, boolean z) {
        this.mMountItemDispatcher.addPreAllocateMountItem(MountItemFactory.createPreAllocateViewMountItem(i, i2, str, (ReadableMap) obj, (zz6) obj2, z));
    }

    private void scheduleMountItem(MountItem mountItem, int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, int i2, boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z2 = mountItem instanceof BatchMountItem;
        boolean z3 = true;
        if (z2) {
            z3 = !((BatchMountItem) mountItem).isBatchEmpty();
        } else if (mountItem == null) {
            z3 = false;
        }
        Iterator<UIManagerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().didScheduleMountItems(this);
        }
        if (z2) {
            this.mCommitStartTime = j;
            this.mLayoutTime = j5 - j4;
            this.mFinishTransactionCPPTime = j7 - j6;
            this.mFinishTransactionTime = jUptimeMillis - j6;
            this.mDispatchViewUpdatesTime = SystemClock.uptimeMillis();
        }
        if (z3) {
            sn2.d(mountItem, "MountItem is null");
            if (!z) {
                this.mMountItemDispatcher.addMountItem(mountItem);
                if (UiThreadUtil.isOnUiThread()) {
                    new GuardedRunnable(this.mReactApplicationContext) { // from class: com.facebook.react.fabric.FabricUIManager.2
                        @Override // com.facebook.react.bridge.GuardedRunnable
                        public void runGuarded() {
                            FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                        }
                    }.run();
                }
            } else if (this.mMountingManager.isWaitingForViewAttach(mountItem.getSurfaceId())) {
                this.mMountItemDispatcher.addMountItem(mountItem);
            } else {
                mountItem.execute(this.mMountingManager);
            }
        }
        if (z2) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_START, null, i, j);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START, null, i, j6);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END, null, i, j7);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_START, null, i, j2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_END, null, i, j3);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_START, null, i, j4);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_END, null, i, j5);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES, null, i, j5, i2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_END, null, i);
        }
    }

    private void scheduleReactRevisionMerge(int i) {
        if (!UiThreadUtil.isOnUiThread()) {
            this.mPendingReactRevisionMerges.add(Integer.valueOf(i));
            return;
        }
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.mergeReactRevision(i);
        }
    }

    private void setViewSnapshot(int i, int i2, int i3) {
        getViewTransitionSnapshotManager().setViewSnapshot(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public <T extends View> int addRootView(T t, WritableMap writableMap) {
        String str = TAG;
        ReactSoftExceptionLogger.logSoftException(str, new bz2("Do not call addRootView in Fabric; it is unsupported. Call startSurface instead."));
        ps5 ps5Var = (ps5) t;
        int rootViewTag = ps5Var.getRootViewTag();
        this.mMountingManager.startSurface(rootViewTag, new z97(this.mReactApplicationContext, t.getContext(), ps5Var.getSurfaceID(), rootViewTag), t);
        String jSModuleName = ps5Var.getJSModuleName();
        if (ak4.c.enableFabricLogs()) {
            g12.c(str, "Starting surface for module: %s and reactTag: %d", jSModuleName, Integer.valueOf(rootViewTag));
        }
        sn2.d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurface(rootViewTag, jSModuleName, (NativeMap) writableMap);
        return rootViewTag;
    }

    public void addUIBlock(UIBlock uIBlock) {
        if (ak4.c.useFabricInterop()) {
            getInteropUIBlockListener().addUIBlock(uIBlock);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.add(uIManagerListener);
    }

    public void attachRootView(SurfaceHandlerBinding surfaceHandlerBinding, View view) {
        this.mMountingManager.attachRootView(surfaceHandlerBinding.getSurfaceId(), view, new z97(this.mReactApplicationContext, view.getContext(), surfaceHandlerBinding.getModuleName(), surfaceHandlerBinding.getSurfaceId()));
        surfaceHandlerBinding.setMountable(true);
    }

    public void clearJSResponder() {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.4
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                mountingManager.clearJSResponder();
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return -1;
            }

            public String toString() {
                return "CLEAR_JS_RESPONDER";
            }
        });
    }

    public DispatchCommandMountItem createDispatchCommandMountItemForInterop(int i, int i2, String str, ReadableArray readableArray) {
        try {
            return MountItemFactory.createDispatchCommandMountItem(i, i2, Integer.parseInt(str), readableArray);
        } catch (NumberFormatException unused) {
            return MountItemFactory.createDispatchCommandMountItem(i, i2, str, readableArray);
        }
    }

    public void dispatchCommand(int i, int i2, String str, ReadableArray readableArray) {
        boolean zUseFabricInterop = ak4.c.useFabricInterop();
        MountItemDispatcher mountItemDispatcher = this.mMountItemDispatcher;
        if (zUseFabricInterop) {
            mountItemDispatcher.addViewCommandMountItem(createDispatchCommandMountItemForInterop(i, i2, str, readableArray));
        } else {
            mountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(i, i2, str, readableArray));
        }
    }

    public void experimental_prefetchResources(int i, String str, ReadableMapBuffer readableMapBuffer) {
        this.mMountItemDispatcher.addMountItem(new PrefetchResourcesMountItem(i, str, readableMapBuffer));
    }

    public Integer findNextFocusableElement(int i, int i2, int i3) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return null;
        }
        int i4 = 1;
        if (i3 == 1) {
            i4 = 5;
        } else if (i3 == 2) {
            i4 = 4;
        } else if (i3 == 17) {
            i4 = 3;
        } else if (i3 != 33) {
            if (i3 == 66) {
                i4 = 2;
            } else {
                if (i3 != 130) {
                    return null;
                }
                i4 = 0;
            }
        }
        int iFindNextFocusableElement = fabricUIManagerBinding.findNextFocusableElement(i, i2, i4);
        if (iFindNextFocusableElement == -1) {
            return null;
        }
        return Integer.valueOf(iFindNextFocusableElement);
    }

    public Integer getColor(int i, String[] strArr) {
        z97 context = this.mMountingManager.getSurfaceManagerEnforced(i, "getColor").getContext();
        if (context == null) {
            return null;
        }
        for (String str : strArr) {
            Integer numResolveResourcePath = ColorPropConverter.resolveResourcePath(context, str);
            if (numResolveResourcePath != null) {
                return numResolveResourcePath;
            }
        }
        return null;
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(this.mCommitStartTime));
        map.put("LayoutTime", Long.valueOf(this.mLayoutTime));
        map.put("DispatchViewUpdatesTime", Long.valueOf(this.mDispatchViewUpdatesTime));
        map.put("RunStartTime", Long.valueOf(this.mMountItemDispatcher.getRunStartTime()));
        map.put("BatchedExecutionTime", Long.valueOf(this.mMountItemDispatcher.getBatchedExecutionTime()));
        map.put("FinishFabricTransactionTime", Long.valueOf(this.mFinishTransactionTime));
        map.put("FinishFabricTransactionCPPTime", Long.valueOf(this.mFinishTransactionCPPTime));
        return map;
    }

    public int[] getRelativeAncestorList(int i, int i2) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            return fabricUIManagerBinding.getRelativeAncestorList(i, i2);
        }
        return null;
    }

    public x87 getTextEffectRegistry() {
        return this.mTextEffectRegistry;
    }

    public boolean getThemeData(int i, float[] fArr) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        z97 context = surfaceManager != null ? surfaceManager.getContext() : null;
        if (context == null) {
            g12.u(TAG, "Couldn't get context for surfaceId %d in getThemeData", new Object[]{Integer.valueOf(i)});
            return false;
        }
        EditText editText = new EditText(context);
        WeakHashMap weakHashMap = nw7.a;
        float[] fArr2 = {ak4.A(editText.getPaddingStart()), ak4.A(editText.getPaddingEnd()), ak4.A(editText.getPaddingTop()), ak4.A(editText.getPaddingBottom())};
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[3];
        return true;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void initialize() {
        l12 l12Var = this.mEventDispatcher;
        jz jzVar = this.mBatchEventDispatchedListener;
        l12Var.getClass();
        jzVar.getClass();
        l12Var.A.add(jzVar);
        gr5 gr5Var = ak4.c;
        if (gr5Var.enableFabricLogs()) {
            DevToolsReactPerfLogger devToolsReactPerfLogger = new DevToolsReactPerfLogger();
            this.mDevToolsReactPerfLogger = devToolsReactPerfLogger;
            devToolsReactPerfLogger.addDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.addFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (gr5Var.useFabricInterop()) {
            this.mReactApplicationContext.internal_registerInteropModule(RCTEventEmitter.class, new InteropEventEmitter(this.mReactApplicationContext));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void invalidate() {
        ArrayList arrayList;
        String str = TAG;
        g12.a.getClass();
        if (vo4.l(4)) {
            str.getClass();
            vo4.o(str, 4, "FabricUIManager.invalidate");
        }
        DevToolsReactPerfLogger devToolsReactPerfLogger = this.mDevToolsReactPerfLogger;
        if (devToolsReactPerfLogger != null) {
            devToolsReactPerfLogger.removeDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.removeFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (this.mDestroyed) {
            ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException("Cannot double-destroy FabricUIManager"));
            return;
        }
        this.mDestroyed = true;
        l12 l12Var = this.mEventDispatcher;
        jz jzVar = this.mBatchEventDispatchedListener;
        l12Var.getClass();
        jzVar.getClass();
        l12Var.A.remove(jzVar);
        l12 l12Var2 = this.mEventDispatcher;
        l12Var2.getClass();
        UiThreadUtil.runOnUiThread(new lt1(4, l12Var2));
        this.mReactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        gx7 gx7Var = this.mViewManagerRegistry;
        synchronized (gx7Var) {
            arrayList = new ArrayList(gx7Var.x.values());
        }
        dx7 dx7Var = new dx7(0, arrayList);
        if (UiThreadUtil.isOnUiThread()) {
            dx7Var.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new ex7(0, dx7Var));
        }
        this.mReactApplicationContext.removeLifecycleEventListener(this);
        onHostPause();
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.unregister();
        }
        this.mBinding = null;
        cx7.a();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i, int i2) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager != null) {
            surfaceManager.markActiveTouchForTag(i2);
        }
    }

    public long measure(int i, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, float f2, float f3, float f4) {
        ReactContext context;
        if (i > 0) {
            SurfaceMountingManager surfaceManagerEnforced = this.mMountingManager.getSurfaceManagerEnforced(i, "measure");
            if (surfaceManagerEnforced.getIsStopped()) {
                return 0L;
            }
            context = surfaceManagerEnforced.getContext();
            sn2.d(context, "Context in SurfaceMountingManager is null. surfaceId: " + i);
        } else {
            context = this.mReactApplicationContext;
        }
        return this.mMountingManager.measure(context, str, readableMap, readableMap2, readableMap3, LayoutMetricsConversions.getYogaSize(f, f2), LayoutMetricsConversions.getYogaMeasureMode(f, f2), LayoutMetricsConversions.getYogaSize(f3, f4), LayoutMetricsConversions.getYogaMeasureMode(f3, f4), null);
    }

    public float[] measurePreparedLayout(PreparedLayout preparedLayout, float f, float f2, float f3, float f4) {
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        l78 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        l78 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        r41 r41Var = n97.a;
        preparedLayout.getClass();
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        Layout layout = preparedLayout.a;
        CharSequence text = layout.getText();
        text.getClass();
        Spanned spanned = (Spanned) text;
        int iC = n97.c(layout, preparedLayout.b);
        if (yogaMeasureMode != l78.y) {
            yogaSize = layout.getWidth();
        }
        float fB = n97.b(layout, yogaSize2, yogaMeasureMode2, iC);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf(ak4.A(yogaSize)));
        arrayList.add(Float.valueOf(ak4.A(fB)));
        k97 k97Var = new k97();
        int iP = 0;
        while (iP < spanned.length()) {
            iP = n97.p(layout, spanned, iC, iP, preparedLayout.c, k97Var);
            if (k97Var.a) {
                arrayList.add(Float.valueOf(ak4.A(k97Var.b)));
                arrayList.add(Float.valueOf(ak4.A(k97Var.c)));
                arrayList.add(Float.valueOf(ak4.A(k97Var.d)));
                arrayList.add(Float.valueOf(ak4.A(k97Var.e)));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            obj.getClass();
            fArr[i] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    public long measureText(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2, float f3, float f4, float[] fArr) {
        NativeModule nativeModuleA = this.mViewManagerRegistry.a("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int iP = yh7.p(this.mReactApplicationContext);
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        l78 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        l78 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        nu5 nu5Var = nativeModuleA instanceof nu5 ? (nu5) nativeModuleA : null;
        x87 x87Var = this.mTextEffectRegistry;
        r41 r41Var = n97.a;
        assets.getClass();
        readableMapBuffer.getClass();
        readableMapBuffer2.getClass();
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        Layout layoutF = n97.f(assets, iP, readableMapBuffer, readableMapBuffer2, yogaSize, yogaMeasureMode, yogaSize2, yogaMeasureMode2, nu5Var, x87Var);
        int iP2 = 0;
        int i = readableMapBuffer2.e(0) ? readableMapBuffer2.getInt(0) : -1;
        CharSequence text = layoutF.getText();
        text.getClass();
        Spanned spanned = (Spanned) text;
        int iC = n97.c(layoutF, i);
        if (yogaMeasureMode != l78.y) {
            yogaSize = layoutF.getWidth();
        }
        float fB = n97.b(layoutF, yogaSize2, yogaMeasureMode2, iC);
        if (fArr != null) {
            k97 k97Var = new k97();
            int i2 = 0;
            while (iP2 < spanned.length()) {
                iP2 = n97.p(layoutF, spanned, iC, iP2, 0.0f, k97Var);
                if (k97Var.a) {
                    fArr[i2] = ak4.A(k97Var.b);
                    fArr[i2 + 1] = ak4.A(k97Var.c);
                    i2 += 2;
                }
            }
        }
        return ((long) Float.floatToRawIntBits(ak4.A(fB))) | (((long) Float.floatToRawIntBits(ak4.A(yogaSize))) << 32);
    }

    public void onAllAnimationsComplete() {
        this.mDriveCxxAnimations = false;
    }

    public void onAnimationStarted() {
        this.mDriveCxxAnimations = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.mDispatchUIFrameCallback.pause();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mDispatchUIFrameCallback.resume();
    }

    public void onRequestEventBeat() {
        this.mEventDispatcher.b();
    }

    public void onTransactionAvailable(int i) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return;
        }
        this.mMountItemDispatcher.addMountItem(new PullTransactionMountItem(i, fabricUIManagerBinding));
        if (UiThreadUtil.isOnUiThread()) {
            this.mMountItemDispatcher.tryDispatchMountItems();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public PreparedLayout prepareTextLayout(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2, float f3, float f4) {
        NativeModule nativeModuleA = this.mViewManagerRegistry.a("RCTText");
        AssetManager assets = this.mReactApplicationContext.getAssets();
        int iP = yh7.p(this.mReactApplicationContext);
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        l78 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        l78 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        nu5 nu5Var = nativeModuleA instanceof nu5 ? (nu5) nativeModuleA : null;
        x87 x87Var = this.mTextEffectRegistry;
        r41 r41Var = n97.a;
        assets.getClass();
        readableMapBuffer.getClass();
        ByteBuffer byteBuffer = readableMapBuffer.x;
        readableMapBuffer2.getClass();
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        f14 f14Var = f14.B;
        ReadableMapBuffer readableMapBufferA = readableMapBuffer.a(byteBuffer.getInt(readableMapBuffer.d(2, f14Var)) + readableMapBuffer.c(readableMapBuffer.z));
        int[] iArr = new int[readableMapBufferA.z];
        Spannable spannableG = n97.g(assets, iP, readableMapBufferA, nu5Var, iArr, x87Var);
        q87 q87VarL = t73.l(readableMapBuffer.a(byteBuffer.getInt(readableMapBuffer.d(4, f14Var)) + readableMapBuffer.c(readableMapBuffer.z)));
        TextPaint textPaint = new TextPaint(1);
        n97.q(textPaint, q87VarL, assets, iP);
        qv4 qv4VarD = n97.d(spannableG, textPaint, readableMapBuffer, readableMapBuffer2, yogaSize, yogaMeasureMode, yogaSize2, yogaMeasureMode2);
        Layout layout = (Layout) qv4VarD.z;
        int i = readableMapBuffer2.e(0) ? readableMapBuffer2.getInt(0) : -1;
        String string = readableMapBuffer2.e(8) ? readableMapBuffer2.getString(8) : null;
        float f5 = 0.0f;
        if (string != null) {
            int height = layout.getHeight();
            float fB = n97.b(layout, yogaSize2, yogaMeasureMode2, n97.c(layout, i));
            float f6 = height;
            if (f6 <= fB) {
                switch (string.hashCode()) {
                    case -1383228885:
                        if (!string.equals("bottom")) {
                            g12.s("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        } else {
                            f5 = fB - f6;
                        }
                        break;
                    case -1364013995:
                        if (!string.equals("center")) {
                            g12.s("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        } else {
                            f5 = (fB - f6) / 2.0f;
                        }
                        break;
                    case 115029:
                        if (!string.equals("top")) {
                            g12.s("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        }
                        break;
                    case 3005871:
                        if (!string.equals("auto")) {
                            g12.s("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        }
                        break;
                    default:
                        g12.s("ReactNative", "Invalid textAlignVertical: ".concat(string));
                        break;
                }
            }
        }
        return new PreparedLayout(layout, i, f5, iArr, qv4VarD.x, qv4VarD.y);
    }

    public void prependUIBlock(UIBlock uIBlock) {
        if (ak4.c.useFabricInterop()) {
            getInteropUIBlockListener().prependUIBlock(uIBlock);
        }
    }

    @Override // defpackage.a57
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3, boolean z2, long j) {
        if (this.mDestroyed) {
            g12.g(TAG, "Attempted to receiveEvent after destruction");
            return;
        }
        if (z2) {
            UiThreadUtil.assertOnUiThread();
            EventEmitterWrapper eventEmitter = this.mMountingManager.getEventEmitter(i, i2);
            if (eventEmitter != null) {
                if (this.mSynchronousEvents.add(new SynchronousEvent(i, i2, str))) {
                    eventEmitter.dispatchEventSynchronously(str, writableMap, j);
                    return;
                }
                return;
            }
        }
        this.mMountingManager.dispatchEvent(i, i2, str, z, writableMap, i3, j);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("top") ? "on".concat(str.substring(3)) : str;
    }

    @Override // com.facebook.react.bridge.UIManager, com.facebook.react.fabric.interop.UIBlockViewResolver
    public View resolveView(int i) {
        UiThreadUtil.assertOnUiThread();
        SurfaceMountingManager surfaceManagerForView = this.mMountingManager.getSurfaceManagerForView(i);
        if (surfaceManagerForView == null || surfaceManagerForView.getIsStopped()) {
            return null;
        }
        return surfaceManagerForView.getView(i);
    }

    public PreparedLayout reusePreparedLayoutWithNewReactTags(PreparedLayout preparedLayout, int[] iArr) {
        return new PreparedLayout(preparedLayout.a, preparedLayout.b, preparedLayout.c, iArr, preparedLayout.e, preparedLayout.f);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sendAccessibilityEvent(int i, int i2) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(-1, i, i2));
    }

    public void sendAccessibilityEventFromJS(int i, int i2, String str) {
        int i3;
        if ("focus".equals(str)) {
            i3 = 8;
        } else if ("windowStateChange".equals(str)) {
            i3 = 32;
        } else if ("click".equals(str)) {
            i3 = 1;
        } else {
            if (!"viewHoverEnter".equals(str)) {
                p70.s(dr0.i("sendAccessibilityEventFromJS: invalid eventType ", str));
                return;
            }
            i3 = IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(i, i2, i3));
    }

    public void setBinding(FabricUIManagerBinding fabricUIManagerBinding) {
        this.mBinding = fabricUIManagerBinding;
    }

    public void setJSResponder(final int i, final int i2, final int i3, final boolean z) {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.3
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(i);
                if (surfaceManager != null) {
                    surfaceManager.setJSResponder(i2, i3, z);
                    return;
                }
                g12.g(FabricUIManager.TAG, "setJSResponder skipped, surface no longer available [" + i + "]");
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return i;
            }

            public String toString() {
                return String.format("SET_JS_RESPONDER [%d] [surface:%d]", Integer.valueOf(i2), Integer.valueOf(i));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t, String str, WritableMap writableMap, int i, int i2) {
        int rootViewTag = ((ps5) t).getRootViewTag();
        Context context = t.getContext();
        z97 z97Var = new z97(this.mReactApplicationContext, context, str, rootViewTag);
        if (ak4.c.enableFabricLogs()) {
            g12.c(TAG, "Starting surface for module: %s and reactTag: %d", str, Integer.valueOf(rootViewTag));
        }
        this.mMountingManager.startSurface(rootViewTag, z97Var, t);
        Point pointT = UiThreadUtil.isOnUiThread() ? e74.t(t) : new Point(0, 0);
        sn2.d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithConstraints(rootViewTag, str, (NativeMap) writableMap, LayoutMetricsConversions.getMinSize(i), LayoutMetricsConversions.getMaxSize(i), LayoutMetricsConversions.getMinSize(i2), LayoutMetricsConversions.getMaxSize(i2), pointT.x, pointT.y, qs5.x(context), context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true));
        return rootViewTag;
    }

    public void stopSurface(SurfaceHandlerBinding surfaceHandlerBinding) {
        if (!surfaceHandlerBinding.isRunning()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to stop surface that hasn't started yet"));
            return;
        }
        this.mMountingManager.stopSurface(surfaceHandlerBinding.getSurfaceId());
        sn2.d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurfaceWithSurfaceHandler(surfaceHandlerBinding);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i, int i2) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager != null) {
            surfaceManager.sweepActiveTouchForTag(i2);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        int i2 = this.mCurrentSynchronousCommitNumber;
        this.mCurrentSynchronousCommitNumber = i2 + 1;
        SynchronousMountItem synchronousMountItem = new SynchronousMountItem(i, readableMap);
        if (!this.mMountingManager.getViewExists(i)) {
            this.mMountItemDispatcher.addMountItem(synchronousMountItem);
            return;
        }
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START, null, i2);
        if (ak4.c.enableFabricLogs()) {
            g12.c(TAG, "SynchronouslyUpdateViewOnUIThread for tag %d: %s", Integer.valueOf(i), IS_DEVELOPMENT_ENVIRONMENT ? readableMap.toHashMap().toString() : "<hidden>");
        }
        synchronousMountItem.execute(this.mMountingManager);
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END, null, i2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i, int i2, int i3, int i4, int i5) {
        boolean z;
        boolean z2;
        if (ak4.c.enableFabricLogs()) {
            g12.b(TAG, "Updating Root Layout Specs for [%d]", Integer.valueOf(i));
        }
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new bz2(pa3.g(i, "Cannot updateRootLayoutSpecs on surfaceId that does not exist: ")));
            return;
        }
        z97 context = surfaceManager.getContext();
        if (context != null) {
            boolean zX = qs5.x(context);
            z2 = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
            z = zX;
        } else {
            z = false;
            z2 = false;
        }
        sn2.d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.setConstraints(i, LayoutMetricsConversions.getMinSize(i2), LayoutMetricsConversions.getMaxSize(i2), LayoutMetricsConversions.getMinSize(i3), LayoutMetricsConversions.getMaxSize(i3), i4, i5, z, z2);
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public class MountItemDispatchListener implements MountItemDispatcher.ItemDispatchListener {
        private MountItemDispatchListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$didMountItems$0() {
            FabricUIManager.this.mMountNotificationScheduled = false;
            List list = FabricUIManager.this.mSurfaceIdsWithPendingMountNotification;
            FabricUIManager.this.mSurfaceIdsWithPendingMountNotification = new ArrayList();
            FabricUIManagerBinding fabricUIManagerBinding = FabricUIManager.this.mBinding;
            if (fabricUIManagerBinding == null || FabricUIManager.this.mDestroyed) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fabricUIManagerBinding.reportMount(((Integer) it.next()).intValue());
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didDispatchMountItems() {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didDispatchMountItems(FabricUIManager.this);
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didMountItems(List<? extends MountItem> list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didMountItems(FabricUIManager.this);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            for (MountItem mountItem : list) {
                if (mountItem != null && mountItem.getSurfaceId() != -1 && !FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.contains(Integer.valueOf(mountItem.getSurfaceId()))) {
                    FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.add(Integer.valueOf(mountItem.getSurfaceId()));
                }
            }
            if (FabricUIManager.this.mMountNotificationScheduled || FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.isEmpty()) {
                return;
            }
            FabricUIManager.this.mMountNotificationScheduled = true;
            UiThreadUtil.getUiThreadHandler().postAtFrontOfQueue(new Runnable() { // from class: com.facebook.react.fabric.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.x.lambda$didMountItems$0();
                }
            });
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void willMountItems(List<? extends MountItem> list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).willMountItems(FabricUIManager.this);
            }
        }

        public /* synthetic */ MountItemDispatchListener(FabricUIManager fabricUIManager, int i) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    public class DispatchUIFrameCallback extends yp2 {
        private volatile boolean mIsMountingEnabled;
        private boolean mIsScheduled;
        private boolean mShouldSchedule;

        private DispatchUIFrameCallback(ReactContext reactContext) {
            super(reactContext);
            this.mIsMountingEnabled = true;
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        private void schedule() {
            if (this.mIsScheduled || !this.mShouldSchedule) {
                return;
            }
            this.mIsScheduled = true;
            jn5 jn5Var = jn5.f;
            if (jn5Var != null) {
                jn5Var.b(in5.y, this);
            } else {
                a66.m("ReactChoreographer needs to be initialized.");
            }
        }

        @Override // defpackage.yp2
        public void doFrameGuarded(long j) {
            FabricUIManagerBinding fabricUIManagerBinding;
            this.mIsScheduled = false;
            if (!this.mIsMountingEnabled) {
                g12.s(FabricUIManager.TAG, "Not flushing pending UI operations: exception was previously thrown");
                return;
            }
            if (FabricUIManager.this.mDestroyed) {
                g12.s(FabricUIManager.TAG, "Not flushing pending UI operations: FabricUIManager is destroyed");
                return;
            }
            if (ak4.c.enableFabricCommitBranching() && (fabricUIManagerBinding = FabricUIManager.this.mBinding) != null) {
                while (true) {
                    Integer num = (Integer) FabricUIManager.this.mPendingReactRevisionMerges.poll();
                    if (num == null) {
                        break;
                    } else {
                        fabricUIManagerBinding.mergeReactRevision(num.intValue());
                    }
                }
            }
            if ((FabricUIManager.this.mDriveCxxAnimations || ak4.c.cxxNativeAnimatedEnabled()) && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.driveCxxAnimations();
            }
            gr5 gr5Var = ak4.c;
            if (!gr5Var.disableViewPreallocationAndroid() && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.drainPreallocateViewsQueue();
            }
            try {
                try {
                    FabricUIManager.this.mMountItemDispatcher.dispatchPreMountItems(j);
                    FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                    schedule();
                    if (gr5Var.useSharedAnimatedBackend() && FabricUIManager.this.mBinding != null) {
                        FabricUIManager.this.mBinding.driveAnimationBackend(j);
                    }
                    FabricUIManager.this.mSynchronousEvents.clear();
                } catch (Exception e) {
                    g12.h(FabricUIManager.TAG, "Exception thrown when executing UIFrameGuarded", e);
                    this.mIsMountingEnabled = false;
                    throw e;
                }
            } catch (Throwable th) {
                schedule();
                throw th;
            }
        }

        public void pause() {
            jn5 jn5Var = jn5.f;
            if (jn5Var == null) {
                a66.m("ReactChoreographer needs to be initialized.");
                return;
            }
            jn5Var.d(in5.y, this);
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        public void resume() {
            this.mShouldSchedule = true;
            schedule();
        }

        public /* synthetic */ DispatchUIFrameCallback(FabricUIManager fabricUIManager, ReactApplicationContext reactApplicationContext) {
            this((ReactContext) reactApplicationContext);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, int i2, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, String str, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Deprecated
    public void dispatchCommand(int i, int i2, int i3, ReadableArray readableArray) {
        this.mMountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(i, i2, i3, readableArray));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i) {
        this.mMountingManager.stopSurface(i);
        sn2.d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurface(i);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int i, int i2, String str, WritableMap writableMap) {
        receiveEvent(i, i2, str, false, writableMap, 2);
    }

    @Deprecated
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3) {
        receiveEvent(i, i2, str, z, writableMap, i3, false, SystemClock.uptimeMillis());
    }

    @Deprecated
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3, boolean z2) {
        receiveEvent(i, i2, str, z, writableMap, i3, z2, SystemClock.uptimeMillis());
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int i, String str, WritableMap writableMap) {
        receiveEvent(-1, i, str, false, writableMap, 2);
    }

    public void startSurface(SurfaceHandlerBinding surfaceHandlerBinding, Context context, View view) {
        int iP;
        if (view instanceof ps5) {
            iP = ((ps5) view).getRootViewTag();
        } else {
            iP = qs5.p();
        }
        this.mMountingManager.startSurface(iP, new z97(this.mReactApplicationContext, context, surfaceHandlerBinding.getModuleName(), iP), view);
        sn2.d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithSurfaceHandler(iP, surfaceHandlerBinding, view != null);
    }
}
