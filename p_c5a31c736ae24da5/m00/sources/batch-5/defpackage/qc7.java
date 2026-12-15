package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qc7 {
    public static WeakReference b;
    public nc1 a;

    public final synchronized pc7 a() {
        String str;
        pc7 pc7Var;
        nc1 nc1Var = this.a;
        synchronized (((ArrayDeque) nc1Var.B)) {
            str = (String) ((ArrayDeque) nc1Var.B).peek();
        }
        Pattern pattern = pc7.d;
        pc7Var = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                pc7Var = new pc7(strArrSplit[0], strArrSplit[1]);
            }
        }
        return pc7Var;
    }
}
