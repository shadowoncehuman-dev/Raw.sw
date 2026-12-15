package com.swmansion.rnscreens.gamma.stack.header;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$Behavior;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/StackHeaderAppBarLayoutBehavior;", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StackHeaderAppBarLayoutBehavior extends AppBarLayout$Behavior {
    @Override // com.google.android.material.appbar.AppBarLayout$BaseBehavior
    /* JADX INFO: renamed from: C */
    public final void o(CoordinatorLayout coordinatorLayout, oe oeVar, View view, int i, int i2, int[] iArr, int i3) {
        oeVar.getClass();
        view.getClass();
        iArr.getClass();
        if (i2 < 0) {
            i2 = Math.max(i2, w());
        }
        super.o(coordinatorLayout, oeVar, view, i, i2, iArr, i3);
    }
}
