package com.swmansion.reanimated.keyboard;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.reanimated.pseudoSelectors.ExtraWindowObserverBridge;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010'\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0010¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0016\u0010.\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00102\u001a\u0002018\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"},
    d2 = {"Lcom/swmansion/reanimated/keyboard/WindowsInsetsManager;", "", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "mReactContext", "Lcom/swmansion/reanimated/keyboard/Keyboard;", "mKeyboard", "Lcom/swmansion/reanimated/keyboard/NotifyAboutKeyboardChangeFunction;", "mNotifyAboutKeyboardChange", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/swmansion/reanimated/keyboard/Keyboard;Lcom/swmansion/reanimated/keyboard/NotifyAboutKeyboardChangeFunction;)V", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "", "decorFitsSystemWindow", "", "updateWindowDecor", "(Z)V", "Landroid/view/View;", "view", "Lh48;", "insets", "onApplyWindowInsetsListener", "(Landroid/view/View;Lh48;)Lh48;", "setWindowInsets", "(Lh48;)V", "", "paddingTop", "paddingBottom", "updateInsets", "(II)V", "Landroid/widget/FrameLayout$LayoutParams;", "getLayoutParams", "(II)Landroid/widget/FrameLayout$LayoutParams;", "Lcom/swmansion/reanimated/keyboard/KeyboardAnimationCallback;", "keyboardAnimationCallback", "isStatusBarTranslucent", "isNavigationBarTranslucent", "startObservingChanges", "(Lcom/swmansion/reanimated/keyboard/KeyboardAnimationCallback;ZZ)V", "stopObservingChanges", "()V", "Ljava/lang/ref/WeakReference;", "Lcom/swmansion/reanimated/keyboard/Keyboard;", "Lcom/swmansion/reanimated/keyboard/NotifyAboutKeyboardChangeFunction;", "mIsStatusBarTranslucent", "Z", "mIsNavigationBarTranslucent", "", "missingContextErrorMsg", "Ljava/lang/String;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WindowsInsetsManager {
    private boolean mIsNavigationBarTranslucent;
    private boolean mIsStatusBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;
    private final WeakReference<ReactApplicationContext> mReactContext;
    private final String missingContextErrorMsg;

    public WindowsInsetsManager(WeakReference<ReactApplicationContext> weakReference, Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction) {
        weakReference.getClass();
        keyboard.getClass();
        notifyAboutKeyboardChangeFunction.getClass();
        this.mReactContext = weakReference;
        this.mKeyboard = keyboard;
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.missingContextErrorMsg = "Unable to get reference to react activity";
    }

    private final Activity getCurrentActivity() {
        ReactApplicationContext reactApplicationContext = this.mReactContext.get();
        if (reactApplicationContext != null) {
            return reactApplicationContext.getCurrentActivity();
        }
        return null;
    }

    private final FrameLayout.LayoutParams getLayoutParams(int paddingTop, int paddingBottom) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (this.mIsStatusBarTranslucent) {
            paddingTop = 0;
        }
        if (this.mIsNavigationBarTranslucent) {
            paddingBottom = 0;
        }
        layoutParams.setMargins(0, paddingTop, 0, paddingBottom);
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h48 onApplyWindowInsetsListener(View view, h48 insets) {
        h48 h48VarK = nw7.k(view, insets);
        if (this.mKeyboard.getMState() == KeyboardState.OPEN) {
            this.mKeyboard.updateHeight(insets, this.mIsNavigationBarTranslucent);
            this.mNotifyAboutKeyboardChange.call();
        }
        setWindowInsets(h48VarK);
        return h48VarK;
    }

    private final void setWindowInsets(h48 insets) {
        updateInsets(insets.a.h(519).b, insets.a.h(519).d);
    }

    private final void updateInsets(int paddingTop, int paddingBottom) {
        new Handler(Looper.getMainLooper()).post(new x50(this, paddingTop, paddingBottom, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateInsets$lambda$1(WindowsInsetsManager windowsInsetsManager, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = windowsInsetsManager.getLayoutParams(i, i2);
        Activity currentActivity = windowsInsetsManager.getCurrentActivity();
        if (currentActivity == null) {
            Log.e(ExtraWindowObserverBridge.TAG, windowsInsetsManager.missingContextErrorMsg);
        } else {
            currentActivity.getWindow().getDecorView().findViewById(R.id.action_bar_root).setLayoutParams(layoutParams);
        }
    }

    private final void updateWindowDecor(boolean decorFitsSystemWindow) {
        new Handler(Looper.getMainLooper()).post(new ir(this, decorFitsSystemWindow, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWindowDecor$lambda$0(WindowsInsetsManager windowsInsetsManager, boolean z) {
        Activity currentActivity = windowsInsetsManager.getCurrentActivity();
        if (currentActivity == null) {
            Log.e(ExtraWindowObserverBridge.TAG, windowsInsetsManager.missingContextErrorMsg);
        } else {
            zj4.D(currentActivity.getWindow(), z);
        }
    }

    public final void startObservingChanges(KeyboardAnimationCallback keyboardAnimationCallback, boolean isStatusBarTranslucent, boolean isNavigationBarTranslucent) {
        keyboardAnimationCallback.getClass();
        this.mIsStatusBarTranslucent = isStatusBarTranslucent;
        this.mIsNavigationBarTranslucent = isNavigationBarTranslucent;
        updateWindowDecor(false);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            Log.e(ExtraWindowObserverBridge.TAG, this.missingContextErrorMsg);
            return;
        }
        View decorView = currentActivity.getWindow().getDecorView();
        decorView.getClass();
        oy1 oy1Var = new oy1(7, this);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(decorView, oy1Var);
        nw7.r(decorView, keyboardAnimationCallback);
    }

    public final void stopObservingChanges() {
        updateWindowDecor((this.mIsStatusBarTranslucent || this.mIsNavigationBarTranslucent) ? false : true);
        updateInsets(0, 0);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            Log.e(ExtraWindowObserverBridge.TAG, this.missingContextErrorMsg);
            return;
        }
        View decorView = currentActivity.getWindow().getDecorView();
        decorView.getClass();
        nw7.r(decorView, null);
        fw7.c(decorView, null);
    }
}
