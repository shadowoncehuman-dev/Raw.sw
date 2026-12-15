package com.razorpay;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\bJ!\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/razorpay/CoreInitializer;", "Lw43;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "deferCoreInitUntilFirstActivity", "(Landroid/content/Context;)V", "context", "initGPayInABoxIfAvailable", "create", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "checkout-otpelf-lib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CoreInitializer implements w43 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: create$lambda-1, reason: not valid java name */
    public static final void m25create$lambda1(CoreInitializer coreInitializer, Context context) {
        coreInitializer.getClass();
        new Thread(new ru0(coreInitializer, context, 0)).start();
        context.getClass();
        coreInitializer.deferCoreInitUntilFirstActivity(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: create$lambda-1$lambda-0, reason: not valid java name */
    public static final void m26create$lambda1$lambda0(CoreInitializer coreInitializer, Context context) {
        coreInitializer.getClass();
        try {
            context.getClass();
            coreInitializer.initGPayInABoxIfAvailable(context);
        } catch (Throwable th) {
            Logger.e("Error initializing GPayInABox", th);
        }
    }

    private final void deferCoreInitUntilFirstActivity(final Context appContext) {
        final Application application = appContext instanceof Application ? (Application) appContext : null;
        if (application == null) {
            return;
        }
        final boolean[] zArr = {false};
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.razorpay.CoreInitializer$O$$$__o0Oo
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onActivityResumed$lambda-0, reason: not valid java name */
            public static final void m28onActivityResumed$lambda0(Context context) {
                context.getClass();
                try {
                    _Oo_O_$.ensureInitialized(context);
                    Lumberjack.transmitSavedEvents(context);
                } catch (Throwable th) {
                    Logger.e("Error in CoreInitializer background task", th);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                activity.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                activity.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                activity.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                activity.getClass();
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                application.unregisterActivityLifecycleCallbacks(this);
                new Thread(new ze(appContext, 1)).start();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                activity.getClass();
                outState.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                activity.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                activity.getClass();
            }
        });
    }

    private final void initGPayInABoxIfAvailable(Context context) {
        Object next;
        String str;
        Object z46Var;
        Class<?> clsLoadClass;
        Constructor<?> declaredConstructor;
        String str2;
        Set<Map.Entry<String, String>> setEntrySet = BaseUtils.getAllPluginsFromManifest(context).entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            entry.getClass();
            str2 = (String) entry.getKey();
            str2.getClass();
        } while (!m17.j0(str2, "gpay_in_a_box", true));
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null || (str = (String) entry2.getValue()) == null) {
            return;
        }
        try {
            ClassLoader classLoader = RzpPlugin.class.getClassLoader();
            Object objNewInstance = (classLoader == null || (clsLoadClass = classLoader.loadClass(str)) == null || (declaredConstructor = clsLoadClass.getDeclaredConstructor(null)) == null) ? null : declaredConstructor.newInstance(null);
            z46Var = objNewInstance instanceof RzpGPayInABoxExternalPlugin ? (RzpGPayInABoxExternalPlugin) objNewInstance : null;
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        RzpGPayInABoxExternalPlugin rzpGPayInABoxExternalPlugin = (RzpGPayInABoxExternalPlugin) (z46Var instanceof z46 ? null : z46Var);
        if (rzpGPayInABoxExternalPlugin != null) {
            rzpGPayInABoxExternalPlugin.initializePaymentMethods(context);
        }
    }

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m27create(Context context) {
        context.getClass();
        new Handler(Looper.getMainLooper()).post(new ru0(this, context.getApplicationContext(), 1));
    }

    public List<Class<? extends w43>> dependencies() {
        return new ArrayList();
    }

    public /* bridge */ /* synthetic */ Object create(Context context) {
        m27create(context);
        return Unit.INSTANCE;
    }
}
