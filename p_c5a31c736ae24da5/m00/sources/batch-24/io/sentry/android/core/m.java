package io.sentry.android.core;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ e0 y;

    public /* synthetic */ m(e0 e0Var, int i) {
        this.x = i;
        this.y = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        e0 e0Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                ((n) e0Var).b(5000L);
                break;
            default:
                ((p) e0Var).b(5000L);
                break;
        }
    }
}
