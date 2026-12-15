package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.MenuItem;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g36 implements cc3, kv6, gc7, mx, an8 {
    public final Object x;

    public g36(Context context, int i) {
        boolean zIsEmpty;
        switch (i) {
            case 4:
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                this.x = sharedPreferences;
                File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
                if (file.exists()) {
                    return;
                }
                try {
                    if (file.createNewFile()) {
                        synchronized (this) {
                            zIsEmpty = sharedPreferences.getAll().isEmpty();
                        }
                        if (zIsEmpty) {
                            return;
                        }
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        synchronized (this) {
                            sharedPreferences.edit().clear().commit();
                        }
                        return;
                    }
                    return;
                } catch (IOException e) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                        return;
                    }
                    return;
                }
            default:
                this.x = new WeakReference(context);
                return;
        }
    }

    public static String c(String str, String str2) {
        return str + "|T|" + str2 + "|*";
    }

    public static boolean e(long j, String str) {
        Object z46Var;
        str.getClass();
        try {
            z46Var = Long.valueOf(new JSONObject(str).getLong("timestamp"));
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        Long l = (Long) z46Var;
        return l != null && l.longValue() >= j;
    }

    @Override // defpackage.mx
    public void a(xp0 xp0Var) {
        ((yo2) this.x).a(xp0Var);
    }

    public void b(or1 or1Var, int i) {
        h36 h36Var = (h36) this.x;
        ax axVar = ((ad1) h36Var).b;
        if (or1Var == null) {
            axVar.e(i, null);
            return;
        }
        m23 m23Var = h36Var.d;
        or1Var.m0();
        l23 l23VarCreateImageTranscoder = m23Var.createImageTranscoder(or1Var.y, h36Var.c);
        l23VarCreateImageTranscoder.getClass();
        ky kyVar = h36Var.e;
        xb5 xb5Var = kyVar.c;
        xb5Var.c(kyVar, "ResizeAndRotateProducer");
        d23 d23Var = kyVar.a;
        be1 be1Var = h36Var.h.b;
        be1Var.getClass();
        qa4 qa4Var = (qa4) be1Var.y;
        ya4 ya4Var = new ya4(qa4Var, qa4Var.G[0]);
        try {
            try {
                u66 u66Var = d23Var.i;
                k36 k36Var = d23Var.h;
                or1Var.m0();
                sw swVarB = l23VarCreateImageTranscoder.b(or1Var, ya4Var, u66Var, k36Var, or1Var.G);
                int i2 = swVarB.y;
                if (i2 == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                j33 j33VarJ = h36Var.j(or1Var, d23Var.h, swVarB, l23VarCreateImageTranscoder.a());
                s71 s71VarM0 = s71.m0(ya4Var.i());
                try {
                    or1 or1Var2 = new or1(s71VarM0);
                    or1Var2.y = (sz2) swVarB.z;
                    try {
                        or1Var2.Z();
                        xb5Var.g(kyVar, "ResizeAndRotateProducer", j33VarJ);
                        if (i2 != 1) {
                            i |= 16;
                        }
                        axVar.e(i, or1Var2);
                        or1Var2.close();
                        s71VarM0.close();
                        ya4Var.close();
                    } catch (Throwable th) {
                        or1Var2.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    s71.w(s71VarM0);
                    throw th2;
                }
            } catch (Throwable th3) {
                ya4Var.close();
                throw th3;
            }
        } catch (Exception e) {
            xb5Var.e(kyVar, "ResizeAndRotateProducer", e, null);
            if ((i & 1) == 1) {
                axVar.c(e);
            }
            ya4Var.close();
        }
    }

    public void d(float f, boolean z, boolean z2) {
        int i;
        fe6 fe6Var = (fe6) this.x;
        float fG = j93.g(f, 0.0f, 1.0f);
        if (fG == 0.0f) {
            i = 1;
        } else {
            i = fG == 1.0f ? 2 : 3;
        }
        short s = (short) i;
        EventDispatcher reactEventDispatcher = fe6Var.getReactEventDispatcher();
        if (reactEventDispatcher != null) {
            reactEventDispatcher.e(new vf6(t73.s(fe6Var), fe6Var.getId(), fG, z, z2, s));
        }
    }

    public boolean f(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((an8[]) this.x)[i].f(cls)) {
                return true;
            }
        }
        return false;
    }

    public void g(Date date, Function1 function1) {
        long jMax = Long.max(date.getTime(), new Date().getTime() - 86400000);
        g35 g35Var = (g35) this.x;
        tr2 tr2Var = new tr2(this, jMax);
        g35Var.getClass();
        i35 i35Var = g35.b;
        f35 f35Var = new f35(g35Var, tr2Var, function1, 0);
        i35Var.getClass();
        i35.a.execute(new h35(0, f35Var));
    }

    @Override // defpackage.kv6
    public Iterator h(qi2 qi2Var, CharSequence charSequence) {
        return new iv6(this, qi2Var, charSequence, 1);
    }

    public void i(int i) {
        ((WebSettingsBoundaryInterface) this.x).setForceDark(i);
    }

    public void j() {
        ((WebSettingsBoundaryInterface) this.x).setForceDarkBehavior(2);
    }

    public nn8 k(Class cls) {
        for (int i = 0; i < 2; i++) {
            an8 an8Var = ((an8[]) this.x)[i];
            if (an8Var.f(cls)) {
                return an8Var.k(cls);
            }
        }
        c82.r("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    public void l(boolean z) {
        ((WebSettingsBoundaryInterface) this.x).setPaymentRequestEnabled(z);
    }

    @Override // defpackage.gc7
    public boolean onMenuItemClick(MenuItem menuItem) {
        return ((ic7) this.x).f.onMenuItemSelected(0, menuItem);
    }

    public g36(File file) {
        this.x = new g35(file);
    }

    public /* synthetic */ g36(Object obj) {
        this.x = obj;
    }
}
