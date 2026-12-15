package io.sentry.android.replay;

import defpackage.cl;
import io.sentry.r5;
import io.sentry.r6;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j implements Closeable {
    public final io.sentry.util.a A;
    public final io.sentry.util.a B;
    public l85 C;
    public final z47 D;
    public final ArrayList E;
    public final LinkedHashMap F;
    public final z47 G;
    public final r6 x;
    public final io.sentry.protocol.w y;
    public final AtomicBoolean z;

    public j(r6 r6Var, io.sentry.protocol.w wVar) {
        r6Var.getClass();
        wVar.getClass();
        this.x = r6Var;
        this.y = wVar;
        this.z = new AtomicBoolean(false);
        this.A = new io.sentry.util.a();
        this.B = new io.sentry.util.a();
        this.D = new z47(new g(this, 1));
        this.E = new ArrayList();
        this.F = new LinkedHashMap();
        this.G = new z47(new g(this, 0));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicBoolean atomicBoolean = this.z;
        try {
            l85 l85Var = this.C;
            if (l85Var != null) {
                l85Var.e();
            }
            this.C = null;
        } finally {
            atomicBoolean.set(true);
        }
    }

    public final void e(File file, long j, String str) {
        k kVar = new k(file, j, str);
        io.sentry.util.a aVar = this.B;
        aVar.e();
        try {
            this.E.add(kVar);
            j93.e(aVar, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }

    public final void i(File file) {
        r6 r6Var = this.x;
        try {
            if (file.delete()) {
                return;
            }
            r6Var.getLogger().t(r5.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    public final File p() {
        return (File) this.D.getValue();
    }

    public final void q(String str, String str2) {
        File file;
        File file2;
        z47 z47Var = this.G;
        LinkedHashMap linkedHashMap = this.F;
        io.sentry.util.a aVar = this.A;
        aVar.e();
        try {
            if (this.z.get()) {
                j93.e(aVar, null);
                return;
            }
            File file3 = (File) z47Var.getValue();
            if ((file3 == null || !file3.exists()) && (file = (File) z47Var.getValue()) != null) {
                file.createNewFile();
            }
            if (linkedHashMap.isEmpty() && (file2 = (File) z47Var.getValue()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2), qf0.a), 8192);
                try {
                    Iterator it = new rq0(new cl(2, bufferedReader)).iterator();
                    while (it.hasNext()) {
                        List listD0 = m17.D0((String) it.next(), new String[]{"="}, 2);
                        linkedHashMap.put((String) listD0.get(0), (String) listD0.get(1));
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (str2 == null) {
                linkedHashMap.remove(str);
            } else {
                linkedHashMap.put(str, str2);
            }
            File file4 = (File) z47Var.getValue();
            if (file4 != null) {
                Set setEntrySet = linkedHashMap.entrySet();
                setEntrySet.getClass();
                k82.P(file4, gl0.H0(setEntrySet, "\n", null, null, h.y, 30));
            }
            j93.e(aVar, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                j93.e(aVar, th3);
                throw th4;
            }
        }
    }

    public final String w(long j) {
        yx5 yx5Var = new yx5();
        io.sentry.util.a aVar = this.B;
        aVar.e();
        try {
            ml0.p0(this.E, new i(j, this, yx5Var, 0));
            j93.e(aVar, null);
            return (String) yx5Var.x;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(aVar, th);
                throw th2;
            }
        }
    }
}
