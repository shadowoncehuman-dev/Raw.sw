package com.facebook.react.bridge;

import android.os.Trace;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.a66;
import defpackage.xq7;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\nJ\r\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\r\u0010\u001a\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\u0018J\b\u0010'\u001a\u00020\u0006H\u0002J\u0012\u0010(\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u0006H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u00020\u000e8G¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b \u0010\u001fR\u0011\u0010!\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0011\u0010\"\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0010R\u0011\u0010$\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/facebook/react/bridge/ModuleHolder;", "", "moduleInfo", "Lcom/facebook/react/module/model/ReactModuleInfo;",
    "provider", "Ljavax/inject/Provider;", "Lcom/facebook/react/bridge/NativeModule;", "<init>", "(Lcom/facebook/react/module/model/ReactModuleInfo;Ljavax/inject/Provider;)V", "nativeModule", "(Lcom/facebook/react/bridge/NativeModule;)V", "instanceKey", "", "name", "", "getName", "()Ljava/lang/String;", "reactModuleInfo", "internalModule", "initializable", "", "isCreating", "isInitializing", "markInitializable", "", "markInitializable$ReactAndroid", "hasInstance", "hasInstance$ReactAndroid", "destroy", "canOverrideExistingModule", "getCanOverrideExistingModule", "()Z", "isTurboModule", "isCxxModule", "className", "getClassName", "module", "getModule", "()Lcom/facebook/react/bridge/NativeModule;", "create", "doInitialize", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ModuleHolder {
    private static final Companion Companion = new Companion(null);
    private static final AtomicInteger instanceKeyCounter = new AtomicInteger(1);
    private boolean initializable;
    private final int instanceKey;
    private NativeModule internalModule;
    private boolean isCreating;
    private boolean isInitializing;
    private final String name;
    private Provider provider;
    private final ReactModuleInfo reactModuleInfo;

    public ModuleHolder(NativeModule nativeModule) {
        nativeModule.getClass();
        this.instanceKey = instanceKeyCounter.getAndIncrement();
        String name = nativeModule.getName();
        name.getClass();
        this.name = name;
        String name2 = nativeModule.getName();
        name2.getClass();
        this.reactModuleInfo = new ReactModuleInfo(name2, nativeModule.getClass().getSimpleName(), nativeModule.canOverrideExistingModule(), true, TurboModule.class.isAssignableFrom(nativeModule.getClass()));
        this.internalModule = nativeModule;
        sn5.b.getClass();
    }

    private final NativeModule create() {
        boolean z = false;
        SoftAssertions.assertCondition(this.internalModule == null, "Creating an already created module.");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, this.name, this.instanceKey);
        ArrayList arrayList = new ArrayList();
        String str = this.name;
        str.getClass();
        arrayList.add("name: " + str.toString());
        Trace.beginSection(xq7.V("ModuleHolder.createModule"));
        sn5.b.getClass();
        try {
            Provider provider = this.provider;
            if (provider == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object obj = provider.get();
            obj.getClass();
            NativeModule nativeModule = (NativeModule) obj;
            this.provider = null;
            synchronized (this) {
                this.internalModule = nativeModule;
                if (this.initializable && !this.isInitializing) {
                    z = true;
                }
            }
            if (z) {
                doInitialize(nativeModule);
            }
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END, this.name, this.instanceKey);
            Trace.endSection();
            return nativeModule;
        } catch (Throwable th) {
            try {
                g12.j("ReactNative", th, "Failed to create NativeModule '%s'", new Object[]{this.name});
                throw th;
            } catch (Throwable th2) {
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END, this.name, this.instanceKey);
                Trace.endSection();
                throw th2;
            }
        }
    }

    private final void doInitialize(NativeModule module) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        String str = this.name;
        str.getClass();
        arrayList.add("name: " + str.toString());
        Trace.beginSection(xq7.V("ModuleHolder.initialize"));
        ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_START, this.name, this.instanceKey);
        try {
            synchronized (this) {
                if (!this.initializable || this.isInitializing) {
                    z = false;
                } else {
                    z = true;
                    this.isInitializing = true;
                }
            }
            if (z) {
                if (module != null) {
                    module.initialize();
                }
                synchronized (this) {
                    this.isInitializing = false;
                }
            }
            ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_END, this.name, this.instanceKey);
            Trace.endSection();
        } catch (Throwable th) {
            ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_END, this.name, this.instanceKey);
            Trace.endSection();
            throw th;
        }
    }

    public final synchronized void destroy() {
        NativeModule nativeModule = this.internalModule;
        if (nativeModule != null) {
            nativeModule.invalidate();
        }
    }

    public final boolean getCanOverrideExistingModule() {
        return this.reactModuleInfo.c;
    }

    public final String getClassName() {
        return this.reactModuleInfo.b;
    }

    public final NativeModule getModule() {
        boolean z;
        NativeModule nativeModule;
        synchronized (this) {
            NativeModule nativeModule2 = this.internalModule;
            if (nativeModule2 != null) {
                return nativeModule2;
            }
            if (this.isCreating) {
                z = false;
            } else {
                z = true;
                this.isCreating = true;
            }
            if (z) {
                NativeModule nativeModuleCreate = create();
                synchronized (this) {
                    this.isCreating = false;
                    notifyAll();
                }
                return nativeModuleCreate;
            }
            synchronized (this) {
                while (true) {
                    nativeModule = this.internalModule;
                    if (nativeModule != null || !this.isCreating) {
                        break;
                    }
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                if (nativeModule == null) {
                    throw new IllegalStateException("Required value was null.");
                }
            }
            return nativeModule;
        }
    }

    public final String getName() {
        return this.name;
    }

    public final synchronized boolean hasInstance$ReactAndroid() {
        return this.internalModule != null;
    }

    public final boolean isCxxModule() {
        return false;
    }

    public final boolean isTurboModule() {
        return this.reactModuleInfo.e;
    }

    public final void markInitializable$ReactAndroid() {
        boolean z;
        NativeModule nativeModule;
        synchronized (this) {
            z = true;
            this.initializable = true;
            nativeModule = this.internalModule;
            if (nativeModule == null) {
                z = false;
                nativeModule = null;
            } else if (this.isInitializing) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (z) {
            if (nativeModule != null) {
                doInitialize(nativeModule);
            } else {
                a66.m("Required value was null.");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/facebook/react/bridge/ModuleHolder$Companion;", "", "<init>", "()V", "instanceKeyCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "ReactAndroid"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ModuleHolder(ReactModuleInfo reactModuleInfo, Provider provider) {
        reactModuleInfo.getClass();
        provider.getClass();
        this.instanceKey = instanceKeyCounter.getAndIncrement();
        this.name = reactModuleInfo.a;
        this.provider = provider;
        this.reactModuleInfo = reactModuleInfo;
        if (reactModuleInfo.d) {
            this.internalModule = create();
        }
    }
}
