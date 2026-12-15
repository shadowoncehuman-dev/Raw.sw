package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oa1 implements jw5 {
    public final Context x;
    public final sw y;
    public final int z;

    public oa1(Context context, int i) {
        this.x = context;
        this.z = i;
        sw swVar = new sw(0, (byte) 0);
        this.y = swVar;
        swVar.D(context.getApplicationInfo().sourceDir);
    }

    public sw a() {
        Context context = this.x;
        sw swVar = this.y;
        oa1 oa1Var = new oa1(context, swVar);
        be1 be1Var = new be1(context, 8, swVar);
        bj4 bj4Var = new bj4(11);
        vf0 vf0Var = new vf0(context);
        fa2 fa2Var = new fa2();
        fa2Var.x = this.z;
        return new sw(4, new jw5[]{oa1Var, be1Var, bj4Var, vf0Var, fa2Var, new v60(17), new bj4(5), new bj4(11)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        int i;
        sw swVar = this.y;
        Context context = this.x;
        String str = context.getApplicationInfo().sourceDir;
        if (new File(str).exists() && swVar.D(str)) {
            for (int i2 = 0; i2 < ks6VarArr.length; i2++) {
                Object[] objArr = ks6VarArr[i2];
                if (objArr instanceof iw5) {
                    ks6VarArr[i2] = ((iw5) objArr).a(context);
                }
            }
            return true;
        }
        int i3 = this.z;
        synchronized (swVar) {
            i = swVar.y;
        }
        if (i3 == i) {
            return false;
        }
        Log.w("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }

    public oa1(Context context, sw swVar) {
        int i;
        this.x = context;
        this.y = swVar;
        synchronized (swVar) {
            i = swVar.y;
        }
        this.z = i;
    }
}
