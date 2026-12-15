package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import expo.modules.notifications.permissions.NotificationPermissionsModule;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class mq4 implements u25 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ cd5 c;

    public /* synthetic */ mq4(cd5 cd5Var, WeakReference weakReference, n13 n13Var) {
        this.a = 2;
        this.c = cd5Var;
        this.b = weakReference;
    }

    @Override // defpackage.u25
    public final void a(HashMap map) {
        boolean z;
        boolean z2;
        int i = this.a;
        Object obj = this.b;
        cd5 cd5Var = this.c;
        switch (i) {
            case 0:
                NotificationPermissionsModule.a((NotificationPermissionsModule) obj, cd5Var, map);
                break;
            case 1:
                NotificationPermissionsModule.b((NotificationPermissionsModule) obj, cd5Var, map);
                break;
            default:
                WeakReference weakReference = (WeakReference) obj;
                boolean z3 = false;
                if (map.isEmpty()) {
                    z = true;
                } else {
                    Iterator it = map.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                        } else if (((t25) ((Map.Entry) it.next()).getValue()).a != 1) {
                            z = false;
                        }
                    }
                }
                if (map.isEmpty()) {
                    z2 = false;
                } else {
                    if (!map.isEmpty()) {
                        Iterator it2 = map.entrySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((t25) ((Map.Entry) it2.next()).getValue()).a != 3) {
                                    z2 = false;
                                }
                            }
                        }
                    }
                    z2 = true;
                }
                if (map.isEmpty()) {
                    z3 = true;
                } else {
                    Iterator it3 = map.entrySet().iterator();
                    do {
                        if (!it3.hasNext()) {
                            z3 = true;
                        }
                    } while (((t25) ((Map.Entry) it3.next()).getValue()).b);
                }
                Bundle bundle = new Bundle();
                bundle.putString("expires", "never");
                bundle.putString("status", z ? "granted" : z2 ? "denied" : "undetermined");
                bundle.putBoolean("canAskAgain", z3);
                bundle.putBoolean("granted", z);
                if (z) {
                    bundle.putString("accessPrivileges", "all");
                    cd5Var.resolve(bundle);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    Context context = (Context) weakReference.get();
                    if (context != null) {
                        if (lq7.n(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                            bundle.putBoolean("granted", true);
                            bundle.putBoolean("canAskAgain", true);
                            bundle.putString("status", "granted");
                            bundle.putString("accessPrivileges", "limited");
                        } else {
                            bundle.putString("accessPrivileges", "none");
                        }
                        cd5Var.resolve(bundle);
                    } else {
                        cd5Var.g(new yv1());
                    }
                } else {
                    bundle.putString("accessPrivileges", "none");
                    cd5Var.resolve(bundle);
                }
                break;
        }
    }

    public /* synthetic */ mq4(NotificationPermissionsModule notificationPermissionsModule, cd5 cd5Var, int i) {
        this.a = i;
        this.b = notificationPermissionsModule;
        this.c = cd5Var;
    }
}
