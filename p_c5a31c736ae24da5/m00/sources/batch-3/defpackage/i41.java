package defpackage;

import expo.modules.sqlite.NativeDatabaseBinding;
import expo.modules.sqlite.b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i41 {
    public final String a;
    public final b b;
    public volatile boolean d;
    public int i;
    public boolean j;
    public final NativeDatabaseBinding c = new NativeDatabaseBinding();
    public final ReentrantLock e = new ReentrantLock();
    public final Object f = new Object();
    public final ArrayList g = new ArrayList();
    public final AtomicInteger h = new AtomicInteger(1);

    public i41(String str, b bVar) {
        this.a = str;
        this.b = bVar;
    }

    public final void a() {
        if (this.d) {
            throw new b5();
        }
    }
}
