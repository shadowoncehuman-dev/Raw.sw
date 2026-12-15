package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class dd7 {
    public static final PointF a = new PointF();
    public static final float[] b = new float[2];
    public static final Matrix c = new Matrix();

    public static final ArrayList a(float f, float f2, ViewGroup viewGroup, float[] fArr) {
        viewGroup.getClass();
        fArr.getClass();
        UiThreadUtil.assertOnUiThread();
        fArr[0] = f;
        fArr[1] = f2;
        ArrayList arrayList = new ArrayList();
        View viewC = c(viewGroup, arrayList, fArr);
        if (viewC != null) {
            int i = 0;
            while (viewC != null && viewC.getId() <= 0) {
                Object parent = viewC.getParent();
                viewC = parent instanceof View ? (View) parent : null;
                i++;
            }
            if (i > 0 && i <= arrayList.size()) {
                arrayList.subList(i, arrayList.size());
            }
            if (viewC != null) {
                int iReactTagForTouch = viewC instanceof nn5 ? ((nn5) viewC).reactTagForTouch(fArr[0], fArr[1]) : viewC.getId();
                if (iReactTagForTouch != viewC.getId()) {
                    arrayList.add(0, new cd7(null, iReactTagForTouch));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068 */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (((android.view.ViewGroup) r11).getClipChildren() != false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.View b(float[] r10, android.view.View r11, java.util.EnumSet r12, java.util.List r13) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd7.b(float[], android.view.View, java.util.EnumSet, java.util.List):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View c(View view, List list, float[] fArr) {
        boolean z = view instanceof js5;
        z75 z75Var = z75.B;
        z75 pointerEvents = z ? ((js5) view).getPointerEvents() : z75Var;
        if (!view.isEnabled()) {
            int iOrdinal = pointerEvents.ordinal();
            if (iOrdinal == 2) {
                pointerEvents = z75.y;
            } else if (iOrdinal == 3) {
                pointerEvents = z75.z;
            }
        }
        int iOrdinal2 = pointerEvents.ordinal();
        if (iOrdinal2 == 0) {
            return null;
        }
        bd7 bd7Var = bd7.y;
        if (iOrdinal2 != 1) {
            bd7 bd7Var2 = bd7.x;
            if (iOrdinal2 == 2) {
                EnumSet enumSetOf = EnumSet.of(bd7Var2);
                enumSetOf.getClass();
                View viewB = b(fArr, view, enumSetOf, list);
                if (viewB != null && list != null) {
                    list.add(new cd7(view, view.getId()));
                }
                return viewB;
            }
            if (pointerEvents != z75Var) {
                g12.s("ReactNative", "Unknown pointer event type: " + pointerEvents);
            }
            if (!(view instanceof on5) || !d(view, fArr[0], fArr[1]) || !((on5) view).interceptsTouchEvent(fArr[0], fArr[1])) {
                EnumSet enumSetOf2 = EnumSet.of(bd7Var2, bd7Var);
                enumSetOf2.getClass();
                View viewB2 = b(fArr, view, enumSetOf2, list);
                if (viewB2 != null && list != null) {
                    list.add(new cd7(view, view.getId()));
                }
                return viewB2;
            }
            if (list != null) {
                list.add(new cd7(view, view.getId()));
                return view;
            }
        } else {
            EnumSet enumSetOf3 = EnumSet.of(bd7Var);
            enumSetOf3.getClass();
            View viewB3 = b(fArr, view, enumSetOf3, list);
            if (viewB3 != null) {
                if (list != null) {
                    list.add(new cd7(view, view.getId()));
                }
                return viewB3;
            }
            if (!(view instanceof nn5) || !d(view, fArr[0], fArr[1]) || ((nn5) view).reactTagForTouch(fArr[0], fArr[1]) == view.getId()) {
                return null;
            }
            if (list != null) {
                list.add(new cd7(view, view.getId()));
            }
        }
        return view;
    }

    public static boolean d(View view, float f, float f2) {
        uu5 uu5Var = view instanceof uu5 ? (uu5) view : null;
        Rect hitSlopRect = uu5Var != null ? uu5Var.getHitSlopRect() : null;
        if (hitSlopRect != null) {
            return f >= ((float) (-hitSlopRect.left)) && f < ((float) (view.getWidth() + hitSlopRect.right)) && f2 >= ((float) (-hitSlopRect.top)) && f2 < ((float) (view.getHeight() + hitSlopRect.bottom));
        }
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
