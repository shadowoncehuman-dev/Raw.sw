package defpackage;

import android.app.DownloadManager;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.MimeTypeMap;
import com.reactnativecommunity.webview.RNCWebViewModule;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ri5 implements DownloadListener {
    public final /* synthetic */ oi5 a;
    public final /* synthetic */ ui5 b;

    public /* synthetic */ ri5(oi5 oi5Var, ui5 ui5Var) {
        this.a = oi5Var;
        this.b = ui5Var;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        String strSubstring;
        int iLastIndexOf;
        String strDecode;
        int iLastIndexOf2;
        ui5 ui5Var = this.b;
        RNCWebViewModule rNCWebViewModule = (RNCWebViewModule) this.a.getReactApplicationContext().getNativeModule(RNCWebViewModule.class);
        if (rNCWebViewModule == null) {
            return;
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            Pattern pattern = fk7.a;
            String strSubstring2 = null;
            if (str3 != null) {
                try {
                    Matcher matcher = fk7.a.matcher(str3);
                    if (!matcher.find()) {
                        strSubstring = null;
                    } else if (matcher.group(3) == null || matcher.group(4) == null) {
                        strSubstring = matcher.group(2);
                    } else {
                        try {
                            strSubstring = URLDecoder.decode(matcher.group(4), matcher.group(3).isEmpty() ? "UTF-8" : matcher.group(3));
                        } catch (UnsupportedEncodingException unused) {
                            strSubstring = matcher.group(2);
                        }
                    }
                } catch (IllegalStateException unused2) {
                }
                if (strSubstring != null && (iLastIndexOf = strSubstring.lastIndexOf(47) + 1) > 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf);
                }
            } else {
                strSubstring = null;
            }
            if (strSubstring == null && (strDecode = Uri.decode(str)) != null) {
                int iIndexOf = strDecode.indexOf(63);
                if (iIndexOf > 0) {
                    strDecode = strDecode.substring(0, iIndexOf);
                }
                if (!strDecode.endsWith("/") && (iLastIndexOf2 = strDecode.lastIndexOf(47) + 1) > 0) {
                    strSubstring = strDecode.substring(iLastIndexOf2);
                }
            }
            if (strSubstring == null) {
                strSubstring = "downloadfile";
            }
            int iIndexOf2 = strSubstring.indexOf(46);
            if (iIndexOf2 < 0) {
                if (str4 != null && (strSubstring2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(str4)) != null) {
                    strSubstring2 = ".".concat(strSubstring2);
                }
                if (strSubstring2 == null) {
                    if (str4 == null || !str4.toLowerCase(Locale.ROOT).startsWith("text/")) {
                        strSubstring2 = ".bin";
                    } else {
                        strSubstring2 = str4.equalsIgnoreCase("text/html") ? ".html" : ".txt";
                    }
                }
            } else {
                if (str4 != null) {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring.substring(strSubstring.lastIndexOf(46) + 1));
                    if (mimeTypeFromExtension != null && !mimeTypeFromExtension.equalsIgnoreCase(str4) && (strSubstring2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(str4)) != null) {
                        strSubstring2 = ".".concat(strSubstring2);
                    }
                }
                if (strSubstring2 == null) {
                    strSubstring2 = strSubstring.substring(iIndexOf2);
                }
                strSubstring = strSubstring.substring(0, iIndexOf2);
            }
            String strReplaceAll = vi5.a.x.matcher(strSubstring.concat(strSubstring2)).replaceAll("_");
            strReplaceAll.getClass();
            String strConcat = "Downloading ".concat(strReplaceAll);
            try {
                URL url = new URL(str);
                request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
            } catch (MalformedURLException e) {
                ui5Var.getClass();
                Log.w("RNCWebViewManagerImpl", "Error getting cookie for DownloadManager", e);
            }
            request.addRequestHeader("User-Agent", str2);
            request.setTitle(strReplaceAll);
            request.setDescription(strConcat);
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strReplaceAll);
            rNCWebViewModule.setDownloadRequest(request);
            String str5 = ui5Var.c;
            if (str5 == null) {
                str5 = "Downloading";
            }
            String str6 = ui5Var.d;
            if (str6 == null) {
                str6 = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files.";
            }
            if (rNCWebViewModule.grantFileDownloaderPermissions(str5, str6)) {
                String str7 = ui5Var.c;
                rNCWebViewModule.downloadFile(str7 != null ? str7 : "Downloading");
            }
        } catch (IllegalArgumentException e2) {
            ui5Var.getClass();
            Log.w("RNCWebViewManagerImpl", "Unsupported URI, aborting download", e2);
        }
    }
}
