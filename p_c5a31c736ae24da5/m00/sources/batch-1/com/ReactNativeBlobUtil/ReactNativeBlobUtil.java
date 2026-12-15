package com.ReactNativeBlobUtil;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import com.facebook.fbreact.specs.NativeBlobUtilsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import defpackage.b52;
import defpackage.bv0;
import defpackage.c7;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ReactNativeBlobUtil extends NativeBlobUtilsSpec {
    private final yq5 delegate;

    public ReactNativeBlobUtil(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new yq5(reactApplicationContext);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void actionViewIntent(String str, String str2, String str3, Promise promise) {
        Uri uriD;
        this.delegate.getClass();
        try {
            if (str == null || !str.startsWith("content://")) {
                uriD = b52.d(yq5.b, new File(str), yq5.b.getPackageName() + ".provider");
            } else {
                uriD = Uri.parse(str);
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriD, str2);
            intent.setFlags(1);
            intent.addFlags(268435456);
            if (str3 != null) {
                intent = Intent.createChooser(intent, str3);
            }
            try {
                yq5.b.startActivity(intent);
                promise.resolve(Boolean.TRUE);
            } catch (ActivityNotFoundException unused) {
                promise.reject("ENOAPP", "No app installed for " + str2);
            }
            yq5.e = true;
            yq5.b.addLifecycleEventListener(new u63(1, promise));
        } catch (Exception e) {
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void addCompleteDownload(ReadableMap readableMap, Promise promise) {
        this.delegate.getClass();
        DownloadManager downloadManager = (DownloadManager) yq5.b.getSystemService("download");
        if (readableMap == null || !readableMap.hasKey("path")) {
            promise.reject("EINVAL", "ReactNativeBlobUtil.addCompleteDownload config or path missing.");
            return;
        }
        String strB = fr5.b(readableMap.getString("path"));
        if (strB == null) {
            promise.reject("EINVAL", "ReactNativeBlobUtil.addCompleteDownload can not resolve URI:" + readableMap.getString("path"));
        } else {
            try {
                downloadManager.addCompletedDownload(readableMap.hasKey("title") ? readableMap.getString("title") : "", readableMap.hasKey("description") ? readableMap.getString("description") : "", true, readableMap.hasKey("mime") ? readableMap.getString("mime") : null, strB, Long.valueOf(rq5.h(strB).getString("size")).longValue(), readableMap.hasKey("showNotification") && readableMap.getBoolean("showNotification"));
                promise.resolve(null);
            } catch (Exception e) {
                promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void cancelRequest(String str, Callback callback) {
        this.delegate.getClass();
        try {
            dr5.a(str);
            callback.invoke(null, str);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage(), null);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void closeStream(String str, Callback callback) {
        this.delegate.getClass();
        try {
            HashMap map = er5.d;
            OutputStream outputStream = ((er5) map.get(str)).c;
            map.remove(str);
            outputStream.close();
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.InputStream] */
    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void copyToInternal(String str, String str2, Promise promise) throws Throwable {
        Throwable th;
        IOException e;
        this.delegate.getClass();
        ?? OpenInputStream = Uri.parse(str);
        ?? contentResolver = yq5.b.getApplicationContext().getContentResolver();
        File file = new File(str2);
        ?? fileOutputStream = "ReactNativeBlobUtil.copyToInternal: Cannot create parent folders<'";
        if (!file.exists()) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    promise.reject("ReactNativeBlobUtil.copyToInternal: Cannot create parent folders<'" + str2);
                    return;
                }
                boolean zCreateNewFile = file.createNewFile();
                fileOutputStream = zCreateNewFile;
                if (!zCreateNewFile) {
                    promise.reject("ReactNativeBlobUtil.copyToInternal: Destination file at '" + str2 + "' already exists");
                    return;
                }
            } catch (IOException e2) {
                StringBuilder sb = new StringBuilder("ReactNativeBlobUtil.copyToInternal: Could not create file: ");
                sb.append(e2.getLocalizedMessage());
                promise.reject(sb.toString());
                fileOutputStream = sb;
            }
        }
        try {
            try {
                OpenInputStream = contentResolver.openInputStream(OpenInputStream);
                try {
                    fileOutputStream = new FileOutputStream(str2);
                    try {
                        byte[] bArr = new byte[10240];
                        while (true) {
                            int i = OpenInputStream.read(bArr);
                            if (i > 0) {
                                fileOutputStream.write(bArr, 0, i);
                            } else {
                                try {
                                    break;
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                        OpenInputStream.close();
                    } catch (IOException e4) {
                        e = e4;
                        promise.reject("ReactNativeBlobUtil.copyToInternal:  Could not write data: " + e.getLocalizedMessage());
                        if (OpenInputStream != 0) {
                            try {
                                OpenInputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (fileOutputStream != 0) {
                        }
                        promise.resolve("");
                    }
                } catch (IOException e6) {
                    fileOutputStream = 0;
                    e = e6;
                } catch (Throwable th2) {
                    fileOutputStream = 0;
                    th = th2;
                    if (OpenInputStream != 0) {
                        try {
                            OpenInputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (fileOutputStream == 0) {
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (IOException e8) {
                        e8.printStackTrace();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e9) {
            fileOutputStream = 0;
            e = e9;
            OpenInputStream = 0;
        } catch (Throwable th4) {
            fileOutputStream = 0;
            th = th4;
            OpenInputStream = 0;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        promise.resolve("");
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void copyToMediaStore(ReadableMap readableMap, String str, String str2, Promise promise) {
        this.delegate.getClass();
        if (!readableMap.hasKey("name") || !readableMap.hasKey("parentFolder") || !readableMap.hasKey("mimeType")) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid filedata: " + readableMap.toString());
            return;
        }
        if (str == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid mediatype");
            return;
        }
        if (str2 == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid path");
            return;
        }
        n21 n21Var = new n21(readableMap.getString("name"), readableMap.getString("mimeType"), readableMap.getString("parentFolder"));
        int iU = pa3.u(str);
        ReactApplicationContext reactApplicationContext = yq5.b;
        Uri uriI = v05.I(n21Var, iU);
        if (uriI == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "File could not be created");
        } else if (v05.c0(uriI, str2, false, promise, yq5.b)) {
            promise.resolve(uriI.toString());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void cp(String str, String str2, Callback callback) {
        this.delegate.getClass();
        yq5.c.execute(new cr0(str, str2, callback, 5));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void createFile(String str, String str2, String str3, Promise promise) {
        this.delegate.getClass();
        yq5.c.execute(new rd0(str, str2, str3, promise, 2, false));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void createFileASCII(String str, ReadableArray readableArray, Promise promise) {
        this.delegate.getClass();
        yq5.c.execute(new cr0(str, readableArray, promise, 4));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void createMediaFile(ReadableMap readableMap, String str, Promise promise) {
        this.delegate.getClass();
        if (!readableMap.hasKey("name") || !readableMap.hasKey("parentFolder") || !readableMap.hasKey("mimeType")) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid filedata: " + readableMap.toString());
            return;
        }
        if (str == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid mediatype");
        }
        n21 n21Var = new n21(readableMap.getString("name"), readableMap.getString("mimeType"), readableMap.getString("parentFolder"));
        int iU = pa3.u(str);
        ReactApplicationContext reactApplicationContext = yq5.b;
        Uri uriI = v05.I(n21Var, iU);
        if (uriI != null) {
            promise.resolve(uriI.toString());
        } else {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "File could not be created");
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void df(Callback callback) {
        this.delegate.getClass();
        yq5.d.execute(new c7(23, callback));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void enableProgressReport(String str, double d, double d2) {
        this.delegate.getClass();
        dr5.W.put(str, new zq5((int) d, (int) d2));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void enableUploadProgressReport(String str, double d, double d2) {
        this.delegate.getClass();
        dr5.X.put(str, new zq5((int) d, (int) d2));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void exists(String str, Callback callback) {
        this.delegate.getClass();
        if (str != null && str.startsWith("bundle-assets://")) {
            try {
                yq5.b.getAssets().openFd(str.replace("bundle-assets://", ""));
                callback.invoke(Boolean.TRUE, Boolean.FALSE);
                return;
            } catch (IOException unused) {
                Boolean bool = Boolean.FALSE;
                callback.invoke(bool, bool);
                return;
            }
        }
        String strB = fr5.b(str);
        if (strB == null) {
            Boolean bool2 = Boolean.FALSE;
            callback.invoke(bool2, bool2);
        } else {
            callback.invoke(Boolean.valueOf(new File(strB).exists()), Boolean.valueOf(new File(strB).isDirectory()));
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void fetchBlob(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, Callback callback) {
        yq5 yq5Var = this.delegate;
        yq5Var.getClass();
        new dr5(readableMap, str, str2, str3, readableMap2, str4, null, yq5Var.a, callback).run();
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void fetchBlobForm(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, ReadableArray readableArray, Callback callback) {
        yq5 yq5Var = this.delegate;
        yq5Var.getClass();
        new dr5(readableMap, str, str2, str3, readableMap2, null, readableArray, yq5Var.a, callback).run();
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getBlob(String str, String str2, Promise promise) {
        this.delegate.getClass();
        try {
            InputStream inputStreamOpenInputStream = yq5.b.getApplicationContext().getContentResolver().openInputStream(Uri.parse(str));
            int iAvailable = inputStreamOpenInputStream.available();
            byte[] bArr = new byte[iAvailable];
            int i = inputStreamOpenInputStream.read(bArr);
            inputStreamOpenInputStream.close();
            if (i < iAvailable) {
                promise.reject("EUNSPECIFIED", "Read only " + i + " bytes of " + iAvailable);
                return;
            }
            String lowerCase = str2.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1396204209) {
                if (iHashCode == 93106001 && lowerCase.equals("ascii")) {
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i2 = 0; i2 < iAvailable; i2++) {
                        writableArrayCreateArray.pushInt(bArr[i2]);
                    }
                    promise.resolve(writableArrayCreateArray);
                    return;
                }
            } else if (lowerCase.equals("base64")) {
                promise.resolve(Base64.encodeToString(bArr, 2));
                return;
            }
            promise.resolve(new String(bArr));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getContentIntent(String str, Promise promise) {
        this.delegate.getClass();
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        if (str != null) {
            intent.setType(str);
        } else {
            intent.setType("*/*");
        }
        yq5.f.put(99900, promise);
        yq5.b.startActivityForResult(intent, 99900, null);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeBlobUtilsSpec.NAME;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getSDCardApplicationDir(Promise promise) {
        this.delegate.getClass();
        ReactApplicationContext reactApplicationContext = yq5.b;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            promise.reject("ReactNativeBlobUtil.getSDCardApplicationDir", "External storage not mounted");
            return;
        }
        try {
            promise.resolve(reactApplicationContext.getExternalFilesDir(null).getParentFile().getAbsolutePath());
        } catch (Exception e) {
            promise.reject("ReactNativeBlobUtil.getSDCardApplicationDir", e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getSDCardDir(Promise promise) {
        this.delegate.getClass();
        ReactApplicationContext reactApplicationContext = yq5.b;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            promise.reject("ReactNativeBlobUtil.getSDCardDir", "External storage not mounted");
            return;
        }
        try {
            promise.resolve(reactApplicationContext.getExternalFilesDir(null).getAbsolutePath());
        } catch (Exception e) {
            promise.reject("ReactNativeBlobUtil.getSDCardDir", e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap map = new HashMap();
        map.putAll(rq5.d(getReactApplicationContext()));
        getReactApplicationContext();
        map.putAll(rq5.c());
        return map;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void hash(String str, String str2, Promise promise) {
        this.delegate.getClass();
        yq5.c.execute(new cr0(str, str2, promise, 3));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void ls(String str, Promise promise) {
        this.delegate.getClass();
        try {
            String strB = fr5.b(str);
            File file = new File(strB);
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + strB + "'");
                return;
            }
            if (!file.isDirectory()) {
                promise.reject("ENOTDIR", "Not a directory '" + strB + "'");
                return;
            }
            String[] list = new File(strB).list();
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (String str2 : list) {
                writableArrayCreateArray.pushString(str2);
            }
            promise.resolve(writableArrayCreateArray);
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void lstat(String str, Callback callback) {
        this.delegate.getClass();
        new pq5(0, callback).execute(fr5.b(str));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void mkdir(String str, Promise promise) {
        this.delegate.getClass();
        String strB = fr5.b(str);
        File file = new File(strB);
        if (file.exists()) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.isDirectory() ? "Folder" : "File");
            sb.append(" '");
            sb.append(strB);
            sb.append("' already exists");
            promise.reject("EEXIST", sb.toString());
            return;
        }
        try {
            if (file.mkdirs()) {
                promise.resolve(Boolean.TRUE);
                return;
            }
            promise.reject("EUNSPECIFIED", "mkdir failed to create some or all directories in '" + strB + "'");
        } catch (Exception e) {
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void mv(String str, String str2, Callback callback) {
        this.delegate.getClass();
        String strB = fr5.b(str);
        String strB2 = fr5.b(str2);
        File file = new File(strB);
        if (!file.exists()) {
            callback.invoke(dr0.j("Source file at path `", strB, "` does not exist"));
            return;
        }
        try {
            File file2 = new File(strB2);
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                callback.invoke("mv failed because the destination directory doesn't exist");
                return;
            }
            if (file2.exists()) {
                file2.delete();
            }
            if (file.renameTo(file2)) {
                callback.invoke(new Object[0]);
            } else {
                callback.invoke("mv failed for unknown reasons");
            }
        } catch (Exception e) {
            callback.invoke(e.toString());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void readFile(String str, String str2, boolean z, Promise promise) {
        this.delegate.getClass();
        yq5.c.execute(new wq5(str, str2, z, promise, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void readStream(String str, String str2, double d, double d2, String str3) {
        this.delegate.getClass();
        yq5.d.execute(new uq5(yq5.b, str, str2, (int) d, (int) d2, str3));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void removeSession(ReadableArray readableArray, Callback callback) {
        this.delegate.getClass();
        new pq5(1, callback).execute(readableArray);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void scanFile(ReadableArray readableArray, Callback callback) {
        this.delegate.getClass();
        yq5.c.execute(new cr0(readableArray, yq5.b, callback, 6));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void slice(String str, String str2, double d, double d2, Promise promise) {
        long j = (long) d;
        long j2 = (long) d2;
        this.delegate.getClass();
        try {
            String strB = fr5.b(str2);
            if (!str.startsWith("content://") && new File(fr5.b(str)).isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
                return;
            }
            InputStream inputStreamF = rq5.f(str);
            if (inputStreamF == null) {
                promise.reject("ENOENT", "No such file '" + str + "'");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(strB));
            long jSkip = inputStreamF.skip(j);
            if (jSkip != j) {
                promise.reject("EUNSPECIFIED", "Skipped " + jSkip + " instead of the specified " + j + " bytes");
                return;
            }
            byte[] bArr = new byte[10240];
            int i = (int) (j2 - j);
            while (i > 0) {
                int i2 = inputStreamF.read(bArr, 0, 10240);
                if (i2 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, Math.min(i, i2));
                i -= i2;
            }
            inputStreamF.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            promise.resolve(strB);
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void stat(String str, Callback callback) {
        this.delegate.getClass();
        try {
            String strB = fr5.b(str);
            WritableMap writableMapH = rq5.h(strB);
            if (writableMapH != null) {
                callback.invoke(null, writableMapH);
                return;
            }
            callback.invoke("failed to stat path `" + strB + "` because it does not exist or it is not a folder", null);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public String syncPathAppGroup(String str) {
        return null;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void unlink(String str, Callback callback) {
        this.delegate.getClass();
        try {
            rq5.a(new File(fr5.b(str)));
            callback.invoke(null, Boolean.TRUE);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage(), Boolean.FALSE);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeArrayChunk(String str, ReadableArray readableArray, Callback callback) {
        this.delegate.getClass();
        try {
            OutputStream outputStream = ((er5) er5.d.get(str)).c;
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            outputStream.write(bArr);
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeChunk(String str, String str2, Callback callback) {
        this.delegate.getClass();
        er5 er5Var = (er5) er5.d.get(str);
        try {
            er5Var.c.write(fr5.c(str2, er5Var.b));
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeFile(String str, String str2, String str3, boolean z, boolean z2, Promise promise) {
        this.delegate.getClass();
        yq5.c.execute(new xq5(str, str2, str3, z, z2, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeFileArray(String str, ReadableArray readableArray, boolean z, Promise promise) {
        this.delegate.getClass();
        yq5.c.execute(new wq5(str, readableArray, z, promise, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeStream(String str, String str2, boolean z, Callback callback) {
        OutputStream outputStreamOpenOutputStream;
        this.delegate.getClass();
        er5 er5Var = new er5(yq5.b);
        String strB = fr5.b(str);
        if (strB != null) {
            str = strB;
        }
        try {
            if (strB == null || !str.startsWith("bundle-assets://")) {
                outputStreamOpenOutputStream = strB == null ? yq5.b.getContentResolver().openOutputStream(Uri.parse(str)) : new FileOutputStream(er5.d(str), z);
            } else {
                outputStreamOpenOutputStream = yq5.b.getAssets().openFd(str.replace("bundle-assets://", "")).createOutputStream();
            }
            er5Var.b = str2;
            String string = UUID.randomUUID().toString();
            er5.d.put(string, er5Var);
            er5Var.c = outputStreamOpenOutputStream;
            callback.invoke(null, null, string);
        } catch (Exception e) {
            StringBuilder sbN = bv0.n("Failed to create write stream at path `", str, "`; ");
            sbN.append(e.getLocalizedMessage());
            callback.invoke("EUNSPECIFIED", sbN.toString());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeToMediaFile(String str, String str2, boolean z, Promise promise) {
        this.delegate.getClass();
        if (v05.c0(Uri.parse(str), str2, z, promise, yq5.b)) {
            promise.resolve("Success");
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    @ReactMethod
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void emitExpiredEvent(Callback callback) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getEnvironmentDirs(Callback callback) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    @ReactMethod
    public void removeListeners(double d) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void excludeFromBackupKey(String str, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void pathForAppGroup(String str, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void presentOpenInMenu(String str, String str2, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void presentOptionsMenu(String str, String str2, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void presentPreview(String str, String str2, Promise promise) {
    }
}
