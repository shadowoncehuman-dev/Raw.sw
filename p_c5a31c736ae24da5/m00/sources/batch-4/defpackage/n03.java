package defpackage;

import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.image.ImageLoaderModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n03 extends ex {
    public final /* synthetic */ ImageLoaderModule a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Promise c;

    public n03(ImageLoaderModule imageLoaderModule, int i, Promise promise) {
        this.a = imageLoaderModule;
        this.b = i;
        this.c = promise;
    }

    public final void e(v21 v21Var) {
        try {
            ImageLoaderModule.access$removeRequest(this.a, this.b);
            this.c.reject("E_PREFETCH_FAILURE", ((n1) v21Var).d());
        } finally {
            v21Var.close();
        }
    }

    public final void f(n1 n1Var) {
        Promise promise = this.c;
        try {
            if (n1Var.g()) {
                ImageLoaderModule.access$removeRequest(this.a, this.b);
                promise.resolve(Boolean.TRUE);
            }
        } catch (Exception e) {
            promise.reject("E_PREFETCH_FAILURE", e);
        } finally {
            n1Var.close();
        }
    }
}
