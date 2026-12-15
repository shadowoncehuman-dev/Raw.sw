package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j92 implements sv {
    public static final AtomicReference a = new AtomicReference();

    public final void a(boolean z) {
        synchronized (l92.k) {
            try {
                for (l92 l92Var : new ArrayList(l92.l.values())) {
                    if (l92Var.e.get()) {
                        l92Var.k(z);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
