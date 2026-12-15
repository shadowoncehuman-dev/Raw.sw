package com.swmansion.reanimated.nativeProxy;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import defpackage.rj7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0013\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJI\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0016J)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0017J'\u0010\u001b\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ2\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u0014\u0010\u001fR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R4\u00101\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130)\u0012\u0004\u0012\u00020\u0013008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"},
    d2 = {"Lcom/swmansion/reanimated/nativeProxy/EventHandler;", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "Lcom/facebook/jni/HybridData;", "hybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "isInDrawPass", "()Z", "", "surfaceId", "targetTag", "", "eventName", "canCoalesceEvent", "customCoalesceKey", "Lcom/facebook/react/bridge/WritableMap;", "params", "category", "", "receiveEvent", "(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V", "(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "Lcom/facebook/react/bridge/WritableArray;", "touches", "changedIndices", "receiveTouches", "(Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)V", "emitterReactTag", "event", "(Ljava/lang/String;ILcom/facebook/react/bridge/WritableMap;Z)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "Lrj7;", "mCustomEventNamesResolver", "Lrj7;", "getMCustomEventNamesResolver", "()Lrj7;", "setMCustomEventNamesResolver", "(Lrj7;)V", "Lkotlin/Function0;", "isInDrawPassProvider", "Lpj2;", "isInDrawPassProvider$react_native_reanimated_release", "()Lpj2;", "setInDrawPassProvider$react_native_reanimated_release", "(Lpj2;)V", "Lkotlin/Function1;", "nativeCallGuard", "Lkotlin/jvm/functions/Function1;", "getNativeCallGuard$react_native_reanimated_release", "()Lkotlin/jvm/functions/Function1;", "setNativeCallGuard$react_native_reanimated_release", "(Lkotlin/jvm/functions/Function1;)V", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EventHandler implements RCTModernEventEmitter {
    private pj2 isInDrawPassProvider;
    private rj7 mCustomEventNamesResolver;
    private final HybridData mHybridData;
    private Function1 nativeCallGuard = new ul(19);

    private EventHandler(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private final boolean isInDrawPass() {
        pj2 pj2Var = this.isInDrawPassProvider;
        return pj2Var != null && ((Boolean) pj2Var.invoke()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nativeCallGuard$lambda$0(pj2 pj2Var) {
        pj2Var.getClass();
        pj2Var.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit receiveEvent$lambda$1(EventHandler eventHandler, String str, int i, WritableMap writableMap) {
        eventHandler.receiveEvent(str, i, writableMap, eventHandler.isInDrawPass());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit receiveEvent$lambda$2(EventHandler eventHandler, String str, int i, WritableMap writableMap) {
        eventHandler.receiveEvent(str, i, writableMap, eventHandler.isInDrawPass());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit receiveEvent$lambda$3(EventHandler eventHandler, String str, int i, WritableMap writableMap) {
        eventHandler.receiveEvent(str, i, writableMap, eventHandler.isInDrawPass());
        return Unit.INSTANCE;
    }

    public final rj7 getMCustomEventNamesResolver() {
        return this.mCustomEventNamesResolver;
    }

    /* JADX INFO: renamed from: getNativeCallGuard$react_native_reanimated_release, reason: from getter */
    public final Function1 getNativeCallGuard() {
        return this.nativeCallGuard;
    }

    /* JADX INFO: renamed from: isInDrawPassProvider$react_native_reanimated_release, reason: from getter */
    public final pj2 getIsInDrawPassProvider() {
        return this.isInDrawPassProvider;
    }

    public void receiveEvent(int surfaceId, int targetTag, String eventName, WritableMap params) {
        eventName.getClass();
        rj7 rj7Var = this.mCustomEventNamesResolver;
        rj7Var.getClass();
        String strResolveCustomEventName = rj7Var.resolveCustomEventName(eventName);
        this.nativeCallGuard.invoke(new qu1(this, strResolveCustomEventName == null ? eventName : strResolveCustomEventName, targetTag, params, 0));
    }

    public final native void receiveEvent(String eventName, int emitterReactTag, WritableMap event, boolean isInDrawPass);

    public void receiveTouches(String eventName, WritableArray touches, WritableArray changedIndices) {
        eventName.getClass();
        touches.getClass();
        changedIndices.getClass();
    }

    public final void setInDrawPassProvider$react_native_reanimated_release(pj2 pj2Var) {
        this.isInDrawPassProvider = pj2Var;
    }

    public final void setMCustomEventNamesResolver(rj7 rj7Var) {
        this.mCustomEventNamesResolver = rj7Var;
    }

    public final void setNativeCallGuard$react_native_reanimated_release(Function1 function1) {
        function1.getClass();
        this.nativeCallGuard = function1;
    }

    public void receiveEvent(int i, int i2, String str, boolean z, int i3, WritableMap writableMap, int i4, long j) {
        super.receiveEvent(i, i2, str, z, i3, writableMap, i4, j);
    }

    public void receiveEvent(int surfaceId, int targetTag, String eventName, boolean canCoalesceEvent, int customCoalesceKey, WritableMap params, int category) {
        eventName.getClass();
        rj7 rj7Var = this.mCustomEventNamesResolver;
        rj7Var.getClass();
        String strResolveCustomEventName = rj7Var.resolveCustomEventName(eventName);
        this.nativeCallGuard.invoke(new qu1(this, strResolveCustomEventName == null ? eventName : strResolveCustomEventName, targetTag, params, 1));
    }

    public void receiveEvent(int targetTag, String eventName, WritableMap params) {
        eventName.getClass();
        rj7 rj7Var = this.mCustomEventNamesResolver;
        rj7Var.getClass();
        String strResolveCustomEventName = rj7Var.resolveCustomEventName(eventName);
        this.nativeCallGuard.invoke(new qu1(this, strResolveCustomEventName == null ? eventName : strResolveCustomEventName, targetTag, params, 2));
    }
}
