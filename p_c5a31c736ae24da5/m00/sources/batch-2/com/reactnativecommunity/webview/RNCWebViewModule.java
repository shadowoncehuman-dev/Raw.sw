package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.n25;
import defpackage.qm5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = NativeRNCWebViewModuleSpec.NAME)
public class RNCWebViewModule extends NativeRNCWebViewModuleSpec {
    private final yi5 mRNCWebViewModuleImpl;

    public RNCWebViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mRNCWebViewModuleImpl = new yi5(reactApplicationContext);
    }

    public void downloadFile(String str) {
        this.mRNCWebViewModuleImpl.b(str);
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec
    public String getName() {
        return NativeRNCWebViewModuleSpec.NAME;
    }

    public boolean grantFileDownloaderPermissions(String str, String str2) {
        yi5 yi5Var = this.mRNCWebViewModuleImpl;
        ReactApplicationContext reactApplicationContext = yi5Var.x;
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (Build.VERSION.SDK_INT > 28) {
            return true;
        }
        boolean z = lq7.n(currentActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (z) {
            return z;
        }
        ComponentCallbacks2 currentActivity2 = reactApplicationContext.getCurrentActivity();
        if (currentActivity2 == null) {
            a66.m("Tried to use permissions API while not attached to an Activity.");
            return false;
        }
        if (currentActivity2 instanceof n25) {
            ((qm5) ((n25) currentActivity2)).t(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1, new aw4(yi5Var, str, str2));
            return z;
        }
        a66.m("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
        return false;
    }

    public void setDownloadRequest(DownloadManager.Request request) {
        this.mRNCWebViewModuleImpl.y = request;
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec
    public void shouldStartLoadWithLockIdentifier(boolean z, double d) {
        AtomicReference atomicReference;
        this.mRNCWebViewModuleImpl.getClass();
        xi5 xi5Var = yi5.C;
        Double dValueOf = Double.valueOf(d);
        synchronized (xi5Var) {
            atomicReference = (AtomicReference) xi5Var.b.get(dValueOf);
        }
        if (atomicReference != null) {
            synchronized (atomicReference) {
                try {
                    atomicReference.set(z ? wi5.z : wi5.y);
                    atomicReference.notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean startPhotoPickerIntent(ValueCallback<Uri[]> valueCallback, String[] strArr, boolean z, boolean z2) {
        Throwable e;
        Intent intent;
        Throwable e2;
        Intent intent2;
        yi5 yi5Var = this.mRNCWebViewModuleImpl;
        yi5Var.z = valueCallback;
        ReactApplicationContext reactApplicationContext = yi5Var.x;
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        ArrayList arrayList = new ArrayList();
        Activity currentActivity2 = reactApplicationContext.getCurrentActivity();
        Intent intent3 = null;
        try {
            if (!Arrays.asList(currentActivity2.getPackageManager().getPackageInfo(currentActivity2.getApplicationContext().getPackageName(), 4096).requestedPermissions).contains("android.permission.CAMERA") || lq7.n(currentActivity2, "android.permission.CAMERA") == 0) {
                String[] strArrC = yi5.c(strArr);
                if (yi5.a("*/*", strArrC).booleanValue() || yi5.a("image", strArrC).booleanValue()) {
                    try {
                        File fileD = yi5Var.d(2);
                        yi5Var.A = fileD;
                        Uri uriE = yi5Var.e(fileD);
                        intent = new Intent("android.media.action.IMAGE_CAPTURE");
                        try {
                            intent.putExtra("output", uriE);
                        } catch (IOException e3) {
                            e = e3;
                            Log.e("CREATE FILE", "Error occurred while creating the File", e);
                            e.printStackTrace();
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            Log.e("CREATE FILE", "Error occurred while creating the File", e);
                            e.printStackTrace();
                        }
                    } catch (IOException | IllegalArgumentException e5) {
                        e = e5;
                        intent = null;
                    }
                    if (intent != null) {
                        arrayList.add(intent);
                    }
                } else {
                    intent = null;
                }
                String[] strArrC2 = yi5.c(strArr);
                if (yi5.a("*/*", strArrC2).booleanValue() || yi5.a("video", strArrC2).booleanValue()) {
                    try {
                        File fileD2 = yi5Var.d(3);
                        yi5Var.B = fileD2;
                        Uri uriE2 = yi5Var.e(fileD2);
                        intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                        try {
                            intent2.putExtra("output", uriE2);
                        } catch (IOException | IllegalArgumentException e6) {
                            e2 = e6;
                            intent3 = intent2;
                            Log.e("CREATE FILE", "Error occurred while creating the File", e2);
                            e2.printStackTrace();
                            intent2 = intent3;
                        }
                    } catch (IOException e7) {
                        e2 = e7;
                    } catch (IllegalArgumentException e8) {
                        e2 = e8;
                    }
                    if (intent2 != null) {
                        arrayList.add(intent2);
                    }
                }
                intent3 = intent;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Intent intent4 = new Intent("android.intent.action.CHOOSER");
        if (!z2) {
            Intent intent5 = new Intent("android.intent.action.GET_CONTENT");
            intent5.addCategory("android.intent.category.OPENABLE");
            intent5.setType("*/*");
            intent5.putExtra("android.intent.extra.MIME_TYPES", yi5.c(strArr));
            intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
            intent4.putExtra("android.intent.extra.INTENT", intent5);
            intent4.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            intent3 = intent4;
        }
        if (intent3 == null) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Camera permission");
        } else if (intent3.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intent3, 1);
        } else {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        }
        return true;
    }
}
