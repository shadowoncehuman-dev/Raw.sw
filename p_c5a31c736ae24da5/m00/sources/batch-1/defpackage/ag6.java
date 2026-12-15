package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ag6 extends ContentObserver {
    public final /* synthetic */ bg6 a;
    public final /* synthetic */ ke6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag6(bg6 bg6Var, ke6 ke6Var, Handler handler) {
        super(handler);
        this.a = bg6Var;
        this.b = ke6Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d */
    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        String string;
        super.onChange(z, uri);
        bg6 bg6Var = this.a;
        ReactApplicationContext reactApplicationContext = bg6Var.a;
        if (bg6Var.b) {
            int i = Build.VERSION.SDK_INT;
            if (i < 34 ? i < 33 ? lq7.n(reactApplicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : lq7.n(reactApplicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : lq7.n(reactApplicationContext, "android.permission.DETECT_SCREEN_CAPTURE") != 0) {
                Log.e("expo-screen-capture", "Could not listen for screenshots, do not have READ_EXTERNAL_STORAGE permission.");
                return;
            }
            if (uri == null) {
                string = null;
            } else {
                try {
                    Cursor cursorQuery = reactApplicationContext.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        string = null;
                    } else {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                        cursorQuery.close();
                    }
                } catch (Exception e) {
                    Log.e("expo-screen-capture", "Error retrieving filepath: " + e);
                }
            }
            if (string != null) {
                Locale locale = Locale.ROOT;
                String lowerCase = string.toLowerCase(locale);
                lowerCase.getClass();
                if (m17.j0(lowerCase, "screenshot", false)) {
                    String lowerCase2 = string.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (m17.j0(lowerCase2, ".pending", false)) {
                        return;
                    }
                    if (bg6Var.c.length() != 0 && string.compareTo(bg6Var.c) == 0) {
                        return;
                    }
                    bg6Var.c = string;
                    this.b.invoke();
                }
            }
        }
    }
}
