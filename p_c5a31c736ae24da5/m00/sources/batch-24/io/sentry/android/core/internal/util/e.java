package io.sentry.android.core.internal.util;

import android.os.Process;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.ndk.SentryNdk;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int x;

    public /* synthetic */ e(int i) {
        this.x = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                f.b = Process.myTid();
                break;
            default:
                SentryNdk.lambda$static$0();
                break;
        }
    }
}
