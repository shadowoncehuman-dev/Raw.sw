package defpackage;

import com.facebook.imageutils.JfifUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bd5 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ dc6 y;

    public /* synthetic */ bd5(dc6 dc6Var, int i) {
        this.x = i;
        this.y = dc6Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        dc6 dc6Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                dc6Var.resumeWith(obj);
                break;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                dc6Var.resumeWith(new z46(th));
                break;
        }
        return Unit.INSTANCE;
    }
}
