package io.github.expo.modules.v2.logging;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lio/github/expo/modules/v2/logging/Logger;", "", "warn", "", "message", "", "throwable", "", "error", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public interface Logger {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = BinaryTag.LONG, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void error$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: error");
            return;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        logger.error(str, th);
    }

    static /* synthetic */ void warn$default(Logger logger, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: warn");
            return;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        logger.warn(str, th);
    }

    void error(String message, Throwable throwable);

    void warn(String message, Throwable throwable);
}
