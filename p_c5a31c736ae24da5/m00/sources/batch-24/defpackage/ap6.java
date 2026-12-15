package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedList;
import me.leolin.shortcutbadger.impl.AdwHomeBadger;
import me.leolin.shortcutbadger.impl.ApexHomeBadger;
import me.leolin.shortcutbadger.impl.DefaultBadger;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import me.leolin.shortcutbadger.impl.NovaHomeBadger;
import me.leolin.shortcutbadger.impl.SonyHomeBadger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ap6 {
    public static final LinkedList a;
    public static lw b;
    public static ComponentName c;

    static {
        LinkedList linkedList = new LinkedList();
        a = linkedList;
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(DefaultBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(cm.class);
        linkedList.add(pv2.class);
        linkedList.add(jr4.class);
        linkedList.add(uc6.class);
        linkedList.add(s78.class);
        linkedList.add(a08.class);
        linkedList.add(r78.class);
        linkedList.add(nv1.class);
    }

    public static void a(Context context, int i) throws zo6 {
        lw lwVar;
        if (b == null) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                Log.e("ShortcutBadger", "Unable to find launch intent for package " + context.getPackageName());
                throw new zo6("No default launcher available");
            }
            c = launchIntentForPackage.getComponent();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
            while (it.hasNext()) {
                String str = it.next().activityInfo.packageName;
                Iterator it2 = a.iterator();
                while (it2.hasNext()) {
                    try {
                        lwVar = (lw) ((Class) it2.next()).newInstance();
                    } catch (Exception unused) {
                        lwVar = null;
                    }
                    if (lwVar != null && lwVar.a().contains(str)) {
                        b = lwVar;
                        break;
                    }
                }
                if (b != null) {
                    break;
                }
            }
            if (b == null) {
                String str2 = Build.MANUFACTURER;
                if (str2.equalsIgnoreCase("ZUK")) {
                    b = new s78();
                } else if (str2.equalsIgnoreCase("OPPO")) {
                    jr4 jr4Var = new jr4();
                    jr4Var.a = -1;
                    b = jr4Var;
                } else if (str2.equalsIgnoreCase("VIVO")) {
                    b = new a08();
                } else if (str2.equalsIgnoreCase("ZTE")) {
                    b = new r78();
                } else {
                    b = new DefaultBadger();
                }
            }
        }
        try {
            b.b(context, c, i);
        } catch (Exception e) {
            throw new zo6("Unable to execute badge", e);
        }
    }
}
