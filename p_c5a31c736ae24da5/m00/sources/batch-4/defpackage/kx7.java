package defpackage;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kx7 {
    public qf4 a;
    public final xw7 b;
    public final String c;

    public kx7(qf4 qf4Var, xw7 xw7Var, String str) {
        xw7Var.getClass();
        this.a = qf4Var;
        this.b = xw7Var;
        this.c = str;
        Collection collectionValues = xw7Var.c.values();
        if (collectionValues == null || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((zo0) it.next()).getClass();
            }
        }
    }

    public final k14 a() {
        k14 k14Var = new k14();
        jm4 jm4Var = this.b.f;
        if (jm4Var != null) {
            for (String str : (String[]) jm4Var.y) {
                k14Var.put(qj8.t(str), y14.R(new Pair("registrationName", str)));
            }
        }
        return k14Var.b();
    }

    public final String b() {
        String str = this.c;
        return str == null ? bv0.i(this.a.c(), "_", this.b.d) : str;
    }

    public final void c(View view) {
        CodedException unexpectedException;
        CodedException codedException;
        xw7 xw7Var = this.b;
        view.getClass();
        try {
            Function1 function1 = xw7Var.e;
            if (function1 != null) {
                function1.invoke(view);
            }
        } catch (Throwable th) {
            if ((view instanceof cu1) || (view instanceof gt1)) {
                return;
            }
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else {
                if (th instanceof ok0) {
                    ok0 ok0Var = (ok0) th;
                    unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
                codedException = unexpectedException;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.Error, "❌ '" + view + "' wasn't able to destroy itself", codedException);
            xw7Var.getClass();
            xw7.a(view, codedException);
        }
    }

    public final void d(View view) {
        CodedException unexpectedException;
        CodedException codedException;
        view.getClass();
        Function1 function1 = this.b.g;
        if (function1 != null) {
            try {
                function1.invoke(view);
            } catch (Throwable th) {
                try {
                    if (th instanceof CodedException) {
                        codedException = (CodedException) th;
                    } else {
                        codedException = th instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th).getMessage(), ((ok0) th).getCause()) : new UnexpectedException(th);
                    }
                    throw new kx4("Error occurred when invoking 'onViewDidUpdateProps' on '" + iz5.a.b(view.getClass()).j() + "'", codedException);
                } catch (Throwable th2) {
                    if ((view instanceof cu1) || (view instanceof gt1)) {
                        return;
                    }
                    if (th2 instanceof CodedException) {
                        unexpectedException = (CodedException) th2;
                    } else if (th2 instanceof ok0) {
                        ok0 ok0Var = (ok0) th2;
                        unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th2);
                    }
                    lx3 lx3Var = su0.a;
                    String str = "❌ Error occurred when invoking 'onViewDidUpdateProps' on '" + view.getClass().getSimpleName() + "'";
                    lx3Var.getClass();
                    lx3Var.b(ix3.Error, str, unexpectedException);
                    xw7.a(view, unexpectedException);
                }
            }
        }
    }

    public final ArrayList e(View view, ReadableMap readableMap) {
        CodedException codedException;
        view.getClass();
        readableMap.getClass();
        Map map = this.b.c;
        ArrayList arrayList = new ArrayList();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            zo0 zo0Var = (zo0) map.get(strNextKey);
            if (zo0Var != null) {
                try {
                    Dynamic dynamic = readableMap.getDynamic(strNextKey);
                    mh appContext = this.a.a.getAppContext();
                    dynamic.getClass();
                    appContext.getClass();
                    zo0Var.a(dynamic, view, appContext);
                } catch (Throwable th) {
                    try {
                        if (!((view instanceof cu1) || (view instanceof gt1))) {
                            if (th instanceof CodedException) {
                                codedException = (CodedException) th;
                            } else {
                                codedException = th instanceof ok0 ? new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ((ok0) th).getMessage(), ((ok0) th).getCause()) : new UnexpectedException(th);
                            }
                            lx3 lx3Var = su0.a;
                            String str = "❌ Cannot set the '" + b() + "' prop on the '" + view + "'";
                            lx3Var.getClass();
                            lx3Var.b(ix3.Error, str, codedException);
                            xw7.a(view, codedException);
                        }
                    } catch (Throwable th2) {
                        arrayList.add(strNextKey);
                        throw th2;
                    }
                }
                arrayList.add(strNextKey);
            }
        }
        return arrayList;
    }
}
