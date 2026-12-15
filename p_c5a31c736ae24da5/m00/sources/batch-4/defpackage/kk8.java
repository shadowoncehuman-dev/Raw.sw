package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kk8 {
    public static volatile ey4 a = a1.x;
    public static final Object b = new Object();

    /* JADX WARN: Code duplicated, block: B:29:0x0079 */
    /* JADX WARN: Code duplicated, block: B:33:0x0089 */
    public static boolean a(Uri uri, Context context) {
        String authority = uri.getAuthority();
        boolean z = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (a.b()) {
            return ((Boolean) a.a()).booleanValue();
        }
        synchronized (b) {
            try {
                if (a.b()) {
                    return ((Boolean) a.a()).booleanValue();
                }
                if ("com.google.android.gms".equals(context.getPackageName())) {
                    try {
                        if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                            z = true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                } else {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                        try {
                            if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                z = true;
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                }
                a = new ra5(Boolean.valueOf(z));
                return ((Boolean) a.a()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
