package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ky1 extends rr5 {
    public final /* synthetic */ ly1 A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(ly1 ly1Var) {
        super(1);
        this.A = ly1Var;
    }

    public final v5 L(int i) {
        return new v5(AccessibilityNodeInfo.obtain(this.A.q(i).a));
    }

    public final v5 M(int i) {
        ly1 ly1Var = this.A;
        int i2 = i == 2 ? ly1Var.k : ly1Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return L(i2);
    }

    public final boolean Q(int i, int i2, Bundle bundle) {
        int i3;
        ly1 ly1Var = this.A;
        View view = ly1Var.i;
        if (i == -1) {
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return ly1Var.w(i);
        }
        if (i2 == 2) {
            return ly1Var.j(i);
        }
        if (i2 != 64) {
            if (i2 != 128) {
                return ly1Var.s(i, i2);
            }
            if (ly1Var.k != i) {
                return false;
            }
            ly1Var.k = Integer.MIN_VALUE;
            view.invalidate();
            ly1Var.x(i, 65536);
            return true;
        }
        AccessibilityManager accessibilityManager = ly1Var.h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = ly1Var.k) == i) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            ly1Var.k = Integer.MIN_VALUE;
            view.invalidate();
            ly1Var.x(i3, 65536);
        }
        ly1Var.k = i;
        view.invalidate();
        ly1Var.x(i, 32768);
        return true;
    }
}
