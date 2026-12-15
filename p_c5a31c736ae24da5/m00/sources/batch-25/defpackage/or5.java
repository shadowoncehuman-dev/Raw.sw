package defpackage;

import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingModule;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class or5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Boolean b;

    public /* synthetic */ or5(Boolean bool, int i) {
        this.a = i;
        this.b = bool;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Boolean bool = this.b;
        switch (i) {
            case 0:
                return ReactNativeFirebaseMessagingModule.n(bool);
            case 1:
                return ReactNativeFirebaseMessagingModule.i(bool);
            default:
                return ReactNativeFirebaseMessagingModule.k(bool);
        }
    }
}
