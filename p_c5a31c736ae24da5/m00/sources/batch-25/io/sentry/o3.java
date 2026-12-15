package io.sentry;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o3 extends a0 {
    public static final Charset i = Charset.forName("UTF-8");
    public final g1 e;
    public final x0 f;
    public final m1 g;
    public final ILogger h;

    public o3(g1 g1Var, x0 x0Var, m1 m1Var, ILogger iLogger, long j, int i2) {
        super(g1Var, iLogger, j, i2);
        io.sentry.util.c.s(g1Var, "Scopes are required.");
        this.e = g1Var;
        io.sentry.util.c.s(x0Var, "Envelope reader is required.");
        this.f = x0Var;
        io.sentry.util.c.s(m1Var, "Serializer is required.");
        this.g = m1Var;
        io.sentry.util.c.s(iLogger, "Logger is required.");
        this.h = iLogger;
    }

    public static /* synthetic */ void c(o3 o3Var, File file, io.sentry.hints.h hVar) {
        ILogger iLogger = o3Var.h;
        if (hVar.a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            iLogger.t(r5.ERROR, "Failed to delete: %s", new Object[]{file.getAbsolutePath()});
        } catch (RuntimeException e) {
            iLogger.k(r5.ERROR, e, "Failed to delete: %s", new Object[]{file.getAbsolutePath()});
        }
    }

    public final boolean a(String str) {
        return (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    public final void b(File file, l0 l0Var) {
        boolean zA = a(file.getName());
        ILogger iLogger = this.h;
        try {
            if (!zA) {
                iLogger.t(r5.DEBUG, "File '%s' should be ignored.", new Object[]{file.getAbsolutePath()});
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    io.sentry.internal.debugmeta.c cVarA = this.f.a(bufferedInputStream);
                    if (cVarA == null) {
                        iLogger.t(r5.ERROR, "Stream from path %s resulted in a null envelope.", new Object[]{file.getAbsolutePath()});
                    } else {
                        e(cVarA, l0Var);
                        iLogger.t(r5.DEBUG, "File '%s' is done.", new Object[]{file.getAbsolutePath()});
                    }
                    bufferedInputStream.close();
                    Object objB = l0Var.b("sentry:typeCheckHint");
                    if (!io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint")) || objB == null) {
                        io.sentry.util.c.o(io.sentry.hints.h.class, objB, iLogger);
                    } else {
                        c(this, file, (io.sentry.hints.h) objB);
                    }
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                iLogger.m(r5.ERROR, "Error processing envelope.", e);
                Object objB2 = l0Var.b("sentry:typeCheckHint");
                if (!io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint")) || objB2 == null) {
                    io.sentry.util.c.o(io.sentry.hints.h.class, objB2, iLogger);
                } else {
                    c(this, file, (io.sentry.hints.h) objB2);
                }
            }
        } catch (Throwable th3) {
            Object objB3 = l0Var.b("sentry:typeCheckHint");
            if (!io.sentry.hints.h.class.isInstance(l0Var.b("sentry:typeCheckHint")) || objB3 == null) {
                io.sentry.util.c.o(io.sentry.hints.h.class, objB3, iLogger);
            } else {
                c(this, file, (io.sentry.hints.h) objB3);
            }
            throw th3;
        }
    }

    public final x3 d(l7 l7Var) {
        String str;
        ILogger iLogger = this.h;
        if (l7Var != null && (str = l7Var.D) != null) {
            try {
                Double dValueOf = Double.valueOf(Double.parseDouble(str));
                if (io.sentry.util.c.n(dValueOf, false)) {
                    String str2 = l7Var.E;
                    if (str2 != null) {
                        Double dValueOf2 = Double.valueOf(Double.parseDouble(str2));
                        if (io.sentry.util.c.n(dValueOf2, false)) {
                            return new x3(Boolean.TRUE, dValueOf, dValueOf2);
                        }
                    }
                    return io.sentry.util.c.b(new x3(Boolean.TRUE, dValueOf));
                }
                iLogger.t(r5.ERROR, "Invalid sample rate parsed from TraceContext: %s", new Object[]{str});
            } catch (Exception unused) {
                iLogger.t(r5.ERROR, "Unable to parse sample rate from TraceContext: %s", new Object[]{str});
            }
        }
        return new x3(Boolean.TRUE, (Double) null);
    }

    public final void e(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        int size;
        Iterator it;
        int i2;
        Throwable th;
        Object objB;
        Throwable th2;
        r5 r5Var = r5.DEBUG;
        Iterable iterable = (Iterable) cVar.z;
        a5 a5Var = (a5) cVar.y;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it2 = iterable.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                it2.next();
                i3++;
            }
            size = i3;
        }
        Object[] objArr = {Integer.valueOf(size)};
        ILogger iLogger = this.h;
        iLogger.t(r5Var, "Processing Envelope with %d item(s)", objArr);
        Iterator it3 = iterable.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            f5 f5Var = (f5) it3.next();
            int i5 = i4 + 1;
            g5 g5Var = f5Var.a;
            g5 g5Var2 = f5Var.a;
            if (g5Var == null) {
                iLogger.t(r5.ERROR, "Item %d has no header", new Object[]{Integer.valueOf(i5)});
                it = it3;
                i2 = i5;
            } else {
                boolean zEquals = q5.Event.equals(g5Var.B);
                m1 m1Var = this.g;
                it = it3;
                Charset charset = i;
                i2 = i5;
                g1 g1Var = this.e;
                if (zEquals) {
                    try {
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f5Var.g()), charset));
                            try {
                                h5 h5Var = (h5) m1Var.b(bufferedReader, h5.class);
                                if (h5Var == null) {
                                    iLogger.t(r5.ERROR, "Item %d of type %s returned null by the parser.", new Object[]{Integer.valueOf(i2), g5Var2.B});
                                } else {
                                    io.sentry.protocol.u uVar = h5Var.z;
                                    if (uVar != null) {
                                        String str = uVar.x;
                                        if (str.startsWith("sentry.javascript") || str.startsWith("sentry.dart") || str.startsWith("sentry.dotnet")) {
                                            l0Var.d(Boolean.TRUE, "sentry:isFromHybridSdk");
                                        }
                                    }
                                    io.sentry.protocol.w wVar = a5Var.x;
                                    if (wVar == null || wVar.equals(h5Var.x)) {
                                        g1Var.y(h5Var, l0Var);
                                        iLogger.t(r5.DEBUG, "Item %d is being captured.", new Object[]{Integer.valueOf(i2)});
                                        if (!f(l0Var)) {
                                            iLogger.t(r5.WARNING, "Timed out waiting for event id submission: %s", new Object[]{h5Var.x});
                                            bufferedReader.close();
                                            return;
                                        }
                                    } else {
                                        iLogger.t(r5.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", new Object[]{Integer.valueOf(i2), a5Var.x, h5Var.x});
                                        bufferedReader.close();
                                    }
                                }
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                try {
                                    bufferedReader.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            iLogger.m(r5.ERROR, "Item failed to process.", th);
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                    objB = l0Var.b("sentry:typeCheckHint");
                    if (!(objB instanceof io.sentry.hints.k) && !((io.sentry.hints.k) objB).e()) {
                        iLogger.t(r5.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", new Object[]{Integer.valueOf(i2)});
                        return;
                    }
                    Object objB2 = l0Var.b("sentry:typeCheckHint");
                    if (!io.sentry.android.core.a1.class.isInstance(l0Var.b("sentry:typeCheckHint")) && objB2 != null) {
                        io.sentry.android.core.a1 a1Var = (io.sentry.android.core.a1) objB2;
                        a1Var.z = new CountDownLatch(1);
                        a1Var.x = false;
                        a1Var.y = false;
                    }
                    it3 = it;
                    i4 = i2;
                } else {
                    q5 q5Var = q5.Transaction;
                    q5 q5Var2 = g5Var.B;
                    q5 q5Var3 = g5Var.B;
                    if (q5Var.equals(q5Var2)) {
                        try {
                            try {
                                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f5Var.g()), charset));
                                try {
                                    io.sentry.protocol.f0 f0Var = (io.sentry.protocol.f0) m1Var.b(bufferedReader2, io.sentry.protocol.f0.class);
                                    if (f0Var == null) {
                                        iLogger.t(r5.ERROR, "Item %d of type %s returned null by the parser.", new Object[]{Integer.valueOf(i2), g5Var2.B});
                                    } else {
                                        io.sentry.protocol.w wVar2 = a5Var.x;
                                        if (wVar2 == null || wVar2.equals(f0Var.x)) {
                                            l7 l7Var = a5Var.z;
                                            if (f0Var.y.j() != null) {
                                                f0Var.y.j().a(d(l7Var));
                                            }
                                            g1Var.v(f0Var, l7Var, l0Var, null);
                                            iLogger.t(r5.DEBUG, "Item %d is being captured.", new Object[]{Integer.valueOf(i2)});
                                            if (!f(l0Var)) {
                                                iLogger.t(r5.WARNING, "Timed out waiting for event id submission: %s", new Object[]{f0Var.x});
                                                bufferedReader2.close();
                                                return;
                                            }
                                        } else {
                                            iLogger.t(r5.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", new Object[]{Integer.valueOf(i2), a5Var.x, f0Var.x});
                                            bufferedReader2.close();
                                        }
                                    }
                                    bufferedReader2.close();
                                } catch (Throwable th7) {
                                    try {
                                        bufferedReader2.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th9) {
                                th2 = th9;
                                iLogger.m(r5.ERROR, "Item failed to process.", th2);
                            }
                        } catch (Throwable th10) {
                            th2 = th10;
                        }
                    } else {
                        g1Var.g(new io.sentry.internal.debugmeta.c(a5Var.x, a5Var.y, f5Var), l0Var);
                        iLogger.t(r5.DEBUG, "%s item %d is being captured.", new Object[]{q5Var3.getItemType(), Integer.valueOf(i2)});
                        if (!f(l0Var)) {
                            iLogger.t(r5.WARNING, "Timed out waiting for item type submission: %s", new Object[]{q5Var3.getItemType()});
                            return;
                        }
                    }
                    objB = l0Var.b("sentry:typeCheckHint");
                    if (!(objB instanceof io.sentry.hints.k)) {
                    }
                    Object objB3 = l0Var.b("sentry:typeCheckHint");
                    if (!io.sentry.android.core.a1.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
                    }
                    it3 = it;
                    i4 = i2;
                }
            }
            it3 = it;
            i4 = i2;
        }
    }

    public final boolean f(l0 l0Var) {
        Object objB = l0Var.b("sentry:typeCheckHint");
        if (objB instanceof io.sentry.hints.f) {
            return ((io.sentry.hints.f) objB).d();
        }
        io.sentry.util.c.o(io.sentry.hints.f.class, objB, this.h);
        return true;
    }
}
