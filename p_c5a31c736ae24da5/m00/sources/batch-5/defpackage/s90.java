package defpackage;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s90 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ dk2 z;

    public /* synthetic */ s90(dk2 dk2Var, int i, int i2) {
        this.x = i2;
        this.z = dk2Var;
        this.y = i;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        int i2 = this.y;
        dk2 dk2Var = this.z;
        switch (i) {
            case 0:
                View view = (View) obj;
                view.getClass();
                ((gl2) dk2Var).g(view, Integer.valueOf(i2), obj2);
                break;
            default:
                View view2 = (View) obj;
                view2.getClass();
                ((gl2) dk2Var).g(view2, Integer.valueOf(i2), obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
