package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.android.core.ScreenshotEventProcessor;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.v0;
import io.sentry.android.core.y0;
import io.sentry.clientreport.b;
import io.sentry.config.a;
import io.sentry.d7;
import io.sentry.f5;
import io.sentry.m1;
import io.sentry.r4;
import io.sentry.u5;
import io.sentry.util.c;
import io.sentry.v4;
import io.sentry.y5;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class k60 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k60(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01e2 */
    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        ServiceInfo serviceInfo;
        String str;
        int i;
        ComponentName componentNameStartService;
        o77 o77VarF;
        int i2 = -1;
        int i3 = 0;
        String str2 = null;
        switch (this.a) {
            case 0:
                n60 n60Var = (n60) this.b;
                ja0 ja0Var = (ja0) this.c;
                n60Var.g.d(ja0Var);
                jj1 jj1Var = n60Var.a;
                jj1Var.getClass();
                synchronized (jj1Var.l) {
                    try {
                        ArrayList arrayListV = ml6.v(ja0Var);
                        int size = arrayListV.size();
                        while (i3 < size) {
                            String str3 = (String) arrayListV.get(i3);
                            jj1Var.a.remove(str3);
                            jj1Var.g.remove(str3);
                            i3++;
                        }
                    } catch (IOException e) {
                        so4 so4Var = jj1Var.c;
                        e.getMessage();
                        so4Var.getClass();
                    }
                    break;
                }
                return null;
            case 1:
                y21 y21Var = (y21) this.b;
                byte[] bArr = (byte[]) this.c;
                boolean z = y21Var.A;
                Bitmap bitmapJ = pb6.j(bArr, bArr.length, y21Var.z);
                return (!z || Build.VERSION.SDK_INT < 31) ? bitmapJ : ym.f(bitmapJ);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                y21 y21Var2 = (y21) this.b;
                Uri uri = (Uri) this.c;
                w21 w21VarM = y21Var2.y.m();
                int i4 = y21Var2.z;
                boolean z2 = y21Var2.A;
                try {
                    f31 f31Var = new f31(uri);
                    a81 a81Var = (a81) w21VarM;
                    a81Var.e(f31Var);
                    byte[] bArrCopyOf = new byte[1024];
                    int i5 = 0;
                    while (i3 != -1) {
                        if (i5 == bArrCopyOf.length) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                        }
                        i3 = a81Var.read(bArrCopyOf, i5, bArrCopyOf.length - i5);
                        if (i3 != -1) {
                            i5 += i3;
                        }
                    }
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i5);
                    Bitmap bitmapJ2 = pb6.j(bArrCopyOf2, bArrCopyOf2.length, i4);
                    if (z2 && Build.VERSION.SDK_INT >= 31) {
                        bitmapJ2 = ym.f(bitmapJ2);
                        break;
                    }
                    return bitmapJ2;
                } finally {
                    ((a81) w21VarM).close();
                }
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                Context context = (Context) this.b;
                Intent intent = (Intent) this.c;
                fk6 fk6VarD = fk6.D();
                fk6VarD.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                ((ArrayDeque) fk6VarD.A).offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (fk6VarD) {
                    try {
                        String str4 = (String) fk6VarD.x;
                        if (str4 != null) {
                            str2 = str4;
                        } else {
                            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context.getPackageName().equals(serviceInfo.packageName) || (str = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            } else {
                                if (str.startsWith(".")) {
                                    fk6VarD.x = context.getPackageName() + serviceInfo.name;
                                } else {
                                    fk6VarD.x = serviceInfo.name;
                                }
                                str2 = (String) fk6VarD.x;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str2 != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str2));
                    }
                    intent2.setClassName(context.getPackageName(), str2);
                }
                try {
                    if (fk6VarD.G(context)) {
                        componentNameStartService = vv.E(context, intent2);
                    } else {
                        componentNameStartService = context.startService(intent2);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i2 = 404;
                    }
                } catch (IllegalStateException e2) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e2);
                    i = 402;
                    i2 = i;
                } catch (SecurityException e3) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e3);
                    i = 401;
                    i2 = i;
                }
                return Integer.valueOf(i2);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ry3 ry3Var = (ry3) this.b;
                String str5 = (String) this.c;
                if (!ry3Var.J) {
                    return ez3.b(ry3Var.getContext(), str5, null);
                }
                Context context2 = ry3Var.getContext();
                HashMap map = ez3.a;
                return ez3.b(context2, str5, "asset_" + str5);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return ez3.d((InputStream) this.b, (String) this.c);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return ez3.g(null, (ZipInputStream) this.b, (String) this.c);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.b;
                String str6 = (String) this.c;
                o77 o77Var = reactHostImpl.x;
                Executor executor = reactHostImpl.d;
                if (o77Var != null) {
                    reactHostImpl.n.i("reload()", "Waiting for destroy to finish, before reloading React Native.");
                    o77VarF = o77Var.b(new xo5(reactHostImpl, str6, 3), executor);
                    if (o77VarF == null) {
                        o77VarF = reactHostImpl.f(str6);
                    }
                } else {
                    o77VarF = reactHostImpl.f(str6);
                }
                return o77VarF.b(new bp5(1), xq7.b).b(new ap5(reactHostImpl, 2), executor);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                yl7 yl7Var = (yl7) this.b;
                Boolean bool = (Boolean) this.c;
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(yl7Var.a);
                bool.getClass();
                hf8 hf8Var = firebaseAnalytics.a;
                hf8Var.getClass();
                hf8Var.a(new re8(hf8Var, bool));
                return null;
            case 9:
                yl7 yl7Var2 = (yl7) this.b;
                String str7 = (String) this.c;
                hf8 hf8Var2 = FirebaseAnalytics.getInstance(yl7Var2.a).a;
                hf8Var2.getClass();
                hf8Var2.a(new qe8(hf8Var2, str7));
                return null;
            case 10:
                m1 m1Var = (m1) this.b;
                d7 d7Var = (d7) this.c;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f5.d), 512);
                    try {
                        m1Var.a(d7Var, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray;
                    } catch (Throwable th2) {
                        try {
                            bufferedWriter.close();
                            break;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream.close();
                        break;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            case 11:
                m1 m1Var2 = (m1) this.b;
                u5 u5Var = (u5) this.c;
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream2, f5.d), 512);
                    try {
                        m1Var2.a(u5Var, bufferedWriter2);
                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                        bufferedWriter2.close();
                        byteArrayOutputStream2.close();
                        return byteArray2;
                    } catch (Throwable th6) {
                        try {
                            bufferedWriter2.close();
                            break;
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayOutputStream2.close();
                        break;
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                    throw th8;
                }
            case 12:
                m1 m1Var3 = (m1) this.b;
                v4 v4Var = (v4) this.c;
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter3 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream3, f5.d), 512);
                    try {
                        m1Var3.a(v4Var, bufferedWriter3);
                        byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                        bufferedWriter3.close();
                        byteArrayOutputStream3.close();
                        return byteArray3;
                    } catch (Throwable th10) {
                        try {
                            bufferedWriter3.close();
                            break;
                        } catch (Throwable th11) {
                            th10.addSuppressed(th11);
                        }
                        throw th10;
                    }
                } catch (Throwable th12) {
                    try {
                        byteArrayOutputStream3.close();
                        break;
                    } catch (Throwable th13) {
                        th12.addSuppressed(th13);
                    }
                    throw th12;
                }
            case 13:
                m1 m1Var4 = (m1) this.b;
                b bVar = (b) this.c;
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter4 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream4, f5.d), 512);
                    try {
                        m1Var4.a(bVar, bufferedWriter4);
                        byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                        bufferedWriter4.close();
                        byteArrayOutputStream4.close();
                        return byteArray4;
                    } catch (Throwable th14) {
                        try {
                            bufferedWriter4.close();
                            break;
                        } catch (Throwable th15) {
                            th14.addSuppressed(th15);
                        }
                        throw th14;
                    }
                } catch (Throwable th16) {
                    try {
                        byteArrayOutputStream4.close();
                        break;
                    } catch (Throwable th17) {
                        th16.addSuppressed(th17);
                    }
                    throw th16;
                }
            case 14:
                m1 m1Var5 = (m1) this.b;
                y5 y5Var = (y5) this.c;
                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter5 = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream5, f5.d), 512);
                    try {
                        m1Var5.a(y5Var, bufferedWriter5);
                        byte[] byteArray5 = byteArrayOutputStream5.toByteArray();
                        bufferedWriter5.close();
                        byteArrayOutputStream5.close();
                        return byteArray5;
                    } catch (Throwable th18) {
                        try {
                            bufferedWriter5.close();
                            break;
                        } catch (Throwable th19) {
                            th18.addSuppressed(th19);
                        }
                        throw th18;
                    }
                } catch (Throwable th20) {
                    try {
                        byteArrayOutputStream5.close();
                        break;
                    } catch (Throwable th21) {
                        th20.addSuppressed(th21);
                    }
                    throw th20;
                }
            case 15:
                return y0.c(((v0) this.b).a, (SentryAndroidOptions) this.c);
            case 16:
                return a.d((Bitmap) this.c, ((ScreenshotEventProcessor) this.b).a.getLogger());
            default:
                ContentResolver contentResolver = (ContentResolver) this.b;
                Uri uri2 = (Uri) this.c;
                long maxAttachmentSize = r4.c().l().getMaxAttachmentSize();
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri2);
                if (inputStreamOpenInputStream != null) {
                    return c.k(inputStreamOpenInputStream, maxAttachmentSize);
                }
                c82.l(d37.j(uri2, "Unable to open image attachment: "));
                return null;
        }
    }
}
