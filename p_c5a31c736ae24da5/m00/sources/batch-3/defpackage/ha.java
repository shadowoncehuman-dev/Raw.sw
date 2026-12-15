package defpackage;

import android.view.View;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerDetectorViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import com.swmansion.rnscreens.ScreenStackHeaderConfigViewManager;
import com.swmansion.rnscreens.ScreenStackHeaderSubviewManager;
import com.swmansion.rnscreens.ScreenStackViewManager;
import com.swmansion.rnscreens.ScreenViewManager;
import com.swmansion.rnscreens.SearchBarManager;
import com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetHostViewManager;
import com.swmansion.rnscreens.gamma.scrollviewmarker.ScrollViewMarkerViewManager;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigViewManager;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewViewManager;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenViewManager;
import com.swmansion.rnscreens.gamma.tabs.host.TabsHostViewManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenViewManager;
import com.swmansion.rnscreens.safearea.SafeAreaViewManager;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ha extends ko8 {
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha(BaseViewManager baseViewManager, int i) {
        super(baseViewManager);
        this.z = i;
    }

    private final void h1(View view, String str, Object obj) {
        byte b;
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        switch (str) {
            case "synchronousShadowStateUpdatesEnabled":
                b = 0;
                break;
            case "bottomScrollEdgeEffect":
                b = 1;
                break;
            case "homeIndicatorHidden":
                b = 2;
                break;
            case "topScrollEdgeEffect":
                b = 3;
                break;
            case "gestureEnabled":
                b = 4;
                break;
            case "leftScrollEdgeEffect":
                b = 5;
                break;
            case "hideKeyboardOnSwipe":
                b = 6;
                break;
            case "rightScrollEdgeEffect":
                b = 7;
                break;
            case "sheetCornerRadius":
                b = 8;
                break;
            case "navigationBarHidden":
                b = 9;
                break;
            case "statusBarTranslucent":
                b = 10;
                break;
            case "stackPresentation":
                b = 11;
                break;
            case "activityState":
                b = 12;
                break;
            case "statusBarColor":
                b = 13;
                break;
            case "statusBarStyle":
                b = 14;
                break;
            case "fullScreenSwipeShadowEnabled":
                b = 15;
                break;
            case "stackAnimation":
                b = 16;
                break;
            case "navigationBarColor":
                b = 17;
                break;
            case "screenId":
                b = 18;
                break;
            case "sheetInitialDetent":
                b = 19;
                break;
            case "sheetAllowedDetents":
                b = 20;
                break;
            case "replaceAnimation":
                b = 21;
                break;
            case "preventNativeDismiss":
                b = 22;
                break;
            case "iosOrientationInheritanceFixEnabled":
                b = 23;
                break;
            case "statusBarHidden":
                b = 24;
                break;
            case "fullScreenSwipeEnabled":
                b = 25;
                break;
            case "gestureResponseDistance":
                b = 26;
                break;
            case "screenOrientation":
                b = 27;
                break;
            case "sheetLargestUndimmedDetent":
                b = 28;
                break;
            case "transitionDuration":
                b = 29;
                break;
            case "sheetShouldOverflowTopInset":
                b = 30;
                break;
            case "swipeDirection":
                b = 31;
                break;
            case "customAnimationOnSwipe":
                b = 32;
                break;
            case "navigationBarTranslucent":
                b = 33;
                break;
            case "sheetElevation":
                b = 34;
                break;
            case "sheetDefaultResizeAnimationEnabled":
                b = 35;
                break;
            case "sheetGrabberVisible":
                b = 36;
                break;
            case "statusBarAnimation":
                b = 37;
                break;
            case "nativeBackButtonDismissalEnabled":
                b = 38;
                break;
            case "androidResetScreenShadowStateOnOrientationChangeEnabled":
                b = 39;
                break;
            case "sheetExpandsWhenScrolledToEdge":
                b = 40;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((ScreenViewManager) baseViewManager).setSynchronousShadowStateUpdatesEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((ScreenViewManager) baseViewManager).setBottomScrollEdgeEffect(view, (String) obj);
                break;
            case 2:
                ((ScreenViewManager) baseViewManager).setHomeIndicatorHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((ScreenViewManager) baseViewManager).setTopScrollEdgeEffect(view, (String) obj);
                break;
            case 4:
                ((ScreenViewManager) baseViewManager).setGestureEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 5:
                ((ScreenViewManager) baseViewManager).setLeftScrollEdgeEffect(view, (String) obj);
                break;
            case 6:
                ((ScreenViewManager) baseViewManager).setHideKeyboardOnSwipe(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((ScreenViewManager) baseViewManager).setRightScrollEdgeEffect(view, (String) obj);
                break;
            case 8:
                ((ScreenViewManager) baseViewManager).setSheetCornerRadius(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 9:
                ((ScreenViewManager) baseViewManager).setNavigationBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 10:
                ((ScreenViewManager) baseViewManager).setStatusBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((ScreenViewManager) baseViewManager).setStackPresentation(view, (String) obj);
                break;
            case 12:
                ((ScreenViewManager) baseViewManager).setActivityState(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                break;
            case 13:
                ((ScreenViewManager) baseViewManager).setStatusBarColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 14:
                ((ScreenViewManager) baseViewManager).setStatusBarStyle(view, obj != null ? (String) obj : null);
                break;
            case 15:
                ((ScreenViewManager) baseViewManager).setFullScreenSwipeShadowEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 16:
                ((ScreenViewManager) baseViewManager).setStackAnimation(view, (String) obj);
                break;
            case 17:
                ((ScreenViewManager) baseViewManager).setNavigationBarColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 18:
                ((ScreenViewManager) baseViewManager).setScreenId(view, obj == null ? "" : (String) obj);
                break;
            case 19:
                ((ScreenViewManager) baseViewManager).setSheetInitialDetent(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 20:
                ((ScreenViewManager) baseViewManager).setSheetAllowedDetents(view, (ReadableArray) obj);
                break;
            case 21:
                ((ScreenViewManager) baseViewManager).setReplaceAnimation(view, (String) obj);
                break;
            case 22:
                ((ScreenViewManager) baseViewManager).setPreventNativeDismiss(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 23:
                ((ScreenViewManager) baseViewManager).setIosOrientationInheritanceFixEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 24:
                ((ScreenViewManager) baseViewManager).setStatusBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 25:
                ((ScreenViewManager) baseViewManager).setFullScreenSwipeEnabled(view, (String) obj);
                break;
            case 26:
                ((ScreenViewManager) baseViewManager).setGestureResponseDistance(view, (ReadableMap) obj);
                break;
            case 27:
                ((ScreenViewManager) baseViewManager).setScreenOrientation(view, obj != null ? (String) obj : null);
                break;
            case 28:
                ((ScreenViewManager) baseViewManager).setSheetLargestUndimmedDetent(view, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case 29:
                ((ScreenViewManager) baseViewManager).setTransitionDuration(view, obj == null ? 500 : ((Double) obj).intValue());
                break;
            case 30:
                ((ScreenViewManager) baseViewManager).setSheetShouldOverflowTopInset(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((ScreenViewManager) baseViewManager).setSwipeDirection(view, (String) obj);
                break;
            case 32:
                ((ScreenViewManager) baseViewManager).setCustomAnimationOnSwipe(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 33:
                ((ScreenViewManager) baseViewManager).setNavigationBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 34:
                ((ScreenViewManager) baseViewManager).setSheetElevation(view, obj != null ? ((Double) obj).intValue() : 24);
                break;
            case 35:
                ((ScreenViewManager) baseViewManager).setSheetDefaultResizeAnimationEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 36:
                ((ScreenViewManager) baseViewManager).setSheetGrabberVisible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 37:
                ((ScreenViewManager) baseViewManager).setStatusBarAnimation(view, obj != null ? (String) obj : null);
                break;
            case 38:
                ((ScreenViewManager) baseViewManager).setNativeBackButtonDismissalEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 39:
                ((ScreenViewManager) baseViewManager).setAndroidResetScreenShadowStateOnOrientationChangeEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 40:
                ((ScreenViewManager) baseViewManager).setSheetExpandsWhenScrolledToEdge(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void i1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2035671681:
                if (str.equals("synchronousShadowStateUpdatesEnabled")) {
                    b = 0;
                }
                break;
            case -1941136198:
                if (str.equals("consumeLeftInset")) {
                    b = 1;
                }
                break;
            case -1829317469:
                if (str.equals("userInterfaceStyle")) {
                    b = 2;
                }
                break;
            case -1822687399:
                if (str.equals("translucent")) {
                    b = 3;
                }
                break;
            case -1799367701:
                if (str.equals("titleColor")) {
                    b = 4;
                }
                break;
            case -1795707688:
                if (str.equals("blurEffect")) {
                    b = 5;
                }
                break;
            case -1774658170:
                if (str.equals("largeTitleColor")) {
                    b = 6;
                }
                break;
            case -1715368693:
                if (str.equals("titleFontFamily")) {
                    b = 7;
                }
                break;
            case -1503810304:
                if (str.equals("disableBackButtonMenu")) {
                    b = 8;
                }
                break;
            case -1225100257:
                if (str.equals("titleFontWeight")) {
                    b = 9;
                }
                break;
            case -1217487446:
                if (str.equals("hidden")) {
                    b = 10;
                }
                break;
            case -1094575123:
                if (str.equals("largeTitleFontSize")) {
                    b = 11;
                }
                break;
            case -1093089076:
                if (str.equals("backButtonDisplayMode")) {
                    b = 12;
                }
                break;
            case -1063138943:
                if (str.equals("backTitleVisible")) {
                    b = 13;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    b = 14;
                }
                break;
            case -389245640:
                if (str.equals("largeTitleBackgroundColor")) {
                    b = 15;
                }
                break;
            case -360738525:
                if (str.equals("legacyTopInsetBehavior")) {
                    b = 16;
                }
                break;
            case -140063148:
                if (str.equals("backButtonInCustomView")) {
                    b = 17;
                }
                break;
            case -134815516:
                if (str.equals("consumeTopInset")) {
                    b = 18;
                }
                break;
            case 347216:
                if (str.equals("largeTitleFontFamily")) {
                    b = 19;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 20;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    b = 21;
                }
                break;
            case 183888321:
                if (str.equals("backTitleFontSize")) {
                    b = 22;
                }
                break;
            case 243070244:
                if (str.equals("backTitleFontFamily")) {
                    b = 23;
                }
                break;
            case 339462402:
                if (str.equals("hideShadow")) {
                    b = 24;
                }
                break;
            case 490615652:
                if (str.equals("largeTitleFontWeight")) {
                    b = 25;
                }
                break;
            case 946001674:
                if (str.equals("headerRightBarButtonItems")) {
                    b = 26;
                }
                break;
            case 1014803837:
                if (str.equals("consumeRightInset")) {
                    b = 27;
                }
                break;
            case 1038753243:
                if (str.equals("hideBackButton")) {
                    b = 28;
                }
                break;
            case 1249557231:
                if (str.equals("headerLeftBarButtonItems")) {
                    b = 29;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b = 30;
                }
                break;
            case 1324688817:
                if (str.equals("backTitle")) {
                    b = 31;
                }
                break;
            case 1467093014:
                if (str.equals("consumeBottomInset")) {
                    b = 32;
                }
                break;
            case 1518161768:
                if (str.equals("titleFontSize")) {
                    b = 33;
                }
                break;
            case 1564506303:
                if (str.equals("largeTitleHideShadow")) {
                    b = 34;
                }
                break;
            case 2029798365:
                if (str.equals("largeTitle")) {
                    b = 35;
                }
                break;
            case 2099541337:
                if (str.equals("topInsetEnabled")) {
                    b = 36;
                }
                break;
        }
        switch (b) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setSynchronousShadowStateUpdatesEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setConsumeLeftInset(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 2:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setUserInterfaceStyle(view, (String) obj);
                break;
            case 3:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTitleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBlurEffect(view, (String) obj);
                break;
            case 6:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 7:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setDisableBackButtonMenu(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 12:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackButtonDisplayMode(view, (String) obj);
                break;
            case 13:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackTitleVisible(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 14:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setDirection(view, (String) obj);
                break;
            case 15:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitleBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 16:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLegacyTopInsetBehavior(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 17:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackButtonInCustomView(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 18:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setConsumeTopInset(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 19:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 20:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 21:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 23:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackTitleFontFamily(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setHideShadow(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 25:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitleFontWeight(view, obj != null ? (String) obj : null);
                break;
            case 26:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setHeaderRightBarButtonItems(view, (ReadableArray) obj);
                break;
            case 27:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setConsumeRightInset(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 28:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setHideBackButton(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 29:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setHeaderLeftBarButtonItems(view, (ReadableArray) obj);
                break;
            case 30:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 31:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setBackTitle(view, obj != null ? (String) obj : null);
                break;
            case 32:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setConsumeBottomInset(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 33:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTitleFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 34:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitleHideShadow(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 35:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setLargeTitle(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 36:
                ((ScreenStackHeaderConfigViewManager) baseViewManager).setTopInsetEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void j1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1619312835:
                if (str.equals("hideNavigationBar")) {
                    b = 0;
                }
                break;
            case -1465798051:
                if (str.equals("headerIconColor")) {
                    b = 1;
                }
                break;
            case -1339545093:
                if (str.equals("autoCapitalize")) {
                    b = 2;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    b = 3;
                }
                break;
            case -336520619:
                if (str.equals("barTintColor")) {
                    b = 4;
                }
                break;
            case -256845969:
                if (str.equals("hintTextColor")) {
                    b = 5;
                }
                break;
            case -186579527:
                if (str.equals("hideWhenScrolling")) {
                    b = 6;
                }
                break;
            case -146361959:
                if (str.equals("cancelButtonText")) {
                    b = 7;
                }
                break;
            case -109380883:
                if (str.equals("disableBackButtonOverride")) {
                    b = 8;
                }
                break;
            case -39414888:
                if (str.equals("shouldShowHintSearchIcon")) {
                    b = 9;
                }
                break;
            case 598246771:
                if (str.equals("placeholder")) {
                    b = 10;
                }
                break;
            case 1327599912:
                if (str.equals("tintColor")) {
                    b = 11;
                }
                break;
            case 1399891586:
                if (str.equals("allowToolbarIntegration")) {
                    b = 12;
                }
                break;
            case 1584806451:
                if (str.equals("obscureBackground")) {
                    b = 13;
                }
                break;
            case 1638055017:
                if (str.equals("autoFocus")) {
                    b = 14;
                }
                break;
            case 1706976804:
                if (str.equals("inputType")) {
                    b = 15;
                }
                break;
            case 1792938725:
                if (str.equals("placement")) {
                    b = 16;
                }
                break;
        }
        switch (b) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((SearchBarManager) baseViewManager).setHideNavigationBar(view, (String) obj);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((SearchBarManager) baseViewManager).setHeaderIconColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 2:
                ((SearchBarManager) baseViewManager).setAutoCapitalize(view, (String) obj);
                break;
            case 3:
                ((SearchBarManager) baseViewManager).setTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 4:
                ((SearchBarManager) baseViewManager).setBarTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 5:
                ((SearchBarManager) baseViewManager).setHintTextColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 6:
                ((SearchBarManager) baseViewManager).setHideWhenScrolling(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 7:
                ((SearchBarManager) baseViewManager).setCancelButtonText(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((SearchBarManager) baseViewManager).setDisableBackButtonOverride(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((SearchBarManager) baseViewManager).setShouldShowHintSearchIcon(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 10:
                ((SearchBarManager) baseViewManager).setPlaceholder(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((SearchBarManager) baseViewManager).setTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 12:
                ((SearchBarManager) baseViewManager).setAllowToolbarIntegration(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 13:
                ((SearchBarManager) baseViewManager).setObscureBackground(view, (String) obj);
                break;
            case 14:
                ((SearchBarManager) baseViewManager).setAutoFocus(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 15:
                ((SearchBarManager) baseViewManager).setInputType(view, obj != null ? (String) obj : null);
                break;
            case 16:
                ((SearchBarManager) baseViewManager).setPlacement(view, (String) obj);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void k1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1726194350:
                if (str.equals("transparent")) {
                    b = 0;
                }
                break;
            case -1635632637:
                if (str.equals("backButtonHidden")) {
                    b = 1;
                }
                break;
            case -1351025853:
                if (str.equals("scrollFlagSnap")) {
                    b = 2;
                }
                break;
            case -1265371130:
                if (str.equals("scrollFlagScroll")) {
                    b = 3;
                }
                break;
            case -1217487446:
                if (str.equals("hidden")) {
                    b = 4;
                }
                break;
            case -1149435991:
                if (str.equals("backButtonDrawableIconResourceName")) {
                    b = 5;
                }
                break;
            case -1116497648:
                if (str.equals("scrollFlagExitUntilCollapsed")) {
                    b = 6;
                }
                break;
            case -638202514:
                if (str.equals("scrollFlagEnterAlways")) {
                    b = 7;
                }
                break;
            case -166071306:
                if (str.equals("backButtonTintColorNormal")) {
                    b = 8;
                }
                break;
            case 3575610:
                if (str.equals(NotificationsService.EVENT_TYPE_KEY)) {
                    b = 9;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    b = 10;
                }
                break;
            case 358792301:
                if (str.equals("toolbarMenuGroupDividerEnabled")) {
                    b = 11;
                }
                break;
            case 623064648:
                if (str.equals("backButtonTintColorFocused")) {
                    b = 12;
                }
                break;
            case 944955529:
                if (str.equals("scrollFlagEnterAlwaysCollapsed")) {
                    b = 13;
                }
                break;
            case 995841779:
                if (str.equals("backButtonTintColorPressed")) {
                    b = 14;
                }
                break;
            case 1783433897:
                if (str.equals("backButtonImageIconResource")) {
                    b = 15;
                }
                break;
            case 1815601018:
                if (str.equals("toolbarMenu")) {
                    b = 16;
                }
                break;
        }
        switch (b) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((StackHeaderConfigViewManager) baseViewManager).setTransparent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((StackHeaderConfigViewManager) baseViewManager).setBackButtonHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((StackHeaderConfigViewManager) baseViewManager).setScrollFlagSnap(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((StackHeaderConfigViewManager) baseViewManager).setScrollFlagScroll(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((StackHeaderConfigViewManager) baseViewManager).setHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((StackHeaderConfigViewManager) baseViewManager).setBackButtonDrawableIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((StackHeaderConfigViewManager) baseViewManager).setScrollFlagExitUntilCollapsed(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((StackHeaderConfigViewManager) baseViewManager).setScrollFlagEnterAlways(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 8:
                ((StackHeaderConfigViewManager) baseViewManager).setBackButtonTintColorNormal(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 9:
                ((StackHeaderConfigViewManager) baseViewManager).setType(view, (String) obj);
                break;
            case 10:
                ((StackHeaderConfigViewManager) baseViewManager).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 11:
                ((StackHeaderConfigViewManager) baseViewManager).setToolbarMenuGroupDividerEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 12:
                ((StackHeaderConfigViewManager) baseViewManager).setBackButtonTintColorFocused(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 13:
                ((StackHeaderConfigViewManager) baseViewManager).setScrollFlagEnterAlwaysCollapsed(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((StackHeaderConfigViewManager) baseViewManager).setBackButtonTintColorPressed(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 15:
                ((StackHeaderConfigViewManager) baseViewManager).setBackButtonImageIconResource(view, (ReadableMap) obj);
                break;
            case 16:
                ((StackHeaderConfigViewManager) baseViewManager).setToolbarMenu(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    private final void l1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        switch (str) {
            case "rejectStaleNavStateUpdates":
                ((TabsHostViewManager) baseViewManager).setRejectStaleNavStateUpdates(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "tabBarHidden":
                ((TabsHostViewManager) baseViewManager).setTabBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "nativeContainerBackgroundColor":
                ((TabsHostViewManager) baseViewManager).setNativeContainerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "tabBarRespectsIMEInsets":
                ((TabsHostViewManager) baseViewManager).setTabBarRespectsIMEInsets(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "colorScheme":
                ((TabsHostViewManager) baseViewManager).setColorScheme(view, (String) obj);
                break;
            case "navStateRequest":
                ((TabsHostViewManager) baseViewManager).setNavStateRequest(view, (ReadableMap) obj);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void m1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1952567218:
                if (str.equals("iconTinting")) {
                    b = 0;
                }
                break;
            case -1770963447:
                if (str.equals("specialEffects")) {
                    b = 1;
                }
                break;
            case -558395241:
                if (str.equals("tabBarItemAccessibilityLabel")) {
                    b = 2;
                }
                break;
            case -113697461:
                if (str.equals("selectedDrawableIconResourceName")) {
                    b = 3;
                }
                break;
            case -10721392:
                if (str.equals("drawableIconResourceName")) {
                    b = 4;
                }
                break;
            case 28389121:
                if (str.equals("standardAppearance")) {
                    b = 5;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    b = 6;
                }
                break;
            case 125075027:
                if (str.equals("screenKey")) {
                    b = 7;
                }
                break;
            case 432391859:
                if (str.equals("selectedIconTinting")) {
                    b = 8;
                }
                break;
            case 1072026510:
                if (str.equals("badgeValue")) {
                    b = 9;
                }
                break;
            case 1465115197:
                if (str.equals("preventNativeSelection")) {
                    b = 10;
                }
                break;
            case 1479286599:
                if (str.equals("selectedImageIconResource")) {
                    b = 11;
                }
                break;
            case 1577043198:
                if (str.equals("tabBarItemTestID")) {
                    b = 12;
                }
                break;
            case 2109188258:
                if (str.equals("imageIconResource")) {
                    b = 13;
                }
                break;
        }
        switch (b) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((TabsScreenViewManager) baseViewManager).setIconTinting(view, (String) obj);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ((TabsScreenViewManager) baseViewManager).setSpecialEffects(view, (ReadableMap) obj);
                break;
            case 2:
                ((TabsScreenViewManager) baseViewManager).setTabBarItemAccessibilityLabel(view, obj != null ? (String) obj : null);
                break;
            case 3:
                ((TabsScreenViewManager) baseViewManager).setSelectedDrawableIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((TabsScreenViewManager) baseViewManager).setDrawableIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((TabsScreenViewManager) baseViewManager).setStandardAppearance(view, (ReadableMap) obj);
                break;
            case 6:
                ((TabsScreenViewManager) baseViewManager).setTitle(view, obj != null ? (String) obj : null);
                break;
            case 7:
                ((TabsScreenViewManager) baseViewManager).setScreenKey(view, obj != null ? (String) obj : null);
                break;
            case 8:
                ((TabsScreenViewManager) baseViewManager).setSelectedIconTinting(view, (String) obj);
                break;
            case 9:
                ((TabsScreenViewManager) baseViewManager).setBadgeValue(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((TabsScreenViewManager) baseViewManager).setPreventNativeSelection(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((TabsScreenViewManager) baseViewManager).setSelectedImageIconResource(view, (ReadableMap) obj);
                break;
            case 12:
                ((TabsScreenViewManager) baseViewManager).setTabBarItemTestID(view, obj != null ? (String) obj : null);
                break;
            case 13:
                ((TabsScreenViewManager) baseViewManager).setImageIconResource(view, (ReadableMap) obj);
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void n1(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1274492040:
                if (str.equals("filter")) {
                    b = 0;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 1;
                }
                break;
            case -1081239615:
                if (str.equals("matrix")) {
                    b = 2;
                }
                break;
            case -993894751:
                if (str.equals("propList")) {
                    b = 3;
                }
                break;
            case -933864895:
                if (str.equals("markerEnd")) {
                    b = 4;
                }
                break;
            case -933857362:
                if (str.equals("markerMid")) {
                    b = 5;
                }
                break;
            case -891980232:
                if (str.equals("stroke")) {
                    b = 6;
                }
                break;
            case -729118945:
                if (str.equals("fillRule")) {
                    b = 7;
                }
                break;
            case -416535885:
                if (str.equals("strokeOpacity")) {
                    b = 8;
                }
                break;
            case -293492298:
                if (str.equals("pointerEvents")) {
                    b = 9;
                }
                break;
            case -53677816:
                if (str.equals("fillOpacity")) {
                    b = 10;
                }
                break;
            case -44578051:
                if (str.equals("strokeDashoffset")) {
                    b = 11;
                }
                break;
            case 114:
                if (str.equals("r")) {
                    b = 12;
                }
                break;
            case 3189:
                if (str.equals("cx")) {
                    b = 13;
                }
                break;
            case 3190:
                if (str.equals("cy")) {
                    b = 14;
                }
                break;
            case 3143043:
                if (str.equals("fill")) {
                    b = 15;
                }
                break;
            case 3344108:
                if (str.equals("mask")) {
                    b = 16;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 17;
                }
                break;
            case 78845486:
                if (str.equals("strokeMiterlimit")) {
                    b = 18;
                }
                break;
            case 94842723:
                if (str.equals("color")) {
                    b = 19;
                }
                break;
            case 104482996:
                if (str.equals("vectorEffect")) {
                    b = 20;
                }
                break;
            case 217109576:
                if (str.equals("markerStart")) {
                    b = 21;
                }
                break;
            case 401643183:
                if (str.equals("strokeDasharray")) {
                    b = 22;
                }
                break;
            case 917656469:
                if (str.equals("clipPath")) {
                    b = 23;
                }
                break;
            case 917735020:
                if (str.equals("clipRule")) {
                    b = 24;
                }
                break;
            case 1027575302:
                if (str.equals("strokeLinecap")) {
                    b = 25;
                }
                break;
            case 1671764162:
                if (str.equals("display")) {
                    b = 26;
                }
                break;
            case 1790285174:
                if (str.equals("strokeLinejoin")) {
                    b = 27;
                }
                break;
            case 1847674614:
                if (str.equals("responsible")) {
                    b = 28;
                }
                break;
            case 1924065902:
                if (str.equals("strokeWidth")) {
                    b = 29;
                }
                break;
        }
        switch (b) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((ak5) baseViewManager).setFilter(view, obj != null ? (String) obj : null);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                baseViewManager.setOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 2:
                ((ak5) baseViewManager).setMatrix(view, (ReadableArray) obj);
                break;
            case 3:
                ((ak5) baseViewManager).setPropList(view, (ReadableArray) obj);
                break;
            case 4:
                ((ak5) baseViewManager).setMarkerEnd(view, obj != null ? (String) obj : null);
                break;
            case 5:
                ((ak5) baseViewManager).setMarkerMid(view, obj != null ? (String) obj : null);
                break;
            case 6:
                ((ak5) baseViewManager).setStroke(view, new DynamicFromObject(obj));
                break;
            case 7:
                ((ak5) baseViewManager).setFillRule(view, obj != null ? ((Double) obj).intValue() : 1);
                break;
            case 8:
                ((ak5) baseViewManager).setStrokeOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 9:
                ((ak5) baseViewManager).setPointerEvents(view, obj != null ? (String) obj : null);
                break;
            case 10:
                ((ak5) baseViewManager).setFillOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 11:
                ((ak5) baseViewManager).setStrokeDashoffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 12:
                ((ak5) baseViewManager).setR(view, new DynamicFromObject(obj));
                break;
            case 13:
                ((ak5) baseViewManager).setCx(view, new DynamicFromObject(obj));
                break;
            case 14:
                ((ak5) baseViewManager).setCy(view, new DynamicFromObject(obj));
                break;
            case 15:
                ((ak5) baseViewManager).setFill(view, new DynamicFromObject(obj));
                break;
            case 16:
                ((ak5) baseViewManager).setMask(view, obj != null ? (String) obj : null);
                break;
            case 17:
                ((ak5) baseViewManager).setName(view, obj != null ? (String) obj : null);
                break;
            case 18:
                ((ak5) baseViewManager).setStrokeMiterlimit(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 19:
                ((ak5) baseViewManager).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case 20:
                ((ak5) baseViewManager).setVectorEffect(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 21:
                ((ak5) baseViewManager).setMarkerStart(view, obj != null ? (String) obj : null);
                break;
            case 22:
                ((ak5) baseViewManager).setStrokeDasharray(view, new DynamicFromObject(obj));
                break;
            case 23:
                ((ak5) baseViewManager).setClipPath(view, obj != null ? (String) obj : null);
                break;
            case 24:
                ((ak5) baseViewManager).setClipRule(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 25:
                ((ak5) baseViewManager).setStrokeLinecap(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 26:
                ((ak5) baseViewManager).setDisplay(view, obj != null ? (String) obj : null);
                break;
            case 27:
                ((ak5) baseViewManager).setStrokeLinejoin(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 28:
                ((ak5) baseViewManager).setResponsible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 29:
                ((ak5) baseViewManager).setStrokeWidth(view, new DynamicFromObject(obj));
                break;
            default:
                super.o0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public void o0(View view, String str, Object obj) {
        byte b = 14;
        byte b2 = 9;
        byte b3 = 8;
        byte b4 = 6;
        byte b5 = 5;
        byte b6 = 3;
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -2082382380:
                        b5 = !str.equals("statusBarBackgroundColor") ? (byte) -1 : (byte) 0;
                        break;
                    case -1233873500:
                        b5 = !str.equals("drawerBackgroundColor") ? (byte) -1 : (byte) 1;
                        break;
                    case -764307226:
                        b5 = !str.equals("keyboardDismissMode") ? (byte) -1 : (byte) 2;
                        break;
                    case 268251989:
                        b5 = !str.equals("drawerWidth") ? (byte) -1 : (byte) 3;
                        break;
                    case 695891258:
                        b5 = !str.equals("drawerPosition") ? (byte) -1 : (byte) 4;
                        break;
                    case 1857208703:
                        if (!str.equals("drawerLockMode")) {
                            b5 = -1;
                        }
                        break;
                    default:
                        b5 = -1;
                        break;
                }
                switch (b5) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((ReactDrawerLayoutManager) baseViewManager).setStatusBarBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((ReactDrawerLayoutManager) baseViewManager).setDrawerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 2:
                        ((ReactDrawerLayoutManager) baseViewManager).setKeyboardDismissMode(view, (String) obj);
                        break;
                    case 3:
                        ((ReactDrawerLayoutManager) baseViewManager).setDrawerWidth(view, obj != null ? Float.valueOf(((Double) obj).floatValue()) : null);
                        break;
                    case 4:
                        ((ReactDrawerLayoutManager) baseViewManager).setDrawerPosition(view, (String) obj);
                        break;
                    case 5:
                        ((ReactDrawerLayoutManager) baseViewManager).setDrawerLockMode(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                BaseViewManager baseViewManager2 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1001078227:
                        b4 = !str.equals("progress") ? (byte) -1 : (byte) 0;
                        break;
                    case -877170387:
                        b4 = !str.equals("testID") ? (byte) -1 : (byte) 1;
                        break;
                    case -676876213:
                        b4 = !str.equals("typeAttr") ? (byte) -1 : (byte) 2;
                        break;
                    case 94842723:
                        b4 = !str.equals("color") ? (byte) -1 : (byte) 3;
                        break;
                    case 633138363:
                        b4 = !str.equals("indeterminate") ? (byte) -1 : (byte) 4;
                        break;
                    case 1118509918:
                        b4 = !str.equals("animating") ? (byte) -1 : (byte) 5;
                        break;
                    case 1804741442:
                        if (!str.equals("styleAttr")) {
                            b4 = -1;
                        }
                        break;
                    default:
                        b4 = -1;
                        break;
                }
                switch (b4) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((ReactProgressBarViewManager) baseViewManager2).setProgress(view, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((ReactProgressBarViewManager) baseViewManager2).setTestID(view, obj == null ? "" : (String) obj);
                        break;
                    case 2:
                        ((ReactProgressBarViewManager) baseViewManager2).setTypeAttr(view, obj != null ? (String) obj : null);
                        break;
                    case 3:
                        ((ReactProgressBarViewManager) baseViewManager2).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 4:
                        ((ReactProgressBarViewManager) baseViewManager2).setIndeterminate(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 5:
                        ((ReactProgressBarViewManager) baseViewManager2).setAnimating(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 6:
                        ((ReactProgressBarViewManager) baseViewManager2).setStyleAttr(view, obj != null ? (String) obj : null);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 2:
                BaseViewManager baseViewManager3 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1609594047:
                        b5 = !str.equals("enabled") ? (byte) -1 : (byte) 0;
                        break;
                    case -1354842768:
                        b5 = !str.equals("colors") ? (byte) -1 : (byte) 1;
                        break;
                    case -885150488:
                        b5 = !str.equals("progressBackgroundColor") ? (byte) -1 : (byte) 2;
                        break;
                    case -416037467:
                        b5 = !str.equals("progressViewOffset") ? (byte) -1 : (byte) 3;
                        break;
                    case -321826009:
                        b5 = !str.equals("refreshing") ? (byte) -1 : (byte) 4;
                        break;
                    case 3530753:
                        if (!str.equals("size")) {
                            b5 = -1;
                        }
                        break;
                    default:
                        b5 = -1;
                        break;
                }
                switch (b5) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((SwipeRefreshLayoutManager) baseViewManager3).setEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((SwipeRefreshLayoutManager) baseViewManager3).setColors(view, (ReadableArray) obj);
                        break;
                    case 2:
                        ((SwipeRefreshLayoutManager) baseViewManager3).setProgressBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 3:
                        ((SwipeRefreshLayoutManager) baseViewManager3).setProgressViewOffset(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 4:
                        ((SwipeRefreshLayoutManager) baseViewManager3).setRefreshing(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 5:
                        ((SwipeRefreshLayoutManager) baseViewManager3).setSize(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 3:
                BaseViewManager baseViewManager4 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1742453971:
                        b3 = !str.equals("thumbColor") ? (byte) -1 : (byte) 0;
                        break;
                    case -1609594047:
                        b3 = !str.equals("enabled") ? (byte) -1 : (byte) 1;
                        break;
                    case -287374307:
                        b3 = !str.equals("trackTintColor") ? (byte) -1 : (byte) 2;
                        break;
                    case 3551:
                        b3 = !str.equals("on") ? (byte) -1 : (byte) 3;
                        break;
                    case 111972721:
                        b3 = !str.equals("value") ? (byte) -1 : (byte) 4;
                        break;
                    case 270940796:
                        b3 = !str.equals("disabled") ? (byte) -1 : (byte) 5;
                        break;
                    case 1084662482:
                        b3 = !str.equals("trackColorForFalse") ? (byte) -1 : (byte) 6;
                        break;
                    case 1912319986:
                        b3 = !str.equals("thumbTintColor") ? (byte) -1 : (byte) 7;
                        break;
                    case 2113632767:
                        if (!str.equals("trackColorForTrue")) {
                            b3 = -1;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((ReactSwitchManager) baseViewManager4).setThumbColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((ReactSwitchManager) baseViewManager4).setEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 2:
                        ((ReactSwitchManager) baseViewManager4).setTrackTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 3:
                        ((ReactSwitchManager) baseViewManager4).setOn(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 4:
                        ((ReactSwitchManager) baseViewManager4).setValue(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 5:
                        ((ReactSwitchManager) baseViewManager4).setDisabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 6:
                        ((ReactSwitchManager) baseViewManager4).setTrackColorForFalse(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 7:
                        ((ReactSwitchManager) baseViewManager4).setThumbTintColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 8:
                        ((ReactSwitchManager) baseViewManager4).setTrackColorForTrue(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 4:
            case 11:
            case 14:
            case 15:
            case 16:
            case 25:
            default:
                super.o0(view, str, obj);
                break;
            case 5:
                BaseViewManager baseViewManager5 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1931191604:
                        b = !str.equals("imageAssetsFolder") ? (byte) -1 : (byte) 0;
                        break;
                    case -1698420908:
                        b = !str.equals("sourceURL") ? (byte) -1 : (byte) 1;
                        break;
                    case -1620771041:
                        b = !str.equals("textFiltersIOS") ? (byte) -1 : (byte) 2;
                        break;
                    case -1574978155:
                        b = !str.equals("applyOpacityToLayersAndroid") ? (byte) -1 : (byte) 3;
                        break;
                    case -1111735389:
                        b = !str.equals("sourceJson") ? (byte) -1 : (byte) 4;
                        break;
                    case -1111633594:
                        b = !str.equals("sourceName") ? (byte) -1 : (byte) 5;
                        break;
                    case -1073046328:
                        b = !str.equals("cacheComposition") ? (byte) -1 : (byte) 6;
                        break;
                    case -1001078227:
                        b = !str.equals("progress") ? (byte) -1 : (byte) 7;
                        break;
                    case -413415295:
                        b = !str.equals("textFiltersAndroid") ? (byte) -1 : (byte) 8;
                        break;
                    case -204076609:
                        b = !str.equals("sourceDotLottieURI") ? (byte) -1 : (byte) 9;
                        break;
                    case 3327652:
                        b = !str.equals("loop") ? (byte) -1 : (byte) 10;
                        break;
                    case 95945896:
                        b = !str.equals("dummy") ? (byte) -1 : (byte) 11;
                        break;
                    case 109641799:
                        b = !str.equals("speed") ? (byte) -1 : (byte) 12;
                        break;
                    case 399078087:
                        b = !str.equals("hardwareAccelerationAndroid") ? (byte) -1 : (byte) 13;
                        break;
                    case 1192042876:
                        if (!str.equals("enableSafeModeAndroid")) {
                            b = -1;
                        }
                        break;
                    case 1193882713:
                        b = !str.equals("renderMode") ? (byte) -1 : (byte) 15;
                        break;
                    case 1410565912:
                        b = !str.equals("colorFilters") ? (byte) -1 : (byte) 16;
                        break;
                    case 1438608771:
                        b = !str.equals("autoPlay") ? (byte) -1 : (byte) 17;
                        break;
                    case 2049757303:
                        b = !str.equals("resizeMode") ? (byte) -1 : (byte) 18;
                        break;
                    case 2111299681:
                        b = !str.equals("enableMergePathsAndroidForKitKatAndAbove") ? (byte) -1 : (byte) 19;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((LottieAnimationViewManager) baseViewManager5).setImageAssetsFolder(view, obj != null ? (String) obj : null);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((LottieAnimationViewManager) baseViewManager5).setSourceURL(view, obj != null ? (String) obj : null);
                        break;
                    case 2:
                        ((LottieAnimationViewManager) baseViewManager5).setTextFiltersIOS(view, (ReadableArray) obj);
                        break;
                    case 3:
                        ((LottieAnimationViewManager) baseViewManager5).setApplyOpacityToLayersAndroid(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 4:
                        ((LottieAnimationViewManager) baseViewManager5).setSourceJson(view, obj != null ? (String) obj : null);
                        break;
                    case 5:
                        ((LottieAnimationViewManager) baseViewManager5).setSourceName(view, obj != null ? (String) obj : null);
                        break;
                    case 6:
                        ((LottieAnimationViewManager) baseViewManager5).setCacheComposition(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 7:
                        ((LottieAnimationViewManager) baseViewManager5).setProgress(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 8:
                        ((LottieAnimationViewManager) baseViewManager5).setTextFiltersAndroid(view, (ReadableArray) obj);
                        break;
                    case 9:
                        ((LottieAnimationViewManager) baseViewManager5).setSourceDotLottieURI(view, obj != null ? (String) obj : null);
                        break;
                    case 10:
                        ((LottieAnimationViewManager) baseViewManager5).setLoop(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 11:
                        ((LottieAnimationViewManager) baseViewManager5).setDummy(view, (ReadableMap) obj);
                        break;
                    case 12:
                        ((LottieAnimationViewManager) baseViewManager5).setSpeed(view, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                        break;
                    case 13:
                        ((LottieAnimationViewManager) baseViewManager5).setHardwareAccelerationAndroid(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 14:
                        ((LottieAnimationViewManager) baseViewManager5).setEnableSafeModeAndroid(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 15:
                        ((LottieAnimationViewManager) baseViewManager5).setRenderMode(view, obj != null ? (String) obj : null);
                        break;
                    case 16:
                        ((LottieAnimationViewManager) baseViewManager5).setColorFilters(view, (ReadableArray) obj);
                        break;
                    case 17:
                        ((LottieAnimationViewManager) baseViewManager5).setAutoPlay(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 18:
                        ((LottieAnimationViewManager) baseViewManager5).setResizeMode(view, obj != null ? (String) obj : null);
                        break;
                    case 19:
                        ((LottieAnimationViewManager) baseViewManager5).setEnableMergePathsAndroidForKitKatAndAbove(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 6:
                BaseViewManager baseViewManager6 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1851617609:
                        b2 = !str.equals("presentationStyle") ? (byte) -1 : (byte) 0;
                        break;
                    case -1850124175:
                        b2 = !str.equals("supportedOrientations") ? (byte) -1 : (byte) 1;
                        break;
                    case -1726194350:
                        b2 = !str.equals("transparent") ? (byte) -1 : (byte) 2;
                        break;
                    case -1618432855:
                        b2 = !str.equals(NotificationsService.IDENTIFIER_KEY) ? (byte) -1 : (byte) 3;
                        break;
                    case -1156137512:
                        b2 = !str.equals("statusBarTranslucent") ? (byte) -1 : (byte) 4;
                        break;
                    case -1112923708:
                        b2 = !str.equals("allowSwipeDismissal") ? (byte) -1 : (byte) 5;
                        break;
                    case 466743410:
                        b2 = !str.equals("visible") ? (byte) -1 : (byte) 6;
                        break;
                    case 1116050554:
                        b2 = !str.equals("navigationBarTranslucent") ? (byte) -1 : (byte) 7;
                        break;
                    case 1195991583:
                        b2 = !str.equals("hardwareAccelerated") ? (byte) -1 : (byte) 8;
                        break;
                    case 2031205598:
                        if (!str.equals("animationType")) {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((ReactModalHostManager) baseViewManager6).setPresentationStyle(view, (String) obj);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((ReactModalHostManager) baseViewManager6).setSupportedOrientations(view, (ReadableArray) obj);
                        break;
                    case 2:
                        ((ReactModalHostManager) baseViewManager6).setTransparent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 3:
                        ((ReactModalHostManager) baseViewManager6).setIdentifier(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case 4:
                        ((ReactModalHostManager) baseViewManager6).setStatusBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 5:
                        ((ReactModalHostManager) baseViewManager6).setAllowSwipeDismissal(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 6:
                        ((ReactModalHostManager) baseViewManager6).setVisible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 7:
                        ((ReactModalHostManager) baseViewManager6).setNavigationBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 8:
                        ((ReactModalHostManager) baseViewManager6).setHardwareAccelerated(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 9:
                        ((ReactModalHostManager) baseViewManager6).setAnimationType(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 7:
                BaseViewManager baseViewManager7 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -2014672109:
                        b = !str.equals("allowFileAccessFromFileURLs") ? (byte) -1 : (byte) 0;
                        break;
                    case -1843391113:
                        b = !str.equals("sharedCookiesEnabled") ? (byte) -1 : (byte) 1;
                        break;
                    case -1821622534:
                        b = !str.equals("allowsPictureInPictureMediaPlayback") ? (byte) -1 : (byte) 2;
                        break;
                    case -1737229888:
                        b = !str.equals("allowsProtectedMedia") ? (byte) -1 : (byte) 3;
                        break;
                    case -1725560121:
                        b = !str.equals("saveFormDataDisabled") ? (byte) -1 : (byte) 4;
                        break;
                    case -1714115364:
                        b = !str.equals("textInteractionEnabled") ? (byte) -1 : (byte) 5;
                        break;
                    case -1682637480:
                        b = !str.equals("paymentRequestEnabled") ? (byte) -1 : (byte) 6;
                        break;
                    case -1646494270:
                        b = !str.equals("injectedJavaScriptBeforeContentLoaded") ? (byte) -1 : (byte) 7;
                        break;
                    case -1642362548:
                        b = !str.equals("directionalLockEnabled") ? (byte) -1 : (byte) 8;
                        break;
                    case -1607633676:
                        b = !str.equals("javaScriptEnabled") ? (byte) -1 : (byte) 9;
                        break;
                    case -1562001507:
                        b = !str.equals("messagingEnabled") ? (byte) -1 : (byte) 10;
                        break;
                    case -1560813342:
                        b = !str.equals("indicatorStyle") ? (byte) -1 : (byte) 11;
                        break;
                    case -1555578679:
                        b = !str.equals("dataDetectorTypes") ? (byte) -1 : (byte) 12;
                        break;
                    case -1547082335:
                        b = !str.equals("menuItems") ? (byte) -1 : (byte) 13;
                        break;
                    case -1446785306:
                        if (!str.equals("removeIosKeyboardObserver")) {
                            b = -1;
                        }
                        break;
                    case -1423657812:
                        b = !str.equals("incognito") ? (byte) -1 : (byte) 15;
                        break;
                    case -1397361343:
                        b = !str.equals("allowingReadAccessToURL") ? (byte) -1 : (byte) 16;
                        break;
                    case -1321236988:
                        b = !str.equals("overScrollMode") ? (byte) -1 : (byte) 17;
                        break;
                    case -1151046732:
                        b = !str.equals("scrollEnabled") ? (byte) -1 : (byte) 18;
                        break;
                    case -1150480790:
                        b = !str.equals("keyboardDisplayRequiresUserAction") ? (byte) -1 : (byte) 19;
                        break;
                    case -1146673624:
                        b = !str.equals("domStorageEnabled") ? (byte) -1 : (byte) 20;
                        break;
                    case -1138577980:
                        b = !str.equals("allowsLinkPreview") ? (byte) -1 : (byte) 21;
                        break;
                    case -1009029441:
                        b = !str.equals("useSharedProcessPool") ? (byte) -1 : (byte) 22;
                        break;
                    case -1003454816:
                        b = !str.equals("textZoom") ? (byte) -1 : (byte) 23;
                        break;
                    case -922092170:
                        b = !str.equals("showsVerticalScrollIndicator") ? (byte) -1 : (byte) 24;
                        break;
                    case -906998080:
                        b = !str.equals("forceDarkOn") ? (byte) -1 : (byte) 25;
                        break;
                    case -800676066:
                        b = !str.equals("minimumFontSize") ? (byte) -1 : (byte) 26;
                        break;
                    case -735485938:
                        b = !str.equals("hideKeyboardAccessoryView") ? (byte) -1 : (byte) 27;
                        break;
                    case -728016272:
                        b = !str.equals("allowUniversalAccessFromFileURLs") ? (byte) -1 : (byte) 28;
                        break;
                    case -726941883:
                        b = !str.equals("mediaCapturePermissionGrantType") ? (byte) -1 : (byte) 29;
                        break;
                    case -600226341:
                        b = !str.equals("newSource") ? (byte) -1 : (byte) 30;
                        break;
                    case -572048675:
                        b = !str.equals("hasOnFileDownload") ? (byte) -1 : (byte) 31;
                        break;
                    case -553792443:
                        b = !str.equals("cacheMode") ? (byte) -1 : (byte) 32;
                        break;
                    case -502352363:
                        b = !str.equals("pagingEnabled") ? (byte) -1 : (byte) 33;
                        break;
                    case -389349956:
                        b = !str.equals("contentMode") ? (byte) -1 : (byte) 34;
                        break;
                    case -380199621:
                        b = !str.equals("messagingModuleName") ? (byte) -1 : (byte) 35;
                        break;
                    case -305041273:
                        b = !str.equals("hasOnOpenWindowEvent") ? (byte) -1 : (byte) 36;
                        break;
                    case -227577491:
                        b = !str.equals("javaScriptCanOpenWindowsAutomatically") ? (byte) -1 : (byte) 37;
                        break;
                    case -181845559:
                        b = !str.equals("setDisplayZoomControls") ? (byte) -1 : (byte) 38;
                        break;
                    case -128312874:
                        b = !str.equals("allowsFullscreenVideo") ? (byte) -1 : (byte) 39;
                        break;
                    case -127745027:
                        b = !str.equals("nestedScrollEnabled") ? (byte) -1 : (byte) 40;
                        break;
                    case -104290151:
                        b = !str.equals("injectedJavaScriptBeforeContentLoadedForMainFrameOnly") ? (byte) -1 : (byte) 41;
                        break;
                    case 70220358:
                        b = !str.equals("hasOnScroll") ? (byte) -1 : (byte) 42;
                        break;
                    case 70310635:
                        b = !str.equals("bounces") ? (byte) -1 : (byte) 43;
                        break;
                    case 97678726:
                        b = !str.equals("setSupportMultipleWindows") ? (byte) -1 : (byte) 44;
                        break;
                    case 138148216:
                        b = !str.equals("lackPermissionToDownloadMessage") ? (byte) -1 : (byte) 45;
                        break;
                    case 215255965:
                        b = !str.equals("injectedJavaScript") ? (byte) -1 : (byte) 46;
                        break;
                    case 226157789:
                        b = !str.equals("automaticallyAdjustContentInsets") ? (byte) -1 : (byte) 47;
                        break;
                    case 311430650:
                        b = !str.equals("userAgent") ? (byte) -1 : (byte) 48;
                        break;
                    case 368381276:
                        b = !str.equals("allowsInlineMediaPlayback") ? (byte) -1 : (byte) 49;
                        break;
                    case 397237599:
                        b = !str.equals("cacheEnabled") ? (byte) -1 : (byte) 50;
                        break;
                    case 441950324:
                        b = !str.equals("injectedJavaScriptForMainFrameOnly") ? (byte) -1 : (byte) 51;
                        break;
                    case 475851404:
                        b = !str.equals("webviewDebuggingEnabled") ? (byte) -1 : (byte) 52;
                        break;
                    case 496513340:
                        b = !str.equals("injectedJavaScriptObject") ? (byte) -1 : (byte) 53;
                        break;
                    case 590869196:
                        b = !str.equals("applicationNameForUserAgent") ? (byte) -1 : (byte) 54;
                        break;
                    case 760962753:
                        b = !str.equals("mixedContentMode") ? (byte) -1 : (byte) 55;
                        break;
                    case 811343908:
                        b = !str.equals("contentInset") ? (byte) -1 : (byte) 56;
                        break;
                    case 830951634:
                        b = !str.equals("allowsBackForwardNavigationGestures") ? (byte) -1 : (byte) 57;
                        break;
                    case 1076208106:
                        b = !str.equals("allowsAirPlayForMediaPlayback") ? (byte) -1 : (byte) 58;
                        break;
                    case 1138246185:
                        b = !str.equals("allowFileAccess") ? (byte) -1 : (byte) 59;
                        break;
                    case 1170796208:
                        b = !str.equals("limitsNavigationsToAppBoundDomains") ? (byte) -1 : (byte) 60;
                        break;
                    case 1177556938:
                        b = !str.equals("setBuiltInZoomControls") ? (byte) -1 : (byte) 61;
                        break;
                    case 1219945382:
                        b = !str.equals("pullToRefreshEnabled") ? (byte) -1 : (byte) 62;
                        break;
                    case 1244240887:
                        b = !str.equals("refreshControlLightMode") ? (byte) -1 : (byte) 63;
                        break;
                    case 1309684816:
                        b = !str.equals("fraudulentWebsiteWarningEnabled") ? (byte) -1 : (byte) 64;
                        break;
                    case 1344414299:
                        b = !str.equals("geolocationEnabled") ? (byte) -1 : (byte) 65;
                        break;
                    case 1359182925:
                        b = !str.equals("downloadingMessage") ? (byte) -1 : (byte) 66;
                        break;
                    case 1512859629:
                        b = !str.equals("basicAuthCredential") ? (byte) -1 : (byte) 67;
                        break;
                    case 1523258769:
                        b = !str.equals("enableApplePay") ? (byte) -1 : (byte) 68;
                        break;
                    case 1774874798:
                        b = !str.equals("mediaPlaybackRequiresUserAction") ? (byte) -1 : (byte) 69;
                        break;
                    case 1812525393:
                        b = !str.equals("thirdPartyCookiesEnabled") ? (byte) -1 : (byte) 70;
                        break;
                    case 1813472596:
                        b = !str.equals("autoManageStatusBarEnabled") ? (byte) -1 : (byte) 71;
                        break;
                    case 1850310268:
                        b = !str.equals("androidLayerType") ? (byte) -1 : (byte) 72;
                        break;
                    case 1868864108:
                        b = !str.equals("suppressMenuItems") ? (byte) -1 : (byte) 73;
                        break;
                    case 1915931784:
                        b = !str.equals("showsHorizontalScrollIndicator") ? (byte) -1 : (byte) 74;
                        break;
                    case 2074641374:
                        b = !str.equals("scalesPageToFit") ? (byte) -1 : (byte) 75;
                        break;
                    case 2129019807:
                        b = !str.equals("decelerationRate") ? (byte) -1 : (byte) 76;
                        break;
                    case 2146755107:
                        b = !str.equals("contentInsetAdjustmentBehavior") ? (byte) -1 : (byte) 77;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((RNCWebViewManager) baseViewManager7).setAllowFileAccessFromFileURLs(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((RNCWebViewManager) baseViewManager7).setSharedCookiesEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 2:
                        ((RNCWebViewManager) baseViewManager7).setAllowsPictureInPictureMediaPlayback(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 3:
                        ((RNCWebViewManager) baseViewManager7).setAllowsProtectedMedia(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 4:
                        ((RNCWebViewManager) baseViewManager7).setSaveFormDataDisabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 5:
                        ((RNCWebViewManager) baseViewManager7).setTextInteractionEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 6:
                        ((RNCWebViewManager) baseViewManager7).setPaymentRequestEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 7:
                        ((RNCWebViewManager) baseViewManager7).setInjectedJavaScriptBeforeContentLoaded(view, obj != null ? (String) obj : null);
                        break;
                    case 8:
                        ((RNCWebViewManager) baseViewManager7).setDirectionalLockEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 9:
                        ((RNCWebViewManager) baseViewManager7).setJavaScriptEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 10:
                        ((RNCWebViewManager) baseViewManager7).setMessagingEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 11:
                        ((RNCWebViewManager) baseViewManager7).setIndicatorStyle(view, (String) obj);
                        break;
                    case 12:
                        ((RNCWebViewManager) baseViewManager7).setDataDetectorTypes(view, (ReadableArray) obj);
                        break;
                    case 13:
                        ((RNCWebViewManager) baseViewManager7).setMenuItems(view, (ReadableArray) obj);
                        break;
                    case 14:
                        ((RNCWebViewManager) baseViewManager7).setRemoveIosKeyboardObserver(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 15:
                        ((RNCWebViewManager) baseViewManager7).setIncognito(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 16:
                        ((RNCWebViewManager) baseViewManager7).setAllowingReadAccessToURL(view, obj != null ? (String) obj : null);
                        break;
                    case 17:
                        ((RNCWebViewManager) baseViewManager7).setOverScrollMode(view, obj != null ? (String) obj : null);
                        break;
                    case 18:
                        ((RNCWebViewManager) baseViewManager7).setScrollEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 19:
                        ((RNCWebViewManager) baseViewManager7).setKeyboardDisplayRequiresUserAction(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 20:
                        ((RNCWebViewManager) baseViewManager7).setDomStorageEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 21:
                        ((RNCWebViewManager) baseViewManager7).setAllowsLinkPreview(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 22:
                        ((RNCWebViewManager) baseViewManager7).setUseSharedProcessPool(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 23:
                        ((RNCWebViewManager) baseViewManager7).setTextZoom(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case 24:
                        ((RNCWebViewManager) baseViewManager7).setShowsVerticalScrollIndicator(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 25:
                        ((RNCWebViewManager) baseViewManager7).setForceDarkOn(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 26:
                        ((RNCWebViewManager) baseViewManager7).setMinimumFontSize(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case 27:
                        ((RNCWebViewManager) baseViewManager7).setHideKeyboardAccessoryView(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 28:
                        ((RNCWebViewManager) baseViewManager7).setAllowUniversalAccessFromFileURLs(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 29:
                        ((RNCWebViewManager) baseViewManager7).setMediaCapturePermissionGrantType(view, (String) obj);
                        break;
                    case 30:
                        ((RNCWebViewManager) baseViewManager7).setNewSource(view, (ReadableMap) obj);
                        break;
                    case 31:
                        ((RNCWebViewManager) baseViewManager7).setHasOnFileDownload(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 32:
                        ((RNCWebViewManager) baseViewManager7).setCacheMode(view, (String) obj);
                        break;
                    case 33:
                        ((RNCWebViewManager) baseViewManager7).setPagingEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 34:
                        ((RNCWebViewManager) baseViewManager7).setContentMode(view, (String) obj);
                        break;
                    case 35:
                        ((RNCWebViewManager) baseViewManager7).setMessagingModuleName(view, obj != null ? (String) obj : null);
                        break;
                    case 36:
                        ((RNCWebViewManager) baseViewManager7).setHasOnOpenWindowEvent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 37:
                        ((RNCWebViewManager) baseViewManager7).setJavaScriptCanOpenWindowsAutomatically(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 38:
                        ((RNCWebViewManager) baseViewManager7).setSetDisplayZoomControls(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 39:
                        ((RNCWebViewManager) baseViewManager7).setAllowsFullscreenVideo(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 40:
                        ((RNCWebViewManager) baseViewManager7).setNestedScrollEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 41:
                        ((RNCWebViewManager) baseViewManager7).setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 42:
                        ((RNCWebViewManager) baseViewManager7).setHasOnScroll(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 43:
                        ((RNCWebViewManager) baseViewManager7).setBounces(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 44:
                        ((RNCWebViewManager) baseViewManager7).setSetSupportMultipleWindows(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 45:
                        ((RNCWebViewManager) baseViewManager7).setLackPermissionToDownloadMessage(view, obj != null ? (String) obj : null);
                        break;
                    case 46:
                        ((RNCWebViewManager) baseViewManager7).setInjectedJavaScript(view, obj != null ? (String) obj : null);
                        break;
                    case 47:
                        ((RNCWebViewManager) baseViewManager7).setAutomaticallyAdjustContentInsets(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 48:
                        ((RNCWebViewManager) baseViewManager7).setUserAgent(view, obj != null ? (String) obj : null);
                        break;
                    case 49:
                        ((RNCWebViewManager) baseViewManager7).setAllowsInlineMediaPlayback(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 50:
                        ((RNCWebViewManager) baseViewManager7).setCacheEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 51:
                        ((RNCWebViewManager) baseViewManager7).setInjectedJavaScriptForMainFrameOnly(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 52:
                        ((RNCWebViewManager) baseViewManager7).setWebviewDebuggingEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 53:
                        ((RNCWebViewManager) baseViewManager7).setInjectedJavaScriptObject(view, obj != null ? (String) obj : null);
                        break;
                    case 54:
                        ((RNCWebViewManager) baseViewManager7).setApplicationNameForUserAgent(view, obj != null ? (String) obj : null);
                        break;
                    case 55:
                        ((RNCWebViewManager) baseViewManager7).setMixedContentMode(view, (String) obj);
                        break;
                    case 56:
                        ((RNCWebViewManager) baseViewManager7).setContentInset(view, (ReadableMap) obj);
                        break;
                    case 57:
                        ((RNCWebViewManager) baseViewManager7).setAllowsBackForwardNavigationGestures(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 58:
                        ((RNCWebViewManager) baseViewManager7).setAllowsAirPlayForMediaPlayback(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 59:
                        ((RNCWebViewManager) baseViewManager7).setAllowFileAccess(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 60:
                        ((RNCWebViewManager) baseViewManager7).setLimitsNavigationsToAppBoundDomains(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 61:
                        ((RNCWebViewManager) baseViewManager7).setSetBuiltInZoomControls(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 62:
                        ((RNCWebViewManager) baseViewManager7).setPullToRefreshEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 63:
                        ((RNCWebViewManager) baseViewManager7).setRefreshControlLightMode(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 64:
                        ((RNCWebViewManager) baseViewManager7).setFraudulentWebsiteWarningEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 65:
                        ((RNCWebViewManager) baseViewManager7).setGeolocationEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 66:
                        ((RNCWebViewManager) baseViewManager7).setDownloadingMessage(view, obj != null ? (String) obj : null);
                        break;
                    case 67:
                        ((RNCWebViewManager) baseViewManager7).setBasicAuthCredential(view, (ReadableMap) obj);
                        break;
                    case 68:
                        ((RNCWebViewManager) baseViewManager7).setEnableApplePay(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 69:
                        ((RNCWebViewManager) baseViewManager7).setMediaPlaybackRequiresUserAction(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 70:
                        ((RNCWebViewManager) baseViewManager7).setThirdPartyCookiesEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 71:
                        ((RNCWebViewManager) baseViewManager7).setAutoManageStatusBarEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 72:
                        ((RNCWebViewManager) baseViewManager7).setAndroidLayerType(view, (String) obj);
                        break;
                    case 73:
                        ((RNCWebViewManager) baseViewManager7).setSuppressMenuItems(view, (ReadableArray) obj);
                        break;
                    case 74:
                        ((RNCWebViewManager) baseViewManager7).setShowsHorizontalScrollIndicator(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 75:
                        ((RNCWebViewManager) baseViewManager7).setScalesPageToFit(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 76:
                        ((RNCWebViewManager) baseViewManager7).setDecelerationRate(view, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                        break;
                    case 77:
                        ((RNCWebViewManager) baseViewManager7).setContentInsetAdjustmentBehavior(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 8:
                BaseViewManager baseViewManager8 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -2143114526:
                        b = !str.equals("rippleRadius") ? (byte) -1 : (byte) 0;
                        break;
                    case -1989576717:
                        b = !str.equals("borderRightColor") ? (byte) -1 : (byte) 1;
                        break;
                    case -1971292586:
                        b = !str.equals("borderRightWidth") ? (byte) -1 : (byte) 2;
                        break;
                    case -1852182793:
                        b = !str.equals("underlayColor") ? (byte) -1 : (byte) 3;
                        break;
                    case -1609594047:
                        b = !str.equals("enabled") ? (byte) -1 : (byte) 4;
                        break;
                    case -1537566178:
                        b = !str.equals("defaultUnderlayOpacity") ? (byte) -1 : (byte) 5;
                        break;
                    case -1470826662:
                        b = !str.equals("borderTopColor") ? (byte) -1 : (byte) 6;
                        break;
                    case -1452542531:
                        b = !str.equals("borderTopWidth") ? (byte) -1 : (byte) 7;
                        break;
                    case -1308858324:
                        b = !str.equals("borderBottomColor") ? (byte) -1 : (byte) 8;
                        break;
                    case -1290574193:
                        b = !str.equals("borderBottomWidth") ? (byte) -1 : (byte) 9;
                        break;
                    case -1228066334:
                        b = !str.equals("borderTopLeftRadius") ? (byte) -1 : (byte) 10;
                        break;
                    case -1122140597:
                        b = !str.equals("borderTopStartRadius") ? (byte) -1 : (byte) 11;
                        break;
                    case -1062924828:
                        b = !str.equals("activeScale") ? (byte) -1 : (byte) 12;
                        break;
                    case -867333731:
                        b = !str.equals("borderBottomStartRadius") ? (byte) -1 : (byte) 13;
                        break;
                    case -775297261:
                        if (!str.equals("rippleColor")) {
                            b = -1;
                        }
                        break;
                    case -661847159:
                        b = !str.equals("defaultScale") ? (byte) -1 : (byte) 15;
                        break;
                    case -604257113:
                        b = !str.equals("moduleId") ? (byte) -1 : (byte) 16;
                        break;
                    case -493736902:
                        b = !str.equals("hoverAnimationOutDuration") ? (byte) -1 : (byte) 17;
                        break;
                    case -483490364:
                        b = !str.equals("borderTopEndRadius") ? (byte) -1 : (byte) 18;
                        break;
                    case -342936101:
                        b = !str.equals("longPressDuration") ? (byte) -1 : (byte) 19;
                        break;
                    case -293492298:
                        b = !str.equals("pointerEvents") ? (byte) -1 : (byte) 20;
                        break;
                    case -267466335:
                        b = !str.equals("hoverAnimationInDuration") ? (byte) -1 : (byte) 21;
                        break;
                    case -242276144:
                        b = !str.equals("borderLeftColor") ? (byte) -1 : (byte) 22;
                        break;
                    case -223992013:
                        b = !str.equals("borderLeftWidth") ? (byte) -1 : (byte) 23;
                        break;
                    case -223134121:
                        b = !str.equals("borderStartEndRadius") ? (byte) -1 : (byte) 24;
                        break;
                    case -148030058:
                        b = !str.equals("borderBottomEndRadius") ? (byte) -1 : (byte) 25;
                        break;
                    case -81595965:
                        b = !str.equals("hoverUnderlayOpacity") ? (byte) -1 : (byte) 26;
                        break;
                    case -27894242:
                        b = !str.equals("borderStartStartRadius") ? (byte) -1 : (byte) 27;
                        break;
                    case -20631490:
                        b = !str.equals("cancelOnLeave") ? (byte) -1 : (byte) 28;
                        break;
                    case 223338454:
                        b = !str.equals("gestureTestID") ? (byte) -1 : (byte) 29;
                        break;
                    case 258651502:
                        b = !str.equals("hoverScale") ? (byte) -1 : (byte) 30;
                        break;
                    case 306963138:
                        b = !str.equals("borderBlockStartColor") ? (byte) -1 : (byte) 31;
                        break;
                    case 333432965:
                        b = !str.equals("borderTopRightRadius") ? (byte) -1 : (byte) 32;
                        break;
                    case 503327965:
                        b = !str.equals("hasLongPressHandler") ? (byte) -1 : (byte) 33;
                        break;
                    case 529642498:
                        b = !str.equals("overflow") ? (byte) -1 : (byte) 34;
                        break;
                    case 572861231:
                        b = !str.equals("hoverOpacity") ? (byte) -1 : (byte) 35;
                        break;
                    case 580512033:
                        b = !str.equals("tapAnimationOutDuration") ? (byte) -1 : (byte) 36;
                        break;
                    case 581268560:
                        b = !str.equals("borderBottomLeftRadius") ? (byte) -1 : (byte) 37;
                        break;
                    case 588239831:
                        b = !str.equals("borderBottomRightRadius") ? (byte) -1 : (byte) 38;
                        break;
                    case 608819877:
                        b = !str.equals("longPressAnimationOutDuration") ? (byte) -1 : (byte) 39;
                        break;
                    case 682907300:
                        b = !str.equals("gestureHitSlop") ? (byte) -1 : (byte) 40;
                        break;
                    case 684610594:
                        b = !str.equals("borderBlockColor") ? (byte) -1 : (byte) 41;
                        break;
                    case 716811961:
                        b = !str.equals("activeUnderlayOpacity") ? (byte) -1 : (byte) 42;
                        break;
                    case 722830999:
                        b = !str.equals("borderColor") ? (byte) -1 : (byte) 43;
                        break;
                    case 736910986:
                        b = !str.equals("defaultOpacity") ? (byte) -1 : (byte) 44;
                        break;
                    case 737768677:
                        b = !str.equals("borderStyle") ? (byte) -1 : (byte) 45;
                        break;
                    case 741115130:
                        b = !str.equals("borderWidth") ? (byte) -1 : (byte) 46;
                        break;
                    case 762983977:
                        b = !str.equals("borderBlockEndColor") ? (byte) -1 : (byte) 47;
                        break;
                    case 910681861:
                        b = !str.equals("borderEndStartRadius") ? (byte) -1 : (byte) 48;
                        break;
                    case 1220735892:
                        b = !str.equals("borderEndColor") ? (byte) -1 : (byte) 49;
                        break;
                    case 1239020023:
                        b = !str.equals("borderEndWidth") ? (byte) -1 : (byte) 50;
                        break;
                    case 1349188574:
                        b = !str.equals("borderRadius") ? (byte) -1 : (byte) 51;
                        break;
                    case 1387411372:
                        b = !str.equals("touchSoundDisabled") ? (byte) -1 : (byte) 52;
                        break;
                    case 1429754842:
                        b = !str.equals("tapAnimationInDuration") ? (byte) -1 : (byte) 53;
                        break;
                    case 1667773924:
                        b = !str.equals("needsOffscreenAlphaCompositing") ? (byte) -1 : (byte) 54;
                        break;
                    case 1686617758:
                        b = !str.equals("exclusive") ? (byte) -1 : (byte) 55;
                        break;
                    case 1735382270:
                        b = !str.equals("borderEndEndRadius") ? (byte) -1 : (byte) 56;
                        break;
                    case 1825644485:
                        b = !str.equals("borderless") ? (byte) -1 : (byte) 57;
                        break;
                    case 1848327717:
                        b = !str.equals("activeOpacity") ? (byte) -1 : (byte) 58;
                        break;
                    case 1984457027:
                        b = !str.equals("foreground") ? (byte) -1 : (byte) 59;
                        break;
                    case 1988375536:
                        b = !str.equals("handlerTag") ? (byte) -1 : (byte) 60;
                        break;
                    case 2119889261:
                        b = !str.equals("borderStartColor") ? (byte) -1 : (byte) 61;
                        break;
                    case 2138173392:
                        b = !str.equals("borderStartWidth") ? (byte) -1 : (byte) 62;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setRippleRadius(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderRightColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 2:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderRightWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 3:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setUnderlayColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 4:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 5:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setDefaultUnderlayOpacity(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 6:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderTopColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 7:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderTopWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 8:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBottomColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 9:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBottomWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 10:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderTopLeftRadius(view, new DynamicFromObject(obj));
                        break;
                    case 11:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderTopStartRadius(view, new DynamicFromObject(obj));
                        break;
                    case 12:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setActiveScale(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case 13:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBottomStartRadius(view, new DynamicFromObject(obj));
                        break;
                    case 14:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setRippleColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 15:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setDefaultScale(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case 16:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setModuleId(view, obj != null ? ((Double) obj).intValue() : -1);
                        break;
                    case 17:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHoverAnimationOutDuration(view, obj != null ? ((Double) obj).intValue() : 100);
                        break;
                    case 18:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderTopEndRadius(view, new DynamicFromObject(obj));
                        break;
                    case 19:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setLongPressDuration(view, obj != null ? ((Double) obj).intValue() : -1);
                        break;
                    case 20:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setPointerEvents(view, (String) obj);
                        break;
                    case 21:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHoverAnimationInDuration(view, obj != null ? ((Double) obj).intValue() : 50);
                        break;
                    case 22:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderLeftColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 23:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderLeftWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 24:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderStartEndRadius(view, new DynamicFromObject(obj));
                        break;
                    case 25:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBottomEndRadius(view, new DynamicFromObject(obj));
                        break;
                    case 26:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHoverUnderlayOpacity(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                        break;
                    case 27:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderStartStartRadius(view, new DynamicFromObject(obj));
                        break;
                    case 28:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setCancelOnLeave(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 29:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setGestureTestID(view, obj != null ? (String) obj : null);
                        break;
                    case 30:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHoverScale(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                        break;
                    case 31:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBlockStartColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 32:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderTopRightRadius(view, new DynamicFromObject(obj));
                        break;
                    case 33:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHasLongPressHandler(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 34:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setOverflow(view, obj == null ? "visible" : (String) obj);
                        break;
                    case 35:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHoverOpacity(view, obj != null ? ((Double) obj).floatValue() : -1.0f);
                        break;
                    case 36:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setTapAnimationOutDuration(view, obj != null ? ((Double) obj).intValue() : 100);
                        break;
                    case 37:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBottomLeftRadius(view, new DynamicFromObject(obj));
                        break;
                    case 38:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBottomRightRadius(view, new DynamicFromObject(obj));
                        break;
                    case 39:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setLongPressAnimationOutDuration(view, obj != null ? ((Double) obj).intValue() : -1);
                        break;
                    case 40:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setGestureHitSlop(view, (ReadableMap) obj);
                        break;
                    case 41:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBlockColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 42:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setActiveUnderlayOpacity(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 43:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 44:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setDefaultOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case 45:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderStyle(view, obj == null ? "solid" : (String) obj);
                        break;
                    case 46:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 47:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderBlockEndColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 48:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderEndStartRadius(view, new DynamicFromObject(obj));
                        break;
                    case 49:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderEndColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 50:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderEndWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    case 51:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderRadius(view, new DynamicFromObject(obj));
                        break;
                    case 52:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setTouchSoundDisabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 53:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setTapAnimationInDuration(view, obj != null ? ((Double) obj).intValue() : 50);
                        break;
                    case 54:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setNeedsOffscreenAlphaCompositing(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 55:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setExclusive(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 56:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderEndEndRadius(view, new DynamicFromObject(obj));
                        break;
                    case 57:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderless(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 58:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setActiveOpacity(view, obj != null ? ((Double) obj).floatValue() : 1.0f);
                        break;
                    case 59:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setForeground(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 60:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setHandlerTag(view, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                        break;
                    case 61:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderStartColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 62:
                        ((RNGestureHandlerButtonViewManager) baseViewManager8).setBorderStartWidth(view, obj != null ? ((Double) obj).floatValue() : 0.0f);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 9:
                BaseViewManager baseViewManager9 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -604257113:
                        b6 = !str.equals("moduleId") ? (byte) -1 : (byte) 0;
                        break;
                    case -293492298:
                        b6 = !str.equals("pointerEvents") ? (byte) -1 : (byte) 1;
                        break;
                    case 1374660138:
                        b6 = !str.equals("virtualChildren") ? (byte) -1 : (byte) 2;
                        break;
                    case 1510099587:
                        if (!str.equals("handlerTags")) {
                            b6 = -1;
                        }
                        break;
                    default:
                        b6 = -1;
                        break;
                }
                switch (b6) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((RNGestureHandlerDetectorViewManager) baseViewManager9).setModuleId(view, obj != null ? ((Double) obj).intValue() : -1);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((RNGestureHandlerDetectorViewManager) baseViewManager9).setPointerEvents(view, (String) obj);
                        break;
                    case 2:
                        ((RNGestureHandlerDetectorViewManager) baseViewManager9).setVirtualChildren(view, (ReadableArray) obj);
                        break;
                    case 3:
                        ((RNGestureHandlerDetectorViewManager) baseViewManager9).setHandlerTags(view, (ReadableArray) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 10:
                BaseViewManager baseViewManager10 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                if (str.equals("moduleId")) {
                    ((RNGestureHandlerRootViewManager) baseViewManager10).setModuleId(view, obj != null ? ((Double) obj).intValue() : -1);
                } else if (!str.equals("unstable_forceActive")) {
                    super.o0(view, str, obj);
                } else {
                    ((RNGestureHandlerRootViewManager) baseViewManager10).setUnstable_forceActive(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                }
                break;
            case 12:
                BaseViewManager baseViewManager11 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1887691039:
                        b3 = !str.equals("largestUndimmedDetentIndex") ? (byte) -1 : (byte) 0;
                        break;
                    case -1180237164:
                        b3 = !str.equals("isOpen") ? (byte) -1 : (byte) 1;
                        break;
                    case -582508952:
                        b3 = !str.equals("preferredCornerRadius") ? (byte) -1 : (byte) 2;
                        break;
                    case -166356101:
                        b3 = !str.equals("preventNativeDismiss") ? (byte) -1 : (byte) 3;
                        break;
                    case 490025029:
                        b3 = !str.equals("prefersScrollingExpandsWhenScrolledToEdge") ? (byte) -1 : (byte) 4;
                        break;
                    case 595595083:
                        b3 = !str.equals("nativeContainerBackgroundColor") ? (byte) -1 : (byte) 5;
                        break;
                    case 1275407218:
                        b3 = !str.equals("prefersGrabberVisible") ? (byte) -1 : (byte) 6;
                        break;
                    case 1557845883:
                        b3 = !str.equals("detents") ? (byte) -1 : (byte) 7;
                        break;
                    case 1699490262:
                        if (!str.equals("initialDetentIndex")) {
                            b3 = -1;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((FormSheetHostViewManager) baseViewManager11).setLargestUndimmedDetentIndex(view, obj != null ? ((Double) obj).intValue() : -1);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((FormSheetHostViewManager) baseViewManager11).setIsOpen(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 2:
                        ((FormSheetHostViewManager) baseViewManager11).setPreferredCornerRadius(view, obj == null ? -1.0f : ((Double) obj).floatValue());
                        break;
                    case 3:
                        ((FormSheetHostViewManager) baseViewManager11).setPreventNativeDismiss(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 4:
                        ((FormSheetHostViewManager) baseViewManager11).setPrefersScrollingExpandsWhenScrolledToEdge(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case 5:
                        ((FormSheetHostViewManager) baseViewManager11).setNativeContainerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                        break;
                    case 6:
                        ((FormSheetHostViewManager) baseViewManager11).setPrefersGrabberVisible(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case 7:
                        ((FormSheetHostViewManager) baseViewManager11).setDetents(view, (ReadableArray) obj);
                        break;
                    case 8:
                        ((FormSheetHostViewManager) baseViewManager11).setInitialDetentIndex(view, obj != null ? ((Double) obj).intValue() : 0);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 13:
                BaseViewManager baseViewManager12 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                if (str.equals("insetType")) {
                    ((SafeAreaViewManager) baseViewManager12).setInsetType(view, (String) obj);
                } else if (!str.equals("edges")) {
                    super.o0(view, str, obj);
                } else {
                    ((SafeAreaViewManager) baseViewManager12).setEdges(view, (ReadableMap) obj);
                }
                break;
            case 17:
                h1(view, str, obj);
                break;
            case 18:
                i1(view, str, obj);
                break;
            case 19:
                BaseViewManager baseViewManager13 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -2035671681:
                        b6 = !str.equals("synchronousShadowStateUpdatesEnabled") ? (byte) -1 : (byte) 0;
                        break;
                    case -2748714:
                        b6 = !str.equals("visibilityPriority") ? (byte) -1 : (byte) 1;
                        break;
                    case 3575610:
                        b6 = !str.equals(NotificationsService.EVENT_TYPE_KEY) ? (byte) -1 : (byte) 2;
                        break;
                    case 144077060:
                        if (!str.equals("hidesSharedBackground")) {
                            b6 = -1;
                        }
                        break;
                    default:
                        b6 = -1;
                        break;
                }
                switch (b6) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((ScreenStackHeaderSubviewManager) baseViewManager13).setSynchronousShadowStateUpdatesEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((ScreenStackHeaderSubviewManager) baseViewManager13).setVisibilityPriority(view, (String) obj);
                        break;
                    case 2:
                        ((ScreenStackHeaderSubviewManager) baseViewManager13).setType(view, (String) obj);
                        break;
                    case 3:
                        ((ScreenStackHeaderSubviewManager) baseViewManager13).setHidesSharedBackground(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 20:
                str.getClass();
                if (!str.equals("nativeContainerBackgroundColor")) {
                    super.o0(view, str, obj);
                } else {
                    ((ScreenStackViewManager) ((BaseViewManager) ((ko8) this).y)).setNativeContainerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                }
                break;
            case 21:
                BaseViewManager baseViewManager14 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1991728986:
                        b6 = !str.equals("bottomScrollEdgeEffect") ? (byte) -1 : (byte) 0;
                        break;
                    case -1871891504:
                        b6 = !str.equals("topScrollEdgeEffect") ? (byte) -1 : (byte) 1;
                        break;
                    case -1791070590:
                        b6 = !str.equals("leftScrollEdgeEffect") ? (byte) -1 : (byte) 2;
                        break;
                    case -1628518761:
                        if (!str.equals("rightScrollEdgeEffect")) {
                            b6 = -1;
                        }
                        break;
                    default:
                        b6 = -1;
                        break;
                }
                switch (b6) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((ScrollViewMarkerViewManager) baseViewManager14).setBottomScrollEdgeEffect(view, (String) obj);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((ScrollViewMarkerViewManager) baseViewManager14).setTopScrollEdgeEffect(view, (String) obj);
                        break;
                    case 2:
                        ((ScrollViewMarkerViewManager) baseViewManager14).setLeftScrollEdgeEffect(view, (String) obj);
                        break;
                    case 3:
                        ((ScrollViewMarkerViewManager) baseViewManager14).setRightScrollEdgeEffect(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 22:
                j1(view, str, obj);
                break;
            case 23:
                k1(view, str, obj);
                break;
            case 24:
                BaseViewManager baseViewManager15 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                if (str.equals(NotificationsService.EVENT_TYPE_KEY)) {
                    ((StackHeaderSubviewViewManager) baseViewManager15).setType(view, (String) obj);
                } else if (!str.equals("collapseMode")) {
                    super.o0(view, str, obj);
                } else {
                    ((StackHeaderSubviewViewManager) baseViewManager15).setCollapseMode(view, (String) obj);
                }
                break;
            case 26:
                BaseViewManager baseViewManager16 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str) {
                    case "preventNativeDismiss":
                        ((StackScreenViewManager) baseViewManager16).setPreventNativeDismiss(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                        break;
                    case "screenKey":
                        ((StackScreenViewManager) baseViewManager16).setScreenKey(view, obj != null ? (String) obj : null);
                        break;
                    case "activityMode":
                        ((StackScreenViewManager) baseViewManager16).setActivityMode(view, (String) obj);
                        break;
                    default:
                        super.o0(view, str, obj);
                        break;
                }
                break;
            case 27:
                l1(view, str, obj);
                break;
            case 28:
                m1(view, str, obj);
                break;
            case 29:
                n1(view, str, obj);
                break;
        }
    }

    public void y(View view, String str, ReadableArray readableArray) {
        byte b = 5;
        switch (this.z) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                BaseViewManager baseViewManager = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                if (str.equals("closeDrawer")) {
                    ((ReactDrawerLayoutManager) baseViewManager).closeDrawer(view);
                    break;
                } else if (str.equals("openDrawer")) {
                    ((ReactDrawerLayoutManager) baseViewManager).openDrawer(view);
                    break;
                }
                break;
            case 2:
                str.getClass();
                if (str.equals("setNativeRefreshing")) {
                    ((SwipeRefreshLayoutManager) ((BaseViewManager) ((ko8) this).y)).setNativeRefreshing(view, readableArray.getBoolean(0));
                    break;
                }
                break;
            case 3:
                str.getClass();
                if (str.equals("setNativeValue")) {
                    ((ReactSwitchManager) ((BaseViewManager) ((ko8) this).y)).setNativeValue(view, readableArray.getBoolean(0));
                    break;
                }
                break;
            case 4:
                BaseViewManager baseViewManager2 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str) {
                    case "clearElementsHighlights":
                        ((DebuggingOverlayManager) baseViewManager2).clearElementsHighlights(view);
                        break;
                    case "highlightTraceUpdates":
                        ((DebuggingOverlayManager) baseViewManager2).highlightTraceUpdates(view, readableArray.getArray(0));
                        break;
                    case "highlightElements":
                        ((DebuggingOverlayManager) baseViewManager2).highlightElements(view, readableArray.getArray(0));
                        break;
                }
                break;
            case 5:
                BaseViewManager baseViewManager3 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str) {
                    case "resume":
                        ((LottieAnimationViewManager) baseViewManager3).resume(view);
                        break;
                    case "play":
                        ((LottieAnimationViewManager) baseViewManager3).play(view, readableArray.getInt(0), readableArray.getInt(1));
                        break;
                    case "pause":
                        ((LottieAnimationViewManager) baseViewManager3).pause(view);
                        break;
                    case "reset":
                        ((LottieAnimationViewManager) baseViewManager3).reset(view);
                        break;
                }
                break;
            case 7:
                BaseViewManager baseViewManager4 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1241591313:
                        b = !str.equals("goBack") ? (byte) -1 : (byte) 0;
                        break;
                    case -948122918:
                        b = !str.equals("stopLoading") ? (byte) -1 : (byte) 1;
                        break;
                    case -934641255:
                        b = !str.equals("reload") ? (byte) -1 : (byte) 2;
                        break;
                    case -759238347:
                        b = !str.equals("clearCache") ? (byte) -1 : (byte) 3;
                        break;
                    case -318289731:
                        b = !str.equals("goForward") ? (byte) -1 : (byte) 4;
                        break;
                    case -265032709:
                        if (!str.equals("clearFormData")) {
                            b = -1;
                        }
                        break;
                    case 336631465:
                        b = !str.equals("loadUrl") ? (byte) -1 : (byte) 6;
                        break;
                    case 903120263:
                        b = !str.equals("clearHistory") ? (byte) -1 : (byte) 7;
                        break;
                    case 1280029577:
                        b = !str.equals("requestFocus") ? (byte) -1 : (byte) 8;
                        break;
                    case 1490029383:
                        b = !str.equals("postMessage") ? (byte) -1 : (byte) 9;
                        break;
                    case 2104576510:
                        b = !str.equals("injectJavaScript") ? (byte) -1 : (byte) 10;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((RNCWebViewManager) baseViewManager4).goBack(view);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((RNCWebViewManager) baseViewManager4).stopLoading(view);
                        break;
                    case 2:
                        ((RNCWebViewManager) baseViewManager4).reload(view);
                        break;
                    case 3:
                        ((RNCWebViewManager) baseViewManager4).clearCache(view, readableArray.getBoolean(0));
                        break;
                    case 4:
                        ((RNCWebViewManager) baseViewManager4).goForward(view);
                        break;
                    case 5:
                        ((RNCWebViewManager) baseViewManager4).clearFormData(view);
                        break;
                    case 6:
                        ((RNCWebViewManager) baseViewManager4).loadUrl(view, readableArray.getString(0));
                        break;
                    case 7:
                        ((RNCWebViewManager) baseViewManager4).clearHistory(view);
                        break;
                    case 8:
                        ((RNCWebViewManager) baseViewManager4).requestFocus(view);
                        break;
                    case 9:
                        ((RNCWebViewManager) baseViewManager4).postMessage(view, readableArray.getString(0));
                        break;
                    case 10:
                        ((RNCWebViewManager) baseViewManager4).injectJavaScript(view, readableArray.getString(0));
                        break;
                }
                break;
            case 22:
                BaseViewManager baseViewManager5 = (BaseViewManager) ((ko8) this).y;
                str.getClass();
                switch (str.hashCode()) {
                    case -1833485118:
                        b = !str.equals("cancelSearch") ? (byte) -1 : (byte) 0;
                        break;
                    case -1270906598:
                        b = !str.equals("clearText") ? (byte) -1 : (byte) 1;
                        break;
                    case -664358976:
                        b = !str.equals("toggleCancelButton") ? (byte) -1 : (byte) 2;
                        break;
                    case 3027047:
                        b = !str.equals("blur") ? (byte) -1 : (byte) 3;
                        break;
                    case 97604824:
                        b = !str.equals("focus") ? (byte) -1 : (byte) 4;
                        break;
                    case 1984984239:
                        if (!str.equals("setText")) {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case NotificationsService.SUCCESS_CODE /* 0 */:
                        ((SearchBarManager) baseViewManager5).cancelSearch(view);
                        break;
                    case NotificationsService.ERROR_CODE /* 1 */:
                        ((SearchBarManager) baseViewManager5).clearText(view);
                        break;
                    case 2:
                        ((SearchBarManager) baseViewManager5).toggleCancelButton(view, readableArray.getBoolean(0));
                        break;
                    case 3:
                        ((SearchBarManager) baseViewManager5).blur(view);
                        break;
                    case 4:
                        ((SearchBarManager) baseViewManager5).focus(view);
                        break;
                    case 5:
                        ((SearchBarManager) baseViewManager5).setText(view, readableArray.getString(0));
                        break;
                }
                break;
            case 23:
                str.getClass();
                if (str.equals("updateToolbarMenuElements")) {
                    ((StackHeaderConfigViewManager) ((BaseViewManager) ((ko8) this).y)).updateToolbarMenuElements(view, readableArray.getArray(0));
                    break;
                }
                break;
            default:
                super.y(view, str, readableArray);
                break;
        }
    }
}
