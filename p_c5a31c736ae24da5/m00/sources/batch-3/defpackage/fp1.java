package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.react.modules.statusbar.StatusBarModule;
import expo.modules.notifications.service.NotificationsService;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fp1 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ Activity y;
    public final /* synthetic */ String z;

    public /* synthetic */ fp1(Activity activity, String str, int i) {
        this.x = i;
        this.y = activity;
        this.z = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qx4 j48Var;
        int i = this.x;
        boolean zB = true;
        String str = this.z;
        Activity activity = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                LinkedHashMap linkedHashMap = hp1.a;
                Window window = activity.getWindow();
                window.getClass();
                o66 o66VarA = hp1.a(window);
                if (str.equals("light-content")) {
                    zB = false;
                } else if (!str.equals("dark-content")) {
                    zB = hp1.b(activity);
                }
                ((qx4) o66VarA.y).K(zB);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                LinkedHashMap linkedHashMap2 = hp1.a;
                Window window2 = activity.getWindow();
                window2.getClass();
                o66 o66VarA2 = hp1.a(window2);
                if (str.equals("light-content")) {
                    zB = false;
                } else if (!str.equals("dark-content")) {
                    zB = hp1.b(activity);
                }
                o66VarA2.d(zB);
                break;
            case 2:
                View decorView = activity.getWindow().getDecorView();
                decorView.getClass();
                Window window3 = activity.getWindow();
                d66 d66Var = new d66(decorView);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    j48Var = new l48(window3, d66Var);
                } else if (i2 >= 30) {
                    j48Var = new k48(window3, d66Var);
                } else {
                    j48Var = i2 >= 26 ? new j48(window3, d66Var) : new i48(window3, d66Var);
                }
                j48Var.K(str.equals("dark"));
                break;
            default:
                StatusBarModule.a(activity, str);
                break;
        }
    }
}
