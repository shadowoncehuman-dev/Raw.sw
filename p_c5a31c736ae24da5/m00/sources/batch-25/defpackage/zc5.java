package defpackage;

import io.github.expo.modules.v2.async.Promise;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class zc5 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Promise y;

    public /* synthetic */ zc5(Promise promise, int i) {
        this.x = i;
        this.y = promise;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        Promise promise = this.y;
        switch (i) {
            case 0:
                return Promise.a(promise, obj);
            default:
                return Promise.b(promise, (Throwable) obj);
        }
    }
}
