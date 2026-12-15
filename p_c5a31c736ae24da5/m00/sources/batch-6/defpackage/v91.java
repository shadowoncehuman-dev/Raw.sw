package defpackage;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v91 implements br3 {
    public final /* synthetic */ int x = 0;
    public final Object y;
    public final Object z;

    public v91(fr3 fr3Var) {
        this.y = fr3Var;
        ii0 ii0Var = ii0.c;
        Class<?> cls = fr3Var.getClass();
        gi0 gi0Var = (gi0) ii0Var.a.get(cls);
        this.z = gi0Var == null ? ii0Var.a(cls, null) : gi0Var;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        int i = this.x;
        Object obj = this.y;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) obj;
                switch (u91.a[uq3Var.ordinal()]) {
                    case 1:
                        defaultLifecycleObserver.onCreate(gr3Var);
                        break;
                    case 2:
                        defaultLifecycleObserver.onStart(gr3Var);
                        break;
                    case 3:
                        defaultLifecycleObserver.onResume(gr3Var);
                        break;
                    case 4:
                        defaultLifecycleObserver.onPause(gr3Var);
                        break;
                    case 5:
                        defaultLifecycleObserver.onStop(gr3Var);
                        break;
                    case 6:
                        defaultLifecycleObserver.onDestroy(gr3Var);
                        break;
                    case 7:
                        p70.s("ON_ANY must not been send by anybody");
                        break;
                    default:
                        c82.b();
                        break;
                }
                br3 br3Var = (br3) obj2;
                if (br3Var != null) {
                    br3Var.e(gr3Var, uq3Var);
                }
                break;
            case 1:
                if (uq3Var == uq3.ON_START) {
                    ((ir3) obj).f(this);
                    ((d74) obj2).b0();
                }
                break;
            default:
                HashMap map = ((gi0) obj2).a;
                gi0.a((List) map.get(uq3Var), gr3Var, uq3Var, obj);
                gi0.a((List) map.get(uq3.ON_ANY), gr3Var, uq3Var, obj);
                break;
        }
    }

    public v91(DefaultLifecycleObserver defaultLifecycleObserver, br3 br3Var) {
        defaultLifecycleObserver.getClass();
        this.y = defaultLifecycleObserver;
        this.z = br3Var;
    }

    public v91(ir3 ir3Var, d74 d74Var) {
        this.y = ir3Var;
        this.z = d74Var;
    }
}
