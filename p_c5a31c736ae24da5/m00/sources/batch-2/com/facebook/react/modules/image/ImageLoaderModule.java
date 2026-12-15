package com.facebook.react.modules.image;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.fbreact.specs.NativeImageLoaderAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.d23;
import defpackage.dq7;
import defpackage.e41;
import defpackage.q58;
import defpackage.t78;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ImageLoaderModule.NAME)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001NB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u000eJ#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#H\u0002¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b+\u0010 J+\u0010.\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b.\u0010/J)\u00102\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u00101\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00182\u0006\u0010\"\u001a\u000200H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u00182\u0006\u00107\u001a\u0002062\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010$0#0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010ER\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bF\u0010GR$\u0010\u000b\u001a\u00020\n2\u0006\u0010H\u001a\u00020\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006O"},
    d2 = {"Lcom/facebook/react/modules/image/ImageLoaderModule;", "Lcom/facebook/fbreact/specs/NativeImageLoaderAndroidSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "callerContext", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/Object;)V", "Lt13;", "imagePipeline", "Lgn5;", "callerContextFactory", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lt13;Lgn5;)V", "Lcom/facebook/react/bridge/Promise;", "promise", "Le41;", "Ls71;", "Lwa4;", "createSizeSubscriber", "(Lcom/facebook/react/bridge/Promise;)Le41;", "Landroid/net/Uri;", "uri", "", "resolveDataUriSize", "(Landroid/net/Uri;Lcom/facebook/react/bridge/Promise;)V", "Lbk0;", "createDecodedSizeSubscriber", "", RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "resolveResourceSize", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "", "requestId", "Lv21;", "Ljava/lang/Void;", "request", "registerRequest", "(ILv21;)V", "removeRequest", "(I)Lv21;", "uriString", "getSize", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "getSizeWithHeaders", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "", "requestIdAsDouble", "prefetchImage", "(Ljava/lang/String;DLcom/facebook/react/bridge/Promise;)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/ReadableArray;", "uris", "queryCache", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "onHostResume", "()V", "onHostPause", "onHostDestroy", "_imagePipeline", "Lt13;", "enqueuedRequestMonitor", "Ljava/lang/Object;", "Landroid/util/SparseArray;", "enqueuedRequests", "Landroid/util/SparseArray;", "Lgn5;", "getCallerContext", "()Ljava/lang/Object;", "value", "getImagePipeline", "()Lt13;", "setImagePipeline", "(Lt13;)V", "Companion", "l03", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageLoaderModule extends NativeImageLoaderAndroidSpec implements LifecycleEventListener {
    public static final l03 Companion = new l03();
    private static final String ERROR_GET_SIZE_FAILURE = "E_GET_SIZE_FAILURE";
    private static final String ERROR_INVALID_URI = "E_INVALID_URI";
    private static final String ERROR_PREFETCH_FAILURE = "E_PREFETCH_FAILURE";
    public static final String NAME = "ImageLoader";
    private t13 _imagePipeline;
    private final Object callerContext;
    private gn5 callerContextFactory;
    private final Object enqueuedRequestMonitor;
    private final SparseArray<v21> enqueuedRequests;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, t13 t13Var, gn5 gn5Var) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        t13Var.getClass();
        gn5Var.getClass();
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        setImagePipeline(t13Var);
        this.callerContext = null;
    }

    private final e41 createDecodedSizeSubscriber(Promise promise) {
        return new m03(promise, 0);
    }

    private final e41 createSizeSubscriber(Promise promise) {
        return new m03(promise, 1);
    }

    private final Object getCallerContext() {
        return this.callerContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t13 getImagePipeline() {
        t13 t13Var = this._imagePipeline;
        if (t13Var != null) {
            return t13Var;
        }
        w13 w13Var = w13.q;
        q58.v(w13Var, "ImagePipelineFactory was not initialized!");
        t13 t13VarC = w13Var.c();
        t13VarC.getClass();
        return t13VarC;
    }

    private final void registerRequest(int requestId, v21 request) {
        synchronized (this.enqueuedRequestMonitor) {
            this.enqueuedRequests.put(requestId, request);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v21 removeRequest(int requestId) {
        v21 v21Var;
        synchronized (this.enqueuedRequestMonitor) {
            v21Var = this.enqueuedRequests.get(requestId);
            this.enqueuedRequests.remove(requestId);
        }
        return v21Var;
    }

    private final void resolveDataUriSize(Uri uri, Promise promise) {
        f23 f23VarD = f23.d(uri);
        f23VarD.e = u66.b;
        f23VarD.m = il1.z;
        getImagePipeline().a(f23VarD.a(), getCallerContext(), null, null, null).l(createDecodedSizeSubscriber(promise), jc0.x);
    }

    private final void resolveResourceSize(String name, Promise promise) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        try {
            Drawable drawableA = w36.a(reactApplicationContext, name);
            if (drawableA == null) {
                promise.reject(ERROR_GET_SIZE_FAILURE, "Could not resolve drawable resource: " + name);
                return;
            }
            int intrinsicWidth = drawableA.getIntrinsicWidth();
            int intrinsicHeight = drawableA.getIntrinsicHeight();
            if (intrinsicWidth < 0 || intrinsicHeight < 0) {
                promise.reject(ERROR_GET_SIZE_FAILURE, "Drawable resource has no intrinsic size: " + name);
            } else {
                WritableMap writableMapCreateMap = Arguments.createMap();
                ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                readableMapBuilder.put("width", intrinsicWidth);
                readableMapBuilder.put("height", intrinsicHeight);
                promise.resolve(writableMapCreateMap);
            }
        } catch (Exception e) {
            promise.reject(ERROR_GET_SIZE_FAILURE, e);
        }
    }

    private final void setImagePipeline(t13 t13Var) {
        this._imagePipeline = t13Var;
    }

    public void abortRequest(double requestId) {
        v21 v21VarRemoveRequest = removeRequest((int) requestId);
        if (v21VarRemoveRequest != null) {
            v21VarRemoveRequest.close();
        }
    }

    @ReactMethod
    public void getSize(String uriString, Promise promise) {
        Uri uriC;
        promise.getClass();
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        ((28 & 16) != 0 ? fz2.x : null).getClass();
        boolean z = true;
        try {
            uriC = Uri.parse(uriString);
            if (uriC.getScheme() == null) {
                uriC = w36.c(reactApplicationContext, uriString);
            } else {
                z = false;
            }
        } catch (NullPointerException unused) {
            uriC = w36.c(reactApplicationContext, uriString);
        }
        if (z) {
            resolveResourceSize(uriString, promise);
        } else {
            if ("data".equals(dq7.b(uriC))) {
                resolveDataUriSize(uriC, promise);
                return;
            }
            f23 f23VarD = f23.d(uriC);
            f23VarD.e = u66.c;
            getImagePipeline().b(f23VarD.a(), getCallerContext()).l(createSizeSubscriber(promise), jc0.x);
        }
    }

    @ReactMethod
    public void getSizeWithHeaders(String uriString, ReadableMap headers, Promise promise) {
        Uri uriC;
        promise.getClass();
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot get the size of an image for an empty URI");
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        int i = 28 & 16;
        fz2 fz2Var = fz2.x;
        (i != 0 ? fz2Var : null).getClass();
        boolean z = true;
        try {
            uriC = Uri.parse(uriString);
            if (uriC.getScheme() == null) {
                uriC = w36.c(reactApplicationContext, uriString);
            } else {
                z = false;
            }
        } catch (NullPointerException unused) {
            uriC = w36.c(reactApplicationContext, uriString);
        }
        if (z) {
            resolveResourceSize(uriString, promise);
        } else {
            if ("data".equals(dq7.b(uriC))) {
                resolveDataUriSize(uriC, promise);
                return;
            }
            f23 f23VarD = f23.d(uriC);
            f23VarD.e = u66.c;
            getImagePipeline().b(new yr5(f23VarD, headers, fz2Var), getCallerContext()).l(createSizeSubscriber(promise), jc0.x);
        }
    }

    public void onHostDestroy() {
        synchronized (this.enqueuedRequestMonitor) {
            try {
                int size = this.enqueuedRequests.size();
                int i = 0;
                while (true) {
                    SparseArray<v21> sparseArray = this.enqueuedRequests;
                    if (i < size) {
                        v21 v21VarValueAt = sparseArray.valueAt(i);
                        v21VarValueAt.getClass();
                        v21VarValueAt.close();
                        i++;
                    } else {
                        sparseArray.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void prefetchImage(String uriString, double requestIdAsDouble, Promise promise) {
        n1 n1VarG;
        promise.getClass();
        int i = (int) requestIdAsDouble;
        if (uriString == null || uriString.length() == 0) {
            promise.reject(ERROR_INVALID_URI, "Cannot prefetch an image for an empty URI");
            return;
        }
        d23 d23VarA = f23.d(Uri.parse(uriString)).a();
        t13 imagePipeline = getImagePipeline();
        Object callerContext = getCallerContext();
        imagePipeline.getClass();
        if (((Boolean) imagePipeline.b.get()).booleanValue()) {
            try {
                n1VarG = imagePipeline.f(imagePipeline.a.b(d23VarA), d23VarA, callerContext);
            } catch (Exception e) {
                n1VarG = t78.G(e);
            }
        } else {
            n1VarG = t78.G(t13.k);
        }
        n03 n03Var = new n03(this, i, promise);
        registerRequest(i, n1VarG);
        n1VarG.l(n03Var, jc0.x);
    }

    @ReactMethod
    public void queryCache(ReadableArray uris, Promise promise) {
        uris.getClass();
        promise.getClass();
        new o03(promise, this, uris, getReactApplicationContext()).executeOnExecutor(GuardedAsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void onHostPause() {
    }

    public void onHostResume() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext, Object obj) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageLoaderModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.enqueuedRequestMonitor = new Object();
        this.enqueuedRequests = new SparseArray<>();
        this.callerContext = this;
    }
}
