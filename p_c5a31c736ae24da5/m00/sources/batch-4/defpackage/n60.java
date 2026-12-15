package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n60 {
    public final jj1 a;
    public final be1 b;
    public final s85 c;
    public final Executor d;
    public final Executor e;
    public final uo4 f;
    public final ly6 g;

    public n60(jj1 jj1Var, be1 be1Var, s85 s85Var, Executor executor, Executor executor2, uo4 uo4Var) {
        jj1Var.getClass();
        s85Var.getClass();
        executor.getClass();
        executor2.getClass();
        uo4Var.getClass();
        this.a = jj1Var;
        this.b = be1Var;
        this.c = s85Var;
        this.d = executor;
        this.e = executor2;
        this.f = uo4Var;
        ly6 ly6Var = new ly6();
        ly6Var.a = new HashMap();
        this.g = ly6Var;
    }

    public final void a() {
        this.g.a();
        try {
            s77.a(new l60(0, this), this.e).getClass();
        } catch (Exception e) {
            g12.r(e, "Failed to schedule disk-cache clear", new Object[0]);
            s77.b(e);
        }
    }

    public final boolean b(qp6 qp6Var) {
        ly6 ly6Var = this.g;
        synchronized (ly6Var) {
            if (ly6Var.a.containsKey(qp6Var)) {
                or1 or1Var = (or1) ly6Var.a.get(qp6Var);
                synchronized (or1Var) {
                    if (or1.K(or1Var)) {
                        return true;
                    }
                    ly6Var.a.remove(qp6Var);
                    g12.q(ly6.class, "Found closed reference %d for key %s (%d)", new Object[]{Integer.valueOf(System.identityHashCode(or1Var)), qp6Var.a, Integer.valueOf(System.identityHashCode(qp6Var))});
                }
            }
            if (this.a.e(qp6Var)) {
                return true;
            }
            uo4 uo4Var = this.f;
            or1 or1VarB = this.g.b(qp6Var);
            if (or1VarB != null) {
                or1VarB.close();
                g12.n("Found image for %s in staging area", qp6Var.a, n60.class);
                uo4Var.getClass();
                return true;
            }
            g12.n("Did not find image for %s in staging area", qp6Var.a, n60.class);
            uo4Var.getClass();
            try {
                return this.a.d(qp6Var);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    public final jm4 c(qp6 qp6Var) throws IOException {
        String str = qp6Var.a;
        uo4 uo4Var = this.f;
        try {
            g12.n("Disk cache read for %s", str, n60.class);
            s32 s32VarB = this.a.b(qp6Var);
            if (s32VarB == null) {
                g12.n("Disk cache miss for %s", str, n60.class);
                uo4Var.getClass();
                return null;
            }
            File file = s32VarB.a;
            g12.n("Found entry in disk cache for %s", str, n60.class);
            uo4Var.getClass();
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                be1 be1Var = this.b;
                ya4 ya4Var = new ya4((qa4) be1Var.y, (int) file.length());
                try {
                    ((s85) be1Var.z).a(fileInputStream, ya4Var);
                    wa4 wa4VarI = ya4Var.i();
                    ya4Var.close();
                    fileInputStream.close();
                    g12.n("Successful read from disk cache for %s", str, n60.class);
                    return new jm4(6, wa4VarI);
                } catch (Throwable th) {
                    ya4Var.close();
                    throw th;
                }
            } catch (Throwable th2) {
                fileInputStream.close();
                throw th2;
            }
        } catch (IOException e) {
            g12.r(e, "Exception reading from cache for %s", new Object[]{str});
            uo4Var.getClass();
            throw e;
        }
    }

    public final void d(qp6 qp6Var) {
        qp6Var.getClass();
        this.g.d(qp6Var);
        try {
            s77.a(new k60(this, 0, qp6Var), this.e).getClass();
        } catch (Exception e) {
            g12.r(e, "Failed to schedule disk-cache remove for %s", new Object[]{qp6Var.a});
            s77.b(e);
        }
    }

    public final void e(ja0 ja0Var, or1 or1Var) {
        g12.n("About to write to disk-cache for key %s", ja0Var.c(), n60.class);
        try {
            this.a.f(new m60(or1Var, this, ja0Var, 0), ja0Var);
            this.f.getClass();
            g12.n("Successful disk-cache write for key %s", ja0Var.c(), n60.class);
        } catch (IOException e) {
            g12.r(e, "Failed to write to disk-cache for key %s", new Object[]{ja0Var.c()});
        }
    }
}
