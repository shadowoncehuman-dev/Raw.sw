package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qv5 implements ya0 {
    public final qp1 A;
    public final vu1 B;
    public final pv5 C;
    public final AtomicBoolean D;
    public Object E;
    public gw1 F;
    public uv5 G;
    public boolean H;
    public ew1 I;
    public boolean J;
    public boolean K;
    public boolean L;
    public volatile boolean M;
    public volatile ew1 N;
    public volatile uv5 O;
    public final yv4 x;
    public final sa6 y;
    public final boolean z;

    public qv5(yv4 yv4Var, sa6 sa6Var, boolean z) {
        yv4Var.getClass();
        sa6Var.getClass();
        this.x = yv4Var;
        this.y = sa6Var;
        this.z = z;
        this.A = (qp1) yv4Var.y.y;
        this.B = yv4Var.B.b(this);
        pv5 pv5Var = new pv5(this);
        pv5Var.g(yv4Var.U, TimeUnit.MILLISECONDS);
        this.C = pv5Var;
        this.D = new AtomicBoolean();
        this.L = true;
    }

    public static final String a(qv5 qv5Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(qv5Var.M ? "canceled " : "");
        sb.append(qv5Var.z ? "web socket" : "call");
        sb.append(" to ");
        sb.append(((jv2) qv5Var.y.y).g());
        return sb.toString();
    }

    public final void b(uv5 uv5Var) {
        byte[] bArr = rq7.a;
        if (this.G != null) {
            a66.m("Check failed.");
        } else {
            this.G = uv5Var;
            uv5Var.p.add(new ov5(this, this.E));
        }
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketK;
        byte[] bArr = rq7.a;
        uv5 uv5Var = this.G;
        if (uv5Var != null) {
            synchronized (uv5Var) {
                socketK = k();
            }
            if (this.G == null) {
                if (socketK != null) {
                    rq7.d(socketK);
                }
                this.B.getClass();
            } else if (socketK != null) {
                a66.m("Check failed.");
                return null;
            }
        }
        if (!this.H && this.C.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        vu1 vu1Var = this.B;
        if (iOException == null) {
            vu1Var.a(this);
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        vu1Var.b(this, interruptedIOException);
        return interruptedIOException;
    }

    public final void cancel() {
        Socket socket;
        if (this.M) {
            return;
        }
        this.M = true;
        ew1 ew1Var = this.N;
        if (ew1Var != null) {
            ((fw1) ew1Var.f).cancel();
        }
        uv5 uv5Var = this.O;
        if (uv5Var != null && (socket = uv5Var.c) != null) {
            rq7.d(socket);
        }
        this.B.d(this);
    }

    public final Object clone() {
        return new qv5(this.x, this.y, this.z);
    }

    public final void d(jb0 jb0Var) {
        nv5 nv5Var;
        jb0Var.getClass();
        if (!this.D.compareAndSet(false, true)) {
            a66.m("Already Executed");
            return;
        }
        j45 j45Var = j45.a;
        this.E = j45.a.g();
        this.B.c(this);
        c71 c71Var = this.x.x;
        nv5 nv5Var2 = new nv5(this, jb0Var);
        c71Var.getClass();
        synchronized (c71Var) {
            ((ArrayDeque) c71Var.d).add(nv5Var2);
            if (!this.z) {
                String str = ((jv2) this.y.y).d;
                Iterator it = ((ArrayDeque) c71Var.e).iterator();
                do {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) c71Var.d).iterator();
                        do {
                            if (!it2.hasNext()) {
                                nv5Var = null;
                                break;
                            }
                            nv5Var = (nv5) it2.next();
                        } while (!t73.d(((jv2) nv5Var.z.y.y).d, str));
                    } else {
                        nv5Var = (nv5) it.next();
                    }
                } while (!t73.d(((jv2) nv5Var.z.y.y).d, str));
                if (nv5Var != null) {
                    nv5Var2.y = nv5Var.y;
                }
            }
        }
        c71Var.l();
    }

    public final m46 e() {
        if (!this.D.compareAndSet(false, true)) {
            a66.m("Already Executed");
            return null;
        }
        this.C.i();
        j45 j45Var = j45.a;
        this.E = j45.a.g();
        this.B.c(this);
        try {
            c71 c71Var = this.x.x;
            synchronized (c71Var) {
                ((ArrayDeque) c71Var.f).add(this);
            }
            m46 m46VarG = g();
            c71 c71Var2 = this.x.x;
            c71Var2.getClass();
            c71Var2.f((ArrayDeque) c71Var2.f, this);
            return m46VarG;
        } catch (Throwable th) {
            c71 c71Var3 = this.x.x;
            c71Var3.getClass();
            c71Var3.f((ArrayDeque) c71Var3.f, this);
            throw th;
        }
    }

    public final void f(boolean z) {
        ew1 ew1Var;
        synchronized (this) {
            if (!this.L) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (ew1Var = this.N) != null) {
            ((fw1) ew1Var.f).cancel();
            ((qv5) ew1Var.c).h(ew1Var, true, true, null);
        }
        this.I = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0083 */
    public final m46 g() {
        ArrayList arrayList = new ArrayList();
        ml0.n0(arrayList, this.x.z);
        arrayList.add(new ha0(this.x));
        arrayList.add(new ha0(this.x.G));
        boolean z = false;
        arrayList.add(new ha0(0, this.x.H));
        arrayList.add(wo0.c);
        if (!this.z) {
            ml0.n0(arrayList, this.x.A);
        }
        arrayList.add(new cb0(this.z));
        sa6 sa6Var = this.y;
        yv4 yv4Var = this.x;
        try {
            try {
                m46 m46VarB = new vv5(this, arrayList, 0, null, sa6Var, yv4Var.V, yv4Var.W, yv4Var.X).b(this.y);
                if (this.M) {
                    rq7.c(m46VarB);
                    throw new IOException("Canceled");
                }
                j(null);
                return m46VarB;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionJ = j(e);
                iOExceptionJ.getClass();
                throw iOExceptionJ;
            }
        } catch (Throwable th) {
            if (!z) {
                j(null);
            }
            throw th;
        }
        if (!z) {
            j(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 */
    /* JADX WARN: Code duplicated, block: B:19:0x0024 */
    /* JADX WARN: Code duplicated, block: B:25:0x0030 */
    public final IOException h(ew1 ew1Var, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ew1Var.getClass();
        if (ew1Var.equals(this.N)) {
            synchronized (this) {
                z3 = false;
                try {
                    if (z && this.J) {
                        if (z) {
                            this.J = false;
                        }
                        if (z2) {
                            this.K = false;
                        }
                        z5 = this.J;
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (!z5) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                    } else if (z2 && this.K) {
                        if (z) {
                            this.J = false;
                        }
                        if (z2) {
                            this.K = false;
                        }
                        z5 = this.J;
                        if (z5 || this.K) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (!z5 && !this.K && !this.L) {
                            z3 = true;
                        }
                        z4 = z3;
                        z3 = z6;
                    } else {
                        z4 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z3) {
                this.N = null;
                uv5 uv5Var = this.G;
                if (uv5Var != null) {
                    synchronized (uv5Var) {
                        uv5Var.m++;
                    }
                }
            }
            if (z4) {
                return c(iOException);
            }
        }
        return iOException;
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.L) {
                this.L = false;
                if (!this.J && !this.K) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        uv5 uv5Var = this.G;
        uv5Var.getClass();
        byte[] bArr = rq7.a;
        ArrayList arrayList = uv5Var.p;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (t73.d(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            a66.m("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.G = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        uv5Var.q = System.nanoTime();
        qp1 qp1Var = this.A;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) qp1Var.e;
        d87 d87Var = (d87) qp1Var.c;
        byte[] bArr2 = rq7.a;
        if (!uv5Var.j) {
            d87.d(d87Var, (dj1) qp1Var.d);
            return null;
        }
        uv5Var.j = true;
        concurrentLinkedQueue.remove(uv5Var);
        if (concurrentLinkedQueue.isEmpty()) {
            d87Var.a();
        }
        Socket socket = uv5Var.d;
        socket.getClass();
        return socket;
    }
}
