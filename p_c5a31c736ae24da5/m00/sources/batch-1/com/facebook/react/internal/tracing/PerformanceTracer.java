package com.facebook.react.internal.tracing;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.soloader.SoLoader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001!J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 ¢\u0006\u0004\b\t\u0010\nJ2\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 ¢\u0006\u0004\b\r\u0010\u000eJF\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0087 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0087 ¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0087 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0087 ¢\u0006\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/facebook/react/internal/tracing/PerformanceTracer;", "", "", "name", "", "timestampNanos", "Lcom/facebook/react/bridge/ReadableNativeMap;", "detail", "", "reportMark", "(Ljava/lang/String;JLcom/facebook/react/bridge/ReadableNativeMap;)V", "startTimestampNanos", "durationNanos", "reportMeasure", "(Ljava/lang/String;JJLcom/facebook/react/bridge/ReadableNativeMap;)V", "startTimeNanos", "endTimeNanos", "trackName", "trackGroup", "color", "reportTimeStamp", "(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isTracing", "()Z", "Lcom/facebook/react/internal/tracing/PerformanceTracer$TracingStateCallback;", "callback", "", "subscribeToTracingStateChanges",
    "(Lcom/facebook/react/internal/tracing/PerformanceTracer$TracingStateCallback;)I", "subscriptionId", "unsubscribeFromTracingStateChanges", "(I)V", "TracingStateCallback", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class PerformanceTracer {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/facebook/react/internal/tracing/PerformanceTracer$TracingStateCallback;", "", "onTracingStateChanged", "", "isTracing", "", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public interface TracingStateCallback {
        void onTracingStateChanged(boolean isTracing);
    }

    static {
        SoLoader.m("react_tracingjni");
    }

    public static final native boolean isTracing();

    public static final native void reportMark(String name, long timestampNanos, ReadableNativeMap detail);

    public static final native void reportMeasure(String name, long startTimestampNanos, long durationNanos, ReadableNativeMap detail);

    public static final native void reportTimeStamp(String name, long startTimeNanos, long endTimeNanos, String trackName, String trackGroup, String color);

    public static final native int subscribeToTracingStateChanges(TracingStateCallback callback);

    public static final native void unsubscribeFromTracingStateChanges(int subscriptionId);
}
