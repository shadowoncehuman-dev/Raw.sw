package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pn4 extends lr0 {
    public final ConnectivityManager f;
    public final km4 g;

    public pn4(Context context, fk6 fk6Var) {
        super(context, fk6Var);
        Object systemService = ((lr0) this).b.getSystemService("connectivity");
        systemService.getClass();
        this.f = (ConnectivityManager) systemService;
        this.g = new km4(2, this);
    }

    public final Object a() {
        return qn4.a(this.f);
    }

    public final void c() {
        try {
            fa2.m().a(qn4.a, "Registering network callback");
            im4.a(this.f, this.g);
        } catch (IllegalArgumentException e) {
            fa2.m().l(qn4.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            fa2.m().l(qn4.a, "Received exception while registering network callback", e2);
        }
    }

    public final void d() {
        try {
            fa2.m().a(qn4.a, "Unregistering network callback");
            gm4.c(this.f, this.g);
        } catch (IllegalArgumentException e) {
            fa2.m().l(qn4.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            fa2.m().l(qn4.a, "Received exception while unregistering network callback", e2);
        }
    }
}
