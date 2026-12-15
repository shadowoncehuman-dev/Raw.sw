package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.observe.BundleDefaults;
import expo.modules.observe.Config;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ev4 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ fv4 y;

    public /* synthetic */ ev4(fv4 fv4Var, int i) {
        this.x = i;
        this.y = fv4Var;
    }

    public final Object invoke(Object obj) {
        Object z46Var;
        b35 b35Var;
        int i = this.x;
        fv4 fv4Var = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Config config = (Config) objArr[0];
                ReactApplicationContext reactApplicationContextA = fv4.a(fv4Var);
                e35 e35Var = new e35(config.getDispatchingEnabled(), config.getDispatchInDebug(), config.getSampleRate());
                SharedPreferences sharedPreferences = reactApplicationContextA.getSharedPreferences("dev.expo.observe", 0);
                sharedPreferences.getClass();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                rc3 rc3Var = sc3.d;
                rc3Var.getClass();
                editorEdit.putString("config", rc3Var.d(e35.Companion.serializer(), e35Var));
                editorEdit.commit();
                String environment = config.getEnvironment();
                if (environment == null) {
                    String string = fv4.a(fv4Var).getSharedPreferences("dev.expo.observe", 0).getString("bundleDefaults", null);
                    if (string == null) {
                        b35Var = null;
                    } else {
                        try {
                            z46Var = (b35) rc3Var.b(b35.Companion.serializer(), string);
                        } catch (Throwable th) {
                            z46Var = new z46(th);
                        }
                        if (z46Var instanceof z46) {
                            z46Var = null;
                        }
                        b35Var = (b35) z46Var;
                    }
                    environment = b35Var != null ? b35Var.a : null;
                    break;
                }
                if (environment != null) {
                    wi wiVar = fv4Var.b;
                    if (wiVar == null) {
                        t73.J("appMetricsModule");
                        throw null;
                    }
                    wiVar.e(environment);
                }
                Map integrations = config.getIntegrations();
                if (integrations == null) {
                    integrations = er1.x;
                }
                fv4Var.c = integrations;
                fv4Var.sendEvent("configure", y14.R(new Pair("integrations", integrations)));
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                BundleDefaults bundleDefaults = (BundleDefaults) objArr2[0];
                if (bundleDefaults.getEnvironment().length() == 0) {
                    Log.w("EasObserve", "setBundleDefaults received empty environment; skipping. This is a bug in the JS layer — process.env.NODE_ENV should always resolve.");
                } else {
                    ReactApplicationContext reactApplicationContextA2 = fv4.a(fv4Var);
                    b35 b35Var2 = new b35(bundleDefaults.getEnvironment(), bundleDefaults.isJsDev());
                    SharedPreferences sharedPreferences2 = reactApplicationContextA2.getSharedPreferences("dev.expo.observe", 0);
                    sharedPreferences2.getClass();
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    rc3 rc3Var2 = sc3.d;
                    rc3Var2.getClass();
                    editorEdit2.putString("bundleDefaults", rc3Var2.d(b35.Companion.serializer(), b35Var2));
                    editorEdit2.apply();
                    wi wiVar2 = fv4Var.b;
                    if (wiVar2 == null) {
                        t73.J("appMetricsModule");
                        throw null;
                    }
                    wiVar2.e(bundleDefaults.getEnvironment());
                }
                return Unit.INSTANCE;
            default:
                ((Object[]) obj).getClass();
                return fv4Var.c;
        }
    }
}
