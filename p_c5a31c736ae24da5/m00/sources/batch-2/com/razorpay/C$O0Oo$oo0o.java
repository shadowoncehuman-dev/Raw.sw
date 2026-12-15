package com.razorpay;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.razorpay.$O0Oo$oo0o, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class C$O0Oo$oo0o {
    private static C$O0Oo$oo0o instance;
    public String buildNumber;
    public String checkoutPublicUrl;
    private Context context;
    public String publicPageResponse;
    public boolean areAllFilesDownloaded = false;
    public boolean isCachingDisabled = false;
    private boolean shouldClearCache = false;
    public boolean isFetchedPublicPageUsed = false;
    public HashMap<String, String> files = new HashMap<>();
    private HashMap<String, String> fileLocations = new HashMap<>();
    Map<String, Object> props = new HashMap();

    private C$O0Oo$oo0o() {
    }

    private void clearCacheFilesWhenActivityIsAvailable() {
        this.isCachingDisabled = true;
        this.shouldClearCache = true;
        if (this.context != null) {
            deleteRecursive(new File(this.context.getFilesDir() + "/razorpay"));
            reset();
        }
    }

    private void deleteRecursive(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                deleteRecursive(file2);
            }
        }
        file.delete();
    }

    private boolean doesBuildNumberExist(String str) {
        if (this.context == null) {
            return false;
        }
        return new File(this.context.getFilesDir() + "/razorpay/" + str).exists();
    }

    public static C$O0Oo$oo0o getInstance() {
        if (instance == null) {
            instance = new C$O0Oo$oo0o();
        }
        return instance;
    }

    private boolean isErrorOrIsCachingDisabled(ResponseObject responseObject) {
        if (responseObject.getResponseCode() > 400) {
            if (responseObject.getResponseCode() == 404) {
                clearCacheFilesWhenActivityIsAvailable();
            }
            return true;
        }
        try {
            if (new JSONObject(responseObject.getResponseResult()).getBoolean("enabled")) {
                return false;
            }
            clearCacheFilesWhenActivityIsAvailable();
            return true;
        } catch (Exception unused) {
            clearCacheFilesWhenActivityIsAvailable();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPrefetch$1(Context context) {
        this.context = context;
        startPrefetch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPrefetch$2(ResponseObject responseObject) {
        trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_PUBLIC_PAGE_DOWNLOAD_COMPLETE, "timestamp", Long.valueOf(System.currentTimeMillis()));
        if (responseObject.getResponseCode() <= 400) {
            this.publicPageResponse = responseObject.getResponseResult();
        } else {
            trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_PUBLIC_PAGE_DOWNLOAD_FAILED, "timestamp", Long.valueOf(System.currentTimeMillis()));
            this.isCachingDisabled = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPrefetch$3(String str, int i, JSONArray jSONArray, ResponseObject responseObject) {
        if (responseObject.getResponseResult() == null) {
            trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_ASSET_FILES_DOWNLOAD_INTERRUPTED, "filename", str);
            return;
        }
        try {
            Logger.d(responseObject.getResponseResult());
            this.files.put(str.substring(str.lastIndexOf("/") + 1), responseObject.getResponseResult());
            Logger.d(str);
            if (i == jSONArray.length() - 1) {
                Logger.d("LOAD_TIME all files are downloaded " + System.currentTimeMillis());
                trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_ASSET_FILES_DOWNLOAD_END, "timestamp", Long.valueOf(System.currentTimeMillis()));
                this.areAllFilesDownloaded = true;
                Context context = this.context;
                if (context != null) {
                    saveFilesToCache(context);
                }
            }
        } catch (Exception unused) {
            trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_DECOMPRESS_FAILED, "filename", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPrefetch$4(ResponseObject responseObject) {
        trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_FILE_DOWNLOADED, "timestamp", Long.valueOf(System.currentTimeMillis()));
        if (isErrorOrIsCachingDisabled(responseObject)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(responseObject.getResponseResult());
            this.buildNumber = jSONObject.getString("build");
            final JSONArray jSONArray = jSONObject.getJSONArray("files");
            String strOptString = jSONObject.optString("traffic_env");
            this.checkoutPublicUrl = "https://api.razorpay.com/v1/checkout/public?platform=android&version=1.7.20&library=checkoutjs&build=" + this.buildNumber;
            if (!strOptString.isEmpty()) {
                this.checkoutPublicUrl += "&traffic_env=" + strOptString;
            }
            trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_PUBLIC_PAGE_DOWNLOAD_START, "timestamp", Long.valueOf(System.currentTimeMillis()));
            final int i = 0;
            Owl.get(this.checkoutPublicUrl, new a(this, i));
            if (doesBuildNumberExist(this.buildNumber)) {
                AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_BUILD_EXISTS);
                File file = new File(this.context.getFilesDir() + "/razorpay/" + this.buildNumber);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    Logger.d("build number exists");
                    String string = jSONArray.getString(i2);
                    String strSubstring = string.substring(string.lastIndexOf("/") + 1);
                    String fileIfBuildExists = getFileIfBuildExists(strSubstring);
                    if (fileIfBuildExists != null && !fileIfBuildExists.isEmpty()) {
                        this.files.put(strSubstring, fileIfBuildExists);
                        Logger.d(this.files.toString());
                    }
                    AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_BUILD_EXISTS_FILE_ERROR);
                    deleteRecursive(file);
                    Logger.d("File data is empty or null for file " + strSubstring);
                    startPrefetch();
                }
                if (this.files != null) {
                    trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_BUILD_LOCAL_ASSETS_LOADED, "timestamp", Long.valueOf(System.currentTimeMillis()));
                    return;
                }
            }
            trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_ASSET_FILES_DOWNLOAD_START, "timestamp", Long.valueOf(System.currentTimeMillis()));
            while (i < jSONArray.length()) {
                Logger.d("FileName: " + jSONArray.getString(i));
                final String string2 = jSONArray.getString(i);
                HashMap map = new HashMap();
                map.put("accept-encoding", "gzip");
                Owl.get(string2, map, new Callback() { // from class: com.razorpay.b
                    @Override // com.razorpay.Callback
                    public final void run(ResponseObject responseObject2) {
                        this.a.lambda$startPrefetch$3(string2, i, jSONArray, responseObject2);
                    }
                });
                i++;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPrefetchForPublicPage$0(ResponseObject responseObject) {
        if (responseObject.getResponseCode() > 400) {
            this.isCachingDisabled = true;
        } else {
            this.publicPageResponse = responseObject.getResponseResult();
        }
    }

    private void trackEvent(AnalyticsEvent analyticsEvent, String str, Object obj) {
        this.props.clear();
        this.props.put(str, obj);
        AnalyticsUtil.trackEvent(analyticsEvent, this.props);
    }

    public String getFileIfBuildExists(String str) {
        if (this.isCachingDisabled) {
            return "";
        }
        try {
            if (this.files.get(str) != null) {
                HashMap map = new HashMap();
                map.put("filename", str);
                map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_LOCAL_ASSET_FILE_LOADED, map);
                Logger.d("file " + str + " found in fileSet: loading from cache");
                return this.files.get(str);
            }
            File file = new File(this.context.getFilesDir() + "/razorpay/");
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles.length > 0) {
                    String str2 = fileArrListFiles[0].getPath() + "/" + str;
                    File file2 = new File(str2);
                    if (file2.exists()) {
                        Logger.d("checkFileName:".concat(str2));
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    String string = sb.toString();
                                    Logger.d("fileContents for " + str + ": \n" + string);
                                    return string;
                                }
                                sb.append(line);
                            }
                        } catch (IOException e) {
                            Logger.e("fileNotFoundException : " + e.getLocalizedMessage());
                            Logger.d("fileContents for " + str + ": \n");
                            AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_LOCAL_ASSET_FILE_LOADED, this.props);
                            return "";
                        }
                    } else {
                        AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_LOCAL_ASSET_FILE_LOAD_FAILED, this.props);
                    }
                }
            }
            return "";
        } catch (IllegalArgumentException | NullPointerException unused) {
        }
    }

    public void reset() {
        this.areAllFilesDownloaded = false;
        this.shouldClearCache = false;
        this.buildNumber = null;
        this.publicPageResponse = null;
        this.files = new HashMap<>();
        this.checkoutPublicUrl = null;
        this.publicPageResponse = null;
        this.isFetchedPublicPageUsed = false;
    }

    public void saveFilesToCache(Context context) {
        trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_ASSET_FILES_STORING_START, "timestamp", Long.valueOf(System.currentTimeMillis()));
        Logger.d("LOAD_TIME saveFilesToCache with context: " + System.currentTimeMillis());
        this.context = context;
        if (this.isCachingDisabled) {
            if (this.shouldClearCache) {
                deleteRecursive(new File(context.getFilesDir() + "/razorpay"));
                reset();
                return;
            }
            return;
        }
        String str = context.getFilesDir() + "/razorpay/";
        String str2 = context.getFilesDir() + "/razorpay/" + this.buildNumber;
        File file = new File(str2);
        if (!file.exists() && this.areAllFilesDownloaded) {
            File file2 = new File(str);
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length >= 3) {
                deleteRecursive(file2);
            }
            file.mkdirs();
            for (Map.Entry<String, String> entry : this.files.entrySet()) {
                if (entry.getValue() == null || entry.getValue().isEmpty()) {
                    deleteRecursive(file2);
                    return;
                }
                if (entry.getValue() == null) {
                    return;
                }
                HashMap<String, String> map = this.fileLocations;
                String key = entry.getKey();
                StringBuilder sbO = pa3.o(str2, "/");
                sbO.append(entry.getKey());
                map.put(key, sbO.toString());
                try {
                    File file3 = new File(str2 + "/" + entry.getKey());
                    file3.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    fileOutputStream.write(entry.getValue().getBytes());
                    fileOutputStream.close();
                } catch (Exception unused) {
                    HashMap map2 = new HashMap();
                    map2.put("filename", entry.getKey());
                    map2.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                    AnalyticsUtil.trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_ASSET_FILES_STORING_FAILED, map2);
                }
            }
            trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_ASSET_FILES_STORING_END, "timestamp", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public void startPrefetch() {
        Logger.d("LOAD_TIME Merchant initialized checkout: " + System.currentTimeMillis());
        trackEvent(AnalyticsEvent.CHECKOUT_PREFETCH_STARTED, "timestamp", Long.valueOf(System.currentTimeMillis()));
        Owl.get("https://checkout.razorpay.com/v1/prefetch.json", new a(this, 2));
    }

    public void startPrefetchForPublicPage() {
        this.checkoutPublicUrl = "https://api.razorpay.com/v1/checkout/public?platform=android&version=1.7.20&library=checkoutjs";
        Owl.get("https://api.razorpay.com/v1/checkout/public?platform=android&version=1.7.20&library=checkoutjs", new a(this, 1));
    }

    public void startPrefetch(Context context) {
        Executors.newSingleThreadExecutor().execute(new defpackage.e(this, 0, context));
    }
}
