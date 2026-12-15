package defpackage;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lu1 implements i27, gh5 {
    public final HashMap a;
    public ArrayDeque b;
    public final ok7 c;

    public lu1() {
        ok7 ok7Var = ok7.x;
        this.a = new HashMap();
        this.b = new ArrayDeque();
        this.c = ok7Var;
    }

    public final void a(iu1 iu1Var) {
        Set<Map.Entry> setEntrySet;
        iu1Var.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.b;
                if (arrayDeque != null) {
                    arrayDeque.add(iu1Var);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.a.get(f21.class);
                        setEntrySet = map == null ? Collections.EMPTY_SET : map.entrySet();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (Map.Entry entry : setEntrySet) {
                    ((Executor) entry.getValue()).execute(new e(entry, 24, iu1Var));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void b(Executor executor, ru1 ru1Var) {
        try {
            executor.getClass();
            if (!this.a.containsKey(f21.class)) {
                this.a.put(f21.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(f21.class)).put(ru1Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(x92 x92Var) {
        x92Var.getClass();
        if (this.a.containsKey(f21.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a.get(f21.class);
            concurrentHashMap.remove(x92Var);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(f21.class);
            }
        }
    }
}
