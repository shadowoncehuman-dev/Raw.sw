package defpackage;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.RouteInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.webkit.CookieManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.razorpay.rn.RazorpayModuleImpl;
import java.io.File;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dr5 extends BroadcastReceiver implements Runnable {
    public static final HashMap U = new HashMap();
    public static final HashMap V = new HashMap();
    public static final HashMap W = new HashMap();
    public static final HashMap X = new HashMap();
    public static final pm4 Y = new pm4(7);
    public final String A;
    public final String B;
    public String C;
    public String D;
    public final ReadableArray E;
    public final ReadableMap F;
    public final Callback G;
    public long H;
    public lq5 I;
    public int J;
    public final int K;
    public WritableMap M;
    public final yv4 P;
    public boolean Q;
    public ScheduledFuture S;
    public final mq5 x;
    public final String y;
    public final String z;
    public int L = 1;
    public boolean N = false;
    public final ArrayList O = new ArrayList();
    public final ScheduledExecutorService R = Executors.newScheduledThreadPool(1);
    public final Handler T = new Handler(new br5(this));

    public dr5(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, ReadableArray readableArray, yv4 yv4Var, Callback callback) {
        Locale locale = Locale.ROOT;
        this.z = str2.toUpperCase(locale);
        mq5 mq5Var = new mq5();
        Boolean bool = Boolean.FALSE;
        mq5Var.g = bool;
        Boolean bool2 = Boolean.TRUE;
        mq5Var.k = bool2;
        mq5Var.l = 60000L;
        mq5Var.m = bool;
        mq5Var.n = bool2;
        mq5Var.o = null;
        if (readableMap != null) {
            mq5Var.a = Boolean.valueOf(readableMap.hasKey("fileCache") && readableMap.getBoolean("fileCache"));
            mq5Var.b = Boolean.valueOf(readableMap.hasKey("transformFile") ? readableMap.getBoolean("transformFile") : false);
            String string = readableMap.hasKey("path") ? readableMap.getString("path") : null;
            mq5Var.c = string;
            mq5Var.d = readableMap.hasKey("appendExt") ? readableMap.getString("appendExt") : "";
            mq5Var.f = Boolean.valueOf(readableMap.hasKey("trusty") && readableMap.getBoolean("trusty"));
            mq5Var.g = Boolean.valueOf(readableMap.hasKey("wifiOnly") && readableMap.getBoolean("wifiOnly"));
            mq5Var.h = readableMap.hasKey("targetHostIp") ? readableMap.getString("targetHostIp") : "";
            if (readableMap.hasKey("addAndroidDownloads")) {
                mq5Var.e = readableMap.getMap("addAndroidDownloads");
            }
            if (readableMap.hasKey("binaryContentTypes")) {
                mq5Var.o = readableMap.getArray("binaryContentTypes");
            }
            if (string != null && string.toLowerCase(locale).contains("?append=true")) {
                mq5Var.k = bool;
            }
            if (readableMap.hasKey("overwrite")) {
                mq5Var.k = Boolean.valueOf(readableMap.getBoolean("overwrite"));
            }
            if (readableMap.hasKey("followRedirect")) {
                mq5Var.n = Boolean.valueOf(readableMap.getBoolean("followRedirect"));
            }
            mq5Var.i = readableMap.hasKey("key") ? readableMap.getString("key") : null;
            if (readableMap.hasKey("contentType")) {
                readableMap.getString("contentType");
            }
            mq5Var.m = Boolean.valueOf(readableMap.hasKey("increment") && readableMap.getBoolean("increment"));
            mq5Var.j = Boolean.valueOf(readableMap.hasKey("auto") && readableMap.getBoolean("auto"));
            if (readableMap.hasKey("timeout")) {
                mq5Var.l = readableMap.getInt("timeout");
            }
        }
        this.x = mq5Var;
        this.y = str;
        this.A = str3;
        this.F = readableMap2;
        this.G = callback;
        this.B = str4;
        this.E = readableArray;
        this.P = yv4Var;
        this.Q = false;
        if ((mq5Var.a.booleanValue() || mq5Var.c != null) && (!mq5Var.b.booleanValue() || (!mq5Var.a.booleanValue() && mq5Var.c == null))) {
            this.K = 2;
        } else {
            this.K = 1;
        }
        if (str4 != null) {
            this.J = 2;
        } else if (readableArray != null) {
            this.J = 1;
        } else {
            this.J = 4;
        }
    }

    public static void a(String str) {
        HashMap map = U;
        ya0 ya0Var = (ya0) map.get(str);
        if (ya0Var != null) {
            ((qv5) ya0Var).cancel();
            map.remove(str);
        }
        HashMap map2 = V;
        if (map2.containsKey(str)) {
            ((DownloadManager) yq5.b.getApplicationContext().getSystemService("download")).remove(((Long) map2.get(str)).longValue());
        }
    }

    public static String b(fr2 fr2Var, String str) {
        String strA = fr2Var.a(str);
        if (strA != null) {
            return strA;
        }
        Locale locale = Locale.ROOT;
        return fr2Var.a(str.toLowerCase(locale)) == null ? "" : fr2Var.a(str.toLowerCase(locale));
    }

    public static String c(String str, HashMap map) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = (String) map.get(str.toLowerCase(Locale.ROOT));
        return str3 == null ? "" : str3;
    }

    public final WritableMap d(m46 m46Var, boolean z) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i = m46Var.A;
        fr2 fr2Var = m46Var.C;
        writableMapCreateMap.putInt("status", i);
        writableMapCreateMap.putString("state", "2");
        writableMapCreateMap.putString("taskId", this.y);
        writableMapCreateMap.putBoolean("timeout", this.N);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        for (int i2 = 0; i2 < fr2Var.size(); i2++) {
            writableMapCreateMap2.putString(fr2Var.b(i2), fr2Var.f(i2));
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = this.O.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString((String) it.next());
        }
        writableMapCreateMap.putArray("redirects", writableArrayCreateArray);
        writableMapCreateMap.putMap("headers", writableMapCreateMap2);
        if (z) {
            writableMapCreateMap.putString("respType", "blob");
            return writableMapCreateMap;
        }
        if (b(fr2Var, "content-type").equalsIgnoreCase("text/")) {
            writableMapCreateMap.putString("respType", "text");
            return writableMapCreateMap;
        }
        if (b(fr2Var, "content-type").contains("application/json")) {
            writableMapCreateMap.putString("respType", "json");
            return writableMapCreateMap;
        }
        writableMapCreateMap.putString("respType", "");
        return writableMapCreateMap;
    }

    public final void e(Object... objArr) {
        if (this.Q) {
            return;
        }
        this.G.invoke(objArr);
        this.Q = true;
    }

    public final void f() {
        HashMap map = U;
        String str = this.y;
        if (map.containsKey(str)) {
            map.remove(str);
        }
        HashMap map2 = V;
        if (map2.containsKey(str)) {
            map2.remove(str);
        }
        HashMap map3 = X;
        if (map3.containsKey(str)) {
            map3.remove(str);
        }
        HashMap map4 = W;
        if (map4.containsKey(str)) {
            map4.remove(str);
        }
        lq5 lq5Var = this.I;
        if (lq5Var != null) {
            lq5Var.getClass();
            try {
                File file = lq5Var.g;
                if (file == null || !file.exists()) {
                    return;
                }
                lq5Var.g.delete();
            } catch (Exception e) {
                fr5.a(e.getLocalizedMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00be */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String string;
        Cursor cursorQuery;
        if ("android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            Context applicationContext = yq5.b.getApplicationContext();
            if (intent.getExtras().getLong("extra_download_id") == this.H) {
                f();
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(this.H);
                DownloadManager downloadManager = (DownloadManager) applicationContext.getSystemService("download");
                downloadManager.query(query);
                Cursor cursorQuery2 = downloadManager.query(query);
                String str = this.A;
                if (cursorQuery2 == null) {
                    e(dr0.j("Download manager failed to download from  ", str, ". Query was unsuccessful "), null, null);
                    return;
                }
                try {
                    if (cursorQuery2.moveToFirst()) {
                        int i = cursorQuery2.getInt(cursorQuery2.getColumnIndex("status"));
                        if (i == 16) {
                            e("Download manager failed to download from  " + str + ". Status Code = " + i, null, null);
                            cursorQuery2.close();
                            return;
                        }
                        String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndex("local_uri"));
                        if (string2 == null || (cursorQuery = applicationContext.getContentResolver().query(Uri.parse(string2), new String[]{"_data"}, null, null, null)) == null) {
                            string = null;
                        } else {
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(0);
                            cursorQuery.close();
                        }
                    } else {
                        string = null;
                    }
                    cursorQuery2.close();
                    mq5 mq5Var = this.x;
                    if (mq5Var.e.hasKey("path") || mq5Var.e.hasKey("storeLocal")) {
                        try {
                            String str2 = this.D;
                            if (!new File(str2).exists()) {
                                throw new Exception("Download manager download failed, the file does not downloaded to destination.");
                            }
                            e(null, "path", str2);
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            e(e.getLocalizedMessage(), null);
                            return;
                        }
                    }
                    if (Build.VERSION.SDK_INT < 29 || !mq5Var.e.hasKey("storeInDownloads") || !mq5Var.e.getBoolean("storeInDownloads")) {
                        if (string == null) {
                            e("Download manager could not resolve downloaded file path.", "path", null);
                            return;
                        } else {
                            e(null, "path", string);
                            return;
                        }
                    }
                    Uri uriForDownloadedFile = downloadManager.getUriForDownloadedFile(this.H);
                    if (uriForDownloadedFile == null) {
                        e("Download manager could not resolve downloaded file uri.", "path", null);
                    } else {
                        e(null, "path", uriForDownloadedFile.toString());
                    }
                } catch (Throwable th) {
                    cursorQuery2.close();
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0282 */
    /* JADX WARN: Code duplicated, block: B:110:0x0296 */
    /* JADX WARN: Code duplicated, block: B:115:0x02a8 */
    /* JADX WARN: Code duplicated, block: B:116:0x02ab */
    /* JADX WARN: Code duplicated, block: B:118:0x02b3 */
    /* JADX WARN: Code duplicated, block: B:122:0x02c7 */
    /* JADX WARN: Code duplicated, block: B:129:0x02da */
    /* JADX WARN: Code duplicated, block: B:132:0x02e3 */
    /* JADX WARN: Code duplicated, block: B:135:0x02ea */
    /* JADX WARN: Code duplicated, block: B:138:0x0301 */
    /* JADX WARN: Code duplicated, block: B:144:0x031a */
    /* JADX WARN: Code duplicated, block: B:147:0x0327 */
    /* JADX WARN: Code duplicated, block: B:148:0x0329 */
    /* JADX WARN: Code duplicated, block: B:149:0x032b */
    /* JADX WARN: Code duplicated, block: B:151:0x0331 */
    /* JADX WARN: Code duplicated, block: B:152:0x0334 */
    /* JADX WARN: Code duplicated, block: B:159:0x034d */
    /* JADX WARN: Code duplicated, block: B:160:0x034f */
    /* JADX WARN: Code duplicated, block: B:165:0x035f */
    /* JADX WARN: Code duplicated, block: B:175:0x0381 */
    /* JADX WARN: Code duplicated, block: B:178:0x0390 */
    /* JADX WARN: Code duplicated, block: B:180:0x0394 */
    /* JADX WARN: Code duplicated, block: B:182:0x039e */
    /* JADX WARN: Code duplicated, block: B:186:0x03ad */
    /* JADX WARN: Code duplicated, block: B:189:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:197:0x03e3 */
    /* JADX WARN: Code duplicated, block: B:200:0x03ed */
    /* JADX WARN: Code duplicated, block: B:202:0x03fd */
    /* JADX WARN: Code duplicated, block: B:204:0x0405 */
    /* JADX WARN: Code duplicated, block: B:205:0x0408 */
    /* JADX WARN: Code duplicated, block: B:207:0x0410 */
    /* JADX WARN: Code duplicated, block: B:208:0x0414 */
    /* JADX WARN: Code duplicated, block: B:219:0x044c */
    /* JADX WARN: Code duplicated, block: B:221:0x045a */
    /* JADX WARN: Code duplicated, block: B:222:0x0460 */
    /* JADX WARN: Code duplicated, block: B:224:0x0464 */
    /* JADX WARN: Code duplicated, block: B:226:0x046a */
    /* JADX WARN: Code duplicated, block: B:228:0x0470 */
    /* JADX WARN: Code duplicated, block: B:231:0x047a */
    /* JADX WARN: Code duplicated, block: B:233:0x0482 */
    /* JADX WARN: Code duplicated, block: B:235:0x048a */
    /* JADX WARN: Code duplicated, block: B:252:0x04dd */
    /* JADX WARN: Code duplicated, block: B:254:0x04e0 */
    /* JADX WARN: Code duplicated, block: B:256:0x04e3 */
    /* JADX WARN: Code duplicated, block: B:258:0x04e6 */
    /* JADX WARN: Code duplicated, block: B:259:0x04e8 */
    /* JADX WARN: Code duplicated, block: B:265:0x04fa */
    /* JADX WARN: Code duplicated, block: B:268:0x050e */
    /* JADX WARN: Code duplicated, block: B:273:0x0536 */
    /* JADX WARN: Code duplicated, block: B:278:0x055d */
    /* JADX WARN: Code duplicated, block: B:291:0x05eb */
    /* JADX WARN: Code duplicated, block: B:293:0x05f1 */
    /* JADX WARN: Code duplicated, block: B:296:0x05f8 */
    /* JADX WARN: Code duplicated, block: B:297:0x05fc */
    /* JADX WARN: Code duplicated, block: B:299:0x0600 */
    /* JADX WARN: Code duplicated, block: B:311:0x0637 */
    /* JADX WARN: Code duplicated, block: B:315:0x02e5 */
    /* JADX WARN: Code duplicated, block: B:333:0x0377 */
    /* JADX WARN: Code duplicated, block: B:334:0x03ac */
    /* JADX WARN: Code duplicated, block: B:337:0x03af */
    /* JADX WARN: Code duplicated, block: B:338:0x0374 */
    /* JADX WARN: Code duplicated, block: B:339:0x036c */
    /* JADX WARN: Code duplicated, block: B:340:0x036b */
    /* JADX WARN: Code duplicated, block: B:348:0x0424 */
    /* JADX WARN: Instruction removed from duplicated block: B:278:0x055d, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String string;
        File file;
        String str;
        boolean zBooleanValue;
        yv4 yv4Var;
        xv4 xv4VarA;
        String str2;
        boolean z;
        nc1 nc1Var;
        HashMap map;
        int i;
        boolean zEqualsIgnoreCase;
        ReadableArray readableArray;
        String str3;
        xv4 xv4Var;
        String lowerCase;
        ReadableArray readableArray2;
        boolean zEqualsIgnoreCase2;
        int iY;
        lq5 lq5Var;
        String str4;
        t94 t94VarM;
        xv4 xv4Var2;
        TimeUnit timeUnit;
        long j;
        String strC;
        t94 t94VarM2;
        String strC2;
        t94 t94VarM3;
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator;
        String strNextKey;
        String string2;
        InetAddress byName;
        ConnectivityManager connectivityManager;
        Network[] allNetworks;
        int length;
        boolean z2;
        int i2;
        boolean z3;
        Network network;
        NetworkCapabilities networkCapabilities;
        boolean zHasTransport;
        Network network2;
        Proxy proxy;
        LinkProperties linkProperties;
        List<RouteInfo> routes;
        Iterator<RouteInfo> it;
        RouteInfo next;
        boolean z4;
        Inet4Address inet4AddressO;
        Proxy proxy2;
        String str5 = this.z;
        Context applicationContext = yq5.b.getApplicationContext();
        mq5 mq5Var = this.x;
        ReadableMap readableMap = mq5Var.e;
        Boolean bool = mq5Var.n;
        long j2 = mq5Var.l;
        String str6 = mq5Var.d;
        ReadableMap readableMap2 = mq5Var.e;
        String str7 = this.A;
        ReadableMap readableMap3 = this.F;
        String str8 = this.y;
        if (readableMap != null && readableMap.hasKey("useDownloadManager") && readableMap2.getBoolean("useDownloadManager")) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str7));
            if (readableMap2.hasKey("notification") && readableMap2.getBoolean("notification")) {
                request.setNotificationVisibility(1);
            } else {
                request.setNotificationVisibility(2);
            }
            if (readableMap2.hasKey("title")) {
                request.setTitle(readableMap2.getString("title"));
            }
            if (readableMap2.hasKey(RazorpayModuleImpl.MAP_KEY_ERROR_DESC)) {
                request.setDescription(readableMap2.getString(RazorpayModuleImpl.MAP_KEY_ERROR_DESC));
            }
            if (readableMap2.hasKey("path")) {
                String string3 = readableMap2.getString("path");
                File file2 = new File(string3);
                File parentFile = file2.getParentFile();
                if (!file2.exists() && parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                    e(dr0.j("Failed to create parent directory of '", string3, "'"), null, null);
                    return;
                }
                request.setDestinationUri(Uri.parse("file://" + string3));
                this.D = string3;
            }
            if (readableMap2.hasKey("storeLocal") && readableMap2.getBoolean("storeLocal")) {
                StringBuilder sbM = bv0.m((String) rq5.d(yq5.b).get("DownloadDir"));
                sbM.append(UUID.randomUUID().toString());
                String string4 = sbM.toString();
                File file3 = new File(string4);
                File parentFile2 = file3.getParentFile();
                if (!file3.exists() && parentFile2 != null && !parentFile2.exists() && !parentFile2.mkdirs() && !parentFile2.exists()) {
                    e(dr0.j("Failed to create parent directory of '", string4, "'"), null, null);
                    return;
                } else {
                    request.setDestinationUri(Uri.parse("file://".concat(string4)));
                    this.D = string4;
                }
            }
            if (readableMap2.hasKey("mime")) {
                request.setMimeType(readableMap2.getString("mime"));
            }
            if (readableMap2.hasKey("mediaScannable") && readableMap2.getBoolean("mediaScannable")) {
                request.allowScanningByMediaScanner();
            }
            if (Build.VERSION.SDK_INT >= 29 && readableMap2.hasKey("storeInDownloads") && readableMap2.getBoolean("storeInDownloads")) {
                String string5 = readableMap2.getString("title");
                if (string5 == null || string5.isEmpty()) {
                    string5 = UUID.randomUUID().toString();
                }
                if (str6 != null && !str6.isEmpty()) {
                    string5 = bv0.i(string5, ".", str6);
                }
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, string5);
            }
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = readableMap3.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                request.addRequestHeader(strNextKey2, readableMap3.getString(strNextKey2));
            }
            try {
                URL url = new URL(str7);
                request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
            long jEnqueue = ((DownloadManager) applicationContext.getSystemService("download")).enqueue(request);
            this.H = jEnqueue;
            V.put(str8, Long.valueOf(jEnqueue));
            if (Build.VERSION.SDK_INT >= 34) {
                lo4.s(applicationContext, this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            } else {
                applicationContext.registerReceiver(this, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
            }
            this.S = this.R.scheduleAtFixedRate(new c7(24, this), 0L, 100L, TimeUnit.MILLISECONDS);
            return;
        }
        String strI = (str6 == null || str6.isEmpty()) ? "" : dr0.i(".", str6);
        String str9 = mq5Var.i;
        try {
            if (str9 != null) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str9.getBytes());
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    for (int length2 = bArrDigest.length; i3 < length2; length2 = length2) {
                        byte[] bArr = bArrDigest;
                        sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(bArr[i3] & 255)));
                        i3++;
                        bArrDigest = bArr;
                    }
                    string = sb.toString();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    string = null;
                    if (string == null) {
                        string = str8;
                    }
                    file = new File(rq5.e(string).concat(strI));
                    if (file.exists()) {
                        e(null, "path", file.getAbsolutePath());
                        return;
                    }
                    str = mq5Var.c;
                    if (str != null) {
                        this.C = str;
                    } else if (mq5Var.a.booleanValue()) {
                        this.C = rq5.e(string).concat(strI);
                    }
                    try {
                        zBooleanValue = mq5Var.f.booleanValue();
                        yv4Var = this.P;
                        if (!zBooleanValue) {
                            try {
                                throw new IllegalStateException("Use of own trust manager but none defined");
                            } catch (Exception e3) {
                                throw new RuntimeException(e3);
                            }
                        }
                        xv4VarA = yv4Var.a();
                        str2 = mq5Var.h;
                        if (str2 != null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (mq5Var.g.booleanValue()) {
                            if (z) {
                                try {
                                    byName = InetAddress.getByName(str2);
                                } catch (UnknownHostException unused) {
                                    byName = null;
                                }
                            } else {
                                byName = null;
                            }
                            connectivityManager = (ConnectivityManager) yq5.b.getSystemService("connectivity");
                            allNetworks = connectivityManager.getAllNetworks();
                            length = allNetworks.length;
                            z2 = z;
                            i2 = 0;
                            z3 = false;
                            while (i2 < length) {
                                int i4 = i2;
                                network = allNetworks[i4];
                                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                                Network[] networkArr = allNetworks;
                                networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                                if (networkCapabilities == null) {
                                    zHasTransport = false;
                                } else {
                                    zHasTransport = false;
                                }
                                if (zHasTransport) {
                                    if (z2) {
                                        linkProperties = connectivityManager.getLinkProperties(network);
                                        if (linkProperties != null) {
                                            network2 = network;
                                        } else {
                                            network2 = network;
                                            if (Build.VERSION.SDK_INT >= 30) {
                                                if (byName != null) {
                                                    it = routes.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            next = it.next();
                                                            if (next.isDefaultRoute()) {
                                                                z4 = true;
                                                                if (z4) {
                                                                    proxy2 = Proxy.NO_PROXY;
                                                                    if (!t73.d(proxy2, xv4VarA.m)) {
                                                                        xv4VarA.C = null;
                                                                    }
                                                                    xv4VarA.m = proxy2;
                                                                    xv4VarA.c(network2.getSocketFactory());
                                                                }
                                                                z3 = true;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (byName != null) {
                                                it = routes.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        next = it.next();
                                                        if (next.isDefaultRoute()) {
                                                            z4 = true;
                                                            if (z4) {
                                                                proxy2 = Proxy.NO_PROXY;
                                                                if (!t73.d(proxy2, xv4VarA.m)) {
                                                                    xv4VarA.C = null;
                                                                }
                                                                xv4VarA.m = proxy2;
                                                                xv4VarA.c(network2.getSocketFactory());
                                                            }
                                                            z3 = true;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z4 = false;
                                        if (z4) {
                                            proxy2 = Proxy.NO_PROXY;
                                            if (!t73.d(proxy2, xv4VarA.m)) {
                                                xv4VarA.C = null;
                                            }
                                            xv4VarA.m = proxy2;
                                            xv4VarA.c(network2.getSocketFactory());
                                        }
                                        z3 = true;
                                        break;
                                    }
                                    network2 = network;
                                    if (z3) {
                                        continue;
                                    } else {
                                        proxy = Proxy.NO_PROXY;
                                        if (!t73.d(proxy, xv4VarA.m)) {
                                            xv4VarA.C = null;
                                        }
                                        xv4VarA.m = proxy;
                                        xv4VarA.c(network2.getSocketFactory());
                                        if (!z2) {
                                            z3 = true;
                                            break;
                                        }
                                        z3 = true;
                                    }
                                }
                                i2 = i4 + 1;
                                length = length;
                                allNetworks = networkArr;
                            }
                            if (!z3) {
                                e("No available WiFi connections.", null, null);
                                f();
                                return;
                            }
                        }
                        nc1Var = new nc1(5);
                        try {
                            nc1Var.s(new URL(str7));
                        } catch (MalformedURLException e4) {
                            e4.printStackTrace();
                        }
                        map = new HashMap();
                        i = 3;
                        if (readableMap3 != null) {
                            readableMapKeySetIteratorKeySetIterator = readableMap3.keySetIterator();
                            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                                strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                                string2 = readableMap3.getString(strNextKey);
                                if (strNextKey.equalsIgnoreCase("RNFB-Response")) {
                                    Locale locale = Locale.ROOT;
                                    nc1Var.l(strNextKey.toLowerCase(locale), string2);
                                    map.put(strNextKey.toLowerCase(locale), string2);
                                } else if (string2.equalsIgnoreCase("base64")) {
                                    this.L = i;
                                } else if (string2.equalsIgnoreCase("utf8")) {
                                    this.L = 2;
                                }
                                i = 3;
                            }
                        }
                        zEqualsIgnoreCase = str5.equalsIgnoreCase("post");
                        readableArray = this.E;
                        str3 = this.B;
                        if (zEqualsIgnoreCase) {
                            String strC3 = c("Content-Type", map);
                            xv4Var = xv4VarA;
                            Locale locale2 = Locale.ROOT;
                            lowerCase = strC3.toLowerCase(locale2);
                            if (readableArray != null) {
                                readableArray2 = readableArray;
                                this.J = 1;
                            } else {
                                readableArray2 = readableArray;
                                if (lowerCase != null) {
                                    if (!lowerCase.equalsIgnoreCase("")) {
                                        nc1Var.l("Content-Type", "application/octet-stream");
                                    }
                                    this.J = 2;
                                } else {
                                    if (!lowerCase.equalsIgnoreCase("")) {
                                        nc1Var.l("Content-Type", "application/octet-stream");
                                    }
                                    this.J = 2;
                                }
                            }
                            if (str3 != null) {
                                if (str3.startsWith("ReactNativeBlobUtil-file://")) {
                                    this.J = 2;
                                } else {
                                    this.J = 2;
                                }
                            }
                        } else {
                            String strC4 = c("Content-Type", map);
                            xv4Var = xv4VarA;
                            Locale locale3 = Locale.ROOT;
                            lowerCase = strC4.toLowerCase(locale3);
                            if (readableArray != null) {
                                readableArray2 = readableArray;
                                this.J = 1;
                            } else {
                                readableArray2 = readableArray;
                                if (lowerCase != null) {
                                    if (!lowerCase.equalsIgnoreCase("")) {
                                        nc1Var.l("Content-Type", "application/octet-stream");
                                    }
                                    this.J = 2;
                                } else {
                                    if (!lowerCase.equalsIgnoreCase("")) {
                                        nc1Var.l("Content-Type", "application/octet-stream");
                                    }
                                    this.J = 2;
                                }
                            }
                            if (str3 != null) {
                                if (str3.startsWith("ReactNativeBlobUtil-file://")) {
                                    this.J = 2;
                                } else {
                                    this.J = 2;
                                }
                            }
                        }
                        zEqualsIgnoreCase2 = c("Transfer-Encoding", map).equalsIgnoreCase("chunked");
                        iY = bv0.y(this.J);
                        if (iY != 0) {
                            String str10 = "ReactNativeBlobUtil-" + str8;
                            lq5Var = new lq5(str8);
                            lq5Var.h = Boolean.valueOf(zEqualsIgnoreCase2);
                            lq5Var.e = this.J;
                            lq5Var.b = readableArray2;
                            try {
                                File fileA = lq5Var.a();
                                lq5Var.g = fileA;
                                lq5Var.a = fileA.length();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                                fr5.a("ReactNativeBlobUtil failed to create request multipart body :" + e5.getLocalizedMessage());
                            }
                            str4 = "multipart/form-data; boundary=" + str10;
                            Pattern pattern = t94.d;
                            try {
                                t94VarM = ej2.m(str4);
                            } catch (IllegalArgumentException unused2) {
                                t94VarM = null;
                            }
                            lq5Var.f = t94VarM;
                            this.I = lq5Var;
                            nc1Var.m(str5, lq5Var);
                        } else if (iY != 1) {
                            lq5 lq5Var2 = new lq5(str8);
                            lq5Var2.h = Boolean.valueOf(zEqualsIgnoreCase2);
                            lq5Var2.e = this.J;
                            lq5Var2.f(str3);
                            strC = c("content-type", map);
                            Pattern pattern2 = t94.d;
                            try {
                                t94VarM2 = ej2.m(strC);
                            } catch (IllegalArgumentException unused3) {
                                t94VarM2 = null;
                            }
                            lq5Var2.f = t94VarM2;
                            this.I = lq5Var2;
                            nc1Var.m(str5, lq5Var2);
                        } else if (iY != 2) {
                            lq5 lq5Var3 = new lq5(str8);
                            lq5Var3.h = Boolean.valueOf(zEqualsIgnoreCase2);
                            lq5Var3.e = this.J;
                            lq5Var3.f(str3);
                            strC2 = c("content-type", map);
                            Pattern pattern3 = t94.d;
                            try {
                                t94VarM3 = ej2.m(strC2);
                            } catch (IllegalArgumentException unused4) {
                                t94VarM3 = null;
                            }
                            lq5Var3.f = t94VarM3;
                            this.I = lq5Var3;
                            nc1Var.m(str5, lq5Var3);
                        } else if (iY == 3) {
                            if (str5.equalsIgnoreCase("post")) {
                                nc1Var.m(str5, k26.create(null, new byte[0]));
                            } else {
                                nc1Var.m(str5, k26.create(null, new byte[0]));
                            }
                        }
                        sa6 sa6VarC = nc1Var.c();
                        xv4Var2 = xv4Var;
                        xv4Var2.d.add(new ha0(4, this));
                        xv4Var2.c.add(new cr5(this, sa6VarC));
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (j2 >= 0) {
                            j = j2;
                            xv4Var2.a(j, timeUnit);
                        } else {
                            j = j2;
                        }
                        if (this.K == 2) {
                            xv4Var2.b(0L, timeUnit);
                        } else if (j >= 0) {
                            xv4Var2.b(j, timeUnit);
                        }
                        pm4 pm4Var = Y;
                        pm4Var.getClass();
                        xv4Var2.b = pm4Var;
                        xv4Var2.f = false;
                        xv4Var2.h = bool.booleanValue();
                        xv4Var2.i = bool.booleanValue();
                        xv4Var2.f = true;
                        qv5 qv5Var = new qv5(new yv4(xv4Var2), sa6VarC, false);
                        U.put(str8, qv5Var);
                        qv5Var.d(new j18(27, this));
                        return;
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        f();
                        e("ReactNativeBlobUtil request error: " + e6.getMessage() + e6.getCause());
                    }
                    e6.printStackTrace();
                    f();
                    e("ReactNativeBlobUtil request error: " + e6.getMessage() + e6.getCause());
                }
                if (string == null) {
                    string = str8;
                }
                file = new File(rq5.e(string).concat(strI));
                if (file.exists()) {
                    e(null, "path", file.getAbsolutePath());
                    return;
                }
            } else {
                string = str8;
            }
        } catch (Throwable unused5) {
            string = null;
        }
        str = mq5Var.c;
        if (str != null) {
            this.C = str;
        } else if (mq5Var.a.booleanValue()) {
            this.C = rq5.e(string).concat(strI);
        }
        try {
            zBooleanValue = mq5Var.f.booleanValue();
            yv4Var = this.P;
            if (!zBooleanValue) {
                try {
                    throw new IllegalStateException("Use of own trust manager but none defined");
                } catch (Exception e7) {
                    throw new RuntimeException(e7);
                }
            }
            xv4VarA = yv4Var.a();
            str2 = mq5Var.h;
            if (str2 != null || str2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (mq5Var.g.booleanValue()) {
                if (z) {
                    try {
                        byName = InetAddress.getByName(str2);
                    } catch (UnknownHostException unused6) {
                        byName = null;
                    }
                } else {
                    byName = null;
                }
                connectivityManager = (ConnectivityManager) yq5.b.getSystemService("connectivity");
                allNetworks = connectivityManager.getAllNetworks();
                length = allNetworks.length;
                z2 = z;
                i2 = 0;
                z3 = false;
                while (i2 < length) {
                    int i5 = i2;
                    network = allNetworks[i5];
                    NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(network);
                    Network[] networkArr2 = allNetworks;
                    networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities == null && networkInfo2 != null && networkInfo2.isConnected()) {
                        zHasTransport = networkCapabilities.hasTransport(1);
                    } else {
                        zHasTransport = false;
                    }
                    if (zHasTransport) {
                        if (z2) {
                            linkProperties = connectivityManager.getLinkProperties(network);
                            if (linkProperties != null) {
                                network2 = network;
                                if (Build.VERSION.SDK_INT >= 30 || (inet4AddressO = ar5.o(linkProperties)) == null || !inet4AddressO.getHostAddress().equals(str2)) {
                                    if (byName != null && (routes = linkProperties.getRoutes()) != null) {
                                        it = routes.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (next.isDefaultRoute() && next.matches(byName)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    proxy2 = Proxy.NO_PROXY;
                                    if (!t73.d(proxy2, xv4VarA.m)) {
                                        xv4VarA.C = null;
                                    }
                                    xv4VarA.m = proxy2;
                                    xv4VarA.c(network2.getSocketFactory());
                                }
                                z3 = true;
                                break;
                            }
                            network2 = network;
                            z4 = false;
                            if (z4) {
                                proxy2 = Proxy.NO_PROXY;
                                if (!t73.d(proxy2, xv4VarA.m)) {
                                    xv4VarA.C = null;
                                }
                                xv4VarA.m = proxy2;
                                xv4VarA.c(network2.getSocketFactory());
                            }
                            z3 = true;
                            break;
                        }
                        network2 = network;
                        if (z3) {
                            proxy = Proxy.NO_PROXY;
                            if (!t73.d(proxy, xv4VarA.m)) {
                                xv4VarA.C = null;
                            }
                            xv4VarA.m = proxy;
                            xv4VarA.c(network2.getSocketFactory());
                            if (!z2) {
                                z3 = true;
                                break;
                            }
                            z3 = true;
                        } else {
                            continue;
                        }
                    }
                    i2 = i5 + 1;
                    length = length;
                    allNetworks = networkArr2;
                }
                if (!z3) {
                    e("No available WiFi connections.", null, null);
                    f();
                    return;
                }
            }
            nc1Var = new nc1(5);
            try {
                nc1Var.s(new URL(str7));
            } catch (MalformedURLException e8) {
                e8.printStackTrace();
            }
            map = new HashMap();
            i = 3;
            if (readableMap3 != null) {
                readableMapKeySetIteratorKeySetIterator = readableMap3.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    string2 = readableMap3.getString(strNextKey);
                    if (strNextKey.equalsIgnoreCase("RNFB-Response")) {
                        Locale locale4 = Locale.ROOT;
                        nc1Var.l(strNextKey.toLowerCase(locale4), string2);
                        map.put(strNextKey.toLowerCase(locale4), string2);
                    } else if (string2.equalsIgnoreCase("base64")) {
                        this.L = i;
                    } else if (string2.equalsIgnoreCase("utf8")) {
                        this.L = 2;
                    }
                    i = 3;
                }
            }
            zEqualsIgnoreCase = str5.equalsIgnoreCase("post");
            readableArray = this.E;
            str3 = this.B;
            if (zEqualsIgnoreCase || str5.equalsIgnoreCase("put") || str5.equalsIgnoreCase("patch")) {
                String strC5 = c("Content-Type", map);
                xv4Var = xv4VarA;
                Locale locale5 = Locale.ROOT;
                lowerCase = strC5.toLowerCase(locale5);
                if (readableArray != null) {
                    readableArray2 = readableArray;
                    this.J = 1;
                } else {
                    readableArray2 = readableArray;
                    if (lowerCase != null || lowerCase.isEmpty()) {
                        if (!lowerCase.equalsIgnoreCase("")) {
                            nc1Var.l("Content-Type", "application/octet-stream");
                        }
                        this.J = 2;
                    }
                }
                if (str3 != null) {
                    if (str3.startsWith("ReactNativeBlobUtil-file://") || str3.startsWith("ReactNativeBlobUtil-content://")) {
                        this.J = 2;
                    } else if (lowerCase.toLowerCase(locale5).contains(";base64") || lowerCase.toLowerCase(locale5).startsWith("application/octet")) {
                        String strReplace = lowerCase.replace(";base64", "").replace(";BASE64", "");
                        if (map.containsKey("content-type")) {
                            map.put("content-type", strReplace);
                        }
                        if (map.containsKey("Content-Type")) {
                            map.put("Content-Type", strReplace);
                        }
                        this.J = 2;
                    } else {
                        this.J = 3;
                    }
                }
            } else {
                this.J = 4;
                xv4Var = xv4VarA;
                readableArray2 = readableArray;
            }
            zEqualsIgnoreCase2 = c("Transfer-Encoding", map).equalsIgnoreCase("chunked");
            iY = bv0.y(this.J);
            if (iY != 0) {
                String str11 = "ReactNativeBlobUtil-" + str8;
                lq5Var = new lq5(str8);
                lq5Var.h = Boolean.valueOf(zEqualsIgnoreCase2);
                lq5Var.e = this.J;
                lq5Var.b = readableArray2;
                try {
                    File fileA2 = lq5Var.a();
                    lq5Var.g = fileA2;
                    lq5Var.a = fileA2.length();
                } catch (Exception e9) {
                    e9.printStackTrace();
                    fr5.a("ReactNativeBlobUtil failed to create request multipart body :" + e9.getLocalizedMessage());
                }
                str4 = "multipart/form-data; boundary=" + str11;
                Pattern pattern4 = t94.d;
                try {
                    t94VarM = ej2.m(str4);
                } catch (IllegalArgumentException unused7) {
                    t94VarM = null;
                }
                lq5Var.f = t94VarM;
                this.I = lq5Var;
                nc1Var.m(str5, lq5Var);
            } else if (iY != 1) {
                lq5 lq5Var4 = new lq5(str8);
                lq5Var4.h = Boolean.valueOf(zEqualsIgnoreCase2);
                lq5Var4.e = this.J;
                lq5Var4.f(str3);
                strC = c("content-type", map);
                Pattern pattern5 = t94.d;
                try {
                    t94VarM2 = ej2.m(strC);
                } catch (IllegalArgumentException unused8) {
                    t94VarM2 = null;
                }
                lq5Var4.f = t94VarM2;
                this.I = lq5Var4;
                nc1Var.m(str5, lq5Var4);
            } else if (iY != 2) {
                lq5 lq5Var5 = new lq5(str8);
                lq5Var5.h = Boolean.valueOf(zEqualsIgnoreCase2);
                lq5Var5.e = this.J;
                lq5Var5.f(str3);
                strC2 = c("content-type", map);
                Pattern pattern6 = t94.d;
                try {
                    t94VarM3 = ej2.m(strC2);
                } catch (IllegalArgumentException unused9) {
                    t94VarM3 = null;
                }
                lq5Var5.f = t94VarM3;
                this.I = lq5Var5;
                nc1Var.m(str5, lq5Var5);
            } else if (iY == 3) {
                if (str5.equalsIgnoreCase("post") || str5.equalsIgnoreCase("put") || str5.equalsIgnoreCase("patch")) {
                    nc1Var.m(str5, k26.create(null, new byte[0]));
                } else {
                    nc1Var.m(str5, null);
                }
            }
            sa6 sa6VarC2 = nc1Var.c();
            xv4Var2 = xv4Var;
            xv4Var2.d.add(new ha0(4, this));
            xv4Var2.c.add(new cr5(this, sa6VarC2));
            timeUnit = TimeUnit.MILLISECONDS;
            if (j2 >= 0) {
                j = j2;
                xv4Var2.a(j, timeUnit);
            } else {
                j = j2;
            }
            if (this.K == 2) {
                xv4Var2.b(0L, timeUnit);
            } else if (j >= 0) {
                xv4Var2.b(j, timeUnit);
            }
            pm4 pm4Var2 = Y;
            pm4Var2.getClass();
            xv4Var2.b = pm4Var2;
            xv4Var2.f = false;
            xv4Var2.h = bool.booleanValue();
            xv4Var2.i = bool.booleanValue();
            xv4Var2.f = true;
            qv5 qv5Var2 = new qv5(new yv4(xv4Var2), sa6VarC2, false);
            U.put(str8, qv5Var2);
            qv5Var2.d(new j18(27, this));
            return;
        } catch (Exception e10) {
            e10.printStackTrace();
            f();
            e("ReactNativeBlobUtil request error: " + e10.getMessage() + e10.getCause());
        }
        e10.printStackTrace();
        f();
        e("ReactNativeBlobUtil request error: " + e10.getMessage() + e10.getCause());
    }
}
