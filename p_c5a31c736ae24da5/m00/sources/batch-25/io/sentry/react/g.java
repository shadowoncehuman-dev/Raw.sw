package io.sentry.react;

import io.sentry.c6;
import io.sentry.e1;
import io.sentry.h4;
import io.sentry.l0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class g implements h4, c6 {
    public final /* synthetic */ int x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    public /* synthetic */ g(String str, int i, String str2) {
        this.x = i;
        this.y = str;
        this.z = str2;
    }

    public io.sentry.g e(io.sentry.g gVar, l0 l0Var) {
        String str = this.y;
        String str2 = this.z;
        Object obj = gVar.C.get("url");
        String str3 = obj instanceof String ? (String) obj : "";
        if ("http".equals(gVar.B)) {
            if (str != null && str3.startsWith(str)) {
                return null;
            }
            if (str2 != null && str3.startsWith(str2)) {
                return null;
            }
        }
        return gVar;
    }

    public void l(e1 e1Var) {
        int i = this.x;
        String str = this.z;
        String str2 = this.y;
        switch (i) {
            case 0:
                e1Var.j(str2, str);
                break;
            case 1:
                e1Var.z(str, str2);
                break;
            default:
                e1Var.p(str2, str);
                break;
        }
    }
}
