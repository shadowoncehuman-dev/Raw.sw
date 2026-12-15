package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nw7 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final aw7 e = new aw7();
    public static final cw7 f = new cw7();

    public static void a(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        View view2 = (View) view.getParent();
        view2.getClass();
        view2.setTag(R.id.view_tree_disjoint_parent, viewGroup);
    }

    public static cy7 b(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        cy7 cy7Var = (cy7) a.get(view);
        if (cy7Var != null) {
            return cy7Var;
        }
        cy7 cy7Var2 = new cy7(view);
        a.put(view, cy7Var2);
        return cy7Var2;
    }

    public static void c(View view, h48 h48Var) {
        WindowInsets windowInsetsF = h48Var.f();
        if (windowInsetsF != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? kw7.a(view, windowInsetsF) : dw7.a(view, windowInsetsF);
            if (windowInsetsA.equals(windowInsetsF)) {
                return;
            }
            h48.g(view, windowInsetsA);
        }
    }

    public static boolean d(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = mw7.d;
        mw7 mw7Var = (mw7) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (mw7Var == null) {
            mw7Var = new mw7();
            mw7Var.a = null;
            mw7Var.b = null;
            mw7Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, mw7Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = mw7Var.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = mw7.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (mw7Var.a == null) {
                            mw7Var.a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = mw7.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                mw7Var.a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    mw7Var.a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = mw7Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (mw7Var.b == null) {
                    mw7Var.b = new SparseArray();
                }
                mw7Var.b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static f5 e(View view) {
        View.AccessibilityDelegate accessibilityDelegateF = f(view);
        if (accessibilityDelegateF == null) {
            return null;
        }
        return accessibilityDelegateF instanceof e5 ? ((e5) accessibilityDelegateF).a : new f5(accessibilityDelegateF);
    }

    public static View.AccessibilityDelegate f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return jw7.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence g(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = iw7.a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList h(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] i(vf vfVar) {
        return Build.VERSION.SDK_INT >= 31 ? lw7.a(vfVar) : (String[]) vfVar.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void j(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = g(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(g(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(g(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static h48 k(View view, h48 h48Var) {
        WindowInsets windowInsetsF = h48Var.f();
        if (windowInsetsF != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsF);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsF)) {
                return h48.g(view, windowInsetsOnApplyWindowInsets);
            }
        }
        return h48Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ts0 l(View view, ts0 ts0Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + ts0Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return lw7.b(view, ts0Var);
        }
        x97 x97Var = (x97) view.getTag(R.id.tag_on_receive_content_listener);
        fx4 fx4Var = e;
        if (x97Var == null) {
            if (view instanceof fx4) {
                fx4Var = (fx4) view;
            }
            return fx4Var.a(ts0Var);
        }
        ts0 ts0VarA = x97.a(view, ts0Var);
        if (ts0VarA == null) {
            return null;
        }
        if (view instanceof fx4) {
            fx4Var = (fx4) view;
        }
        return fx4Var.a(ts0VarA);
    }

    public static void m(View view, int i) {
        ArrayList arrayListH = h(view);
        for (int i2 = 0; i2 < arrayListH.size(); i2++) {
            if (((p5) arrayListH.get(i2)).a() == i) {
                arrayListH.remove(i2);
                return;
            }
        }
    }

    public static void n(View view, p5 p5Var, String str, f6 f6Var) {
        if (f6Var == null && str == null) {
            m(view, p5Var.a());
            j(view, 0);
            return;
        }
        p5 p5Var2 = new p5(null, p5Var.b, str, f6Var, p5Var.c);
        f5 f5VarE = e(view);
        if (f5VarE == null) {
            f5VarE = new f5();
        }
        p(view, f5VarE);
        m(view, p5Var2.a());
        h(view).add(p5Var2);
        j(view, 0);
    }

    public static void o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            jw7.b(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    public static void p(View view, f5 f5Var) {
        if (f5Var == null && (f(view) instanceof e5)) {
            f5Var = new f5();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(f5Var == null ? null : f5Var.b);
    }

    public static void q(View view, CharSequence charSequence) {
        new bw7(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).g(view, charSequence);
        cw7 cw7Var = f;
        if (charSequence == null) {
            cw7Var.x.remove(view);
            view.removeOnAttachStateChangeListener(cw7Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(cw7Var);
        } else {
            cw7Var.x.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(cw7Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(cw7Var);
            }
        }
    }

    public static void r(View view, f38 f38Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            ar5.r(view, f38Var != null ? new j38(f38Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = i38.e;
        View.OnApplyWindowInsetsListener h38Var = f38Var != null ? new h38(view, f38Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, h38Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(h38Var);
        }
    }
}
