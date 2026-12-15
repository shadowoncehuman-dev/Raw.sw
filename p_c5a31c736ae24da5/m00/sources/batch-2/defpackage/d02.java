package defpackage;

import android.content.Context;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.runtime.JSRuntimeFactory;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d02 {
    public final WeakReference a;
    public final ArrayList b;
    public final String c;
    public final fs5 d;
    public final ArrayList e;
    public final JSRuntimeFactory f;

    public d02(WeakReference weakReference, ArrayList arrayList, String str, String str2, ArrayList arrayList2, JSRuntimeFactory jSRuntimeFactory) {
        ec1 ec1Var = new ec1();
        this.a = weakReference;
        this.b = arrayList;
        this.c = str2;
        this.d = ec1Var;
        this.e = arrayList2;
        this.f = jSRuntimeFactory;
    }

    public final JSBundleLoader a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            a66.m("Unable to get concrete Context");
            return null;
        }
        ArrayList arrayList = this.e;
        String str = (String) ij6.Q(ij6.V(gl0.u0(arrayList), new ul(22, this)));
        String str2 = str != null ? str : null;
        if (str2 != null) {
            return u17.h0(str2, "assets://", false) ? JSBundleLoader.Companion.createAssetLoader(context, str2, true) : JSBundleLoader.Companion.createFileLoader(str2);
        }
        JSBundleLoader.Companion companion = JSBundleLoader.Companion;
        String str3 = (String) ij6.Q(ij6.V(new cl(1, arrayList), new ul(21, this)));
        if (str3 == null) {
            str3 = this.c;
        }
        return companion.createAssetLoader(context, "assets://" + str3, true);
    }

    public final void b(Exception exc) {
        ArrayList<tr5> arrayList = this.e;
        if (arrayList.isEmpty()) {
            throw exc;
        }
        for (tr5 tr5Var : arrayList) {
            Boolean bool = (Boolean) ij6.Q(ij6.V(new cl(1, arrayList), new ul(20)));
            tr5Var.e(exc, bool != null ? bool.booleanValue() : false);
        }
    }
}
