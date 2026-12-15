package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fv6 implements y6, xw4, op8 {
    public Object x;

    public /* synthetic */ fv6(Object obj) {
        this.x = obj;
    }

    public void a() {
        hz6 hz6Var = (hz6) this.x;
        cj2 cj2Var = hz6Var.J;
        if (cj2Var == null) {
            t73.J("procedureContext");
            throw null;
        }
        cj2Var.t(new lp7(16, qp7.z));
        cj2 cj2Var2 = hz6Var.J;
        if (cj2Var2 != null) {
            cj2Var2.s();
        } else {
            t73.J("procedureContext");
            throw null;
        }
    }

    public void b(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        fl8 fl8Var = (fl8) this.x;
        if (zIsEmpty) {
            ((ni8) ((ko8) fl8Var).y).H.getClass();
            fl8Var.l1("auto", "_err", bundle, true, true, System.currentTimeMillis());
        } else {
            fl8Var.getClass();
            a66.m("Unexpected call on client side");
        }
    }

    public void c(zj4 zj4Var) {
        ko8 cp7Var;
        ko8 bp7Var;
        if (zj4Var instanceof wu3) {
            bp7Var = new bp7();
        } else {
            if (zj4Var instanceof yu3) {
                cp7Var = new dp7(((yu3) zj4Var).e);
            } else {
                if (!(zj4Var instanceof xu3)) {
                    c82.b();
                    return;
                }
                cp7Var = new cp7(((xu3) zj4Var).e);
            }
            bp7Var = cp7Var;
        }
        cj2 cj2Var = ((hz6) this.x).J;
        if (cj2Var != null) {
            cj2Var.t(bp7Var);
        } else {
            t73.J("procedureContext");
            throw null;
        }
    }

    public void d(av3 av3Var, rn7 rn7Var, Exception exc) {
        hz6 hz6Var = (hz6) this.x;
        ax5 ax5Var = hz6Var.G;
        int iOrdinal = av3Var.ordinal();
        nt1 nt1Var = nt1.x;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                hz6Var.N = nt1Var;
                ax5Var.c("UpdatesController onBackgroundUpdateFinished: No update available", ho7.NoUpdatesAvailable, null, null);
                cj2 cj2Var = hz6Var.J;
                if (cj2Var == null) {
                    t73.J("procedureContext");
                    throw null;
                }
                if (cj2Var.k() == sp7.z) {
                    cj2 cj2Var2 = hz6Var.J;
                    if (cj2Var2 == null) {
                        t73.J("procedureContext");
                        throw null;
                    }
                    cj2Var2.t(new gp7());
                }
            } else {
                if (iOrdinal != 2) {
                    c82.b();
                    return;
                }
                if (rn7Var == null) {
                    p70.g("Background update with error status must have a nonnull update object");
                    return;
                }
                hz6Var.N = nt1.z;
                ax5Var.c("UpdatesController onBackgroundUpdateFinished: Update available", ho7.None, null, null);
                cj2 cj2Var3 = hz6Var.J;
                if (cj2Var3 == null) {
                    t73.J("procedureContext");
                    throw null;
                }
                cj2Var3.t(new ip7(rn7Var.e));
            }
        } else {
            if (exc == null) {
                p70.g("Background update with error status must have a nonnull exception object");
                return;
            }
            ax5Var.b("UpdatesController onBackgroundUpdateFinished", exc, ho7.Unknown, null);
            hz6Var.N = nt1Var;
            cj2 cj2Var4 = hz6Var.J;
            if (cj2Var4 == null) {
                t73.J("procedureContext");
                throw null;
            }
            int iOrdinal2 = cj2Var4.k().ordinal();
            if (iOrdinal2 != 0) {
                cj2 cj2Var5 = hz6Var.J;
                if (iOrdinal2 != 1) {
                    if (cj2Var5 == null) {
                        t73.J("procedureContext");
                        throw null;
                    }
                    cj2Var5.t(new jp7(qs5.A(exc)));
                } else {
                    if (cj2Var5 == null) {
                        t73.J("procedureContext");
                        throw null;
                    }
                    cj2Var5.t(new ep7(qs5.A(exc)));
                }
            } else {
                cj2 cj2Var6 = hz6Var.J;
                if (cj2Var6 == null) {
                    t73.J("procedureContext");
                    throw null;
                }
                cj2Var6.t(new fp7());
                cj2 cj2Var7 = hz6Var.J;
                if (cj2Var7 == null) {
                    t73.J("procedureContext");
                    throw null;
                }
                cj2Var7.t(new jp7(qs5.A(exc)));
            }
        }
        hz6Var.M.b(hz6Var.N);
    }

    public void e(String str, Bundle bundle) {
        String string;
        ni8 ni8Var = (ni8) this.x;
        ii8 ii8Var = ni8Var.D;
        ph8 ph8Var = ni8Var.B;
        ni8.g(ii8Var);
        ii8Var.f1();
        if (ni8Var.a()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ni8.e(ph8Var);
        ph8Var.U.B(string);
        py6 py6Var = ph8Var.V;
        ni8Var.H.getClass();
        py6Var.h(System.currentTimeMillis());
    }

    public boolean f() {
        if (!g()) {
            return false;
        }
        ni8 ni8Var = (ni8) this.x;
        ni8Var.H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ph8 ph8Var = ni8Var.B;
        ni8.e(ph8Var);
        return jCurrentTimeMillis - ph8Var.V.d() > ni8Var.A.n1(null, xf8.j0);
    }

    public boolean g() {
        ph8 ph8Var = ((ni8) this.x).B;
        ni8.e(ph8Var);
        return ph8Var.V.d() > 0;
    }

    public void onComplete(p77 p77Var) {
        ((CountDownLatch) this.x).countDown();
    }
}
