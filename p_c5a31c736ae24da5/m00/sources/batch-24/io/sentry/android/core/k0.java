package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import io.sentry.ILogger;
import io.sentry.f7;
import io.sentry.h5;
import io.sentry.i5;
import io.sentry.protocol.DebugImage;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.s3;
import io.sentry.t3;
import io.sentry.v4;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0 implements io.sentry.g0 {
    public final Context a;
    public final SentryAndroidOptions b;
    public final o0 c;
    public final i5 d;
    public final io.sentry.cache.g e;
    public final List f = Collections.singletonList(new i0(this));

    public k0(Context context, o0 o0Var, SentryAndroidOptions sentryAndroidOptions) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        this.b = sentryAndroidOptions;
        this.c = o0Var;
        this.e = sentryAndroidOptions.findPersistingScopeObserver();
        this.d = new i5(new io.sentry.d(sentryAndroidOptions));
    }

    /* JADX WARN: Code duplicated, block: B:241:0x0529 */
    /* JADX WARN: Code duplicated, block: B:375:0x07a8 */
    /* JADX WARN: Code duplicated, block: B:377:0x07b4 */
    /* JADX WARN: Code duplicated, block: B:379:0x07ba */
    /* JADX WARN: Code duplicated, block: B:381:0x07d2 */
    /* JADX WARN: Code duplicated, block: B:383:0x07d8 */
    /* JADX WARN: Code duplicated, block: B:416:0x08c2 */
    /* JADX WARN: Code duplicated, block: B:419:0x08ee */
    /* JADX WARN: Code duplicated, block: B:421:0x0905 */
    /* JADX WARN: Code duplicated, block: B:423:0x0945 */
    /* JADX WARN: Code duplicated, block: B:425:0x096c */
    /* JADX WARN: Code duplicated, block: B:426:0x0975 */
    /* JADX WARN: Code duplicated, block: B:429:0x097e */
    /* JADX WARN: Code duplicated, block: B:431:0x0989 */
    /* JADX WARN: Code duplicated, block: B:436:0x09ab */
    /* JADX WARN: Code duplicated, block: B:438:0x09b7 */
    /* JADX WARN: Code duplicated, block: B:442:0x09cc */
    /* JADX WARN: Code duplicated, block: B:446:0x0a19 */
    /* JADX WARN: Code duplicated, block: B:449:0x0a93 */
    /* JADX WARN: Code duplicated, block: B:450:0x0a95 */
    /* JADX WARN: Code duplicated, block: B:453:0x0ac0 */
    /* JADX WARN: Code duplicated, block: B:455:0x0ac4 */
    /* JADX WARN: Code duplicated, block: B:458:0x0ada */
    /* JADX WARN: Code duplicated, block: B:460:0x0b37 */
    /* JADX WARN: Code duplicated, block: B:461:0x0b44 */
    /* JADX WARN: Code duplicated, block: B:468:0x0b6d */
    /* JADX WARN: Code duplicated, block: B:472:0x0b7a */
    /* JADX WARN: Code duplicated, block: B:474:0x0b84 */
    /* JADX WARN: Code duplicated, block: B:507:0x0bf9 */
    /* JADX WARN: Code duplicated, block: B:508:0x0bfb */
    /* JADX WARN: Code duplicated, block: B:512:0x0c13 */
    /* JADX WARN: Code duplicated, block: B:515:0x0c1f */
    /* JADX WARN: Code duplicated, block: B:582:0x0a08 */
    /* JADX WARN: Code duplicated, block: B:584:0x09df */
    /* JADX WARN: Code duplicated, block: B:590:0x09bc */
    /* JADX WARN: Instruction removed from duplicated block: B:458:0x0ada, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:472:0x0b7a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v94, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2, types: [io.sentry.hints.b] */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r35v0, types: [io.sentry.android.core.k0] */
    /* JADX WARN: Type inference failed for: r35v13 */
    /* JADX WARN: Type inference failed for: r35v14 */
    /* JADX WARN: Type inference failed for: r35v15, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r35v16 */
    /* JADX WARN: Type inference failed for: r35v17 */
    /* JADX WARN: Type inference failed for: r35v3 */
    /* JADX WARN: Type inference failed for: r35v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v10, types: [io.sentry.protocol.e] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v42, types: [io.sentry.protocol.e] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v49, types: [io.sentry.hints.b] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v47, types: [java.io.File] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // io.sentry.g0
    public final h5 b(h5 h5Var, io.sentry.l0 l0Var) {
        i0 i0Var;
        Context context;
        Long l;
        Long lValueOf;
        Long lValueOf2;
        ?? r19;
        ?? r20;
        long j;
        long j2;
        j0 j0Var;
        i0 i0Var2;
        List list;
        Class cls;
        String str;
        File[] fileArr;
        String strA;
        SentryAndroidOptions sentryAndroidOptions;
        ?? r3;
        ?? r110;
        ArrayList arrayListD;
        List list2;
        ?? r0;
        io.sentry.protocol.a aVarE;
        String cacheDirPath;
        long time;
        Throwable th;
        e71 e71Var;
        r5 r5Var;
        ?? r21;
        ?? r111;
        ArrayList arrayList;
        io.sentry.android.core.anr.a aVar;
        SentryAndroidOptions sentryAndroidOptions2;
        int i;
        io.sentry.protocol.profiling.a aVar2;
        ArrayList arrayList2;
        HashMap map;
        ArrayList arrayList3;
        HashMap map2;
        Iterator it;
        Iterator it2;
        String str2;
        s3 s3Var;
        String str3;
        io.sentry.protocol.f fVar;
        io.sentry.protocol.w wVar;
        StackTraceElement[] stackTraceElementArr;
        StackTraceElement[] stackTraceElementArr2;
        ArrayList<Integer> arrayList4;
        int length;
        int i2;
        StringBuilder sb;
        String string;
        Integer numValueOf;
        StackTraceElement stackTraceElement;
        String string2;
        Integer numValueOf2;
        io.sentry.protocol.a0 a0Var;
        Integer numValueOf3;
        ?? r35;
        ?? r22;
        ?? r112;
        int i3;
        DisplayMetrics displayMetrics;
        String strA2;
        io.sentry.protocol.e0 e0Var;
        ArrayList arrayList5;
        h5 h5Var2 = h5Var;
        Object objB = l0Var.b("sentry:typeCheckHint");
        boolean z = objB instanceof io.sentry.hints.b;
        SentryAndroidOptions sentryAndroidOptions3 = this.b;
        if (!z) {
            sentryAndroidOptions3.getLogger().t(r5.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return h5Var2;
        }
        io.sentry.hints.b bVar = (io.sentry.hints.b) objB;
        Iterator it3 = this.f.iterator();
        do {
            if (!it3.hasNext()) {
                i0Var = null;
                break;
            }
            i0Var = (i0) it3.next();
            i0Var.getClass();
        } while (!(objB instanceof a0));
        String str4 = "ANR";
        if (i0Var != null) {
            boolean zEquals = bVar instanceof io.sentry.hints.a ? "anr_background".equals(((io.sentry.hints.a) bVar).e()) : false;
            k0 k0Var = i0Var.a;
            if (((v4) h5Var2).E == null) {
                ((v4) h5Var2).E = "java";
            }
            if (h5Var2.d() == null) {
                io.sentry.protocol.o oVar = new io.sentry.protocol.o();
                if (bVar.a()) {
                    oVar.x = "AppExitInfo";
                } else {
                    oVar.x = "HistoricalAppExitInfo";
                }
                ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(zEquals ? "Background ANR" : "ANR", Thread.currentThread());
                ArrayList arrayListE = h5Var2.e();
                if (arrayListE == null) {
                    e0Var = null;
                    break;
                }
                Iterator it4 = arrayListE.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        e0Var = null;
                        break;
                    }
                    e0Var = (io.sentry.protocol.e0) it4.next();
                    String str5 = e0Var.z;
                    if (str5 != null && str5.equals("main")) {
                        break;
                    }
                }
                if (e0Var == null) {
                    e0Var = new io.sentry.protocol.e0();
                    e0Var.F = new io.sentry.protocol.c0();
                }
                k0Var.d.getClass();
                io.sentry.protocol.c0 c0Var = e0Var.F;
                if (c0Var == null) {
                    arrayList5 = new ArrayList(0);
                } else {
                    ArrayList arrayList6 = new ArrayList(1);
                    arrayList6.add(i5.c(applicationNotResponding, oVar, e0Var.x, c0Var.x, true));
                    arrayList5 = arrayList6;
                }
                h5Var2.h(arrayList5);
            }
        }
        io.sentry.protocol.e eVar = ((v4) h5Var2).y;
        io.sentry.protocol.q qVarH = eVar.h();
        Context context2 = this.a;
        eVar.t(y0.c(context2, sentryAndroidOptions3).g);
        if (qVarH != null) {
            String str6 = qVarH.x;
            eVar.l(qVarH, (str6 == null || str6.isEmpty()) ? "os_1" : "os_" + str6.trim().toLowerCase(Locale.ROOT));
        }
        io.sentry.protocol.h hVarF = eVar.f();
        String str7 = "Error getting installationId.";
        o0 o0Var = this.c;
        if (hVarF == null) {
            io.sentry.protocol.h hVar = new io.sentry.protocol.h();
            hVar.y = Build.MANUFACTURER;
            hVar.z = Build.BRAND;
            hVar.A = s0.f(sentryAndroidOptions3.getLogger());
            hVar.B = Build.MODEL;
            hVar.C = Build.ID;
            hVar.D = Build.SUPPORTED_ABIS;
            ActivityManager.MemoryInfo memoryInfoG = s0.g(context2, sentryAndroidOptions3.getLogger());
            context = context2;
            if (memoryInfoG != null) {
                hVar.J = Long.valueOf(memoryInfoG.totalMem);
            }
            hVar.I = o0Var.a();
            ILogger logger = sentryAndroidOptions3.getLogger();
            try {
                displayMetrics = context.getResources().getDisplayMetrics();
            } catch (Throwable th2) {
                logger.m(r5.ERROR, "Error getting DisplayMetrics.", th2);
                displayMetrics = null;
            }
            if (displayMetrics != null) {
                hVar.R = Integer.valueOf(displayMetrics.widthPixels);
                hVar.S = Integer.valueOf(displayMetrics.heightPixels);
                hVar.T = Float.valueOf(displayMetrics.density);
                hVar.U = Integer.valueOf(displayMetrics.densityDpi);
            }
            if (hVar.X == null) {
                try {
                    strA2 = e1.a(context);
                } catch (Throwable th3) {
                    sentryAndroidOptions3.getLogger().m(r5.ERROR, "Error getting installationId.", th3);
                    strA2 = null;
                }
                hVar.X = strA2;
            }
            ArrayList arrayListA = io.sentry.android.core.internal.util.g.c.a();
            if (!arrayListA.isEmpty()) {
                hVar.c0 = Double.valueOf(((Integer) Collections.max(arrayListA)).doubleValue());
                hVar.b0 = Integer.valueOf(arrayListA.size());
            }
            eVar.q(hVar);
        } else {
            context = context2;
        }
        boolean z2 = bVar instanceof io.sentry.hints.a;
        if (z2) {
            lValueOf = ((io.sentry.hints.a) bVar).b();
            l = lValueOf;
        } else if (bVar instanceof io.sentry.hints.g) {
            lValueOf = Long.valueOf(((v2) ((io.sentry.hints.g) bVar)).A);
            l = lValueOf;
        } else {
            l = null;
        }
        String str8 = (String) io.sentry.cache.a.c(sentryAndroidOptions3, ".options-cache", "app-last-update-time.json", String.class);
        if (str8 == null) {
            lValueOf2 = null;
            r19 = bVar;
            r20 = z2;
        } else {
            try {
                lValueOf2 = Long.valueOf(str8);
                r19 = bVar;
                r20 = z2 ? 1 : 0;
                str4 = "ANR";
                l = l;
            } catch (NumberFormatException e) {
                sentryAndroidOptions3.getLogger().k(r5.ERROR, e, "Failed to read options cache generation.", new Object[0]);
                lValueOf2 = null;
                r19 = bVar;
                r20 = z2;
            }
        }
        PackageInfo packageInfoI = s0.i(context, o0Var);
        if (packageInfoI == null) {
            j2 = 0;
            j = 0;
        } else {
            j = 0;
            j2 = packageInfoI.lastUpdateTime;
        }
        if (l != null && j2 > j && j2 <= l.longValue()) {
            j0Var = (lValueOf2 == null || lValueOf2.longValue() != j2) ? j0.CURRENT : j0.PERSISTED_WITH_CURRENT_FALLBACK;
        } else if (lValueOf2 == null) {
            j0Var = j0.PERSISTED;
        } else {
            j0Var = (l == null || lValueOf2.longValue() <= j || lValueOf2.longValue() > l.longValue()) ? j0.NONE : j0.PERSISTED;
        }
        j0 j0Var2 = j0Var;
        if (!r19.a()) {
            if (((v4) h5Var2).C == null) {
                ((v4) h5Var2).C = (String) e("release.json", String.class, sentryAndroidOptions3.getRelease(), j0Var2);
            }
            if (((v4) h5Var2).D == null) {
                ((v4) h5Var2).D = (String) e("environment.json", String.class, sentryAndroidOptions3.getEnvironment(), j0Var2);
            }
            h(h5Var2, j0Var2);
            g(h5Var);
            sentryAndroidOptions3.getLogger().t(r5.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
            return h5Var2;
        }
        if (((v4) h5Var2).A == null) {
            ((v4) h5Var2).A = (io.sentry.protocol.r) f(sentryAndroidOptions3, "request.json", io.sentry.protocol.r.class);
        }
        if (((v4) h5Var2).F == null) {
            ((v4) h5Var2).F = (io.sentry.protocol.i0) f(sentryAndroidOptions3, "user.json", io.sentry.protocol.i0.class);
        }
        Map map3 = (Map) f(sentryAndroidOptions3, "tags.json", Map.class);
        if (map3 == null) {
            i0Var2 = i0Var;
        } else {
            i0Var2 = i0Var;
            if (((v4) h5Var2).B == null) {
                h5Var2.c(new HashMap(map3));
            } else {
                Iterator it5 = map3.entrySet().iterator();
                while (it5.hasNext()) {
                    Map.Entry entry = (Map.Entry) it5.next();
                    Iterator it6 = it5;
                    if (!((v4) h5Var2).B.containsKey(entry.getKey())) {
                        h5Var2.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    it5 = it6;
                }
            }
        }
        List list3 = ((v4) h5Var2).J;
        if ((list3 == null || list3.isEmpty()) && (list = (List) f(sentryAndroidOptions3, "breadcrumbs.json", List.class)) != null) {
            ((v4) h5Var2).J = new ArrayList(list);
        }
        Map map4 = (Map) f(sentryAndroidOptions3, "extras.json", Map.class);
        if (map4 != null) {
            if (((v4) h5Var2).L == null) {
                ((v4) h5Var2).L = new HashMap(new HashMap(map4));
            } else {
                Iterator it7 = map4.entrySet().iterator();
                while (it7.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it7.next();
                    Iterator it8 = it7;
                    if (!((v4) h5Var2).L.containsKey(entry2.getKey())) {
                        ((v4) h5Var2).L.put((String) entry2.getKey(), entry2.getValue());
                    }
                    it7 = it8;
                    str7 = str7;
                }
            }
        }
        String str9 = str7;
        io.sentry.protocol.e eVar2 = (io.sentry.protocol.e) f(sentryAndroidOptions3, "contexts.json", io.sentry.protocol.e.class);
        if (eVar2 != null) {
            Iterator it9 = new io.sentry.protocol.e(eVar2).x.entrySet().iterator();
            while (it9.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it9.next();
                Object value = entry3.getValue();
                Iterator it10 = it9;
                if ((!"trace".equals(entry3.getKey()) || !(value instanceof f7)) && !eVar.b(entry3.getKey())) {
                    eVar.l(value, (String) entry3.getKey());
                }
                it9 = it10;
            }
        }
        String str10 = (String) f(sentryAndroidOptions3, "transaction.json", String.class);
        if (h5Var2.S == null) {
            h5Var2.S = str10;
        }
        List list4 = (List) f(sentryAndroidOptions3, "fingerprint.json", List.class);
        if (h5Var2.T == null) {
            h5Var2.i(list4);
        }
        r5 r5Var2 = (r5) f(sentryAndroidOptions3, "level.json", r5.class);
        if (h5Var2.R == null) {
            h5Var2.R = r5Var2;
        }
        f7 f7Var = (f7) f(sentryAndroidOptions3, "trace.json", f7.class);
        if (eVar.j() == null && f7Var != null) {
            eVar.x(f7Var);
        }
        String str11 = (String) f(sentryAndroidOptions3, "replay.json", String.class);
        String cacheDirPath2 = sentryAndroidOptions3.getCacheDirPath();
        if (cacheDirPath2 == null) {
            cls = Map.class;
            str = "tags.json";
        } else {
            cls = Map.class;
            str = "tags.json";
            if (!new File(cacheDirPath2, dr0.i("replay_", str11)).exists()) {
                Double d = sentryAndroidOptions3.getSessionReplay().g;
                String str12 = (String) e("replay-error-sample-rate.json", String.class, d == null ? null : d.toString(), j0Var2);
                if (str12 != null) {
                    try {
                        if (Double.parseDouble(str12) < io.sentry.util.o.a().c()) {
                            sentryAndroidOptions3.getLogger().t(r5.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", ((v4) h5Var2).x);
                        } else {
                            File[] fileArrListFiles = new File(cacheDirPath2).listFiles();
                            if (fileArrListFiles != null) {
                                int length2 = fileArrListFiles.length;
                                long jLastModified = Long.MIN_VALUE;
                                String strSubstring = null;
                                int i4 = 0;
                                while (i4 < length2) {
                                    File file = fileArrListFiles[i4];
                                    if (file.isDirectory()) {
                                        fileArr = fileArrListFiles;
                                        if (file.getName().startsWith("replay_") && file.lastModified() > jLastModified && file.lastModified() <= h5Var2.M.getTime()) {
                                            jLastModified = file.lastModified();
                                            strSubstring = file.getName().substring(7);
                                        }
                                    } else {
                                        fileArr = fileArrListFiles;
                                    }
                                    i4++;
                                    fileArrListFiles = fileArr;
                                }
                                str11 = strSubstring;
                            } else {
                                str11 = null;
                            }
                            if (str11 != null) {
                                Charset charset = io.sentry.cache.g.f;
                                io.sentry.cache.a.d(sentryAndroidOptions3, str11, ".scope-cache", "replay.json");
                                eVar.l(str11, "replay_id");
                            }
                        }
                    } catch (Throwable th4) {
                        sentryAndroidOptions3.getLogger().m(r5.ERROR, "Error parsing replay sample rate.", th4);
                    }
                }
            } else if (str11 != null) {
                Charset charset2 = io.sentry.cache.g.f;
                io.sentry.cache.a.d(sentryAndroidOptions3, str11, ".scope-cache", "replay.json");
                eVar.l(str11, "replay_id");
            }
        }
        if (((v4) h5Var2).C == null) {
            ((v4) h5Var2).C = (String) e("release.json", String.class, sentryAndroidOptions3.getRelease(), j0Var2);
        }
        if (((v4) h5Var2).D == null) {
            ((v4) h5Var2).D = (String) e("environment.json", String.class, sentryAndroidOptions3.getEnvironment(), j0Var2);
        }
        h(h5Var2, j0Var2);
        io.sentry.protocol.f fVar2 = ((v4) h5Var2).K;
        if (fVar2 == null) {
            fVar2 = new io.sentry.protocol.f();
        }
        if (fVar2.y == null) {
            fVar2.b(new ArrayList());
        }
        List list5 = fVar2.y;
        String str13 = "proguard";
        String str14 = "proguard-uuid.json";
        if (list5 != null) {
            String str15 = (String) d("proguard-uuid.json", String.class, sentryAndroidOptions3.getProguardUuid(), j0Var2);
            if (str15 != null) {
                DebugImage debugImage = new DebugImage();
                debugImage.setType("proguard");
                debugImage.setUuid(str15);
                list5.add(debugImage);
            }
            ((v4) h5Var2).K = fVar2;
        }
        if (((v4) h5Var2).z == null) {
            ((v4) h5Var2).z = (io.sentry.protocol.u) d("sdk-version.json", io.sentry.protocol.u.class, sentryAndroidOptions3.getSdkVersion(), j0Var2);
        }
        io.sentry.protocol.a aVarE2 = eVar.e();
        if (aVarE2 == null) {
            aVarE2 = new io.sentry.protocol.a();
        }
        io.sentry.protocol.a aVar3 = aVarE2;
        aVar3.B = (String) s0.c.c(context);
        PackageInfo packageInfoI2 = s0.i(context, o0Var);
        if (packageInfoI2 != null) {
            aVar3.x = packageInfoI2.packageName;
        }
        try {
            r0 r0Var = y0.c(context, sentryAndroidOptions3).f;
            if (r0Var != null) {
                aVar3.I = Boolean.valueOf(r0Var.a);
                String[] strArr = (String[]) r0Var.b;
                if (strArr != null) {
                    aVar3.J = Arrays.asList(strArr);
                }
            }
        } catch (Throwable th5) {
            sentryAndroidOptions3.getLogger().m(r5.ERROR, "Error getting split apks info.", th5);
        }
        eVar.o(aVar3);
        g(h5Var);
        Map map5 = (Map) e(str, cls, sentryAndroidOptions3.getTags(), j0Var2);
        if (map5 != null) {
            if (((v4) h5Var2).B == null) {
                h5Var2.c(new HashMap(map5));
            } else {
                for (Map.Entry entry4 : map5.entrySet()) {
                    if (!((v4) h5Var2).B.containsKey(entry4.getKey())) {
                        h5Var2.b((String) entry4.getKey(), (String) entry4.getValue());
                    }
                }
            }
        }
        io.sentry.protocol.i0 i0Var3 = ((v4) h5Var2).F;
        if (i0Var3 == null) {
            i0Var3 = new io.sentry.protocol.i0();
            ((v4) h5Var2).F = i0Var3;
        }
        io.sentry.protocol.i0 i0Var4 = i0Var3;
        if (i0Var4.y == null) {
            try {
                strA = e1.a(context);
            } catch (Throwable th6) {
                sentryAndroidOptions3.getLogger().m(r5.ERROR, str9, th6);
                strA = null;
            }
            i0Var4.y = strA;
        }
        if (i0Var4.A == null && sentryAndroidOptions3.isSendDefaultPii()) {
            i0Var4.A = "{{auto}}";
        }
        try {
            r0 r0Var2 = y0.c(context, sentryAndroidOptions3).e;
            if (r0Var2 != null) {
                HashMap map6 = new HashMap();
                map6.put("isSideLoaded", String.valueOf(r0Var2.a));
                String str16 = (String) r0Var2.b;
                if (str16 != null) {
                    map6.put("installerStore", str16);
                }
                for (Map.Entry entry5 : map6.entrySet()) {
                    h5Var2.b((String) entry5.getKey(), (String) entry5.getValue());
                }
            }
        } catch (Throwable th7) {
            sentryAndroidOptions3.getLogger().m(r5.ERROR, "Error getting side loaded info.", th7);
        }
        if (i0Var2 != null) {
            boolean zEquals2 = r20 != 0 ? "anr_background".equals(((io.sentry.hints.a) r19).e()) : false;
            k0 k0Var2 = i0Var2.a;
            SentryAndroidOptions sentryAndroidOptions4 = k0Var2.b;
            if (!sentryAndroidOptions4.isAnrProfilingEnabled() || zEquals2 || (cacheDirPath = sentryAndroidOptions4.getCacheDirPath()) == null) {
                sentryAndroidOptions = sentryAndroidOptions4;
                r3 = eVar;
                r110 = zEquals2;
                h5Var2 = h5Var2;
            } else {
                this = new File(cacheDirPath);
                if (r20 != 0) {
                    Long lB = ((io.sentry.hints.a) r19).b();
                    if (lB != null) {
                        time = lB.longValue();
                    } else {
                        Date date = h5Var2.M;
                        if (date != null) {
                            time = date.getTime();
                        } else {
                            sentryAndroidOptions = sentryAndroidOptions4;
                            r3 = eVar;
                            r110 = zEquals2;
                            h5Var2 = h5Var2;
                        }
                    }
                    try {
                        io.sentry.android.core.anr.e.b(this);
                        File file2 = new File((File) this, "anr_profile_old");
                        try {
                            try {
                                if (file2.exists()) {
                                    this = this;
                                    r20 = eVar;
                                    r19 = zEquals2;
                                    sentryAndroidOptions4.getLogger().t(r5.DEBUG, "Reading ANR profile", new Object[0]);
                                    io.sentry.android.core.anr.d dVar = new io.sentry.android.core.anr.d(sentryAndroidOptions4, file2);
                                    try {
                                        e71Var = new e71(dVar.x.G());
                                        try {
                                            dVar.close();
                                            i3 = 0;
                                            r112 = r19;
                                            r22 = r20;
                                            r35 = this;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            try {
                                                ILogger logger2 = sentryAndroidOptions4.getLogger();
                                                r5Var = r5.INFO;
                                                logger2.m(r5Var, "Could not retrieve ANR profile", th);
                                                r111 = r19;
                                                r21 = r20;
                                                if (!io.sentry.android.core.anr.e.a(this)) {
                                                    sentryAndroidOptions4.getLogger().t(r5Var, "Could not delete ANR profile file", new Object[0]);
                                                    r111 = r19;
                                                    r21 = r20;
                                                }
                                            } catch (Throwable th9) {
                                                if (!io.sentry.android.core.anr.e.a(this)) {
                                                    sentryAndroidOptions4.getLogger().t(r5.INFO, "Could not delete ANR profile file", new Object[0]);
                                                }
                                                throw th9;
                                            }
                                        }
                                    } catch (Throwable th10) {
                                        try {
                                            dVar.close();
                                            throw th10;
                                        } catch (Throwable th11) {
                                            th10.addSuppressed(th11);
                                            throw th10;
                                        }
                                    }
                                } else {
                                    r35 = this;
                                    r22 = eVar;
                                    r112 = zEquals2;
                                    i3 = 0;
                                    sentryAndroidOptions4.getLogger().t(r5.DEBUG, "No ANR profile file found", new Object[0]);
                                    e71Var = null;
                                }
                                r111 = r112;
                                r21 = r22;
                                if (!io.sentry.android.core.anr.e.a(r35)) {
                                    sentryAndroidOptions4.getLogger().t(r5.INFO, "Could not delete ANR profile file", new Object[i3]);
                                    r111 = r112;
                                    r21 = r22;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                e71Var = null;
                                try {
                                    ILogger logger3 = sentryAndroidOptions4.getLogger();
                                    r5Var = r5.INFO;
                                    logger3.m(r5Var, "Could not retrieve ANR profile", th);
                                    r111 = r19;
                                    r21 = r20;
                                    if (!io.sentry.android.core.anr.e.a(this)) {
                                        sentryAndroidOptions4.getLogger().t(r5Var, "Could not delete ANR profile file", new Object[0]);
                                        r111 = r19;
                                        r21 = r20;
                                    }
                                    if (e71Var == null) {
                                        ArrayList arrayList7 = (ArrayList) e71Var.c;
                                        sentryAndroidOptions4.getLogger().t(r5.INFO, "ANR profile found", new Object[0]);
                                        if (time >= e71Var.a) {
                                            sentryAndroidOptions = sentryAndroidOptions4;
                                            r3 = r21;
                                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "ANR profile found, but doesn't match", new Object[0]);
                                            h5Var2 = h5Var2;
                                            r110 = r111;
                                        } else {
                                            sentryAndroidOptions = sentryAndroidOptions4;
                                            r3 = r21;
                                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "ANR profile found, but doesn't match", new Object[0]);
                                            h5Var2 = h5Var2;
                                            r110 = r111;
                                        }
                                        if (h5Var2.T == null) {
                                            if (sentryAndroidOptions.isEnableAnrFingerprinting()) {
                                                h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                            } else {
                                                h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                            }
                                        }
                                        r0 = r110 ^ 1;
                                        aVarE = r3.e();
                                        if (aVarE == null) {
                                            aVarE = new io.sentry.protocol.a();
                                            r3.o(aVarE);
                                        }
                                        if (aVarE.H == null) {
                                            aVarE.H = Boolean.valueOf((boolean) r0);
                                        }
                                        return h5Var2;
                                    }
                                    sentryAndroidOptions = sentryAndroidOptions4;
                                    r3 = r21;
                                    h5Var2 = h5Var2;
                                    r110 = r111;
                                    if (h5Var2.T == null) {
                                        if (sentryAndroidOptions.isEnableAnrFingerprinting()) {
                                            h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                        } else {
                                            h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                        }
                                    }
                                    r0 = r110 ^ 1;
                                    aVarE = r3.e();
                                    if (aVarE == null) {
                                        aVarE = new io.sentry.protocol.a();
                                        r3.o(aVarE);
                                    }
                                    if (aVarE.H == null) {
                                        aVarE.H = Boolean.valueOf((boolean) r0);
                                    }
                                    return h5Var2;
                                } catch (Throwable th13) {
                                    if (!io.sentry.android.core.anr.e.a(this)) {
                                        sentryAndroidOptions4.getLogger().t(r5.INFO, "Could not delete ANR profile file", new Object[0]);
                                    }
                                    throw th13;
                                }
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            r20 = eVar;
                            r19 = zEquals2;
                            e71Var = null;
                            try {
                                ILogger logger4 = sentryAndroidOptions4.getLogger();
                                r5Var = r5.INFO;
                                logger4.m(r5Var, "Could not retrieve ANR profile", th);
                                r111 = r19;
                                r21 = r20;
                                if (!io.sentry.android.core.anr.e.a(this)) {
                                    sentryAndroidOptions4.getLogger().t(r5Var, "Could not delete ANR profile file", new Object[0]);
                                    r111 = r19;
                                    r21 = r20;
                                }
                                if (e71Var == null) {
                                    ArrayList arrayList8 = (ArrayList) e71Var.c;
                                    sentryAndroidOptions4.getLogger().t(r5.INFO, "ANR profile found", new Object[0]);
                                    if (time >= e71Var.a) {
                                        sentryAndroidOptions = sentryAndroidOptions4;
                                        r3 = r21;
                                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "ANR profile found, but doesn't match", new Object[0]);
                                        h5Var2 = h5Var2;
                                        r110 = r111;
                                    } else {
                                        sentryAndroidOptions = sentryAndroidOptions4;
                                        r3 = r21;
                                        sentryAndroidOptions.getLogger().t(r5.DEBUG, "ANR profile found, but doesn't match", new Object[0]);
                                        h5Var2 = h5Var2;
                                        r110 = r111;
                                    }
                                    if (h5Var2.T == null) {
                                        if (sentryAndroidOptions.isEnableAnrFingerprinting()) {
                                            h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                        } else {
                                            h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                        }
                                    }
                                    r0 = r110 ^ 1;
                                    aVarE = r3.e();
                                    if (aVarE == null) {
                                        aVarE = new io.sentry.protocol.a();
                                        r3.o(aVarE);
                                    }
                                    if (aVarE.H == null) {
                                        aVarE.H = Boolean.valueOf((boolean) r0);
                                    }
                                    return h5Var2;
                                }
                                sentryAndroidOptions = sentryAndroidOptions4;
                                r3 = r21;
                                h5Var2 = h5Var2;
                                r110 = r111;
                                if (h5Var2.T == null) {
                                    if (sentryAndroidOptions.isEnableAnrFingerprinting()) {
                                        h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                    } else {
                                        h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                    }
                                }
                                r0 = r110 ^ 1;
                                aVarE = r3.e();
                                if (aVarE == null) {
                                    aVarE = new io.sentry.protocol.a();
                                    r3.o(aVarE);
                                }
                                if (aVarE.H == null) {
                                    aVarE.H = Boolean.valueOf((boolean) r0);
                                }
                                return h5Var2;
                            } catch (Throwable th15) {
                                if (!io.sentry.android.core.anr.e.a(this)) {
                                    sentryAndroidOptions4.getLogger().t(r5.INFO, "Could not delete ANR profile file", new Object[0]);
                                }
                                throw th15;
                            }
                        }
                    } catch (Throwable th16) {
                        th = th16;
                    }
                    if (e71Var == null) {
                        sentryAndroidOptions = sentryAndroidOptions4;
                    } else {
                        ArrayList arrayList9 = (ArrayList) e71Var.c;
                        sentryAndroidOptions4.getLogger().t(r5.INFO, "ANR profile found", new Object[0]);
                        if (time >= e71Var.a || time > e71Var.b) {
                            sentryAndroidOptions = sentryAndroidOptions4;
                            r3 = r21;
                            sentryAndroidOptions.getLogger().t(r5.DEBUG, "ANR profile found, but doesn't match", new Object[0]);
                            h5Var2 = h5Var2;
                            r110 = r111;
                        } else {
                            ArrayList arrayList10 = io.sentry.android.core.anr.c.a;
                            if (arrayList9.isEmpty()) {
                                arrayList = arrayList9;
                                sentryAndroidOptions = sentryAndroidOptions4;
                            } else {
                                HashMap map7 = new HashMap();
                                Iterator it11 = arrayList9.iterator();
                                while (it11.hasNext()) {
                                    io.sentry.android.core.anr.g gVar = (io.sentry.android.core.anr.g) it11.next();
                                    StackTraceElement[] stackTraceElementArr3 = gVar.x;
                                    if (stackTraceElementArr3.length >= 2) {
                                        int length3 = stackTraceElementArr3.length - 1;
                                        int i5 = 0;
                                        while (length3 >= 0) {
                                            ArrayList arrayList11 = arrayList9;
                                            String className = stackTraceElementArr3[length3].getClassName();
                                            Iterator it12 = io.sentry.android.core.anr.c.a.iterator();
                                            while (true) {
                                                if (!it12.hasNext()) {
                                                    sentryAndroidOptions2 = sentryAndroidOptions4;
                                                    i5++;
                                                    break;
                                                }
                                                sentryAndroidOptions2 = sentryAndroidOptions4;
                                                if (className.startsWith((String) it12.next())) {
                                                    break;
                                                }
                                                sentryAndroidOptions4 = sentryAndroidOptions2;
                                            }
                                            float length4 = i5 / (stackTraceElementArr3.length - length3);
                                            io.sentry.android.core.anr.b bVar2 = new io.sentry.android.core.anr.b(stackTraceElementArr3, length3, stackTraceElementArr3.length - 1);
                                            io.sentry.android.core.anr.a aVar4 = (io.sentry.android.core.anr.a) map7.get(bVar2);
                                            if (aVar4 == null) {
                                                StackTraceElement[] stackTraceElementArr4 = gVar.x;
                                                i = length3;
                                                map7.put(bVar2, new io.sentry.android.core.anr.a(stackTraceElementArr4, i, stackTraceElementArr4.length - 1, gVar.y, length4));
                                            } else {
                                                i = length3;
                                                long j3 = gVar.y;
                                                aVar4.g = Math.min(aVar4.g, j3);
                                                aVar4.h = Math.max(aVar4.h, j3);
                                                aVar4.f++;
                                            }
                                            length3 = i - 1;
                                            map7 = map7;
                                            it11 = it11;
                                            stackTraceElementArr3 = stackTraceElementArr3;
                                            sentryAndroidOptions4 = sentryAndroidOptions2;
                                            arrayList9 = arrayList11;
                                        }
                                    }
                                }
                                arrayList = arrayList9;
                                sentryAndroidOptions = sentryAndroidOptions4;
                                HashMap map8 = map7;
                                if (!map8.isEmpty()) {
                                    aVar = (io.sentry.android.core.anr.a) Collections.max(map8.values(), new q2(1));
                                }
                                if (aVar == null) {
                                    aVar2 = new io.sentry.protocol.profiling.a();
                                    arrayList2 = new ArrayList();
                                    map = new HashMap();
                                    arrayList3 = new ArrayList();
                                    map2 = new HashMap();
                                    it = arrayList.iterator();
                                    while (true) {
                                        it2 = it;
                                        if (it.hasNext()) {
                                            break;
                                        }
                                        io.sentry.android.core.anr.g gVar2 = (io.sentry.android.core.anr.g) it2.next();
                                        stackTraceElementArr2 = gVar2.x;
                                        io.sentry.android.core.anr.a aVar5 = aVar;
                                        arrayList4 = new ArrayList();
                                        String str17 = str13;
                                        length = stackTraceElementArr2.length;
                                        i2 = 0;
                                        while (i2 < length) {
                                            stackTraceElement = stackTraceElementArr2[i2];
                                            int i6 = i2;
                                            StringBuilder sb2 = new StringBuilder();
                                            int i7 = length;
                                            sb2.append(stackTraceElement.getClassName());
                                            sb2.append("#");
                                            j0 j0Var3 = j0Var2;
                                            sb2.append(stackTraceElement.getMethodName());
                                            sb2.append("#");
                                            sb2.append(stackTraceElement.getFileName());
                                            sb2.append("#");
                                            sb2.append(stackTraceElement.getLineNumber());
                                            string2 = sb2.toString();
                                            numValueOf2 = (Integer) map.get(string2);
                                            if (numValueOf2 == null) {
                                                numValueOf2 = Integer.valueOf(arrayList2.size());
                                                a0Var = new io.sentry.protocol.a0();
                                                a0Var.A = stackTraceElement.getFileName();
                                                a0Var.B = stackTraceElement.getMethodName();
                                                a0Var.C = stackTraceElement.getClassName();
                                                if (stackTraceElement.getLineNumber() > 0) {
                                                    numValueOf3 = Integer.valueOf(stackTraceElement.getLineNumber());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                a0Var.D = numValueOf3;
                                                if (stackTraceElement.isNativeMethod()) {
                                                    a0Var.J = Boolean.TRUE;
                                                }
                                                arrayList2.add(a0Var);
                                                map.put(string2, numValueOf2);
                                            }
                                            arrayList4.add(numValueOf2);
                                            i2 = i6 + 1;
                                            length = i7;
                                            j0Var2 = j0Var3;
                                            str14 = str14;
                                        }
                                        j0 j0Var4 = j0Var2;
                                        String str18 = str14;
                                        sb = new StringBuilder();
                                        for (Integer num : arrayList4) {
                                            if (sb.length() > 0) {
                                                sb.append(",");
                                            }
                                            sb.append(num);
                                        }
                                        string = sb.toString();
                                        numValueOf = (Integer) map2.get(string);
                                        if (numValueOf == null) {
                                            numValueOf = Integer.valueOf(arrayList3.size());
                                            arrayList3.add(new ArrayList(arrayList4));
                                            map2.put(string, numValueOf);
                                        }
                                        io.sentry.protocol.profiling.b bVar3 = new io.sentry.protocol.profiling.b();
                                        bVar3.x = gVar2.y / 1000.0d;
                                        bVar3.y = numValueOf.intValue();
                                        bVar3.z = "0";
                                        aVar2.x.add(bVar3);
                                        it = it2;
                                        map = map;
                                        aVar = aVar5;
                                        str13 = str17;
                                        j0Var2 = j0Var4;
                                        str14 = str18;
                                    }
                                    io.sentry.android.core.anr.a aVar6 = aVar;
                                    j0 j0Var5 = j0Var2;
                                    str2 = str13;
                                    String str19 = str14;
                                    if (aVar2.x.size() == 1) {
                                        io.sentry.protocol.profiling.b bVar4 = (io.sentry.protocol.profiling.b) aVar2.x.get(0);
                                        io.sentry.protocol.profiling.b bVar5 = new io.sentry.protocol.profiling.b();
                                        bVar5.x = bVar4.x;
                                        bVar5.y = bVar4.y;
                                        bVar5.z = bVar4.z;
                                        bVar5.A = io.sentry.util.c.p(bVar4.A);
                                        bVar5.x = bVar4.x + 0.033d;
                                        aVar2.x.add(bVar5);
                                    }
                                    aVar2.z = arrayList2;
                                    aVar2.y = arrayList3;
                                    io.sentry.protocol.profiling.c cVar = new io.sentry.protocol.profiling.c();
                                    cVar.x = "main";
                                    cVar.y = 5;
                                    aVar2.A = Collections.singletonMap("0", cVar);
                                    s3Var = new s3(new io.sentry.protocol.w(), new io.sentry.protocol.w(), null, new HashMap(0), Double.valueOf(time / 1000.0d), "android", k0Var2.b);
                                    s3Var.K = aVar2;
                                    str3 = (String) k0Var2.d(str19, String.class, sentryAndroidOptions.getProguardUuid(), j0Var5);
                                    if (str3 == null) {
                                        fVar = null;
                                    } else {
                                        fVar = new io.sentry.protocol.f();
                                        DebugImage debugImage2 = new DebugImage();
                                        debugImage2.setType(str2);
                                        debugImage2.setUuid(str3);
                                        fVar.b(Collections.singletonList(debugImage2));
                                    }
                                    s3Var.x = fVar;
                                    if (io.sentry.protocol.w.y.equals(r4.c().h(s3Var))) {
                                        wVar = null;
                                    } else {
                                        wVar = s3Var.y;
                                    }
                                    stackTraceElementArr = (StackTraceElement[]) Arrays.copyOfRange(aVar6.c, aVar6.d, aVar6.e + 1);
                                    if (stackTraceElementArr.length > 0) {
                                        StackTraceElement stackTraceElement2 = stackTraceElementArr[0];
                                        ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding(stackTraceElement2.getClassName() + "." + stackTraceElement2.getMethodName());
                                        applicationNotResponding2.setStackTrace(stackTraceElementArr);
                                        io.sentry.protocol.o oVar2 = new io.sentry.protocol.o();
                                        oVar2.x = str4;
                                        io.sentry.exception.a aVar7 = new io.sentry.exception.a(oVar2, applicationNotResponding2, null, false);
                                        i5 i5Var = k0Var2.d;
                                        i5Var.getClass();
                                        AtomicInteger atomicInteger = new AtomicInteger(-1);
                                        HashSet hashSet = new HashSet();
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        i5Var.a(aVar7, atomicInteger, hashSet, arrayDeque, null);
                                        h5Var2 = h5Var;
                                        h5Var2.h(new ArrayList(arrayDeque));
                                        if (wVar != null) {
                                            ?? r4 = r21;
                                            r4.l(new t3(wVar), "profile");
                                            h5Var2 = h5Var2;
                                            r3 = r4;
                                            r110 = r111;
                                        }
                                    } else {
                                        h5Var2 = h5Var;
                                    }
                                }
                            }
                            aVar = null;
                            if (aVar == null) {
                                aVar2 = new io.sentry.protocol.profiling.a();
                                arrayList2 = new ArrayList();
                                map = new HashMap();
                                arrayList3 = new ArrayList();
                                map2 = new HashMap();
                                it = arrayList.iterator();
                                while (true) {
                                    it2 = it;
                                    if (it.hasNext()) {
                                        break;
                                        break;
                                    }
                                    io.sentry.android.core.anr.g gVar3 = (io.sentry.android.core.anr.g) it2.next();
                                    stackTraceElementArr2 = gVar3.x;
                                    io.sentry.android.core.anr.a aVar8 = aVar;
                                    arrayList4 = new ArrayList();
                                    String str110 = str13;
                                    length = stackTraceElementArr2.length;
                                    i2 = 0;
                                    while (i2 < length) {
                                        stackTraceElement = stackTraceElementArr2[i2];
                                        int i8 = i2;
                                        StringBuilder sb3 = new StringBuilder();
                                        int i9 = length;
                                        sb3.append(stackTraceElement.getClassName());
                                        sb3.append("#");
                                        j0 j0Var6 = j0Var2;
                                        sb3.append(stackTraceElement.getMethodName());
                                        sb3.append("#");
                                        sb3.append(stackTraceElement.getFileName());
                                        sb3.append("#");
                                        sb3.append(stackTraceElement.getLineNumber());
                                        string2 = sb3.toString();
                                        numValueOf2 = (Integer) map.get(string2);
                                        if (numValueOf2 == null) {
                                            numValueOf2 = Integer.valueOf(arrayList2.size());
                                            a0Var = new io.sentry.protocol.a0();
                                            a0Var.A = stackTraceElement.getFileName();
                                            a0Var.B = stackTraceElement.getMethodName();
                                            a0Var.C = stackTraceElement.getClassName();
                                            if (stackTraceElement.getLineNumber() > 0) {
                                                numValueOf3 = Integer.valueOf(stackTraceElement.getLineNumber());
                                            } else {
                                                numValueOf3 = null;
                                            }
                                            a0Var.D = numValueOf3;
                                            if (stackTraceElement.isNativeMethod()) {
                                                a0Var.J = Boolean.TRUE;
                                            }
                                            arrayList2.add(a0Var);
                                            map.put(string2, numValueOf2);
                                        }
                                        arrayList4.add(numValueOf2);
                                        i2 = i8 + 1;
                                        length = i9;
                                        j0Var2 = j0Var6;
                                        str14 = str14;
                                    }
                                    j0 j0Var7 = j0Var2;
                                    String str111 = str14;
                                    sb = new StringBuilder();
                                    while (r4.hasNext()) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        sb.append(num);
                                    }
                                    string = sb.toString();
                                    numValueOf = (Integer) map2.get(string);
                                    if (numValueOf == null) {
                                        numValueOf = Integer.valueOf(arrayList3.size());
                                        arrayList3.add(new ArrayList(arrayList4));
                                        map2.put(string, numValueOf);
                                    }
                                    io.sentry.protocol.profiling.b bVar6 = new io.sentry.protocol.profiling.b();
                                    bVar6.x = gVar3.y / 1000.0d;
                                    bVar6.y = numValueOf.intValue();
                                    bVar6.z = "0";
                                    aVar2.x.add(bVar6);
                                    it = it2;
                                    map = map;
                                    aVar = aVar8;
                                    str13 = str110;
                                    j0Var2 = j0Var7;
                                    str14 = str111;
                                }
                                io.sentry.android.core.anr.a aVar9 = aVar;
                                j0 j0Var8 = j0Var2;
                                str2 = str13;
                                String str112 = str14;
                                if (aVar2.x.size() == 1) {
                                    io.sentry.protocol.profiling.b bVar7 = (io.sentry.protocol.profiling.b) aVar2.x.get(0);
                                    io.sentry.protocol.profiling.b bVar8 = new io.sentry.protocol.profiling.b();
                                    bVar8.x = bVar7.x;
                                    bVar8.y = bVar7.y;
                                    bVar8.z = bVar7.z;
                                    bVar8.A = io.sentry.util.c.p(bVar7.A);
                                    bVar8.x = bVar7.x + 0.033d;
                                    aVar2.x.add(bVar8);
                                }
                                aVar2.z = arrayList2;
                                aVar2.y = arrayList3;
                                io.sentry.protocol.profiling.c cVar2 = new io.sentry.protocol.profiling.c();
                                cVar2.x = "main";
                                cVar2.y = 5;
                                aVar2.A = Collections.singletonMap("0", cVar2);
                                s3Var = new s3(new io.sentry.protocol.w(), new io.sentry.protocol.w(), null, new HashMap(0), Double.valueOf(time / 1000.0d), "android", k0Var2.b);
                                s3Var.K = aVar2;
                                str3 = (String) k0Var2.d(str112, String.class, sentryAndroidOptions.getProguardUuid(), j0Var8);
                                if (str3 == null) {
                                    fVar = null;
                                } else {
                                    fVar = new io.sentry.protocol.f();
                                    DebugImage debugImage3 = new DebugImage();
                                    debugImage3.setType(str2);
                                    debugImage3.setUuid(str3);
                                    fVar.b(Collections.singletonList(debugImage3));
                                }
                                s3Var.x = fVar;
                                if (io.sentry.protocol.w.y.equals(r4.c().h(s3Var))) {
                                    wVar = null;
                                } else {
                                    wVar = s3Var.y;
                                }
                                stackTraceElementArr = (StackTraceElement[]) Arrays.copyOfRange(aVar9.c, aVar9.d, aVar9.e + 1);
                                if (stackTraceElementArr.length > 0) {
                                    StackTraceElement stackTraceElement3 = stackTraceElementArr[0];
                                    ApplicationNotResponding applicationNotResponding3 = new ApplicationNotResponding(stackTraceElement3.getClassName() + "." + stackTraceElement3.getMethodName());
                                    applicationNotResponding3.setStackTrace(stackTraceElementArr);
                                    io.sentry.protocol.o oVar3 = new io.sentry.protocol.o();
                                    oVar3.x = str4;
                                    io.sentry.exception.a aVar10 = new io.sentry.exception.a(oVar3, applicationNotResponding3, null, false);
                                    i5 i5Var2 = k0Var2.d;
                                    i5Var2.getClass();
                                    AtomicInteger atomicInteger2 = new AtomicInteger(-1);
                                    HashSet hashSet2 = new HashSet();
                                    ArrayDeque arrayDeque2 = new ArrayDeque();
                                    i5Var2.a(aVar10, atomicInteger2, hashSet2, arrayDeque2, null);
                                    h5Var2 = h5Var;
                                    h5Var2.h(new ArrayList(arrayDeque2));
                                    if (wVar != null) {
                                        ?? r5 = r21;
                                        r5.l(new t3(wVar), "profile");
                                        h5Var2 = h5Var2;
                                        r3 = r5;
                                        r110 = r111;
                                    }
                                } else {
                                    h5Var2 = h5Var;
                                }
                            }
                        }
                    }
                    r3 = r21;
                    h5Var2 = h5Var2;
                    r110 = r111;
                } else {
                    sentryAndroidOptions = sentryAndroidOptions4;
                    r3 = eVar;
                    r110 = zEquals2;
                    h5Var2 = h5Var2;
                }
            }
            if (h5Var2.T == null) {
                if (sentryAndroidOptions.isEnableAnrFingerprinting() || (arrayListD = h5Var2.d()) == null || arrayListD.isEmpty()) {
                    h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                } else {
                    Iterator it13 = arrayListD.iterator();
                    while (true) {
                        if (it13.hasNext()) {
                            io.sentry.protocol.c0 c0Var2 = ((io.sentry.protocol.v) it13.next()).B;
                            if (c0Var2 != null && (list2 = c0Var2.x) != null && !list2.isEmpty()) {
                                Iterator it14 = list2.iterator();
                                while (true) {
                                    if (it14.hasNext()) {
                                        io.sentry.protocol.a0 a0Var2 = (io.sentry.protocol.a0) it14.next();
                                        Boolean bool = a0Var2.H;
                                        if (bool == null || !bool.booleanValue()) {
                                            String str20 = a0Var2.C;
                                            if (str20 != null) {
                                                Iterator it15 = io.sentry.android.core.anr.c.a.iterator();
                                                while (true) {
                                                    if (it15.hasNext()) {
                                                        if (str20.startsWith((String) it15.next())) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        h5Var2.i(Arrays.asList("{{ default }}", r110 != 0 ? "background-anr" : "foreground-anr"));
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            h5Var2.i(Arrays.asList("system-frames-only-anr", r110 != 0 ? "background-anr" : "foreground-anr"));
                        }
                    }
                }
            }
            r0 = r110 ^ 1;
            aVarE = r3.e();
            if (aVarE == null) {
                aVarE = new io.sentry.protocol.a();
                r3.o(aVarE);
            }
            if (aVarE.H == null) {
                aVarE.H = Boolean.valueOf((boolean) r0);
            }
        }
        return h5Var2;
    }

    public final Object d(String str, Class cls, Object obj, j0 j0Var) {
        if (j0Var == j0.CURRENT || j0Var == j0.PERSISTED_WITH_CURRENT_FALLBACK) {
            return obj;
        }
        if (j0Var == j0.NONE) {
            return null;
        }
        return io.sentry.cache.a.c(this.b, ".options-cache", str, cls);
    }

    public final Object e(String str, Class cls, Object obj, j0 j0Var) {
        if (j0Var != j0.CURRENT) {
            if (j0Var == j0.NONE) {
                return null;
            }
            Object objC = io.sentry.cache.a.c(this.b, ".options-cache", str, cls);
            if (objC != null || j0Var == j0.PERSISTED) {
                return objC;
            }
        }
        return obj;
    }

    public final Object f(r6 r6Var, String str, Class cls) {
        io.sentry.cache.g gVar = this.e;
        if (gVar == null) {
            return null;
        }
        return gVar.n(r6Var, str, cls);
    }

    public final void g(h5 h5Var) {
        String str = ((v4) h5Var).C;
        io.sentry.protocol.e eVar = ((v4) h5Var).y;
        if (str != null) {
            try {
                io.sentry.protocol.a aVarE = eVar.e();
                if (aVarE == null) {
                    aVarE = new io.sentry.protocol.a();
                }
                String strSubstring = str.substring(str.indexOf(64) + 1, str.indexOf(43));
                String strSubstring2 = str.substring(str.indexOf(43) + 1);
                aVarE.C = strSubstring;
                aVarE.D = strSubstring2;
                eVar.o(aVarE);
            } catch (Throwable unused) {
                this.b.getLogger().t(r5.WARNING, "Failed to parse release from scope cache: %s", str);
            }
        }
    }

    public final void h(h5 h5Var, j0 j0Var) {
        String str;
        String str2 = ((v4) h5Var).I;
        SentryAndroidOptions sentryAndroidOptions = this.b;
        if (str2 == null) {
            ((v4) h5Var).I = (String) e("dist.json", String.class, sentryAndroidOptions.getDist(), j0Var);
        }
        if (((v4) h5Var).I != null || (str = ((v4) h5Var).C) == null) {
            return;
        }
        try {
            ((v4) h5Var).I = str.substring(str.indexOf(43) + 1);
        } catch (Throwable unused) {
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to parse release from scope cache: %s", str);
        }
    }

    @Override // io.sentry.g0
    public final io.sentry.protocol.f0 c(io.sentry.protocol.f0 f0Var, io.sentry.l0 l0Var) {
        return f0Var;
    }
}
