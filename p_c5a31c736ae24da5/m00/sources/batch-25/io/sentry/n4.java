package io.sentry;

import android.graphics.Point;
import defpackage.pb1;
import io.sentry.ILogger;
import io.sentry.a0;
import io.sentry.k7;
import io.sentry.r5;
import io.sentry.transport.p;
import io.sentry.util.c;
import io.sentry.y;
import io.sentry.z;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n4 {
    public final /* synthetic */ int a;
    public final io.sentry.android.core.q b;

    public /* synthetic */ n4(io.sentry.android.core.q qVar, int i) {
        this.a = i;
        this.b = qVar;
    }

    public static boolean b(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.t(r5.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [pb1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [pb1] */
    public final pb1 a(g1 g1Var, r6 r6Var) {
        int i = this.a;
        io.sentry.android.core.q qVar = this.b;
        switch (i) {
            case 0:
                io.sentry.util.c.s(g1Var, "Scopes are required");
                io.sentry.util.c.s(r6Var, "SentryOptions is required");
                final String cacheDirPath = qVar.y.getCacheDirPath();
                if (cacheDirPath == null || !b(cacheDirPath, r6Var.getLogger())) {
                    r6Var.getLogger().t(r5.ERROR, "No cache dir path is defined in options.", new Object[0]);
                    return null;
                }
                final f0 f0Var = new f0(g1Var, r6Var.getSerializer(), r6Var.getLogger(), r6Var.getFlushTimeoutMillis(), r6Var.getMaxQueueSize());
                final ILogger logger = r6Var.getLogger();
                final File file = new File(cacheDirPath);
                return new zb1() { // from class: pb1
                    public void a() {
                        ILogger iLogger = (ILogger) logger;
                        a0 a0Var = (a0) f0Var;
                        File file2 = (File) file;
                        r5 r5Var = r5.DEBUG;
                        String str = cacheDirPath;
                        iLogger.t(r5Var, "Started processing cached files from %s", new Object[]{str});
                        k7 k7Var = a0Var.d;
                        ILogger iLogger2 = a0Var.b;
                        try {
                            iLogger2.t(r5Var, "Processing dir. %s", new Object[]{file2.getAbsolutePath()});
                            File[] fileArrListFiles = file2.listFiles(new y(0, a0Var));
                            if (fileArrListFiles == null) {
                                iLogger2.t(r5.ERROR, "Cache dir %s is null or is not a directory.", new Object[]{file2.getAbsolutePath()});
                            } else {
                                iLogger2.t(r5Var, "Processing %d items from cache dir %s", new Object[]{Integer.valueOf(fileArrListFiles.length), file2.getAbsolutePath()});
                                for (File file3 : fileArrListFiles) {
                                    if (file3.isFile()) {
                                        String absolutePath = file3.getAbsolutePath();
                                        if (!k7Var.contains(absolutePath)) {
                                            p pVarC = a0Var.a.c();
                                            if (pVarC != null && pVarC.i(io.sentry.p.All)) {
                                                iLogger2.t(r5.INFO, "DirectoryProcessor, rate limiting active.", new Object[0]);
                                                break;
                                            } else {
                                                iLogger2.t(r5.DEBUG, "Processing file: %s", new Object[]{absolutePath});
                                                a0Var.b(file3, c.f(new z(a0Var.c, a0Var.b, absolutePath, k7Var)));
                                                Thread.sleep(100L);
                                            }
                                        } else {
                                            iLogger2.t(r5.DEBUG, "File '%s' has already been processed so it will not be processed again.", new Object[]{absolutePath});
                                        }
                                    } else {
                                        iLogger2.t(r5.DEBUG, "File %s is not a File.", new Object[]{file3.getAbsolutePath()});
                                    }
                                }
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            iLogger2.k(r5.INFO, e, "Thread interrupted during processing '%s'", new Object[]{file2.getAbsolutePath()});
                        } catch (Throwable th) {
                            iLogger2.k(r5.ERROR, th, "Failed processing '%s'", new Object[]{file2.getAbsolutePath()});
                        }
                        iLogger.t(r5.DEBUG, "Finished processing cached files from %s", new Object[]{str});
                    }

                    /* JADX WARN: Code duplicated, block: B:28:0x004f */
                    public g06 j(int i2, md7 md7Var, int[] iArr) {
                        int i3;
                        int i4;
                        int i5;
                        int i6;
                        md7 md7Var2 = md7Var;
                        wb1 wb1Var = (wb1) logger;
                        int[] iArr2 = (int[]) f0Var;
                        Point point = (Point) file;
                        int i7 = iArr2[i2];
                        int i8 = point != null ? point.x : ((vd7) wb1Var).i;
                        int i9 = point != null ? point.y : ((vd7) wb1Var).j;
                        boolean z = ((vd7) wb1Var).l;
                        if (i8 == Integer.MAX_VALUE || i9 == Integer.MAX_VALUE) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            int i10 = Integer.MAX_VALUE;
                            for (int i11 = 0; i11 < md7Var2.a; i11++) {
                                ue2 ue2Var = md7Var2.d[i11];
                                int i12 = ue2Var.u;
                                int i13 = ue2Var.v;
                                if (i12 > 0 && i13 > 0) {
                                    if (!z) {
                                        i5 = i8;
                                        i6 = i9;
                                    } else if ((i12 > i13) != (i8 > i9)) {
                                        i6 = i8;
                                        i5 = i9;
                                    } else {
                                        i5 = i8;
                                        i6 = i9;
                                    }
                                    int i14 = i12 * i6;
                                    int i15 = i13 * i5;
                                    Point point2 = i14 >= i15 ? new Point(i5, sq7.g(i15, i12)) : new Point(sq7.g(i14, i13), i6);
                                    int i16 = ue2Var.u;
                                    int i17 = i16 * i13;
                                    if (i16 >= ((int) (point2.x * 0.98f)) && i13 >= ((int) (point2.y * 0.98f)) && i17 < i10) {
                                        i10 = i17;
                                    }
                                }
                            }
                            i3 = i10;
                        }
                        b33 b33VarJ = e33.j();
                        int i18 = 0;
                        while (i18 < md7Var2.a) {
                            ue2 ue2Var2 = md7Var2.d[i18];
                            int i19 = ue2Var2.u;
                            int i20 = (i19 == -1 || (i4 = ue2Var2.v) == -1) ? -1 : i19 * i4;
                            b33VarJ.c(new bc1(i2, md7Var2, i18, wb1Var, iArr[i18], cacheDirPath, i7, i3 == Integer.MAX_VALUE || (i20 != -1 && i20 <= i3)));
                            i18++;
                            md7Var2 = md7Var;
                        }
                        return b33VarJ.g();
                    }
                };
            default:
                io.sentry.util.c.s(g1Var, "Scopes are required");
                io.sentry.util.c.s(r6Var, "SentryOptions is required");
                final String outboxPath = qVar.y.getOutboxPath();
                if (outboxPath == null || !b(outboxPath, r6Var.getLogger())) {
                    r6Var.getLogger().t(r5.ERROR, "No outbox dir path is defined in options.", new Object[0]);
                    return null;
                }
                final o3 o3Var = new o3(g1Var, r6Var.getEnvelopeReader(), r6Var.getSerializer(), r6Var.getLogger(), r6Var.getFlushTimeoutMillis(), r6Var.getMaxQueueSize());
                final ILogger logger2 = r6Var.getLogger();
                final File file2 = new File(outboxPath);
                return new zb1() { // from class: pb1
                    public void a() {
                        ILogger iLogger = (ILogger) logger2;
                        a0 a0Var = (a0) o3Var;
                        File file3 = (File) file2;
                        r5 r5Var = r5.DEBUG;
                        String str = outboxPath;
                        iLogger.t(r5Var, "Started processing cached files from %s", new Object[]{str});
                        k7 k7Var = a0Var.d;
                        ILogger iLogger2 = a0Var.b;
                        try {
                            iLogger2.t(r5Var, "Processing dir. %s", new Object[]{file3.getAbsolutePath()});
                            File[] fileArrListFiles = file3.listFiles(new y(0, a0Var));
                            if (fileArrListFiles == null) {
                                iLogger2.t(r5.ERROR, "Cache dir %s is null or is not a directory.", new Object[]{file3.getAbsolutePath()});
                            } else {
                                iLogger2.t(r5Var, "Processing %d items from cache dir %s", new Object[]{Integer.valueOf(fileArrListFiles.length), file3.getAbsolutePath()});
                                for (File file4 : fileArrListFiles) {
                                    if (file4.isFile()) {
                                        String absolutePath = file4.getAbsolutePath();
                                        if (!k7Var.contains(absolutePath)) {
                                            p pVarC = a0Var.a.c();
                                            if (pVarC != null && pVarC.i(io.sentry.p.All)) {
                                                iLogger2.t(r5.INFO, "DirectoryProcessor, rate limiting active.", new Object[0]);
                                                break;
                                            } else {
                                                iLogger2.t(r5.DEBUG, "Processing file: %s", new Object[]{absolutePath});
                                                a0Var.b(file4, c.f(new z(a0Var.c, a0Var.b, absolutePath, k7Var)));
                                                Thread.sleep(100L);
                                            }
                                        } else {
                                            iLogger2.t(r5.DEBUG, "File '%s' has already been processed so it will not be processed again.", new Object[]{absolutePath});
                                        }
                                    } else {
                                        iLogger2.t(r5.DEBUG, "File %s is not a File.", new Object[]{file4.getAbsolutePath()});
                                    }
                                }
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            iLogger2.k(r5.INFO, e, "Thread interrupted during processing '%s'", new Object[]{file3.getAbsolutePath()});
                        } catch (Throwable th) {
                            iLogger2.k(r5.ERROR, th, "Failed processing '%s'", new Object[]{file3.getAbsolutePath()});
                        }
                        iLogger.t(r5.DEBUG, "Finished processing cached files from %s", new Object[]{str});
                    }

                    /* JADX WARN: Code duplicated, block: B:28:0x004f */
                    public g06 j(int i2, md7 md7Var, int[] iArr) {
                        int i3;
                        int i4;
                        int i5;
                        int i6;
                        md7 md7Var2 = md7Var;
                        wb1 wb1Var = (wb1) logger2;
                        int[] iArr2 = (int[]) o3Var;
                        Point point = (Point) file2;
                        int i7 = iArr2[i2];
                        int i8 = point != null ? point.x : ((vd7) wb1Var).i;
                        int i9 = point != null ? point.y : ((vd7) wb1Var).j;
                        boolean z = ((vd7) wb1Var).l;
                        if (i8 == Integer.MAX_VALUE || i9 == Integer.MAX_VALUE) {
                            i3 = Integer.MAX_VALUE;
                        } else {
                            int i10 = Integer.MAX_VALUE;
                            for (int i11 = 0; i11 < md7Var2.a; i11++) {
                                ue2 ue2Var = md7Var2.d[i11];
                                int i12 = ue2Var.u;
                                int i13 = ue2Var.v;
                                if (i12 > 0 && i13 > 0) {
                                    if (!z) {
                                        i5 = i8;
                                        i6 = i9;
                                    } else if ((i12 > i13) != (i8 > i9)) {
                                        i6 = i8;
                                        i5 = i9;
                                    } else {
                                        i5 = i8;
                                        i6 = i9;
                                    }
                                    int i14 = i12 * i6;
                                    int i15 = i13 * i5;
                                    Point point2 = i14 >= i15 ? new Point(i5, sq7.g(i15, i12)) : new Point(sq7.g(i14, i13), i6);
                                    int i16 = ue2Var.u;
                                    int i17 = i16 * i13;
                                    if (i16 >= ((int) (point2.x * 0.98f)) && i13 >= ((int) (point2.y * 0.98f)) && i17 < i10) {
                                        i10 = i17;
                                    }
                                }
                            }
                            i3 = i10;
                        }
                        b33 b33VarJ = e33.j();
                        int i18 = 0;
                        while (i18 < md7Var2.a) {
                            ue2 ue2Var2 = md7Var2.d[i18];
                            int i19 = ue2Var2.u;
                            int i20 = (i19 == -1 || (i4 = ue2Var2.v) == -1) ? -1 : i19 * i4;
                            b33VarJ.c(new bc1(i2, md7Var2, i18, wb1Var, iArr[i18], outboxPath, i7, i3 == Integer.MAX_VALUE || (i20 != -1 && i20 <= i3)));
                            i18++;
                            md7Var2 = md7Var;
                        }
                        return b33VarJ.g();
                    }
                };
        }
    }
}
