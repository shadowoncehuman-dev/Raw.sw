package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l11 {
    public Context a;

    public m11 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        m11 m11Var = new m11();
        m11Var.x = al1.a(eo7.c);
        rr5 rr5Var = new rr5(20, context);
        m11Var.y = rr5Var;
        m11Var.z = al1.a(new ba5(rr5Var, new no2(rr5Var)));
        rr5 rr5Var2 = m11Var.y;
        m11Var.A = new j18(29, rr5Var2);
        Provider providerA = al1.a(new pm4(13, rr5Var2));
        m11Var.B = providerA;
        Provider providerA2 = al1.a(new d68(m11Var.A, 27, providerA));
        m11Var.C = providerA2;
        xe4 xe4Var = new xe4(6);
        rr5 rr5Var3 = m11Var.y;
        zu4 zu4Var = new zu4(rr5Var3, providerA2, xe4Var, 6);
        Provider provider = m11Var.x;
        Provider provider2 = m11Var.z;
        m11Var.D = al1.a(new zu4(new nc1(provider, provider2, zu4Var, providerA2, providerA2, 3), new bo0(rr5Var3, provider2, providerA2, zu4Var, provider, providerA2, providerA2), new r57(provider, providerA2, zu4Var, providerA2, 24), 10));
        return m11Var;
    }

    public ApplicationInfo b(int i, String str) {
        return this.a.getPackageManager().getApplicationInfo(str, i);
    }

    public PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public boolean d() {
        String nameForUid;
        Context context = this.a;
        if (Binder.getCallingUid() == Process.myUid()) {
            return u53.t(context);
        }
        if (!v05.S() || (nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return context.getPackageManager().isInstantApp(nameForUid);
    }
}
