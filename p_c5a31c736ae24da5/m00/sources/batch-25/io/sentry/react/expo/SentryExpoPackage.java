package io.sentry.react.expo;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SentryExpoPackage implements nz4 {
    public final List createReactNativeHostHandlers(Context context) {
        return Collections.singletonList(new a());
    }
}
