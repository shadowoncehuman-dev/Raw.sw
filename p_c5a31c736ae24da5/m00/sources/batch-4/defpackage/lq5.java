package defpackage;

import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lq5 extends k26 {
    public ReadableArray b;
    public final String c;
    public String d;
    public int e;
    public t94 f;
    public File g;
    public long a = 0L;
    public Boolean h = Boolean.FALSE;

    public lq5(String str) {
        this.c = str;
    }

    public static void d(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[10240];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                inputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0299 */
    /* JADX WARN: Code duplicated, block: B:56:0x0146 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [com.facebook.react.bridge.ReadableMap] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final File a() throws Throwable {
        Throwable th;
        ?? r12;
        Exception e;
        ?? r3;
        int length;
        Throwable th2;
        Exception e2;
        ?? r13;
        String str = "ReactNativeBlobUtil-" + this.c;
        File fileCreateTempFile = File.createTempFile("rnfb-form-tmp", "", yq5.b.getCacheDir());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        ArrayList arrayList = new ArrayList();
        ReactApplicationContext reactApplicationContext = yq5.b;
        long jAvailable = 0;
        int i = 0;
        while (i < this.b.size()) {
            ?? map = this.b.getMap(i);
            kq5 kq5Var = new kq5();
            File file = fileCreateTempFile;
            if (map.hasKey("name")) {
                kq5Var.a = map.getString("name");
            }
            if (map.hasKey("filename")) {
                kq5Var.b = map.getString("filename");
            }
            if (map.hasKey("type")) {
                kq5Var.c = map.getString("type");
            } else {
                kq5Var.c = kq5Var.b == null ? "text/plain" : "application/octet-stream";
            }
            if (map.hasKey("data")) {
                kq5Var.d = map.getString("data");
            }
            arrayList.add(kq5Var);
            String str2 = kq5Var.d;
            if (str2 == null) {
                fr5.a("ReactNativeBlobUtil multipart request builder has found a field without `data` property, the field `" + kq5Var.a + "` will be removed implicitly.");
            } else if (kq5Var.b == null) {
                length = str2.getBytes().length;
                jAvailable += (long) length;
            } else if (str2.startsWith("ReactNativeBlobUtil-file://")) {
                String strB = fr5.b(str2.substring(27));
                if (strB == null || !strB.startsWith("bundle-assets://")) {
                    jAvailable += new File(fr5.b(strB)).length();
                } else {
                    try {
                        length = reactApplicationContext.getAssets().open(strB.replace("bundle-assets://", "")).available();
                        jAvailable += (long) length;
                    } catch (IOException e3) {
                        fr5.a(e3.getLocalizedMessage());
                    }
                }
            } else if (str2.startsWith("ReactNativeBlobUtil-content://")) {
                String strSubstring = str2.substring(30);
                try {
                    try {
                        map = reactApplicationContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
                        try {
                            jAvailable += (long) map.available();
                            r13 = map;
                        } catch (Exception e4) {
                            e2 = e4;
                            fr5.a("Failed to estimate form data length from content URI:" + strSubstring + ", " + e2.getLocalizedMessage());
                            r13 = map;
                            if (map != 0) {
                            }
                            i++;
                            fileCreateTempFile = file;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (map != 0) {
                            map.close();
                        }
                        throw th2;
                    }
                } catch (Exception e5) {
                    e2 = e5;
                    map = 0;
                } catch (Throwable th4) {
                    th2 = th4;
                    map = 0;
                    if (map != 0) {
                        map.close();
                    }
                    throw th2;
                }
                r13.close();
            } else {
                length = Base64.decode(str2, 0).length;
                jAvailable += (long) length;
            }
            i++;
            fileCreateTempFile = file;
        }
        File file2 = fileCreateTempFile;
        this.a = jAvailable;
        ReactApplicationContext reactApplicationContext2 = yq5.b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kq5 kq5Var2 = (kq5) it.next();
            String str3 = kq5Var2.d;
            String str4 = kq5Var2.c;
            String str5 = kq5Var2.b;
            String str6 = kq5Var2.a;
            if (str6 != null && str3 != null) {
                String strJ = dr0.j("--", str, "\r\n");
                ReactApplicationContext reactApplicationContext3 = reactApplicationContext2;
                Iterator it2 = it;
                ?? OpenInputStream = "Content-Type: ";
                String str7 = str;
                if (str5 != null) {
                    fileOutputStream.write(((strJ + "Content-Disposition: form-data; name=\"" + str6 + "\"; filename=\"" + str5 + "\"\r\n") + "Content-Type: " + str4 + "\r\n\r\n").getBytes());
                    if (str3.startsWith("ReactNativeBlobUtil-file://")) {
                        String strB2 = fr5.b(str3.substring(27));
                        if (strB2 == null || !strB2.startsWith("bundle-assets://")) {
                            File file3 = new File(fr5.b(strB2));
                            if (file3.exists()) {
                                d(new FileInputStream(file3), fileOutputStream);
                            } else {
                                fr5.a("Failed to create form data from path :" + strB2 + ", file not exists.");
                            }
                        } else {
                            try {
                                d(reactApplicationContext3.getAssets().open(strB2.replace("bundle-assets://", "")), fileOutputStream);
                            } catch (IOException e6) {
                                StringBuilder sbN = bv0.n("Failed to create form data asset :", strB2, ", ");
                                sbN.append(e6.getLocalizedMessage());
                                fr5.a(sbN.toString());
                            }
                        }
                    } else if (str3.startsWith("ReactNativeBlobUtil-content://")) {
                        String strSubstring2 = str3.substring(30);
                        try {
                            try {
                                OpenInputStream = reactApplicationContext3.getContentResolver().openInputStream(Uri.parse(strSubstring2));
                                try {
                                    d(OpenInputStream, fileOutputStream);
                                    r3 = OpenInputStream;
                                } catch (Exception e7) {
                                    e = e7;
                                    fr5.a("Failed to create form data from content URI:" + strSubstring2 + ", " + e.getLocalizedMessage());
                                    r3 = OpenInputStream;
                                    if (OpenInputStream != 0) {
                                    }
                                    fileOutputStream.write("\r\n".getBytes());
                                    reactApplicationContext2 = reactApplicationContext3;
                                    it = it2;
                                    str = str7;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r12 = OpenInputStream;
                                if (r12 != 0) {
                                    r12.close();
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            OpenInputStream = 0;
                        } catch (Throwable th6) {
                            th = th6;
                            r12 = 0;
                            if (r12 != 0) {
                                r12.close();
                            }
                            throw th;
                        }
                        r3.close();
                    } else {
                        fileOutputStream.write(Base64.decode(str3, 0));
                    }
                } else {
                    fileOutputStream.write(((strJ + "Content-Disposition: form-data; name=\"" + str6 + "\"\r\n") + "Content-Type: " + str4 + "\r\n\r\n").getBytes());
                    fileOutputStream.write(kq5Var2.d.getBytes());
                }
                fileOutputStream.write("\r\n".getBytes());
                reactApplicationContext2 = reactApplicationContext3;
                it = it2;
                str = str7;
            }
        }
        fileOutputStream.write(("--" + str + "--\r\n").getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
        return file2;
    }

    public final InputStream b() {
        try {
            if (this.b != null) {
                return new FileInputStream(this.g);
            }
            int iY = bv0.y(this.e);
            if (iY == 1) {
                return c();
            }
            if (iY == 2) {
                return new ByteArrayInputStream(this.d.getBytes());
            }
            if (iY != 4) {
                return null;
            }
            fr5.a("ReactNativeBlobUtil could not create input stream for request type others");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            fr5.a("ReactNativeBlobUtil failed to create input stream for request:" + e.getLocalizedMessage());
            return null;
        }
    }

    public final InputStream c() throws Exception {
        boolean zStartsWith = this.d.startsWith("ReactNativeBlobUtil-file://");
        String str = this.d;
        if (!zStartsWith) {
            boolean zStartsWith2 = str.startsWith("ReactNativeBlobUtil-content://");
            String str2 = this.d;
            if (zStartsWith2) {
                String strSubstring = str2.substring(30);
                try {
                    return yq5.b.getContentResolver().openInputStream(Uri.parse(strSubstring));
                } catch (Exception e) {
                    throw new Exception("error when getting request stream for content URI: ".concat(strSubstring), e);
                }
            }
            try {
                return new ByteArrayInputStream(Base64.decode(str2, 0));
            } catch (Exception e2) {
                throw new Exception("error when getting request stream: " + e2.getLocalizedMessage());
            }
        }
        String strB = fr5.b(str.substring(27));
        if (strB != null && strB.startsWith("bundle-assets://")) {
            try {
                return yq5.b.getAssets().open(strB.replace("bundle-assets://", ""));
            } catch (Exception e3) {
                throw new Exception("error when getting request stream from asset : " + e3.getLocalizedMessage());
            }
        }
        File file = new File(fr5.b(strB));
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            return new FileInputStream(file);
        } catch (Exception e4) {
            throw new Exception("error when getting request stream: " + e4.getLocalizedMessage());
        }
    }

    public final long contentLength() {
        if (this.h.booleanValue()) {
            return -1L;
        }
        return this.a;
    }

    public final t94 contentType() {
        return this.f;
    }

    public final void e(InputStream inputStream, p60 p60Var) throws IOException {
        byte[] bArr = new byte[10240];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr, 0, 10240);
            if (i <= 0) {
                inputStream.close();
                return;
            }
            p60Var.write(bArr, 0, i);
            j += (long) i;
            HashMap map = dr5.X;
            String str = this.c;
            zq5 zq5Var = !map.containsKey(str) ? null : (zq5) map.get(str);
            if (zq5Var != null) {
                long j2 = this.a;
                if (j2 != 0 && zq5Var.a(j / j2)) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("taskId", str);
                    writableMapCreateMap.putString("written", String.valueOf(j));
                    writableMapCreateMap.putString("total", String.valueOf(this.a));
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) yq5.b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress-upload", writableMapCreateMap);
                }
            }
        }
    }

    public final void f(String str) {
        this.d = str;
        if (str == null) {
            this.d = "";
            this.e = 3;
        }
        try {
            int iY = bv0.y(this.e);
            if (iY == 1) {
                this.a = c().available();
            } else {
                if (iY != 2) {
                    return;
                }
                this.a = this.d.getBytes().length;
            }
        } catch (Exception e) {
            e.printStackTrace();
            fr5.a("ReactNativeBlobUtil failed to create single content request body :" + e.getLocalizedMessage() + "\r\n");
        }
    }

    public final void writeTo(p60 p60Var) {
        try {
            e(b(), p60Var);
        } catch (Exception e) {
            fr5.a(e.getLocalizedMessage());
            e.printStackTrace();
        }
    }
}
