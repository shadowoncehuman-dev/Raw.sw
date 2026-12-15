package com.swmansion.reanimated.keyboard;

import defpackage.e38;
import defpackage.f38;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006 "}, d2 = {"Lcom/swmansion/reanimated/keyboard/KeyboardAnimationCallback;", "Lf38;", "Lcom/swmansion/reanimated/keyboard/Keyboard;", "mKeyboard", "Lcom/swmansion/reanimated/keyboard/NotifyAboutKeyboardChangeFunction;", "mNotifyAboutKeyboardChange", "", "mIsNavigationBarTranslucent", "<init>", "(Lcom/swmansion/reanimated/keyboard/Keyboard;Lcom/swmansion/reanimated/keyboard/NotifyAboutKeyboardChangeFunction;Z)V", "Lm38;", "animation", "isKeyboardAnimation", "(Lm38;)Z", "Le38;", "bounds", "onStart", "(Lm38;Le38;)Le38;", "Lh48;", "insets", "", "runningAnimations", "onProgress", "(Lh48;Ljava/util/List;)Lh48;",
    "", "onEnd", "(Lm38;)V", "Lcom/swmansion/reanimated/keyboard/Keyboard;", "Lcom/swmansion/reanimated/keyboard/NotifyAboutKeyboardChangeFunction;", "Z", "mPendingStartDispatch", "Companion", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KeyboardAnimationCallback extends f38 {
    private final boolean mIsNavigationBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;
    private boolean mPendingStartDispatch;
    private static final int CONTENT_TYPE_MASK = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardAnimationCallback(Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction, boolean z) {
        super(1);
        keyboard.getClass();
        notifyAboutKeyboardChangeFunction.getClass();
        this.mKeyboard = keyboard;
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.mIsNavigationBarTranslucent = z;
    }

    private final boolean isKeyboardAnimation(m38 animation) {
        return (animation.a.d() & CONTENT_TYPE_MASK) != 0;
    }

    @Override // defpackage.f38
    public void onEnd(m38 animation) {
        animation.getClass();
        if (isKeyboardAnimation(animation)) {
            if (this.mPendingStartDispatch) {
                this.mNotifyAboutKeyboardChange.call();
            }
            this.mPendingStartDispatch = false;
            this.mKeyboard.onAnimationEnd();
            this.mNotifyAboutKeyboardChange.call();
        }
    }

    @Override // defpackage.f38
    public h48 onProgress(h48 insets, List<m38> runningAnimations) {
        insets.getClass();
        runningAnimations.getClass();
        Iterator<m38> it = runningAnimations.iterator();
        while (it.hasNext()) {
            if (isKeyboardAnimation(it.next())) {
                this.mPendingStartDispatch = false;
                this.mKeyboard.updateHeight(insets, this.mIsNavigationBarTranslucent);
                this.mNotifyAboutKeyboardChange.call();
                break;
            }
        }
        return insets;
    }

    @Override // defpackage.f38
    public e38 onStart(m38 animation, e38 bounds) {
        animation.getClass();
        bounds.getClass();
        if (!isKeyboardAnimation(animation)) {
            return bounds;
        }
        this.mKeyboard.onAnimationStart();
        this.mPendingStartDispatch = true;
        return bounds;
    }
}
