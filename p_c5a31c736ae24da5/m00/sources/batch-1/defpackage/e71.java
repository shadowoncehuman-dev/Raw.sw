package defpackage;

import android.os.SystemClock;
import io.sentry.android.core.anr.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e71 {
    public long a;
    public long b;
    public Serializable c;

    public e71(List list) {
        this.c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (gVar != null) {
                ((ArrayList) this.c).add(gVar);
            }
        }
        Collections.sort((ArrayList) this.c);
        if (((ArrayList) this.c).isEmpty()) {
            this.a = 0L;
            this.b = 0L;
        } else {
            this.a = ((g) ((ArrayList) this.c).get(0)).y;
            this.b = ((g) bv0.d(1, (ArrayList) this.c)).y + 10000;
        }
    }

    public synchronized Object a(Object obj) {
        f04 f04Var;
        f04Var = (f04) ((LinkedHashMap) this.c).get(obj);
        return f04Var != null ? f04Var.a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j = iB;
        if (j >= this.a) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.b += j;
        }
        f04 f04Var = (f04) ((LinkedHashMap) this.c).put(obj, obj2 == null ? null : new f04(iB, obj2));
        if (f04Var != null) {
            this.b -= (long) f04Var.b;
            if (!f04Var.a.equals(obj2)) {
                c(obj, f04Var.a);
            }
        }
        f(this.a);
        return f04Var != null ? f04Var.a : null;
    }

    public void e(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.c) == null) {
            this.c = exc;
        }
        if (this.a == -9223372036854775807L && f71.c0.get() <= 0) {
            this.a = 200 + jElapsedRealtime;
        }
        long j = this.a;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.b = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.c;
        this.c = null;
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
        throw exc3;
    }

    public synchronized void f(long j) {
        while (this.b > j) {
            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            f04 f04Var = (f04) entry.getValue();
            this.b -= (long) f04Var.b;
            Object key = entry.getKey();
            it.remove();
            c(key, f04Var.a);
        }
    }

    public void c(Object obj, Object obj2) {
    }

    public e71(long j) {
        this.c = new LinkedHashMap(100, 0.75f, true);
        this.a = j;
    }

    public e71() {
        this.a = -9223372036854775807L;
        this.b = -9223372036854775807L;
    }
}
