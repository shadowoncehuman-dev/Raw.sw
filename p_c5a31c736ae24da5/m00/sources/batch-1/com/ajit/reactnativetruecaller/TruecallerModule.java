package com.ajit.reactnativetruecaller;

import android.app.Activity;
import android.graphics.Color;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import com.truecaller.android.sdk.oAuth.TcOAuthData;
import com.truecaller.android.sdk.oAuth.TcSdk;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import defpackage.xf2;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TruecallerModule extends ReactContextBaseJavaModule implements LifecycleEventListener {
    private static final String MODULE_NAME = "TruecallerModule";
    private String codeVerifier;
    private Boolean isDarkMode;
    private s7 launcher;
    private final TcOAuthCallback oauthCallback;
    private final ReactApplicationContext reactContext;

    public TruecallerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.isDarkMode = null;
        this.oauthCallback = new o66(4, this);
        this.reactContext = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private TcSdkOptions buildSdkOptions(ReadableMap readableMap) {
        TcSdkOptions.Builder builder = new TcSdkOptions.Builder(this.reactContext, this.oauthCallback);
        if (readableMap.hasKey("buttonColor")) {
            builder.buttonColor(Color.parseColor(readableMap.getString("buttonColor")));
        }
        if (readableMap.hasKey("buttonTextColor")) {
            builder.buttonTextColor(Color.parseColor(readableMap.getString("buttonTextColor")));
        }
        if (readableMap.hasKey("buttonText")) {
            builder.ctaText(mapCtaText(readableMap.getString("buttonText")));
        }
        if (readableMap.hasKey("buttonShape")) {
            builder.buttonShapeOptions(mapButtonShape(readableMap.getString("buttonShape")));
        }
        if (readableMap.hasKey("footerButtonText")) {
            builder.footerType(mapFooterText(readableMap.getString("footerButtonText")));
        }
        if (readableMap.hasKey("consentHeading")) {
            builder.consentHeadingOption(mapConsentHeading(readableMap.getString("consentHeading")));
        }
        if (readableMap.hasKey("consentMode")) {
            builder.consentMode(mapConsentMode(readableMap.getString("consentMode")));
        }
        if (readableMap.hasKey("sdkOptions")) {
            builder.sdkOptions(mapSdkOptions(readableMap.getString("sdkOptions")));
        }
        return builder.build();
    }

    private void cleanUp() {
        TcSdk.clear();
        s7 s7Var = this.launcher;
        if (s7Var != null) {
            s7Var.b();
            this.launcher = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableMap createErrorMap(int i, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("errorCode", i);
        writableMapCreateMap.putString("errorMessage", str);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableMap createSuccessMap(TcOAuthData tcOAuthData) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("authorizationCode", tcOAuthData.getAuthorizationCode());
        writableMapCreateMap.putString("codeVerifier", this.codeVerifier);
        return writableMapCreateMap;
    }

    private void emitErrorEvent(String str) {
        emitEvent("TruecallerAndroidError", createErrorMap(0, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emitEvent(String str, WritableMap writableMap) {
        this.reactContext.runOnUiQueueThread(new cs(this, str, writableMap, 21));
    }

    private String generateCodeChallenge() {
        byte[] bArr = new byte[64];
        new SecureRandom().nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 11);
        strEncodeToString.getClass();
        this.codeVerifier = strEncodeToString;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset charsetForName = Charset.forName("US-ASCII");
            charsetForName.getClass();
            byte[] bytes = strEncodeToString.getBytes(charsetForName);
            bytes.getClass();
            messageDigest.update(bytes);
            return Base64.encodeToString(messageDigest.digest(), 11);
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private String generateOAuthState() {
        return new BigInteger(130, new SecureRandom()).toString(32);
    }

    private boolean isSystemDarkMode() {
        return (this.reactContext.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$emitEvent$1(String str, WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$registerLauncher$0(xf2 xf2Var, h7 h7Var) {
        try {
            TcSdk.getInstance().onActivityResultObtained(xf2Var, h7Var.x, h7Var.y);
        } catch (Exception e) {
            emitErrorEvent(e.getMessage());
        }
    }

    private int mapButtonShape(String str) {
        return "TRUECALLER_ANDROID_BUTTON_SHAPE_RECTANGLE".equals(str) ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER : IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
    }

    private int mapConsentHeading(String str) {
        str.getClass();
        switch (str) {
            case "TRUECALLER_ANDROID_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH":
                return 18;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_VERIFY_PROFILE_WITH":
                return 8;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_COMPLETE_ORDER_WITH":
                return 13;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_SIGN_UP_WITH":
                return 1;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_SIGN_IN_TO":
                return 2;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_GET_NEW_UPDATES_FROM":
                return 23;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_MANAGE_DETAILS_WITH":
                return 17;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP":
                return 19;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_SUBSCRIBE_TO":
                return 20;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_COMPLETE_BOOKING_WITH":
                return 15;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_GET_UPDATES_FROM":
                return 21;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_CHECKOUT_WITH":
                return 16;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_CONTINUE_WITH":
                return 12;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_VERIFY_NUMBER_WITH":
                return 3;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_VERIFY_WITH":
                return 7;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_REGISTER_WITH":
                return 4;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_GET_STARTED_WITH":
                return 5;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_VERIFY_PHONE_NO_WITH":
                return 10;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_CONTINUE_READING_ON":
                return 22;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_LOGIN_SIGNUP_WITH":
                return 24;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_PROCEED_WITH":
                return 6;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_VERIFY_YOUR_NO_WITH":
                return 11;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_VERIFY_YOUR_PROFILE_WITH":
                return 9;
            case "TRUECALLER_ANDROID_CONSENT_HEADING_PLACE_ORDER_WITH":
                return 14;
            default:
                return 0;
        }
    }

    private int mapConsentMode(String str) {
        return "TRUECALLER_ANDROID_CONSENT_MODE_POPUP".equals(str) ? 2048 : 4096;
    }

    private int mapCtaText(String str) {
        str.getClass();
        switch (str) {
            case "TRUECALLER_ANDROID_BUTTON_TEXT_PROCEED":
                return 0;
            case "TRUECALLER_ANDROID_BUTTON_TEXT_ACCEPT":
                return 2;
            case "TRUECALLER_ANDROID_BUTTON_TEXT_CONFIRM":
                return 3;
            default:
                return 1;
        }
    }

    private int mapFooterText(String str) {
        str.getClass();
        switch (str) {
            case "TRUECALLER_ANDROID_FOOTER_BUTTON_MANUALLY":
                return 8;
            case "TRUECALLER_ANDROID_FOOTER_BUTTON_LATER":
                return 16;
            case "TRUECALLER_ANDROID_FOOTER_BUTTON_ANOTHER_MOBILE_NUMBER":
                return 2;
            case "TRUECALLER_ANDROID_FOOTER_BUTTON_ANOTHER_METHOD":
                return 4;
            default:
                return 1;
        }
    }

    private int mapSdkOptions(String str) {
        return "TRUECALLER_ANDROID_SDK_OPTION_VERIFY_ALL_USERS".equals(str) ? 64 : 32;
    }

    private void registerLauncher(xf2 xf2Var) {
        this.launcher = xf2Var.F.c("truecaller_oauth", new k7(3), new m60(this, 22, xf2Var));
    }

    @ReactMethod
    public void clearSdk() {
        cleanUp();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    @ReactMethod
    public void initializeSdk(ReadableMap readableMap) {
        String string;
        try {
            this.isDarkMode = readableMap.hasKey("darkMode") ? Boolean.valueOf(readableMap.getBoolean("darkMode")) : null;
            TcSdk.init(buildSdkOptions(readableMap));
            if (!readableMap.hasKey("languageCode") || (string = readableMap.getString("languageCode")) == null || string.isEmpty()) {
                return;
            }
            TcSdk.getInstance().setLocale(new Locale(string));
        } catch (Exception e) {
            emitErrorEvent(e.getMessage());
        }
    }

    @ReactMethod
    public void isSdkUsable(Promise promise) {
        try {
            TcSdk tcSdk = TcSdk.getInstance();
            promise.resolve(Boolean.valueOf(tcSdk != null && tcSdk.isOAuthFlowUsable()));
        } catch (Exception e) {
            promise.reject("ERROR", e.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        cleanUp();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        Activity currentActivity = getCurrentActivity();
        if ((currentActivity instanceof xf2) && this.launcher == null) {
            registerLauncher((xf2) currentActivity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ReactMethod
    public void requestAuthorizationCode() {
        try {
            Activity currentActivity = getCurrentActivity();
            if (currentActivity == null) {
                emitErrorEvent("Current activity is null");
                return;
            }
            if (!(currentActivity instanceof xf2)) {
                emitErrorEvent("Current activity is not a FragmentActivity");
                return;
            }
            xf2 xf2Var = (xf2) currentActivity;
            if (this.launcher == null) {
                registerLauncher(xf2Var);
            }
            String strGenerateOAuthState = generateOAuthState();
            String strGenerateCodeChallenge = generateCodeChallenge();
            TcSdk.getInstance().setOAuthState(strGenerateOAuthState);
            TcSdk.getInstance().setOAuthScopes(new String[]{"profile", "phone", "email"});
            TcSdk.getInstance().setCodeChallenge(strGenerateCodeChallenge);
            Boolean bool = this.isDarkMode;
            TcSdk.getInstance().setTheme(bool != null ? bool.booleanValue() : isSystemDarkMode());
            TcSdk.getInstance().getAuthorizationCode(xf2Var, this.launcher);
        } catch (Exception e) {
            emitErrorEvent(e.getMessage());
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
