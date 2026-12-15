package defpackage;

import android.content.Context;
import com.facebook.react.runtime.ReactHostImpl;
import com.testranker.android.MainActivity;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uo7 implements cn5 {
    public final so7 a(MainActivity mainActivity, so5 so5Var) {
        mainActivity.getClass();
        so5Var.getClass();
        Context applicationContext = mainActivity.getApplicationContext();
        rg1 rg1Var = ((ReactHostImpl) so5Var).f;
        boolean zB = rg1Var != null ? rg1Var.b() : false;
        if (zB) {
            return null;
        }
        return new so7(this, applicationContext, zB);
    }
}
