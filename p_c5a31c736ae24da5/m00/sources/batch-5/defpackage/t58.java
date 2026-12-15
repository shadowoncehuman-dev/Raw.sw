package defpackage;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.google.firebase.messaging.FirebaseMessagingService;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.UploadTaskResult;
import expo.modules.kotlin.exception.CodedException;
import io.sentry.a2;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.inject.Provider;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t58 implements su3, Provider, c95, jb0, y13, c47 {
    public static final x53 B = new x53(0, -9223372036854775807L, false);
    public static final x53 C = new x53(2, -9223372036854775807L, false);
    public static final x53 D = new x53(3, -9223372036854775807L, false);
    public Object A;
    public final /* synthetic */ int x;
    public final Object y;
    public Object z;

    public t58(xf2 xf2Var, ReactApplicationContext reactApplicationContext, String str, boolean z) {
        this.x = 3;
        str.getClass();
        this.y = xf2Var;
        int i = Build.VERSION.SDK_INT;
        Executor executorE = i >= 28 ? lt0.e(reactApplicationContext) : new na(new Handler(reactApplicationContext.getMainLooper()), 3);
        executorE.getClass();
        this.z = executorE;
        String string = reactApplicationContext.getString(R.string.cancel);
        if (TextUtils.isEmpty(str)) {
            p70.s("Title must be set and non-empty.");
            throw null;
        }
        if (!t73.v(0)) {
            q80.f(d37.l("Authenticator combination is unsupported on API ", i, ": "), String.valueOf(0));
            throw null;
        }
        if (TextUtils.isEmpty(string)) {
            p70.s("Negative text must be set and non-empty.");
            throw null;
        }
        TextUtils.isEmpty(string);
        this.A = new dk8(str, string, z);
    }

    public static k81 x(r54 r54Var) {
        qv4 qv4Var = new qv4(3);
        Uri uri = r54Var.b;
        cj2 cj2Var = new cj2(uri == null ? null : uri.toString(), r54Var.f, qv4Var);
        i33 i33Var = r54Var.c;
        s33 s33VarB = i33Var.x;
        if (s33VarB == null) {
            s33VarB = i33Var.b();
            i33Var.x = s33VarB;
        }
        em7 em7VarH = s33VarB.h();
        while (em7VarH.hasNext()) {
            Map.Entry entry = (Map.Entry) em7VarH.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) cj2Var.B)) {
                ((HashMap) cj2Var.B).put(str, str2);
            }
        }
        HashMap map = new HashMap();
        UUID uuid = a90.a;
        wo4 wo4Var = new wo4(20);
        UUID uuid2 = r54Var.a;
        uuid2.getClass();
        boolean z = r54Var.d;
        boolean z2 = r54Var.e;
        int[] iArrP = ml6.P(r54Var.g);
        for (int i : iArrP) {
            boolean z3 = true;
            if (i != 2 && i != 1) {
                z3 = false;
            }
            t78.g(z3);
        }
        k81 k81Var = new k81(uuid2, cj2Var, map, z, (int[]) iArrP.clone(), z2, wo4Var);
        byte[] bArr = r54Var.h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        t78.s(k81Var.m.isEmpty());
        k81Var.v = bArrCopyOf;
        return k81Var;
    }

    public static boolean y(Editable editable, KeyEvent keyEvent, boolean z) {
        ej7[] ej7VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ej7VarArr = (ej7[]) editable.getSpans(selectionStart, selectionEnd, ej7.class)) != null && ej7VarArr.length > 0) {
                for (ej7 ej7Var : ej7VarArr) {
                    int spanStart = editable.getSpanStart(ej7Var);
                    int spanEnd = editable.getSpanEnd(ej7Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public an1 A(y54 y54Var) {
        k81 k81Var;
        y54Var.b.getClass();
        r54 r54Var = y54Var.b.c;
        if (r54Var == null) {
            return an1.a;
        }
        synchronized (this.y) {
            try {
                if (!r54Var.equals((r54) this.z)) {
                    this.z = r54Var;
                    this.A = x(r54Var);
                }
                k81Var = (k81) this.A;
                k81Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return k81Var;
    }

    public View B(int i) {
        return ((RecyclerView) ((rr5) this.y).y).getChildAt(E(i));
    }

    public int C() {
        return ((RecyclerView) ((rr5) this.y).y).getChildCount() - ((ArrayList) this.A).size();
    }

    public long D() {
        q81 q81Var = (q81) this.A;
        if (q81Var != null) {
            return q81Var.A;
        }
        return -1L;
    }

    public int E(int i) {
        eg0 eg0Var = (eg0) this.z;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((rr5) this.y).y).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iZ = i - (i2 - eg0Var.z(i2));
            if (iZ == 0) {
                while (eg0Var.C(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iZ;
        }
        return -1;
    }

    public View F(int i) {
        return ((RecyclerView) ((rr5) this.y).y).getChildAt(i);
    }

    public int G() {
        return ((RecyclerView) ((rr5) this.y).y).getChildCount();
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03ad */
    /* JADX WARN: Code duplicated, block: B:236:0x039f */
    /* JADX WARN: Code duplicated, block: B:246:0x0205 */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:49:0x012c */
    /* JADX WARN: Code duplicated, block: B:52:0x0133 */
    /* JADX WARN: Code duplicated, block: B:53:0x0139 */
    /* JADX WARN: Code duplicated, block: B:56:0x0144 */
    /* JADX WARN: Code duplicated, block: B:58:0x0156 */
    /* JADX WARN: Code duplicated, block: B:59:0x015e */
    /* JADX WARN: Code duplicated, block: B:95:0x0227 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v172 */
    /* JADX WARN: Type inference failed for: r0v173 */
    public boolean H() {
        lz2 lz2Var;
        Bundle bundle;
        int identifier;
        String string;
        int i;
        int identifier2;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        IconCompat iconCompat;
        boolean z;
        int i2;
        int i3 = 1;
        if (((lq4) this.A).a("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.z;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strI = ((lq4) this.A).i("gcm.n.image");
        if (TextUtils.isEmpty(strI)) {
            lz2Var = null;
        } else {
            try {
                lz2Var = new lz2(new URL(strI));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strI);
                lz2Var = null;
            }
        }
        if (lz2Var != null) {
            ExecutorService executorService = (ExecutorService) this.y;
            t77 t77Var = new t77();
            lz2Var.y = executorService.submit(new e(lz2Var, 29, t77Var));
            lz2Var.z = t77Var.a;
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.z;
        lq4 lq4Var = (lq4) this.A;
        AtomicInteger atomicInteger = pm0.a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle2 = bundle;
        String strI2 = lq4Var.i("gcm.n.android_channel_id");
        if (Build.VERSION.SDK_INT < 26) {
            strI2 = null;
        } else {
            try {
                if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion < 26) {
                    strI2 = null;
                } else {
                    NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                    if (TextUtils.isEmpty(strI2)) {
                        strI2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (!TextUtils.isEmpty(strI2)) {
                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                            if (yx.e(notificationManager) == null) {
                                identifier = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                                if (identifier == 0) {
                                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                    string = "Misc";
                                } else {
                                    string = firebaseMessagingService2.getString(identifier);
                                }
                                b02.u(notificationManager, yx.g(string));
                            }
                            strI2 = "fcm_fallback_notification_channel";
                        } else if (yx.f(notificationManager, strI2) == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                            if (yx.e(notificationManager) == null) {
                                identifier = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                                if (identifier == 0) {
                                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                    string = "Misc";
                                } else {
                                    string = firebaseMessagingService2.getString(identifier);
                                }
                                b02.u(notificationManager, yx.g(string));
                            }
                            strI2 = "fcm_fallback_notification_channel";
                        }
                    } else if (yx.f(notificationManager, strI2) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + strI2 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                        strI2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (!TextUtils.isEmpty(strI2)) {
                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                            if (yx.e(notificationManager) == null) {
                                identifier = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                                if (identifier == 0) {
                                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                    string = "Misc";
                                } else {
                                    string = firebaseMessagingService2.getString(identifier);
                                }
                                b02.u(notificationManager, yx.g(string));
                            }
                            strI2 = "fcm_fallback_notification_channel";
                        } else if (yx.f(notificationManager, strI2) == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                            if (yx.e(notificationManager) == null) {
                                identifier = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                                if (identifier == 0) {
                                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                    string = "Misc";
                                } else {
                                    string = firebaseMessagingService2.getString(identifier);
                                }
                                b02.u(notificationManager, yx.g(string));
                            }
                            strI2 = "fcm_fallback_notification_channel";
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        AtomicInteger atomicInteger2 = pm0.a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        cq4 cq4Var = new cq4(firebaseMessagingService2, strI2);
        String strH = lq4Var.h(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strH)) {
            cq4Var.e = cq4.b(strH);
        }
        String strH2 = lq4Var.h(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strH2)) {
            cq4Var.f = cq4.b(strH2);
            bq4 bq4Var = new bq4(0);
            bq4Var.A = cq4.b(strH2);
            cq4Var.g(bq4Var);
        }
        String strI3 = lq4Var.i("gcm.n.icon");
        if (TextUtils.isEmpty(strI3)) {
            i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (i != 0 || !pm0.a(resources, i)) {
                try {
                    i = packageManager.getApplicationInfo(packageName, 0).icon;
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.w("FirebaseMessaging", "Couldn't get own application info: " + e2);
                }
            }
            if (i == 0 && pm0.a(resources, i)) {
                identifier2 = i;
            } else {
                identifier2 = 17301651;
            }
        } else {
            identifier2 = resources.getIdentifier(strI3, "drawable", packageName);
            if ((identifier2 == 0 || !pm0.a(resources, identifier2)) && ((identifier2 = resources.getIdentifier(strI3, "mipmap", packageName)) == 0 || !pm0.a(resources, identifier2))) {
                Log.w("FirebaseMessaging", "Icon resource " + strI3 + " not found. Notification will use default icon.");
                i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                if (i != 0) {
                    try {
                        i = packageManager.getApplicationInfo(packageName, 0).icon;
                    } catch (PackageManager.NameNotFoundException e3) {
                        Log.w("FirebaseMessaging", "Couldn't get own application info: " + e3);
                    }
                } else {
                    try {
                        i = packageManager.getApplicationInfo(packageName, 0).icon;
                    } catch (PackageManager.NameNotFoundException e4) {
                        Log.w("FirebaseMessaging", "Couldn't get own application info: " + e4);
                    }
                }
                if (i == 0) {
                    identifier2 = 17301651;
                } else {
                    identifier2 = 17301651;
                }
            } else {
                i3 = 1;
            }
        }
        cq4Var.w.icon = identifier2;
        String strI4 = lq4Var.i("gcm.n.sound2");
        if (TextUtils.isEmpty(strI4)) {
            strI4 = lq4Var.i("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strI4)) {
            defaultUri = null;
        } else if ("default".equals(strI4) || resources.getIdentifier(strI4, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strI4);
        }
        if (defaultUri != null) {
            cq4Var.f(defaultUri);
        }
        String strI5 = lq4Var.i("gcm.n.click_action");
        if (TextUtils.isEmpty(strI5)) {
            String strI6 = lq4Var.i("gcm.n.link_android");
            if (TextUtils.isEmpty(strI6)) {
                strI6 = lq4Var.i("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strI6) ? Uri.parse(strI6) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        } else {
            launchIntentForPackage = new Intent(strI5);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle3 = lq4Var.a;
            Bundle bundle4 = new Bundle(bundle3);
            for (String str : bundle3.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle4.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle4);
            if (lq4Var.a("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", lq4Var.l());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        cq4Var.g = activity;
        PendingIntent broadcast = !lq4Var.a("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(lq4Var.l())), 1140850688);
        if (broadcast != null) {
            cq4Var.w.deleteIntent = broadcast;
        }
        String strI7 = lq4Var.i("gcm.n.color");
        if (TextUtils.isEmpty(strI7)) {
            i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i2 != 0) {
                try {
                    numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i2));
                } catch (Resources.NotFoundException unused3) {
                    Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strI7));
            } catch (IllegalArgumentException unused4) {
                Log.w("FirebaseMessaging", "Color is invalid: " + strI7 + ". Notification will use default color.");
                i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i2 != 0) {
                    try {
                        numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i2));
                    } catch (Resources.NotFoundException unused5) {
                        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            cq4Var.r = numValueOf.intValue();
        }
        cq4Var.d(16, !lq4Var.a("gcm.n.sticky"));
        cq4Var.p = lq4Var.a("gcm.n.local_only");
        String strI8 = lq4Var.i("gcm.n.ticker");
        if (strI8 != null) {
            cq4Var.w.tickerText = cq4.b(strI8);
        }
        Integer numB = lq4Var.b("gcm.n.notification_priority");
        if (numB == null) {
            numB = null;
        } else if (numB.intValue() < -2 || numB.intValue() > 2) {
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numB + ". Skipping setting notificationPriority.");
            numB = null;
        }
        if (numB != null) {
            cq4Var.j = numB.intValue();
        }
        Integer numB2 = lq4Var.b("gcm.n.visibility");
        if (numB2 == null) {
            numB2 = null;
        } else if (numB2.intValue() < -1 || numB2.intValue() > i3) {
            Log.w("NotificationParams", "visibility is invalid: " + numB2 + ". Skipping setting visibility.");
            numB2 = null;
        }
        if (numB2 != null) {
            cq4Var.s = numB2.intValue();
        }
        Integer numB3 = lq4Var.b("gcm.n.notification_count");
        if (numB3 == null) {
            numB3 = null;
        } else if (numB3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numB3 + ". Skipping setting notificationCount.");
            numB3 = null;
        }
        if (numB3 != null) {
            cq4Var.i = numB3.intValue();
        }
        Long lG = lq4Var.g();
        if (lG != null) {
            cq4Var.k = true;
            cq4Var.w.when = lG.longValue();
        }
        long[] jArrJ = lq4Var.j();
        if (jArrJ != null) {
            cq4Var.w.vibrate = jArrJ;
        }
        int[] iArrD = lq4Var.d();
        if (iArrD != null) {
            int i4 = iArrD[0];
            int i5 = iArrD[1];
            int i6 = iArrD[2];
            Notification notification = cq4Var.w;
            notification.ledARGB = i4;
            notification.ledOnMS = i5;
            notification.ledOffMS = i6;
            notification.flags = ((i5 == 0 || i6 == 0) ? 0 : 1) | ((-2) & notification.flags);
        }
        boolean zA = lq4Var.a("gcm.n.default_sound");
        ?? r0 = zA;
        if (lq4Var.a("gcm.n.default_vibrate_timings")) {
            r0 = (zA ? 1 : 0) | 2;
        }
        int i7 = r0;
        if (lq4Var.a("gcm.n.default_light_settings")) {
            i7 = (r0 == true ? 1 : 0) | 4;
        }
        cq4Var.c(i7);
        String strI9 = lq4Var.i("gcm.n.tag");
        if (TextUtils.isEmpty(strI9)) {
            strI9 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str2 = strI9;
        if (lz2Var != null) {
            try {
                or8 or8Var = lz2Var.z;
                lq7.l(or8Var);
                Bitmap bitmap = (Bitmap) q23.e(or8Var, 5L, TimeUnit.SECONDS);
                cq4Var.e(bitmap);
                aq4 aq4Var = new aq4(11);
                if (bitmap == null) {
                    iconCompat = null;
                    z = true;
                } else {
                    z = true;
                    iconCompat = new IconCompat(1);
                    iconCompat.b = bitmap;
                }
                aq4Var.z = iconCompat;
                aq4Var.A = null;
                aq4Var.B = z;
                cq4Var.g(aq4Var);
            } catch (InterruptedException unused6) {
                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                lz2Var.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e5) {
                Log.w("FirebaseMessaging", "Failed to download image: " + e5.getCause());
            } catch (TimeoutException unused7) {
                Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                lz2Var.close();
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) ((FirebaseMessagingService) this.z).getSystemService("notification")).notify(str2, 0, cq4Var.a());
        return true;
    }

    public boolean I() {
        return ((IOException) this.A) != null;
    }

    public boolean J(CharSequence charSequence, int i, int i2, dj7 dj7Var) {
        if ((dj7Var.c & 3) == 0) {
            t81 t81Var = (t81) this.A;
            pd4 pd4VarB = dj7Var.b();
            int iA = pd4VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) ((j14) pd4VarB).A).getShort(iA + ((j14) pd4VarB).x);
            }
            t81Var.getClass();
            ThreadLocal threadLocal = t81.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = t81Var.a.hasGlyph(sb.toString());
            int i3 = dj7Var.c & 4;
            dj7Var.c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (dj7Var.c & 3) == 2;
    }

    public void K(View view) {
        ((ArrayList) this.A).add(view);
        rr5 rr5Var = (rr5) this.y;
        rx5 rx5VarJ = RecyclerView.J(view);
        if (rx5VarJ != null) {
            View view2 = rx5VarJ.a;
            RecyclerView recyclerView = (RecyclerView) rr5Var.y;
            int i = rx5VarJ.q;
            if (i != -1) {
                rx5VarJ.p = i;
            } else {
                WeakHashMap weakHashMap = nw7.a;
                rx5VarJ.p = view2.getImportantForAccessibility();
            }
            if (recyclerView.M()) {
                rx5VarJ.q = 4;
                recyclerView.Q0.add(rx5VarJ);
            } else {
                WeakHashMap weakHashMap2 = nw7.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b */
    public void L(w21 w21Var, Uri uri, Map map, long j, long j2, sc5 sc5Var) throws nm7 {
        q81 q81Var = new q81(w21Var, j, j2);
        this.A = q81Var;
        if (((a12) this.z) != null) {
            return;
        }
        a12[] a12VarArrJ = ((d12) this.y).j(uri, map);
        int length = a12VarArrJ.length;
        c33 c33Var = e33.y;
        ek8.f(length, "expectedSize");
        b33 b33Var = new b33(length);
        boolean z = true;
        if (a12VarArrJ.length == 1) {
            this.z = a12VarArrJ[0];
        } else {
            for (a12 a12Var : a12VarArrJ) {
                try {
                    if (a12Var.c(q81Var)) {
                        this.z = a12Var;
                        q81Var.C = 0;
                        break;
                    }
                    b33Var.e(a12Var.e());
                    boolean z2 = ((a12) this.z) != null || q81Var.A == j;
                    t78.s(z2);
                    q81Var.C = 0;
                } catch (EOFException unused) {
                    if (((a12) this.z) != null || q81Var.A == j) {
                    }
                } catch (Throwable th) {
                    if (((a12) this.z) == null && q81Var.A != j) {
                        z = false;
                    }
                    t78.s(z);
                    q81Var.C = 0;
                    throw th;
                }
                t78.s(z2);
                q81Var.C = 0;
            }
            if (((a12) this.z) == null) {
                String str = "None of the available extractors (" + new ic3(", ", 0).b(e74.E(e33.l(a12VarArrJ), new p70(28))) + ") could read the stream.";
                uri.getClass();
                throw new nm7(str, b33Var.g());
            }
        }
        ((a12) this.z).f(sc5Var);
    }

    public boolean M() {
        return ((hu3) this.z) != null;
    }

    public Object N(CharSequence charSequence, int i, int i2, int i3, boolean z, oq1 oq1Var) {
        int i4;
        char c;
        pq1 pq1Var = new pq1((sd4) ((r57) this.z).A);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zH = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zH) {
                    SparseArray sparseArray = pq1Var.c.a;
                    sd4 sd4Var = sparseArray == null ? null : (sd4) sparseArray.get(iCodePointAt);
                    if (pq1Var.a == 2) {
                        if (sd4Var != null) {
                            pq1Var.c = sd4Var;
                            pq1Var.f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                pq1Var.a();
                            } else if (iCodePointAt != 65039) {
                                sd4 sd4Var2 = pq1Var.c;
                                if (sd4Var2.b != null) {
                                    if (pq1Var.f != 1) {
                                        pq1Var.d = sd4Var2;
                                        pq1Var.a();
                                    } else if (pq1Var.b()) {
                                        pq1Var.d = pq1Var.c;
                                        pq1Var.a();
                                    } else {
                                        pq1Var.a();
                                    }
                                    c = 3;
                                } else {
                                    pq1Var.a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (sd4Var == null) {
                        pq1Var.a();
                        c = 1;
                    } else {
                        pq1Var.a = 2;
                        pq1Var.c = sd4Var;
                        pq1Var.f = 1;
                        c = 2;
                    }
                    pq1Var.e = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && J(charSequence, i4, iCharCount, pq1Var.d.b)) {
                            break;
                        }
                        zH = oq1Var.h(charSequence, i4, iCharCount, pq1Var.d.b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (pq1Var.a == 2 && pq1Var.c.b != null && ((pq1Var.f > 1 || pq1Var.b()) && i5 < i3 && zH && (z || !J(charSequence, i4, iCharCount, pq1Var.c.b)))) {
            oq1Var.h(charSequence, i4, iCharCount, pq1Var.c.b);
        }
        return oq1Var.a();
    }

    public void O(lu3 lu3Var) {
        r06 r06Var = (r06) this.y;
        hu3 hu3Var = (hu3) this.z;
        if (hu3Var != null) {
            hu3Var.a(true);
        }
        if (lu3Var != null) {
            r06Var.execute(new c7(20, lu3Var));
        }
        r06Var.y.accept(r06Var.x);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object P(tt0 tt0Var) throws CodedException {
        a14 a14Var;
        if (tt0Var instanceof a14) {
            a14Var = (a14) tt0Var;
            int i = a14Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                a14Var.z = i - Integer.MIN_VALUE;
            } else {
                a14Var = new a14(this, tt0Var);
            }
        } else {
            a14Var = new a14(this, tt0Var);
        }
        Object objM = a14Var.x;
        int i2 = a14Var.z;
        if (i2 == 0) {
            tn2.C(objM);
            mc1 mc1Var = (mc1) this.A;
            a14Var.z = 1;
            objM = mc1Var.m(a14Var);
            ov0 ov0Var = ov0.x;
            if (objM == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objM);
        }
        z04 z04Var = (z04) objM;
        CodedException codedException = z04Var.b;
        if (codedException != null) {
            throw codedException;
        }
        Bitmap bitmap = z04Var.a;
        if (bitmap != null) {
            return bitmap;
        }
        p70.s("The result doesn't have a value or error");
        return null;
    }

    public void Q(iu3 iu3Var, gu3 gu3Var, int i) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.A = null;
        hu3 hu3Var = new hu3(this, looperMyLooper, iu3Var, gu3Var, i, SystemClock.elapsedRealtime());
        t78.s(((hu3) this.z) == null);
        this.z = hu3Var;
        hu3Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033 */
    public ln7 T(gy5 gy5Var, ib3 ib3Var, boolean z) {
        db5 db5VarC;
        fk6 fk6Var = (fk6) this.y;
        ua3 ua3Var = (ua3) fk6Var.x;
        gy5Var.getClass();
        boolean z2 = ib3Var.d;
        zy5 zy5Var = gy5Var.b;
        xy5 xy5Var = zy5Var instanceof xy5 ? (xy5) zy5Var : null;
        if (xy5Var != null) {
            Class cls = xy5Var.a;
            if (cls.equals(Void.TYPE)) {
                db5VarC = null;
            } else {
                db5VarC = jg3.b(cls.getName()).c();
            }
        } else {
            db5VarC = null;
        }
        zo3 zo3Var = new zo3(fk6Var, gy5Var, true);
        if (db5VarC != null) {
            bq6 bq6VarR = ua3Var.o.g().r(db5VarC);
            vn3 vn3VarI = ml6.I(bq6VarR, new ed(new cd[]{bq6VarR.getAnnotations(), zo3Var}));
            vn3VarI.getClass();
            bq6 bq6Var = (bq6) vn3VarI;
            return z2 ? bq6Var : l70.k(bq6Var, bq6Var.o0(true));
        }
        vn3 vn3VarU = U(zy5Var, ak4.x(mi7.y, z2, null, 6));
        fs7 fs7Var = fs7.z;
        fs7 fs7Var2 = fs7.B;
        if (!z2) {
            return l70.k(ua3Var.o.g().i(fs7Var, vn3VarU, zo3Var), ua3Var.o.g().i(fs7Var2, vn3VarU, zo3Var).o0(true));
        }
        if (z) {
            fs7Var = fs7Var2;
        }
        return ua3Var.o.g().i(fs7Var, vn3VarU, zo3Var);
    }

    public vn3 U(zy5 zy5Var, ib3 ib3Var) {
        ua3 ua3Var = (ua3) ((fk6) this.y).x;
        if (zy5Var instanceof xy5) {
            Class cls = ((xy5) zy5Var).a;
            db5 db5VarC = cls.equals(Void.TYPE) ? null : jg3.b(cls.getName()).c();
            return db5VarC != null ? ua3Var.o.g().t(db5VarC) : ua3Var.o.g().x();
        }
        boolean z = false;
        if (!(zy5Var instanceof oy5)) {
            if (zy5Var instanceof gy5) {
                return T((gy5) zy5Var, ib3Var, false);
            }
            if (zy5Var instanceof cz5) {
                zy5 zy5VarC = ((cz5) zy5Var).c();
                return zy5VarC != null ? U(zy5VarC, ib3Var) : ua3Var.o.g().n();
            }
            if (zy5Var == null) {
                return ua3Var.o.g().n();
            }
            of7.m(zy5Var, "Unsupported type: ");
            return null;
        }
        oy5 oy5Var = (oy5) zy5Var;
        Type type = oy5Var.a;
        if (!ib3Var.d && ib3Var.a != mi7.x) {
            z = true;
        }
        boolean zD = oy5Var.d();
        zt1 zt1Var = zt1.z;
        if (!zD && !z) {
            bq6 bq6VarW = w(oy5Var, ib3Var, null);
            return bq6VarW != null ? bq6VarW : au1.c(zt1Var, new String[]{type.toString()});
        }
        bq6 bq6VarW2 = w(oy5Var, ib3.a(ib3Var, jb3.z, false, null, null, 61), null);
        if (bq6VarW2 == null) {
            return au1.c(zt1Var, new String[]{type.toString()});
        }
        bq6 bq6VarW3 = w(oy5Var, ib3.a(ib3Var, jb3.y, false, null, null, 61), bq6VarW2);
        if (bq6VarW3 == null) {
            return au1.c(zt1Var, new String[]{type.toString()});
        }
        if (!zD) {
            return l70.k(bq6VarW2, bq6VarW3);
        }
        fm5 fm5Var = new fm5(bq6VarW2, bq6VarW3);
        xn3.a.b(bq6VarW2, bq6VarW3);
        return fm5Var;
    }

    public void V(View view) {
        if (((ArrayList) this.A).remove(view)) {
            rr5 rr5Var = (rr5) this.y;
            rx5 rx5VarJ = RecyclerView.J(view);
            if (rx5VarJ != null) {
                RecyclerView recyclerView = (RecyclerView) rr5Var.y;
                int i = rx5VarJ.p;
                if (recyclerView.M()) {
                    rx5VarJ.q = i;
                    recyclerView.Q0.add(rx5VarJ);
                } else {
                    View view2 = rx5VarJ.a;
                    WeakHashMap weakHashMap = nw7.a;
                    view2.setImportantForAccessibility(i);
                }
                rx5VarJ.p = 0;
            }
        }
    }

    public void W() {
        dg7 dg7Var = (dg7) this.z;
        if (dg7Var != null) {
            try {
                Context context = (Context) ((WeakReference) this.y).get();
                if (context != null) {
                    context.unregisterReceiver(dg7Var);
                }
            } catch (Exception unused) {
            }
        }
        this.z = null;
    }

    public void X(m60 m60Var, ja0 ja0Var) throws IOException {
        File file = (File) this.z;
        ja0Var.getClass();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                vv0 vv0Var = new vv0(fileOutputStream);
                vv0Var.x = 0L;
                or1 or1Var = (or1) m60Var.y;
                n60 n60Var = (n60) m60Var.z;
                or1Var.getClass();
                InputStream inputStreamW = or1Var.w();
                if (inputStreamW == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                n60Var.c.a(inputStreamW, vv0Var);
                vv0Var.flush();
                long j = vv0Var.x;
                fileOutputStream.close();
                if (file.length() == j) {
                    return;
                }
                long length = file.length();
                StringBuilder sbL = bv0.l(j, "File was not written completely. Expected: ", ", found: ");
                sbL.append(length);
                throw new d81(sbL.toString());
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            ((so4) ((hb) this.A).A).getClass();
            throw e;
        }
    }

    public boolean a() {
        return ((View) this.z) != null;
    }

    public void b() throws IOException {
        IOException iOException = (IOException) this.A;
        if (iOException != null) {
            throw iOException;
        }
        hu3 hu3Var = (hu3) this.z;
        if (hu3Var != null) {
            int i = hu3Var.x;
            IOException iOException2 = hu3Var.B;
            if (iOException2 != null && hu3Var.C > i) {
                throw iOException2;
            }
        }
    }

    public boolean c(Object obj) {
        if (obj instanceof p12) {
            ((p12) obj).b().a = true;
        }
        ((q12) this.z).f(obj);
        return ((d95) this.A).c(obj);
    }

    public void d() {
        qw3 qw3Var = (qw3) this.A;
        if (qw3Var != null ? qw3Var.isShowing() : false) {
            return;
        }
        Activity activityT = ((rg1) this.y).t();
        if (activityT == null || activityT.isFinishing()) {
            g12.g("ReactNative", "Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        if (!a()) {
            h("LogBox");
        }
        if (a()) {
            qw3 qw3Var2 = new qw3(activityT, (View) this.z);
            this.A = qw3Var2;
            final int i = 1;
            qw3Var2.setCancelable(true);
            qw3Var2.setCanceledOnTouchOutside(false);
            qw3Var2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: oe2
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    int i2 = i;
                    t58 t58Var = (t58) this;
                    switch (i2) {
                        case 0:
                            ((jd) t58Var.A).invoke();
                            break;
                        default:
                            ReactContext reactContextS = ((rg1) t58Var.y).s();
                            if (reactContextS != null) {
                                reactContextS.emitDeviceEvent("hardwareBackPress");
                            }
                            break;
                    }
                }
            });
            qw3Var2.show();
        }
    }

    public int e() throws Throwable {
        Throwable th;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 20:
                List list = (List) this.z;
                ByteBuffer byteBufferC = k80.c((ByteBuffer) obj);
                c71 c71Var = (c71) this.A;
                if (byteBufferC == null) {
                    return -1;
                }
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        int iD = ((vz2) list.get(i2)).d(byteBufferC, c71Var);
                        if (iD != -1) {
                            return iD;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return -1;
            default:
                List list2 = (List) this.z;
                a aVar = (a) this.A;
                c71 c71Var2 = (c71) obj;
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    vz2 vz2Var = (vz2) list2.get(i3);
                    rw5 rw5Var = null;
                    try {
                        rw5 rw5Var2 = new rw5(new FileInputStream(aVar.a().getFileDescriptor()), c71Var2);
                        try {
                            int iC = vz2Var.c(rw5Var2, c71Var2);
                            rw5Var2.i();
                            aVar.a();
                            if (iC != -1) {
                                return iC;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            rw5Var = rw5Var2;
                            if (rw5Var != null) {
                                rw5Var.i();
                            }
                            aVar.a();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return -1;
        }
    }

    public Object f() {
        Object objF = ((d95) this.A).f();
        if (objF == null) {
            objF = ((o12) this.y).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objF.getClass());
            }
        }
        if (objF instanceof p12) {
            ((p12) objF).b().a = false;
        }
        return objF;
    }

    public void g() {
        View view = (View) this.z;
        if (view != null) {
            ((rg1) this.y).l(view);
            this.z = null;
        }
    }

    public Object get() {
        return ((oy) this.A).getModule((String) this.y, (ReactApplicationContext) this.z);
    }

    public void h(String str) {
        View viewO = ((rg1) this.y).o();
        this.z = viewO;
        if (viewO == null) {
            g12.g("ReactNative", "Unable to launch logbox because react was unable to create the root view");
        }
    }

    public Bitmap i(BitmapFactory.Options options) throws Throwable {
        Throwable th;
        switch (this.x) {
            case 20:
                return bj2.g(new j80(k80.c((ByteBuffer) this.y)), options, this);
            default:
                FileDescriptor fileDescriptor = ((a) this.A).a().getFileDescriptor();
                Bitmap bitmapV = null;
                if (Build.VERSION.SDK_INT != 34 || !oc8.b(options) || !bj2.k(this)) {
                    return BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                }
                xq7.g("", options.inPreferredConfig == b02.e());
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                try {
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    if (bitmapDecodeFileDescriptor != null) {
                        try {
                            bitmapV = bj2.v(bitmapDecodeFileDescriptor);
                            bitmapDecodeFileDescriptor.recycle();
                        } catch (Throwable th2) {
                            th = th2;
                            bitmapV = bitmapDecodeFileDescriptor;
                            if (bitmapV != null) {
                                bitmapV.recycle();
                            }
                            options.inPreferredConfig = b02.e();
                            throw th;
                        }
                    } else if (bitmapDecodeFileDescriptor != null) {
                        bitmapDecodeFileDescriptor.recycle();
                    }
                    options.inPreferredConfig = b02.e();
                    return bitmapV;
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
        }
    }

    public void j() {
        qw3 qw3Var;
        qw3 qw3Var2 = (qw3) this.A;
        if ((qw3Var2 != null ? qw3Var2.isShowing() : false) && (qw3Var = (qw3) this.A) != null) {
            qw3Var.dismiss();
        }
        View view = (View) this.z;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView((View) this.z);
        }
        this.A = null;
        g();
    }

    public void k(int i, String str) {
        p(String.valueOf(i), str);
    }

    public boolean l() throws Throwable {
        Throwable th;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 20:
                List list = (List) this.z;
                ByteBuffer byteBufferC = k80.c((ByteBuffer) obj);
                c71 c71Var = (c71) this.A;
                if (byteBufferC == null) {
                    return false;
                }
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        boolean zB = ((vz2) list.get(i2)).b(byteBufferC, c71Var);
                        if (zB) {
                            return true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return false;
            default:
                List list2 = (List) this.z;
                a aVar = (a) this.A;
                c71 c71Var2 = (c71) obj;
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    vz2 vz2Var = (vz2) list2.get(i3);
                    rw5 rw5Var = null;
                    try {
                        rw5 rw5Var2 = new rw5(new FileInputStream(aVar.a().getFileDescriptor()), c71Var2);
                        try {
                            boolean zF = vz2Var.f(rw5Var2, c71Var2);
                            rw5Var2.i();
                            aVar.a();
                            if (zF) {
                                return true;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            rw5Var = rw5Var2;
                            if (rw5Var != null) {
                                rw5Var.i();
                            }
                            aVar.a();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                return false;
        }
    }

    public void m(String str, boolean z) {
        p(String.valueOf(z), str);
    }

    public void n() {
        int i = this.x;
    }

    public ImageHeaderParser.ImageType o() throws Throwable {
        Throwable th;
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 20:
                return t78.E(k80.c((ByteBuffer) obj), (List) this.z);
            default:
                List list = (List) this.z;
                a aVar = (a) this.A;
                c71 c71Var = (c71) obj;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    vz2 vz2Var = (vz2) list.get(i2);
                    rw5 rw5Var = null;
                    try {
                        rw5 rw5Var2 = new rw5(new FileInputStream(aVar.a().getFileDescriptor()), c71Var);
                        try {
                            ImageHeaderParser.ImageType imageTypeE = vz2Var.e(rw5Var2);
                            rw5Var2.i();
                            aVar.a();
                            if (imageTypeE != ImageHeaderParser.ImageType.UNKNOWN) {
                                return imageTypeE;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            rw5Var = rw5Var2;
                            if (rw5Var != null) {
                                rw5Var.i();
                            }
                            aVar.a();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        boolean z = ((FileSystemUploadTask) this.y).A;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.z;
        xc0 xc0Var = (xc0) this.A;
        if (z) {
            vp7 vp7Var = new vp7("Upload was cancelled", null);
            if (atomicBoolean.compareAndSet(false, true)) {
                xc0Var.resumeWith(new z46(vp7Var));
                return;
            }
            return;
        }
        String message = iOException.getMessage();
        if (message == null) {
            message = "Upload failed";
        }
        hl7 hl7Var = new hl7(message);
        if (atomicBoolean.compareAndSet(false, true)) {
            xc0Var.resumeWith(new z46(hl7Var));
        }
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        xc0 xc0Var = (xc0) this.A;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.z;
        try {
            o46 o46Var = m46Var.D;
            String strG = o46Var != null ? o46Var.G() : "";
            TreeMap treeMapD = m46Var.C.d();
            LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(treeMapD.size()));
            for (Object obj : treeMapD.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                String str = (String) gl0.D0((List) ((Map.Entry) obj).getValue());
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put(key, str);
            }
            UploadTaskResult uploadTaskResult = new UploadTaskResult();
            uploadTaskResult.setBody(strG);
            uploadTaskResult.setStatus(m46Var.A);
            uploadTaskResult.setHeaders(linkedHashMap);
            yv4 yv4Var = FileSystemUploadTask.D;
            if (atomicBoolean.compareAndSet(false, true)) {
                xc0Var.resumeWith(uploadTaskResult);
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Failed to read response";
            }
            hl7 hl7Var = new hl7(message);
            yv4 yv4Var2 = FileSystemUploadTask.D;
            if (atomicBoolean.compareAndSet(false, true)) {
                xc0Var.resumeWith(new z46(hl7Var));
            }
        }
    }

    public void p(Object obj, String str) {
        zu4 zu4Var = new zu4(0);
        ((zu4) this.A).A = zu4Var;
        this.A = zu4Var;
        zu4Var.z = obj;
        zu4Var.y = str;
    }

    public void q(int i, View view, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((rr5) this.y).y;
        int childCount = i < 0 ? recyclerView.getChildCount() : E(i);
        ((eg0) this.z).H(childCount, z);
        if (z) {
            K(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.J(view);
    }

    public void r(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((rr5) this.y).y;
        int childCount = i < 0 ? recyclerView.getChildCount() : E(i);
        ((eg0) this.z).H(childCount, z);
        if (z) {
            K(view);
        }
        rx5 rx5VarJ = RecyclerView.J(view);
        if (rx5VarJ != null) {
            if (!rx5VarJ.j() && !rx5VarJ.o()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(rx5VarJ);
                q80.f(sb, recyclerView.z());
                return;
            }
            rx5VarJ.j &= -257;
        }
        RecyclerView.a(recyclerView, view, childCount, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0142 */
    /* JADX WARN: Code duplicated, block: B:93:0x0126 */
    /* JADX WARN: Code duplicated, block: B:95:0x012e */
    /* JADX WARN: Code duplicated, block: B:96:0x0130 */
    /* JADX WARN: Code duplicated, block: B:98:0x0136 */
    /* JADX WARN: Code duplicated, block: B:99:0x013b */
    public int s(int i) {
        KeyguardManager keyguardManagerA;
        boolean zB;
        Throwable e;
        s00 s00Var = (s00) this.y;
        int i2 = Build.VERSION.SDK_INT;
        int iA = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = (BiometricManager) this.z;
            if (biometricManager != null) {
                return r00.a(biometricManager, i);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!t73.v(i)) {
            return -2;
        }
        if (i != 0) {
            Context context = s00Var.a;
            if (kl3.a(context) != null) {
                int iT = 0;
                if (t73.u(i)) {
                    KeyguardManager keyguardManagerA2 = kl3.a(context);
                    return keyguardManagerA2 == null ? false : kl3.b(keyguardManagerA2) ? 0 : 11;
                }
                if (i2 != 29) {
                    if (i2 != 28) {
                        return t();
                    }
                    if (context == null || context.getPackageManager() == null || !vz4.a(context.getPackageManager())) {
                        return 12;
                    }
                    KeyguardManager keyguardManagerA3 = kl3.a(s00Var.a);
                    if (keyguardManagerA3 == null ? false : kl3.b(keyguardManagerA3)) {
                        return t() == 0 ? 0 : -1;
                    }
                    return t();
                }
                if ((i & 255) == 255) {
                    BiometricManager biometricManager2 = (BiometricManager) this.z;
                    if (biometricManager2 != null) {
                        return q00.a(biometricManager2);
                    }
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    return 1;
                }
                Method methodC = q00.c();
                if (methodC != null) {
                    r57 r57Var = null;
                    try {
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        KeyGenParameterSpec.Builder builderB = gy0.b("androidxBiometric", 3);
                        gy0.d(builderB);
                        gy0.e(builderB);
                        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                        gy0.c(keyGenerator, gy0.a(builderB));
                        keyGenerator.generateKey();
                        SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                        cipher.init(1, secretKey);
                        r57Var = new r57(cipher);
                    } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e2) {
                        Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", e2);
                    }
                    BiometricPrompt.CryptoObject cryptoObjectN0 = hm5.n0(r57Var);
                    if (cryptoObjectN0 != null) {
                        try {
                            Object objInvoke = methodC.invoke((BiometricManager) this.z, cryptoObjectN0);
                            if (objInvoke instanceof Integer) {
                                return ((Integer) objInvoke).intValue();
                            }
                            Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
                        } catch (IllegalAccessException e3) {
                            e = e3;
                            Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                        } catch (InvocationTargetException e5) {
                            e = e5;
                            Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                        }
                    }
                }
                BiometricManager biometricManager3 = (BiometricManager) this.z;
                if (biometricManager3 == null) {
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                } else {
                    iA = q00.a(biometricManager3);
                }
                String str = Build.MODEL;
                if (Build.VERSION.SDK_INT < 30 && str != null) {
                    for (String str2 : context.getResources().getStringArray(com.testranker.android.R.array.assume_strong_biometrics_models)) {
                        if (!str.equals(str2)) {
                        }
                    }
                    if (iA == 0) {
                        keyguardManagerA = kl3.a(s00Var.a);
                        if (keyguardManagerA == null) {
                            zB = false;
                        } else {
                            zB = kl3.b(keyguardManagerA);
                        }
                        if (!zB) {
                            iT = t();
                        } else if (t() != 0) {
                            iT = -1;
                        }
                        return iT;
                    }
                } else if (iA == 0) {
                    keyguardManagerA = kl3.a(s00Var.a);
                    if (keyguardManagerA == null) {
                        zB = false;
                    } else {
                        zB = kl3.b(keyguardManagerA);
                    }
                    if (!zB) {
                        iT = t();
                    } else if (t() != 0) {
                        iT = -1;
                    }
                    return iT;
                }
                return iA;
            }
        }
        return 12;
    }

    public int t() {
        lp1 lp1Var = (lp1) this.A;
        if (lp1Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        lp1Var.getClass();
        return 12;
    }

    public String toString() {
        int i = this.x;
        Object obj = this.y;
        String str = "";
        switch (i) {
            case 8:
                return ((eg0) this.z).toString() + ", hidden list:" + ((ArrayList) this.A).size();
            case 28:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) obj);
                sb.append('{');
                be1 be1Var = (be1) ((be1) this.z).z;
                while (be1Var != null) {
                    Object obj2 = be1Var.y;
                    sb.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb.append(obj2);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj2});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    be1Var = (be1) be1Var.z;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 29:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) obj);
                sb2.append('{');
                zu4 zu4Var = (zu4) ((zu4) this.z).A;
                while (zu4Var != null) {
                    Object obj3 = zu4Var.z;
                    sb2.append(str);
                    String str2 = (String) zu4Var.y;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj3 == null || !obj3.getClass().isArray()) {
                        sb2.append(obj3);
                    } else {
                        String strDeepToString2 = Arrays.deepToString(new Object[]{obj3});
                        sb2.append((CharSequence) strDeepToString2, 1, strDeepToString2.length() - 1);
                    }
                    zu4Var = (zu4) zu4Var.A;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u() {
        hu3 hu3Var = (hu3) this.z;
        hu3Var.getClass();
        hu3Var.a(false);
    }

    public s32 v(ja0 ja0Var) throws g82 {
        ja0Var.getClass();
        hb hbVar = (hb) this.A;
        ((s9) hbVar.B).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        File fileP = hbVar.p((String) this.y);
        try {
            zj4.A((File) this.z, fileP);
            if (fileP.exists()) {
                fileP.setLastModified(jCurrentTimeMillis);
            }
            return new s32(fileP);
        } catch (g82 e) {
            e.getCause();
            ((so4) hbVar.A).getClass();
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0141 */
    /* JADX WARN: Code duplicated, block: B:96:0x01e9 */
    public bq6 w(oy5 oy5Var, ib3 ib3Var, bq6 bq6Var) {
        zg7 zg7VarD0;
        fk6 fk6Var;
        zg7 zg7Var;
        boolean z;
        eh7 eh7VarO;
        eh7 eh7Var;
        Iterator it;
        List list;
        boolean z2;
        ei7 xy6Var;
        fk6 fk6Var2;
        Object next;
        List listB1;
        t58 t58Var;
        ei7 ei7VarI;
        if4 if4VarJ;
        fs7 fs7VarC;
        t58 t58Var2 = this;
        mi7 mi7Var = ib3Var.a;
        jb3 jb3Var = ib3Var.b;
        boolean z3 = ib3Var.d;
        fk6 fk6Var3 = (fk6) t58Var2.y;
        ua3 ua3Var = (ua3) fk6Var3.x;
        if (bq6Var == null || (zg7VarD0 = bq6Var.J()) == null) {
            zg7VarD0 = hl0.d0(new zo3(fk6Var3, oy5Var, false));
        }
        ea3 ea3Var = oy5Var.b;
        Type type = oy5Var.a;
        if (ea3Var == null) {
            of7.m(type, "Type not found: ");
            return null;
        }
        boolean z4 = ea3Var instanceof my5;
        boolean z5 = false;
        fs7 fs7Var = fs7.B;
        eh7 eh7Var2 = null;
        mi7 mi7Var2 = mi7.x;
        jb3 jb3Var2 = jb3.z;
        if (z4) {
            z = true;
            my5 my5Var = (my5) ea3Var;
            zg7Var = zg7VarD0;
            nf2 nf2VarC = my5Var.c();
            if (nf2VarC == null) {
                throw new AssertionError("Class type should have a FQ name: " + ea3Var);
            }
            if (z3 && nf2VarC.equals(ob3.a)) {
                qz5 qz5Var = ua3Var.p;
                ra4 ra4Var = qz5Var.c;
                wj3 wj3Var = qz5.e[0];
                ra4Var.getClass();
                wj3Var.getClass();
                vi4 vi4VarE = vi4.e(u53.f(wj3Var.getName()));
                fk6Var = fk6Var3;
                li0 li0VarE = ((ja4) qz5Var.b.getValue()).e(vi4VarE, qo4.y);
                if4VarJ = li0VarE instanceof if4 ? (if4) li0VarE : null;
                if (if4VarJ == null) {
                    if4VarJ = qz5Var.a.s(new uh0(vy6.i, vi4VarE), hl0.S(1));
                }
            } else {
                fk6Var = fk6Var3;
                gn3 gn3VarG = ua3Var.o.g();
                gn3VarG.getClass();
                uh0 uh0VarF = gb3.f(nf2VarC);
                if4VarJ = uh0VarF != null ? gn3VarG.j(uh0VarF.a()) : null;
                if (if4VarJ == null) {
                    if4VarJ = null;
                } else {
                    of2 of2VarG = ye1.g(if4VarJ);
                    HashMap map = gb3.k;
                    if (map.containsKey(of2VarG)) {
                        if (jb3Var == jb3Var2 || mi7Var == mi7Var2) {
                            if4VarJ = pr2.c(if4VarJ);
                        } else {
                            zy5 zy5Var = (zy5) gl0.K0(oy5Var.c());
                            cz5 cz5Var = zy5Var instanceof cz5 ? (cz5) zy5Var : null;
                            if (cz5Var != null && cz5Var.c() != null) {
                                Type[] upperBounds = cz5Var.a.getUpperBounds();
                                upperBounds.getClass();
                                if (t73.d(zk.e0(upperBounds), Object.class)) {
                                    of2 of2VarG2 = ye1.g(if4VarJ);
                                    String str = gb3.a;
                                    nf2 nf2Var = (nf2) map.get(of2VarG2);
                                    if (nf2Var == null) {
                                        a2.k(if4VarJ, " is not a read-only collection", "Given class ");
                                        return null;
                                    }
                                    List parameters = af1.e(if4VarJ).j(nf2Var).o().getParameters();
                                    parameters.getClass();
                                    ai7 ai7Var = (ai7) gl0.K0(parameters);
                                    if (ai7Var != null && (fs7VarC = ai7Var.C()) != null && fs7VarC != fs7Var) {
                                        if4VarJ = pr2.c(if4VarJ);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (if4VarJ == null) {
                hq6 hq6Var = ua3Var.k;
                hq6Var.getClass();
                no2 no2Var = (no2) hq6Var.x;
                if (no2Var == null) {
                    t73.J("resolver");
                    throw null;
                }
                if4VarJ = no2Var.c0(my5Var);
            }
            if (if4VarJ == null || (eh7VarO = if4VarJ.o()) == null) {
                of7.m(type, "Type not found: ");
                return null;
            }
        } else {
            fk6Var = fk6Var3;
            zg7Var = zg7VarD0;
            z = true;
            if (!(ea3Var instanceof az5)) {
                p70.r(ea3Var, "Unknown classifier kind: ");
                return null;
            }
            ai7 ai7VarE = ((ci7) t58Var2.z).e((az5) ea3Var);
            eh7VarO = ai7VarE != null ? ai7VarE.o() : null;
        }
        if (eh7VarO == null) {
            return null;
        }
        boolean z6 = (jb3Var == jb3Var2 || z3 || mi7Var == mi7Var2) ? false : z;
        if (t73.d(bq6Var != null ? bq6Var.L() : null, eh7VarO) && !oy5Var.d() && z6) {
            return bq6Var.o0(z);
        }
        boolean z7 = z;
        if (!oy5Var.d()) {
            if (oy5Var.c().isEmpty()) {
                List parameters2 = eh7VarO.getParameters();
                parameters2.getClass();
                if (parameters2.isEmpty()) {
                    z7 = false;
                }
            } else {
                z7 = false;
            }
        }
        List<ai7> parameters3 = eh7VarO.getParameters();
        parameters3.getClass();
        if (!z7) {
            eh7Var = eh7VarO;
            if (parameters3.size() == oy5Var.c().size()) {
                bl blVarG1 = gl0.g1(oy5Var.c());
                ArrayList arrayList = new ArrayList(il0.j0(blVarG1, 10));
                Iterator it2 = blVarG1.iterator();
                while (true) {
                    hn1 hn1Var = (hn1) it2;
                    if (!hn1Var.y.hasNext()) {
                        listB1 = gl0.b1(arrayList);
                        break;
                    }
                    o43 o43Var = (o43) hn1Var.next();
                    int i = o43Var.a;
                    zy5 zy5Var2 = (zy5) o43Var.b;
                    parameters3.size();
                    ai7 ai7Var2 = (ai7) parameters3.get(i);
                    mi7 mi7Var3 = mi7.y;
                    ib3 ib3VarX = ak4.x(mi7Var3, z5, null, 7);
                    ai7Var2.getClass();
                    boolean z8 = zy5Var2 instanceof cz5;
                    fs7 fs7Var2 = fs7.z;
                    if (z8) {
                        cz5 cz5Var2 = (cz5) zy5Var2;
                        zy5 zy5VarC = cz5Var2.c();
                        Type[] upperBounds2 = cz5Var2.a.getUpperBounds();
                        upperBounds2.getClass();
                        fs7 fs7Var3 = !t73.d(zk.e0(upperBounds2), Object.class) ? fs7Var : fs7.A;
                        if (zy5VarC == null || !(ai7Var2.C() == fs7Var2 || fs7Var3 == ai7Var2.C())) {
                            it = it2;
                            list = parameters3;
                            fk6Var2 = fk6Var;
                            z2 = false;
                            xy6Var = oi7.l(ai7Var2, ib3VarX);
                        } else {
                            if (cz5Var2.c() == null) {
                                p70.s("Nullability annotations on unbounded wildcards aren't supported");
                                return null;
                            }
                            fk6Var2 = fk6Var;
                            Iterator it3 = new zo3(fk6Var2, cz5Var2, false).iterator();
                            while (true) {
                                on1 on1Var = (on1) it3;
                                if (!on1Var.hasNext()) {
                                    it = it2;
                                    list = parameters3;
                                    next = null;
                                    break;
                                }
                                next = on1Var.next();
                                rc rcVar = (rc) next;
                                it = it2;
                                nf2[] nf2VarArr = ra3.b;
                                list = parameters3;
                                int length = nf2VarArr.length;
                                int i2 = 0;
                                while (i2 < length) {
                                    int i3 = i2;
                                    int i4 = length;
                                    if (t73.d(rcVar.f(), nf2VarArr[i3])) {
                                        break;
                                    }
                                    i2 = i3 + 1;
                                    length = i4;
                                }
                                it2 = it;
                                parameters3 = list;
                            }
                            rc rcVar2 = (rc) next;
                            z2 = false;
                            vn3 vn3VarU = t58Var2.U(zy5VarC, ak4.x(mi7Var3, false, null, 7));
                            if (rcVar2 != null) {
                                ArrayList arrayListM0 = gl0.M0(vn3VarU.getAnnotations(), rcVar2);
                                vn3VarU = ml6.I(vn3VarU, arrayListM0.isEmpty() ? pr2.y : new ed(0, arrayListM0));
                            }
                            xy6Var = ml6.h(vn3VarU, fs7Var3, ai7Var2);
                        }
                        fk6Var = fk6Var2;
                    } else {
                        it = it2;
                        list = parameters3;
                        z2 = false;
                        xy6Var = new xy6(t58Var2.U(zy5Var2, ib3VarX), fs7Var2);
                    }
                    arrayList.add(xy6Var);
                    it2 = it;
                    z5 = z2;
                    parameters3 = list;
                }
            } else {
                ArrayList arrayList2 = new ArrayList(il0.j0(parameters3, 10));
                Iterator it4 = parameters3.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(new xy6(au1.c(zt1.P, new String[]{((ai7) it4.next()).getName().b()})));
                }
                listB1 = gl0.b1(arrayList2);
            }
        } else {
            ArrayList arrayList3 = new ArrayList(il0.j0(parameters3, 10));
            for (ai7 ai7Var3 : parameters3) {
                if (ml6.x(ai7Var3, eh7Var2, ib3Var.e)) {
                    ei7VarI = oi7.l(ai7Var3, ib3Var);
                    t58Var = t58Var2;
                } else {
                    t58Var = t58Var2;
                    ei7VarI = ta4.i(ai7Var3, ib3.a(ib3Var, null, oy5Var.d(), null, null, 59), (dz6) t58Var.A, new gq3(ua3Var.a, new nb3(t58Var2, ai7Var3, ib3Var, eh7VarO, oy5Var)));
                }
                arrayList3.add(ei7VarI);
                t58Var2 = t58Var;
                eh7VarO = eh7VarO;
                eh7Var2 = null;
            }
            eh7Var = eh7VarO;
            listB1 = arrayList3;
        }
        return l70.G(zg7Var, eh7Var, listB1, z6);
    }

    public void z(int i) {
        rx5 rx5VarJ;
        int iE = E(i);
        ((eg0) this.z).I(iE);
        RecyclerView recyclerView = (RecyclerView) ((rr5) this.y).y;
        View childAt = recyclerView.getChildAt(iE);
        if (childAt != null && (rx5VarJ = RecyclerView.J(childAt)) != null) {
            if (rx5VarJ.j() && !rx5VarJ.o()) {
                StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                sb.append(rx5VarJ);
                q80.f(sb, recyclerView.z());
                return;
            }
            rx5VarJ.a(256);
        }
        RecyclerView.c(recyclerView, iE);
    }

    private final void R() {
    }

    private final void S() {
    }

    public /* synthetic */ t58(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    public /* synthetic */ t58(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.A = obj;
        this.y = obj2;
        this.z = obj3;
    }

    public t58(File file) {
        this.x = 12;
        file.getClass();
        this.y = file;
        final int i = 0;
        this.z = new z47(new pj2(this) { // from class: th1
            public final /* synthetic */ t58 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i2 = i;
                boolean z = true;
                t58 t58Var = this.y;
                switch (i2) {
                    case 0:
                        int iD = new yw1(((File) t58Var.y).getAbsolutePath()).d(0, "Orientation");
                        if (iD != 6 && iD != 8 && iD != 5 && iD != 7) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(((File) t58Var.y).getAbsolutePath(), options);
                        return options;
                }
            }
        });
        final int i2 = 1;
        this.A = new z47(new pj2(this) { // from class: th1
            public final /* synthetic */ t58 y;

            {
                this.y = this;
            }

            public final Object invoke() {
                int i3 = i2;
                boolean z = true;
                t58 t58Var = this.y;
                switch (i3) {
                    case 0:
                        int iD = new yw1(((File) t58Var.y).getAbsolutePath()).d(0, "Orientation");
                        if (iD != 6 && iD != 8 && iD != 5 && iD != 7) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(((File) t58Var.y).getAbsolutePath(), options);
                        return options;
                }
            }
        });
    }

    public /* synthetic */ t58(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public t58(ji4 ji4Var, xa2 xa2Var, EnumEntries enumEntries, ArrayList arrayList) {
        this.x = 15;
        xa2Var.getClass();
        enumEntries.getClass();
        this.y = ji4Var;
        this.z = xa2Var;
        this.A = enumEntries;
    }

    public t58(List list) {
        this.x = 25;
        this.A = list;
        this.y = new ArrayList(list.size());
        this.z = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.y).add(new jm6((List) ((ko8) ((a24) list.get(i)).b).y));
            ((ArrayList) this.z).add(((a24) list.get(i)).c.k0());
        }
    }

    public t58(WorkDatabase_Impl workDatabase_Impl) {
        this.x = 0;
        this.y = workDatabase_Impl;
        new ae1(workDatabase_Impl, false, 4);
        this.z = new ml(workDatabase_Impl, 16);
        this.A = new ml(workDatabase_Impl, 17);
    }

    public t58(Context context) {
        this.x = 19;
        context.getClass();
        this.y = new WeakReference(context);
    }

    public t58(nv0 nv0Var, Function1 function1) {
        this.x = 24;
        nv0Var.getClass();
        this.y = nv0Var;
        this.z = function1;
        this.A = qj8.b(nv0Var, new z7(11, null, this));
    }

    public t58(fk6 fk6Var, ci7 ci7Var) {
        this.x = 22;
        ci7Var.getClass();
        this.y = fk6Var;
        this.z = ci7Var;
        this.A = new dz6(new ta4(4));
    }

    public t58(rr5 rr5Var) {
        this.x = 8;
        this.y = rr5Var;
        this.z = new eg0();
        this.A = new ArrayList();
    }

    public t58() {
        this.x = 11;
        this.y = new Object();
    }

    public t58(k24 k24Var, View view) {
        Object m24Var;
        this.x = 26;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            m24Var = new o24();
        } else {
            m24Var = i >= 33 ? new m24() : null;
        }
        this.y = m24Var;
        this.z = k24Var;
        this.A = view;
    }

    public t58(FirebaseMessagingService firebaseMessagingService, lq4 lq4Var, ExecutorService executorService) {
        this.x = 13;
        this.y = executorService;
        this.z = firebaseMessagingService;
        this.A = lq4Var;
    }

    public t58(Runnable runnable) {
        this.x = 27;
        this.z = new CopyOnWriteArrayList();
        this.A = new HashMap();
        this.y = runnable;
    }

    public t58(byte[] bArr, et3 et3Var) {
        this.x = 7;
        this.y = bArr;
        this.z = null;
        this.A = et3Var;
    }

    public t58(Uri uri, et3 et3Var) {
        this.x = 7;
        this.y = null;
        this.z = uri;
        this.A = et3Var;
    }

    public t58(d64 d64Var, et3 et3Var) {
        this.x = 7;
        this.y = d64Var.k;
        this.z = d64Var.m;
        this.A = et3Var;
    }

    public t58(oy oyVar, String str, ReactApplicationContext reactApplicationContext) {
        this.x = 4;
        str.getClass();
        this.A = oyVar;
        this.y = str;
        this.z = reactApplicationContext;
    }

    public t58(r57 r57Var, o71 o71Var, t81 t81Var, Set set) {
        this.x = 14;
        this.y = o71Var;
        this.z = r57Var;
        this.A = t81Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            N(str, 0, str.length(), 1, true, new k66(str));
        }
    }

    public t58(wq[] wqVarArr) {
        this.x = 10;
        lp6 lp6Var = new lp6();
        xs6 xs6Var = new xs6();
        xs6Var.c = 1.0f;
        xs6Var.d = 1.0f;
        tq tqVar = tq.e;
        xs6Var.e = tqVar;
        xs6Var.f = tqVar;
        xs6Var.g = tqVar;
        xs6Var.h = tqVar;
        ByteBuffer byteBuffer = wq.a;
        xs6Var.k = byteBuffer;
        xs6Var.l = byteBuffer;
        xs6Var.b = -1;
        wq[] wqVarArr2 = new wq[wqVarArr.length + 2];
        this.y = wqVarArr2;
        System.arraycopy(wqVarArr, 0, wqVarArr2, 0, wqVarArr.length);
        this.z = lp6Var;
        this.A = xs6Var;
        wqVarArr2[wqVarArr.length] = lp6Var;
        wqVarArr2[wqVarArr.length + 1] = xs6Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t58(String str, int i) {
        this.x = i;
        switch (i) {
            case 28:
                be1 be1Var = new be1(23, false);
                this.z = be1Var;
                this.A = be1Var;
                this.y = str;
                break;
            case 29:
                zu4 zu4Var = new zu4(0);
                this.z = zu4Var;
                this.A = zu4Var;
                this.y = str;
                break;
            default:
                String strConcat = "ExoPlayer:Loader:".concat(str);
                String str2 = sq7.a;
                this(2, new r06(Executors.newSingleThreadExecutor(new ap0(strConcat, 1)), new du3(0)));
                break;
        }
    }

    public t58(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, c71 c71Var) {
        this.x = 21;
        xq7.j(c71Var, "Argument must not be null");
        this.y = c71Var;
        xq7.j(arrayList, "Argument must not be null");
        this.z = arrayList;
        this.A = new a(parcelFileDescriptor);
    }

    public t58(s00 s00Var) {
        this.x = 5;
        this.y = s00Var;
        int i = Build.VERSION.SDK_INT;
        this.z = i >= 29 ? q00.b(s00Var.a) : null;
        this.A = i <= 29 ? new lp1(25) : null;
    }
}
