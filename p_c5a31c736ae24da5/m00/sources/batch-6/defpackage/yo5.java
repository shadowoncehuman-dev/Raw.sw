package defpackage;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class yo5 implements QueueThreadExceptionHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ yo5(ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = reactHostImpl;
    }

    public Object a() {
        o77 o77VarW;
        int i = this.a;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                fa2 fa2Var = reactHostImpl.n;
                Executor executor = reactHostImpl.d;
                fa2Var.i("getOrCreateReactInstanceTask()", "Start");
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
                fa2Var.i("getJSBundleLoader()", null);
                reactHostImpl.f.getClass();
                try {
                    o77 o77Var = o77.g;
                    o77VarW = ra4.x(reactHostImpl.b.a());
                    break;
                } catch (Exception e) {
                    o77 o77Var2 = o77.g;
                    o77VarW = ra4.w(e);
                }
                o77 o77VarG = o77VarW.g(new ap5(reactHostImpl, 0), executor);
                o77VarG.a(new jp5(new i1(21, reactHostImpl)), reactHostImpl.e);
                return o77VarG.g(new bp5(0), xq7.b);
            default:
                reactHostImpl.n.i("getOrCreateReactInstanceTask()", "Creating BridgelessReactContext");
                return new k50(reactHostImpl.a, reactHostImpl);
        }
    }

    public void handleException(Exception exc) {
        AtomicInteger atomicInteger = ReactHostImpl.y;
        exc.getClass();
        this.b.g(exc);
    }
}
