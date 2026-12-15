package defpackage;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zo0 {
    public final String a;
    public final kd b;
    public final Function2 c;

    public zo0(String str, kd kdVar, Function2 function2) {
        str.getClass();
        function2.getClass();
        this.a = str;
        this.b = kdVar;
        this.c = function2;
        kdVar.a.a.getClass();
    }

    public final void a(Dynamic dynamic, View view, mh mhVar) throws id5 {
        CodedException unexpectedException;
        try {
            Function2 function2 = this.c;
            view.getClass();
            z47 z47Var = this.b.c;
            ((hh7) z47Var.getValue()).a();
            function2.invoke(view, ((hh7) z47Var.getValue()).b(dynamic, mhVar, false));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof ok0) {
                ok0 ok0Var = (ok0) th;
                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            nh3 nh3VarB = iz5.a.b(view.getClass());
            String str = this.a;
            str.getClass();
            throw new id5("Cannot set prop '" + str + "' on view '" + nh3VarB + "'", unexpectedException);
        }
    }
}
