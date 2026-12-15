package defpackage;

import expo.modules.kotlin.jni.JavaScriptTypedArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class za3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ JavaScriptTypedArray y;

    public /* synthetic */ za3(JavaScriptTypedArray javaScriptTypedArray, int i) {
        this.x = i;
        this.y = javaScriptTypedArray;
    }

    public final Object invoke() {
        double d;
        int i = this.x;
        JavaScriptTypedArray javaScriptTypedArray = this.y;
        switch (i) {
            case 0:
                return JavaScriptTypedArray.d(javaScriptTypedArray);
            case 1:
                d = javaScriptTypedArray.getProperty("length").getDouble();
                break;
            case 2:
                d = javaScriptTypedArray.getProperty("byteLength").getDouble();
                break;
            default:
                d = javaScriptTypedArray.getProperty("byteOffset").getDouble();
                break;
        }
        return Integer.valueOf((int) d);
    }
}
