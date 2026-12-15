package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.uimanager.UIManagerModule;
import defpackage.d02;
import defpackage.d68;
import defpackage.dp5;
import defpackage.dr0;
import defpackage.so5;
import defpackage.u81;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u0006J!\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00138CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Lso5;", "", "message", "", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "listener", "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "colorScheme", "setEmulatedMedia", "format", "", "quality", "captureScreenshot", "(Ljava/lang/String;I)Ljava/lang/String;", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "hp5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactHostImpl implements so5 {
    public static final AtomicInteger y = new AtomicInteger(0);
    public final Context a;
    public final d02 b;
    public final ComponentFactory c;
    public final Executor d;
    public final Executor e;
    public final rg1 f;
    public final za4 g;
    public final HashSet h;
    public final g50 i;
    public ReactInstance j;
    public final g50 k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final fa2 n;
    public final d68 o;
    public dp5 p;
    public u81 q;
    public final CopyOnWriteArrayList r;
    public final CopyOnWriteArrayList s;
    public ReactHostInspectorTarget t;
    public FrameTimingsObserver u;
    public o77 v;
    public o77 w;
    public o77 x;

    public ReactHostImpl(Context context, d02 d02Var, ComponentFactory componentFactory) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        o77 o77Var = o77.g;
        af8 af8Var = xq7.a;
        this.a = context;
        this.b = d02Var;
        this.c = componentFactory;
        this.d = executorServiceNewSingleThreadExecutor;
        this.e = af8Var;
        new kp5(this);
        context.getApplicationContext().getClass();
        this.f = new s06();
        this.g = new za4(context);
        this.h = new HashSet();
        o77 o77Var2 = o77.g;
        this.i = new g50(ra4.x(null));
        this.k = new g50(null);
        int andIncrement = y.getAndIncrement();
        this.l = new AtomicReference();
        this.m = new AtomicReference(new WeakReference(null));
        fa2 fa2Var = new fa2(andIncrement, false);
        this.n = fa2Var;
        this.o = new d68(fa2Var);
        this.r = new CopyOnWriteArrayList();
        this.s = new CopyOnWriteArrayList();
    }

    private final String captureScreenshot(String format, int quality) {
        Window window;
        Bitmap.CompressFormat compressFormatF;
        Activity activityB = b();
        if (activityB == null || (window = activityB.getWindow()) == null) {
            return null;
        }
        View rootView = window.getDecorView().getRootView();
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        rootView.draw(new Canvas(bitmapCreateBitmap));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (t73.d(format, "jpeg")) {
            compressFormatF = Bitmap.CompressFormat.JPEG;
        } else if (t73.d(format, "webp")) {
            compressFormatF = Build.VERSION.SDK_INT >= 30 ? m5.f() : Bitmap.CompressFormat.WEBP;
        } else {
            compressFormatF = Bitmap.CompressFormat.PNG;
        }
        if (quality < 0 || quality >= 101) {
            quality = 80;
        }
        bitmapCreateBitmap.compress(compressFormatF, quality, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    private final Map<String, String> getHostMetadata() {
        return lp1.q(this.a);
    }

    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        url.getClass();
        listener.getClass();
        try {
            nc1 nc1Var = new nc1(5);
            nc1Var.r(url);
            sa6 sa6VarC = nc1Var.c();
            yv4 yv4Var = qg1.a;
            yv4Var.getClass();
            new qv5(yv4Var, sa6VarC, false).d(new pm4(17, listener));
        } catch (IllegalArgumentException unused) {
            listener.onError("Not a valid URL: ".concat(url));
        }
    }

    private final void setEmulatedMedia(String colorScheme) {
        UiThreadUtil.runOnUiThread(new hj(colorScheme, 1));
    }

    private final void setPausedInDebuggerMessage(String message) {
        rg1 rg1Var = this.f;
        if (message == null) {
            rg1Var.n();
        } else {
            rg1Var.j(message, new ph4(4, this));
        }
    }

    public final void a(String str, String str2, NativeArray nativeArray) {
        str.getClass();
        String str3 = "callFunctionOnModule(\"" + str + "\", \"" + str2 + "\")";
        gd5 gd5Var = new gd5(str, str2, nativeArray, 1);
        o77 o77Var = o77.g;
        ((o77) this.i.a()).g(new uo5(this, str3, gd5Var, 0), xq7.b);
    }

    public final Activity b() {
        return (Activity) this.l.get();
    }

    public final ReactContext c() {
        return (ReactContext) this.k.b();
    }

    public final NativeModule d(Class cls) {
        iq5 iq5Var;
        if (cls.equals(UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.j;
        if (reactInstance == null || (iq5Var = (iq5) cls.getAnnotation(iq5.class)) == null) {
            return null;
        }
        return reactInstance.d(iq5Var.name());
    }

    public final o77 e(String str) {
        Object objA;
        Executor executor = this.d;
        Executor executor2 = this.e;
        fa2 fa2Var = this.n;
        fa2Var.i("getOrCreateDestroyTask()", null);
        o77 o77Var = this.x;
        if (o77Var != null) {
            return o77Var;
        }
        zo5 zo5Var = new zo5(this, "Destroy", str, "getOrCreateDestroyTask()");
        fa2Var.i("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        g50 g50Var = this.i;
        synchronized (g50Var) {
            objA = g50Var.a();
            g50Var.d();
        }
        o77 o77VarA = ((o77) objA).b(new vo5(this, zo5Var, str, 1), executor2).b(new wo5(zo5Var, this, 4), executor).b(new vo5(zo5Var, this, str), executor2).b(new wo5(zo5Var, this, 5), executor).a(new xo5(this, str, 1), xq7.b);
        this.x = o77VarA;
        return o77VarA;
    }

    public final o77 f(String str) {
        Object objA;
        Executor executor = this.e;
        Executor executor2 = this.d;
        fa2 fa2Var = this.n;
        fa2Var.i("getOrCreateReloadTask()", null);
        o77 o77Var = this.w;
        if (o77Var != null) {
            return o77Var;
        }
        zo5 zo5Var = new zo5(this, "Reload", str, "getOrCreateReloadTask()");
        fa2Var.i("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        g50 g50Var = this.i;
        synchronized (g50Var) {
            objA = g50Var.a();
            g50Var.d();
        }
        o77 o77VarB = ((o77) objA).b(new vo5(this, zo5Var, str, 0), executor).b(new wo5(zo5Var, this, 0), executor2).b(new wo5(zo5Var, this, 1), executor).b(new wo5(zo5Var, this, 2), executor2).b(new wo5(zo5Var, this, 3), executor2).b(new xo5(this, str, 0), executor2);
        this.w = o77VarB;
        return o77VarB;
    }

    public final void g(Exception exc) {
        String strJ = dr0.j("handleHostException(message = \"", exc.getMessage(), "\")");
        this.n.i(strJ, null);
        this.b.b(exc);
        o77 o77Var = o77.g;
        ra4.p(new j60(this, strJ, exc, 3), this.d);
    }

    public final void h(Activity activity) {
        this.n.i("onHostResume(activity)", null);
        j(activity);
        FrameTimingsObserver frameTimingsObserver = this.u;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.setCurrentWindow(activity != null ? activity.getWindow() : null);
        }
        ReactContext reactContextC = c();
        d68 d68Var = this.o;
        LifecycleState lifecycleState = (LifecycleState) d68Var.z;
        LifecycleState lifecycleState2 = LifecycleState.z;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        if (reactContextC != null) {
            ((fa2) d68Var.y).i("ReactContext.onHostResume()", null);
            reactContextC.onHostResume(activity);
        }
        d68Var.z = lifecycleState2;
    }

    public final void i(String str, String str2, Exception exc) {
        String strJ = dr0.j("raiseSoftException(", str, ")");
        this.n.i(strJ, str2);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(bv0.i(strJ, ": ", str2), exc));
    }

    public final void j(Activity activity) {
        this.l.set(activity);
        if (activity != null) {
            this.m.set(new WeakReference(activity));
        }
    }

    public final void k(String str, ReactInstance reactInstance) {
        this.n.i(str, "Stopping all React Native surfaces");
        synchronized (this.h) {
            for (qt5 qt5Var : this.h) {
                reactInstance.h(qt5Var);
                UiThreadUtil.runOnUiThread(new h35(12, qt5Var));
            }
        }
    }

    public final void l(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.t;
                boolean z = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z = true;
                }
                sn2.b(z, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    public final o77 m(int i) {
        o77 o77Var = this.w;
        fa2 fa2Var = this.n;
        if (o77Var != null) {
            fa2Var.i("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return o77Var;
        }
        o77 o77Var2 = this.x;
        if (o77Var2 != null) {
            if (i < 4) {
                fa2Var.i("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i + ").");
                gp5 gp5Var = new gp5(this, i);
                Executor executor = this.d;
                executor.getClass();
                return o77Var2.b(new k77(1, gp5Var), executor);
            }
            i("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null);
        }
        fa2Var.i("getOrCreateReactInstanceTask()", null);
        return (o77) this.i.c(new yo5(this, 0));
    }
}
