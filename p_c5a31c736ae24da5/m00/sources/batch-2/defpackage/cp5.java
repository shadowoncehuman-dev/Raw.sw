package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cp5 implements Function1 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Callback B;
    public final /* synthetic */ ReactHostImpl x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    public /* synthetic */ cp5(ReactHostImpl reactHostImpl, String str, int i, String str2, Callback callback) {
        this.x = reactHostImpl;
        this.y = str;
        this.z = i;
        this.A = str2;
        this.B = callback;
    }

    public final Object invoke(Object obj) {
        ReactInstance reactInstance = (ReactInstance) obj;
        AtomicInteger atomicInteger = ReactHostImpl.y;
        reactInstance.getClass();
        this.x.n.i(this.y, "Execute");
        reactInstance.f(this.z, this.A);
        this.B.invoke(new Object[0]);
        return Unit.INSTANCE;
    }
}
