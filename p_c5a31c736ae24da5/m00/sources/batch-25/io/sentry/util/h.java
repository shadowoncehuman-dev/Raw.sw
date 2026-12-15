package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.r5;
import io.sentry.r6;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("androidx.compose.ui.node.Owner", bool);
        Boolean bool2 = Boolean.TRUE;
        map.put("androidx.core.view.ScrollingView", bool2);
        map.put("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", bool2);
        map.put("androidx.lifecycle.Lifecycle", bool2);
        map.put("io.sentry.android.distribution.DistributionIntegration", bool);
        map.put("io.sentry.android.fragment.FragmentLifecycleIntegration", bool);
        map.put("io.sentry.android.replay.ReplayIntegration", bool2);
        map.put("io.sentry.android.timber.SentryTimberIntegration", bool);
        map.put("io.sentry.compose.gestures.ComposeGestureTargetLocator", bool);
        map.put("io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter", bool);
        map.put("timber.log.Timber", bool);
        a = map;
    }

    public static boolean a(r6 r6Var, String str) {
        return b(str, r6Var != null ? r6Var.getLogger() : null);
    }

    public static boolean b(String str, ILogger iLogger) {
        Boolean bool;
        HashMap map = a;
        if (map == null || (bool = (Boolean) map.get(str)) == null) {
            return c(iLogger, str, false) != null;
        }
        if (!bool.booleanValue() && iLogger != null) {
            iLogger.t(r5.INFO, "Class not available: ".concat(str), new Object[0]);
        }
        return bool.booleanValue();
    }

    public static Class c(ILogger iLogger, String str, boolean z) {
        try {
            return Class.forName(str, z, h.class.getClassLoader());
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.t(r5.INFO, "Class not available: ".concat(str), new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e) {
            if (iLogger == null) {
                return null;
            }
            iLogger.m(r5.ERROR, "Failed to load (UnsatisfiedLinkError) ".concat(str), e);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.m(r5.ERROR, "Failed to initialize ".concat(str), th);
            return null;
        }
    }
}
