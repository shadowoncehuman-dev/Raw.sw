package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import expo.modules.audio.AudioStream;
import expo.modules.blur.ExpoBlurView;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import expo.modules.webview.DomWebView;
import expo.modules.webview.ScrollToParam;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zp implements Function1 {
    public final /* synthetic */ int x;

    public zp(f70 f70Var) {
        this.x = 11;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ea */
    public final Object invoke(Object obj) throws h83, NoSuchAlgorithmException {
        DomWebView domWebView;
        String str;
        boolean z = true;
        switch (this.x) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return ((AudioStream) objArr[0]).A;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return Integer.valueOf(((AudioStream) objArr2[0]).E);
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                return Integer.valueOf(((AudioStream) objArr3[0]).F);
            case 3:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                return Boolean.valueOf(((AudioStream) objArr4[0]).G);
            case 4:
                View view = (View) obj;
                view.getClass();
                ((ExpoBlurView) view).applyTint();
                return Unit.INSTANCE;
            case 5:
                ((Object[]) obj).getClass();
                return System.getProperty("http.agent");
            case 6:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                Object obj2 = objArr5[0];
                String str2 = (String) objArr5[1];
                String str3 = (String) obj2;
                try {
                    UUID uuidFromString = UUID.fromString(str2);
                    uuidFromString.getClass();
                    str3.getClass();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
                    byteBufferWrap.putLong(uuidFromString.getMostSignificantBits());
                    byteBufferWrap.putLong(uuidFromString.getLeastSignificantBits());
                    byte[] bArrArray = byteBufferWrap.array();
                    bArrArray.getClass();
                    messageDigest.update(bArrArray);
                    byte[] bytes = str3.getBytes(qf0.a);
                    bytes.getClass();
                    messageDigest.update(bytes);
                    byte[] bArrDigest = messageDigest.digest();
                    bArrDigest[6] = (byte) ((bArrDigest[6] & 15) | 80);
                    bArrDigest[8] = (byte) ((bArrDigest[8] & 63) | 128);
                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrDigest);
                    return new UUID(byteBufferWrap2.getLong(), byteBufferWrap2.getLong()).toString();
                } catch (IllegalArgumentException unused) {
                    str2.getClass();
                    throw new h83(dr0.j("Namespace: `", str2, "` is not a valid namespace. Namespace should be a valid UUID string"), null);
                }
            case 7:
                ((Object[]) obj).getClass();
                return UUID.randomUUID().toString();
            case 8:
                ((Object[]) obj).getClass();
                List listD0 = m17.D0((CharSequence) gl0.B0(m17.D0("58.0.23", new String[]{"-"}, 6)), new String[]{"."}, 6);
                ArrayList arrayList = new ArrayList(il0.j0(listD0, 10));
                Iterator it = listD0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                return x14.U(new Pair[]{new Pair("version", "58.0.23"), new Pair("major", Integer.valueOf(((Number) arrayList.get(0)).intValue())), new Pair("minor", Integer.valueOf(((Number) arrayList.get(1)).intValue())), new Pair("patch", Integer.valueOf(((Number) arrayList.get(2)).intValue()))});
            case 9:
                ((Object[]) obj).getClass();
                String str4 = Build.MANUFACTURER;
                if (u17.b0(str4, "Oculus", true) || u17.b0(str4, "Meta", true)) {
                    String str5 = Build.MODEL;
                    str5.getClass();
                    z = m17.j0(str5, "Quest", false);
                }
                return Boolean.valueOf(z);
            case 10:
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                return af1.j(fb0Var);
            case 11:
                ((uh0) obj).getClass();
                return dt6.l;
            case 12:
                ((Object[]) obj).getClass();
                return Double.valueOf(SystemClock.uptimeMillis());
            case 13:
                ((Object[]) obj).getClass();
                long jMaxMemory = Runtime.getRuntime().maxMemory();
                return Double.valueOf(jMaxMemory != Long.MAX_VALUE ? jMaxMemory : -1.0d);
            case 14:
                ((Object[]) obj).getClass();
                boolean zM = lp1.m();
                String str6 = Build.TAGS;
                if ((zM || str6 == null || !m17.j0(str6, "test-keys", false)) && !new File("/system/app/Superuser.apk").exists() && (zM || !new File("/system/xbin/su").exists())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 15:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                Object obj3 = objArr6[0];
                String str7 = (String) objArr6[1];
                int iIntValue = ((Number) obj3).intValue();
                synchronized (wk1.a) {
                    a18 a18Var = (a18) wk1.b.get(Integer.valueOf(iIntValue));
                    domWebView = a18Var != null ? (DomWebView) a18Var.a.get() : null;
                    break;
                }
                if (domWebView == null) {
                    return null;
                }
                domWebView.injectJavaScript(str7);
                return Unit.INSTANCE;
            case 16:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                ((DomWebView) objArr7[0]).scrollTo((ScrollToParam) objArr7[1]);
                return Unit.INSTANCE;
            case 17:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                ((DomWebView) objArr8[0]).injectJavaScript((String) objArr8[1]);
                return Unit.INSTANCE;
            case 18:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                ((DomWebView) objArr9[0]).forceReload();
                return Unit.INSTANCE;
            case 19:
                View view2 = (View) obj;
                view2.getClass();
                ((DomWebView) view2).onViewDestroys$expo_dom_webview_release();
                return Unit.INSTANCE;
            case 20:
                View view3 = (View) obj;
                view3.getClass();
                ((DomWebView) view3).reload();
                return Unit.INSTANCE;
            case 21:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                return ((NativeResponse) objArr10[0]).H0();
            case 22:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                Object obj4 = objArr11[0];
                NativeResponse nativeResponse = (NativeResponse) obj4;
                nativeResponse.getClass();
                if (!nativeResponse.F0(new u46[]{u46.C})) {
                    nativeResponse.G0(u46.D);
                }
                return Unit.INSTANCE;
            case 23:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                return Boolean.valueOf(((NativeResponse) objArr12[0]).A.b);
            case 24:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                jk4 jk4Var = ((NativeResponse) objArr13[0]).D;
                return jk4Var != null ? jk4Var.a : dr1.x;
            case 25:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                jk4 jk4Var2 = ((NativeResponse) objArr14[0]).D;
                return Integer.valueOf(jk4Var2 != null ? jk4Var2.b : -1);
            case 26:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                jk4 jk4Var3 = ((NativeResponse) objArr15[0]).D;
                return (jk4Var3 == null || (str = jk4Var3.c) == null) ? "" : str;
            case 27:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                jk4 jk4Var4 = ((NativeResponse) objArr16[0]).D;
                return jk4Var4 != null ? jk4Var4.d : "";
            case 28:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                jk4 jk4Var5 = ((NativeResponse) objArr17[0]).D;
                return Boolean.valueOf(jk4Var5 != null ? jk4Var5.e : false);
            default:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                ((NativeRequest) objArr18[0]).D0();
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ zp(int i) {
        this.x = i;
    }
}
