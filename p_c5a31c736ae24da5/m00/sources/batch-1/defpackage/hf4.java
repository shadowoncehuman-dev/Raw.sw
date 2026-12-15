package defpackage;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class hf4 {
    public Lazy coroutineScopeDelegate;
    private WeakReference<mh> _appContextHolder = new WeakReference<>(null);
    private final Lazy moduleEventEmitter$delegate = new z47(new gf4(0, this));

    public static /* synthetic */ void sendEvent$default(hf4 hf4Var, String str, Bundle bundle, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: sendEvent");
            return;
        }
        if ((i & 2) != 0) {
            bundle = Bundle.EMPTY;
        }
        hf4Var.sendEvent(str, bundle);
    }

    public ih7 converters() {
        return null;
    }

    public abstract mf4 definition();

    public mh getAppContext() {
        mh mhVar = this._appContextHolder.get();
        if (mhVar != null) {
            return mhVar;
        }
        p70.s("You attempted to access the app context before the module was created. Defer accessing the context until after the module initializes.");
        return null;
    }

    public final Lazy getCoroutineScopeDelegate() {
        Lazy lazy = this.coroutineScopeDelegate;
        if (lazy != null) {
            return lazy;
        }
        t73.J("coroutineScopeDelegate");
        throw null;
    }

    public final tf4 getRegistry() {
        return getAppContext().i;
    }

    public final p76 getRuntime() {
        mh mhVar = this._appContextHolder.get();
        r04 r04Var = mhVar != null ? mhVar.b : null;
        if (r04Var != null) {
            return r04Var;
        }
        p70.s("The module wasn't created! You can't access the hosting runtime.");
        return null;
    }

    public final p76 getRuntimeContext() {
        return getRuntime();
    }

    public final WeakReference<mh> get_appContextHolder$expo_modules_core_release() {
        return this._appContextHolder;
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Enum<TT;>;:Lexpo/modules/kotlin/types/Enumerable;>(TT;Landroid/os/Bundle;)V */
    public final void sendEvent(Enum r1, Bundle bundle) {
        r1.getClass();
        nu1 nu1Var = (nu1) this.moduleEventEmitter$delegate.getValue();
        if (nu1Var != null) {
            nu1Var.e(t78.t(r1), bundle);
        }
    }

    public final void setCoroutineScopeDelegate(Lazy lazy) {
        lazy.getClass();
        this.coroutineScopeDelegate = lazy;
    }

    public final void set_appContextHolder$expo_modules_core_release(WeakReference<mh> weakReference) {
        weakReference.getClass();
        this._appContextHolder = weakReference;
    }

    public static /* synthetic */ void sendEvent$default(hf4 hf4Var, Enum r1, Bundle bundle, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: sendEvent");
            return;
        }
        if ((i & 2) != 0) {
            bundle = Bundle.EMPTY;
        }
        hf4Var.sendEvent(r1, bundle);
    }

    public static /* synthetic */ void sendEvent$default(hf4 hf4Var, Enum r1, Map map, int i, Object obj) {
        if (obj != null) {
            c82.r("Super calls with default arguments not supported in this target, function: sendEvent");
            return;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        hf4Var.sendEvent(r1, map);
    }

    public static /* synthetic */ void getCoroutineScopeDelegate$annotations() {
    }

    public static /* synthetic */ void getRuntimeContext$annotations() {
    }

    public static /* synthetic */ void get_appContextHolder$expo_modules_core_release$annotations() {
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Enum<TT;>;:Lexpo/modules/kotlin/types/Enumerable;>(TT;Ljava/util/Map<Ljava/lang/String;+Ljava/lang/Object;>;)V */
    public final void sendEvent(Enum r1, Map map) {
        r1.getClass();
        nu1 nu1Var = (nu1) this.moduleEventEmitter$delegate.getValue();
        if (nu1Var != null) {
            nu1Var.b(t78.t(r1), map);
        }
    }

    public final void sendEvent(String str, Bundle bundle) {
        str.getClass();
        nu1 nu1Var = (nu1) this.moduleEventEmitter$delegate.getValue();
        if (nu1Var != null) {
            nu1Var.e(str, bundle);
        }
    }

    public final void sendEvent(String str, Map<String, ? extends Object> map) {
        str.getClass();
        map.getClass();
        nu1 nu1Var = (nu1) this.moduleEventEmitter$delegate.getValue();
        if (nu1Var != null) {
            nu1Var.b(str, map);
        }
    }
}
