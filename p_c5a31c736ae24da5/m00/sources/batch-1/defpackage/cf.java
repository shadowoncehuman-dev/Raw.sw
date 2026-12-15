package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class cf {
    public static final tj6 x = new tj6(new af8(3));
    public static int y = -100;
    public static sv3 z = null;
    public static sv3 A = null;
    public static Boolean B = null;
    public static boolean C = false;
    public static final tk D = new tk(0);
    public static final Object E = new Object();
    public static final Object F = new Object();

    public static boolean c(Context context) {
        if (B == null) {
            try {
                int i = ei.x;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ei.class), di.a() | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
                if (bundle != null) {
                    B = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                B = Boolean.FALSE;
            }
        }
        return B.booleanValue();
    }

    public static void f(qf qfVar) {
        synchronized (E) {
            try {
                tk tkVar = D;
                tkVar.getClass();
                jk jkVar = new jk(tkVar);
                while (jkVar.hasNext()) {
                    cf cfVar = (cf) ((WeakReference) jkVar.next()).get();
                    if (cfVar == qfVar || cfVar == null) {
                        jkVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void l(int i) {
        if (i != -1 && i != 0 && i != 1 && i != 2 && i != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (y != i) {
            y = i;
            synchronized (E) {
                try {
                    tk tkVar = D;
                    tkVar.getClass();
                    jk jkVar = new jk(tkVar);
                    while (jkVar.hasNext()) {
                        cf cfVar = (cf) ((WeakReference) jkVar.next()).get();
                        if (cfVar != null) {
                            ((qf) cfVar).n(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean h(int i);

    public abstract void i(int i);

    public abstract void j(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void m(CharSequence charSequence);
}
