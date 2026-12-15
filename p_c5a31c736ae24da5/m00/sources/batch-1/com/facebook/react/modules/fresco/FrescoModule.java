package com.facebook.react.modules.fresco;

import android.content.Context;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.ak4;
import defpackage.bj2;
import defpackage.c82;
import defpackage.ej2;
import defpackage.pm4;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = FrescoModule.NAME, needsEagerInit = true)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0017\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001$B)\b\u0007\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/facebook/react/modules/fresco/FrescoModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;",
    "reactContext", "", "clearOnDestroy", "Lv13;", "imagePipelineConfig", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;ZLv13;)V", "Lt13;", "imagePipeline", "hasBeenInitializedExternally", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lt13;ZZ)V", "", "initialize", "()V", "", "getName", "()Ljava/lang/String;", "clearSensitiveData", "onHostResume", "onHostPause", "onHostDestroy", "invalidate", "Z", "config", "Lv13;", "pipeline", "Lt13;", "getImagePipeline", "()Lt13;", "Companion", "dj2", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public class FrescoModule extends ReactContextBaseJavaModule implements LifecycleEventListener, TurboModule {
    public static final dj2 Companion = new dj2();
    public static final String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;
    private v13 config;
    private t13 pipeline;

    public FrescoModule(ReactApplicationContext reactApplicationContext, t13 t13Var, boolean z, boolean z2) {
        this(reactApplicationContext, z, null, 4, null);
        this.pipeline = t13Var;
        if (z2) {
            hasBeenInitialized = true;
        }
    }

    public static final u13 getDefaultConfigBuilder(ReactContext reactContext) {
        Companion.getClass();
        return dj2.a(reactContext);
    }

    private final t13 getImagePipeline() {
        if (this.pipeline == null) {
            w13 w13Var = w13.q;
            q58.v(w13Var, "ImagePipelineFactory was not initialized!");
            this.pipeline = w13Var.c();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        Companion.getClass();
        return hasBeenInitialized;
    }

    public void clearSensitiveData() {
        t13 imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            c82 c82Var = new c82(23);
            imagePipeline.f.h0(c82Var);
            imagePipeline.g.h0(c82Var);
            Object obj = imagePipeline.c.get();
            obj.getClass();
            vi1 vi1Var = (vi1) obj;
            vi1Var.b().a();
            vi1Var.c().a();
            Iterator it = vi1Var.a().entrySet().iterator();
            while (it.hasNext()) {
                ((n60) ((Map.Entry) it.next()).getValue()).a();
            }
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        boolean z;
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.getClass();
        reactApplicationContext.addLifecycleEventListener(this);
        Companion.getClass();
        boolean z2 = hasBeenInitialized;
        v13 v13Var = this.config;
        if (!z2) {
            if (v13Var == null) {
                v13Var = new v13(dj2.a(reactApplicationContext));
            }
            wo4 wo4Var = new wo4(22);
            Context applicationContext = reactApplicationContext.getApplicationContext();
            pm4 pm4Var = new pm4(wo4Var);
            ej2.z();
            if (bj2.b) {
                g12.a.getClass();
                if (vo4.l(5)) {
                    vo4.o(bj2.class.getSimpleName(), 5, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
                }
            } else {
                bj2.b = true;
            }
            synchronized (ak4.class) {
                z = ak4.a != null;
            }
            if (!z) {
                ej2.z();
                try {
                    try {
                        try {
                            try {
                                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, applicationContext);
                            } catch (NoSuchMethodException unused) {
                                ak4.q(new yk4(8));
                            }
                        } catch (IllegalAccessException unused2) {
                            ak4.q(new yk4(8));
                        }
                    } catch (ClassNotFoundException unused3) {
                        ak4.q(new yk4(8));
                    } catch (InvocationTargetException unused4) {
                        ak4.q(new yk4(8));
                    }
                    ej2.z();
                } catch (Throwable th) {
                    ej2.z();
                    throw th;
                }
            }
            Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (w13.class) {
                try {
                    if (w13.q != null) {
                        g12.a.getClass();
                        if (vo4.l(6)) {
                            vo4.o(w13.class.getSimpleName(), 6, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
                        }
                    }
                    w13.q = new w13(v13Var);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ej2.z();
            bj2.a = new d45(applicationContext2, pm4Var);
            int i = vp6.E;
            ej2.z();
            ej2.z();
            hasBeenInitialized = true;
        } else if (v13Var != null) {
            g12.s("ReactNative", "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        t13 imagePipeline;
        Companion.getClass();
        if (hasBeenInitialized && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            c82 c82Var = new c82(23);
            imagePipeline.f.h0(c82Var);
            imagePipeline.g.h0(c82Var);
        }
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, t13 t13Var) {
        this(reactApplicationContext, t13Var, false, false, 12, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, t13 t13Var, boolean z) {
        this(reactApplicationContext, t13Var, z, false, 8, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z) {
        this(reactApplicationContext, z, null, 4, null);
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, v13 v13Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : v13Var);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, v13 v13Var) {
        super(reactApplicationContext);
        this.clearOnDestroy = z;
        this.config = v13Var;
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, t13 t13Var, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, t13Var, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }
}
