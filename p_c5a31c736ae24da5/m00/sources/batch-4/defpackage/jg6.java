package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jg6 extends uu5 {
    public boolean x;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        lg6 lg6Var;
        View childAt;
        super.onAttachedToWindow();
        if (this.x) {
            return;
        }
        int i = 0;
        while (true) {
            lg6Var = null;
            if (i >= getChildCount()) {
                childAt = null;
                break;
            }
            int i2 = i + 1;
            childAt = getChildAt(i);
            if (childAt == null) {
                a66.a();
                return;
            } else if ((childAt instanceof ScrollView) || (childAt instanceof NestedScrollView)) {
                break;
            } else {
                i = i2;
            }
        }
        if (childAt == null) {
            a66.m("[RNScreens] Failed to find supported type of ScrollView in children of ScrollViewMarker");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) childAt;
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof lg6) {
                lg6Var = (lg6) parent;
                break;
            }
        }
        if (lg6Var != null) {
            lg6Var.a(this, viewGroup);
        }
        this.x = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.x = false;
        super.onDetachedFromWindow();
    }
}
