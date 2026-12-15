package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wq5 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ boolean z;

    public wq5(bn8 bn8Var, uq8 uq8Var, boolean z, hb8 hb8Var) {
        this.x = 6;
        this.y = uq8Var;
        this.z = z;
        this.B = hb8Var;
        Objects.requireNonNull(bn8Var);
        this.A = bn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrG;
        Executor executorUnconfigurableExecutorService;
        int iA;
        int i = 0;
        switch (this.x) {
            case 0:
                String str = (String) this.y;
                String str2 = (String) this.B;
                boolean z = this.z;
                Promise promise = (Promise) this.A;
                String strB = fr5.b(str);
                if (strB != null) {
                    str = strB;
                }
                try {
                    if (strB != null && strB.startsWith("bundle-assets://")) {
                        InputStream inputStreamOpen = yq5.b.getAssets().open(str.replace("bundle-assets://", ""));
                        try {
                            bArrG = rq5.g(inputStreamOpen);
                            inputStreamOpen.close();
                        } catch (Throwable th) {
                            if (inputStreamOpen == null) {
                                throw th;
                            }
                            try {
                                inputStreamOpen.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } else if (strB == null) {
                        InputStream inputStreamOpenInputStream = yq5.b.getContentResolver().openInputStream(Uri.parse(str));
                        try {
                            if (inputStreamOpenInputStream == null) {
                                promise.reject("ENOENT", "No such file '" + str + "'");
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                    return;
                                }
                                return;
                            }
                            bArrG = rq5.g(inputStreamOpenInputStream);
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th3) {
                            if (inputStreamOpenInputStream == null) {
                                throw th3;
                            }
                            try {
                                inputStreamOpenInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } else {
                        FileInputStream fileInputStream = new FileInputStream(new File(str));
                        try {
                            bArrG = rq5.g(fileInputStream);
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            try {
                                fileInputStream.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    }
                    if (z) {
                        throw new IllegalStateException("Read file with transform was specified but the shared file transformer is not set");
                    }
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1396204209) {
                        if (iHashCode != 3600241) {
                            if (iHashCode == 93106001 && lowerCase.equals("ascii")) {
                                WritableArray writableArrayCreateArray = Arguments.createArray();
                                int length = bArrG.length;
                                while (i < length) {
                                    writableArrayCreateArray.pushInt(bArrG[i]);
                                    i++;
                                }
                                promise.resolve(writableArrayCreateArray);
                                return;
                            }
                        } else if (lowerCase.equals("utf8")) {
                            promise.resolve(new String(bArrG));
                            return;
                        }
                    } else if (lowerCase.equals("base64")) {
                        promise.resolve(Base64.encodeToString(bArrG, 2));
                        return;
                    }
                    promise.resolve(new String(bArrG));
                    return;
                } catch (FileNotFoundException e) {
                    String localizedMessage = e.getLocalizedMessage();
                    if (localizedMessage.contains("EISDIR")) {
                        promise.reject("EISDIR", pa3.l("Expecting a file but '", str, "' is a directory; ", localizedMessage));
                        return;
                    } else {
                        promise.reject("ENOENT", pa3.l("No such file '", str, "'; ", localizedMessage));
                        return;
                    }
                } catch (Exception e2) {
                    promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
                    return;
                }
            case 1:
                String str3 = (String) this.y;
                ReadableArray readableArray = (ReadableArray) this.B;
                boolean z2 = this.z;
                Promise promise2 = (Promise) this.A;
                try {
                    File file = new File(str3);
                    File parentFile = file.getParentFile();
                    if (!file.exists()) {
                        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                            promise2.reject("ENOTDIR", "Failed to create parent directory of '" + str3 + "'");
                            return;
                        }
                        if (!file.createNewFile()) {
                            promise2.reject("ENOENT", "File '" + str3 + "' does not exist and could not be created");
                            return;
                        }
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file, z2);
                    try {
                        byte[] bArr = new byte[readableArray.size()];
                        while (i < readableArray.size()) {
                            bArr[i] = (byte) readableArray.getInt(i);
                            i++;
                        }
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        promise2.resolve(Integer.valueOf(readableArray.size()));
                        return;
                    } catch (Throwable th7) {
                        fileOutputStream.close();
                        throw th7;
                    }
                } catch (FileNotFoundException unused) {
                    promise2.reject("ENOENT", "File '" + str3 + "' does not exist and could not be created");
                    return;
                } catch (Exception e3) {
                    promise2.reject("EUNSPECIFIED", e3.getLocalizedMessage());
                    return;
                }
            case 2:
                o42 o42Var = (o42) this.B;
                boolean z3 = this.z;
                File file2 = ((fi1) ((km7) this.A)).a;
                hm5.k0("fb-UnpackingSoSource", "starting syncer worker");
                try {
                    try {
                        if (z3) {
                            e57.c(file2);
                        }
                        km7.i((File) this.y, (byte) 1, z3);
                        return;
                    } finally {
                        hm5.k0("fb-UnpackingSoSource", "releasing dso store lock for " + file2 + " (from syncer thread)");
                        o42Var.close();
                    }
                } catch (IOException e4) {
                    c82.o(e4);
                    return;
                }
            case 3:
                Intent intent = (Intent) this.y;
                Context context = (Context) this.B;
                boolean z4 = this.z;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.A;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 == null) {
                        int iIntValue = 500;
                        if (intent.getExtras() != null) {
                            hk0 hk0Var = new hk0(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (FirebaseInstanceIdReceiver.class) {
                                try {
                                    SoftReference softReference = FirebaseInstanceIdReceiver.b;
                                    executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                                    if (executorUnconfigurableExecutorService == null) {
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zi4("pscm-ack-executor", 0));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        FirebaseInstanceIdReceiver.b = new SoftReference(executorUnconfigurableExecutorService);
                                    }
                                } catch (Throwable th8) {
                                    throw th8;
                                }
                                break;
                            }
                            executorUnconfigurableExecutorService.execute(new cr0(context, hk0Var, countDownLatch));
                            try {
                                iIntValue = ((Integer) q23.d(new ba5(context, 1).W0(intent))).intValue();
                            } catch (InterruptedException | ExecutionException e5) {
                                Log.e("FirebaseMessaging", "Failed to send message to service.", e5);
                            }
                            try {
                                if (!countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                    Log.w("CloudMessagingReceiver", "Message ack timed out");
                                }
                            } catch (InterruptedException e6) {
                                Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e6.toString()));
                            }
                        }
                        iA = iIntValue;
                        break;
                    } else {
                        iA = FirebaseInstanceIdReceiver.a(intent2);
                    }
                    if (z4 && pendingResult != null) {
                        pendingResult.setResultCode(iA);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th9) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th9;
                }
            case 4:
                bn8 bn8Var = (bn8) this.A;
                bg8 bg8Var = bn8Var.B;
                if (bg8Var != null) {
                    bn8Var.y1(bg8Var, this.z ? null : (kp8) this.B, (uq8) this.y);
                    bn8Var.t1();
                    return;
                } else {
                    yg8 yg8Var = ((ni8) ((ko8) bn8Var).y).C;
                    ni8.g(yg8Var);
                    yg8Var.D.b("Discarding data. Failed to set user property");
                    return;
                }
            case 5:
                bn8 bn8Var2 = (bn8) this.A;
                bg8 bg8Var2 = bn8Var2.B;
                if (bg8Var2 != null) {
                    bn8Var2.y1(bg8Var2, this.z ? null : (uc8) this.B, (uq8) this.y);
                    bn8Var2.t1();
                    return;
                } else {
                    yg8 yg8Var2 = ((ni8) ((ko8) bn8Var2).y).C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.b("Discarding data. Failed to send event to service");
                    return;
                }
            default:
                bn8 bn8Var3 = (bn8) this.A;
                bg8 bg8Var3 = bn8Var3.B;
                if (bg8Var3 != null) {
                    bn8Var3.y1(bg8Var3, this.z ? null : (hb8) this.B, (uq8) this.y);
                    bn8Var3.t1();
                    return;
                } else {
                    yg8 yg8Var3 = ((ni8) ((ko8) bn8Var3).y).C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.b("Discarding data. Failed to send conditional user property to service");
                    return;
                }
        }
    }

    public /* synthetic */ wq5(String str, Object obj, boolean z, Promise promise, int i) {
        this.x = i;
        this.y = str;
        this.B = obj;
        this.z = z;
        this.A = promise;
    }

    public /* synthetic */ wq5(bn8 bn8Var, uq8 uq8Var, boolean z, i4 i4Var, int i) {
        this.x = i;
        this.y = uq8Var;
        this.z = z;
        this.B = i4Var;
        this.A = bn8Var;
    }

    public /* synthetic */ wq5(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.x = 3;
        this.y = intent;
        this.B = context;
        this.z = z;
        this.A = pendingResult;
    }

    public wq5(km7 km7Var, boolean z, File file, o42 o42Var) {
        this.x = 2;
        this.A = km7Var;
        this.z = z;
        this.y = file;
        this.B = o42Var;
    }
}
