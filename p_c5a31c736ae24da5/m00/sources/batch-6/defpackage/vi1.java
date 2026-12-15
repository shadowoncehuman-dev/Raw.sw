package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vi1 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public vi1(final wi1 wi1Var) {
        final int i = 1;
        ti1 ti1Var = new ti1(wi1Var, 1);
        fq3 fq3Var = fq3.x;
        this.a = ej2.A(fq3Var, ti1Var);
        final int i2 = 0;
        this.b = ej2.A(fq3Var, new pj2(this) { // from class: ui1
            public final /* synthetic */ vi1 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i3 = i2;
                wi1 wi1Var2 = wi1Var;
                vi1 vi1Var = this.y;
                switch (i3) {
                    case 0:
                        jj1 jj1Var = (jj1) vi1Var.a.getValue();
                        l85 l85Var = wi1Var2.b;
                        be1 be1VarD = l85Var.d(0);
                        s85 s85Var = (s85) ((z47) l85Var.f).getValue();
                        ExecutorService executorService = (ExecutorService) wi1Var2.c.y;
                        return new n60(jj1Var, be1VarD, s85Var, executorService, executorService, wi1Var2.d);
                    case 1:
                        jj1 jj1Var2 = (jj1) vi1Var.c.getValue();
                        l85 l85Var2 = wi1Var2.b;
                        be1 be1VarD2 = l85Var2.d(0);
                        s85 s85Var2 = (s85) ((z47) l85Var2.f).getValue();
                        ExecutorService executorService2 = (ExecutorService) wi1Var2.c.y;
                        return new n60(jj1Var2, be1VarD2, s85Var2, executorService2, executorService2, wi1Var2.d);
                    default:
                        l85 l85Var3 = wi1Var2.b;
                        Map map = (Map) vi1Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            jj1 jj1Var3 = (jj1) entry.getValue();
                            be1 be1VarD3 = l85Var3.d(0);
                            s85 s85Var3 = (s85) ((z47) l85Var3.f).getValue();
                            ExecutorService executorService3 = (ExecutorService) wi1Var2.c.y;
                            linkedHashMap.put(key, new n60(jj1Var3, be1VarD3, s85Var3, executorService3, executorService3, wi1Var2.d));
                        }
                        return new j33(linkedHashMap);
                }
            }
        });
        final int i3 = 2;
        this.c = ej2.A(fq3Var, new ti1(wi1Var, 2));
        this.d = ej2.A(fq3Var, new pj2(this) { // from class: ui1
            public final /* synthetic */ vi1 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i4 = i;
                wi1 wi1Var2 = wi1Var;
                vi1 vi1Var = this.y;
                switch (i4) {
                    case 0:
                        jj1 jj1Var = (jj1) vi1Var.a.getValue();
                        l85 l85Var = wi1Var2.b;
                        be1 be1VarD = l85Var.d(0);
                        s85 s85Var = (s85) ((z47) l85Var.f).getValue();
                        ExecutorService executorService = (ExecutorService) wi1Var2.c.y;
                        return new n60(jj1Var, be1VarD, s85Var, executorService, executorService, wi1Var2.d);
                    case 1:
                        jj1 jj1Var2 = (jj1) vi1Var.c.getValue();
                        l85 l85Var2 = wi1Var2.b;
                        be1 be1VarD2 = l85Var2.d(0);
                        s85 s85Var2 = (s85) ((z47) l85Var2.f).getValue();
                        ExecutorService executorService2 = (ExecutorService) wi1Var2.c.y;
                        return new n60(jj1Var2, be1VarD2, s85Var2, executorService2, executorService2, wi1Var2.d);
                    default:
                        l85 l85Var3 = wi1Var2.b;
                        Map map = (Map) vi1Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            jj1 jj1Var3 = (jj1) entry.getValue();
                            be1 be1VarD3 = l85Var3.d(0);
                            s85 s85Var3 = (s85) ((z47) l85Var3.f).getValue();
                            ExecutorService executorService3 = (ExecutorService) wi1Var2.c.y;
                            linkedHashMap.put(key, new n60(jj1Var3, be1VarD3, s85Var3, executorService3, executorService3, wi1Var2.d));
                        }
                        return new j33(linkedHashMap);
                }
            }
        });
        this.e = ej2.A(fq3Var, new u7(wi1Var, this));
        this.f = ej2.A(fq3Var, new pj2(this) { // from class: ui1
            public final /* synthetic */ vi1 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i4 = i3;
                wi1 wi1Var2 = wi1Var;
                vi1 vi1Var = this.y;
                switch (i4) {
                    case 0:
                        jj1 jj1Var = (jj1) vi1Var.a.getValue();
                        l85 l85Var = wi1Var2.b;
                        be1 be1VarD = l85Var.d(0);
                        s85 s85Var = (s85) ((z47) l85Var.f).getValue();
                        ExecutorService executorService = (ExecutorService) wi1Var2.c.y;
                        return new n60(jj1Var, be1VarD, s85Var, executorService, executorService, wi1Var2.d);
                    case 1:
                        jj1 jj1Var2 = (jj1) vi1Var.c.getValue();
                        l85 l85Var2 = wi1Var2.b;
                        be1 be1VarD2 = l85Var2.d(0);
                        s85 s85Var2 = (s85) ((z47) l85Var2.f).getValue();
                        ExecutorService executorService2 = (ExecutorService) wi1Var2.c.y;
                        return new n60(jj1Var2, be1VarD2, s85Var2, executorService2, executorService2, wi1Var2.d);
                    default:
                        l85 l85Var3 = wi1Var2.b;
                        Map map = (Map) vi1Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            jj1 jj1Var3 = (jj1) entry.getValue();
                            be1 be1VarD3 = l85Var3.d(0);
                            s85 s85Var3 = (s85) ((z47) l85Var3.f).getValue();
                            ExecutorService executorService3 = (ExecutorService) wi1Var2.c.y;
                            linkedHashMap.put(key, new n60(jj1Var3, be1VarD3, s85Var3, executorService3, executorService3, wi1Var2.d));
                        }
                        return new j33(linkedHashMap);
                }
            }
        });
    }

    public final j33 a() {
        Object value = this.f.getValue();
        value.getClass();
        return (j33) value;
    }

    public final n60 b() {
        return (n60) this.b.getValue();
    }

    public final n60 c() {
        return (n60) this.d.getValue();
    }
}
