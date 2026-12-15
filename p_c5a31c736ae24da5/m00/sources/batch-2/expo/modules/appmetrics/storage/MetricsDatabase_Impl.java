package expo.modules.appmetrics.storage;

import defpackage.dr1;
import expo.modules.appmetrics.storage.MetricsDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/appmetrics/storage/MetricsDatabase_Impl;", "Lexpo/modules/appmetrics/storage/MetricsDatabase;", "<init>", "()V", "expo-app-metrics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MetricsDatabase_Impl extends MetricsDatabase {
    public final z47 n;
    public final z47 o;
    public final z47 p;
    public final z47 q;
    public final z47 r;

    public MetricsDatabase_Impl() {
        final int i = 0;
        this.n = new z47(new pj2(this) { // from class: ee4
            public final /* synthetic */ MetricsDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i2 = i;
                MetricsDatabase_Impl metricsDatabase_Impl = this.y;
                switch (i2) {
                    case 0:
                        return new ce4(metricsDatabase_Impl);
                    case 1:
                        return new uw3(metricsDatabase_Impl);
                    case 2:
                        return new mk6(metricsDatabase_Impl);
                    case 3:
                        return new vw0(metricsDatabase_Impl);
                    default:
                        return new kt6(metricsDatabase_Impl);
                }
            }
        });
        final int i2 = 1;
        this.o = new z47(new pj2(this) { // from class: ee4
            public final /* synthetic */ MetricsDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i3 = i2;
                MetricsDatabase_Impl metricsDatabase_Impl = this.y;
                switch (i3) {
                    case 0:
                        return new ce4(metricsDatabase_Impl);
                    case 1:
                        return new uw3(metricsDatabase_Impl);
                    case 2:
                        return new mk6(metricsDatabase_Impl);
                    case 3:
                        return new vw0(metricsDatabase_Impl);
                    default:
                        return new kt6(metricsDatabase_Impl);
                }
            }
        });
        final int i3 = 2;
        this.p = new z47(new pj2(this) { // from class: ee4
            public final /* synthetic */ MetricsDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i4 = i3;
                MetricsDatabase_Impl metricsDatabase_Impl = this.y;
                switch (i4) {
                    case 0:
                        return new ce4(metricsDatabase_Impl);
                    case 1:
                        return new uw3(metricsDatabase_Impl);
                    case 2:
                        return new mk6(metricsDatabase_Impl);
                    case 3:
                        return new vw0(metricsDatabase_Impl);
                    default:
                        return new kt6(metricsDatabase_Impl);
                }
            }
        });
        final int i4 = 3;
        this.q = new z47(new pj2(this) { // from class: ee4
            public final /* synthetic */ MetricsDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i5 = i4;
                MetricsDatabase_Impl metricsDatabase_Impl = this.y;
                switch (i5) {
                    case 0:
                        return new ce4(metricsDatabase_Impl);
                    case 1:
                        return new uw3(metricsDatabase_Impl);
                    case 2:
                        return new mk6(metricsDatabase_Impl);
                    case 3:
                        return new vw0(metricsDatabase_Impl);
                    default:
                        return new kt6(metricsDatabase_Impl);
                }
            }
        });
        final int i5 = 4;
        this.r = new z47(new pj2(this) { // from class: ee4
            public final /* synthetic */ MetricsDatabase_Impl y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i6 = i5;
                MetricsDatabase_Impl metricsDatabase_Impl = this.y;
                switch (i6) {
                    case 0:
                        return new ce4(metricsDatabase_Impl);
                    case 1:
                        return new uw3(metricsDatabase_Impl);
                    case 2:
                        return new mk6(metricsDatabase_Impl);
                    case 3:
                        return new vw0(metricsDatabase_Impl);
                    default:
                        return new kt6(metricsDatabase_Impl);
                }
            }
        });
    }

    @Override // expo.modules.appmetrics.storage.MetricsDatabase
    public final kt6 A() {
        return (kt6) this.r.getValue();
    }

    public final List d(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    public final t83 e() {
        return new t83(this, new LinkedHashMap(), new LinkedHashMap(), new String[]{"metrics", "logs", "sessions", "crash_reports", "spans"});
    }

    public final kx f() {
        return new fe4(this);
    }

    public final Set l() {
        return new LinkedHashSet();
    }

    public final LinkedHashMap n() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        jz5 jz5Var = iz5.a;
        nh3 nh3VarB = jz5Var.b(ce4.class);
        dr1 dr1Var = dr1.x;
        linkedHashMap.put(nh3VarB, dr1Var);
        linkedHashMap.put(jz5Var.b(uw3.class), dr1Var);
        linkedHashMap.put(jz5Var.b(mk6.class), dr1Var);
        linkedHashMap.put(jz5Var.b(vw0.class), dr1Var);
        linkedHashMap.put(jz5Var.b(kt6.class), dr1Var);
        return linkedHashMap;
    }

    @Override // expo.modules.appmetrics.storage.MetricsDatabase
    public final vw0 w() {
        return (vw0) this.q.getValue();
    }

    @Override // expo.modules.appmetrics.storage.MetricsDatabase
    public final uw3 x() {
        return (uw3) this.o.getValue();
    }

    @Override // expo.modules.appmetrics.storage.MetricsDatabase
    public final ce4 y() {
        return (ce4) this.n.getValue();
    }

    @Override // expo.modules.appmetrics.storage.MetricsDatabase
    public final mk6 z() {
        return (mk6) this.p.getValue();
    }
}
