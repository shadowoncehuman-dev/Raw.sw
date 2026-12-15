package defpackage;

import android.database.SQLException;
import android.os.ConditionVariable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pp6 {
    public static final HashSet k = new HashSet();
    public final File a;
    public final hq3 b;
    public final sa6 c;
    public final d74 d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public boolean i;
    public t90 j;

    public pp6(File file, hq3 hq3Var, oy6 oy6Var) {
        boolean zAdd;
        sa6 sa6Var = new sa6(oy6Var, file);
        d74 d74Var = oy6Var != null ? new d74(1, oy6Var) : null;
        synchronized (pp6.class) {
            zAdd = k.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            a66.m(dr0.h(file, "Another SimpleCache instance uses the folder: "));
            throw null;
        }
        this.a = file;
        this.b = hq3Var;
        this.c = sa6Var;
        this.d = d74Var;
        this.e = new HashMap();
        this.f = new Random();
        hq3Var.getClass();
        this.g = true;
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new op6(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void a(pp6 pp6Var) {
        long j;
        d74 d74Var = pp6Var.d;
        sa6 sa6Var = pp6Var.c;
        File file = pp6Var.a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (t90 e) {
                pp6Var.j = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            q40.l("SimpleCache", str);
            pp6Var.j = new t90(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                j = -1;
                break;
            }
            File file2 = fileArrListFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    q40.l("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        pp6Var.h = j;
        if (j == -1) {
            try {
                long jNextLong = new SecureRandom().nextLong();
                long j2 = 0;
                long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
                File file3 = new File(file, dr0.t(Long.toString(jAbs, 16), ".uid"));
                if (file3.createNewFile()) {
                    j2 = jAbs;
                } else {
                    c82.l(dr0.h(file3, "Failed to create UID file: "));
                }
                pp6Var.h = j2;
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                q40.m("SimpleCache", str2, e2);
                pp6Var.j = new t90(str2, e2);
                return;
            }
        }
        try {
            sa6Var.e0(pp6Var.h);
            if (d74Var != null) {
                d74Var.T(pp6Var.h);
                HashMap mapR = d74Var.R();
                pp6Var.j(file, true, fileArrListFiles, mapR);
                d74Var.a0(mapR.keySet());
            } else {
                pp6Var.j(file, true, fileArrListFiles, null);
            }
            em7 em7VarH = s33.k(((HashMap) sa6Var.y).keySet()).h();
            while (em7VarH.hasNext()) {
                sa6Var.r0((String) em7VarH.next());
            }
            try {
                sa6Var.L0();
            } catch (IOException e3) {
                q40.m("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            q40.m("SimpleCache", str3, e4);
            pp6Var.j = new t90(str3, e4);
        }
    }

    public static void e(File file) throws t90 {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        q40.l("SimpleCache", str);
        throw new t90(str);
    }

    public static synchronized void q(File file) {
        k.remove(file.getAbsoluteFile());
    }

    public final void b(rp6 rp6Var) {
        String str = rp6Var.x;
        this.c.b0(str).c.add(rp6Var);
        ArrayList arrayList = (ArrayList) this.e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((hq3) arrayList.get(size)).b(this, rp6Var);
            }
        }
        this.b.b(this, rp6Var);
    }

    public final synchronized void c(String str, be1 be1Var) {
        t78.s(!this.i);
        d();
        sa6 sa6Var = this.c;
        qa0 qa0VarB0 = sa6Var.b0(str);
        w71 w71Var = qa0VarB0.e;
        w71 w71VarB = w71Var.b(be1Var);
        qa0VarB0.e = w71VarB;
        if (!w71VarB.equals(w71Var)) {
            ((ra0) sa6Var.C).h(qa0VarB0);
        }
        try {
            this.c.L0();
        } catch (IOException e) {
            throw new t90(e);
        }
    }

    public final synchronized void d() {
        t90 t90Var = this.j;
        if (t90Var != null) {
            throw t90Var;
        }
    }

    public final synchronized TreeSet f(String str) {
        qa0 qa0VarY;
        try {
            t78.s(!this.i);
            qa0VarY = this.c.Y(str);
        } catch (Throwable th) {
            throw th;
        }
        return (qa0VarY == null || qa0VarY.c.isEmpty()) ? new TreeSet() : new TreeSet((Collection) qa0VarY.c);
    }

    public final synchronized w71 g(String str) {
        qa0 qa0VarY;
        t78.s(!this.i);
        qa0VarY = this.c.Y(str);
        return qa0VarY != null ? qa0VarY.e : w71.c;
    }

    public final synchronized HashSet h() {
        t78.s(!this.i);
        return new HashSet(((HashMap) this.c.y).keySet());
    }

    public final rp6 i(long j, String str, long j2) {
        rp6 rp6Var;
        long j3;
        qa0 qa0VarY = this.c.Y(str);
        if (qa0VarY == null) {
            return new rp6(str, j, j2, -9223372036854775807L, null);
        }
        while (true) {
            rp6 rp6Var2 = new rp6(qa0VarY.b, j, -1L, -9223372036854775807L, null);
            TreeSet treeSet = qa0VarY.c;
            rp6Var = (rp6) treeSet.floor(rp6Var2);
            if (rp6Var == null || rp6Var.y + rp6Var.z <= j) {
                rp6 rp6Var3 = (rp6) treeSet.ceiling(rp6Var2);
                if (rp6Var3 != null) {
                    long jMin = rp6Var3.y - j;
                    if (j2 != -1) {
                        jMin = Math.min(jMin, j2);
                    }
                    j3 = jMin;
                } else {
                    j3 = j2;
                }
                rp6Var = new rp6(qa0VarY.b, j, j3, -9223372036854775807L, null);
            }
            if (!rp6Var.A) {
                break;
            }
            File file = rp6Var.B;
            file.getClass();
            if (file.length() == rp6Var.z) {
                break;
            }
            n();
        }
        return rp6Var;
    }

    public final void j(File file, boolean z, File[] fileArr, Map map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                j(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                fa0 fa0Var = map != null ? (fa0) map.remove(name) : null;
                if (fa0Var != null) {
                    j = fa0Var.a;
                    j2 = fa0Var.b;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                rp6 rp6VarB = rp6.b(file2, j, j2, this.c);
                if (rp6VarB != null) {
                    b(rp6VarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void k() {
        File file;
        if (this.i) {
            return;
        }
        this.e.clear();
        n();
        try {
            try {
                this.c.L0();
                file = this.a;
            } catch (IOException e) {
                q40.m("SimpleCache", "Storing index file failed", e);
                file = this.a;
            }
            q(file);
            this.i = true;
        } catch (Throwable th) {
            q(this.a);
            this.i = true;
            throw th;
        }
    }

    public final synchronized void l(rp6 rp6Var) {
        t78.s(!this.i);
        qa0 qa0VarY = this.c.Y(rp6Var.x);
        qa0VarY.getClass();
        long j = rp6Var.y;
        ArrayList arrayList = qa0VarY.d;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((pa0) arrayList.get(i)).a == j) {
                arrayList.remove(i);
                this.c.r0(qa0VarY.b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final void m(rp6 rp6Var) {
        String str = rp6Var.x;
        long j = rp6Var.z;
        File file = rp6Var.B;
        sa6 sa6Var = this.c;
        qa0 qa0VarY = sa6Var.Y(str);
        if (qa0VarY == null || !qa0VarY.c.remove(rp6Var)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        d74 d74Var = this.d;
        if (d74Var != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) d74Var.z).getClass();
                try {
                    ((oy6) d74Var.y).getWritableDatabase().delete((String) d74Var.z, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new j41(e);
                }
            } catch (IOException unused) {
                bv0.v("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        sa6Var.r0(qa0VarY.b);
        ArrayList arrayList = (ArrayList) this.e.get(rp6Var.x);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                hq3 hq3Var = (hq3) arrayList.get(size);
                hq3Var.b.remove(rp6Var);
                hq3Var.c -= j;
            }
        }
        hq3 hq3Var2 = this.b;
        hq3Var2.b.remove(rp6Var);
        hq3Var2.c -= j;
    }

    public final void n() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.y).values()).iterator();
        while (it.hasNext()) {
            for (rp6 rp6Var : ((qa0) it.next()).c) {
                File file = rp6Var.B;
                file.getClass();
                if (file.length() != rp6Var.z) {
                    arrayList.add(rp6Var);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m((rp6) arrayList.get(i));
        }
    }

    public final synchronized rp6 o(long j, String str, long j2) {
        t78.s(!this.i);
        d();
        rp6 rp6VarI = i(j, str, j2);
        if (rp6VarI.A) {
            return p(str, rp6VarI);
        }
        qa0 qa0VarB0 = this.c.b0(str);
        long j3 = rp6VarI.z;
        ArrayList arrayList = qa0VarB0.d;
        for (int i = 0; i < arrayList.size(); i++) {
            pa0 pa0Var = (pa0) arrayList.get(i);
            long j4 = pa0Var.a;
            if (j4 <= j) {
                long j5 = pa0Var.b;
                if (j5 == -1 || j4 + j5 > j) {
                    return null;
                }
            } else {
                if (j3 == -1 || j + j3 > j4) {
                    return null;
                }
            }
        }
        arrayList.add(new pa0(j, j3));
        return rp6VarI;
    }

    public final rp6 p(String str, rp6 rp6Var) {
        boolean z;
        File file;
        long j = rp6Var.z;
        File file2 = rp6Var.B;
        if (!this.g) {
            return rp6Var;
        }
        file2.getClass();
        String name = file2.getName();
        long j2 = rp6Var.z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d74 d74Var = this.d;
        if (d74Var != null) {
            try {
                d74Var.c0(j2, name, jCurrentTimeMillis);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                q40.I("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        qa0 qa0VarY = this.c.Y(str);
        qa0VarY.getClass();
        TreeSet treeSet = qa0VarY.c;
        t78.s(treeSet.remove(rp6Var));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = rp6.c(parentFile, qa0VarY.a, rp6Var.y, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                q40.I("CachedContent", "Failed to rename " + file2 + " to " + fileC);
                file = file2;
            }
        } else {
            file = file2;
        }
        t78.s(rp6Var.A);
        rp6 rp6Var2 = new rp6(rp6Var.x, rp6Var.y, rp6Var.z, jCurrentTimeMillis, file);
        treeSet.add(rp6Var2);
        ArrayList arrayList = (ArrayList) this.e.get(rp6Var.x);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                hq3 hq3Var = (hq3) arrayList.get(size);
                hq3Var.b.remove(rp6Var);
                hq3Var.c -= j;
                hq3Var.b(this, rp6Var2);
            }
        }
        hq3 hq3Var2 = this.b;
        hq3Var2.b.remove(rp6Var);
        hq3Var2.c -= j;
        hq3Var2.b(this, rp6Var2);
        return rp6Var2;
    }
}
