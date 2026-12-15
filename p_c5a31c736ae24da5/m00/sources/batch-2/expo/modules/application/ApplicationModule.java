package expo.modules.application;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.provider.Settings;
import defpackage.d68;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.async.PromiseHandle;
import io.github.expo.modules.v2.modules.ModuleBuilder;
import io.github.expo.modules.v2.react.ReactContextExtensionsKt;
import io.github.expo.modules.v2.types.AnyType;
import io.github.expo.modules.v2.types.CommonDescriptors;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0087@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0087@¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\t\u001a\u00020\bH\u0087@¢\u0006\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0016\u001a\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, d2 = {"Lexpo/modules/application/ApplicationModule;", "Lio/github/expo/modules/v2/Module;", "<init>", "()V", "", "getInstallationTimeAsync", "(Lrt0;)Ljava/lang/Object;", "getLastUpdateTimeAsync", "", "getInstallReferrerAsync", "getApplicationName", "()Ljava/lang/String;", "getApplicationName$annotations", "applicationName", "getApplicationId", "getApplicationId$annotations", "applicationId", "getNativeApplicationVersion", "getNativeApplicationVersion$annotations", "nativeApplicationVersion", "getNativeBuildVersion", "getNativeBuildVersion$annotations", "nativeBuildVersion", "getAndroidId", "getAndroidId$annotations", "androidId", "expo-application_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApplicationModule extends Module {
    public final PackageInfo a() throws sj {
        PackageManager packageManager = ReactContextExtensionsKt.getAndroidContext(this).getPackageManager();
        packageManager.getClass();
        String packageName = ReactContextExtensionsKt.getAndroidContext(this).getPackageName();
        packageName.getClass();
        try {
            PackageInfo packageInfoD = Build.VERSION.SDK_INT >= 33 ? o5.d(packageManager, packageName, o5.g(0L)) : packageManager.getPackageInfo(packageName, 0);
            packageInfoD.getClass();
            return packageInfoD;
        } catch (PackageManager.NameNotFoundException e) {
            throw new sj("Unable to get install time of this application. Could not get package info or package name.", e);
        }
    }

    public final String define$ExpoModulesV2(ModuleBuilder moduleBuilder) {
        moduleBuilder.getClass();
        TypeDescriptor.Simple simple = CommonDescriptors.STRING;
        moduleBuilder.property("applicationName", new AnyType(simple, false), false, "applicationName", new AnyType(simple, false), true);
        moduleBuilder.property("applicationId", new AnyType(simple, false), false, "applicationId", new AnyType(simple, false), true);
        TypeDescriptor.Simple simple2 = CommonDescriptors.STRING_NULL;
        moduleBuilder.property("nativeApplicationVersion", new AnyType(simple2, false), false, "nativeApplicationVersion", new AnyType(simple2, false), true);
        moduleBuilder.property("nativeBuildVersion", new AnyType(simple, false), false, "nativeBuildVersion", new AnyType(simple, false), true);
        moduleBuilder.property("androidId", new AnyType(simple2, false), false, "androidId", new AnyType(simple2, false), true);
        TypeDescriptor.Double r0 = TypeDescriptor.Double.INSTANCE;
        moduleBuilder.function("getInstallationTimeAsync", new AnyType[0], new AnyType(r0, false), "getInstallationTimeAsync__trampoline$ExpoModulesV2", true);
        moduleBuilder.function("getLastUpdateTimeAsync", new AnyType[0], new AnyType(r0, false), "getLastUpdateTimeAsync__trampoline$ExpoModulesV2", true);
        moduleBuilder.function("getInstallReferrerAsync", new AnyType[0], new AnyType(simple, false), "getInstallReferrerAsync__trampoline$ExpoModulesV2", true);
        return "ExpoApplication";
    }

    public final String getAndroidId() {
        return Settings.Secure.getString(ReactContextExtensionsKt.getAndroidContext(this).getContentResolver(), "android_id");
    }

    public final String getApplicationId() {
        String packageName = ReactContextExtensionsKt.getAndroidContext(this).getPackageName();
        packageName.getClass();
        return packageName;
    }

    public final String getApplicationName() {
        return ReactContextExtensionsKt.getAndroidContext(this).getApplicationInfo().loadLabel(ReactContextExtensionsKt.getAndroidContext(this).getPackageManager()).toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00dc */
    public final Object getInstallReferrerAsync(rt0<? super String> rt0Var) {
        ServiceInfo serviceInfo;
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        Context androidContext = ReactContextExtensionsKt.getAndroidContext(this);
        if (androidContext == null) {
            p70.s("Please provide a valid Context.");
            return null;
        }
        mr8 mr8Var = new mr8();
        mr8Var.a = 0;
        mr8Var.b = androidContext.getApplicationContext();
        d68 d68Var = new d68(xc0Var, 4, mr8Var);
        Context context = (Context) mr8Var.b;
        int i = mr8Var.a;
        if (i == 2 && ((dw2) mr8Var.c) != null && ((s53) mr8Var.d) != null) {
            a51.p("Service connection is valid. No need to re-initialize.");
            d68Var.D(0);
        } else if (i == 1) {
            a51.q("Client is already in the process of connecting to the service.");
            d68Var.D(3);
        } else if (i == 3) {
            a51.q("Client was already closed and can't be reused. Please create another instance.");
            d68Var.D(3);
        } else {
            a51.p("Starting install referrer service setup.");
            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
                mr8Var.a = 0;
                a51.p("Install Referrer service unavailable on device.");
                d68Var.D(2);
            } else {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!"com.android.vending".equals(str) || str2 == null) {
                    a51.q("Play Store missing or incompatible. Version 8.3.73 or later required.");
                    mr8Var.a = 0;
                    d68Var.D(2);
                } else {
                    try {
                        if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                            Intent intent2 = new Intent(intent);
                            s53 s53Var = new s53(mr8Var, d68Var);
                            mr8Var.d = s53Var;
                            try {
                                if (context.bindService(intent2, s53Var, 1)) {
                                    a51.p("Service was bonded successfully.");
                                } else {
                                    a51.q("Connection to service is blocked.");
                                    mr8Var.a = 0;
                                    d68Var.D(1);
                                }
                            } catch (SecurityException unused) {
                                a51.q("No permission to connect to service.");
                                mr8Var.a = 0;
                                d68Var.D(4);
                            }
                        } else {
                            a51.q("Play Store missing or incompatible. Version 8.3.73 or later required.");
                            mr8Var.a = 0;
                            d68Var.D(2);
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                    }
                }
            }
        }
        return xc0Var.s();
    }

    public final void getInstallReferrerAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(CommonDescriptors.STRING, false, new qj(this, null, 0));
    }

    public final Object getInstallationTimeAsync(rt0<? super Double> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new rj(this, null, 0), rt0Var);
    }

    public final void getInstallationTimeAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(TypeDescriptor.Double.INSTANCE, false, new qj(this, null, 1));
    }

    public final Object getLastUpdateTimeAsync(rt0<? super Double> rt0Var) {
        ra1 ra1Var = xj1.a;
        return qj8.F(m91.x, new rj(this, null, 1), rt0Var);
    }

    public final void getLastUpdateTimeAsync__trampoline$ExpoModulesV2(PromiseHandle promiseHandle) {
        promiseHandle.getClass();
        promiseHandle.launch(TypeDescriptor.Double.INSTANCE, false, new qj(this, null, 2));
    }

    public final String getNativeApplicationVersion() {
        return a().versionName;
    }

    public final String getNativeBuildVersion() throws sj {
        PackageInfo packageInfoA = a();
        return String.valueOf((int) (Build.VERSION.SDK_INT >= 28 ? l5.b(packageInfoA) : packageInfoA.versionCode));
    }

    public static /* synthetic */ void getAndroidId$annotations() {
    }

    public static /* synthetic */ void getApplicationId$annotations() {
    }

    public static /* synthetic */ void getApplicationName$annotations() {
    }

    public static /* synthetic */ void getNativeApplicationVersion$annotations() {
    }

    public static /* synthetic */ void getNativeBuildVersion$annotations() {
    }
}
