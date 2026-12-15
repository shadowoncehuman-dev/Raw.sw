package defpackage;

import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import expo.modules.blur.ExpoBlurView;
import expo.modules.blur.enums.BlurMethod;
import expo.modules.blur.enums.TintStyle;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.enums.Priority;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.DecodeFormat;
import expo.modules.webview.DomWebView;
import expo.modules.webview.DomWebViewSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d1 implements Function2 {
    public final /* synthetic */ int x;
    public static final d1 y = new d1(0);
    public static final d1 z = new d1(1);
    public static final d1 A = new d1(2);
    public static final d1 B = new d1(3);
    public static final d1 C = new d1(4);
    public static final d1 D = new d1(5);
    public static final d1 E = new d1(6);
    public static final d1 F = new d1(7);
    public static final d1 G = new d1(8);
    public static final d1 H = new d1(9);
    public static final d1 I = new d1(10);
    public static final d1 J = new d1(11);
    public static final d1 K = new d1(12);
    public static final d1 L = new d1(13);
    public static final d1 M = new d1(14);
    public static final d1 N = new d1(15);
    public static final d1 O = new d1(16);
    public static final d1 P = new d1(17);
    public static final d1 Q = new d1(18);
    public static final d1 R = new d1(19);
    public static final d1 S = new d1(20);
    public static final d1 T = new d1(21);
    public static final d1 U = new d1(22);
    public static final d1 V = new d1(23);
    public static final d1 W = new d1(24);
    public static final d1 X = new d1(25);
    public static final d1 Y = new d1(26);
    public static final d1 Z = new d1(27);
    public static final d1 a0 = new d1(28);
    public static final d1 b0 = new d1(29);

    public /* synthetic */ d1(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj, Object obj2) throws zv1, y20 {
        switch (this.x) {
            case 0:
                dd ddVar = (dd) obj;
                la4 la4Var = (la4) obj2;
                ddVar.getClass();
                la4Var.getClass();
                return ddVar.c.get(la4Var);
            case 1:
                dd ddVar2 = (dd) obj;
                la4 la4Var2 = (la4) obj2;
                ddVar2.getClass();
                la4Var2.getClass();
                return ddVar2.b.get(la4Var2);
            case 2:
                ExpoBlurView expoBlurView = (ExpoBlurView) obj;
                expoBlurView.getClass();
                expoBlurView.setBlurTargetId((Integer) obj2);
                return Unit.INSTANCE;
            case 3:
                ExpoBlurView expoBlurView2 = (ExpoBlurView) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                expoBlurView2.getClass();
                expoBlurView2.setBlurRadius(fFloatValue);
                return Unit.INSTANCE;
            case 4:
                ExpoBlurView expoBlurView3 = (ExpoBlurView) obj;
                TintStyle tintStyle = (TintStyle) obj2;
                expoBlurView3.getClass();
                tintStyle.getClass();
                expoBlurView3.setTint$expo_blur_release(tintStyle);
                return Unit.INSTANCE;
            case 5:
                ExpoBlurView expoBlurView4 = (ExpoBlurView) obj;
                float fFloatValue2 = ((Number) obj2).floatValue();
                expoBlurView4.getClass();
                expoBlurView4.applyBlurReduction(fFloatValue2);
                return Unit.INSTANCE;
            case 6:
                ExpoBlurView expoBlurView5 = (ExpoBlurView) obj;
                float[] fArr = (float[]) obj2;
                expoBlurView5.getClass();
                if (fArr == null) {
                    fArr = new float[8];
                }
                expoBlurView5.setBorderRadii(fArr);
                return Unit.INSTANCE;
            case 7:
                ExpoBlurView expoBlurView6 = (ExpoBlurView) obj;
                BlurMethod blurMethod = (BlurMethod) obj2;
                expoBlurView6.getClass();
                blurMethod.getClass();
                expoBlurView6.setBlurMethod(blurMethod);
                return Unit.INSTANCE;
            case 8:
                return Boolean.FALSE;
            case 9:
                DomWebView domWebView = (DomWebView) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                domWebView.getClass();
                domWebView.setNestedScrollEnabled(zBooleanValue);
                return Unit.INSTANCE;
            case 10:
                DomWebView domWebView2 = (DomWebView) obj;
                DomWebViewSource domWebViewSource = (DomWebViewSource) obj2;
                domWebView2.getClass();
                domWebViewSource.getClass();
                domWebView2.setSource(domWebViewSource);
                return Unit.INSTANCE;
            case 11:
                DomWebView domWebView3 = (DomWebView) obj;
                String str = (String) obj2;
                domWebView3.getClass();
                str.getClass();
                domWebView3.setInjectedJS(str);
                return Unit.INSTANCE;
            case 12:
                DomWebView domWebView4 = (DomWebView) obj;
                String str2 = (String) obj2;
                domWebView4.getClass();
                str2.getClass();
                domWebView4.setInjectedJSBeforeContentLoaded(str2);
                return Unit.INSTANCE;
            case 13:
                DomWebView domWebView5 = (DomWebView) obj;
                String str3 = (String) obj2;
                domWebView5.getClass();
                str3.getClass();
                domWebView5.setInjectedJavaScriptObject(str3);
                return Unit.INSTANCE;
            case 14:
                DomWebView domWebView6 = (DomWebView) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                domWebView6.getClass();
                domWebView6.setWebviewDebuggingEnabled(zBooleanValue2);
                return Unit.INSTANCE;
            case 15:
                DomWebView domWebView7 = (DomWebView) obj;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                domWebView7.getClass();
                domWebView7.setUseExpoModulesBridge(zBooleanValue3);
                return Unit.INSTANCE;
            case 16:
                DomWebView domWebView8 = (DomWebView) obj;
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                domWebView8.getClass();
                domWebView8.setMediaPlaybackRequiresUserAction(zBooleanValue4);
                return Unit.INSTANCE;
            case 17:
                DomWebView domWebView9 = (DomWebView) obj;
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                domWebView9.getClass();
                domWebView9.getWebView().post(new uk1(domWebView9, zBooleanValue5, 0));
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                DomWebView domWebView10 = (DomWebView) obj;
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                domWebView10.getClass();
                domWebView10.getWebView().post(new uk1(domWebView10, zBooleanValue6, 1));
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper.getClass();
                expoImageViewWrapper.setAccessible$expo_image_release(t73.d((Boolean) obj2, Boolean.TRUE));
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                ExpoImageViewWrapper expoImageViewWrapper2 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper2.getClass();
                expoImageViewWrapper2.setAccessibilityLabel$expo_image_release((String) obj2);
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                ExpoImageViewWrapper expoImageViewWrapper3 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper3.getClass();
                expoImageViewWrapper3.setFocusableProp$expo_image_release(t73.d((Boolean) obj2, Boolean.TRUE));
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                ExpoImageViewWrapper expoImageViewWrapper4 = (ExpoImageViewWrapper) obj;
                Priority priority = (Priority) obj2;
                expoImageViewWrapper4.getClass();
                if (priority == null) {
                    priority = Priority.NORMAL;
                }
                expoImageViewWrapper4.setPriority$expo_image_release(priority);
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                ExpoImageViewWrapper expoImageViewWrapper5 = (ExpoImageViewWrapper) obj;
                CachePolicy cachePolicy = (CachePolicy) obj2;
                expoImageViewWrapper5.getClass();
                if (cachePolicy == null) {
                    cachePolicy = CachePolicy.DISK;
                }
                expoImageViewWrapper5.setCachePolicy$expo_image_release(cachePolicy);
                return Unit.INSTANCE;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                ExpoImageViewWrapper expoImageViewWrapper6 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper6.getClass();
                expoImageViewWrapper6.setRecyclingKey((String) obj2);
                return Unit.INSTANCE;
            case 25:
                ExpoImageViewWrapper expoImageViewWrapper7 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper7.getClass();
                expoImageViewWrapper7.setAllowDownscaling$expo_image_release(!t73.d((Boolean) obj2, Boolean.FALSE));
                return Unit.INSTANCE;
            case 26:
                ExpoImageViewWrapper expoImageViewWrapper8 = (ExpoImageViewWrapper) obj;
                expoImageViewWrapper8.getClass();
                expoImageViewWrapper8.setAutoplay$expo_image_release(!t73.d((Boolean) obj2, Boolean.FALSE));
                return Unit.INSTANCE;
            case 27:
                ExpoImageViewWrapper expoImageViewWrapper9 = (ExpoImageViewWrapper) obj;
                DecodeFormat decodeFormat = (DecodeFormat) obj2;
                expoImageViewWrapper9.getClass();
                if (decodeFormat == null) {
                    decodeFormat = DecodeFormat.ARGB_8888;
                }
                expoImageViewWrapper9.setDecodeFormat$expo_image_release(decodeFormat);
                return Unit.INSTANCE;
            case 28:
                ExpoImageViewWrapper expoImageViewWrapper10 = (ExpoImageViewWrapper) obj;
                ContentFit contentFit = (ContentFit) obj2;
                expoImageViewWrapper10.getClass();
                if (contentFit == null) {
                    contentFit = ContentFit.Cover;
                }
                expoImageViewWrapper10.setContentFit$expo_image_release(contentFit);
                return Unit.INSTANCE;
            default:
                ExpoImageViewWrapper expoImageViewWrapper11 = (ExpoImageViewWrapper) obj;
                ContentFit contentFit2 = (ContentFit) obj2;
                expoImageViewWrapper11.getClass();
                if (contentFit2 == null) {
                    contentFit2 = ContentFit.ScaleDown;
                }
                expoImageViewWrapper11.setPlaceholderContentFit$expo_image_release(contentFit2);
                return Unit.INSTANCE;
        }
    }
}
