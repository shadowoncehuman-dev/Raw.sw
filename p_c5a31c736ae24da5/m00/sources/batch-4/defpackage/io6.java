package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Patterns;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.sharing.ContentType;
import expo.modules.sharing.ResolvedSharePayload;
import expo.modules.sharing.SharePayload;
import expo.modules.sharing.ShareType;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class io6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ jo6 y;

    public /* synthetic */ io6(jo6 jo6Var, int i) {
        this.x = i;
        this.y = jo6Var;
    }

    public final Object invoke(Object obj) throws a22 {
        String action;
        int iQ0;
        String action2;
        int i = this.x;
        SharePayload sharePayload = null;
        String str = "text/plain";
        jo6 jo6Var = this.y;
        dr1 dr1Var = dr1.x;
        switch (i) {
            case 0:
                ((Object[]) obj).getClass();
                Intent intent = tn2.g;
                if (intent == null) {
                    return dr1Var;
                }
                ReactApplicationContext reactApplicationContextB = jo6Var.b();
                String type = intent.getType();
                if (type == null || (action = intent.getAction()) == null) {
                    return dr1Var;
                }
                int iHashCode = action.hashCode();
                if (iHashCode != -1173264947) {
                    if (iHashCode != -58484670 || !action.equals("android.intent.action.SEND_MULTIPLE")) {
                        return dr1Var;
                    }
                    ArrayList parcelableArrayListExtra = Build.VERSION.SDK_INT >= 33 ? intent.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class) : intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    if (parcelableArrayListExtra == null) {
                        return dr1Var;
                    }
                    ArrayList arrayList = new ArrayList(il0.j0(parcelableArrayListExtra, 10));
                    Iterator it = parcelableArrayListExtra.iterator();
                    while (it.hasNext()) {
                        arrayList.add(a51.u(reactApplicationContextB, (Uri) it.next(), type));
                    }
                    return arrayList;
                }
                if (!action.equals("android.intent.action.SEND")) {
                    return dr1Var;
                }
                if (!type.equals("text/plain")) {
                    Uri uri = (Uri) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) intent.getParcelableExtra("android.intent.extra.STREAM", Uri.class) : intent.getParcelableExtra("android.intent.extra.STREAM"));
                    return hl0.U(uri != null ? a51.u(reactApplicationContextB, uri, type) : null);
                }
                String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
                if (stringExtra == null) {
                    return dr1Var;
                }
                if (!Patterns.WEB_URL.matcher(stringExtra).matches()) {
                    ResolvedSharePayload resolvedSharePayload = new ResolvedSharePayload(null, null, null, null, null, null, null, null, 255, null);
                    resolvedSharePayload.setValue(stringExtra);
                    resolvedSharePayload.setShareType(ShareType.Text);
                    resolvedSharePayload.setMimeType("text/plain");
                    return hl0.S(resolvedSharePayload);
                }
                ResolvedSharePayload resolvedSharePayload2 = new ResolvedSharePayload(null, null, null, null, null, null, null, null, 255, null);
                resolvedSharePayload2.setValue(stringExtra);
                resolvedSharePayload2.setShareType(ShareType.Url);
                resolvedSharePayload2.setMimeType("text/plain");
                try {
                    URLConnection uRLConnectionOpenConnection = new URL(stringExtra).openConnection();
                    uRLConnectionOpenConnection.getClass();
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    httpURLConnection.connect();
                    URL url = httpURLConnection.getURL();
                    String string = url.toString();
                    string.getClass();
                    String contentType = httpURLConnection.getContentType();
                    if (contentType != null) {
                        str = contentType;
                    }
                    long contentLengthLong = httpURLConnection.getContentLengthLong();
                    String headerField = httpURLConnection.getHeaderField("Content-Disposition");
                    String path = url.getPath();
                    path.getClass();
                    String strH0 = m17.H0(m17.A0(path, "/"), '/');
                    if (headerField != null && (iQ0 = m17.q0(headerField, "filename=", 0, false, 6)) > 0) {
                        strH0 = u17.f0(headerField.substring(iQ0 + 9), "\"", "");
                    }
                    ContentType.Companion.getClass();
                    ContentType contentTypeA = ht0.a(str);
                    resolvedSharePayload2.setContentUri(string);
                    resolvedSharePayload2.setContentType(contentTypeA);
                    resolvedSharePayload2.setContentSize(contentLengthLong >= 0 ? Long.valueOf(contentLengthLong) : null);
                    resolvedSharePayload2.setContentMimeType(str);
                    resolvedSharePayload2.setOriginalName(strH0);
                    httpURLConnection.disconnect();
                    return hl0.S(resolvedSharePayload2);
                } catch (Exception e) {
                    throw new a22(dr0.i("Failed to resolve shared data: ", e.getMessage()), e);
                }
            default:
                ((Object[]) obj).getClass();
                Intent intent2 = tn2.g;
                if (intent2 == null) {
                    return dr1Var;
                }
                ReactApplicationContext reactApplicationContextB2 = jo6Var.b();
                String type2 = intent2.getType();
                if (type2 == null || (action2 = intent2.getAction()) == null) {
                    return dr1Var;
                }
                int iHashCode2 = action2.hashCode();
                if (iHashCode2 != -1173264947) {
                    if (iHashCode2 != -58484670 || !action2.equals("android.intent.action.SEND_MULTIPLE")) {
                        return dr1Var;
                    }
                    ArrayList<Uri> parcelableArrayListExtra2 = Build.VERSION.SDK_INT >= 33 ? intent2.getParcelableArrayListExtra("android.intent.extra.STREAM", Uri.class) : intent2.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    if (parcelableArrayListExtra2 == null) {
                        return dr1Var;
                    }
                    ArrayList arrayList2 = new ArrayList(il0.j0(parcelableArrayListExtra2, 10));
                    for (Uri uri2 : parcelableArrayListExtra2) {
                        String type3 = reactApplicationContextB2.getContentResolver().getType(uri2);
                        if (type3 == null) {
                            type3 = type2;
                        }
                        SharePayload sharePayload2 = new SharePayload(null, null, null, 7, null);
                        String string2 = uri2.toString();
                        string2.getClass();
                        sharePayload2.setValue(string2);
                        ShareType.Companion.getClass();
                        sharePayload2.setShareType(ln6.a(type3));
                        sharePayload2.setMimeType(type3);
                        arrayList2.add(sharePayload2);
                    }
                    return arrayList2;
                }
                if (!action2.equals("android.intent.action.SEND")) {
                    return dr1Var;
                }
                if (type2.equals("text/plain")) {
                    String stringExtra2 = intent2.getStringExtra("android.intent.extra.TEXT");
                    if (stringExtra2 == null) {
                        return dr1Var;
                    }
                    boolean zMatches = Patterns.WEB_URL.matcher(stringExtra2).matches();
                    SharePayload sharePayload3 = new SharePayload(null, null, null, 7, null);
                    sharePayload3.setValue(stringExtra2);
                    sharePayload3.setShareType(zMatches ? ShareType.Url : ShareType.Text);
                    sharePayload3.setMimeType("text/plain");
                    return hl0.S(sharePayload3);
                }
                Uri uri3 = (Uri) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) intent2.getParcelableExtra("android.intent.extra.STREAM", Uri.class) : intent2.getParcelableExtra("android.intent.extra.STREAM"));
                if (uri3 != null) {
                    String type4 = reactApplicationContextB2.getContentResolver().getType(uri3);
                    if (type4 != null) {
                        type2 = type4;
                    }
                    sharePayload = new SharePayload(null, null, null, 7, null);
                    String string3 = uri3.toString();
                    string3.getClass();
                    sharePayload.setValue(string3);
                    ShareType.Companion.getClass();
                    sharePayload.setShareType(ln6.a(type2));
                    sharePayload.setMimeType(type2);
                }
                return hl0.U(sharePayload);
        }
    }
}
