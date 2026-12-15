package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import expo.modules.adapters.react.NativeModulesProxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class wq6 implements il2, rw7 {
    public static volatile wq6 A;
    public static final wq6 B = new wq6(true, null, null);
    public boolean x;
    public Object y;
    public Object z;

    public wq6(boolean z, String str, Exception exc) {
        this.x = z;
        this.y = str;
        this.z = exc;
    }

    public static wq6 c(Context context) {
        if (A == null) {
            synchronized (wq6.class) {
                try {
                    if (A == null) {
                        Context applicationContext = context.getApplicationContext();
                        wq6 wq6Var = new wq6();
                        wq6Var.z = new HashSet();
                        wq6Var.y = new cj2(new ep2(new h10(applicationContext, false)), new vq6(wq6Var));
                        A = wq6Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return A;
    }

    public static wq6 i(String str) {
        return new wq6(false, str, null);
    }

    public static wq6 j(String str, Exception exc) {
        return new wq6(false, str, exc);
    }

    public void a() throws rs {
        int iS = new t58(new s00((ContextWrapper) this.y)).s(15);
        if (iS == -2) {
            throw new rs("Biometric authentication is unsupported", 0);
        }
        if (iS == -1) {
            throw new rs("Biometric authentication status is unknown", 0);
        }
        if (iS != 1) {
            if (iS == 15) {
                throw new rs("An update is required before the biometrics can be used", 0);
            }
            if (iS == 11) {
                throw new rs("No biometrics are currently enrolled", 0);
            }
            if (iS != 12) {
                return;
            }
        }
        throw new rs("No hardware available for biometric authentication. Use expo-local-authentication to check if the device supports it", 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object b(Cipher cipher, vs vsVar, tt0 tt0Var) {
        ss ssVar;
        Cipher cipher2;
        if (tt0Var instanceof ss) {
            ssVar = (ss) tt0Var;
            int i = ssVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ssVar.z = i - Integer.MIN_VALUE;
            } else {
                ssVar = new ss(this, tt0Var);
            }
        } else {
            ssVar = new ss(this, tt0Var);
        }
        Object objF = ssVar.x;
        int i2 = ssVar.z;
        if (i2 == 0) {
            tn2.C(objF);
            if (!vsVar.b) {
                return cipher;
            }
            ssVar.z = 1;
            objF = f(cipher, vsVar, ssVar);
            Object obj = ov0.x;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objF);
        }
        r57 r57Var = ((t00) objF).a;
        if (r57Var == null || (cipher2 = (Cipher) r57Var.z) == null) {
            throw new rs("Couldn't get cipher from authentication result", 0);
        }
        return cipher2;
    }

    public void d(Object obj) {
        Object obj2;
        WritableMap writableMap;
        qf4 qf4Var;
        xw7 xw7VarC;
        String str = (String) this.y;
        View view = (View) this.z;
        Context context = view.getContext();
        context.getClass();
        NativeModulesProxy nativeModulesProxyO = ak4.o((ReactContext) context);
        if (nativeModulesProxyO == null) {
            return;
        }
        mh mhVar = nativeModulesProxyO.getKotlinInteropModuleRegistry().a;
        if (!this.x) {
            tf4 tf4Var = mhVar.i;
            tf4Var.getClass();
            Class<?> cls = view.getClass();
            Iterator it = tf4Var.y.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    qf4Var = null;
                    break;
                } else {
                    qf4Var = (qf4) ((Map.Entry) it.next()).getValue();
                    if (tf4.c(qf4Var, cls) == null) {
                        qf4Var = null;
                    }
                }
            } while (qf4Var == null);
            jm4 jm4Var = (qf4Var == null || (xw7VarC = tf4.c(qf4Var, view.getClass())) == null) ? null : xw7VarC.f;
            ix3 ix3Var = ix3.C;
            if (jm4Var == null) {
                su0.a.b(ix3Var, "⚠️ Cannot get callbacks for " + view.getClass(), null);
                return;
            }
            String[] strArr = (String[]) jm4Var.y;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    su0.a.b(ix3Var, "⚠️ Event " + str + " wasn't exported from " + view.getClass(), null);
                    return;
                }
                if (t73.d(strArr[i], str)) {
                    this.x = true;
                    break;
                }
                i++;
            }
        }
        mhVar.getClass();
        try {
            obj2 = mhVar.a.a.get(ou1.class);
        } catch (Exception unused) {
            obj2 = null;
        }
        ou1 ou1Var = (ou1) obj2;
        ji3 ji3Var = ou1Var == null ? null : new ji3(ou1Var, mhVar.b.a);
        if (ji3Var != null) {
            Object objH = uo4.h(6, obj);
            if ((objH instanceof Unit) || objH == null) {
                writableMap = null;
            } else if (objH instanceof WritableMap) {
                writableMap = (WritableMap) objH;
            } else {
                WritableMap writableMapCreateMap = Arguments.createMap();
                un2.L(writableMapCreateMap, objH, "payload");
                writableMap = writableMapCreateMap;
            }
            str.getClass();
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) ji3Var.b.get();
            if (reactApplicationContext == null) {
                return;
            }
            t73.n(reactApplicationContext).e(new ii3(t73.s(view), view.getId(), str, writableMap, null));
        }
    }

    public void e() {
        if (this.x || ((HashSet) this.z).isEmpty()) {
            return;
        }
        cj2 cj2Var = (cj2) this.y;
        ep2 ep2Var = (ep2) cj2Var.A;
        boolean z = false;
        cj2Var.y = ((ConnectivityManager) ep2Var.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) ep2Var.get()).registerDefaultNetworkCallback((km4) cj2Var.B);
            z = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.x = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object f(Cipher cipher, vs vsVar, tt0 tt0Var) throws rs {
        ts tsVar;
        if (tt0Var instanceof ts) {
            tsVar = (ts) tt0Var;
            int i = tsVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tsVar.z = i - Integer.MIN_VALUE;
            } else {
                tsVar = new ts(this, tt0Var);
            }
        } else {
            tsVar = new ts(this, tt0Var);
        }
        Object objF = tsVar.x;
        int i2 = tsVar.z;
        try {
            if (i2 == 0) {
                tn2.C(objF);
                if (this.x) {
                    throw new rs("Authentication is already in progress", 0);
                }
                this.x = true;
                a();
                Object obj = ((uf4) this.z).a.get(uj7.class);
                obj.getClass();
                Activity currentActivity = ((uj7) obj).a.getCurrentActivity();
                xf2 xf2Var = currentActivity instanceof xf2 ? (xf2) currentActivity : null;
                if (xf2Var == null) {
                    throw new rs("Cannot display biometric prompt when the app is not in the foreground", 0);
                }
                t58 t58Var = new t58(xf2Var, (ReactApplicationContext) this.y, vsVar.a, vsVar.c);
                ra1 ra1Var = xj1.a;
                pq2 pq2Var = n04.a.z;
                ii iiVar = new ii(t58Var, cipher, null, 2);
                tsVar.z = 1;
                objF = qj8.F(pq2Var, iiVar, tsVar);
                ov0 ov0Var = ov0.x;
                if (objF == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(objF);
            }
            this.x = false;
            return objF;
        } catch (Throwable th) {
            this.x = false;
            throw th;
        }
    }

    public void g(Throwable th) {
        l74 l74Var = (l74) this.z;
        if (th instanceof UnsupportedOperationException) {
            q40.J("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
        } else {
            q40.m("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
        }
        sq7.G(l74Var.t);
        if (this.x) {
            l74Var.p((r64) this.y);
        }
    }

    public String h() {
        return (String) this.y;
    }

    public void onSuccess(Object obj) {
        l74 l74Var = (l74) this.z;
        r64 r64Var = (r64) this.y;
        boolean z = this.x;
        ml6.N(l74Var.t, (s64) obj);
        sq7.G(l74Var.t);
        if (z) {
            l74Var.p(r64Var);
        }
    }
}
