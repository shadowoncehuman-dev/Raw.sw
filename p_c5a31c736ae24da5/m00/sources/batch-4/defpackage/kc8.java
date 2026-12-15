package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kc8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ FirebaseAnalytics b;

    public /* synthetic */ kc8(FirebaseAnalytics firebaseAnalytics, int i) {
        this.a = i;
        this.b = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        FirebaseAnalytics firebaseAnalytics = this.b;
        switch (i) {
            case 0:
                hf8 hf8Var = firebaseAnalytics.a;
                hf8Var.getClass();
                pd8 pd8Var = new pd8();
                hf8Var.a(new we8(hf8Var, pd8Var, 5));
                return pd8Var.e(120000L);
            default:
                hf8 hf8Var2 = firebaseAnalytics.a;
                hf8Var2.getClass();
                pd8 pd8Var2 = new pd8();
                hf8Var2.a(new we8(hf8Var2, pd8Var2, 6));
                return (Long) pd8.I(pd8Var2.f(120000L), Long.class);
        }
    }
}
