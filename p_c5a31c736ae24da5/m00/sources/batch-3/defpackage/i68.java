package defpackage;

import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i68 extends p76 {
    public JSIContext a;
    public final WeakReference b;
    public final qi2 c = new qi2(this);
    public final bi0 d = new bi0(0);
    public final JNIDeallocator e = new JNIDeallocator();

    public i68(mh mhVar, WeakReference weakReference) {
        this.b = new WeakReference(mhVar);
    }

    @Override // defpackage.p76
    public final mh a() {
        return (mh) this.b.get();
    }

    @Override // defpackage.p76
    public final bi0 b() {
        return this.d;
    }

    @Override // defpackage.p76
    public final JNIDeallocator c() {
        return this.e;
    }

    @Override // defpackage.p76
    public final JSIContext d() {
        JSIContext jSIContext = this.a;
        if (jSIContext != null) {
            return jSIContext;
        }
        t73.J("jsiContext");
        throw null;
    }

    @Override // defpackage.p76
    public final qi2 e() {
        return this.c;
    }
}
