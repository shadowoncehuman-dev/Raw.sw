package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.b7;
import io.sentry.e7;
import io.sentry.f7;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.u5;
import io.sentry.v4;
import io.sentry.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 extends v4 implements l2 {
    public String M;
    public Double N;
    public Double O;
    public final ArrayList P;
    public final HashMap Q;
    public u5 R;
    public ConcurrentHashMap S;

    public f0(b7 b7Var) {
        super(b7Var.a);
        this.P = new ArrayList();
        this.Q = new HashMap();
        e7 e7Var = b7Var.b;
        this.N = Double.valueOf(e7Var.a.d() / 1.0E9d);
        this.O = Double.valueOf(e7Var.a.c(e7Var.b) / 1.0E9d);
        this.M = b7Var.e;
        for (e7 e7Var2 : b7Var.c) {
            Boolean bool = Boolean.TRUE;
            x3 x3Var = e7Var2.c.A;
            if (bool.equals(x3Var == null ? null : (Boolean) x3Var.a)) {
                this.P.add(new z(e7Var2));
            }
        }
        e eVar = this.y;
        eVar.m(b7Var.p);
        f7 f7Var = e7Var.c;
        ConcurrentHashMap concurrentHashMap = e7Var.j;
        f7 f7Var2 = new f7(f7Var.x, f7Var.y, f7Var.z, f7Var.B, f7Var.C, f7Var.A, f7Var.D, f7Var.F);
        for (Map.Entry entry : f7Var.E.entrySet()) {
            b((String) entry.getKey(), (String) entry.getValue());
        }
        if (concurrentHashMap != null) {
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (str != null) {
                    Map map = f7Var2.G;
                    if (value == null) {
                        map.remove(str);
                    } else {
                        map.put(str, value);
                    }
                }
            }
        }
        j jVarH = f7Var.K.h();
        if (jVarH != null) {
            for (i iVar : jVarH.x) {
                f7Var2.G.put("flag.evaluation." + iVar.x, Boolean.valueOf(iVar.y));
            }
        }
        eVar.x(f7Var2);
        this.R = new u5(1, b7Var.n.apiName());
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.M != null) {
            n3Var.y("transaction").d(this.M);
        }
        n3Var.y("start_timestamp").v(iLogger, io.sentry.config.a.f(this.N.doubleValue()));
        if (this.O != null) {
            n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(this.O.doubleValue()));
        }
        ArrayList arrayList = this.P;
        if (!arrayList.isEmpty()) {
            n3Var.y("spans").v(iLogger, arrayList);
        }
        n3Var.y("type").d("transaction");
        HashMap map = this.Q;
        if (!map.isEmpty()) {
            n3Var.y("measurements").v(iLogger, map);
        }
        n3Var.y("transaction_info").v(iLogger, this.R);
        io.sentry.config.a.D(this, n3Var, iLogger);
        ConcurrentHashMap concurrentHashMap = this.S;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.S, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }

    public f0(ArrayList arrayList, HashMap map, u5 u5Var) {
        Double dValueOf = Double.valueOf(0.0d);
        ArrayList arrayList2 = new ArrayList();
        this.P = arrayList2;
        HashMap map2 = new HashMap();
        this.Q = map2;
        this.M = "";
        this.N = dValueOf;
        this.O = null;
        arrayList2.addAll(arrayList);
        map2.putAll(map);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.Q.putAll(((z) it.next()).I);
        }
        this.R = u5Var;
    }
}
