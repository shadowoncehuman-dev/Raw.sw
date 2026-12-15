package defpackage;

import android.os.Build;
import android.os.StrictMode;
import io.sentry.a2;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fj1 implements Closeable {
    public final File A;
    public final long C;
    public BufferedWriter F;
    public int H;
    public final File x;
    public final File y;
    public final File z;
    public long E = 0L;
    public final LinkedHashMap G = new LinkedHashMap(0, 0.75f, true);
    public long I = 0L;
    public final ThreadPoolExecutor J = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new yi1());
    public final xi1 K = new xi1(0, this);
    public final int B = 1;
    public final int D = 1;

    public fj1(File file, long j) {
        this.x = file;
        this.y = new File(file, "journal");
        this.z = new File(file, "journal.tmp");
        this.A = new File(file, "journal.bkp");
        this.C = j;
    }

    public static fj1 J(File file, long j) throws IOException {
        if (j <= 0) {
            p70.s("maxSize <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                u0(file2, file3, false);
            }
        }
        fj1 fj1Var = new fj1(file, j);
        if (fj1Var.y.exists()) {
            try {
                fj1Var.Z();
                fj1Var.K();
                return fj1Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                fj1Var.close();
                qq7.a(fj1Var.x);
            }
        }
        file.mkdirs();
        fj1 fj1Var2 = new fj1(file, j);
        fj1Var2.o0();
        return fj1Var2;
    }

    public static void e(fj1 fj1Var, cj2 cj2Var, boolean z) {
        synchronized (fj1Var) {
            bj1 bj1Var = (bj1) cj2Var.z;
            if (bj1Var.f != cj2Var) {
                throw new IllegalStateException();
            }
            if (z && !bj1Var.e) {
                for (int i = 0; i < fj1Var.D; i++) {
                    if (!((boolean[]) cj2Var.A)[i]) {
                        cj2Var.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    }
                    if (!bj1Var.d[i].exists()) {
                        cj2Var.a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < fj1Var.D; i2++) {
                File file = bj1Var.d[i2];
                if (!z) {
                    p(file);
                } else if (file.exists()) {
                    File file2 = bj1Var.c[i2];
                    file.renameTo(file2);
                    long j = bj1Var.b[i2];
                    long length = file2.length();
                    bj1Var.b[i2] = length;
                    fj1Var.E = (fj1Var.E - j) + length;
                }
            }
            fj1Var.H++;
            bj1Var.f = null;
            if (bj1Var.e || z) {
                bj1Var.e = true;
                fj1Var.F.append((CharSequence) "CLEAN");
                fj1Var.F.append(' ');
                fj1Var.F.append((CharSequence) bj1Var.a);
                fj1Var.F.append((CharSequence) bj1Var.a());
                fj1Var.F.append('\n');
                if (z) {
                    fj1Var.I++;
                }
            } else {
                fj1Var.G.remove(bj1Var.a);
                fj1Var.F.append((CharSequence) "REMOVE");
                fj1Var.F.append(' ');
                fj1Var.F.append((CharSequence) bj1Var.a);
                fj1Var.F.append('\n');
            }
            w(fj1Var.F);
            if (fj1Var.E > fj1Var.C || fj1Var.G()) {
                fj1Var.J.submit(fj1Var.K);
            }
        }
    }

    public static void i(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(ja1.j(new StrictMode.ThreadPolicy.Builder(threadPolicy)).build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void p(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void u0(File file, File file2, boolean z) throws IOException {
        if (z) {
            p(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void w(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(ja1.j(new StrictMode.ThreadPolicy.Builder(threadPolicy)).build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final synchronized r21 B(String str) {
        if (this.F == null) {
            throw new IllegalStateException("cache is closed");
        }
        bj1 bj1Var = (bj1) this.G.get(str);
        if (bj1Var == null) {
            return null;
        }
        if (!bj1Var.e) {
            return null;
        }
        for (File file : bj1Var.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.H++;
        this.F.append((CharSequence) "READ");
        this.F.append(' ');
        this.F.append((CharSequence) str);
        this.F.append('\n');
        if (G()) {
            this.J.submit(this.K);
        }
        return new r21(bj1Var.c);
    }

    public final boolean G() {
        int i = this.H;
        return i >= 2000 && i >= this.G.size();
    }

    public final void K() throws IOException {
        p(this.z);
        Iterator it = this.G.values().iterator();
        while (it.hasNext()) {
            bj1 bj1Var = (bj1) it.next();
            cj2 cj2Var = bj1Var.f;
            int i = this.D;
            int i2 = 0;
            if (cj2Var == null) {
                while (i2 < i) {
                    this.E += bj1Var.b[i2];
                    i2++;
                }
            } else {
                bj1Var.f = null;
                while (i2 < i) {
                    p(bj1Var.c[i2]);
                    p(bj1Var.d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final void Z() {
        File file = this.y;
        b17 b17Var = new b17(new FileInputStream(file), qq7.a);
        try {
            String strE = b17Var.e();
            String strE2 = b17Var.e();
            String strE3 = b17Var.e();
            String strE4 = b17Var.e();
            String strE5 = b17Var.e();
            if (!"libcore.io.DiskLruCache".equals(strE) || !"1".equals(strE2) || !Integer.toString(this.B).equals(strE3) || !Integer.toString(this.D).equals(strE4) || !"".equals(strE5)) {
                throw new IOException("unexpected journal header: [" + strE + ", " + strE2 + ", " + strE4 + ", " + strE5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m0(b17Var.e());
                    i++;
                } catch (EOFException unused) {
                    this.H = i - this.G.size();
                    if (b17Var.B == -1) {
                        o0();
                    } else {
                        this.F = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), qq7.a));
                    }
                    try {
                        b17Var.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                b17Var.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.F == null) {
                return;
            }
            Iterator it = new ArrayList(this.G.values()).iterator();
            while (it.hasNext()) {
                cj2 cj2Var = ((bj1) it.next()).f;
                if (cj2Var != null) {
                    cj2Var.a();
                }
            }
            x0();
            i(this.F);
            this.F = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void m0(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            c82.l("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.G;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        bj1 bj1Var = (bj1) linkedHashMap.get(strSubstring);
        if (bj1Var == null) {
            bj1Var = new bj1(this, strSubstring);
            linkedHashMap.put(strSubstring, bj1Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                bj1Var.f = new cj2(this, bj1Var);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                c82.l("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        bj1Var.e = true;
        bj1Var.f = null;
        if (strArrSplit.length != bj1Var.g.D) {
            a2.m(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                bj1Var.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                a2.m(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    public final synchronized void o0() {
        try {
            BufferedWriter bufferedWriter = this.F;
            if (bufferedWriter != null) {
                i(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.z), qq7.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.B));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.D));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (bj1 bj1Var : this.G.values()) {
                    if (bj1Var.f != null) {
                        bufferedWriter2.write("DIRTY " + bj1Var.a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + bj1Var.a + bj1Var.a() + '\n');
                    }
                }
                i(bufferedWriter2);
                if (this.y.exists()) {
                    u0(this.y, this.A, true);
                }
                u0(this.z, this.y, false);
                this.A.delete();
                this.F = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.y, true), qq7.a));
            } catch (Throwable th) {
                i(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final cj2 q(String str) {
        synchronized (this) {
            try {
                if (this.F == null) {
                    throw new IllegalStateException("cache is closed");
                }
                bj1 bj1Var = (bj1) this.G.get(str);
                if (bj1Var == null) {
                    bj1Var = new bj1(this, str);
                    this.G.put(str, bj1Var);
                } else if (bj1Var.f != null) {
                    return null;
                }
                cj2 cj2Var = new cj2(this, bj1Var);
                bj1Var.f = cj2Var;
                this.F.append((CharSequence) "DIRTY");
                this.F.append(' ');
                this.F.append((CharSequence) str);
                this.F.append('\n');
                w(this.F);
                return cj2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void q0(String str) {
        try {
            if (this.F == null) {
                throw new IllegalStateException("cache is closed");
            }
            bj1 bj1Var = (bj1) this.G.get(str);
            if (bj1Var != null && bj1Var.f == null) {
                for (int i = 0; i < this.D; i++) {
                    File file = bj1Var.c[i];
                    if (file.exists() && !file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                    long j = this.E;
                    long[] jArr = bj1Var.b;
                    this.E = j - jArr[i];
                    jArr[i] = 0;
                }
                this.H++;
                this.F.append((CharSequence) "REMOVE");
                this.F.append(' ');
                this.F.append((CharSequence) str);
                this.F.append('\n');
                this.G.remove(str);
                if (G()) {
                    this.J.submit(this.K);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void x0() {
        while (this.E > this.C) {
            q0((String) ((Map.Entry) this.G.entrySet().iterator().next()).getKey());
        }
    }
}
