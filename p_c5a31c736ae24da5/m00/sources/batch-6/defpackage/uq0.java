package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uq0 extends go3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uq0(Object obj, int i, Object obj2) {
        super(0);
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                lr0 lr0Var = ((wq0) this.y).a;
                vq0 vq0Var = (vq0) this.z;
                lr0Var.getClass();
                synchronized (lr0Var.c) {
                    if (lr0Var.d.remove(vq0Var) && lr0Var.d.isEmpty()) {
                        lr0Var.d();
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 1:
                return new File(((Context) this.y).getApplicationContext().getFilesDir(), "datastore/".concat(((jn4) this.z).a.concat(".preferences_pb")));
            default:
                SharedPreferences sharedPreferences = ((Context) this.y).getSharedPreferences((String) this.z, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
