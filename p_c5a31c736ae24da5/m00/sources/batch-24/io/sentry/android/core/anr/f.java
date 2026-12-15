package io.sentry.android.core.anr;

import android.view.Choreographer;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.ILogger;
import io.sentry.android.core.internal.util.s;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.util.h;
import io.sentry.android.replay.util.i;
import io.sentry.f7;
import io.sentry.ndk.NativeScope;
import io.sentry.p4;
import io.sentry.protocol.i0;
import io.sentry.r5;
import io.sentry.r6;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ f(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                AnrProfilingIntegration anrProfilingIntegration = (AnrProfilingIntegration) this.y;
                d dVar = (d) this.z;
                if (dVar == null) {
                    return;
                }
                try {
                    dVar.close();
                    return;
                } catch (IOException unused) {
                    anrProfilingIntegration.F.t(r5.WARNING, "Failed to close AnrProfileManager", new Object[0]);
                    return;
                }
            case 1:
                s sVar = (s) this.y;
                ILogger iLogger = (ILogger) this.z;
                try {
                    sVar.H = Choreographer.getInstance();
                } catch (Throwable th) {
                    iLogger.m(r5.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
                }
                try {
                    sVar.I = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                    sVar.I.setAccessible(true);
                    return;
                } catch (NoSuchFieldException e) {
                    iLogger.m(r5.ERROR, "Unable to get the frame timestamp from the choreographer: ", e);
                    return;
                }
            case BinaryTag.INT /* 2 */:
                io.sentry.android.ndk.c cVar = (io.sentry.android.ndk.c) this.y;
                i0 i0Var = (i0) this.z;
                NativeScope nativeScope = cVar.b;
                if (i0Var == null) {
                    nativeScope.getClass();
                    NativeScope.nativeRemoveUser();
                    return;
                }
                String str = i0Var.y;
                String str2 = i0Var.x;
                String str3 = i0Var.A;
                String str4 = i0Var.z;
                nativeScope.getClass();
                NativeScope.nativeSetUser(str, str2, str3, str4);
                return;
            case BinaryTag.LONG /* 3 */:
                io.sentry.android.ndk.c cVar2 = (io.sentry.android.ndk.c) this.y;
                f7 f7Var = (f7) this.z;
                NativeScope nativeScope2 = cVar2.b;
                String strA = f7Var.x.a();
                String strA2 = f7Var.y.a();
                nativeScope2.getClass();
                NativeScope.nativeSetTrace(strA, strA2);
                return;
            case BinaryTag.FLOAT /* 4 */:
                io.sentry.android.ndk.c cVar3 = (io.sentry.android.ndk.c) this.y;
                io.sentry.g gVar = (io.sentry.g) this.z;
                r6 r6Var = cVar3.a;
                r5 r5Var = gVar.F;
                String strD = null;
                String lowerCase = r5Var != null ? r5Var.name().toLowerCase(Locale.ROOT) : null;
                String strU = io.sentry.config.a.u(gVar.c());
                try {
                    Map mapB = gVar.b();
                    if (!mapB.isEmpty()) {
                        strD = r6Var.getSerializer().d(mapB);
                    }
                    break;
                } catch (Throwable th2) {
                    r6Var.getLogger().k(r5.ERROR, th2, "Breadcrumb data is not serializable.", new Object[0]);
                }
                String str5 = strD;
                NativeScope nativeScope3 = cVar3.b;
                String str6 = gVar.A;
                String str7 = gVar.D;
                String str8 = gVar.B;
                nativeScope3.getClass();
                NativeScope.nativeAddBreadcrumb(lowerCase, str6, str7, str8, strU, str5);
                return;
            case BinaryTag.DOUBLE /* 5 */:
                io.sentry.android.ndk.c cVar4 = (io.sentry.android.ndk.c) this.y;
                String str9 = (String) this.z;
                cVar4.b.getClass();
                NativeScope.nativeRemoveTag(str9);
                return;
            case BinaryTag.LIST /* 6 */:
                ReplayIntegration replayIntegration = (ReplayIntegration) this.y;
                CountDownLatch countDownLatch = (CountDownLatch) this.z;
                int i = ReplayIntegration.N;
                try {
                    replayIntegration.H0();
                    return;
                } finally {
                    replayIntegration.M0(false);
                    countDownLatch.countDown();
                }
            case BinaryTag.MAP /* 7 */:
                ((io.sentry.android.replay.capture.c) this.y).n((Date) this.z);
                return;
            case 8:
                File file = (File) this.y;
                io.sentry.android.replay.capture.f fVar = (io.sentry.android.replay.capture.f) this.z;
                io.sentry.util.c.g(file);
                fVar.l(-1);
                return;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                p4 p4Var = (p4) this.y;
                r6 r6Var2 = (r6) this.z;
                try {
                    p4Var.run();
                    return;
                } catch (Throwable th3) {
                    r6Var2.getLogger().m(r5.ERROR, "Failed to execute task ReplayIntegration.finalize_previous_replay", th3);
                    return;
                }
            default:
                Runnable runnable = (Runnable) this.y;
                h hVar = (h) this.z;
                try {
                    runnable.run();
                    return;
                } catch (Throwable th4) {
                    hVar.y.getLogger().m(r5.ERROR, "Failed to execute task ".concat(runnable instanceof i ? ((i) runnable).x : ""), th4);
                    return;
                }
        }
    }
}
