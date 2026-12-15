package defpackage;

import android.content.Context;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vo7 implements tr5 {
    public final /* synthetic */ Context a;

    public vo7(Context context) {
        this.a = context;
    }

    public final String a() {
        if (eo7.k().f()) {
            return eo7.k().a();
        }
        return null;
    }

    public final String b() {
        if (eo7.k().f()) {
            return eo7.k().b();
        }
        return null;
    }

    public final void c(rg1 rg1Var) {
        rg1Var.getClass();
        eo7.k().c(rg1Var);
    }

    public final void d(k50 k50Var) {
        eo7.k().d(k50Var);
    }

    public final void e(Exception exc, boolean z) {
        eo7.k().m(exc);
    }

    public final void f(Context context, ReactHostImpl reactHostImpl) {
        eo7.k().t(new WeakReference(reactHostImpl));
    }

    public final void g() {
        eo7.r(this.a, false);
    }
}
