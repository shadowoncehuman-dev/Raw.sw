package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class dc5 {
    public static final m36 a = new m36();
    public static final Object b = new Object();
    public static bj4 c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? r5.b(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static bj4 b() {
        bj4 bj4Var = new bj4(3);
        c = bj4Var;
        a.j(bj4Var);
        return c;
    }

    public static void c(Context context, boolean z) {
        boolean z2;
        cc5 cc5VarA;
        int i;
        if (z || c == null) {
            synchronized (b) {
                if (z || c == null) {
                    int i2 = 0;
                    try {
                        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                        try {
                            z2 = assetFileDescriptorOpenFd.getLength() > 0;
                            assetFileDescriptorOpenFd.close();
                        } catch (Throwable th) {
                            if (assetFileDescriptorOpenFd == null) {
                                throw th;
                            }
                            try {
                                assetFileDescriptorOpenFd.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (IOException unused) {
                        z2 = false;
                    }
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 28 && i3 != 30) {
                        File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length = file.length();
                        boolean z3 = file.exists() && length > 0;
                        File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        long length2 = file2.length();
                        boolean z4 = file2.exists() && length2 > 0;
                        try {
                            long jA = a(context);
                            File file3 = new File(context.getFilesDir(), "profileInstalled");
                            if (file3.exists()) {
                                try {
                                    cc5VarA = cc5.a(file3);
                                } catch (IOException unused2) {
                                    b();
                                    return;
                                }
                            } else {
                                cc5VarA = null;
                            }
                            if (cc5VarA != null && cc5VarA.c == jA && (i = cc5VarA.b) != 2) {
                                i2 = i;
                            } else if (!z2) {
                                i2 = 327680;
                            } else if (z3) {
                                i2 = 1;
                            } else if (z4) {
                                i2 = 2;
                            }
                            if (z && z4 && i2 != 1) {
                                i2 = 2;
                            }
                            if (cc5VarA != null && cc5VarA.b == 2 && i2 == 1 && length < cc5VarA.d) {
                                i2 = 3;
                            }
                            cc5 cc5Var = new cc5(jA, length2, 1, i2);
                            if (cc5VarA == null || !cc5VarA.equals(cc5Var)) {
                                try {
                                    cc5Var.b(file3);
                                } catch (IOException unused3) {
                                }
                            }
                            b();
                            return;
                        } catch (PackageManager.NameNotFoundException unused4) {
                            b();
                            return;
                        }
                    }
                    b();
                }
            }
        }
    }
}
