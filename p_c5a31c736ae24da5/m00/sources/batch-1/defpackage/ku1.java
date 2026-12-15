package defpackage;

import android.os.SystemClock;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ku1 {
    private static final fu1 Companion = new fu1();
    private static int uniqueIdCounter;
    private gu1 eventAnimationDriverMatchSpecCached;
    private boolean isInitialized;
    private int surfaceId;
    private long timestampMs;
    private final int uniqueID;
    private int viewTag;

    public ku1(int i) {
        int i2 = uniqueIdCounter;
        uniqueIdCounter = i2 + 1;
        this.uniqueID = i2;
        init(i);
    }

    public boolean canCoalesce() {
        return true;
    }

    public ku1 coalesce(ku1 ku1Var) {
        return this.timestampMs >= (ku1Var != null ? ku1Var.timestampMs : 0L) ? this : ku1Var;
    }

    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        rCTEventEmitter.getClass();
        rCTEventEmitter.receiveEvent(this.viewTag, internal_getEventNameCompat(), getEventData());
    }

    public void dispatchModern(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        int i = this.surfaceId;
        if (i != -1) {
            rCTModernEventEmitter.receiveEvent(i, this.viewTag, internal_getEventNameCompat(), canCoalesce(), getCoalescingKey(), getEventData(), getEventCategory());
        } else {
            dispatch(rCTModernEventEmitter);
        }
    }

    public final void dispose() {
        this.isInitialized = false;
        onDispose();
    }

    public boolean experimental_isSynchronous() {
        return false;
    }

    public short getCoalescingKey() {
        return (short) 0;
    }

    public gu1 getEventAnimationDriverMatchSpec() {
        if (this.eventAnimationDriverMatchSpecCached == null) {
            this.eventAnimationDriverMatchSpecCached = new hu1(this);
        }
        return this.eventAnimationDriverMatchSpecCached;
    }

    public int getEventCategory() {
        return 2;
    }

    public WritableMap getEventData() {
        return null;
    }

    public abstract String getEventName();

    public final int getSurfaceId() {
        return this.surfaceId;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    public final int getUniqueID() {
        return this.uniqueID;
    }

    public final int getViewTag() {
        return this.viewTag;
    }

    public final void init(int i, int i2, long j) {
        this.surfaceId = i;
        this.viewTag = i2;
        this.timestampMs = j;
        this.isInitialized = true;
    }

    public final boolean internal_experimental_isSynchronous$ReactAndroid() {
        return experimental_isSynchronous();
    }

    public final int internal_getEventCategory$ReactAndroid() {
        return getEventCategory();
    }

    public final WritableMap internal_getEventData$ReactAndroid() {
        return getEventData();
    }

    public final String internal_getEventNameCompat() {
        return getEventName();
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    public final void init(int i) {
        init(-1, i);
    }

    public final void init(int i, int i2) {
        init(i, i2, SystemClock.uptimeMillis());
    }

    public ku1() {
        int i = uniqueIdCounter;
        uniqueIdCounter = i + 1;
        this.uniqueID = i;
    }

    public ku1(int i, int i2) {
        int i3 = uniqueIdCounter;
        uniqueIdCounter = i3 + 1;
        this.uniqueID = i3;
        init(i, i2);
    }

    public void onDispose() {
    }
}
