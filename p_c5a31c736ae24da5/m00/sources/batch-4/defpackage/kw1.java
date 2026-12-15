package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kw1 {
    public static final s9 c = new s9(24);
    public static final LinkedHashMap d = new LinkedHashMap();
    public final ReentrantLock a;
    public final ba5 b;

    public kw1(String str, boolean z) {
        ReentrantLock reentrantLock;
        ba5 ba5Var;
        synchronized (c) {
            try {
                LinkedHashMap linkedHashMap = d;
                Object reentrantLock2 = linkedHashMap.get(str);
                if (reentrantLock2 == null) {
                    reentrantLock2 = new ReentrantLock();
                    linkedHashMap.put(str, reentrantLock2);
                }
                reentrantLock = (ReentrantLock) reentrantLock2;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a = reentrantLock;
        if (z) {
            ba5Var = new ba5();
            ba5Var.x = str.concat(".lck");
        } else {
            ba5Var = null;
        }
        this.b = ba5Var;
    }
}
