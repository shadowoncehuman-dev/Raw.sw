package io.sentry.cache;

import io.sentry.ILogger;
import io.sentry.a5;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.q2;
import io.sentry.android.core.v2;
import io.sentry.c7;
import io.sentry.d7;
import io.sentry.f5;
import io.sentry.g5;
import io.sentry.hints.i;
import io.sentry.hints.j;
import io.sentry.l0;
import io.sentry.m1;
import io.sentry.p7;
import io.sentry.q5;
import io.sentry.r5;
import io.sentry.x4;
import io.sentry.z6;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c implements d {
    public static final Charset F = Charset.forName("UTF-8");
    public final int A;
    public final CountDownLatch B;
    public final WeakHashMap C;
    public final io.sentry.util.a D;
    public final io.sentry.util.a E;
    public final SentryAndroidOptions x;
    public final io.sentry.util.g y = new io.sentry.util.g(new z6(13, this));
    public final io.sentry.d z;

    public c(SentryAndroidOptions sentryAndroidOptions, String str, int i) {
        this.x = sentryAndroidOptions;
        io.sentry.d dVar = new io.sentry.d();
        dVar.x = new File(str);
        this.z = dVar;
        this.A = i;
        this.C = new WeakHashMap();
        this.D = new io.sentry.util.a();
        this.E = new io.sentry.util.a();
        this.B = new CountDownLatch(1);
    }

    public final File[] a() {
        io.sentry.d dVar = this.z;
        File file = (File) dVar.x;
        if (file.isDirectory() && file.canWrite() && file.canRead()) {
            File[] fileArrListFiles = ((File) dVar.x).listFiles(new b());
            if (fileArrListFiles != null) {
                return fileArrListFiles;
            }
        } else {
            this.x.getLogger().t(r5.ERROR, "The directory for caching files is inaccessible.: %s", file.getAbsolutePath());
        }
        return new File[0];
    }

    public final File b(io.sentry.internal.debugmeta.c cVar) {
        String str;
        WeakHashMap weakHashMap = this.C;
        io.sentry.util.a aVar = this.D;
        aVar.e();
        try {
            if (weakHashMap.containsKey(cVar)) {
                str = (String) weakHashMap.get(cVar);
            } else {
                String strConcat = io.sentry.config.a.n().concat(".envelope");
                weakHashMap.put(cVar, strConcat);
                str = strConcat;
            }
            File file = new File((File) this.z.x, str);
            aVar.close();
            return file;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void c(File file, File file2) {
        io.sentry.util.a aVar = this.E;
        aVar.e();
        try {
            if (!file.exists()) {
                aVar.close();
                return;
            }
            boolean zExists = file2.exists();
            SentryAndroidOptions sentryAndroidOptions = this.x;
            if (zExists) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Previous session file already exists, deleting it.", new Object[0]);
                if (!file2.delete()) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Unable to delete previous session file: %s", file2);
                }
            }
            sentryAndroidOptions.getLogger().t(r5.INFO, "Moving current session to previous session.", new Object[0]);
            try {
                if (!file.renameTo(file2)) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "Unable to move current session to previous session.", new Object[0]);
                }
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error moving current session to previous session.", th);
            }
            aVar.close();
        } catch (Throwable th2) {
            try {
                aVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final io.sentry.internal.debugmeta.c d(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                io.sentry.internal.debugmeta.c cVarC = ((m1) this.y.a()).c(bufferedInputStream);
                bufferedInputStream.close();
                return cVarC;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            this.x.getLogger().m(r5.ERROR, "Failed to deserialize the envelope.", e);
            return null;
        }
    }

    public final d7 f(f5 f5Var) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f5Var.g()), F));
            try {
                d7 d7Var = (d7) ((m1) this.y.a()).b(bufferedReader, d7.class);
                bufferedReader.close();
                return d7Var;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.x.getLogger().m(r5.ERROR, "Failed to deserialize the session.", th3);
            return null;
        }
    }

    public final d7 g(io.sentry.internal.debugmeta.c cVar) {
        Iterable iterable = (Iterable) cVar.z;
        boolean zHasNext = iterable.iterator().hasNext();
        SentryAndroidOptions sentryAndroidOptions = this.x;
        if (!zHasNext) {
            sentryAndroidOptions.getLogger().t(r5.INFO, "Current envelope is empty.", new Object[0]);
            return null;
        }
        f5 f5Var = (f5) iterable.iterator().next();
        q5 q5Var = q5.Session;
        g5 g5Var = f5Var.a;
        if (!q5Var.equals(g5Var.B)) {
            sentryAndroidOptions.getLogger().t(r5.INFO, "Current envelope has a different envelope type %s", g5Var.B);
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(f5Var.g()), F));
            try {
                d7 d7Var = (d7) ((m1) this.y.a()).b(bufferedReader, d7.class);
                if (d7Var != null) {
                    bufferedReader.close();
                    return d7Var;
                }
                sentryAndroidOptions.getLogger().t(r5.ERROR, "Item of type %s returned null by the parser.", g5Var.B);
                bufferedReader.close();
                return null;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().m(r5.ERROR, "Item failed to process.", th3);
            return null;
        }
        sentryAndroidOptions.getLogger().m(r5.ERROR, "Item failed to process.", th3);
        return null;
    }

    public final boolean h() {
        SentryAndroidOptions sentryAndroidOptions = this.x;
        try {
            return this.B.await(sentryAndroidOptions.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    public final void i(File file, d7 d7Var) {
        String str = d7Var.B;
        SentryAndroidOptions sentryAndroidOptions = this.x;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, F));
                try {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Overwriting session to offline storage: %s", str);
                    ((m1) this.y.a()).a(d7Var, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            sentryAndroidOptions.getLogger().k(r5.ERROR, th5, "Error writing Session to offline storage: %s", str);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        SentryAndroidOptions sentryAndroidOptions = this.x;
        File[] fileArrA = a();
        ArrayList arrayList = new ArrayList(fileArrA.length);
        for (File file : fileArrA) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(((m1) this.y.a()).c(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e) {
                sentryAndroidOptions.getLogger().m(r5.ERROR, "Error while reading cached envelope from file " + file.getAbsolutePath(), e);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0065 */
    /* JADX WARN: Code duplicated, block: B:204:0x0412 */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r5v26, types: [io.sentry.x4] */
    @Override // io.sentry.cache.d
    public boolean q(io.sentry.internal.debugmeta.c cVar, l0 l0Var) {
        ?? r15;
        Throwable th;
        ?? r16;
        Throwable th2;
        Throwable th3;
        boolean z;
        Date date;
        boolean z2;
        boolean z3;
        ?? r13;
        String str;
        boolean z4;
        ?? r0;
        File[] fileArr;
        int i;
        io.sentry.util.g gVar;
        d7 d7VarF;
        Boolean bool;
        String str2;
        int i2;
        f5 f5VarE;
        d7 d7VarF2;
        IOException e;
        io.sentry.util.c.s(cVar, "Envelope is required.");
        io.sentry.d dVar = this.z;
        File file = (File) dVar.x;
        io.sentry.util.c.e(file);
        String absolutePath = file.getAbsolutePath();
        File[] fileArrA = a();
        int length = fileArrA.length;
        io.sentry.util.g gVar2 = this.y;
        SentryAndroidOptions sentryAndroidOptions = this.x;
        int i3 = this.A;
        if (length >= i3) {
            String str3 = "Cache folder if full (respecting maxSize). Rotating files";
            sentryAndroidOptions.getLogger().t(r5.WARNING, "Cache folder if full (respecting maxSize). Rotating files", new Object[0]);
            int i4 = (length - i3) + 1;
            if (fileArrA.length > 1) {
                Arrays.sort(fileArrA, new q2(2));
            }
            File[] fileArr2 = (File[]) Arrays.copyOfRange(fileArrA, i4, length);
            int i5 = 0;
            r16 = str3;
            while (i5 < i4) {
                File file2 = fileArrA[i5];
                io.sentry.internal.debugmeta.c cVarD = d(file2);
                String str4 = "File can't be deleted: %s";
                if (cVarD == null) {
                    fileArr = fileArrA;
                    i = i4;
                    gVar = gVar2;
                    sentryAndroidOptions = sentryAndroidOptions;
                    break;
                }
                Iterable iterable = (Iterable) cVarD.z;
                if (iterable.iterator().hasNext()) {
                    fileArr = fileArrA;
                    sentryAndroidOptions.getClientReportRecorder().o(io.sentry.clientreport.d.CACHE_OVERFLOW, cVarD);
                    Iterator it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            d7VarF = null;
                            break;
                        }
                        f5 f5Var = (f5) it.next();
                        if (f5Var == null ? false : f5Var.a.B.equals(q5.Session)) {
                            d7VarF = f(f5Var);
                            break;
                        }
                    }
                    if (d7VarF != null) {
                        String str5 = d7VarF.B;
                        if (d7VarF.D.equals(c7.Ok) && str5 != null && (bool = d7VarF.C) != null && bool.booleanValue()) {
                            int length2 = fileArr2.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length2) {
                                    i = i4;
                                    File file3 = fileArr2[i6];
                                    gVar = gVar2;
                                    io.sentry.internal.debugmeta.c cVarD2 = d(file3);
                                    if (cVarD2 != null) {
                                        Iterable iterable2 = (Iterable) cVarD2.z;
                                        if (iterable2.iterator().hasNext()) {
                                            Iterator it2 = iterable2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    str2 = str5;
                                                    length2 = length2;
                                                    sentryAndroidOptions = sentryAndroidOptions;
                                                    i2 = i6;
                                                    f5VarE = null;
                                                    break;
                                                }
                                                Iterator it3 = it2;
                                                f5 f5Var2 = (f5) it2.next();
                                                if ((f5Var2 == null ? false : f5Var2.a.B.equals(q5.Session)) && (d7VarF2 = f(f5Var2)) != null) {
                                                    String str6 = d7VarF2.B;
                                                    i2 = i6;
                                                    if (d7VarF2.D.equals(c7.Ok) && str6 != null) {
                                                        Boolean bool2 = d7VarF2.C;
                                                        if (bool2 != null && bool2.booleanValue()) {
                                                            sentryAndroidOptions.getLogger().t(r5.ERROR, "Session %s has 2 times the init flag.", str5);
                                                            break;
                                                        }
                                                        if (str5 != null && str5.equals(str6)) {
                                                            d7VarF2.C = Boolean.TRUE;
                                                            try {
                                                                f5VarE = f5.e((m1) gVar.a(), d7VarF2);
                                                                try {
                                                                    it3.remove();
                                                                    str2 = str5;
                                                                    break;
                                                                } catch (IOException e2) {
                                                                    e = e2;
                                                                    str2 = str5;
                                                                    sentryAndroidOptions.getLogger().k(r5.ERROR, e, "Failed to create new envelope item for the session %s", str2);
                                                                    f5VarE = f5VarE;
                                                                    break;
                                                                }
                                                            } catch (IOException e3) {
                                                                e = e3;
                                                                f5VarE = null;
                                                            }
                                                        }
                                                    }
                                                    i6 = i2;
                                                    str5 = str5;
                                                }
                                            }
                                            if (f5VarE != null) {
                                                ArrayList arrayList = new ArrayList();
                                                Iterator it4 = iterable2.iterator();
                                                while (it4.hasNext()) {
                                                    arrayList.add((f5) it4.next());
                                                }
                                                arrayList.add(f5VarE);
                                                io.sentry.internal.debugmeta.c cVar2 = new io.sentry.internal.debugmeta.c((a5) cVarD2.y, arrayList);
                                                long jLastModified = file3.lastModified();
                                                if (!file3.delete()) {
                                                    sentryAndroidOptions.getLogger().t(r5.WARNING, "File can't be deleted: %s", file3.getAbsolutePath());
                                                }
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                                    try {
                                                        ((m1) gVar.a()).e(cVar2, fileOutputStream);
                                                        file3.setLastModified(jLastModified);
                                                        fileOutputStream.close();
                                                        break;
                                                    } catch (Throwable th4) {
                                                        try {
                                                            fileOutputStream.close();
                                                        } catch (Throwable th5) {
                                                            th4.addSuppressed(th5);
                                                        }
                                                        throw th4;
                                                    }
                                                } catch (Throwable th6) {
                                                    sentryAndroidOptions.getLogger().m(r5.ERROR, "Failed to serialize the new envelope to the disk.", th6);
                                                    break;
                                                }
                                            }
                                        } else {
                                            str2 = str5;
                                            length2 = length2;
                                            sentryAndroidOptions = sentryAndroidOptions;
                                            i2 = i6;
                                        }
                                    } else {
                                        str2 = str5;
                                        length2 = length2;
                                        sentryAndroidOptions = sentryAndroidOptions;
                                        i2 = i6;
                                    }
                                    i6 = i2 + 1;
                                    i4 = i;
                                    gVar2 = gVar;
                                    length2 = length2;
                                    sentryAndroidOptions = sentryAndroidOptions;
                                    str5 = str2;
                                }
                            }
                        }
                    }
                } else {
                    fileArr = fileArrA;
                }
                i = i4;
                gVar = gVar2;
                sentryAndroidOptions = sentryAndroidOptions;
                break;
                if (!file2.delete()) {
                    sentryAndroidOptions.getLogger().t(r5.WARNING, "File can't be deleted: %s", file2.getAbsolutePath());
                }
                i5++;
                fileArrA = fileArr;
                i4 = i;
                gVar2 = gVar;
                sentryAndroidOptions = sentryAndroidOptions;
                r16 = str4;
            }
        }
        io.sentry.util.g gVar3 = gVar2;
        SentryAndroidOptions sentryAndroidOptions2 = sentryAndroidOptions;
        File file4 = new File(absolutePath, "session.json");
        File file5 = new File(absolutePath, "previous_session.json");
        boolean zJ = io.sentry.util.c.j(l0Var, i.class);
        io.sentry.util.a aVar = this.E;
        if (zJ) {
            aVar.e();
            try {
                if (!file4.delete()) {
                    sentryAndroidOptions2.getLogger().t(r5.WARNING, "Current envelope doesn't exist.", new Object[0]);
                }
                aVar.close();
            } catch (Throwable th7) {
                try {
                    aVar.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        }
        boolean zIsInstance = io.sentry.hints.a.class.isInstance(l0Var.b("sentry:typeCheckHint"));
        Charset charset = F;
        if (zIsInstance || io.sentry.hints.g.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
            Object objB = l0Var.b("sentry:typeCheckHint");
            File file6 = new File(((File) dVar.x).getAbsolutePath(), "previous_session.json");
            if (file6.exists()) {
                ILogger logger = sentryAndroidOptions2.getLogger();
                r5 r5Var = r5.WARNING;
                logger.t(r5Var, "Previous session is not ended, we'd need to end it.", new Object[0]);
                try {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file6), charset));
                        try {
                            d7 d7Var = (d7) ((m1) gVar3.a()).b(bufferedReader, d7.class);
                            if (d7Var != null) {
                                Date date2 = d7Var.x;
                                try {
                                    if (objB instanceof io.sentry.hints.a) {
                                        try {
                                            io.sentry.hints.a aVar2 = (io.sentry.hints.a) objB;
                                            Long lB = aVar2.b();
                                            if (lB != null) {
                                                date = new Date(lB.longValue());
                                                if (date2 == null || date.before(date2)) {
                                                    sentryAndroidOptions2.getLogger().t(r5Var, "Abnormal exit happened before previous session start, not ending the session.", new Object[0]);
                                                    bufferedReader.close();
                                                    r15 = 1;
                                                } else {
                                                    d7Var.d(c7.Abnormal, null, true, aVar2.e());
                                                    z2 = true;
                                                    d7Var.c(date);
                                                    i(file6, d7Var);
                                                    z = z2;
                                                    bufferedReader.close();
                                                    r15 = z;
                                                }
                                            } else {
                                                date = null;
                                                d7Var.d(c7.Abnormal, null, true, aVar2.e());
                                                z2 = true;
                                                d7Var.c(date);
                                                i(file6, d7Var);
                                                z = z2;
                                                bufferedReader.close();
                                                r15 = z;
                                            }
                                        } catch (Throwable th9) {
                                            th3 = th9;
                                            r16 = 1;
                                            try {
                                                bufferedReader.close();
                                                throw th3;
                                            } catch (Throwable th10) {
                                                th3.addSuppressed(th10);
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        if (objB instanceof io.sentry.hints.g) {
                                            date = new Date(((v2) ((io.sentry.hints.g) objB)).A);
                                            if (date2 == null || date.before(date2)) {
                                                z = true;
                                                sentryAndroidOptions2.getLogger().t(r5Var, "Native crash exit happened before previous session start, not ending the session.", new Object[0]);
                                            } else {
                                                z2 = true;
                                                d7Var.d(c7.Crashed, null, true, null);
                                                d7Var.c(date);
                                                i(file6, d7Var);
                                                z = z2;
                                            }
                                        } else {
                                            z2 = true;
                                            date = null;
                                            d7Var.c(date);
                                            i(file6, d7Var);
                                            z = z2;
                                        }
                                        bufferedReader.close();
                                        r15 = z;
                                    }
                                } catch (Throwable th11) {
                                    th2 = th11;
                                    th3 = th2;
                                    r16 = r16;
                                    try {
                                        bufferedReader.close();
                                        throw th3;
                                    } catch (Throwable th12) {
                                        th3.addSuppressed(th12);
                                        throw th3;
                                    }
                                }
                            } else {
                                z = true;
                                bufferedReader.close();
                                r15 = z;
                            }
                        } catch (Throwable th13) {
                            th2 = th13;
                            r16 = 1;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        sentryAndroidOptions2.getLogger().m(r5.ERROR, "Error processing previous session.", th);
                        r15 = r16;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    r16 = 1;
                    sentryAndroidOptions2.getLogger().m(r5.ERROR, "Error processing previous session.", th);
                    r15 = r16;
                }
            } else {
                r15 = 1;
                sentryAndroidOptions2.getLogger().t(r5.DEBUG, "No previous session file to end.", new Object[0]);
            }
        } else {
            r15 = 1;
        }
        if (j.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
            aVar.e();
            try {
                d7 d7VarG = g(cVar);
                if (d7VarG == null || (str = d7VarG.B) == null || !str.equals(null)) {
                    c(file4, file5);
                    if (d7VarG != null) {
                        i(file4, d7VarG);
                    }
                }
                aVar.close();
                boolean zExists = new File(sentryAndroidOptions2.getCacheDirPath(), ".sentry-native/last_crash").exists();
                if (zExists) {
                    z4 = false;
                    r0 = zExists;
                } else {
                    File file7 = new File(sentryAndroidOptions2.getCacheDirPath(), "last_crash");
                    if (file7.exists()) {
                        z4 = false;
                        sentryAndroidOptions2.getLogger().t(r5.INFO, "Crash marker file exists, crashedLastRun will return true.", new Object[0]);
                        if (!file7.delete()) {
                            sentryAndroidOptions2.getLogger().t(r5.ERROR, "Failed to delete the crash marker file. %s.", file7.getAbsolutePath());
                        }
                        r0 = r15;
                    } else {
                        z4 = false;
                        r0 = zExists;
                    }
                }
                x4.d.a(r0);
                this.B.countDown();
                z3 = z4;
            } catch (Throwable th16) {
                try {
                    aVar.close();
                    throw th16;
                } catch (Throwable th17) {
                    th16.addSuppressed(th17);
                    throw th16;
                }
            }
        } else {
            z3 = false;
        }
        File fileB = b(cVar);
        if (fileB.exists()) {
            sentryAndroidOptions2.getLogger().t(r5.WARNING, "Not adding Envelope to offline storage because it already exists: %s", fileB.getAbsolutePath());
            return r15;
        }
        ILogger logger2 = sentryAndroidOptions2.getLogger();
        r5 r5Var2 = r5.DEBUG;
        logger2.t(r5Var2, "Adding Envelope to offline storage: %s", fileB.getAbsolutePath());
        if (fileB.exists()) {
            sentryAndroidOptions2.getLogger().t(r5Var2, "Overwriting envelope to offline storage: %s", fileB.getAbsolutePath());
            if (!fileB.delete()) {
                sentryAndroidOptions2.getLogger().t(r5.ERROR, "Failed to delete: %s", fileB.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileB);
            try {
                ((m1) gVar3.a()).e(cVar, fileOutputStream2);
                fileOutputStream2.close();
                r13 = r15;
            } catch (Throwable th18) {
                try {
                    fileOutputStream2.close();
                    throw th18;
                } catch (Throwable th19) {
                    th18.addSuppressed(th19);
                    throw th18;
                }
            }
        } catch (Throwable th20) {
            sentryAndroidOptions2.getLogger().k(r5.ERROR, th20, "Error writing Envelope %s to offline storage", fileB.getAbsolutePath());
            r13 = z3;
        }
        if (p7.class.isInstance(l0Var.b("sentry:typeCheckHint"))) {
            try {
                FileOutputStream fileOutputStream3 = new FileOutputStream(new File(sentryAndroidOptions2.getCacheDirPath(), "last_crash"));
                try {
                    fileOutputStream3.write(io.sentry.config.a.v(new Date().getTime()).getBytes(charset));
                    fileOutputStream3.flush();
                    fileOutputStream3.close();
                } catch (Throwable th21) {
                    try {
                        fileOutputStream3.close();
                        throw th21;
                    } catch (Throwable th22) {
                        th21.addSuppressed(th22);
                        throw th21;
                    }
                }
            } catch (Throwable th23) {
                sentryAndroidOptions2.getLogger().m(r5.ERROR, "Error writing the crash marker file to the disk", th23);
            }
        }
        return r13;
    }

    @Override // io.sentry.cache.d
    public final void u0(io.sentry.internal.debugmeta.c cVar) {
        io.sentry.util.c.s(cVar, "Envelope is required.");
        File fileB = b(cVar);
        boolean zDelete = fileB.delete();
        SentryAndroidOptions sentryAndroidOptions = this.x;
        if (zDelete) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Discarding envelope from cache: %s", fileB.getAbsolutePath());
        } else {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Envelope was not cached or could not be deleted: %s", fileB.getAbsolutePath());
        }
    }
}
