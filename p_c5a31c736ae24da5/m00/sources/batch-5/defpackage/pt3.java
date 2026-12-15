package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pt3 {
    public final Thread a;
    public final p57 b;
    public final nt3 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public boolean i;

    public pt3(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, j57 j57Var, nt3 nt3Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = nt3Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || j57Var == null || nt3Var == null) {
            this.b = null;
        } else {
            this.b = j57Var.a(looper, new lt3(0, this));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            try {
                if (this.h) {
                    return;
                }
                this.d.add(new ot3(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        g();
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            p57 p57Var = this.b;
            p57Var.getClass();
            Handler handler = p57Var.a;
            if (!handler.hasMessages(1)) {
                o57 o57VarB = p57.b();
                Message messageObtainMessage = handler.obtainMessage(1);
                o57VarB.a = messageObtainMessage;
                messageObtainMessage.getClass();
                handler.sendMessageAtFrontOfQueue(messageObtainMessage);
                o57VarB.a();
            }
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i, mt3 mt3Var) {
        g();
        this.f.add(new th(new CopyOnWriteArraySet(this.d), i, mt3Var, 5));
    }

    public final void d() {
        g();
        synchronized (this.g) {
            this.h = true;
        }
        for (ot3 ot3Var : this.d) {
            nt3 nt3Var = this.c;
            ot3Var.d = true;
            if (nt3Var != null && ot3Var.c) {
                ot3Var.c = false;
                nt3Var.i(ot3Var.a, ot3Var.b.g());
            }
        }
        this.d.clear();
    }

    public final void e(Object obj) {
        g();
        CopyOnWriteArraySet<ot3> copyOnWriteArraySet = this.d;
        for (ot3 ot3Var : copyOnWriteArraySet) {
            if (ot3Var.a.equals(obj)) {
                ot3Var.d = true;
                nt3 nt3Var = this.c;
                if (nt3Var != null && ot3Var.c) {
                    ot3Var.c = false;
                    nt3Var.i(ot3Var.a, ot3Var.b.g());
                }
                copyOnWriteArraySet.remove(ot3Var);
            }
        }
    }

    public final void f(int i, mt3 mt3Var) {
        c(i, mt3Var);
        b();
    }

    public final void g() {
        if (this.i) {
            t78.s(Thread.currentThread() == this.a);
        }
    }

    public pt3(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
