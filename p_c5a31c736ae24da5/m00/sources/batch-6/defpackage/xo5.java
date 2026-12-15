package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class xo5 implements pt0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ String c;

    public /* synthetic */ xo5(ReactHostImpl reactHostImpl, String str, Exception exc) {
        this.a = 2;
        this.b = reactHostImpl;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048 */
    public final Object a(o77 o77Var) {
        int i = this.a;
        String str = this.c;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                if (o77Var.f()) {
                    Exception excC = o77Var.c();
                    if (excC == null) {
                        a66.m("Required value was null.");
                        return null;
                    }
                    reactHostImpl.i("getOrCreateReloadTask()", pa3.l("Error during reload. ReactInstance task faulted. Fault reason: ", excC.getMessage(), ". Reload reason: ", str), o77Var.c());
                }
                if (o77Var.e()) {
                    reactHostImpl.i("getOrCreateReloadTask()", "Error during reload. ReactInstance task cancelled. Reload reason: ".concat(str), null);
                }
                reactHostImpl.n.i("getOrCreateReloadTask()", "Resetting reload task ref");
                reactHostImpl.w = null;
                return o77Var;
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.y;
                if (o77Var.f()) {
                    Exception excC2 = o77Var.c();
                    if (excC2 != null) {
                        reactHostImpl.i("getOrCreateDestroyTask()", pa3.l("React destruction failed. ReactInstance task faulted. Fault reason: ", excC2.getMessage(), ". Destroy reason: ", str), o77Var.c());
                        if (o77Var.e()) {
                            reactHostImpl.i("getOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: ".concat(str), null);
                        }
                    } else {
                        a66.m("Required value was null.");
                    }
                } else if (o77Var.e()) {
                    reactHostImpl.i("getOrCreateDestroyTask()", "React destruction failed. ReactInstance task cancelled. Destroy reason: ".concat(str), null);
                }
                return null;
            case 2:
                AtomicInteger atomicInteger3 = ReactHostImpl.y;
                return reactHostImpl.e(str);
            default:
                AtomicInteger atomicInteger4 = ReactHostImpl.y;
                return reactHostImpl.f(str);
        }
    }

    public /* synthetic */ xo5(ReactHostImpl reactHostImpl, String str, int i) {
        this.a = i;
        this.b = reactHostImpl;
        this.c = str;
    }
}
