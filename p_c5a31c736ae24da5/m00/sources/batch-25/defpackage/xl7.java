package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class xl7 implements Callable {
    public final /* synthetic */ yl7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ xl7(yl7 yl7Var, long j) {
        this.a = yl7Var;
        this.b = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        hf8 hf8Var = FirebaseAnalytics.getInstance(this.a.a).a;
        hf8Var.getClass();
        hf8Var.a(new te8(hf8Var, this.b));
        return null;
    }
}
