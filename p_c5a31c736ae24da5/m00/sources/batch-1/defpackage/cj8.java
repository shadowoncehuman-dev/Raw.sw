package defpackage;

import android.os.Bundle;
import com.facebook.imageutils.JfifUtil;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cj8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ uq8 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ jj8 d;

    public /* synthetic */ cj8(jj8 jj8Var, uq8 uq8Var, Bundle bundle, int i) {
        this.a = i;
        this.b = uq8Var;
        this.c = bundle;
        this.d = jj8Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        int i = this.a;
        Bundle bundle = this.c;
        uq8 uq8Var = this.b;
        jj8 jj8Var = this.d;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                jj8Var.g.x();
                break;
            default:
                jj8Var.g.x();
                break;
        }
        return jj8Var.g.a0(bundle, uq8Var);
    }
}
