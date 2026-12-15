package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.view.View;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yk4 implements o12, bk4, qt7, xc8 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ yk4 y = new yk4(12);
    public static final /* synthetic */ yk4 z = new yk4(13);
    public static final /* synthetic */ yk4 A = new yk4(14);
    public static final /* synthetic */ yk4 B = new yk4(15);
    public static final /* synthetic */ yk4 C = new yk4(16);
    public static final /* synthetic */ yk4 D = new yk4(17);
    public static final /* synthetic */ yk4 E = new yk4(18);
    public static final /* synthetic */ yk4 F = new yk4(19);
    public static final /* synthetic */ yk4 G = new yk4(20);
    public static final /* synthetic */ yk4 H = new yk4(21);
    public static final /* synthetic */ yk4 I = new yk4(22);
    public static final /* synthetic */ yk4 J = new yk4(23);

    public yk4(Context context) {
        this.x = 11;
    }

    public static final boolean c(View view, Boolean bool) {
        z47 z47Var = fl4.Z;
        Method method = (Method) fl4.Z.getValue();
        if (method == null || !method.getDeclaringClass().isInstance(view)) {
            return false;
        }
        try {
            method.invoke(view, bool);
            return true;
        } catch (ReflectiveOperationException unused) {
            return false;
        }
    }

    public static boolean e(z75 z75Var) {
        z75Var.getClass();
        return z75Var == z75.B || z75Var == z75.A;
    }

    public static boolean g(z75 z75Var) {
        z75Var.getClass();
        return z75Var == z75.B || z75Var == z75.z;
    }

    public static z75 h(String str) {
        if (str == null) {
            return z75.B;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        return z75.valueOf(u17.f0(upperCase, "-", "_"));
    }

    public Object a() {
        switch (this.x) {
            case 12:
                return new Boolean(((Boolean) jp8.a.b()).booleanValue());
            case 13:
                List list = xf8.a;
                ap8.y.a();
                return (String) dp8.l.b();
            case 14:
                List list2 = xf8.a;
                ap8.y.a();
                return (String) dp8.N.b();
            case 15:
                List list3 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.R.b();
                l.getClass();
                return l;
            case 16:
                List list4 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.y.b();
                l2.getClass();
                return l2;
            case 17:
                List list5 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.t.b()).longValue());
            case 18:
                List list6 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.s.b()).longValue());
            case 19:
                List list7 = xf8.a;
                ap8.y.a();
                return (String) dp8.Y.b();
            case 20:
                List list8 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.X.b()).longValue());
            case 21:
                List list9 = xf8.a;
                Boolean bool = (Boolean) jq8.a.b();
                bool.getClass();
                return bool;
            case 22:
                List list10 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.m0.b()).longValue());
            default:
                List list11 = xf8.a;
                Boolean bool2 = (Boolean) rq8.a.b();
                bool2.getClass();
                return bool2;
        }
    }

    public boolean b(String str) {
        System.loadLibrary(str);
        return true;
    }

    public Object create() {
        try {
            return new kc6(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            c82.o(e);
            return null;
        }
    }

    public void d(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public void f(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public /* synthetic */ yk4(int i) {
        this.x = i;
    }
}
