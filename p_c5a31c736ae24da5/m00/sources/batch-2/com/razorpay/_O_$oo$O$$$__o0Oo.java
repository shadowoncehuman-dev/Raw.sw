package com.razorpay;

import android.app.Activity;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/razorpay/UpiTurboCheckout$Companion;", "", "()V", "initTurboSdk", "", "context", "Landroid/content/Context;", "customerMobile", "", "checkout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class _O_$oo$O$$$__o0Oo {
    public /* synthetic */ _O_$oo$O$$$__o0Oo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void initTurboSdk(Context context, String customerMobile) {
        Class<?> clsLoadClass;
        context.getClass();
        HashMap<String, String> allPluginsFromManifest = BaseUtils.getAllPluginsFromManifest(context);
        allPluginsFromManifest.getClass();
        for (Map.Entry<String, String> entry : allPluginsFromManifest.entrySet()) {
            String key = entry.getKey();
            key.getClass();
            if (m17.j0(key, "upi_turbo", false)) {
                ClassLoader classLoader = RzpTurboExternalPlugin.class.getClassLoader();
                Object objNewInstance = (classLoader == null || (clsLoadClass = classLoader.loadClass(entry.getValue())) == null) ? null : clsLoadClass.newInstance();
                if (objNewInstance == null) {
                    of7.p("null cannot be cast to non-null type com.razorpay.RzpTurboExternalPlugin");
                    return;
                }
                ((RzpTurboExternalPlugin) objNewInstance).preloadUpiAccountsCheckout((Activity) context, customerMobile, null);
            }
        }
    }

    private _O_$oo$O$$$__o0Oo() {
    }
}
