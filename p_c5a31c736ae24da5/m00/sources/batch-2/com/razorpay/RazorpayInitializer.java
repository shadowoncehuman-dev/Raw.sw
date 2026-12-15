package com.razorpay;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\bJ!\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/razorpay/RazorpayInitializer;", "Lw43;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "registerWebViewWarmup", "(Landroid/content/Context;)V", "context", "create", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "checkout-otpelf-lib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RazorpayInitializer implements w43 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: create$lambda-0, reason: not valid java name */
    public static final void m36create$lambda0(RazorpayInitializer razorpayInitializer, Context context) {
        razorpayInitializer.getClass();
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        razorpayInitializer.registerWebViewWarmup(applicationContext);
    }

    private final void registerWebViewWarmup(final Context appContext) {
        final Application application = appContext instanceof Application ? (Application) appContext : null;
        if (application == null) {
            return;
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        final boolean[] zArr = {false};
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.razorpay.RazorpayInitializer$O$$$__o0Oo
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onActivityResumed$lambda-2, reason: not valid java name */
            public static final void m38onActivityResumed$lambda2(Context context, Application application2, RazorpayInitializer$O$$$__o0Oo razorpayInitializer$O$$$__o0Oo, Handler handler2) {
                context.getClass();
                application2.getClass();
                razorpayInitializer$O$$$__o0Oo.getClass();
                handler2.getClass();
                try {
                    _Oo_O_$.ensureInitialized(context);
                    if (!_Oo_O_$.getInstance().isWebViewWarmupEnabled()) {
                        application2.unregisterActivityLifecycleCallbacks(razorpayInitializer$O$$$__o0Oo);
                    } else {
                        application2.unregisterActivityLifecycleCallbacks(razorpayInitializer$O$$$__o0Oo);
                        handler2.post(new ze(context, 4));
                    }
                } catch (Throwable th) {
                    Logger.e("Error in RazorpayInitializer WebView warmup", th);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onActivityResumed$lambda-2$lambda-1, reason: not valid java name */
            public static final void m39onActivityResumed$lambda2$lambda1(Context context) {
                context.getClass();
                Looper.myQueue().addIdleHandler(new im5(context));
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onActivityResumed$lambda-2$lambda-1$lambda-0, reason: not valid java name */
            public static final boolean m40onActivityResumed$lambda2$lambda1$lambda0(Context context) {
                context.getClass();
                if (Checkout.isPreloadTriggered) {
                    return false;
                }
                try {
                    new WebView(context).destroy();
                    return false;
                } catch (Throwable th) {
                    Logger.e("Error creating WebView in initializer", th);
                    HashMap map = new HashMap();
                    map.put("webview_type", "initializer_webview");
                    map.put("reason", String.valueOf(th.getMessage()));
                    AnalyticsUtil.trackEvent(AnalyticsEvent.WEBVIEW_CREATION_FAILED, AnalyticsUtil.getJSONResponse(map));
                    return false;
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
                if ((!(activity instanceof PaymentResultListener) && !(activity instanceof PaymentResultWithDataListener)) || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                if (Checkout.isPreloadTriggered) {
                    application.unregisterActivityLifecycleCallbacks(this);
                } else {
                    new Thread(new np0(appContext, application, this, handler, 8)).start();
                }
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

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public void m37create(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            new Handler(Looper.getMainLooper()).post(new j03(this, 28, context));
        }
    }

    public List<Class<? extends w43>> dependencies() {
        return new ArrayList();
    }

    public /* bridge */ /* synthetic */ Object create(Context context) {
        m37create(context);
        return Unit.INSTANCE;
    }
}
