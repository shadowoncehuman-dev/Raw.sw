package io.sentry.util;

import io.sentry.l1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements l1 {
    public static final AtomicReferenceFieldUpdater y = AtomicReferenceFieldUpdater.newUpdater(a.class, ReentrantLock.class, "x");
    public static final /* synthetic */ long z = b.a.objectFieldOffset(a.class.getDeclaredField("x"));
    public volatile ReentrantLock x;

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.x;
        c.s(reentrantLock, "close() called before acquire()");
        reentrantLock.unlock();
    }

    public final void e() {
        i().lock();
    }

    public final ReentrantLock i() {
        ReentrantLock reentrantLock = this.x;
        if (reentrantLock != null) {
            return reentrantLock;
        }
        ReentrantLock reentrantLock2 = new ReentrantLock();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = y;
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = b.a;
            long j = z;
            a aVar = this;
            if (unsafe.compareAndSwapObject(aVar, j, (Object) null, reentrantLock2)) {
                return reentrantLock2;
            }
            if (unsafe.getObjectVolatile(aVar, j) != null) {
                ReentrantLock reentrantLock3 = aVar.x;
                c.s(reentrantLock3, "lock must have been set by the winning thread");
                return reentrantLock3;
            }
            this = aVar;
        }
    }
}
