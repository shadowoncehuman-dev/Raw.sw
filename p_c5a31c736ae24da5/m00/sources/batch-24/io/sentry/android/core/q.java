package io.sentry.android.core;

import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.r5;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q implements io.sentry.util.f {
    public final /* synthetic */ int x;
    public final /* synthetic */ SentryAndroidOptions y;

    public /* synthetic */ q(io.sentry.util.h hVar, SentryAndroidOptions sentryAndroidOptions) {
        this.x = 5;
        this.y = sentryAndroidOptions;
    }

    @Override // io.sentry.util.f
    public Object c() {
        int i = this.x;
        SentryAndroidOptions sentryAndroidOptions = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return sentryAndroidOptions.getExecutorService();
            case 1:
                return sentryAndroidOptions.getExecutorService();
            case BinaryTag.INT /* 2 */:
                List list = io.sentry.android.core.cache.b.H;
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                boolean z = false;
                if (outboxPath != null) {
                    File file = new File(outboxPath, "startup_crash");
                    try {
                        boolean zExists = file.exists();
                        if (zExists && !file.delete()) {
                            sentryAndroidOptions.getLogger().t(r5.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
                        }
                        z = zExists;
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().m(r5.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
                    }
                    break;
                } else {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
                }
                return Boolean.valueOf(z);
            case BinaryTag.LONG /* 3 */:
            default:
                return Boolean.valueOf(io.sentry.util.h.a(sentryAndroidOptions, "androidx.core.view.ScrollingView"));
            case BinaryTag.FLOAT /* 4 */:
                return sentryAndroidOptions.getExecutorService();
        }
    }

    public /* synthetic */ q(SentryAndroidOptions sentryAndroidOptions, int i) {
        this.x = i;
        this.y = sentryAndroidOptions;
    }
}
