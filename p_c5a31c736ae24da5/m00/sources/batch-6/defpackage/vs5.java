package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.timepicker.ChipTextInputComboView;
import com.google.android.material.timepicker.ClockFaceView;
import com.google.android.material.timepicker.ClockHandView;
import com.testranker.android.R;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vs5 extends f5 {
    public final /* synthetic */ int d;
    public final Object e;

    public vs5() {
        this.d = 0;
        this.e = vs5.class.getSimpleName();
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 7:
                mm1 mm1Var = (mm1) this.e;
                if (accessibilityEvent.getEventType() != 32) {
                    return ((f5) this).a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                View viewE = mm1Var.e();
                if (viewE != null) {
                    int iG = mm1Var.g(viewE);
                    WeakHashMap weakHashMap = nw7.a;
                    Gravity.getAbsoluteGravity(iG, mm1Var.getLayoutDirection());
                }
                return true;
            default:
                return super.a(view, accessibilityEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                view.getClass();
                accessibilityEvent.getClass();
                super.c(view, accessibilityEvent);
                boolean z = view instanceof pm5;
                if (!z) {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                    break;
                } else {
                    Object tag = view.getTag(R.id.accessibility_collection);
                    Integer numValueOf = null;
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityEvent.setItemCount(readableMap.getInt("itemCount"));
                        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
                        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                        if (viewGroup2 != null) {
                            int childCount = viewGroup2.getChildCount();
                            Integer numValueOf2 = null;
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt2 = viewGroup2.getChildAt(i2);
                                if (z) {
                                    childAt2.getClass();
                                    boolean zJ = ((pm5) view).j(childAt2);
                                    Object tag2 = childAt2.getTag(R.id.accessibility_collection_item);
                                    tag2.getClass();
                                    ReadableMap readableMap2 = (ReadableMap) tag2;
                                    if (childAt2 instanceof ViewGroup) {
                                        ((ViewGroup) childAt2).getChildCount();
                                        if (zJ) {
                                            if (numValueOf == null) {
                                                numValueOf = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                            }
                                            numValueOf2 = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                        }
                                        if (numValueOf != null && numValueOf2 != null) {
                                            accessibilityEvent.setFromIndex(numValueOf.intValue());
                                            accessibilityEvent.setToIndex(numValueOf2.intValue());
                                        }
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
                break;
            case 4:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) obj).A);
                break;
            case 7:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(v5 v5Var, View view) {
        int i;
        int i2 = this.d;
        String string = null;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = ((f5) this).a;
        switch (i2) {
            case 0:
                view.getClass();
                AccessibilityNodeInfo accessibilityNodeInfo = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                boolean z = view instanceof pm5;
                if (z) {
                    lm5.x.getClass();
                    lm5 lm5VarN = de4.n(view);
                    if (lm5VarN != null) {
                        Map map = om5.u;
                        Context context = view.getContext();
                        context.getClass();
                        e74.A(v5Var, lm5VarN, context);
                    }
                    Object tag = view.getTag(R.id.accessibility_collection);
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
                    }
                    if (z) {
                        v5Var.p(((pm5) view).getScrollEnabled());
                    }
                } else {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                }
                break;
            case 1:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo((TextView) obj, v5Var.a);
                v5Var.m(true);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                if (((ie2) obj).G) {
                    v5Var.a(1048576);
                    accessibilityNodeInfo2.setDismissable(true);
                } else {
                    accessibilityNodeInfo2.setDismissable(false);
                }
                break;
            case 3:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v5Var.a);
                j40 j40Var = (j40) obj;
                if (j40Var.B != null) {
                    CharSequence contentDescription = j40Var.getContentDescription();
                    int i3 = j40Var.B.O;
                    if (i3 == 3) {
                        string = j40Var.getResources().getString(R.string.bottomsheet_state_expanded);
                    } else if (i3 == 4) {
                        string = j40Var.getResources().getString(R.string.bottomsheet_state_collapsed);
                    } else if (i3 == 6) {
                        string = j40Var.getResources().getString(R.string.bottomsheet_state_half_expanded);
                    }
                    if (!TextUtils.isEmpty(string)) {
                        if (!TextUtils.isEmpty(contentDescription)) {
                            string = string + ". " + ((Object) contentDescription);
                        }
                        v5Var.l(string);
                    }
                }
                break;
            case 4:
                AccessibilityNodeInfo accessibilityNodeInfo3 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo3.setCheckable(checkableImageButton.B);
                accessibilityNodeInfo3.setChecked(checkableImageButton.A);
                break;
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo4 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                v5Var.q(((EditText) view).getText());
                v5Var.n(((ChipTextInputComboView) obj).z.getText());
                accessibilityNodeInfo4.setMaxTextLength(2);
                break;
            case 6:
                AccessibilityNodeInfo accessibilityNodeInfo5 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
                if (iIntValue > 0) {
                    accessibilityNodeInfo5.setTraversalAfter((View) ((ClockFaceView) obj).U.get(iIntValue - 1));
                }
                accessibilityNodeInfo5.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIntValue, 1, false, view.isSelected()));
                v5Var.k(true);
                v5Var.b(p5.g);
                break;
            case 7:
                int[] iArr = mm1.c0;
                AccessibilityNodeInfo accessibilityNodeInfo6 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo6);
                v5Var.j("androidx.drawerlayout.widget.DrawerLayout");
                accessibilityNodeInfo6.setFocusable(false);
                accessibilityNodeInfo6.setFocused(false);
                accessibilityNodeInfo6.removeAction((AccessibilityNodeInfo.AccessibilityAction) p5.e.a);
                accessibilityNodeInfo6.removeAction((AccessibilityNodeInfo.AccessibilityAction) p5.f.a);
                break;
            case 8:
                AccessibilityNodeInfo accessibilityNodeInfo7 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo7);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i4 = MaterialButtonToggleGroup.P;
                if (view instanceof MaterialButton) {
                    int i5 = 0;
                    for (int i6 = 0; i6 < materialButtonToggleGroup.getChildCount(); i6++) {
                        if (materialButtonToggleGroup.getChildAt(i6) == view) {
                            i = i5;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i6) instanceof MaterialButton) && materialButtonToggleGroup.getChildAt(i6).getVisibility() != 8) {
                                i5++;
                            }
                        }
                    }
                    i = -1;
                } else {
                    i = -1;
                }
                accessibilityNodeInfo7.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).R));
                break;
            case 9:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, v5Var.a);
                c34 c34Var = (c34) obj;
                v5Var.b(new p5(16, c34Var.E0.getVisibility() == 0 ? c34Var.t(R.string.mtrl_picker_toggle_to_year_selection) : c34Var.t(R.string.mtrl_picker_toggle_to_day_selection)));
                break;
            case 10:
                AccessibilityNodeInfo accessibilityNodeInfo8 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo8);
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) obj;
                accessibilityNodeInfo8.setCheckable(navigationMenuItemView.U);
                v5Var.o(navigationMenuItemView.getResources().getString(R.string.item_view_role_description));
                break;
            default:
                view.getClass();
                AccessibilityNodeInfo accessibilityNodeInfo9 = v5Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo9);
                accessibilityNodeInfo9.setViewIdResourceName(((v67) obj).getTabBarItemTestID());
                break;
        }
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 3:
                super.e(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    ((j40) this.e).c();
                }
                break;
            default:
                super.e(view, accessibilityEvent);
                break;
        }
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 7:
                int[] iArr = mm1.c0;
                return ((f5) this).a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            default:
                return super.f(viewGroup, view, accessibilityEvent);
        }
    }

    public boolean g(View view, int i, Bundle bundle) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case 2:
                if (i == 1048576) {
                    ie2 ie2Var = (ie2) obj;
                    if (ie2Var.G) {
                        ie2Var.cancel();
                        return true;
                    }
                }
                return super.g(view, i, bundle);
            case 6:
                ClockFaceView clockFaceView = (ClockFaceView) obj;
                ClockHandView clockHandView = clockFaceView.Q;
                Rect rect = clockFaceView.R;
                if (i != 16) {
                    return super.g(view, i, bundle);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                view.getHitRect(rect);
                float fCenterX = rect.centerX();
                float fCenterY = rect.centerY();
                clockHandView.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
                clockHandView.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
                return true;
            default:
                return super.g(view, i, bundle);
        }
    }

    public /* synthetic */ vs5(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    public vs5(mm1 mm1Var) {
        this.d = 7;
        this.e = mm1Var;
        new Rect();
    }
}
