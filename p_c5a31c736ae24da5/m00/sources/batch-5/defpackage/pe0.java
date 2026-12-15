package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pe0 extends ze7 {
    public static final String[] c0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final le0 d0 = new le0(PointF.class, "topLeft", 0);
    public static final le0 e0 = new le0(PointF.class, "bottomRight", 1);
    public static final le0 f0 = new le0(PointF.class, "bottomRight", 2);
    public static final le0 g0 = new le0(PointF.class, "topLeft", 3);
    public static final le0 h0 = new le0(PointF.class, "position", 4);

    public static void Q(hf7 hf7Var) {
        View view = hf7Var.b;
        HashMap map = hf7Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    public final void d(hf7 hf7Var) {
        Q(hf7Var);
    }

    public final void g(hf7 hf7Var) {
        Q(hf7Var);
    }

    public final Animator l(ViewGroup viewGroup, hf7 hf7Var, hf7 hf7Var2) {
        int i;
        pe0 pe0Var;
        Animator animatorOfObject;
        if (hf7Var == null) {
            return null;
        }
        HashMap map = hf7Var.a;
        if (hf7Var2 == null) {
            return null;
        }
        HashMap map2 = hf7Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = hf7Var2.b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        ty7.a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            pe0Var = this;
            if (i2 == i3 && i4 == i5) {
                ((ze7) pe0Var).U.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, f0, (TypeConverter) null, dk4.f(i6, i8, i7, i9));
            } else {
                ((ze7) pe0Var).U.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, g0, (TypeConverter) null, dk4.f(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            pe0Var = this;
            ((ze7) pe0Var).U.getClass();
            animatorOfObject = ObjectAnimator.ofObject(view, h0, (TypeConverter) null, dk4.f(i2, i4, i3, i5));
        } else {
            pe0Var = this;
            oe0 oe0Var = new oe0(view);
            ((ze7) pe0Var).U.getClass();
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(oe0Var, d0, (TypeConverter) null, dk4.f(i2, i4, i3, i5));
            ((ze7) pe0Var).U.getClass();
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(oe0Var, e0, (TypeConverter) null, dk4.f(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new me0(oe0Var));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            bj2.x(viewGroup4, true);
            pe0Var.q().a(new ne0(viewGroup4));
        }
        return animatorOfObject;
    }

    public final String[] s() {
        return c0;
    }
}
