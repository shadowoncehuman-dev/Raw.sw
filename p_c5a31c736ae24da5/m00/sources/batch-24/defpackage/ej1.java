package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ej1 implements Closeable, Flushable {
    public static final wz5 P = new wz5("[a-z0-9_-]{1,120}");
    public static final String Q = "CLEAN";
    public static final String R = "DIRTY";
    public static final String S = "REMOVE";
    public static final String T = "READ";
    public final File A;
    public final File B;
    public long C;
    public lv5 D;
    public final LinkedHashMap E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public final d87 N;
    public final dj1 O;
    public final File x;
    public final long y;
    public final File z;

    public ej1(File file, long j, e87 e87Var) {
        e87Var.getClass();
        this.x = file;
        this.y = j;
        this.E = new LinkedHashMap(0, 0.75f, true);
        this.N = e87Var.e();
        this.O = new dj1(this, bv0.j(new StringBuilder(), rq7.g, " Cache"), 0);
        if (j <= 0) {
            p70.s("maxSize <= 0");
            throw null;
        }
        this.z = new File(file, "journal");
        this.A = new File(file, "journal.tmp");
        this.B = new File(file, "journal.bkp");
    }

    public static void u0(String str) {
        if (P.b(str)) {
            return;
        }
        p70.q(d37.i('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    public final boolean B() {
        int i = this.F;
        return i >= 2000 && i >= this.E.size();
    }

    public final lv5 G() {
        um umVar;
        File file = this.z;
        file.getClass();
        try {
            umVar = new um(new FileOutputStream(file, true), 1, new nb7());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            umVar = new um(new FileOutputStream(file, true), 1, new nb7());
        }
        return new lv5(new m22(umVar, new z31(1, this)));
    }

    public final void J() {
        wo4 wo4Var = wo4.B;
        wo4Var.l(this.A);
        Iterator it = this.E.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            aj1 aj1Var = (aj1) next;
            int i = 0;
            if (aj1Var.g == null) {
                while (i < 2) {
                    this.C += aj1Var.b[i];
                    i++;
                }
            } else {
                aj1Var.g = null;
                while (i < 2) {
                    wo4Var.l((File) aj1Var.c.get(i));
                    wo4Var.l((File) aj1Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void K() {
        File file = this.z;
        file.getClass();
        mv5 mv5Var = new mv5(new vm(new FileInputStream(file), nb7.d));
        try {
            String strO = mv5Var.O(Long.MAX_VALUE);
            String strO2 = mv5Var.O(Long.MAX_VALUE);
            String strO3 = mv5Var.O(Long.MAX_VALUE);
            String strO4 = mv5Var.O(Long.MAX_VALUE);
            String strO5 = mv5Var.O(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strO) || !"1".equals(strO2) || !t73.d(String.valueOf(201105), strO3) || !t73.d(String.valueOf(2), strO4) || strO5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strO + ", " + strO2 + ", " + strO4 + ", " + strO5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    Z(mv5Var.O(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.F = i - this.E.size();
                    if (mv5Var.F()) {
                        this.D = G();
                    } else {
                        m0();
                    }
                    mv5Var.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(mv5Var, th);
                throw th2;
            }
        }
    }

    public final void Z(String str) {
        String strSubstring;
        int iP0 = m17.p0(str, ' ', 0, 6);
        if (iP0 == -1) {
            c82.l("unexpected journal line: ".concat(str));
            return;
        }
        int i = iP0 + 1;
        int iP1 = m17.p0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.E;
        if (iP1 == -1) {
            strSubstring = str.substring(i);
            String str2 = S;
            if (iP0 == str2.length() && u17.h0(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iP1);
        }
        aj1 aj1Var = (aj1) linkedHashMap.get(strSubstring);
        if (aj1Var == null) {
            aj1Var = new aj1(this, strSubstring);
            linkedHashMap.put(strSubstring, aj1Var);
        }
        if (iP1 != -1) {
            String str3 = Q;
            if (iP0 == str3.length() && u17.h0(str, str3, false)) {
                List listE0 = m17.E0(str.substring(iP1 + 1), new char[]{' '});
                aj1Var.e = true;
                aj1Var.g = null;
                int size = listE0.size();
                aj1Var.j.getClass();
                if (size != 2) {
                    x61.g(listE0, "unexpected journal line: ");
                    return;
                }
                try {
                    int size2 = listE0.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        aj1Var.b[i2] = Long.parseLong((String) listE0.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    x61.g(listE0, "unexpected journal line: ");
                    return;
                }
            }
        }
        if (iP1 == -1) {
            String str4 = R;
            if (iP0 == str4.length() && u17.h0(str, str4, false)) {
                aj1Var.g = new cj2(this, aj1Var);
                return;
            }
        }
        if (iP1 == -1) {
            String str5 = T;
            if (iP0 == str5.length() && u17.h0(str, str5, false)) {
                return;
            }
        }
        c82.l("unexpected journal line: ".concat(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.I && !this.J) {
                Collection collectionValues = this.E.values();
                collectionValues.getClass();
                for (aj1 aj1Var : (aj1[]) collectionValues.toArray(new aj1[0])) {
                    cj2 cj2Var = aj1Var.g;
                    if (cj2Var != null) {
                        cj2Var.d();
                    }
                }
                q0();
                lv5 lv5Var = this.D;
                lv5Var.getClass();
                lv5Var.close();
                this.D = null;
                this.J = true;
                return;
            }
            this.J = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        if (this.J) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.I) {
            e();
            q0();
            lv5 lv5Var = this.D;
            lv5Var.getClass();
            lv5Var.flush();
        }
    }

    public final synchronized void i(cj2 cj2Var, boolean z) {
        aj1 aj1Var = (aj1) cj2Var.z;
        if (!t73.d(aj1Var.g, cj2Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !aj1Var.e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) cj2Var.A;
                zArr.getClass();
                if (!zArr[i]) {
                    cj2Var.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                File file = (File) aj1Var.d.get(i);
                file.getClass();
                if (!file.exists()) {
                    cj2Var.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            File file2 = (File) aj1Var.d.get(i2);
            if (!z || aj1Var.f) {
                file2.getClass();
                if (!file2.delete() && file2.exists()) {
                    throw new IOException("failed to delete " + file2);
                }
            } else {
                wo4 wo4Var = wo4.B;
                if (wo4Var.o(file2)) {
                    File file3 = (File) aj1Var.c.get(i2);
                    wo4Var.z(file2, file3);
                    long j = aj1Var.b[i2];
                    long length = file3.length();
                    aj1Var.b[i2] = length;
                    this.C = (this.C - j) + length;
                }
            }
        }
        aj1Var.g = null;
        if (aj1Var.f) {
            o0(aj1Var);
            return;
        }
        this.F++;
        lv5 lv5Var = this.D;
        lv5Var.getClass();
        if (aj1Var.e || z) {
            aj1Var.e = true;
            lv5Var.T(Q);
            lv5Var.writeByte(32);
            lv5Var.T(aj1Var.a);
            for (long j2 : aj1Var.b) {
                lv5Var.writeByte(32);
                lv5Var.y0(j2);
            }
            lv5Var.writeByte(10);
            if (z) {
                long j3 = this.M;
                this.M = 1 + j3;
                aj1Var.i = j3;
            }
        } else {
            this.E.remove(aj1Var.a);
            lv5Var.T(S);
            lv5Var.writeByte(32);
            lv5Var.T(aj1Var.a);
            lv5Var.writeByte(10);
        }
        lv5Var.flush();
        if (this.C > this.y || B()) {
            this.N.c(this.O, 0L);
        }
    }

    public final synchronized void m0() {
        um umVarD;
        lv5 lv5Var;
        Iterator it;
        try {
            lv5 lv5Var2 = this.D;
            if (lv5Var2 != null) {
                lv5Var2.close();
            }
            File file = this.A;
            file.getClass();
            try {
                try {
                    umVarD = q40.D(file);
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        aj1 aj1Var = (aj1) it.next();
                        if (aj1Var.g != null) {
                            lv5Var.T(R);
                            lv5Var.writeByte(32);
                            lv5Var.T(aj1Var.a);
                            lv5Var.writeByte(10);
                        } else {
                            lv5Var.T(Q);
                            lv5Var.writeByte(32);
                            lv5Var.T(aj1Var.a);
                            for (long j : aj1Var.b) {
                                lv5Var.writeByte(32);
                                lv5Var.y0(j);
                            }
                            lv5Var.writeByte(10);
                        }
                    }
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    umVarD = q40.D(file);
                }
                lv5Var.T("libcore.io.DiskLruCache");
                lv5Var.writeByte(10);
                lv5Var.T("1");
                lv5Var.writeByte(10);
                lv5Var.y0(201105L);
                lv5Var.writeByte(10);
                lv5Var.y0(2L);
                lv5Var.writeByte(10);
                lv5Var.writeByte(10);
                it = this.E.values().iterator();
                lv5Var.close();
                wo4 wo4Var = wo4.B;
                if (wo4Var.o(this.z)) {
                    wo4Var.z(this.z, this.B);
                }
                wo4Var.z(this.A, this.z);
                wo4Var.l(this.B);
                this.D = G();
                this.G = false;
                this.L = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(lv5Var, th);
                    throw th2;
                }
            }
            lv5Var = new lv5(umVarD);
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void o0(aj1 aj1Var) {
        lv5 lv5Var;
        String str = aj1Var.a;
        if (!this.H) {
            if (aj1Var.h > 0 && (lv5Var = this.D) != null) {
                lv5Var.T(R);
                lv5Var.writeByte(32);
                lv5Var.T(str);
                lv5Var.writeByte(10);
                lv5Var.flush();
            }
            if (aj1Var.h > 0 || aj1Var.g != null) {
                aj1Var.f = true;
                return;
            }
        }
        cj2 cj2Var = aj1Var.g;
        if (cj2Var != null) {
            cj2Var.d();
        }
        for (int i = 0; i < 2; i++) {
            File file = (File) aj1Var.c.get(i);
            file.getClass();
            if (!file.delete() && file.exists()) {
                c82.l(dr0.h(file, "failed to delete "));
                return;
            }
            long j = this.C;
            long[] jArr = aj1Var.b;
            this.C = j - jArr[i];
            jArr[i] = 0;
        }
        this.F++;
        lv5 lv5Var2 = this.D;
        if (lv5Var2 != null) {
            lv5Var2.T(S);
            lv5Var2.writeByte(32);
            lv5Var2.T(str);
            lv5Var2.writeByte(10);
        }
        this.E.remove(str);
        if (B()) {
            this.N.c(this.O, 0L);
        }
    }

    public final synchronized cj2 p(long j, String str) {
        str.getClass();
        w();
        e();
        u0(str);
        aj1 aj1Var = (aj1) this.E.get(str);
        if (j != -1 && (aj1Var == null || aj1Var.i != j)) {
            return null;
        }
        if ((aj1Var != null ? aj1Var.g : null) != null) {
            return null;
        }
        if (aj1Var != null && aj1Var.h != 0) {
            return null;
        }
        if (!this.K && !this.L) {
            lv5 lv5Var = this.D;
            lv5Var.getClass();
            lv5Var.T(R);
            lv5Var.writeByte(32);
            lv5Var.T(str);
            lv5Var.writeByte(10);
            lv5Var.flush();
            if (this.G) {
                return null;
            }
            if (aj1Var == null) {
                aj1Var = new aj1(this, str);
                this.E.put(str, aj1Var);
            }
            cj2 cj2Var = new cj2(this, aj1Var);
            aj1Var.g = cj2Var;
            return cj2Var;
        }
        this.N.c(this.O, 0L);
        return null;
    }

    public final synchronized cj1 q(String str) {
        str.getClass();
        w();
        e();
        u0(str);
        aj1 aj1Var = (aj1) this.E.get(str);
        if (aj1Var == null) {
            return null;
        }
        cj1 cj1VarA = aj1Var.a();
        if (cj1VarA == null) {
            return null;
        }
        this.F++;
        lv5 lv5Var = this.D;
        lv5Var.getClass();
        lv5Var.T(T);
        lv5Var.writeByte(32);
        lv5Var.T(str);
        lv5Var.writeByte(10);
        if (B()) {
            this.N.c(this.O, 0L);
        }
        return cj1VarA;
    }

    public final void q0() {
        while (this.C > this.y) {
            for (aj1 aj1Var : this.E.values()) {
                if (!aj1Var.f) {
                    o0(aj1Var);
                }
            }
            return;
        }
        this.K = false;
    }

    public final synchronized void w() {
        um umVarD;
        boolean z;
        try {
            byte[] bArr = rq7.a;
            if (this.I) {
                return;
            }
            wo4 wo4Var = wo4.B;
            if (wo4Var.o(this.B)) {
                boolean zO = wo4Var.o(this.z);
                File file = this.B;
                if (zO) {
                    wo4Var.l(file);
                } else {
                    wo4Var.z(file, this.z);
                }
            }
            File file2 = this.B;
            file2.getClass();
            file2.getClass();
            try {
                umVarD = q40.D(file2);
            } catch (FileNotFoundException unused) {
                file2.getParentFile().mkdirs();
                umVarD = q40.D(file2);
            }
            try {
                try {
                    wo4Var.l(file2);
                    umVarD.close();
                    z = true;
                } catch (IOException unused2) {
                    umVarD.close();
                    wo4Var.l(file2);
                    z = false;
                }
                this.H = z;
                File file3 = this.z;
                file3.getClass();
                if (file3.exists()) {
                    try {
                        K();
                        J();
                        this.I = true;
                        return;
                    } catch (IOException e) {
                        j45 j45Var = j45.a;
                        j45 j45Var2 = j45.a;
                        String str = "DiskLruCache " + this.x + " is corrupt: " + e.getMessage() + ", removing";
                        j45Var2.getClass();
                        j45.i(str, 5, e);
                        try {
                            close();
                            wo4.B.n(this.x);
                            this.J = false;
                            m0();
                            this.I = true;
                        } catch (Throwable th) {
                            this.J = false;
                            throw th;
                        }
                    }
                }
                m0();
                this.I = true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    qj8.f(umVarD, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
