package defpackage;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z64 extends y64 {
    @Override // defpackage.y64
    public final y74 b() {
        MediaSessionManager.RemoteUserInfo remoteUserInfoG = vv3.g(this.a);
        y74 y74Var = new y74();
        String strN = vv3.n(remoteUserInfoG);
        if (strN == null) {
            of7.p("package shouldn't be null");
            return null;
        }
        if (TextUtils.isEmpty(strN)) {
            p70.s("packageName should be nonempty");
            return null;
        }
        y74Var.a = new z74(vv3.C(remoteUserInfoG), vv3.b(remoteUserInfoG), vv3.x(remoteUserInfoG));
        return y74Var;
    }

    @Override // defpackage.y64
    public final void c(y74 y74Var) {
    }
}
