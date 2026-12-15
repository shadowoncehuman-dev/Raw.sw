package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hm1 extends f5 {
    public final /* synthetic */ int d;

    public /* synthetic */ hm1(int i) {
        this.d = i;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 4:
                super.c(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
                break;
            case 5:
                view.getClass();
                accessibilityEvent.getClass();
                super.c(view, accessibilityEvent);
                Object tag = view.getTag(R.id.accessibility_role);
                if (tag instanceof lm5) {
                    lm5.x.getClass();
                    accessibilityEvent.setClassName(de4.q((lm5) tag));
                }
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    public final void d(v5 v5Var, View view) {
        int scrollRange;
        int i = this.d;
        View.AccessibilityDelegate accessibilityDelegate = ((f5) this).a;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                WeakHashMap weakHashMap = nw7.a;
                if (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) {
                    accessibilityNodeInfo.setParent(null);
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                AccessibilityNodeInfo accessibilityNodeInfo2 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCollectionInfo(null);
                break;
            case 2:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v5Var.a);
                v5Var.p(false);
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo3 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                accessibilityNodeInfo3.setCollectionInfo(null);
                break;
            case 4:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v5Var.a);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                v5Var.j(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    v5Var.p(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        v5Var.b(p5.j);
                        v5Var.b(p5.n);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        v5Var.b(p5.i);
                        v5Var.b(p5.o);
                    }
                    break;
                }
                break;
            case 5:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v5Var.a);
                lm5.x.getClass();
                lm5 lm5VarN = de4.n(view);
                if (lm5VarN != null) {
                    v5Var.j(de4.q(lm5VarN));
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo4 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                accessibilityNodeInfo4.setVisibleToUser(false);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075 */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 */
    public boolean g(View view, int i, Bundle bundle) {
        int iMin;
        switch (this.d) {
            case 4:
                if (super.g(view, i, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    int height = nestedScrollView.getHeight();
                    Rect rect = new Rect();
                    if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                        height = rect.height();
                    }
                    if (i == 4096) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.z(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i == 8192 || i == 16908344) {
                        int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                        if (iMax != nestedScrollView.getScrollY()) {
                            nestedScrollView.z(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i == 16908346) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.z(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.g(view, i, bundle);
        }
    }
}
