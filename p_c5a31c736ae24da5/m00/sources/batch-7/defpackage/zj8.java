package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zj8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ fl8 y;

    public /* synthetic */ zj8(fl8 fl8Var, int i) {
        this.x = i;
        this.y = fl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        fl8 fl8Var = this.y;
        switch (i) {
            case 0:
                fl8Var.D1();
                break;
            case 1:
                fv6 fv6Var = fl8Var.P;
                ni8 ni8Var = (ni8) fv6Var.x;
                ii8 ii8Var = ni8Var.D;
                fl8 fl8Var2 = ni8Var.J;
                ph8 ph8Var = ni8Var.B;
                ni8.g(ii8Var);
                ii8Var.f1();
                if (fv6Var.g()) {
                    if (fv6Var.f()) {
                        ni8.e(ph8Var);
                        ph8Var.U.B(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        ni8.f(fl8Var2);
                        fl8Var2.n1("auto", "_cmpx", bundle);
                    } else {
                        ni8.e(ph8Var);
                        cj2 cj2Var = ph8Var.U;
                        String strA = cj2Var.A();
                        if (TextUtils.isEmpty(strA)) {
                            yg8 yg8Var = ni8Var.C;
                            ni8.g(yg8Var);
                            yg8Var.E.b("Cache still valid but referrer not found");
                        } else {
                            long j = 3600000;
                            long jD = ph8Var.V.d() / 3600000;
                            Uri uri = Uri.parse(strA);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                                j = j;
                            }
                            ((Bundle) pair.second).putLong("_cc", (jD - 1) * j);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            ni8.f(fl8Var2);
                            fl8Var2.n1(str2, "_cmp", (Bundle) pair.second);
                        }
                        cj2Var.B(null);
                    }
                    ni8.e(ph8Var);
                    ph8Var.V.h(0L);
                    break;
                }
                break;
            case 2:
                fl8Var.f1();
                ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
                ph8 ph8Var2 = ni8Var2.B;
                yg8 yg8Var2 = ni8Var2.C;
                ni8.e(ph8Var2);
                jh8 jh8Var = ph8Var2.R;
                if (jh8Var.a()) {
                    ni8.g(yg8Var2);
                    yg8Var2.K.b("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    py6 py6Var = ph8Var2.S;
                    long jD2 = py6Var.d();
                    py6Var.h(1 + jD2);
                    if (jD2 >= 5) {
                        ni8.g(yg8Var2);
                        yg8Var2.G.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        jh8Var.b(true);
                    } else {
                        if (fl8Var.R == null) {
                            fl8Var.R = new bk8(fl8Var, ni8Var2, 3);
                        }
                        fl8Var.R.b(0L);
                    }
                }
                break;
            default:
                fl8Var.D1();
                break;
        }
    }
}
