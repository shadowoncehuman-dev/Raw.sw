package defpackage;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rk7 implements si7, hm2, gm5 {
    public final JavaScriptTypedArray x;

    public rk7(JavaScriptTypedArray javaScriptTypedArray) {
        javaScriptTypedArray.getClass();
        this.x = javaScriptTypedArray;
    }

    public final JavaScriptTypedArray a() {
        return this.x;
    }

    public final Object get(int i) {
        if (i >= 0) {
            JavaScriptTypedArray javaScriptTypedArray = this.x;
            if (i < javaScriptTypedArray.getLength()) {
                return new gk7(javaScriptTypedArray.read2Byte(i * 2));
            }
        }
        a66.a();
        return null;
    }

    public final int getLength() {
        return this.x.getLength();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a3(this);
    }
}
