package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import defpackage.zo6;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class NewHtcHomeBadger implements lw {
    public final List a() {
        return Collections.singletonList("com.htc.launcher");
    }

    public final void b(Context context, ComponentName componentName, int i) throws zo6 {
        boolean z;
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", componentName.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", componentName.getPackageName());
        intent2.putExtra("count", i);
        boolean z2 = false;
        try {
            oc8.D(context, intent);
            z = true;
        } catch (zo6 unused) {
            z = false;
        }
        try {
            oc8.D(context, intent2);
            z2 = true;
        } catch (zo6 unused2) {
        }
        if (z || z2) {
            return;
        }
        throw new zo6("unable to resolve intent: " + intent2.toString());
    }
}
