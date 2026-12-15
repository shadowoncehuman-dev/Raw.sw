package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import io.github.expo.modules.v2.jsi.AttachedRuntime;
import io.sentry.h5;
import io.sentry.r5;
import io.sentry.v4;
import io.sentry.x3;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y implements io.sentry.transport.h, l0 {
    public final /* synthetic */ int a;
    public final SentryAndroidOptions b;

    public /* synthetic */ y(SentryAndroidOptions sentryAndroidOptions, int i) {
        this.a = i;
        this.b = sentryAndroidOptions;
    }

    public static String g(int i) {
        if (i == 100) {
            return "foreground";
        }
        if (i == 125) {
            return "foreground_service";
        }
        if (i == 200) {
            return "visible";
        }
        if (i == 230) {
            return "perceptible";
        }
        if (i == 300) {
            return "service";
        }
        if (i == 325) {
            return "top_sleeping";
        }
        if (i == 350) {
            return "cant_save_state";
        }
        if (i != 400) {
            return i != 1000 ? AttachedRuntime.DEFAULT_ENGINE_NAME : "gone";
        }
        return "cached";
    }

    @Override // io.sentry.android.core.l0
    public boolean a(ApplicationExitInfo applicationExitInfo) {
        String description;
        switch (this.a) {
            case 1:
                return m5.b(applicationExitInfo) == 6;
            default:
                return m5.b(applicationExitInfo) == 13 && (description = applicationExitInfo.getDescription()) != null && description.contains("MemoryLimiter:");
        }
    }

    @Override // io.sentry.android.core.l0
    public Long b() {
        switch (this.a) {
            case 1:
                return io.sentry.android.core.cache.b.j(this.b, "last_anr_report", "ANR");
            default:
                return io.sentry.android.core.cache.b.j(this.b, "last_memory_limiter_report", "MemoryLimiter");
        }
    }

    @Override // io.sentry.android.core.l0
    public String c() {
        switch (this.a) {
            case 1:
                return "ANR";
            default:
                return "MemoryLimiter process death";
        }
    }

    @Override // io.sentry.android.core.l0
    public boolean d() {
        switch (this.a) {
            case 1:
                return this.b.isReportHistoricalAnrs();
            default:
                return this.b.isReportHistoricalMemoryLimiterExits();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 */
    /* JADX WARN: Code duplicated, block: B:22:0x004a */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.android.core.l0
    public m0 e(ApplicationExitInfo applicationExitInfo, boolean z) {
        x3 x3Var;
        byte[] bArr;
        String str;
        int i = this.a;
        SentryAndroidOptions sentryAndroidOptions = this.b;
        switch (i) {
            case 1:
                long jD = m5.d(applicationExitInfo);
                boolean z2 = m5.A(applicationExitInfo) != 100;
                try {
                    InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                    try {
                        if (traceInputStream == 0) {
                            x3Var = new x3(c0.NO_DUMP);
                            traceInputStream = traceInputStream;
                            if (traceInputStream != 0) {
                                traceInputStream.close();
                                traceInputStream = traceInputStream;
                            }
                        } else {
                            byte[] bArrC = io.sentry.config.a.C(traceInputStream);
                            traceInputStream.close();
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArrC)));
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line != null) {
                                            io.sentry.android.core.internal.threaddump.a aVar = new io.sentry.android.core.internal.threaddump.a();
                                            aVar.a = line;
                                            arrayList.add(aVar);
                                        } else {
                                            io.sentry.android.core.internal.threaddump.b bVar = new io.sentry.android.core.internal.threaddump.b(arrayList);
                                            io.sentry.android.core.internal.threaddump.c cVar = new io.sentry.android.core.internal.threaddump.c(sentryAndroidOptions, z2);
                                            cVar.d(bVar);
                                            ArrayList arrayList2 = cVar.f;
                                            ArrayList arrayList3 = new ArrayList(cVar.e.values());
                                            io.sentry.protocol.c cVar2 = (io.sentry.protocol.c) cVar.g.x;
                                            if (arrayList2.isEmpty()) {
                                                x3Var = new x3(c0.NO_DUMP);
                                                bufferedReader.close();
                                                traceInputStream = bufferedReader;
                                            } else {
                                                x3 x3Var2 = new x3(c0.DUMP, bArrC, arrayList2, arrayList3, cVar2);
                                                bufferedReader.close();
                                                x3Var = x3Var2;
                                                traceInputStream = bufferedReader;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th3) {
                                sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to parse ANR thread dump", th3);
                                c0 c0Var = c0.ERROR;
                                x3Var = new x3(c0Var, bArrC);
                                traceInputStream = c0Var;
                            }
                        }
                        break;
                    } catch (Throwable th4) {
                        if (traceInputStream == 0) {
                            throw th4;
                        }
                        try {
                            traceInputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    sentryAndroidOptions.getLogger().m(r5.WARNING, "Failed to read ANR thread dump", th6);
                    x3Var = new x3(c0.NO_DUMP);
                }
                c0 c0Var2 = (c0) x3Var.b;
                if (c0Var2 == c0.NO_DUMP) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
                    return null;
                }
                a0 a0Var = new a0(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), jD, z, z2);
                io.sentry.l0 l0VarF = io.sentry.util.c.f(a0Var);
                h5 h5Var = new h5();
                if (c0Var2 == c0.ERROR) {
                    io.sentry.protocol.p pVar = new io.sentry.protocol.p();
                    pVar.x = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.";
                    h5Var.N = pVar;
                } else if (c0Var2 == c0.DUMP) {
                    h5Var.P = new io.sentry.i2((List) x3Var.d);
                    ArrayList arrayList4 = (ArrayList) x3Var.a;
                    if (arrayList4 != null) {
                        io.sentry.protocol.f fVar = new io.sentry.protocol.f();
                        fVar.b(arrayList4);
                        ((v4) h5Var).K = fVar;
                    }
                    io.sentry.protocol.c cVar3 = (io.sentry.protocol.c) x3Var.e;
                    if (cVar3 != null) {
                        ((v4) h5Var).y.l(cVar3, "art");
                    }
                }
                h5Var.R = r5.FATAL;
                h5Var.M = new Date(jD);
                if (sentryAndroidOptions.isAttachAnrThreadDump() && (bArr = (byte[]) x3Var.c) != null) {
                    l0VarF.f = new io.sentry.a(bArr, "thread-dump.txt", "text/plain");
                }
                return new m0(h5Var, l0VarF, a0Var);
            default:
                long jD2 = m5.d(applicationExitInfo);
                j1 j1Var = new j1(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), jD2, z);
                io.sentry.l0 l0VarF2 = io.sentry.util.c.f(j1Var);
                int iA = m5.A(applicationExitInfo);
                if (iA == 100) {
                    str = "visible";
                } else if (iA == 125) {
                    str = "not_visible";
                } else if (iA == 200) {
                    str = "visible";
                } else if (iA == 230 || iA == 300) {
                    str = "not_visible";
                } else if (iA == 325) {
                    str = "visible";
                } else if (iA == 350 || iA == 1000) {
                    str = "not_visible";
                } else {
                    str = "cached";
                }
                io.sentry.protocol.p pVar2 = new io.sentry.protocol.p();
                String str2 = "Android process killed by MemoryLimiter (importance: " + g(iA) + ")";
                pVar2.x = str2;
                h5 h5Var2 = new h5();
                h5Var2.R = r5.FATAL;
                ((v4) h5Var2).E = "java";
                h5Var2.M = new Date(jD2);
                h5Var2.N = pVar2;
                io.sentry.protocol.o oVar = new io.sentry.protocol.o();
                oVar.x = z ? "AppExitInfo" : "HistoricalAppExitInfo";
                oVar.y = m5.w(applicationExitInfo);
                oVar.A = Boolean.FALSE;
                oVar.D = Boolean.TRUE;
                HashMap map = new HashMap();
                map.put("process_importance", iA + " (" + g(iA) + ")");
                map.put("memory_limit_class", str);
                oVar.C = new HashMap(map);
                io.sentry.protocol.v vVar = new io.sentry.protocol.v();
                vVar.x = "MemoryLimitExceeded";
                vVar.y = str2;
                vVar.z = "io.sentry.android.core";
                vVar.C = oVar;
                h5Var2.h(Collections.singletonList(vVar));
                h5Var2.i(Arrays.asList("memory-limiter", "process_importance:" + iA));
                return new m0(h5Var2, l0VarF2, j1Var);
        }
    }

    @Override // io.sentry.android.core.l0
    public void f(long j) {
        int i = this.a;
        SentryAndroidOptions sentryAndroidOptions = this.b;
        switch (i) {
            case 1:
                io.sentry.android.core.cache.b.k(sentryAndroidOptions, Long.valueOf(j), "last_anr_report", "ANR");
                break;
            default:
                io.sentry.android.core.cache.b.k(sentryAndroidOptions, Long.valueOf(j), "last_memory_limiter_report", "MemoryLimiter");
                break;
        }
    }

    @Override // io.sentry.transport.h
    public boolean isConnected() {
        int i = x.a[this.b.getConnectionStatusProvider().b0().ordinal()];
        return i == 1 || i == 2 || i == 3;
    }
}
