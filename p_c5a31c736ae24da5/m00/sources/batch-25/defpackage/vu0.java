package defpackage;

import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.webview.DomWebView;
import expo.modules.webview.DomWebViewSource;
import expo.modules.webview.ScrollToParam;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vu0 implements pj2 {
    public final /* synthetic */ int x;
    public static final vu0 y = new vu0(0);
    public static final vu0 z = new vu0(1);
    public static final vu0 A = new vu0(2);
    public static final vu0 B = new vu0(3);
    public static final vu0 C = new vu0(4);
    public static final vu0 D = new vu0(5);
    public static final vu0 E = new vu0(6);
    public static final vu0 F = new vu0(7);
    public static final vu0 G = new vu0(8);
    public static final vu0 H = new vu0(9);
    public static final vu0 I = new vu0(10);
    public static final vu0 J = new vu0(11);
    public static final vu0 K = new vu0(12);
    public static final vu0 L = new vu0(13);
    public static final vu0 M = new vu0(14);
    public static final vu0 N = new vu0(15);
    public static final vu0 O = new vu0(16);
    public static final vu0 P = new vu0(17);
    public static final vu0 Q = new vu0(18);
    public static final vu0 R = new vu0(19);
    public static final vu0 S = new vu0(20);
    public static final vu0 T = new vu0(21);
    public static final vu0 U = new vu0(22);
    public static final vu0 V = new vu0(23);
    public static final vu0 W = new vu0(24);
    public static final vu0 X = new vu0(25);
    public static final vu0 Y = new vu0(26);
    public static final vu0 Z = new vu0(27);
    public static final vu0 a0 = new vu0(28);
    public static final vu0 b0 = new vu0(29);

    public /* synthetic */ vu0(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = this.x;
        Class cls = Boolean.TYPE;
        switch (i) {
            case 0:
                return iz5.d(JavaScriptObject.class);
            case 1:
                n71 n71Var = new n71(new iw3("DefaultBuiltIns"));
                n71Var.c();
                return n71Var;
            case 2:
                Set set = rf1.b;
                return dr1.x;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return iz5.d(String.class);
            case 4:
                return iz5.d(Integer.TYPE);
            case 5:
                return iz5.d(String.class);
            case 6:
                return iz5.d(DomWebView.class);
            case 7:
                return iz5.d(DomWebView.class);
            case 8:
                return iz5.d(ScrollToParam.class);
            case 9:
                return iz5.d(DomWebView.class);
            case 10:
                return iz5.d(String.class);
            case 11:
                return iz5.d(DomWebView.class);
            case 12:
                return iz5.d(cls);
            case 13:
                return iz5.d(DomWebViewSource.class);
            case 14:
                return iz5.d(String.class);
            case 15:
                return iz5.d(String.class);
            case 16:
                return iz5.d(String.class);
            case 17:
                return iz5.d(cls);
            case 18:
                return iz5.d(cls);
            case 19:
                return iz5.d(cls);
            case 20:
                return iz5.d(cls);
            case 21:
                return iz5.d(cls);
            case 22:
                it1 it1Var = it1.x;
                return (n71) n71.f.getValue();
            case 23:
                return iz5.d(byte[].class);
            case 24:
                return iz5.d(NativeResponse.class);
            case 25:
                return iz5.d(NativeRequest.class);
            case 26:
                return iz5.d(NativeResponse.class);
            case 27:
                return iz5.d(NativeResponse.class);
            case 28:
                return iz5.d(String.class);
            default:
                return iz5.d(NativeResponse.class);
        }
    }
}
