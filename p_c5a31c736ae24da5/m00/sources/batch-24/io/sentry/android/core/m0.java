package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.ILogger;
import io.sentry.f5;
import io.sentry.g5;
import io.sentry.h5;
import io.sentry.m5;
import io.sentry.q5;
import io.sentry.r5;
import io.sentry.v4;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m0 implements l0 {
    public final Object a;
    public final Object b;
    public final Object c;

    public m0(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.a = sentryAndroidOptions;
        this.b = new m1(sentryAndroidOptions);
        this.c = context;
    }

    @Override // io.sentry.android.core.l0
    public boolean a(ApplicationExitInfo applicationExitInfo) {
        return m5.b(applicationExitInfo) == 5;
    }

    @Override // io.sentry.android.core.l0
    public Long b() {
        return io.sentry.android.core.cache.b.j((SentryAndroidOptions) this.a, "last_tombstone_report", "Tombstone");
    }

    @Override // io.sentry.android.core.l0
    public String c() {
        return "Tombstone";
    }

    @Override // io.sentry.android.core.l0
    public boolean d() {
        return ((SentryAndroidOptions) this.a).isReportHistoricalTombstones();
    }

    @Override // io.sentry.android.core.l0
    public m0 e(ApplicationExitInfo applicationExitInfo, boolean z) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.a;
        try {
            boolean zIsAttachRawTombstone = sentryAndroidOptions.isAttachRawTombstone();
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            try {
                if (traceInputStream == null) {
                    ILogger logger = sentryAndroidOptions.getLogger();
                    r5 r5Var = r5.WARNING;
                    m5.f();
                    logger.t(r5Var, "No tombstone InputStream available for ApplicationExitInfo from %s", m5.d(yx.q(m5.d(applicationExitInfo))));
                    if (traceInputStream == null) {
                        return null;
                    }
                    traceInputStream.close();
                    return null;
                }
                byte[] bArrC = zIsAttachRawTombstone ? io.sentry.config.a.C(traceInputStream) : null;
                io.sentry.android.core.internal.tombstone.c cVar = new io.sentry.android.core.internal.tombstone.c(zIsAttachRawTombstone ? new ByteArrayInputStream(bArrC) : traceInputStream, sentryAndroidOptions.getInAppIncludes(), sentryAndroidOptions.getInAppExcludes(), ((Context) this.c).getApplicationInfo().nativeLibraryDir);
                try {
                    h5 h5VarE = cVar.e();
                    cVar.close();
                    traceInputStream.close();
                    long jD = m5.d(applicationExitInfo);
                    h5VarE.M = new Date(jD);
                    v2 v2Var = new v2(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), jD, z);
                    io.sentry.l0 l0VarF = io.sentry.util.c.f(v2Var);
                    if (bArrC != null) {
                        l0VarF.g = new io.sentry.a(bArrC, "tombstone.pb", "application/x-protobuf");
                    }
                    try {
                        h5 h5VarG = g(jD, h5VarE, l0VarF);
                        if (h5VarG != null) {
                            h5VarE = h5VarG;
                        }
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().t(r5.WARNING, "Failed to merge native event with tombstone, continuing without merge: %s", th.getMessage());
                    }
                    return new m0(h5VarE, l0VarF, v2Var);
                } catch (Throwable th2) {
                    try {
                        cVar.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                if (traceInputStream == null) {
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
            ILogger logger2 = sentryAndroidOptions.getLogger();
            r5 r5Var2 = r5.WARNING;
            m5.f();
            logger2.t(r5Var2, "Failed to parse tombstone from %s: %s", m5.d(yx.q(m5.d(applicationExitInfo))), th6.getMessage());
            return null;
        }
        ILogger logger3 = sentryAndroidOptions.getLogger();
        r5 r5Var3 = r5.WARNING;
        m5.f();
        logger3.t(r5Var3, "Failed to parse tombstone from %s: %s", m5.d(yx.q(m5.d(applicationExitInfo))), th6.getMessage());
        return null;
    }

    @Override // io.sentry.android.core.l0
    public void f(long j) {
        io.sentry.android.core.cache.b.k((SentryAndroidOptions) this.a, Long.valueOf(j), "last_tombstone_report", "Tombstone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [io.sentry.android.core.l1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [int] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v36, types: [io.sentry.r6] */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17, types: [long] */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23 */
    /* JADX WARN: Type inference failed for: r19v24 */
    /* JADX WARN: Type inference failed for: r19v25 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [io.sentry.android.core.m1] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [io.sentry.android.core.m0] */
    public h5 g(long j, h5 h5Var, io.sentry.l0 l0Var) {
        ?? r14;
        h5 h5Var2;
        ?? r15;
        ?? r19;
        boolean z;
        File[] fileArr;
        String name;
        Throwable th;
        ?? r0;
        ?? r110;
        ?? r16;
        Throwable th2;
        String string;
        ?? r4;
        Throwable th3;
        String str;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.a;
        m1 m1Var = (m1) this.b;
        ArrayList arrayList = (ArrayList) m1Var.c;
        SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) m1Var.b;
        int i = 0;
        if (m1Var.a) {
            r14 = sentryAndroidOptions;
            h5Var2 = null;
        } else {
            boolean z2 = true;
            m1Var.a = true;
            String outboxPath = sentryAndroidOptions2.getOutboxPath();
            if (outboxPath == null) {
                sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Outbox path is null, skipping native event collection.", new Object[0]);
            } else {
                File[] fileArrListFiles = new File(outboxPath).listFiles();
                if (fileArrListFiles == null) {
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Outbox path is not a directory or an I/O error occurred: %s", outboxPath);
                } else if (fileArrListFiles.length == 0) {
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "No envelope files found in outbox.", new Object[0]);
                } else {
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Scanning %d files in outbox for native events.", Integer.valueOf(fileArrListFiles.length));
                    int length = fileArrListFiles.length;
                    int i2 = 0;
                    ?? r2 = sentryAndroidOptions;
                    ?? r3 = m1Var;
                    while (i2 < length) {
                        File file = fileArrListFiles[i2];
                        if (!file.isFile() || (name = file.getName()) == null || name.startsWith("session") || name.startsWith("previous_session") || name.startsWith("startup_crash")) {
                            r15 = r2;
                            r19 = r3;
                            z = z2;
                            fileArr = fileArrListFiles;
                            this = null;
                        } else {
                            try {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                                int i3 = i;
                                do {
                                    try {
                                        try {
                                            r15 = bufferedInputStream.read();
                                            this = null;
                                            if (r15 == -1) {
                                                if (i3 > 0) {
                                                    break;
                                                }
                                                i3 = -1;
                                                break;
                                            }
                                            i3++;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (Throwable th5) {
                                        th2 = th5;
                                        r15 = r2;
                                        r19 = r3;
                                        z = z2;
                                        fileArr = fileArrListFiles;
                                        this = null;
                                    }
                                } while (r15 != 10);
                                if (i3 < 0) {
                                    try {
                                        bufferedInputStream.close();
                                        r0 = 0;
                                        r15 = r2;
                                        r19 = r3;
                                        z = z2;
                                        fileArr = fileArrListFiles;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        r15 = r2;
                                        r19 = r3;
                                        z = z2;
                                        fileArr = fileArrListFiles;
                                        sentryAndroidOptions2.getLogger().k(r5.DEBUG, th, "Error extracting metadata from envelope file: %s", file.getAbsolutePath());
                                        r16 = r15;
                                        r110 = r19;
                                        r0 = this;
                                        r15 = r16;
                                        r19 = r110;
                                    }
                                } else {
                                    boolean z3 = z2;
                                    fileArr = fileArrListFiles;
                                    long j2 = i3;
                                    r15 = r2;
                                    r19 = r3;
                                    while (true) {
                                        if (j2 < 209715200) {
                                            try {
                                                StringBuilder sb = new StringBuilder();
                                                z = z3;
                                                while (true) {
                                                    try {
                                                        int i4 = bufferedInputStream.read();
                                                        if (i4 == -1) {
                                                            if (sb.length() <= 0) {
                                                                string = null;
                                                                break;
                                                            }
                                                            string = sb.toString();
                                                            break;
                                                        }
                                                        if (i4 == 10) {
                                                            string = sb.toString();
                                                            break;
                                                        }
                                                        sb.append((char) i4);
                                                    } catch (Throwable th7) {
                                                        th2 = th7;
                                                        r15 = r15;
                                                        r19 = r19;
                                                    }
                                                }
                                                if (string != null && !string.isEmpty()) {
                                                    r19 = j2;
                                                    long length2 = r19 + ((long) (string.length() + 1));
                                                    i18 i18VarC = r19.c(string);
                                                    if (i18VarC != null) {
                                                        int i5 = i18VarC.b;
                                                        r15 = "event";
                                                        try {
                                                            if ("event".equals(i18VarC.a)) {
                                                                l1 l1VarA = r19.a(bufferedInputStream, i5, file);
                                                                if (l1VarA != null) {
                                                                    try {
                                                                        bufferedInputStream.close();
                                                                        r15 = r15;
                                                                        r19 = r19;
                                                                        r0 = l1VarA;
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        r15 = r15;
                                                                        r19 = r19;
                                                                        sentryAndroidOptions2.getLogger().k(r5.DEBUG, th, "Error extracting metadata from envelope file: %s", file.getAbsolutePath());
                                                                        r16 = r15;
                                                                        r110 = r19;
                                                                        r0 = this;
                                                                        r15 = r16;
                                                                        r19 = r110;
                                                                    }
                                                                }
                                                            } else {
                                                                m1.d(bufferedInputStream, i5);
                                                            }
                                                            long j3 = length2 + ((long) i5);
                                                            int i6 = bufferedInputStream.read();
                                                            if (i6 != -1) {
                                                                j2 = j3 + 1;
                                                                if (i6 == 10) {
                                                                    r15 = r15;
                                                                    z3 = z;
                                                                    r19 = r19;
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            th2 = th9;
                                                            Throwable th10 = th2;
                                                            try {
                                                                bufferedInputStream.close();
                                                            } catch (Throwable th11) {
                                                                th10.addSuppressed(th11);
                                                            }
                                                            throw th10;
                                                        }
                                                    }
                                                }
                                                r15 = r15;
                                                r19 = r19;
                                            } catch (Throwable th12) {
                                                th2 = th12;
                                                r19 = r19;
                                                z = z3;
                                                r15 = r15;
                                            }
                                        } else {
                                            r19 = r19;
                                            z = z3;
                                            r15 = r15;
                                        }
                                        bufferedInputStream.close();
                                        r16 = r15;
                                        r110 = r19;
                                        r0 = this;
                                        r15 = r16;
                                        r19 = r110;
                                    }
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                r15 = r2;
                                r19 = r3;
                                z = z2;
                                fileArr = fileArrListFiles;
                                this = null;
                            }
                            if (r0 != 0) {
                                arrayList.add(r0);
                                sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Found native event in outbox: %s (timestamp: %d)", file.getName(), Long.valueOf(r0.b));
                            }
                        }
                        i2++;
                        r2 = r15;
                        fileArrListFiles = fileArr;
                        z2 = z;
                        r3 = r19;
                        i = 0;
                    }
                    r14 = r2;
                    h5Var2 = null;
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Collected %d native events from outbox.", Integer.valueOf(arrayList.size()));
                }
            }
            r14 = sentryAndroidOptions;
            h5Var2 = null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                l1 l1Var = (l1) it.next();
                long jAbs = Math.abs(j - l1Var.b);
                if (jAbs <= 5000) {
                    sentryAndroidOptions2.getLogger().t(r5.DEBUG, "Matched native event by timestamp (diff: %d ms)", Long.valueOf(jAbs));
                    arrayList.remove(l1Var);
                    File file2 = l1Var.a;
                    try {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                        try {
                            io.sentry.internal.debugmeta.c cVarA = sentryAndroidOptions2.getEnvelopeReader().a(bufferedInputStream2);
                            if (cVarA != null) {
                                Iterator it2 = ((Iterable) cVarA.z).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        f5 f5Var = (f5) it2.next();
                                        if (q5.Event.equals(f5Var.a.B)) {
                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f5Var.g()), StandardCharsets.UTF_8));
                                            try {
                                                h5 h5Var3 = (h5) sentryAndroidOptions2.getSerializer().b(bufferedReader, h5.class);
                                                if (h5Var3 != null && "native".equals(((v4) h5Var3).E)) {
                                                    m0 m0Var = new m0(h5Var3, file2, cVarA);
                                                    bufferedReader.close();
                                                    bufferedInputStream2.close();
                                                    r4 = m0Var;
                                                    break;
                                                }
                                                bufferedReader.close();
                                            } catch (Throwable th14) {
                                                try {
                                                    bufferedReader.close();
                                                    throw th14;
                                                } catch (Throwable th15) {
                                                    th14.addSuppressed(th15);
                                                    throw th14;
                                                }
                                            }
                                            try {
                                                bufferedInputStream2.close();
                                                throw th;
                                            } catch (Throwable th16) {
                                                th.addSuppressed(th16);
                                                throw th;
                                            }
                                        }
                                    }
                                }
                            }
                            bufferedInputStream2.close();
                        } catch (Throwable th17) {
                            try {
                                bufferedInputStream2.close();
                                throw th17;
                            } catch (Throwable th18) {
                                th17.addSuppressed(th18);
                                throw th17;
                            }
                        }
                    } catch (Throwable th19) {
                        sentryAndroidOptions2.getLogger().k(r5.DEBUG, th19, "Error loading envelope file: %s", file2.getAbsolutePath());
                    }
                }
            }
            r4 = h5Var2;
            break;
        }
        if (r4 == 0) {
            r14.getLogger().t(r5.DEBUG, "No matching native event found for tombstone.", new Object[0]);
            return h5Var2;
        }
        File file3 = (File) r4.b;
        ILogger logger = r14.getLogger();
        r5 r5Var = r5.DEBUG;
        logger.t(r5Var, "Found matching native event for tombstone, removing from outbox: %s", file3.getName());
        try {
            if (!file3.delete()) {
                sentryAndroidOptions2.getLogger().t(r5.WARNING, "Failed to delete native event file: %s", file3.getAbsolutePath());
                return h5Var2;
            }
            sentryAndroidOptions2.getLogger().t(r5Var, "Deleted native event file from outbox: %s", file3.getName());
            h5 h5Var4 = (h5) r4.a;
            ArrayList arrayListD = h5Var.d();
            io.sentry.protocol.f fVar = ((v4) h5Var).K;
            ArrayList arrayListE = h5Var.e();
            if (arrayListD != null && !arrayListD.isEmpty() && fVar != null && arrayListE != null) {
                io.sentry.protocol.o oVar = ((io.sentry.protocol.v) arrayListD.get(0)).C;
                if (oVar != null) {
                    oVar.x = io.sentry.android.core.internal.tombstone.a.TOMBSTONE_MERGED.getValue();
                }
                io.sentry.protocol.p pVar = h5Var4.N;
                if (pVar == null || (str = pVar.y) == null || str.isEmpty()) {
                    h5Var4.N = h5Var.N;
                }
                h5Var4.h(arrayListD);
                ((v4) h5Var4).K = fVar;
                h5Var4.P = new io.sentry.i2(arrayListE);
            }
            for (f5 f5Var2 : (Iterable) ((io.sentry.internal.debugmeta.c) r4.c).z) {
                try {
                    g5 g5Var = f5Var2.a;
                    String str2 = g5Var.z;
                    if (g5Var.B == q5.Attachment && str2 != null) {
                        byte[] bArrG = f5Var2.g();
                        g5 g5Var2 = f5Var2.a;
                        try {
                            l0Var.b.add(new io.sentry.a(str2, g5Var2.x, g5Var2.E, bArrG));
                        } catch (Throwable th20) {
                            th3 = th20;
                            r14.getLogger().t(r5.DEBUG, "Failed to process envelope item: %s", th3.getMessage());
                        }
                    }
                } catch (Throwable th21) {
                    th3 = th21;
                }
            }
            return h5Var4;
        } catch (Throwable th22) {
            sentryAndroidOptions2.getLogger().k(r5.ERROR, th22, "Error deleting native event file: %s", file3.getAbsolutePath());
        }
    }

    public /* synthetic */ m0(h5 h5Var, Object obj, Object obj2) {
        this.a = h5Var;
        this.b = obj;
        this.c = obj2;
    }
}
