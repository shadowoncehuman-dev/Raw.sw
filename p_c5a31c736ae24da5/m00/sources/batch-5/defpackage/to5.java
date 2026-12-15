package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class to5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ to5(ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = reactHostImpl;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                o77 o77Var = reactHostImpl.v;
                if (o77Var != null) {
                    return o77Var;
                }
                reactHostImpl.n.i("getOrCreateStartTask()", "Schedule");
                o77 o77VarB = reactHostImpl.m(0).b(new ap5(reactHostImpl, 1), reactHostImpl.d);
                reactHostImpl.v = o77VarB;
                return o77VarB;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                return reactHostImpl.m(0);
        }
    }
}
