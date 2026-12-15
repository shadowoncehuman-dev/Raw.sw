package defpackage;

import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jj1 {
    public final oo1 a;
    public final to4 b;
    public final so4 c;
    public final long d;
    public final long e;
    public long f;
    public final HashSet g;
    public long h;
    public final jz6 i;
    public final ij1 j;
    public final s9 k;
    public final Object l;

    public jj1(oo1 oo1Var, to4 to4Var, v40 v40Var, to4 to4Var2, so4 so4Var, ExecutorService executorService) {
        jz6 jz6Var;
        to4Var.getClass();
        so4Var.getClass();
        executorService.getClass();
        this.a = oo1Var;
        this.b = to4Var;
        this.c = so4Var;
        this.l = new Object();
        this.d = v40Var.a;
        long j = v40Var.b;
        this.e = j;
        this.f = j;
        synchronized (jz6.class) {
            try {
                if (jz6.h == null) {
                    jz6.h = new jz6();
                }
                jz6Var = jz6.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        jz6Var.getClass();
        this.i = jz6Var;
        this.h = -1L;
        ij1 ij1Var = new ij1();
        ij1Var.b = -1L;
        ij1Var.c = -1L;
        this.j = ij1Var;
        this.k = s9.K;
        this.g = new HashSet();
        new CountDownLatch(0);
    }

    public final void a(long j) throws IOException {
        oo1 oo1Var = this.a;
        try {
            Collection collectionG = oo1Var.g();
            collectionG.getClass();
            ArrayList<c81> arrayListC = c(collectionG);
            ij1 ij1Var = this.j;
            long jA = ij1Var.a() - j;
            int i = 0;
            long j2 = 0;
            for (c81 c81Var : arrayListC) {
                if (j2 > jA) {
                    break;
                }
                long jF = oo1Var.f(c81Var);
                this.g.remove(c81Var.a);
                if (jF > 0) {
                    i++;
                    j2 += jF;
                    j18.v().D();
                }
            }
            ij1Var.b(-j2, -i);
            oo1Var.c();
        } catch (IOException e) {
            e.getMessage();
            this.c.getClass();
            throw e;
        }
    }

    public final s32 b(qp6 qp6Var) {
        s32 s32VarA;
        j18 j18VarV = j18.v();
        try {
            try {
                synchronized (this.l) {
                    try {
                        ArrayList arrayListV = ml6.v(qp6Var);
                        int size = arrayListV.size();
                        Object obj = null;
                        s32VarA = null;
                        for (int i = 0; i < size; i++) {
                            obj = arrayListV.get(i);
                            obj.getClass();
                            s32VarA = this.a.a((String) obj, qp6Var);
                            if (s32VarA != null) {
                                break;
                            }
                        }
                        if (s32VarA == null) {
                            this.g.remove(obj);
                        } else {
                            if (obj == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            this.g.add(obj);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                j18VarV.D();
                return s32VarA;
            } catch (IOException unused) {
                this.c.getClass();
                j18VarV.D();
                return null;
            }
        } catch (Throwable th2) {
            j18VarV.D();
            throw th2;
        }
    }

    public final ArrayList c(Collection collection) {
        this.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() + 7200000;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c81 c81Var = (c81) it.next();
            if (c81Var.a() > jCurrentTimeMillis) {
                arrayList.add(c81Var);
            } else {
                arrayList2.add(c81Var);
            }
        }
        this.b.getClass();
        ll0.l0(new y94(5), arrayList2);
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean d(qp6 qp6Var) {
        synchronized (this.l) {
            if (e(qp6Var)) {
                return true;
            }
            try {
                ArrayList arrayListV = ml6.v(qp6Var);
                int size = arrayListV.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) arrayListV.get(i);
                    if (this.a.b(str, qp6Var)) {
                        this.g.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    public final boolean e(qp6 qp6Var) {
        synchronized (this.l) {
            ArrayList arrayListV = ml6.v(qp6Var);
            int size = arrayListV.size();
            for (int i = 0; i < size; i++) {
                if (this.g.contains((String) arrayListV.get(i))) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void f(m60 m60Var, ja0 ja0Var) {
        String strL;
        s32 s32VarV;
        ja0Var.getClass();
        j18 j18VarV = j18.v();
        synchronized (this.l) {
            try {
                if (ja0Var instanceof fh4) {
                    Object obj = ((fh4) ja0Var).a.get(0);
                    obj.getClass();
                    strL = ml6.L((ja0) obj);
                } else {
                    strL = ml6.L(ja0Var);
                }
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            try {
                t58 t58VarH = h(strL, ja0Var);
                try {
                    t58VarH.X(m60Var, ja0Var);
                    synchronized (this.l) {
                        s32VarV = t58VarH.v(ja0Var);
                        this.g.add(strL);
                        this.j.b(s32VarV.a.length(), 1L);
                    }
                    s32VarV.a.length();
                    this.j.a();
                    File file = (File) t58VarH.z;
                    if (!(!file.exists() || file.delete())) {
                        g12.f("Failed to delete temp file", jj1.class);
                    }
                    j18VarV.D();
                } catch (Throwable th) {
                    File file2 = (File) t58VarH.z;
                    if (!(!file2.exists() || file2.delete())) {
                        g12.f("Failed to delete temp file", jj1.class);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                j18VarV.D();
                throw th2;
            }
        } catch (IOException e2) {
            g12.e(jj1.class, "Failed inserting a file into the cache", e2);
            throw e2;
        }
    }

    public final boolean g() {
        boolean z;
        IOException e;
        boolean z2;
        long j;
        this.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ij1 ij1Var = this.j;
        synchronized (ij1Var) {
            z = ij1Var.a;
        }
        boolean z3 = false;
        long jMax = -1;
        if (z) {
            long j2 = this.h;
            if (j2 != -1 && jCurrentTimeMillis - j2 <= 1800000) {
                return false;
            }
        }
        this.k.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j3 = 7200000 + jCurrentTimeMillis2;
        try {
            Collection collectionG = this.a.g();
            collectionG.getClass();
            Iterator it = collectionG.iterator();
            boolean z4 = false;
            int i = 0;
            long j4 = 0;
            while (true) {
                z2 = z3;
                try {
                    if (!it.hasNext()) {
                        break;
                    }
                    c81 c81Var = (c81) it.next();
                    i++;
                    if (c81Var.c < 0) {
                        c81Var.c = c81Var.b.a.length();
                    }
                    j4 += c81Var.c;
                    if (c81Var.a() > j3) {
                        if (c81Var.c < 0) {
                            c81Var.c = c81Var.b.a.length();
                        }
                        jMax = (long) Math.max(c81Var.a() - jCurrentTimeMillis2, jMax);
                        z4 = true;
                    }
                    z3 = z2;
                } catch (IOException e2) {
                    e = e2;
                    so4 so4Var = this.c;
                    e.getMessage();
                    so4Var.getClass();
                    return z2;
                }
            }
            if (z4) {
                this.c.getClass();
            }
            ij1 ij1Var2 = this.j;
            synchronized (ij1Var2) {
                j = ij1Var2.c;
            }
            long j5 = i;
            if (j != j5 || this.j.a() != j4) {
                ij1 ij1Var3 = this.j;
                synchronized (ij1Var3) {
                    ij1Var3.c = j5;
                    ij1Var3.b = j4;
                    ij1Var3.a = true;
                }
            }
            this.h = jCurrentTimeMillis2;
            return true;
        } catch (IOException e3) {
            e = e3;
            z2 = z3;
        }
    }

    public final t58 h(String str, ja0 ja0Var) {
        synchronized (this.l) {
            boolean zG = g();
            i();
            long jA = this.j.a();
            if (jA > this.f && !zG) {
                ij1 ij1Var = this.j;
                synchronized (ij1Var) {
                    ij1Var.a = false;
                    ij1Var.c = -1L;
                    ij1Var.b = -1L;
                }
                g();
            }
            long j = this.f;
            if (jA > j) {
                a((j * 9) / 10);
            }
        }
        oo1 oo1Var = this.a;
        ja0Var.getClass();
        t58 t58VarL = oo1Var.l(ja0Var, str);
        t58VarL.getClass();
        return t58VarL;
    }

    public final void i() {
        long availableBlocksLong;
        char c = this.a.isExternal() ? (char) 2 : (char) 1;
        jz6 jz6Var = this.i;
        long jA = this.e - this.j.a();
        jz6Var.a();
        jz6Var.a();
        ReentrantLock reentrantLock = jz6Var.f;
        if (reentrantLock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - jz6Var.e > 120000) {
                    jz6Var.a = jz6.b(jz6Var.a, jz6Var.b);
                    jz6Var.c = jz6.b(jz6Var.c, jz6Var.d);
                    jz6Var.e = SystemClock.uptimeMillis();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        StatFs statFs = c == 1 ? jz6Var.a : jz6Var.c;
        if (statFs != null) {
            availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } else {
            availableBlocksLong = 0;
        }
        if (availableBlocksLong <= 0 || availableBlocksLong < jA) {
            this.f = this.d;
        } else {
            this.f = this.e;
        }
    }
}
