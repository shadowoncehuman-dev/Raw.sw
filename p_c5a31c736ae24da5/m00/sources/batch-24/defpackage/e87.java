package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e87 {
    public static final e87 h = new e87(new d66(new oq7(bv0.j(new StringBuilder(), rq7.g, " TaskRunner"), true)));
    public static final Logger i;
    public final d66 a;
    public boolean c;
    public long d;
    public int b = 10000;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final c7 g = new c7(29, this);

    static {
        Logger logger = Logger.getLogger(e87.class.getName());
        logger.getClass();
        i = logger;
    }

    public e87(d66 d66Var) {
        this.a = d66Var;
    }

    public static final void a(e87 e87Var, r77 r77Var) {
        byte[] bArr = rq7.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(r77Var.a);
        try {
            long jA = r77Var.a();
            synchronized (e87Var) {
                e87Var.b(r77Var, jA);
            }
        } finally {
            synchronized (e87Var) {
                e87Var.b(r77Var, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(r77 r77Var, long j) {
        byte[] bArr = rq7.a;
        d87 d87Var = r77Var.c;
        d87Var.getClass();
        if (d87Var.d != r77Var) {
            a66.m("Check failed.");
            return;
        }
        boolean z = d87Var.f;
        d87Var.f = false;
        d87Var.d = null;
        this.e.remove(d87Var);
        if (j != -1 && !z && !d87Var.c) {
            d87Var.e(r77Var, j, true);
        }
        if (d87Var.e.isEmpty()) {
            return;
        }
        this.f.add(d87Var);
    }

    public final r77 c() {
        boolean z;
        byte[] bArr = rq7.a;
        while (true) {
            ArrayList arrayList = this.f;
            if (arrayList.isEmpty()) {
                break;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            r77 r77Var = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                r77 r77Var2 = (r77) ((d87) it.next()).e.get(0);
                long jMax = Math.max(0L, r77Var2.d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (r77Var != null) {
                        z = true;
                        break;
                    }
                    r77Var = r77Var2;
                }
            }
            ArrayList arrayList2 = this.e;
            if (r77Var != null) {
                byte[] bArr2 = rq7.a;
                r77Var.d = -1L;
                d87 d87Var = r77Var.c;
                d87Var.getClass();
                d87Var.e.remove(r77Var);
                arrayList.remove(d87Var);
                d87Var.d = r77Var;
                arrayList2.add(d87Var);
                if (z || (!this.c && !arrayList.isEmpty())) {
                    c7 c7Var = this.g;
                    c7Var.getClass();
                    ((ThreadPoolExecutor) this.a.x).execute(c7Var);
                }
                return r77Var;
            }
            if (this.c) {
                if (jMin >= this.d - jNanoTime) {
                    break;
                }
                notify();
                break;
            }
            this.c = true;
            this.d = jNanoTime + jMin;
            try {
                try {
                    long j = jMin / 1000000;
                    long j2 = jMin - (1000000 * j);
                    if (j > 0 || jMin > 0) {
                        wait(j, (int) j2);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((d87) arrayList2.get(size)).b();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        d87 d87Var2 = (d87) arrayList.get(size2);
                        d87Var2.b();
                        if (d87Var2.e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
        return null;
    }

    public final void d(d87 d87Var) {
        d87Var.getClass();
        byte[] bArr = rq7.a;
        if (d87Var.d == null) {
            boolean zIsEmpty = d87Var.e.isEmpty();
            ArrayList arrayList = this.f;
            if (zIsEmpty) {
                arrayList.remove(d87Var);
            } else {
                arrayList.getClass();
                if (!arrayList.contains(d87Var)) {
                    arrayList.add(d87Var);
                }
            }
        }
        if (this.c) {
            notify();
            return;
        }
        c7 c7Var = this.g;
        c7Var.getClass();
        ((ThreadPoolExecutor) this.a.x).execute(c7Var);
    }

    public final d87 e() {
        int i2;
        synchronized (this) {
            i2 = this.b;
            this.b = i2 + 1;
        }
        return new d87(this, pa3.g(i2, "Q"));
    }
}
