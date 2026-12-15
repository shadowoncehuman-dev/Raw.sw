package com.swmansion.reanimated.keyboard;

import kotlin.Function;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class KeyboardAnimationManager$subscribeForKeyboardUpdates$keyboardAnimationCallback$1 implements NotifyAboutKeyboardChangeFunction, lk2 {
    final /* synthetic */ KeyboardAnimationManager $tmp0;

    public KeyboardAnimationManager$subscribeForKeyboardUpdates$keyboardAnimationCallback$1(KeyboardAnimationManager keyboardAnimationManager) {
        this.$tmp0 = keyboardAnimationManager;
    }

    @Override // com.swmansion.reanimated.keyboard.NotifyAboutKeyboardChangeFunction
    public final void call() {
        this.$tmp0.notifyAboutKeyboardChange();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof NotifyAboutKeyboardChangeFunction) && (obj instanceof lk2)) {
            return t73.d(getFunctionDelegate(), ((lk2) obj).getFunctionDelegate());
        }
        return false;
    }

    public final Function getFunctionDelegate() {
        return new yk2(0, this.$tmp0, KeyboardAnimationManager.class, "notifyAboutKeyboardChange", "notifyAboutKeyboardChange()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
