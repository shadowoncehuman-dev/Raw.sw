package defpackage;

import android.content.pm.FeatureInfo;
import android.os.Build;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zg1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bh1 y;

    public /* synthetic */ zg1(bh1 bh1Var, int i) {
        this.x = i;
        this.y = bh1Var;
    }

    public final Object invoke(Object obj) throws re4 {
        int i = this.x;
        boolean zV = false;
        bh1 bh1Var = this.y;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                return Integer.valueOf(lp1.l(bh1Var.a()).x);
            case 1:
                ((Object[]) obj).getClass();
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        zV = ja1.v(bh1Var.a().getApplicationContext().getPackageManager());
                    } catch (SecurityException e) {
                        throw new re4("Device.isSideLoadingEnabledAsync() could not read whether sideloading is allowed, because Android refuses the check to apps that do not declare the REQUEST_INSTALL_PACKAGES permission. Add `<uses-permission android:name=\"android.permission.REQUEST_INSTALL_PACKAGES\" />` to your AndroidManifest.xml (in a config plugin, or app.json under android.permissions) if your app installs APKs. Note that Google Play restricts this permission to apps whose core purpose is installing other apps.", e);
                    }
                    break;
                } else if (Settings.Global.getInt(bh1Var.a().getApplicationContext().getContentResolver(), "install_non_market_apps", 0) == 1) {
                    zV = true;
                }
                return Boolean.valueOf(zV);
            case 2:
                ((Object[]) obj).getClass();
                FeatureInfo[] systemAvailableFeatures = bh1Var.a().getApplicationContext().getPackageManager().getSystemAvailableFeatures();
                systemAvailableFeatures.getClass();
                ArrayList arrayListC0 = zk.c0(systemAvailableFeatures);
                ArrayList arrayList = new ArrayList(il0.j0(arrayListC0, 10));
                Iterator it = arrayListC0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FeatureInfo) it.next()).name);
                }
                return arrayList;
            default:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return Boolean.valueOf(bh1Var.a().getApplicationContext().getPackageManager().hasSystemFeature((String) objArr[0]));
        }
    }
}
