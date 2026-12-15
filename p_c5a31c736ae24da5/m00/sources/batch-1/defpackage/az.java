package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class az extends jp4 {
    public final Function1 a;

    public az(Function1 function1) {
        function1.getClass();
        this.a = function1;
    }

    @Override // defpackage.jp4, defpackage.hh7
    public boolean a() {
        return this instanceof ui7;
    }

    @Override // defpackage.hh7
    public final ExpectedType c() {
        return new ExpectedType(new aw0[]{aw0.L});
    }

    @Override // defpackage.jp4
    public final Object d(Object obj, mh mhVar, boolean z) {
        return (si7) this.a.invoke((JavaScriptTypedArray) obj);
    }
}
