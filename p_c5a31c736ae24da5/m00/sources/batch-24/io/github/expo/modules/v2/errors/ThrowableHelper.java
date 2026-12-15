package io.github.expo.modules.v2.errors;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.JavaScriptThrowable;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lio/github/expo/modules/v2/errors/ThrowableHelper;", "", "<init>", "()V", "codeOf", "", "throwable", "", "messageOf", "describe", "", "(Ljava/lang/Throwable;)[Ljava/lang/String;", "react_release"}, k = 1, mv = {BinaryTag.INT, BinaryTag.INT, BinaryTag.BOOLEAN}, xi = 48)
public final class ThrowableHelper {
    public static final ThrowableHelper INSTANCE = new ThrowableHelper();

    private ThrowableHelper() {
    }

    public static final String[] describe(Throwable throwable) {
        throwable.getClass();
        ThrowableHelper throwableHelper = INSTANCE;
        return new String[]{throwableHelper.codeOf(throwable), throwableHelper.messageOf(throwable), hl0.b0(throwable)};
    }

    public final String codeOf(Throwable throwable) {
        throwable.getClass();
        return throwable instanceof JavaScriptThrowable ? ((JavaScriptThrowable) throwable).getCode() : throwable.getClass().getName();
    }

    public final String messageOf(Throwable throwable) {
        throwable.getClass();
        String message = throwable.getMessage();
        return message == null ? throwable.toString() : message;
    }
}
