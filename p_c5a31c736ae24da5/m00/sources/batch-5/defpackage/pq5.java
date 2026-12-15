package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.Settings;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.facebook.react.devsupport.InspectorFlags;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pq5 extends AsyncTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pq5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                String[] strArr = (String[]) objArr;
                Callback callback = (Callback) obj;
                WritableArray writableArrayCreateArray = Arguments.createArray();
                if (strArr[0] == null) {
                    callback.invoke(new Object[]{"the path specified for lstat is either `null` or `undefined`."});
                } else {
                    File file = new File(strArr[0]);
                    if (file.exists()) {
                        if (file.isDirectory()) {
                            for (String str : file.list()) {
                                writableArrayCreateArray.pushMap(rq5.h(file.getPath() + "/" + str));
                            }
                        } else {
                            writableArrayCreateArray.pushMap(rq5.h(file.getAbsolutePath()));
                        }
                        callback.invoke(new Object[]{null, writableArrayCreateArray});
                    } else {
                        callback.invoke(new Object[]{bv0.j(new StringBuilder("failed to lstat path `"), strArr[0], "` because it does not exist or it is not a folder")});
                    }
                }
                return 0;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                ReadableArray[] readableArrayArr = (ReadableArray[]) objArr;
                Callback callback2 = (Callback) obj;
                try {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < readableArrayArr[0].size(); i2++) {
                        String string = readableArrayArr[0].getString(i2);
                        File file2 = new File(string);
                        if (file2.exists() && !file2.delete()) {
                            arrayList.add(string);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        callback2.invoke(new Object[]{null, Boolean.TRUE});
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Failed to delete: ");
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append(", ");
                        }
                        callback2.invoke(new Object[]{sb.toString()});
                    }
                } catch (Exception e) {
                    callback2.invoke(new Object[]{e.getLocalizedMessage()});
                }
                return Integer.valueOf(readableArrayArr[0].size());
            default:
                ((Void[]) objArr).getClass();
                r57 r57Var = (r57) obj;
                Context context = (Context) r57Var.y;
                String str2 = (String) r57Var.A;
                String str3 = (String) lp1.q(context).get("deviceName");
                if (str3 == null) {
                    g12.s("ReactNative", "Could not get device name from Inspector Host Metadata.");
                } else {
                    Locale locale = Locale.US;
                    yv4 yv4Var = qg1.a;
                    yz4 yz4Var = (yz4) r57Var.z;
                    String strA = yz4Var.a();
                    strA.getClass();
                    String str4 = u17.a0(strA, ":443", false) ? "https" : "http";
                    String strA2 = yz4Var.a();
                    String strEncode = Uri.encode(lp1.p());
                    String strEncode2 = Uri.encode(str2);
                    String str5 = String.format(Locale.US, "android-%s-%s-%s", Arrays.copyOf(new Object[]{(String) r57Var.A, Settings.Secure.getString(((Context) r57Var.y).getContentResolver(), "android_id"), InspectorFlags.getFuseboxEnabled() ? "fusebox" : "legacy"}, 3));
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.reset();
                        try {
                            Charset charsetForName = Charset.forName("UTF-8");
                            charsetForName.getClass();
                            byte[] bytes = str5.getBytes(charsetForName);
                            bytes.getClass();
                            byte[] bArrDigest = messageDigest.digest(bytes);
                            CxxInspectorPackagerConnection cxxInspectorPackagerConnection = new CxxInspectorPackagerConnection(String.format(locale, "%s://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b", Arrays.copyOf(new Object[]{str4, strA2, strEncode, strEncode2, Uri.encode(String.format("%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDigest[0]), Byte.valueOf(bArrDigest[1]), Byte.valueOf(bArrDigest[2]), Byte.valueOf(bArrDigest[3]), Byte.valueOf(bArrDigest[4]), Byte.valueOf(bArrDigest[5]), Byte.valueOf(bArrDigest[6]), Byte.valueOf(bArrDigest[7]), Byte.valueOf(bArrDigest[8]), Byte.valueOf(bArrDigest[9]), Byte.valueOf(bArrDigest[10]), Byte.valueOf(bArrDigest[11]), Byte.valueOf(bArrDigest[12]), Byte.valueOf(bArrDigest[13]), Byte.valueOf(bArrDigest[14]), Byte.valueOf(bArrDigest[15]), Byte.valueOf(bArrDigest[16]), Byte.valueOf(bArrDigest[17]), Byte.valueOf(bArrDigest[18]), Byte.valueOf(bArrDigest[19])}, 20))), Boolean.valueOf(InspectorFlags.getIsProfilingBuild())}, 6)), str3, str2);
                            cxxInspectorPackagerConnection.connect();
                            r57Var.B = cxxInspectorPackagerConnection;
                        } catch (UnsupportedEncodingException e2) {
                            throw new AssertionError("This environment doesn't support UTF-8 encoding", e2);
                        }
                    } catch (NoSuchAlgorithmException e3) {
                        throw new AssertionError("Could not get standard SHA-256 algorithm", e3);
                    }
                }
                return null;
        }
    }
}
