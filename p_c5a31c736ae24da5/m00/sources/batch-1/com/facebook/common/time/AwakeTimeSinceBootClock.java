package com.facebook.common.time;

import defpackage.ag4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AwakeTimeSinceBootClock implements ag4 {
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // defpackage.ag4
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // defpackage.ag4
    public long nowNanos() {
        return System.nanoTime();
    }
}
