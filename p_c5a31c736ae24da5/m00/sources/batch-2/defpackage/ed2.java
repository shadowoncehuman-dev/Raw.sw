package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ed2 {
    public static final mr6 a = new mr6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final np6 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new b7(2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new np6(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((yc2) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static dd2 b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceL;
        mr6 mr6Var = a;
        Trace.beginSection(xq7.V("getFontSync"));
        try {
            Typeface typeface = (Typeface) mr6Var.h(str);
            if (typeface != null) {
                dd2 dd2Var = new dd2(typeface);
                Trace.endSection();
                return dd2Var;
            }
            try {
                dc1 dc1VarA = xc2.a(context, list);
                List list2 = dc1VarA.b;
                int i3 = dc1VarA.a;
                if (i3 == 0) {
                    qd2[] qd2VarArr = (qd2[]) list2.get(0);
                    if (qd2VarArr == null || qd2VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = qd2VarArr.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i5 = qd2VarArr[i4].f;
                            if (i5 != 0) {
                                if (i5 >= 0) {
                                    i2 = i5;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    dd2 dd2Var2 = new dd2(i2);
                    Trace.endSection();
                    return dd2Var2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    qd2[] qd2VarArr2 = (qd2[]) list2.get(0);
                    un2 un2Var = wi7.a;
                    Trace.beginSection(xq7.V("TypefaceCompat.createFromFontInfo"));
                    try {
                        typefaceL = wi7.a.l(context, qd2VarArr2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    un2 un2Var2 = wi7.a;
                    Trace.beginSection(xq7.V("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceL = wi7.a.m(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceL == null) {
                    dd2 dd2Var3 = new dd2(-3);
                    Trace.endSection();
                    return dd2Var3;
                }
                mr6Var.m(str, typefaceL);
                dd2 dd2Var4 = new dd2(typefaceL);
                Trace.endSection();
                return dd2Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                dd2 dd2Var5 = new dd2(-1);
                Trace.endSection();
                return dd2Var5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
