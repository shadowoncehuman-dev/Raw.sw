package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import expo.modules.webbrowser.BrowserProxyActivity;
import expo.modules.webbrowser.OpenBrowserOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d18 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ g18 y;

    public /* synthetic */ d18(g18 g18Var, int i) {
        this.x = i;
        this.y = g18Var;
    }

    public final Object invoke(Object obj) throws cp4, ro4, tz4 {
        ActivityInfo activityInfo;
        int i = this.x;
        g18 g18Var = this.y;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                ArrayList<String> arrayListS = g18Var.c().s();
                PackageManager packageManager = ((mh) g18Var.c().y).i().getPackageManager();
                if (packageManager == null) {
                    throw new tz4();
                }
                Intent intent = new Intent();
                intent.setAction("android.support.customtabs.action.CustomTabsService");
                List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                listQueryIntentServices.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                while (it.hasNext()) {
                    String str = it.next().serviceInfo.packageName;
                    str.getClass();
                    linkedHashSet.add(str);
                }
                ArrayList<String> arrayList = new ArrayList<>(linkedHashSet);
                String strT = g18Var.c().t(arrayListS);
                PackageManager packageManager2 = ((mh) g18Var.c().y).i().getPackageManager();
                if (packageManager2 == null) {
                    throw new tz4();
                }
                Intent intent2 = (Intent) new wn4().a().y;
                intent2.setData(Uri.parse("https://expo.dev"));
                ResolveInfo resolveInfoResolveActivity = packageManager2.resolveActivity(intent2, 0);
                String str2 = (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
                String str3 = gl0.w0(arrayListS, str2) ? str2 : null;
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("browserPackages", arrayListS);
                bundle.putStringArrayList("servicePackages", arrayList);
                bundle.putString("preferredBrowserPackage", strT);
                bundle.putString("defaultBrowserPackage", str3);
                return bundle;
            case 1:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                OpenBrowserOptions openBrowserOptions = (OpenBrowserOptions) objArr[1];
                String str4 = (String) obj2;
                wn4 wn4Var = new wn4();
                Intent intent3 = (Intent) wn4Var.c;
                Integer toolbarColor = openBrowserOptions.getToolbarColor();
                Integer secondaryToolbarColor = openBrowserOptions.getSecondaryToolbarColor();
                if (toolbarColor != null || secondaryToolbarColor != null) {
                    Integer numValueOf = toolbarColor != null ? Integer.valueOf(toolbarColor.intValue() | (-16777216)) : null;
                    Integer numValueOf2 = secondaryToolbarColor != null ? Integer.valueOf(secondaryToolbarColor.intValue()) : null;
                    Bundle bundle2 = new Bundle();
                    if (numValueOf != null) {
                        bundle2.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", numValueOf.intValue());
                    }
                    if (numValueOf2 != null) {
                        bundle2.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", numValueOf2.intValue());
                    }
                    wn4Var.e = bundle2;
                }
                intent3.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", openBrowserOptions.getShowTitle() ? 1 : 0);
                if (openBrowserOptions.getEnableDefaultShareMenuItem()) {
                    wn4Var.a = 1;
                    intent3.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                }
                intent3.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", openBrowserOptions.getEnableBarCollapsing());
                Intent intent4 = (Intent) wn4Var.a().y;
                String browserPackage = openBrowserOptions.getBrowserPackage();
                if (!TextUtils.isEmpty(browserPackage)) {
                    intent4.setPackage(browserPackage);
                }
                intent4.setData(Uri.parse(str4));
                PackageManager packageManager3 = ((mh) g18Var.c().y).i().getPackageManager();
                if (packageManager3 == null) {
                    throw new tz4();
                }
                List<ResolveInfo> listQueryIntentActivities = packageManager3.queryIntentActivities(intent4, 0);
                listQueryIntentActivities.getClass();
                if (listQueryIntentActivities.isEmpty()) {
                    throw new ro4("No matching browser activity found", null);
                }
                mh mhVar = (mh) g18Var.c().y;
                Uri data = intent4.getData();
                if (data == null) {
                    throw new cp4("No url provided", null);
                }
                if (!openBrowserOptions.getShouldCreateTask()) {
                    Activity activityI = mhVar.i();
                    intent4.setData(data);
                    activityI.startActivity(intent4, null);
                } else if (openBrowserOptions.getUseProxyActivity()) {
                    Intent intent5 = new Intent(mhVar.i(), (Class<?>) BrowserProxyActivity.class);
                    intent5.putExtra("expo.modules.webbrowser.EXTRA_URL", data.toString());
                    intent5.putExtra("expo.modules.webbrowser.EXTRA_CUSTOM_TABS_INTENT_DATA", intent4);
                    intent5.addFlags(268435456);
                    mhVar.i().startActivity(intent5);
                } else {
                    intent4.addFlags(268435456);
                    if (!openBrowserOptions.getShowInRecents()) {
                        intent4.addFlags(8388608);
                        intent4.addFlags(1073741824);
                    }
                    Activity activityI2 = mhVar.i();
                    intent4.setData(data);
                    activityI2.startActivity(intent4, null);
                }
                return vv.d(new Pair[]{new Pair("type", "opened")});
            case 2:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                String strA = g18.a(g18Var, (String) objArr2[0]);
                mz0 mz0VarB = g18Var.b();
                mz0VarB.A.p(new kz0());
                mz0VarB.b(strA);
                return vv.d(new Pair[]{new Pair("servicePackage", strA)});
            case 3:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                String strA2 = g18.a(g18Var, (String) objArr3[0]);
                mz0 mz0VarB2 = g18Var.b();
                if (!strA2.equals(mz0VarB2.z)) {
                    return new Bundle();
                }
                mz0VarB2.a();
                return vv.d(new Pair[]{new Pair("servicePackage", strA2)});
            default:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                Object obj3 = objArr4[0];
                String strA3 = g18.a(g18Var, (String) objArr4[1]);
                mz0 mz0VarB3 = g18Var.b();
                Uri uri = Uri.parse((String) obj3);
                uri.getClass();
                d68 d68Var = mz0VarB3.B;
                d68Var.p(new lz0(0, uri));
                mz0VarB3.b(strA3);
                if (d68Var.z == null) {
                    mz0VarB3.A.p(new lz0(1, mz0VarB3));
                }
                return vv.d(new Pair[]{new Pair("servicePackage", strA3)});
        }
    }
}
