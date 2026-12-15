package com.facebook.react.internal.featureflags;

import com.facebook.imageutils.JfifUtil;
import com.facebook.soloader.SoLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\bB\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0006\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0007\u0010\u0004J\u0010\u0010\b\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\b\u0010\u0004J\u0010\u0010\t\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\t\u0010\u0004J\u0010\u0010\n\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\n\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u000b\u0010\u0004J\u0010\u0010\f\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\f\u0010\u0004J\u0010\u0010\r\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\r\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u000e\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u000f\u0010\u0004J\u0010\u0010\u0010\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0010\u0010\u0004J\u0010\u0010\u0011\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0011\u0010\u0004J\u0010\u0010\u0012\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0012\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0013\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0014\u0010\u0004J\u0010\u0010\u0015\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0015\u0010\u0004J\u0010\u0010\u0016\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0004J\u0010\u0010\u0017\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0017\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0018\u0010\u0004J\u0010\u0010\u0019\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0004J\u0010\u0010\u001a\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001a\u0010\u0004J\u0010\u0010\u001b\u001a\u00020\u0002H\u0087 ¢" +
    "\u0006\u0004\b\u001b\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001c\u0010\u0004J\u0010\u0010\u001d\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001d\u0010\u0004J\u0010\u0010\u001e\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001e\u0010\u0004J\u0010\u0010\u001f\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u001f\u0010\u0004J\u0010\u0010 \u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b \u0010\u0004J\u0010\u0010!\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b!\u0010\u0004J\u0010\u0010\"\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\"\u0010\u0004J\u0010\u0010#\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b#\u0010\u0004J\u0010\u0010$\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b$\u0010\u0004J\u0010\u0010%\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b%\u0010\u0004J\u0010\u0010&\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b&\u0010\u0004J\u0010\u0010'\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b'\u0010\u0004J\u0010\u0010(\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b(\u0010\u0004J\u0010\u0010)\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b)\u0010\u0004J\u0010\u0010*\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b*\u0010\u0004J\u0010\u0010+\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b+\u0010\u0004J\u0010\u0010,\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b,\u0010\u0004J\u0010\u0010-\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b-\u0010\u0004J\u0010\u0010.\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b.\u0010\u0004J\u0010\u0010/\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b/\u0010\u0004J\u0010\u00100\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b0\u0010\u0004J\u0010\u00101\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b1\u0010\u0004J\u0010\u00102\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b2\u0010\u0004J\u0010\u00103\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b3\u0010\u0004J\u0010\u00104\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b4\u0010\u0004J\u0010\u00105\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b5\u0010\u0004J\u0010\u00106\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b6\u0010\u0004J\u0010\u00107\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b7\u0010\u0004J\u0010\u00108\u001a\u00020\u0002H\u0087 ¢" +
    "\u0006\u0004\b8\u0010\u0004J\u0010\u00109\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b9\u0010\u0004J\u0010\u0010:\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b:\u0010\u0004J\u0010\u0010;\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b;\u0010\u0004J\u0010\u0010<\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b<\u0010\u0004J\u0010\u0010=\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b=\u0010\u0004J\u0010\u0010>\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b>\u0010\u0004J\u0010\u0010?\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b?\u0010\u0004J\u0010\u0010@\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b@\u0010\u0004J\u0010\u0010A\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bA\u0010\u0004J\u0010\u0010B\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bB\u0010\u0004J\u0010\u0010C\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bC\u0010\u0004J\u0010\u0010D\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bD\u0010\u0004J\u0010\u0010F\u001a\u00020EH\u0087 ¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bH\u0010\u0004J\u0010\u0010I\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bI\u0010\u0004J\u0010\u0010J\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bJ\u0010\u0004J\u0010\u0010K\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bK\u0010\u0004J\u0010\u0010L\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bL\u0010\u0004J\u0010\u0010M\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bM\u0010\u0004J\u0010\u0010N\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bN\u0010\u0004J\u0010\u0010O\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bO\u0010\u0004J\u0010\u0010P\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bP\u0010\u0004J\u0010\u0010Q\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bQ\u0010\u0004J\u0010\u0010R\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bR\u0010\u0004J\u0010\u0010S\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bS\u0010\u0004J\u0010\u0010T\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bT\u0010\u0004J\u0010\u0010U\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bU\u0010\u0004J\u0010\u0010V\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bV\u0010\u0004J\u0010\u0010W\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bW\u0010\u0004J\u0010\u0010X\u001a\u00020" +
    "\u0002H\u0087 ¢\u0006\u0004\bX\u0010\u0004J\u0010\u0010Y\u001a\u00020EH\u0087 ¢\u0006\u0004\bY\u0010GJ\u0010\u0010Z\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\bZ\u0010\u0004J\u0010\u0010[\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b[\u0010\u0004J\u0010\u0010\\\u001a\u00020EH\u0087 ¢\u0006\u0004\b\\\u0010GJ\u0018\u0010_\u001a\u00020^2\u0006\u0010]\u001a\u00020\u0001H\u0087 ¢\u0006\u0004\b_\u0010`J\u0010\u0010a\u001a\u00020^H\u0087 ¢\u0006\u0004\ba\u0010bJ\u001a\u0010d\u001a\u0004\u0018\u00010c2\u0006\u0010]\u001a\u00020\u0001H\u0087 ¢\u0006\u0004\bd\u0010e¨\u0006f"}, d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;", "", "", "commonTestFlag", "()Z", "cdpInteractionMetricsEnabled", "cxxNativeAnimatedEnabled", "defaultTextToOverflowHidden", "disableEarlyViewCommandExecution", "disableImageViewPreallocationAndroid", "disableMountItemReorderingAndroid", "disableSubviewClippingAndroid", "disableTextLayoutManagerCacheAndroid", "disableViewPreallocationAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableBufferedCallInvoker", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerRootViewAttachment", "enableExclusivePropsUpdateAndroid", "enableFabricCommitBranching", "enableFabricLogs", "enableFlexboxAutoMinSizeInStrictMode", "enableFontScaleChangesUpdatingLayout", "enableIOSCompressedTextFrameAdjustment", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableImagePrefetchingAndroid", "enableImageTransparentTintColor", "enableImmediateUpdateModeForContentOffsetChanges", "enableImperativeEvents", "enableImperativeFocus", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableIntersectionObserverByDefault", "enableKeyEvents", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableMountingCoordinatorPullModelAndroid",
    "enableMutationObserverByDefault", "enableNativeCSSParsing", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableResizeObserverByDefault", "enableSwiftUIBasedFilters", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForImage", "enableViewRecyclingForScrollView", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewContainerStateExperimental", "fixDifferentiatorParentTagForUnflattenCase", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fixYogaFlexBasisFitContentInMainAxis", "fuseboxAssertSingleHostState", "fuseboxEnabledRelease", "fuseboxFrameRecordingEnabled", "fuseboxScreenshotCaptureEnabled", "fuseboxWebSocketEventsEnabled", "optimizedAnimatedPropUpdates", "overrideBySynchronousMountPropsAtMountingAndroid", "perfIssuesEnabled", "perfMonitorV2Enabled", "", "preparedTextCacheSize", "()D", "preventShadowTreeCommitExhaustion", "redBoxV2Android", "redBoxV2IOS", "shouldPressibilityUseW3CPointerEventsForHover", "shouldTriggerResponderTransferOnScrollAndroid", "skipActivityIdentityAssertionOnHostPause", "syncAndroidClipBoundsWithOverflow", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "updateRuntimeShadowNodeReferencesOnCommitThread", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeViewConfigsInBridgelessMode", "useNestedScrollViewAndroid", "useSharedAnimatedBackend", "useTraitHiddenOnAndroid", "useTurboModuleInterop", "viewCullingOutsetRatio", "viewTransitionEnabled", "viewTransitionUseHardwareBitmapAndroid", "virtualViewPrerenderRatio", "provider", "", "override", "(Ljava/lang/Object;)V", "dangerouslyReset", "()V", "", "dangerouslyForceOverride", "(Ljava/lang/Object;)Ljava/lang/String;", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ReactNativeFeatureFlagsCxxInterop {
    static {
        SoLoader.m("react_featureflagsjni");
    }

    public static final native boolean cdpInteractionMetricsEnabled();

    public static final native boolean commonTestFlag();

    public static final native boolean cxxNativeAnimatedEnabled();

    public static final native String dangerouslyForceOverride(Object provider);

    public static final native void dangerouslyReset();

    public static final native boolean defaultTextToOverflowHidden();

    public static final native boolean disableEarlyViewCommandExecution();

    public static final native boolean disableImageViewPreallocationAndroid();

    public static final native boolean disableMountItemReorderingAndroid();

    public static final native boolean disableSubviewClippingAndroid();

    public static final native boolean disableTextLayoutManagerCacheAndroid();

    public static final native boolean disableViewPreallocationAndroid();

    public static final native boolean enableAccessibilityOrder();

    public static final native boolean enableAccumulatedUpdatesInRawPropsAndroid();

    public static final native boolean enableAndroidTextMeasurementOptimizations();

    public static final native boolean enableBridgelessArchitecture();

    public static final native boolean enableBufferedCallInvoker();

    public static final native boolean enableCppPropsIteratorSetter();

    public static final native boolean enableCustomFocusSearchOnClippedElementsAndroid();

    public static final native boolean enableDestroyShadowTreeRevisionAsync();

    public static final native boolean enableDoubleMeasurementFixAndroid();

    public static final native boolean enableEagerRootViewAttachment();

    public static final native boolean enableExclusivePropsUpdateAndroid();

    public static final native boolean enableFabricCommitBranching();

    public static final native boolean enableFabricLogs();

    public static final native boolean enableFlexboxAutoMinSizeInStrictMode();

    public static final native boolean enableFontScaleChangesUpdatingLayout();

    public static final native boolean enableIOSCompressedTextFrameAdjustment();

    public static final native boolean enableIOSTextBaselineOffsetPerLine();

    public static final native boolean enableIOSViewClipToPaddingBox();

    public static final native boolean enableImagePrefetchingAndroid();

    public static final native boolean enableImageTransparentTintColor();

    public static final native boolean enableImmediateUpdateModeForContentOffsetChanges();

    public static final native boolean enableImperativeEvents();

    public static final native boolean enableImperativeFocus();

    public static final native boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    public static final native boolean enableIntersectionObserverByDefault();

    public static final native boolean enableKeyEvents();

    public static final native boolean enableLayoutAnimationsOnAndroid();

    public static final native boolean enableLayoutAnimationsOnIOS();

    public static final native boolean enableModuleArgumentNSNullConversionIOS();

    public static final native boolean enableMountingCoordinatorPullModelAndroid();

    public static final native boolean enableMutationObserverByDefault();

    public static final native boolean enableNativeCSSParsing();

    public static final native boolean enablePreparedTextLayout();

    public static final native boolean enablePropsUpdateReconciliationAndroid();

    public static final native boolean enableResizeObserverByDefault();

    public static final native boolean enableSwiftUIBasedFilters();

    public static final native boolean enableViewCulling();

    public static final native boolean enableViewRecycling();

    public static final native boolean enableViewRecyclingForImage();

    public static final native boolean enableViewRecyclingForScrollView();

    public static final native boolean enableViewRecyclingForText();

    public static final native boolean enableViewRecyclingForView();

    public static final native boolean enableVirtualViewContainerStateExperimental();

    public static final native boolean fixDifferentiatorParentTagForUnflattenCase();

    public static final native boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    public static final native boolean fixYogaFlexBasisFitContentInMainAxis();

    public static final native boolean fuseboxAssertSingleHostState();

    public static final native boolean fuseboxEnabledRelease();

    public static final native boolean fuseboxFrameRecordingEnabled();

    public static final native boolean fuseboxScreenshotCaptureEnabled();

    public static final native boolean fuseboxWebSocketEventsEnabled();

    public static final native boolean optimizedAnimatedPropUpdates();

    public static final native void override(Object provider);

    public static final native boolean overrideBySynchronousMountPropsAtMountingAndroid();

    public static final native boolean perfIssuesEnabled();

    public static final native boolean perfMonitorV2Enabled();

    public static final native double preparedTextCacheSize();

    public static final native boolean preventShadowTreeCommitExhaustion();

    public static final native boolean redBoxV2Android();

    public static final native boolean redBoxV2IOS();

    public static final native boolean shouldPressibilityUseW3CPointerEventsForHover();

    public static final native boolean shouldTriggerResponderTransferOnScrollAndroid();

    public static final native boolean skipActivityIdentityAssertionOnHostPause();

    public static final native boolean syncAndroidClipBoundsWithOverflow();

    public static final native boolean traceTurboModulePromiseRejectionsOnAndroid();

    public static final native boolean updateRuntimeShadowNodeReferencesOnCommit();

    public static final native boolean updateRuntimeShadowNodeReferencesOnCommitThread();

    public static final native boolean useAlwaysAvailableJSErrorHandling();

    public static final native boolean useFabricInterop();

    public static final native boolean useNativeViewConfigsInBridgelessMode();

    public static final native boolean useNestedScrollViewAndroid();

    public static final native boolean useSharedAnimatedBackend();

    public static final native boolean useTraitHiddenOnAndroid();

    public static final native boolean useTurboModuleInterop();

    public static final native double viewCullingOutsetRatio();

    public static final native boolean viewTransitionEnabled();

    public static final native boolean viewTransitionUseHardwareBitmapAndroid();

    public static final native double virtualViewPrerenderRatio();
}
