package defpackage;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yi5 implements ActivityEventListener {
    public static final xi5 C = new xi5();
    public File A;
    public File B;
    public final ReactApplicationContext x;
    public DownloadManager.Request y;
    public ValueCallback z;

    public yi5(ReactApplicationContext reactApplicationContext) {
        this.x = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    public static Boolean a(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static String[] c(String[] strArr) {
        String str;
        if (strArr.length != 0) {
            if (strArr.length != 1 || (str = strArr[0]) == null || str.length() != 0) {
                String[] strArr2 = new String[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    String str2 = strArr[i];
                    if (str2.matches("\\.\\w+")) {
                        String strReplace = str2.replace(".", "");
                        String mimeTypeFromExtension = strReplace != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strReplace) : null;
                        if (mimeTypeFromExtension != null) {
                            strArr2[i] = mimeTypeFromExtension;
                        } else {
                            strArr2[i] = str2;
                        }
                    } else {
                        strArr2[i] = str2;
                    }
                }
                return strArr2;
            }
        }
        return new String[]{"*/*"};
    }

    public final void b(String str) {
        ReactApplicationContext reactApplicationContext = this.x;
        try {
            ((DownloadManager) reactApplicationContext.getSystemService("download")).enqueue(this.y);
            Toast.makeText(reactApplicationContext, str, 1).show();
        } catch (IllegalArgumentException | SecurityException e) {
            Log.w("RNCWebViewModule", "Unsupported URI, aborting download", e);
        }
    }

    public final File d(int i) {
        String str;
        String str2;
        int iY = bv0.y(i);
        if (iY == 1) {
            str = "image-";
            str2 = ".jpg";
        } else if (iY != 2) {
            str = "";
            str2 = "";
        } else {
            str = "video-";
            str2 = ".mp4";
        }
        return File.createTempFile(str, str2, this.x.getExternalFilesDir(null));
    }

    public final Uri e(File file) {
        ReactApplicationContext reactApplicationContext = this.x;
        return b52.d(reactApplicationContext, file, reactApplicationContext.getPackageName() + ".fileprovider");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005c */
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        Uri[] result;
        if (this.z == null) {
            return;
        }
        File file = this.A;
        boolean z = file != null && file.length() > 0;
        File file2 = this.B;
        boolean z2 = file2 != null && file2.length() > 0;
        if (i == 1) {
            if (i2 != -1) {
                ValueCallback valueCallback = this.z;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                }
            } else if (z) {
                this.z.onReceiveValue(new Uri[]{e(this.A)});
            } else {
                ValueCallback valueCallback2 = this.z;
                if (z2) {
                    valueCallback2.onReceiveValue(new Uri[]{e(this.B)});
                } else {
                    if (intent == null) {
                        result = null;
                    } else if (intent.getClipData() != null) {
                        int itemCount = intent.getClipData().getItemCount();
                        result = new Uri[itemCount];
                        for (int i3 = 0; i3 < itemCount; i3++) {
                            result[i3] = intent.getClipData().getItemAt(i3).getUri();
                        }
                    } else if (intent.getData() == null || i2 != -1) {
                        result = null;
                    } else {
                        result = WebChromeClient.FileChooserParams.parseResult(i2, intent);
                    }
                    valueCallback2.onReceiveValue(result);
                }
            }
        }
        File file3 = this.A;
        if (file3 != null && !z) {
            file3.delete();
        }
        File file4 = this.B;
        if (file4 != null && !z2) {
            file4.delete();
        }
        this.z = null;
        this.A = null;
        this.B = null;
    }

    public final void onNewIntent(Intent intent) {
    }
}
