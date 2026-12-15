package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class r67 implements Function1 {
    public final /* synthetic */ f67 A;
    public final /* synthetic */ q67 x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ boolean z;

    public /* synthetic */ r67(q67 q67Var, boolean z, boolean z2, f67 f67Var) {
        this.x = q67Var;
        this.y = z;
        this.z = z2;
        this.A = f67Var;
    }

    public final Object invoke(Object obj) {
        m67 m67Var = (m67) obj;
        m67Var.getClass();
        q67 q67Var = this.x;
        q67Var.getClass();
        n67 eventEmitter$react_native_screens_release = m67Var.getEventEmitter$react_native_screens_release();
        String str = q67Var.a;
        int i = q67Var.b;
        eventEmitter$react_native_screens_release.getClass();
        str.getClass();
        ((EventDispatcher) ((kx) eventEmitter$react_native_screens_release).c).e(new o67(t73.r((ReactContext) ((kx) eventEmitter$react_native_screens_release).b), ((kx) eventEmitter$react_native_screens_release).a, str, i, this.y, this.z, this.A));
        return Unit.INSTANCE;
    }
}
