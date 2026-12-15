package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class lz0 implements cs0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lz0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void apply(Object obj) {
        pz0 pz0Var;
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Uri uri = (Uri) obj2;
                pz0 pz0Var2 = (pz0) obj;
                if (pz0Var2 != null) {
                    Bundle bundle = new Bundle();
                    try {
                        ((wv2) pz0Var2.a).a(pz0Var2.b, uri, bundle);
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                break;
            default:
                oz0 oz0Var = (oz0) obj;
                oz0Var.getClass();
                d68 d68Var = ((mz0) obj2).B;
                yv2 yv2Var = oz0Var.a;
                jz0 jz0Var = new jz0();
                jz0Var.attachInterface(jz0Var, vv2.a);
                new Handler(Looper.getMainLooper());
                try {
                    if (((wv2) yv2Var).e(jz0Var)) {
                        pz0Var = new pz0(yv2Var, jz0Var);
                    } else {
                        pz0Var = null;
                    }
                } catch (RemoteException unused2) {
                }
                d68Var.z = pz0Var;
                LinkedList linkedList = (LinkedList) d68Var.y;
                if (pz0Var != null) {
                    for (cs0 cs0Var = (cs0) linkedList.poll(); cs0Var != null; cs0Var = (cs0) linkedList.poll()) {
                        cs0Var.apply(d68Var.z);
                    }
                    break;
                }
                break;
        }
    }
}
