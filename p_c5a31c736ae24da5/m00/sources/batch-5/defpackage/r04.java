package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r04 extends p76 {
    public final WeakReference a;
    public final WeakReference b;
    public JSIContext c;
    public final qf4 d;
    public final JNIDeallocator e;
    public final qi2 f;
    public final bi0 g;

    public r04(mh mhVar, WeakReference weakReference) {
        this.a = weakReference;
        WeakReference weakReference2 = new WeakReference(mhVar);
        this.b = weakReference2;
        wu0 wu0Var = new wu0();
        wu0Var.set_appContextHolder$expo_modules_core_release(weakReference2);
        this.d = new qf4(wu0Var, null);
        this.e = new JNIDeallocator();
        this.f = new qi2(this);
        this.g = new bi0(0);
    }

    public final mh a() {
        return (mh) this.b.get();
    }

    public final bi0 b() {
        return this.g;
    }

    public final JNIDeallocator c() {
        return this.e;
    }

    public final JSIContext d() {
        JSIContext jSIContext = this.c;
        if (jSIContext != null) {
            return jSIContext;
        }
        t73.J("jsiContext");
        throw null;
    }

    public final qi2 e() {
        return this.f;
    }

    public final ReactApplicationContext f() {
        return (ReactApplicationContext) this.a.get();
    }
}
