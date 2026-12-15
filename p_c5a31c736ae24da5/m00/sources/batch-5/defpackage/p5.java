package defpackage;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p5 {
    public static final p5 e = new p5(1, (String) null);
    public static final p5 f = new p5(2, (String) null);
    public static final p5 g;
    public static final p5 h;
    public static final p5 i;
    public static final p5 j;
    public static final p5 k;
    public static final p5 l;
    public static final p5 m;
    public static final p5 n;
    public static final p5 o;
    public final Object a;
    public final int b;
    public final Class c;
    public final f6 d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityActionA = null;
        new p5(4, (String) null);
        new p5(8, (String) null);
        g = new p5(16, (String) null);
        h = new p5(32, (String) null);
        new p5(64, (String) null);
        new p5(128, (String) null);
        new p5(256, y5.class);
        new p5(512, y5.class);
        new p5(1024, z5.class);
        new p5(2048, z5.class);
        i = new p5(4096, (String) null);
        j = new p5(8192, (String) null);
        new p5(16384, (String) null);
        new p5(32768, (String) null);
        new p5(65536, (String) null);
        new p5(131072, d6.class);
        k = new p5(262144, (String) null);
        l = new p5(524288, (String) null);
        m = new p5(1048576, (String) null);
        new p5(2097152, e6.class);
        new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, b6.class);
        n = new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        o = new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i2 = Build.VERSION.SDK_INT;
        new p5(i2 >= 29 ? g5.d() : null, R.id.accessibilityActionPageUp, null, null, null);
        new p5(i2 >= 29 ? g5.v() : null, R.id.accessibilityActionPageDown, null, null, null);
        new p5(i2 >= 29 ? g5.y() : null, R.id.accessibilityActionPageLeft, null, null, null);
        new p5(i2 >= 29 ? g5.A() : null, R.id.accessibilityActionPageRight, null, null, null);
        new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new p5(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, c6.class);
        new p5(i2 >= 26 ? a.g() : null, R.id.accessibilityActionMoveWindow, null, null, a6.class);
        new p5(i2 >= 28 ? l5.g() : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new p5(i2 >= 28 ? l5.y() : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new p5(i2 >= 30 ? m5.j() : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new p5(i2 >= 30 ? m5.v() : null, R.id.accessibilityActionImeEnter, null, null, null);
        new p5(i2 >= 32 ? n5.d() : null, R.id.accessibilityActionDragStart, null, null, null);
        new p5(i2 >= 32 ? n5.k() : null, R.id.accessibilityActionDragDrop, null, null, null);
        new p5(i2 >= 32 ? n5.m() : null, R.id.accessibilityActionDragCancel, null, null, null);
        new p5(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new p5(i2 >= 34 ? s5.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        int i3 = s60.a;
        if (i2 >= 36) {
            if ((i2 < 36 ? i2 * 100000 : Build.VERSION.SDK_INT_FULL) >= 3600001) {
                accessibilityActionA = u5.a();
            }
        }
        new p5(accessibilityActionA, R.id.ALT, null, null, null);
    }

    public p5(Object obj, int i2, CharSequence charSequence, f6 f6Var, Class cls) {
        this.b = i2;
        this.d = f6Var;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
        } else {
            this.a = obj;
        }
        this.c = cls;
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof p5)) {
            return false;
        }
        Object obj2 = ((p5) obj).a;
        Object obj3 = this.a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strE = v5.e(this.b);
        if (strE.equals("ACTION_UNKNOWN")) {
            Object obj = this.a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strE = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strE);
        return sb.toString();
    }

    public p5(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public p5(int i2, String str) {
        this(null, i2, str, null, null);
    }
}
