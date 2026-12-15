package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class z32 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Function1 y;

    public /* synthetic */ z32(int i, Function1 function1) {
        this.x = i;
        this.y = function1;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        Function1 function1 = this.y;
        switch (i) {
            case 0:
                Double d = (Double) obj;
                d.doubleValue();
                function1.invoke(d);
                break;
            default:
                new Handler(Looper.getMainLooper()).post(new j03(function1, 0, (Drawable) obj));
                break;
        }
        return Unit.INSTANCE;
    }
}
