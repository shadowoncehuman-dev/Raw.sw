package defpackage;

import expo.modules.notifications.service.NotificationsService;
import io.sentry.a2;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fs3 implements Iterator {
    public final /* synthetic */ is3 A;
    public final /* synthetic */ int B;
    public hs3 x;
    public hs3 y = null;
    public int z;

    public fs3(is3 is3Var, int i) {
        this.B = i;
        this.A = is3Var;
        this.x = is3Var.C.A;
        this.z = is3Var.B;
    }

    public final Object a() {
        return b();
    }

    public final hs3 b() {
        hs3 hs3Var = this.x;
        is3 is3Var = this.A;
        if (hs3Var == is3Var.C) {
            of7.c();
            return null;
        }
        if (is3Var.B != this.z) {
            throw new ConcurrentModificationException();
        }
        this.x = hs3Var.A;
        this.y = hs3Var;
        return hs3Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.x != this.A.C;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.B) {
            case NotificationsService.ERROR_CODE /* 1 */:
                return b().C;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        hs3 hs3Var = this.y;
        if (hs3Var == null) {
            a2.f();
            return;
        }
        is3 is3Var = this.A;
        is3Var.c(hs3Var, true);
        this.y = null;
        this.z = is3Var.B;
    }
}
