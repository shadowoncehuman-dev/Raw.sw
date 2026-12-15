package com.swmansion.worklets.runloop;

import android.os.SystemClock;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bJ\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\bJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"},
    d2 = {"Lcom/swmansion/worklets/runloop/AnimationFrameQueue;", "", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactApplicationContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "scheduleQueueExecution", "()V", "removePostedFrameCallback", "", "frameTimeNanos", "executeQueue", "(J)V", "", "Lcom/swmansion/worklets/runloop/AnimationFrameCallback;", "pullCallbacks", "()Ljava/util/List;", "", "calculateTimestamp", "(J)D", "resume", "pause", "invalidate", "animationFrameCallback", "requestAnimationFrame", "(Lcom/swmansion/worklets/runloop/AnimationFrameCallback;)V", "", "slowAnimationsEnabled", "", "animationsDragFactor", "enableSlowAnimations", "(ZI)V", "mFirstUptime", "J", "mSlowAnimationsEnabled", "Z", "lastFrameTimeMs", "D", "mAnimationsDragFactor", "I", "Ljn5;", "mReactChoreographer", "Ljn5;", "Lyp2;", "mChoreographerCallback", "Lyp2;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mCallbackPosted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mPaused", "mInvalidated", "", "mFrameCallbacks", "Ljava/util/List;", "mDispatchLock", "Ljava/lang/Object;", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnimationFrameQueue {
    private double lastFrameTimeMs;
    private int mAnimationsDragFactor;
    private final AtomicBoolean mCallbackPosted;
    private final yp2 mChoreographerCallback;
    private final Object mDispatchLock;
    private long mFirstUptime;
    private final List<AnimationFrameCallback> mFrameCallbacks;
    private final AtomicBoolean mInvalidated;
    private final AtomicBoolean mPaused;
    private final jn5 mReactChoreographer;
    private boolean mSlowAnimationsEnabled;

    public AnimationFrameQueue(final ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        this.mFirstUptime = SystemClock.uptimeMillis();
        this.mAnimationsDragFactor = 1;
        jn5 jn5Var = jn5.f;
        if (jn5Var == null) {
            a66.m("ReactChoreographer needs to be initialized.");
            throw null;
        }
        this.mReactChoreographer = jn5Var;
        this.mChoreographerCallback = new yp2(reactApplicationContext) { // from class: com.swmansion.worklets.runloop.AnimationFrameQueue$mChoreographerCallback$1
            public void doFrameGuarded(long frameTimeNanos) {
                this.executeQueue(frameTimeNanos);
            }
        };
        this.mCallbackPosted = new AtomicBoolean();
        this.mPaused = new AtomicBoolean();
        this.mInvalidated = new AtomicBoolean();
        this.mFrameCallbacks = new ArrayList();
        this.mDispatchLock = new Object();
    }

    private final double calculateTimestamp(long frameTimeNanos) {
        double d = frameTimeNanos / 1000000.0d;
        if (!this.mSlowAnimationsEnabled) {
            return d;
        }
        long j = this.mFirstUptime;
        return ((d - j) / ((double) this.mAnimationsDragFactor)) + j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeQueue(long frameTimeNanos) {
        double dCalculateTimestamp = calculateTimestamp(frameTimeNanos);
        if (dCalculateTimestamp <= this.lastFrameTimeMs) {
            this.mCallbackPosted.set(false);
            scheduleQueueExecution();
            return;
        }
        synchronized (this.mDispatchLock) {
            List<AnimationFrameCallback> listPullCallbacks = pullCallbacks();
            this.mCallbackPosted.set(false);
            if (this.mInvalidated.get()) {
                return;
            }
            this.lastFrameTimeMs = dCalculateTimestamp;
            for (AnimationFrameCallback animationFrameCallback : listPullCallbacks) {
                if (this.mInvalidated.get()) {
                    break;
                } else {
                    animationFrameCallback.onAnimationFrame(dCalculateTimestamp);
                }
            }
        }
    }

    private final List<AnimationFrameCallback> pullCallbacks() {
        List<AnimationFrameCallback> listB1;
        synchronized (this.mFrameCallbacks) {
            listB1 = gl0.b1(this.mFrameCallbacks);
            this.mFrameCallbacks.clear();
        }
        return listB1;
    }

    private final void removePostedFrameCallback() {
        if (this.mCallbackPosted.getAndSet(false)) {
            this.mReactChoreographer.d(in5.z, this.mChoreographerCallback);
        }
    }

    private final void scheduleQueueExecution() {
        synchronized (this.mPaused) {
            if (this.mInvalidated.get()) {
                return;
            }
            if (!this.mPaused.get() && !this.mCallbackPosted.getAndSet(true)) {
                this.mReactChoreographer.b(in5.z, this.mChoreographerCallback);
            }
        }
    }

    public final void enableSlowAnimations(boolean slowAnimationsEnabled, int animationsDragFactor) {
        this.mSlowAnimationsEnabled = slowAnimationsEnabled;
        this.mAnimationsDragFactor = animationsDragFactor;
        if (slowAnimationsEnabled) {
            this.mFirstUptime = SystemClock.uptimeMillis();
        }
    }

    public final void invalidate() {
        this.mInvalidated.set(true);
        removePostedFrameCallback();
        synchronized (this.mDispatchLock) {
            synchronized (this.mFrameCallbacks) {
                this.mFrameCallbacks.clear();
            }
        }
    }

    public final void pause() {
        synchronized (this.mPaused) {
            if (!this.mPaused.getAndSet(true) && this.mCallbackPosted.getAndSet(false)) {
                this.mReactChoreographer.d(in5.z, this.mChoreographerCallback);
            }
        }
    }

    public final void requestAnimationFrame(AnimationFrameCallback animationFrameCallback) {
        animationFrameCallback.getClass();
        synchronized (this.mFrameCallbacks) {
            if (this.mInvalidated.get()) {
                return;
            }
            this.mFrameCallbacks.add(animationFrameCallback);
            scheduleQueueExecution();
        }
    }

    public final void resume() {
        if (this.mPaused.getAndSet(false)) {
            scheduleQueueExecution();
        }
    }
}
