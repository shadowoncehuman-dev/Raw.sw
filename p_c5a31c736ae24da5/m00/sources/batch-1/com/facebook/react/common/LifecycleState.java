package com.facebook.react.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LifecycleState {
    public static final /* synthetic */ LifecycleState[] A;
    public static final LifecycleState x;
    public static final LifecycleState y;
    public static final LifecycleState z;

    static {
        LifecycleState lifecycleState = new LifecycleState("BEFORE_CREATE", 0);
        x = lifecycleState;
        LifecycleState lifecycleState2 = new LifecycleState("BEFORE_RESUME", 1);
        y = lifecycleState2;
        LifecycleState lifecycleState3 = new LifecycleState("RESUMED", 2);
        z = lifecycleState3;
        A = new LifecycleState[]{lifecycleState, lifecycleState2, lifecycleState3};
    }

    public static LifecycleState valueOf(String str) {
        return (LifecycleState) Enum.valueOf(LifecycleState.class, str);
    }

    public static LifecycleState[] values() {
        return (LifecycleState[]) A.clone();
    }
}
