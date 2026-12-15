package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q implements g0 {
    public final /* synthetic */ int a;
    public final Map b;
    public final r6 c;

    public q(r6 r6Var) {
        this.a = 1;
        this.b = Collections.synchronizedMap(new WeakHashMap());
        this.c = r6Var;
    }

    public final h5 b(h5 h5Var, l0 l0Var) {
        io.sentry.protocol.v vVarF;
        String str;
        Long l;
        int i = this.a;
        r6 r6Var = this.c;
        Map map = this.b;
        switch (i) {
            case 0:
                if (!p7.class.isInstance(l0Var.b("sentry:typeCheckHint")) || (vVarF = h5Var.f()) == null || (str = vVarF.x) == null || (l = vVarF.A) == null) {
                    return h5Var;
                }
                Long l2 = (Long) map.get(str);
                if (l2 == null || l2.equals(l)) {
                    map.put(str, l);
                    return h5Var;
                }
                ((SentryAndroidOptions) r6Var).getLogger().t(r5.INFO, "Event %s has been dropped due to multi-threaded deduplication", new Object[]{h5Var.x});
                l0Var.d(io.sentry.hints.e.MULTITHREADED_DEDUPLICATION, "sentry:eventDropReason");
                return null;
            default:
                if (!r6Var.isEnableDeduplication()) {
                    r6Var.getLogger().t(r5.DEBUG, "Event deduplication is disabled.", new Object[0]);
                    return h5Var;
                }
                Throwable thA = h5Var.a();
                if (thA == null) {
                    return h5Var;
                }
                if (!map.containsKey(thA)) {
                    ArrayList arrayList = new ArrayList();
                    for (Throwable cause = thA; cause.getCause() != null; cause = cause.getCause()) {
                        arrayList.add(cause.getCause());
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (map.containsKey(it.next())) {
                        }
                    }
                    map.put(thA, null);
                    return h5Var;
                }
                r6Var.getLogger().t(r5.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", new Object[]{h5Var.x});
                return null;
        }
    }

    public q(SentryAndroidOptions sentryAndroidOptions) {
        this.a = 0;
        this.b = Collections.synchronizedMap(new HashMap());
        this.c = sentryAndroidOptions;
    }
}
