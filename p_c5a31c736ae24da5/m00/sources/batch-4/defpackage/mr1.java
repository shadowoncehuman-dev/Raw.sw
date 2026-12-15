package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mr1 implements ko3, jb0 {
    public final /* synthetic */ xc0 x;

    public /* synthetic */ mr1(xc0 xc0Var) {
        this.x = xc0Var;
    }

    @Override // defpackage.ko3
    public void a(Exception exc) {
        CodedException unexpectedException;
        CodedException codedException;
        if (exc instanceof CodedException) {
            codedException = (CodedException) exc;
        } else {
            if (exc instanceof ok0) {
                ok0 ok0Var = (ok0) exc;
                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
            } else {
                unexpectedException = new UnexpectedException(exc);
            }
            codedException = unexpectedException;
        }
        this.x.resumeWith(new z46(codedException));
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        xc0 xc0Var = this.x;
        if (xc0Var.t() instanceof ad0) {
            return;
        }
        xc0Var.resumeWith(new z46(iOException));
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        this.x.resumeWith(m46Var);
    }

    @Override // defpackage.ko3
    public void onSuccess() {
        this.x.resumeWith(Unit.INSTANCE);
    }
}
