package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.io.File;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k93 {
    public final /* synthetic */ int a = 2;
    public final Object b;

    public k93(l93 l93Var) {
        this.b = new WeakReference(l93Var);
    }

    public final void a(ix3 ix3Var, String str, Throwable th) {
        String str2;
        char c;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                str.getClass();
                if (th != null) {
                    str = bv0.i(str, ". ", th.getMessage());
                }
                l93 l93Var = (l93) ((WeakReference) obj).get();
                if (l93Var != null) {
                    switch (ix3Var.ordinal()) {
                        case 0:
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                            str2 = "ExpoModulesCoreJSLogger.onNewTrace";
                            break;
                        case 1:
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            str2 = "ExpoModulesCoreJSLogger.onNewDebug";
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            str2 = "ExpoModulesCoreJSLogger.onNewInfo";
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            str2 = "ExpoModulesCoreJSLogger.onNewWarning";
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            str2 = "ExpoModulesCoreJSLogger.onNewError";
                            break;
                        default:
                            c82.b();
                            break;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("message", str);
                    l93Var.sendEvent(str2, bundle);
                }
                break;
            case 1:
                String str3 = (String) obj;
                str.getClass();
                if (!lr4.a) {
                    StringBuilder sbO = dr0.o("[", ix3Var.x, "] ", str3, "\t");
                    sbO.append(str);
                    System.out.println((Object) sbO.toString());
                    if (th != null) {
                        System.out.println((Object) bv0.i(qs5.A(th), "\n", hl0.b0(th)));
                    }
                    break;
                } else {
                    ix3.y.getClass();
                    switch (ix3Var.ordinal()) {
                        case 0:
                        case 1:
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                            c = 3;
                            break;
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                            c = 4;
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                            c = 5;
                            break;
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                            c = 6;
                            break;
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                            c = 7;
                            break;
                        default:
                            c82.b();
                            break;
                    }
                    if (c == 3) {
                        Log.d(str3, str, th);
                        break;
                    } else if (c == 4) {
                        Log.i(str3, str, th);
                        break;
                    } else if (c == 5) {
                        Log.w(str3, str, th);
                        break;
                    } else if (c == 6) {
                        Log.e(str3, str, th);
                        break;
                    } else if (c == 7) {
                        Log.e(str3, str, th);
                        break;
                    }
                }
                break;
            default:
                str.getClass();
                g35 g35Var = (g35) obj;
                g35.a(g35Var, str);
                if (th != null) {
                    g35.a(g35Var, qs5.A(th) + "\n" + hl0.b0(th));
                }
                break;
        }
    }

    public k93(File file) {
        this.b = new g35(file);
    }

    public k93(String str) {
        this.b = str;
    }
}
