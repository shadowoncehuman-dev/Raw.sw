package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class rh implements br3 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ rh(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public final void e(gr3 gr3Var, uq3 uq3Var) {
        Integer num;
        int i = this.x;
        Object obj = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                yh yhVar = (yh) obj2;
                HashMap map = (HashMap) yhVar.f;
                Bundle bundle = (Bundle) yhVar.i;
                String str = (String) obj;
                int i2 = wh.a[uq3Var.ordinal()];
                if (i2 == 1) {
                    uh uhVar = (uh) map.get(str);
                    if (uhVar != null) {
                        h7 h7Var = (h7) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(str, h7.class) : bundle.getParcelable(str));
                        if (h7Var != null) {
                            bundle.remove(str);
                            Object obj3 = ((HashMap) yhVar.g).get(str);
                            obj3.getClass();
                            Serializable serializable = (Serializable) obj3;
                            Object objB = uhVar.c.b(serializable, h7Var.x, h7Var.y);
                            i7 i7Var = uhVar.b;
                            if (i7Var == null) {
                                uhVar.a.i(serializable, objB);
                            } else {
                                i7Var.h(objB);
                            }
                        }
                        break;
                    }
                } else if (i2 == 2) {
                    HashMap map2 = (HashMap) yhVar.e;
                    if (!((ArrayList) yhVar.h).contains(str) && (num = (Integer) ((HashMap) yhVar.d).remove(str)) != null) {
                    }
                    map.remove(str);
                    if (bundle.containsKey(str)) {
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + " : " + (Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(str, h7.class) : bundle.getParcelable(str)));
                        bundle.remove(str);
                    }
                    vh vhVar = (vh) map2.get(str);
                    if (vhVar != null) {
                        ArrayList arrayList = vhVar.b;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            vhVar.a.f((br3) it.next());
                        }
                        arrayList.clear();
                    }
                    break;
                }
                break;
            default:
                tw4 tw4Var = (tw4) obj2;
                un0 un0Var = (un0) obj;
                if (uq3Var == uq3.ON_CREATE) {
                    tw4Var.e = r5.a(un0Var);
                    tw4Var.e(tw4Var.g);
                }
                break;
        }
    }
}
