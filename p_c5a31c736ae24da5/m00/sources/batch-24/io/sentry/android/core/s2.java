package io.sentry.android.core;

import io.sentry.h3;
import io.sentry.j3;
import io.sentry.y4;
import io.sentry.z5;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s2 implements io.sentry.android.core.internal.util.r, io.sentry.b1 {
    public static final z5 h = new z5(0L, 0L);
    public final boolean a;
    public final io.sentry.android.core.internal.util.s c;
    public volatile String d;
    public final io.sentry.util.a b = new io.sentry.util.a();
    public final TreeSet e = new TreeSet(new q2(0));
    public final ConcurrentSkipListSet f = new ConcurrentSkipListSet();
    public long g = 16666666L;

    public s2(SentryAndroidOptions sentryAndroidOptions, io.sentry.android.core.internal.util.s sVar) {
        boolean z = false;
        this.c = sVar;
        if (sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking()) {
            z = true;
        }
        this.a = z;
    }

    public static long g(y4 y4Var) {
        if (y4Var instanceof z5) {
            return y4Var.b(h);
        }
        return System.nanoTime() - ((System.currentTimeMillis() * 1000000) - y4Var.d());
    }

    @Override // io.sentry.android.core.internal.util.r
    public final void b(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
        ConcurrentSkipListSet concurrentSkipListSet = this.f;
        if (concurrentSkipListSet.size() > 3600) {
            return;
        }
        long j5 = (long) (1.0E9d / ((double) f));
        this.g = j5;
        if (z || z2) {
            concurrentSkipListSet.add(new r2(j, j2, j3, j4, z, z2, j5));
        }
    }

    public final void d() {
        io.sentry.util.a aVar = this.b;
        aVar.e();
        try {
            if (this.d != null) {
                this.c.d(this.d);
                this.d = null;
            }
            this.f.clear();
            this.e.clear();
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void e(io.sentry.o1 o1Var) throws Throwable {
        Throwable th;
        io.sentry.util.a aVar;
        y4 y4VarT;
        TreeSet treeSet;
        ConcurrentSkipListSet concurrentSkipListSet;
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        Iterator it;
        ConcurrentSkipListSet concurrentSkipListSet2;
        TreeSet treeSet2 = this.e;
        if (!this.a || (o1Var instanceof h3) || (o1Var instanceof j3)) {
            return;
        }
        io.sentry.util.a aVar2 = this.b;
        aVar2.e();
        try {
            if (!treeSet2.contains(o1Var)) {
                aVar2.close();
                return;
            }
            aVar2.close();
            aVar2.e();
            try {
                boolean zRemove = treeSet2.remove(o1Var);
                ConcurrentSkipListSet concurrentSkipListSet3 = this.f;
                if (zRemove && (y4VarT = o1Var.t()) != null) {
                    long jG = g(o1Var.v());
                    long jG2 = g(y4VarT);
                    long j4 = jG2 - jG;
                    if (j4 <= 0) {
                        aVar2.close();
                        treeSet = treeSet2;
                        aVar = aVar2;
                        concurrentSkipListSet = concurrentSkipListSet3;
                    } else {
                        long j5 = this.g;
                        int i3 = 1;
                        try {
                            if (concurrentSkipListSet3.isEmpty()) {
                                treeSet = treeSet2;
                                aVar = aVar2;
                                concurrentSkipListSet = concurrentSkipListSet3;
                                i = 0;
                                i2 = 0;
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            } else {
                                Iterator it2 = concurrentSkipListSet3.tailSet(new r2(jG)).iterator();
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                                i = 0;
                                i2 = 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        treeSet = treeSet2;
                                        aVar = aVar2;
                                        break;
                                    }
                                    r2 r2Var = (r2) it2.next();
                                    treeSet = treeSet2;
                                    aVar = aVar2;
                                    long j6 = r2Var.x;
                                    long j7 = r2Var.A;
                                    long j8 = r2Var.D;
                                    long j9 = r2Var.y;
                                    if (j6 > jG2) {
                                        break;
                                    }
                                    if (j6 >= jG && j9 <= jG2) {
                                        long j10 = r2Var.z;
                                        boolean z = r2Var.B;
                                        j += j10;
                                        if (r2Var.C) {
                                            j3 += j7;
                                            i2++;
                                        } else if (z) {
                                            j2 += j7;
                                            i++;
                                        }
                                        it = it2;
                                        concurrentSkipListSet2 = concurrentSkipListSet3;
                                    } else if ((jG <= j6 || jG >= j9) && (jG2 <= j6 || jG2 >= j9)) {
                                        it = it2;
                                        concurrentSkipListSet2 = concurrentSkipListSet3;
                                    } else {
                                        it = it2;
                                        concurrentSkipListSet2 = concurrentSkipListSet3;
                                        long jMin = Math.min(j7 - Math.max(0L, Math.max(0L, jG - j6) - j8), j4);
                                        long jMin2 = Math.min(jG2, j9) - Math.max(jG, r2Var.x);
                                        boolean z2 = jMin2 > j8;
                                        j += jMin2;
                                        if (jMin2 > 700000000) {
                                            j3 += jMin;
                                            i2++;
                                        } else if (z2) {
                                            j2 += jMin;
                                            i++;
                                        }
                                    }
                                    treeSet2 = treeSet;
                                    aVar2 = aVar;
                                    concurrentSkipListSet3 = concurrentSkipListSet2;
                                    it2 = it;
                                    j5 = j8;
                                }
                                concurrentSkipListSet = concurrentSkipListSet3;
                            }
                            int iCeil = i + i2;
                            long jB = this.c.b();
                            if (jB != -1) {
                                long jMax = Math.max(0L, jG2 - jB);
                                if (jMax > j5) {
                                    boolean z3 = jMax > 700000000;
                                    long jMax2 = Math.max(0L, jMax - j5);
                                    j += jMax;
                                    if (z3) {
                                        j3 += jMax2;
                                        i2++;
                                    } else {
                                        j2 += jMax2;
                                        i++;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                long j11 = j4 - j;
                                iCeil = iCeil + i3 + (j11 > 0 ? (int) Math.ceil(j11 / j5) : 0);
                            }
                            double d = (j2 + j3) / 1.0E9d;
                            o1Var.j(Integer.valueOf(iCeil), "frames.total");
                            o1Var.j(Integer.valueOf(i), "frames.slow");
                            o1Var.j(Integer.valueOf(i2), "frames.frozen");
                            o1Var.j(Double.valueOf(d), "frames.delay");
                            if (o1Var instanceof io.sentry.q1) {
                                o1Var.h(Integer.valueOf(iCeil), "frames_total");
                                o1Var.h(Integer.valueOf(i), "frames_slow");
                                o1Var.h(Integer.valueOf(i2), "frames_frozen");
                                o1Var.h(Double.valueOf(d), "frames_delay");
                            }
                            aVar.close();
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            try {
                                aVar.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    }
                } else {
                    aVar2.close();
                    treeSet = treeSet2;
                    aVar = aVar2;
                    concurrentSkipListSet = concurrentSkipListSet3;
                }
                aVar.e();
                try {
                    if (treeSet.isEmpty()) {
                        d();
                    } else {
                        concurrentSkipListSet.headSet(new r2(g(((io.sentry.o1) treeSet.first()).v()))).clear();
                    }
                    aVar.close();
                } catch (Throwable th5) {
                    try {
                        aVar.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                aVar = aVar2;
            }
        } catch (Throwable th8) {
            try {
                aVar2.close();
                throw th8;
            } catch (Throwable th9) {
                th8.addSuppressed(th9);
                throw th8;
            }
        }
    }

    public final void f(io.sentry.o1 o1Var) {
        if (!this.a || (o1Var instanceof h3) || (o1Var instanceof j3)) {
            return;
        }
        io.sentry.util.a aVar = this.b;
        aVar.e();
        try {
            this.e.add(o1Var);
            if (this.d == null) {
                this.d = this.c.c(this);
            }
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
