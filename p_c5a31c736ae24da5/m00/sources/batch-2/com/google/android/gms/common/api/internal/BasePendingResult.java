package com.google.android.gms.common.api.internal;

import android.os.Looper;
import b56;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class BasePendingResult<R extends b56> {
    public static final r41 j = new r41(12);
    public b56 e;
    public Status f;
    public volatile boolean g;
    public boolean h;
    public final Object a = new Object();
    public final CountDownLatch b = new CountDownLatch(1);
    public final ArrayList c = new ArrayList();
    public final AtomicReference d = new AtomicReference();
    public boolean i = false;

    public BasePendingResult(f88 f88Var) {
        new gy(f88Var != null ? f88Var.a.f : Looper.getMainLooper(), 1);
        new WeakReference(f88Var);
    }

    public final void a(z78 z78Var) {
        synchronized (this.a) {
            try {
                if (d()) {
                    z78Var.a(this.f);
                } else {
                    this.c.add(z78Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract b56 b(Status status);

    public final void c(Status status) {
        synchronized (this.a) {
            try {
                if (!d()) {
                    e(b(status));
                    this.h = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        return this.b.getCount() == 0;
    }

    public final void e(b56 b56Var) {
        synchronized (this.a) {
            try {
                if (this.h) {
                    return;
                }
                d();
                lq7.o("Results have already been set", !d());
                lq7.o("Result has already been consumed", !this.g);
                this.e = b56Var;
                this.f = b56Var.a();
                this.b.countDown();
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((z78) arrayList.get(i)).a(this.f);
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
