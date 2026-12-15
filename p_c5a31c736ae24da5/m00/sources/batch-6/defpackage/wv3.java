package defpackage;

import android.content.SharedPreferences;
import com.facebook.react.bridge.ReactApplicationContext;
import com.testranker.android.R;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wv3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ xv3 y;

    public /* synthetic */ wv3(xv3 xv3Var, int i) {
        this.x = i;
        this.y = xv3Var;
    }

    public final Object invoke() {
        int i = this.x;
        Boolean bool = null;
        xv3 xv3Var = this.y;
        switch (i) {
            case 0:
                hf4.sendEvent$default(xv3Var, "onLocaleSettingsChanged", null, 2, null);
                hf4.sendEvent$default(xv3Var, "onCalendarSettingsChanged", null, 2, null);
                break;
            case 1:
                ReactApplicationContext reactApplicationContextF = xv3Var.getAppContext().b.f();
                int i2 = 0;
                if (reactApplicationContextF != null) {
                    String string = reactApplicationContextF.getString(R.string.ExpoLocalization_supportsRTL);
                    string.getClass();
                    Boolean boolN0 = m17.N0(string);
                    String string2 = reactApplicationContextF.getString(R.string.ExpoLocalization_forcesRTL);
                    string2.getClass();
                    Boolean boolN1 = m17.N0(string2);
                    SharedPreferences sharedPreferences = reactApplicationContextF.getSharedPreferences("expo.modules.localization", 0);
                    sharedPreferences.getClass();
                    boolean z = sharedPreferences.getBoolean("supportsRTLSetByConfig", true);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putBoolean("supportsRTLSetByConfig", boolN0 != null);
                    editorEdit.apply();
                    if (boolN0 == null) {
                        boolN0 = Boolean.TRUE;
                        if (!z) {
                            boolN0 = null;
                        }
                    }
                    if (boolN0 != null) {
                        boolean zBooleanValue = boolN0.booleanValue();
                        SharedPreferences.Editor editorEdit2 = reactApplicationContextF.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
                        editorEdit2.putBoolean("RCTI18nUtil_allowRTL", zBooleanValue);
                        editorEdit2.apply();
                    }
                    boolean z2 = sharedPreferences.getBoolean("forcesRTLSetByConfig", true);
                    SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                    editorEdit3.putBoolean("forcesRTLSetByConfig", boolN1 != null);
                    editorEdit3.apply();
                    if (boolN1 == null) {
                        Boolean bool2 = Boolean.FALSE;
                        if (z2) {
                            bool = bool2;
                        }
                    } else {
                        bool = boolN1;
                    }
                    if (bool != null) {
                        boolean zBooleanValue2 = bool.booleanValue();
                        SharedPreferences.Editor editorEdit4 = reactApplicationContextF.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
                        editorEdit4.putBoolean("RCTI18nUtil_forceRTL", zBooleanValue2);
                        editorEdit4.apply();
                    }
                }
                wv3 wv3Var = new wv3(xv3Var, i2);
                xv3Var.a = wv3Var;
                oq4.a.add(wv3Var);
                break;
            default:
                ArrayList arrayList = oq4.a;
                pj2 pj2Var = xv3Var.a;
                pj2Var.getClass();
                oq4.a.remove(pj2Var);
                break;
        }
        return Unit.INSTANCE;
    }
}
