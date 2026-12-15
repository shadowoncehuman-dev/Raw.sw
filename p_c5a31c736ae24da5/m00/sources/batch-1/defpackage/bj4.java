package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Parcel;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bj4 implements jw5, g44, c16, xc8, so1 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ bj4 y = new bj4(13);
    public static final /* synthetic */ bj4 z = new bj4(14);
    public static final /* synthetic */ bj4 A = new bj4(15);
    public static final /* synthetic */ bj4 B = new bj4(16);
    public static final /* synthetic */ bj4 C = new bj4(17);
    public static final /* synthetic */ bj4 D = new bj4(18);
    public static final /* synthetic */ bj4 E = new bj4(19);
    public static final /* synthetic */ bj4 F = new bj4(20);
    public static final /* synthetic */ bj4 G = new bj4(21);
    public static final /* synthetic */ bj4 H = new bj4(22);
    public static final /* synthetic */ bj4 I = new bj4(23);

    public /* synthetic */ bj4(d98 d98Var) {
        this.x = 12;
    }

    public static final LinkedHashMap b(JSONObject jSONObject) {
        z47 z47Var = xo7.r;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObject.get(next));
        }
        return linkedHashMap;
    }

    public static void d(String str) {
        r21 r21Var = r21.z;
        r21Var.p().edit().remove(str).apply();
        String string = r21Var.p().getString("all_notification_ids", "");
        if (string.isEmpty()) {
            return;
        }
        r21Var.p().edit().putString("all_notification_ids", string.replace(str + ",", "")).apply();
    }

    public static MediaCodec e(sa6 sa6Var) throws IOException {
        String str = ((l44) sa6Var.y).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return mediaCodecCreateByCodecName;
    }

    public static TextView f(Toolbar toolbar) {
        toolbar.getClass();
        int childCount = toolbar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), toolbar.getTitle())) {
                    return textView;
                }
            }
        }
        return null;
    }

    @Override // defpackage.xc8
    public Object a() {
        switch (this.x) {
            case 13:
                List list = xf8.a;
                Boolean bool = (Boolean) er8.a.b();
                bool.getClass();
                return bool;
            case 14:
                List list2 = xf8.a;
                ap8.y.get();
                return (String) dp8.u0.b();
            case 15:
                List list3 = xf8.a;
                ap8.y.get();
                return Integer.valueOf((int) ((Long) dp8.P.b()).longValue());
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                List list4 = xf8.a;
                ap8.y.get();
                Long l = (Long) dp8.E.b();
                l.getClass();
                return l;
            case 17:
                List list5 = xf8.a;
                ap8.y.get();
                Long l2 = (Long) dp8.p0.b();
                l2.getClass();
                return l2;
            case 18:
                List list6 = xf8.a;
                kq8.y.a();
                Long l3 = (Long) lq8.b.b();
                l3.getClass();
                return l3;
            case 19:
                List list7 = xf8.a;
                ap8.y.get();
                return Integer.valueOf((int) ((Long) dp8.x.b()).longValue());
            case 20:
                List list8 = xf8.a;
                ap8.y.get();
                return Integer.valueOf((int) ((Long) dp8.r0.b()).longValue());
            case 21:
                List list9 = xf8.a;
                Boolean bool2 = (Boolean) vp8.a.b();
                bool2.getClass();
                return bool2;
            case 22:
                List list10 = xf8.a;
                Boolean bool3 = (Boolean) yq8.a.b();
                bool3.getClass();
                return bool3;
            default:
                List list11 = xf8.a;
                Boolean bool4 = (Boolean) np8.a.b();
                bool4.getClass();
                return bool4;
        }
    }

    @Override // defpackage.c16
    public void accept(Object obj, Object obj2) {
        gk8 gk8Var = (gk8) ((ya8) obj).s();
        kb8 kb8Var = new kb8((t77) obj2, 1);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        parcelObtain.writeString(null);
        int i = kd8.a;
        parcelObtain.writeStrongBinder(kb8Var);
        gk8Var.a(parcelObtain, 2);
    }

    @Override // defpackage.so1
    public a5 c(Context context, String str, ro1 ro1Var) {
        a5 a5Var = new a5();
        int iD = ro1Var.d(context, str);
        a5Var.a = iD;
        if (iD != 0) {
            a5Var.c = -1;
            return a5Var;
        }
        int iC = ro1Var.c(context, str, true);
        a5Var.b = iC;
        if (iC != 0) {
            a5Var.c = 1;
        }
        return a5Var;
    }

    @Override // defpackage.jw5
    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        switch (this.x) {
            case 5:
                if (!(unsatisfiedLinkError instanceof js6) || (unsatisfiedLinkError instanceof is6)) {
                    return false;
                }
                String str = ((js6) unsatisfiedLinkError).x;
                StringBuilder sb = new StringBuilder("Reunpacking NonApk UnpackingSoSources due to ");
                sb.append(unsatisfiedLinkError);
                sb.append(str == null ? "" : ", retrying for specific library ".concat(str));
                Log.e("SoLoader", sb.toString());
                for (ks6 ks6Var : ks6VarArr) {
                    if (ks6Var instanceof km7) {
                        km7 km7Var = (km7) ks6Var;
                        if (km7Var instanceof hw) {
                            continue;
                        } else {
                            try {
                                Log.e("SoLoader", "Runpacking " + km7Var.b());
                                km7Var.d(2);
                            } catch (Exception e) {
                                Log.e("SoLoader", "Encountered an exception while reunpacking " + km7Var.b() + " for library " + str + ": ", e);
                                return false;
                            }
                        }
                    }
                }
                return true;
            default:
                for (ks6 ks6Var2 : ks6VarArr) {
                    if (ks6Var2 instanceof km7) {
                        km7 km7Var2 = (km7) ks6Var2;
                        Log.e("SoLoader", "Waiting on SoSource ".concat(ks6Var2.b()));
                        File file = ((fi1) km7Var2).a;
                        try {
                            e57.d(file, new File(file, "dso_lock")).close();
                        } catch (Exception e2) {
                            Log.e("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + km7Var2.getClass().getName() + " (" + file + "): ", e2);
                        }
                    }
                }
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b */
    @Override // defpackage.g44
    public h44 l(sa6 sa6Var) throws Throwable {
        Throwable e;
        MediaCodec mediaCodecE = null;
        try {
            mediaCodecE = e(sa6Var);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) sa6Var.B;
            mediaCodecE.configure((MediaFormat) sa6Var.z, surface, (MediaCrypto) sa6Var.C, (surface == null && ((l44) sa6Var.y).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodecE.start();
            Trace.endSection();
            return new b57(mediaCodecE, (n21) sa6Var.D);
        } catch (IOException e2) {
            e = e2;
            if (mediaCodecE != null) {
                mediaCodecE.release();
            }
            throw e;
        } catch (RuntimeException e3) {
            e = e3;
            if (mediaCodecE != null) {
                mediaCodecE.release();
            }
            throw e;
        }
    }

    public /* synthetic */ bj4(int i) {
        this.x = i;
    }

    public void g() {
    }
}
