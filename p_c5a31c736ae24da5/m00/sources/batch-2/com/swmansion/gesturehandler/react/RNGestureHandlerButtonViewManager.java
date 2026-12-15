package com.swmansion.gesturehandler.react;

import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.razorpay.rn.RazorpayModuleImpl;
import com.testranker.android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u008f\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0002\u0090\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0014H\u0017¢\u0006\u0004\b \u0010\u0017J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0014H\u0017¢\u0006\u0004\b&\u0010\u0017J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!H\u0017¢" +
    "\u0006\u0004\b(\u0010$J\u001f\u0010*\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0014H\u0017¢\u0006\u0004\b*\u0010\u0017J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0014H\u0017¢\u0006\u0004\b,\u0010\u0017J\u001f\u0010/\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0017¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b2\u00100J\u001f\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b3\u00100J\u001f\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b4\u00100J\u001f\u00105\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b5\u00100J\u001f\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b6\u00100J\u001f\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0017¢\u0006\u0004\b7\u00100J!\u00109\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b;\u0010:J!\u0010<\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b<\u0010:J!\u0010=\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b=\u0010:J!\u0010>\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b>\u0010:J!\u0010?\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b?\u0010:J!\u0010@\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b@\u0010:J!\u0010A\u001a\u00020\r2\u0006\u0010\f\u001a" +
    "\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bA\u0010:J!\u0010B\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bB\u0010:J!\u0010C\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bC\u0010:J!\u0010E\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\bE\u0010\u001aJ!\u0010G\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\bG\u0010\u001aJ\u001f\u0010I\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bK\u0010JJ\u001f\u0010L\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bL\u0010JJ\u001f\u0010M\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bM\u0010JJ\u001f\u0010N\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bN\u0010JJ\u001f\u0010O\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bO\u0010JJ\u001f\u0010P\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bP\u0010JJ\u001f\u0010Q\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bQ\u0010JJ\u001f\u0010R\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bR\u0010JJ\u001f\u0010S\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bS\u0010JJ\u001f\u0010T\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bT\u0010JJ\u001f\u0010U\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bU\u0010JJ" +
    "\u001f\u0010V\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020HH\u0017¢\u0006\u0004\bV\u0010JJ!\u0010X\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010W\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bX\u0010:J\u001f\u0010Z\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020!H\u0017¢\u0006\u0004\bZ\u0010$J\u001f\u0010\\\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010[\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\\\u0010\u0017J\u001f\u0010^\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010]\u001a\u00020\u0014H\u0017¢\u0006\u0004\b^\u0010\u0017J\u001f\u0010_\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\b_\u0010$J\u001f\u0010`\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\b`\u0010$J\u001f\u0010a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\ba\u0010$J\u001f\u0010b\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\bb\u0010$J\u001f\u0010c\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0014H\u0017¢\u0006\u0004\bc\u0010\u0017J\u001f\u0010e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010d\u001a\u00020-H\u0017¢\u0006\u0004\be\u00100J\u001f\u0010g\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010f\u001a\u00020-H\u0017¢\u0006\u0004\bg\u00100J\u001f\u0010i\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010h\u001a\u00020-H\u0017¢\u0006\u0004\bi\u00100J\u001f\u0010k\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010j\u001a\u00020-H\u0017¢\u0006\u0004\bk\u00100J!\u0010m\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010l\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bm\u0010:J\u001f\u0010o\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010n\u001a\u00020-H\u0017¢\u0006\u0004\bo\u00100J\u001f\u0010q\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006" +
    "\u0010p\u001a\u00020-H\u0017¢\u0006\u0004\bq\u00100J\u001f\u0010s\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010r\u001a\u00020-H\u0017¢\u0006\u0004\bs\u00100J\u001f\u0010u\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010t\u001a\u00020-H\u0017¢\u0006\u0004\bu\u00100J\u001f\u0010w\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010v\u001a\u00020-H\u0017¢\u0006\u0004\bw\u00100J\u001f\u0010x\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\bx\u0010$J\u001f\u0010y\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0017¢\u0006\u0004\by\u0010$J!\u0010{\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010z\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b{\u0010\u001aJ\u0017\u0010|\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b|\u0010\u000fJ\u0017\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010}H\u0014¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0080\u0001\u001a\u00020\u001bH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J,\u0010\u0086\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0006\u00101\u001a\u00020HH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0019\u0010\u0088\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u000fJ\u0019\u0010\u0089\u0001\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0005\b\u0089\u0001\u0010\u000fJ\u001b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001d\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lhj5;", "<init>", "()V", "", "getName", "()Ljava/lang/String;",
    "Lz97;", "context", "createViewInstance", "(Lz97;)Lhj5;", "view", "", "onDropViewInstance", "(Lhj5;)V", "", "handlerTag", "setHandlerTag", "(Lhj5;D)V", "", "cancelOnLeave", "setCancelOnLeave", "(Lhj5;Z)V", "gestureTestID", "setGestureTestID", "(Lhj5;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "gestureHitSlop", "setGestureHitSlop", "(Lhj5;Lcom/facebook/react/bridge/ReadableMap;)V", "hasLongPressHandler", "setHasLongPressHandler", "", "moduleId", "setModuleId", "(Lhj5;I)V", "useDrawableOnForeground", "setForeground", "backgroundColor", "setBackgroundColor", "useBorderlessDrawable", "setBorderless", "enabled", "setEnabled", "", "borderWidth", "setBorderWidth", "(Lhj5;F)V", "value", "setBorderLeftWidth", "setBorderRightWidth", "setBorderTopWidth", "setBorderBottomWidth", "setBorderStartWidth", "setBorderEndWidth", "borderColor", "setBorderColor", "(Lhj5;Ljava/lang/Integer;)V", "setBorderLeftColor", "setBorderRightColor", "setBorderTopColor", "setBorderBottomColor", "setBorderStartColor", "setBorderEndColor", "setBorderBlockColor", "setBorderBlockEndColor", "setBorderBlockStartColor", "borderStyle", "setBorderStyle", "overflow", "setOverflow", "Lcom/facebook/react/bridge/Dynamic;", "setBorderRadius", "(Lhj5;Lcom/facebook/react/bridge/Dynamic;)V", "setBorderTopLeftRadius", "setBorderTopRightRadius", "setBorderBottomRightRadius", "setBorderBottomLeftRadius", "setBorderTopStartRadius", "setBorderTopEndRadius", "setBorderBottomStartRadius", "setBorderBottomEndRadius", "setBorderEndEndRadius", "setBorderEndStartRadius", "setBorderStartEndRadius", "setBorderStartStartRadius", "rippleColor", "setRippleColor", "rippleRadius", "setRippleRadius", "exclusive", "setExclusive", "touchSoundDisabled", "setTouchSoundDisabled", "setTapAnimationInDuration", "setTapAnimationOutDuration", "setLongPressDuration", "setLongPressAnimationOutDuration", "setNeedsOffscreenAlphaCompositing", "defaultOpacity", "setDefaultOpacity", "targetOpacity", "setActiveOpacity", "defaultScale", "setDefaultScale", "activeScale", "setActiveScale",
    "underlayColor", "setUnderlayColor", "defaultUnderlayOpacity", "setDefaultUnderlayOpacity", "activeUnderlayOpacity", "setActiveUnderlayOpacity", "hoverOpacity", "setHoverOpacity", "hoverScale", "setHoverScale", "hoverUnderlayOpacity", "setHoverUnderlayOpacity", "setHoverAnimationInDuration", "setHoverAnimationOutDuration", "pointerEvents", "setPointerEvents", "onAfterUpdateTransaction", "Lyw7;", "getDelegate", "()Lyw7;", "hitSlop", "Lbl4;", "parseHitSlop", "(Lcom/facebook/react/bridge/ReadableMap;)Lbl4;", "Lr30;", "prop", "setBorderRadiusInternal", "(Lhj5;Lr30;Lcom/facebook/react/bridge/Dynamic;)V", "updateManagedHandler", "dropManagedHandler", "Lzk4;", "buildManagedHandlerConfig", "(Lhj5;)Lzk4;", "mDelegate", "Lyw7;", "Companion", "ij5", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<hj5> implements jx7 {
    public static final ij5 Companion = new ij5();
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final yw7 mDelegate;

    public RNGestureHandlerButtonViewManager() {
        super(null, 1, null);
        this.mDelegate = new ha(this, 8);
    }

    private final zk4 buildManagedHandlerConfig(hj5 view) {
        boolean zIsEnabled = view.isEnabled();
        Boolean managedHandlerCancelOnLeave = view.getManagedHandlerCancelOnLeave();
        return new zk4(zIsEnabled, managedHandlerCancelOnLeave != null ? managedHandlerCancelOnLeave.booleanValue() : true, view.getManagedHandlerHitSlop(), view.getManagedHandlerTestID());
    }

    private final void dropManagedHandler(hj5 view) {
        Integer managedHandlerTag = view.getManagedHandlerTag();
        if (managedHandlerTag != null) {
            int iIntValue = managedHandlerTag.intValue();
            view.setManagedHandlerTag(null);
            Integer moduleId = view.getModuleId();
            if (moduleId != null) {
                int iIntValue2 = moduleId.intValue();
                RNGestureHandlerModule.Companion.getClass();
                RNGestureHandlerModule rNGestureHandlerModuleA = rj5.a(iIntValue2);
                if (rNGestureHandlerModuleA != null) {
                    rNGestureHandlerModuleA.dropGestureHandler(iIntValue);
                }
            }
        }
    }

    private final bl4 parseHitSlop(ReadableMap hitSlop) {
        return new bl4(parseHitSlop$edge(hitSlop, "left"), parseHitSlop$edge(hitSlop, "top"), parseHitSlop$edge(hitSlop, "right"), parseHitSlop$edge(hitSlop, "bottom"));
    }

    private static final float parseHitSlop$edge(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return ak4.E((float) readableMap.getDouble(str));
        }
        return Float.NaN;
    }

    private final void setBorderRadiusInternal(hj5 view, r30 prop, Dynamic value) {
        qx4.N(view, prop, o71.r(value, false));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 */
    private final void updateManagedHandler(hj5 view) {
        Integer numValueOf;
        Integer moduleId = view.getModuleId();
        if (moduleId != null) {
            int iIntValue = moduleId.intValue();
            if (view.getManagedHandlerNeedsUpdate()) {
                view.setManagedHandlerNeedsUpdate(false);
                Double pendingHandlerTag = view.getPendingHandlerTag();
                if (pendingHandlerTag != null) {
                    int iDoubleValue = (int) pendingHandlerTag.doubleValue();
                    numValueOf = Integer.valueOf(iDoubleValue);
                    if (iDoubleValue <= 0) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    dropManagedHandler(view);
                    return;
                }
                RNGestureHandlerModule.Companion.getClass();
                RNGestureHandlerModule rNGestureHandlerModuleA = rj5.a(iIntValue);
                if (rNGestureHandlerModuleA == null) {
                    return;
                }
                boolean zEquals = numValueOf.equals(view.getManagedHandlerTag());
                if (!zEquals) {
                    dropManagedHandler(view);
                    rNGestureHandlerModuleA.createGestureHandler("NativeViewGestureHandler", numValueOf.intValue(), Arguments.createMap());
                }
                tj5 tj5Var = (tj5) RNGestureHandlerModule.registries.get(moduleId);
                mm2 mm2VarF = tj5Var != null ? tj5Var.f(numValueOf.intValue()) : null;
                fl4 fl4Var = mm2VarF instanceof fl4 ? (fl4) mm2VarF : null;
                if (fl4Var != null) {
                    zk4 zk4VarBuildManagedHandlerConfig = buildManagedHandlerConfig(view);
                    zk4VarBuildManagedHandlerConfig.getClass();
                    fl4Var.D(zk4VarBuildManagedHandlerConfig.a);
                    ((mm2) fl4Var).E = zk4VarBuildManagedHandlerConfig.b;
                    ((mm2) fl4Var).e = zk4VarBuildManagedHandlerConfig.d;
                    bl4 bl4Var = zk4VarBuildManagedHandlerConfig.c;
                    if (bl4Var != null) {
                        fl4Var.E(bl4Var.a, bl4Var.b, bl4Var.c, bl4Var.d, Float.NaN, Float.NaN);
                    } else {
                        ((mm2) fl4Var).w = null;
                    }
                    fl4Var.S = false;
                    fl4Var.T = zk4VarBuildManagedHandlerConfig.e;
                    fl4Var.U = zk4VarBuildManagedHandlerConfig.f;
                    fl4Var.V = zk4VarBuildManagedHandlerConfig.g;
                }
                if (zEquals) {
                    return;
                }
                rNGestureHandlerModuleA.attachGestureHandler(numValueOf.intValue(), view.getId(), 0.0d);
                view.setManagedHandlerTag(numValueOf);
            }
        }
    }

    public hj5 createViewInstance(z97 context) {
        context.getClass();
        return new hj5(context);
    }

    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public yw7 getMDelegate() {
        return this.mDelegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(hj5 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        updateManagedHandler(view);
        view.y();
        Object tag = view.getTag(R.id.accessibility_actions);
        ReadableArray readableArray = tag instanceof ReadableArray ? (ReadableArray) tag : null;
        boolean z = false;
        if (readableArray != null) {
            int size = readableArray.size();
            for (int i = 0; i < size; i++) {
                ReadableMap map = readableArray.getMap(i);
                if (t73.d(map != null ? map.getString(RazorpayModuleImpl.MAP_KEY_WALLET_NAME) : null, "longpress")) {
                    z = true;
                    break;
                }
            }
        }
        view.setOnLongClickListener(z ? hj5.F0 : null);
        view.setLongClickable(z);
    }

    public void onDropViewInstance(hj5 view) {
        view.getClass();
        dropManagedHandler(view);
        view.setPendingHandlerTag(null);
        view.setManagedHandlerCancelOnLeave(null);
        view.setManagedHandlerTestID(null);
        view.setManagedHandlerHitSlop(null);
        view.setModuleId(null);
        view.q0 = false;
        view.u0 = false;
        view.r0 = false;
        view.s0 = null;
        view.setManagedHandlerNeedsUpdate(false);
        super.onDropViewInstance((View) view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @ls5(name = "activeOpacity")
    public void setActiveOpacity(hj5 view, float targetOpacity) {
        view.getClass();
        view.setActiveOpacity(targetOpacity);
    }

    @ls5(name = "activeScale")
    public void setActiveScale(hj5 view, float activeScale) {
        view.getClass();
        view.setActiveScale(activeScale);
    }

    @ls5(name = "activeUnderlayOpacity")
    public void setActiveUnderlayOpacity(hj5 view, float activeUnderlayOpacity) {
        view.getClass();
        view.setActiveUnderlayOpacity(activeUnderlayOpacity);
    }

    @ls5(name = "backgroundColor")
    public void setBackgroundColor(hj5 view, int backgroundColor) {
        view.getClass();
        qx4.L(view, Integer.valueOf(backgroundColor));
    }

    @ls5(name = "borderBlockColor")
    public void setBorderBlockColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.J, value);
    }

    @ls5(name = "borderBlockEndColor")
    public void setBorderBlockEndColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.I, value);
    }

    @ls5(name = "borderBlockStartColor")
    public void setBorderBlockStartColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.H, value);
    }

    @ls5(name = "borderBottomColor")
    public void setBorderBottomColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.C, value);
    }

    @ls5(name = "borderBottomEndRadius")
    public void setBorderBottomEndRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.F, value);
    }

    @ls5(name = "borderBottomLeftRadius")
    public void setBorderBottomLeftRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.B, value);
    }

    @ls5(name = "borderBottomRightRadius")
    public void setBorderBottomRightRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.A, value);
    }

    @ls5(name = "borderBottomStartRadius")
    public void setBorderBottomStartRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.E, value);
    }

    @ls5(name = "borderBottomWidth")
    public void setBorderBottomWidth(hj5 view, float value) {
        view.getClass();
        qx4.P(view, zx3.C, Float.valueOf(value));
    }

    @ls5(name = "borderColor")
    public void setBorderColor(hj5 view, Integer borderColor) {
        view.getClass();
        qx4.M(view, zx3.y, borderColor);
    }

    @ls5(name = "borderEndColor")
    public void setBorderEndColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.E, value);
    }

    @ls5(name = "borderEndEndRadius")
    public void setBorderEndEndRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.G, value);
    }

    @ls5(name = "borderEndStartRadius")
    public void setBorderEndStartRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.H, value);
    }

    @ls5(name = "borderEndWidth")
    public void setBorderEndWidth(hj5 view, float value) {
        view.getClass();
        qx4.P(view, zx3.E, Float.valueOf(value));
    }

    @ls5(name = "borderLeftColor")
    public void setBorderLeftColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.z, value);
    }

    @ls5(name = "borderLeftWidth")
    public void setBorderLeftWidth(hj5 view, float value) {
        view.getClass();
        qx4.P(view, zx3.z, Float.valueOf(value));
    }

    @ls5(name = "borderRadius")
    public void setBorderRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.x, value);
    }

    @ls5(name = "borderRightColor")
    public void setBorderRightColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.A, value);
    }

    @ls5(name = "borderRightWidth")
    public void setBorderRightWidth(hj5 view, float value) {
        view.getClass();
        qx4.P(view, zx3.A, Float.valueOf(value));
    }

    @ls5(name = "borderStartColor")
    public void setBorderStartColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.D, value);
    }

    @ls5(name = "borderStartEndRadius")
    public void setBorderStartEndRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.I, value);
    }

    @ls5(name = "borderStartStartRadius")
    public void setBorderStartStartRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.J, value);
    }

    @ls5(name = "borderStartWidth")
    public void setBorderStartWidth(hj5 view, float value) {
        view.getClass();
        qx4.P(view, zx3.D, Float.valueOf(value));
    }

    @ls5(name = "borderStyle")
    public void setBorderStyle(hj5 view, String borderStyle) {
        t30 t30VarL;
        view.getClass();
        if (borderStyle == null) {
            t30VarL = null;
        } else {
            t30.x.getClass();
            t30VarL = pr2.l(borderStyle);
        }
        qx4.O(view, t30VarL);
    }

    @ls5(name = "borderTopColor")
    public void setBorderTopColor(hj5 view, Integer value) {
        view.getClass();
        qx4.M(view, zx3.B, value);
    }

    @ls5(name = "borderTopEndRadius")
    public void setBorderTopEndRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.D, value);
    }

    @ls5(name = "borderTopLeftRadius")
    public void setBorderTopLeftRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.y, value);
    }

    @ls5(name = "borderTopRightRadius")
    public void setBorderTopRightRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.z, value);
    }

    @ls5(name = "borderTopStartRadius")
    public void setBorderTopStartRadius(hj5 view, Dynamic value) {
        view.getClass();
        value.getClass();
        setBorderRadiusInternal(view, r30.C, value);
    }

    @ls5(name = "borderTopWidth")
    public void setBorderTopWidth(hj5 view, float value) {
        view.getClass();
        qx4.P(view, zx3.B, Float.valueOf(value));
    }

    @ls5(name = "borderWidth")
    public void setBorderWidth(hj5 view, float borderWidth) {
        view.getClass();
        qx4.P(view, zx3.y, Float.valueOf(borderWidth));
    }

    @ls5(name = "borderless")
    public void setBorderless(hj5 view, boolean useBorderlessDrawable) {
        view.getClass();
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    @ls5(name = "cancelOnLeave")
    public void setCancelOnLeave(hj5 view, boolean cancelOnLeave) {
        view.getClass();
        view.setManagedHandlerCancelOnLeave(Boolean.valueOf(cancelOnLeave));
    }

    @ls5(name = "defaultOpacity")
    public void setDefaultOpacity(hj5 view, float defaultOpacity) {
        view.getClass();
        view.setDefaultOpacity(defaultOpacity);
    }

    @ls5(name = "defaultScale")
    public void setDefaultScale(hj5 view, float defaultScale) {
        view.getClass();
        view.setDefaultScale(defaultScale);
    }

    @ls5(name = "defaultUnderlayOpacity")
    public void setDefaultUnderlayOpacity(hj5 view, float defaultUnderlayOpacity) {
        view.getClass();
        view.setDefaultUnderlayOpacity(defaultUnderlayOpacity);
    }

    @ls5(name = "enabled")
    public void setEnabled(hj5 view, boolean enabled) {
        view.getClass();
        view.setEnabled(enabled);
    }

    @ls5(name = "exclusive")
    public void setExclusive(hj5 view, boolean exclusive) {
        view.getClass();
        view.setExclusive(exclusive);
    }

    @ls5(name = "foreground")
    public void setForeground(hj5 view, boolean useDrawableOnForeground) {
        view.getClass();
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    @ls5(name = "gestureHitSlop")
    public void setGestureHitSlop(hj5 view, ReadableMap gestureHitSlop) {
        view.getClass();
        view.setManagedHandlerHitSlop(gestureHitSlop != null ? parseHitSlop(gestureHitSlop) : null);
    }

    @ls5(name = "gestureTestID")
    public void setGestureTestID(hj5 view, String gestureTestID) {
        view.getClass();
        view.setManagedHandlerTestID(gestureTestID);
    }

    @ls5(name = "handlerTag")
    public void setHandlerTag(hj5 view, double handlerTag) {
        view.getClass();
        view.setPendingHandlerTag(Double.valueOf(handlerTag));
    }

    @ls5(name = "hasLongPressHandler")
    public void setHasLongPressHandler(hj5 view, boolean hasLongPressHandler) {
        view.getClass();
        view.setHasLongPressHandler(hasLongPressHandler);
    }

    @ls5(name = "hoverAnimationInDuration")
    public void setHoverAnimationInDuration(hj5 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setHoverAnimationInDuration(value);
    }

    @ls5(name = "hoverAnimationOutDuration")
    public void setHoverAnimationOutDuration(hj5 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setHoverAnimationOutDuration(value);
    }

    @ls5(name = "hoverOpacity")
    public void setHoverOpacity(hj5 view, float hoverOpacity) {
        view.getClass();
        view.setHoverOpacity(hoverOpacity);
    }

    @ls5(name = "hoverScale")
    public void setHoverScale(hj5 view, float hoverScale) {
        view.getClass();
        view.setHoverScale(hoverScale);
    }

    @ls5(name = "hoverUnderlayOpacity")
    public void setHoverUnderlayOpacity(hj5 view, float hoverUnderlayOpacity) {
        view.getClass();
        view.setHoverUnderlayOpacity(hoverUnderlayOpacity);
    }

    @ls5(name = "longPressAnimationOutDuration")
    public void setLongPressAnimationOutDuration(hj5 view, int value) {
        view.getClass();
        view.setLongPressAnimationOutDuration(value);
    }

    @ls5(name = "longPressDuration")
    public void setLongPressDuration(hj5 view, int value) {
        view.getClass();
        view.setLongPressDuration(value);
    }

    @ls5(name = "moduleId")
    public void setModuleId(hj5 view, int moduleId) {
        view.getClass();
        view.setModuleId(Integer.valueOf(moduleId));
    }

    @ls5(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(hj5 view, boolean value) {
        view.getClass();
        view.setNeedsOffscreenAlphaCompositing(value);
    }

    @ls5(name = "overflow")
    public void setOverflow(hj5 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @ls5(name = "pointerEvents")
    public void setPointerEvents(hj5 view, String pointerEvents) {
        view.getClass();
        z75 z75Var = z75.B;
        if (pointerEvents != null) {
            switch (pointerEvents.hashCode()) {
                case -2089141766:
                    if (pointerEvents.equals("box-none")) {
                        z75Var = z75.z;
                    }
                    break;
                case -2089112978:
                    if (pointerEvents.equals("box-only")) {
                        z75Var = z75.A;
                    }
                    break;
                case 3005871:
                    pointerEvents.equals("auto");
                    break;
                case 3387192:
                    if (pointerEvents.equals("none")) {
                        z75Var = z75.y;
                    }
                    break;
            }
        }
        view.setPointerEvents(z75Var);
    }

    @ls5(name = "rippleColor")
    public void setRippleColor(hj5 view, Integer rippleColor) {
        view.getClass();
        view.setRippleColor(rippleColor);
    }

    @ls5(name = "rippleRadius")
    public void setRippleRadius(hj5 view, int rippleRadius) {
        view.getClass();
        view.setRippleRadius(Integer.valueOf(rippleRadius));
    }

    @ls5(name = "tapAnimationInDuration")
    public void setTapAnimationInDuration(hj5 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setTapAnimationInDuration(value);
    }

    @ls5(name = "tapAnimationOutDuration")
    public void setTapAnimationOutDuration(hj5 view, int value) {
        view.getClass();
        if (value <= 0) {
            value = 0;
        }
        view.setTapAnimationOutDuration(value);
    }

    @ls5(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(hj5 view, boolean touchSoundDisabled) {
        view.getClass();
        view.setSoundEffectsEnabled(!touchSoundDisabled);
    }

    @ls5(name = "underlayColor")
    public void setUnderlayColor(hj5 view, Integer underlayColor) {
        view.getClass();
        view.setUnderlayColor(underlayColor);
    }

    public /* bridge */ void setActiveOpacity(View view, float f) {
        setActiveOpacity((hj5) view, f);
    }

    public /* bridge */ void setActiveScale(View view, float f) {
        setActiveScale((hj5) view, f);
    }

    public /* bridge */ void setActiveUnderlayOpacity(View view, float f) {
        setActiveUnderlayOpacity((hj5) view, f);
    }

    public /* bridge */ void setBorderless(View view, boolean z) {
        setBorderless((hj5) view, z);
    }

    public /* bridge */ void setDefaultOpacity(View view, float f) {
        setDefaultOpacity((hj5) view, f);
    }

    public /* bridge */ void setDefaultScale(View view, float f) {
        setDefaultScale((hj5) view, f);
    }

    public /* bridge */ void setDefaultUnderlayOpacity(View view, float f) {
        setDefaultUnderlayOpacity((hj5) view, f);
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((hj5) view, z);
    }

    public /* bridge */ void setExclusive(View view, boolean z) {
        setExclusive((hj5) view, z);
    }

    public /* bridge */ void setForeground(View view, boolean z) {
        setForeground((hj5) view, z);
    }

    public /* bridge */ void setGestureTestID(View view, String str) {
        setGestureTestID((hj5) view, str);
    }

    public /* bridge */ void setHasLongPressHandler(View view, boolean z) {
        setHasLongPressHandler((hj5) view, z);
    }

    public /* bridge */ void setHoverOpacity(View view, float f) {
        setHoverOpacity((hj5) view, f);
    }

    public /* bridge */ void setHoverScale(View view, float f) {
        setHoverScale((hj5) view, f);
    }

    public /* bridge */ void setHoverUnderlayOpacity(View view, float f) {
        setHoverUnderlayOpacity((hj5) view, f);
    }

    public /* bridge */ void setLongPressAnimationOutDuration(View view, int i) {
        setLongPressAnimationOutDuration((hj5) view, i);
    }

    public /* bridge */ void setLongPressDuration(View view, int i) {
        setLongPressDuration((hj5) view, i);
    }

    public /* bridge */ void setNeedsOffscreenAlphaCompositing(View view, boolean z) {
        setNeedsOffscreenAlphaCompositing((hj5) view, z);
    }

    public /* bridge */ void setOverflow(View view, String str) {
        setOverflow((hj5) view, str);
    }

    public /* bridge */ void setRippleColor(View view, Integer num) {
        setRippleColor((hj5) view, num);
    }

    public /* bridge */ void setUnderlayColor(View view, Integer num) {
        setUnderlayColor((hj5) view, num);
    }

    public /* bridge */ void setBorderBlockColor(View view, Integer num) {
        setBorderBlockColor((hj5) view, num);
    }

    public /* bridge */ void setBorderBlockEndColor(View view, Integer num) {
        setBorderBlockEndColor((hj5) view, num);
    }

    public /* bridge */ void setBorderBlockStartColor(View view, Integer num) {
        setBorderBlockStartColor((hj5) view, num);
    }

    public /* bridge */ void setBorderBottomColor(View view, Integer num) {
        setBorderBottomColor((hj5) view, num);
    }

    public /* bridge */ void setBorderColor(View view, Integer num) {
        setBorderColor((hj5) view, num);
    }

    public /* bridge */ void setBorderEndColor(View view, Integer num) {
        setBorderEndColor((hj5) view, num);
    }

    public /* bridge */ void setBorderLeftColor(View view, Integer num) {
        setBorderLeftColor((hj5) view, num);
    }

    public /* bridge */ void setBorderRightColor(View view, Integer num) {
        setBorderRightColor((hj5) view, num);
    }

    public /* bridge */ void setBorderStartColor(View view, Integer num) {
        setBorderStartColor((hj5) view, num);
    }

    public /* bridge */ void setBorderTopColor(View view, Integer num) {
        setBorderTopColor((hj5) view, num);
    }

    public /* bridge */ void setTouchSoundDisabled(View view, boolean z) {
        setTouchSoundDisabled((hj5) view, z);
    }

    public /* bridge */ void setCancelOnLeave(View view, boolean z) {
        setCancelOnLeave((hj5) view, z);
    }

    public /* bridge */ void setHandlerTag(View view, double d) {
        setHandlerTag((hj5) view, d);
    }

    public /* bridge */ void setHoverAnimationInDuration(View view, int i) {
        setHoverAnimationInDuration((hj5) view, i);
    }

    public /* bridge */ void setHoverAnimationOutDuration(View view, int i) {
        setHoverAnimationOutDuration((hj5) view, i);
    }

    public /* bridge */ void setModuleId(View view, int i) {
        setModuleId((hj5) view, i);
    }

    public /* bridge */ void setRippleRadius(View view, int i) {
        setRippleRadius((hj5) view, i);
    }

    public /* bridge */ void setTapAnimationInDuration(View view, int i) {
        setTapAnimationInDuration((hj5) view, i);
    }

    public /* bridge */ void setTapAnimationOutDuration(View view, int i) {
        setTapAnimationOutDuration((hj5) view, i);
    }

    public /* bridge */ void setBorderBottomEndRadius(View view, Dynamic dynamic) {
        setBorderBottomEndRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderBottomLeftRadius(View view, Dynamic dynamic) {
        setBorderBottomLeftRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderBottomRightRadius(View view, Dynamic dynamic) {
        setBorderBottomRightRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderBottomStartRadius(View view, Dynamic dynamic) {
        setBorderBottomStartRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderEndEndRadius(View view, Dynamic dynamic) {
        setBorderEndEndRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderEndStartRadius(View view, Dynamic dynamic) {
        setBorderEndStartRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderRadius(View view, Dynamic dynamic) {
        setBorderRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderStartEndRadius(View view, Dynamic dynamic) {
        setBorderStartEndRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderStartStartRadius(View view, Dynamic dynamic) {
        setBorderStartStartRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderTopEndRadius(View view, Dynamic dynamic) {
        setBorderTopEndRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderTopLeftRadius(View view, Dynamic dynamic) {
        setBorderTopLeftRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderTopRightRadius(View view, Dynamic dynamic) {
        setBorderTopRightRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderTopStartRadius(View view, Dynamic dynamic) {
        setBorderTopStartRadius((hj5) view, dynamic);
    }

    public /* bridge */ void setBorderBottomWidth(View view, float f) {
        setBorderBottomWidth((hj5) view, f);
    }

    public /* bridge */ void setBorderEndWidth(View view, float f) {
        setBorderEndWidth((hj5) view, f);
    }

    public /* bridge */ void setBorderLeftWidth(View view, float f) {
        setBorderLeftWidth((hj5) view, f);
    }

    public /* bridge */ void setBorderRightWidth(View view, float f) {
        setBorderRightWidth((hj5) view, f);
    }

    public /* bridge */ void setBorderStartWidth(View view, float f) {
        setBorderStartWidth((hj5) view, f);
    }

    public /* bridge */ void setBorderTopWidth(View view, float f) {
        setBorderTopWidth((hj5) view, f);
    }

    public /* bridge */ void setBorderWidth(View view, float f) {
        setBorderWidth((hj5) view, f);
    }

    public /* bridge */ void setGestureHitSlop(View view, ReadableMap readableMap) {
        setGestureHitSlop((hj5) view, readableMap);
    }

    public /* bridge */ void setBorderStyle(View view, String str) {
        setBorderStyle((hj5) view, str);
    }

    public /* bridge */ void setPointerEvents(View view, String str) {
        setPointerEvents((hj5) view, str);
    }
}
