package io.github.expo.modules.v2.logging;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"platformLogger", "Lio/github/expo/modules/v2/logging/Logger;", "getPlatformLogger", "()Lio/github/expo/modules/v2/logging/Logger;", "react_release"}, k = BinaryTag.INT, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class PlatformLoggerKt {
    private static final Logger platformLogger = AndroidLogger.INSTANCE;

    public static final Logger getPlatformLogger() {
        return platformLogger;
    }
}
