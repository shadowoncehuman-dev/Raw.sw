package com.facebook.react.internal.turbomodule.core;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.reactperflogger.NativeModulePerfLogger;
import com.facebook.soloader.SoLoader;
import defpackage.a66;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u000f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0011\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005H\u0083 J\u0010\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;", "", "<init>", "()V", "nativeModulePerfLogger", "Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;", "moduleCreateStart", "", "moduleName", "", "id", "", "moduleCreateCacheHit", "moduleCreateConstructStart", "moduleCreateConstructEnd", "moduleCreateSetUpStart", "moduleCreateSetUpEnd", "moduleCreateEnd", "moduleCreateFail", "jniEnableCppLogging", "perfLogger", "enableLogging", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class TurboModulePerfLogger {
    public static final TurboModulePerfLogger INSTANCE = new TurboModulePerfLogger();
    private static NativeModulePerfLogger nativeModulePerfLogger;

    static {
        SoLoader.m("turbomodulejsijni");
    }

    private TurboModulePerfLogger() {
    }

    private final native void jniEnableCppLogging(NativeModulePerfLogger perfLogger);

    public static final void moduleCreateCacheHit(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.a();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateConstructEnd(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.b();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateConstructStart(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.c();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateEnd(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.d();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateFail(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.e();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateSetUpEnd(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.f();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateSetUpStart(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.g();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public static final void moduleCreateStart(String moduleName, int id) {
        NativeModulePerfLogger nativeModulePerfLogger2 = nativeModulePerfLogger;
        if (nativeModulePerfLogger2 != null) {
            if (moduleName != null) {
                nativeModulePerfLogger2.h();
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    public final void enableLogging(NativeModulePerfLogger perfLogger) {
        if (perfLogger != null) {
            nativeModulePerfLogger = perfLogger;
            jniEnableCppLogging(perfLogger);
        }
    }
}
