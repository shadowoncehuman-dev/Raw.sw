package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.testranker.android.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zz7 extends ze7 {
    public static final String[] d0 = {"android:visibility:visibility", "android:visibility:parent"};
    public int c0 = 3;

    public static void Q(hf7 hf7Var) {
        View view = hf7Var.b;
        int visibility = view.getVisibility();
        HashMap map = hf7Var.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052 */
    /* JADX WARN: Code duplicated, block: B:7:0x002f */
    public static r16 R(hf7 hf7Var, hf7 hf7Var2) {
        r16 r16Var = new r16();
        r16Var.a = false;
        r16Var.b = false;
        if (hf7Var != null) {
            HashMap map = hf7Var.a;
            if (map.containsKey("android:visibility:visibility")) {
                r16Var.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                r16Var.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                r16Var.c = -1;
                r16Var.e = null;
            }
        } else {
            r16Var.c = -1;
            r16Var.e = null;
        }
        if (hf7Var2 != null) {
            HashMap map2 = hf7Var2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                r16Var.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                r16Var.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                r16Var.d = -1;
                r16Var.f = null;
            }
        } else {
            r16Var.d = -1;
            r16Var.f = null;
        }
        if (hf7Var != null && hf7Var2 != null) {
            int i = r16Var.c;
            int i2 = r16Var.d;
            if (i != i2 || ((ViewGroup) r16Var.e) != ((ViewGroup) r16Var.f)) {
                if (i != i2) {
                    if (i == 0) {
                        r16Var.b = false;
                        r16Var.a = true;
                        return r16Var;
                    }
                    if (i2 == 0) {
                        r16Var.b = true;
                        r16Var.a = true;
                        return r16Var;
                    }
                } else {
                    if (((ViewGroup) r16Var.f) == null) {
                        r16Var.b = false;
                        r16Var.a = true;
                        return r16Var;
                    }
                    if (((ViewGroup) r16Var.e) == null) {
                        r16Var.b = true;
                        r16Var.a = true;
                        return r16Var;
                    }
                }
            }
        } else {
            if (hf7Var == null && r16Var.d == 0) {
                r16Var.b = true;
                r16Var.a = true;
                return r16Var;
            }
            if (hf7Var2 == null && r16Var.c == 0) {
                r16Var.b = false;
                r16Var.a = true;
            }
        }
        return r16Var;
    }

    public abstract ObjectAnimator S(ViewGroup viewGroup, View view, hf7 hf7Var, hf7 hf7Var2);

    public abstract ObjectAnimator T(ViewGroup viewGroup, View view, hf7 hf7Var, hf7 hf7Var2);

    public void d(hf7 hf7Var) {
        Q(hf7Var);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0096 */
    /* JADX WARN: Code duplicated, block: B:51:0x009c */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1 */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7 */
    /* JADX WARN: Code duplicated, block: B:58:0x012a */
    /* JADX WARN: Code duplicated, block: B:61:0x0133 */
    /* JADX WARN: Code duplicated, block: B:63:0x0137 */
    /* JADX WARN: Code duplicated, block: B:64:0x0139 */
    /* JADX WARN: Code duplicated, block: B:65:0x0141 */
    /* JADX WARN: Code duplicated, block: B:66:0x0157 */
    /* JADX WARN: Code duplicated, block: B:69:0x0173 */
    /* JADX WARN: Code duplicated, block: B:74:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:76:0x01cb */
    /* JADX WARN: Code duplicated, block: B:78:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:81:0x01f4 */
    /* JADX WARN: Code duplicated, block: B:83:0x0208 */
    /* JADX WARN: Code duplicated, block: B:86:0x020f */
    public final Animator l(ViewGroup viewGroup, hf7 hf7Var, hf7 hf7Var2) {
        boolean z;
        View view;
        int i;
        char c;
        int i2;
        View view2;
        Animator animator;
        View view3;
        View view4;
        int id;
        ImageView imageView;
        boolean zIsAttachedToWindow;
        boolean z2;
        ViewGroup viewGroup2;
        int i3;
        int iRound;
        Bitmap bitmapCreateBitmap;
        r16 r16VarR = R(hf7Var, hf7Var2);
        if (r16VarR.a && (((ViewGroup) r16VarR.e) != null || ((ViewGroup) r16VarR.f) != null)) {
            int i4 = 1;
            if (!r16VarR.b) {
                int i5 = r16VarR.d;
                if ((this.c0 & 2) == 2 && hf7Var != null) {
                    View view5 = hf7Var.b;
                    View view6 = hf7Var2 != null ? hf7Var2.b : null;
                    View view7 = (View) view5.getTag(R.id.save_overlay_view);
                    if (view7 != null) {
                        i = i5;
                        c = 1;
                        i2 = 0;
                        view3 = null;
                        animator = null;
                    } else {
                        if (view6 == null || view6.getParent() == null) {
                            if (view6 != null) {
                                z = false;
                            }
                            view = null;
                            if (!z) {
                                i = i5;
                                c = 1;
                                i2 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i4 = i2;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i = i5;
                                c = 1;
                                i4 = 0;
                                i2 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    if (R(t(view4, true), p(view4, true)).a) {
                                        i = i5;
                                        c = 1;
                                        i2 = 0;
                                        view2 = view;
                                        animator = null;
                                        id = view4.getId();
                                        if (view4.getParent() == null && id != -1) {
                                            viewGroup.findViewById(id);
                                        }
                                    } else {
                                        boolean z3 = gf7.a;
                                        Matrix matrix = new Matrix();
                                        matrix.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        wy7 wy7Var = ty7.a;
                                        wy7Var.G(view5, matrix);
                                        wy7Var.H(viewGroup, matrix);
                                        animator = null;
                                        RectF rectF = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                        matrix.mapRect(rectF);
                                        int iRound2 = Math.round(rectF.left);
                                        int iRound3 = Math.round(rectF.top);
                                        int iRound4 = Math.round(rectF.right);
                                        c = 1;
                                        int iRound5 = Math.round(rectF.bottom);
                                        i2 = 0;
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        if (viewGroup == null && viewGroup.isAttachedToWindow()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zIsAttachedToWindow) {
                                            viewGroup2 = null;
                                            i3 = 0;
                                        } else {
                                            if (z2) {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild = viewGroup2.indexOfChild(view5);
                                                nw7.a(viewGroup, view5);
                                                i3 = iIndexOfChild;
                                            } else {
                                                i = i5;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                            imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                            view7 = imageView;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF.width());
                                        i = i5;
                                        int iRound6 = Math.round(rectF.height());
                                        if (iRound > 0 || iRound6 <= 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                            int iRound7 = Math.round(iRound * fMin);
                                            int iRound8 = Math.round(iRound6 * fMin);
                                            matrix.postTranslate(-rectF.left, -rectF.top);
                                            matrix.postScale(fMin, fMin);
                                            if (gf7.a) {
                                                Picture picture = new Picture();
                                                Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                                canvasBeginRecording.concat(matrix);
                                                view5.draw(canvasBeginRecording);
                                                picture.endRecording();
                                                bitmapCreateBitmap = lt0.c(picture);
                                            } else {
                                                bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                canvas.concat(matrix);
                                                view5.draw(canvas);
                                            }
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i3);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                        imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                        view7 = imageView;
                                    }
                                    i4 = i2;
                                    view3 = view2;
                                } else {
                                    i = i5;
                                    c = 1;
                                    i2 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i4 = i2;
                                view3 = view2;
                            }
                        } else {
                            if (i5 == 4 || view5 == view6) {
                                z = false;
                                view = view6;
                                view6 = null;
                            }
                            if (!z) {
                                i = i5;
                                c = 1;
                                i2 = 0;
                                view2 = view;
                                animator = null;
                                view7 = view6;
                                i4 = i2;
                                view3 = view2;
                            } else if (view5.getParent() == null) {
                                i = i5;
                                c = 1;
                                i4 = 0;
                                i2 = 0;
                                view3 = view;
                                animator = null;
                                view7 = view5;
                            } else {
                                if (view5.getParent() instanceof View) {
                                    view4 = (View) view5.getParent();
                                    if (R(t(view4, true), p(view4, true)).a) {
                                        boolean z4 = gf7.a;
                                        Matrix matrix2 = new Matrix();
                                        matrix2.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                        wy7 wy7Var2 = ty7.a;
                                        wy7Var2.G(view5, matrix2);
                                        wy7Var2.H(viewGroup, matrix2);
                                        animator = null;
                                        RectF rectF2 = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                        matrix2.mapRect(rectF2);
                                        int iRound9 = Math.round(rectF2.left);
                                        int iRound10 = Math.round(rectF2.top);
                                        int iRound11 = Math.round(rectF2.right);
                                        c = 1;
                                        int iRound12 = Math.round(rectF2.bottom);
                                        i2 = 0;
                                        imageView = new ImageView(view5.getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                        zIsAttachedToWindow = view5.isAttachedToWindow();
                                        if (viewGroup == null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        if (zIsAttachedToWindow) {
                                            if (z2) {
                                                i = i5;
                                                view2 = view;
                                                bitmapCreateBitmap = null;
                                            } else {
                                                viewGroup2 = (ViewGroup) view5.getParent();
                                                int iIndexOfChild2 = viewGroup2.indexOfChild(view5);
                                                nw7.a(viewGroup, view5);
                                                i3 = iIndexOfChild2;
                                            }
                                            if (bitmapCreateBitmap != null) {
                                                imageView.setImageBitmap(bitmapCreateBitmap);
                                            }
                                            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                            imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                            view7 = imageView;
                                        } else {
                                            viewGroup2 = null;
                                            i3 = 0;
                                        }
                                        view2 = view;
                                        iRound = Math.round(rectF2.width());
                                        i = i5;
                                        int iRound13 = Math.round(rectF2.height());
                                        if (iRound > 0) {
                                            bitmapCreateBitmap = null;
                                        } else {
                                            bitmapCreateBitmap = null;
                                        }
                                        if (!zIsAttachedToWindow) {
                                            viewGroup.getOverlay().remove(view5);
                                            viewGroup2.addView(view5, i3);
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound11 - iRound9, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound12 - iRound10, 1073741824));
                                        imageView.layout(iRound9, iRound10, iRound11, iRound12);
                                        view7 = imageView;
                                    } else {
                                        i = i5;
                                        c = 1;
                                        i2 = 0;
                                        view2 = view;
                                        animator = null;
                                        id = view4.getId();
                                        if (view4.getParent() == null) {
                                            viewGroup.findViewById(id);
                                        }
                                    }
                                    i4 = i2;
                                    view3 = view2;
                                } else {
                                    i = i5;
                                    c = 1;
                                    i2 = 0;
                                    view2 = view;
                                    animator = null;
                                }
                                view7 = view6;
                                i4 = i2;
                                view3 = view2;
                            }
                        }
                        z = true;
                        view6 = null;
                        view = null;
                        if (!z) {
                            i = i5;
                            c = 1;
                            i2 = 0;
                            view2 = view;
                            animator = null;
                            view7 = view6;
                            i4 = i2;
                            view3 = view2;
                        } else if (view5.getParent() == null) {
                            i = i5;
                            c = 1;
                            i4 = 0;
                            i2 = 0;
                            view3 = view;
                            animator = null;
                            view7 = view5;
                        } else {
                            if (view5.getParent() instanceof View) {
                                view4 = (View) view5.getParent();
                                if (R(t(view4, true), p(view4, true)).a) {
                                    boolean z5 = gf7.a;
                                    Matrix matrix3 = new Matrix();
                                    matrix3.setTranslate(-view4.getScrollX(), -view4.getScrollY());
                                    wy7 wy7Var3 = ty7.a;
                                    wy7Var3.G(view5, matrix3);
                                    wy7Var3.H(viewGroup, matrix3);
                                    animator = null;
                                    RectF rectF3 = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                    matrix3.mapRect(rectF3);
                                    int iRound14 = Math.round(rectF3.left);
                                    int iRound15 = Math.round(rectF3.top);
                                    int iRound16 = Math.round(rectF3.right);
                                    c = 1;
                                    int iRound17 = Math.round(rectF3.bottom);
                                    i2 = 0;
                                    imageView = new ImageView(view5.getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    zIsAttachedToWindow = view5.isAttachedToWindow();
                                    if (viewGroup == null) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (zIsAttachedToWindow) {
                                        if (z2) {
                                            i = i5;
                                            view2 = view;
                                            bitmapCreateBitmap = null;
                                        } else {
                                            viewGroup2 = (ViewGroup) view5.getParent();
                                            int iIndexOfChild3 = viewGroup2.indexOfChild(view5);
                                            nw7.a(viewGroup, view5);
                                            i3 = iIndexOfChild3;
                                        }
                                        if (bitmapCreateBitmap != null) {
                                            imageView.setImageBitmap(bitmapCreateBitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                        imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                        view7 = imageView;
                                    } else {
                                        viewGroup2 = null;
                                        i3 = 0;
                                    }
                                    view2 = view;
                                    iRound = Math.round(rectF3.width());
                                    i = i5;
                                    int iRound18 = Math.round(rectF3.height());
                                    if (iRound > 0) {
                                        bitmapCreateBitmap = null;
                                    } else {
                                        bitmapCreateBitmap = null;
                                    }
                                    if (!zIsAttachedToWindow) {
                                        viewGroup.getOverlay().remove(view5);
                                        viewGroup2.addView(view5, i3);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound16 - iRound14, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound17 - iRound15, 1073741824));
                                    imageView.layout(iRound14, iRound15, iRound16, iRound17);
                                    view7 = imageView;
                                } else {
                                    i = i5;
                                    c = 1;
                                    i2 = 0;
                                    view2 = view;
                                    animator = null;
                                    id = view4.getId();
                                    if (view4.getParent() == null) {
                                        viewGroup.findViewById(id);
                                    }
                                }
                                i4 = i2;
                                view3 = view2;
                            } else {
                                i = i5;
                                c = 1;
                                i2 = 0;
                                view2 = view;
                                animator = null;
                            }
                            view7 = view6;
                            i4 = i2;
                            view3 = view2;
                        }
                    }
                    if (view7 == null) {
                        if (view3 == null) {
                            return animator;
                        }
                        int visibility = view3.getVisibility();
                        ty7.b(view3, i2);
                        ObjectAnimator objectAnimatorT = T(viewGroup, view3, hf7Var, hf7Var2);
                        if (objectAnimatorT == null) {
                            ty7.b(view3, visibility);
                            return objectAnimatorT;
                        }
                        wz7 wz7Var = new wz7(view3, i);
                        objectAnimatorT.addListener(wz7Var);
                        q().a(wz7Var);
                        return objectAnimatorT;
                    }
                    if (i4 == 0) {
                        int[] iArr = (int[]) hf7Var.a.get("android:visibility:screenLocation");
                        int i6 = iArr[i2];
                        int i7 = iArr[c];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view7.offsetLeftAndRight((i6 - iArr2[i2]) - view7.getLeft());
                        view7.offsetTopAndBottom((i7 - iArr2[c]) - view7.getTop());
                        nw7.a(viewGroup, view7);
                    }
                    ObjectAnimator objectAnimatorT2 = T(viewGroup, view7, hf7Var, hf7Var2);
                    if (i4 == 0) {
                        if (objectAnimatorT2 == null) {
                            viewGroup.getOverlay().remove(view7);
                            return objectAnimatorT2;
                        }
                        view5.setTag(R.id.save_overlay_view, view7);
                        xz7 xz7Var = new xz7(this, viewGroup, view7, view5);
                        objectAnimatorT2.addListener(xz7Var);
                        objectAnimatorT2.addPauseListener(xz7Var);
                        q().a(xz7Var);
                    }
                    return objectAnimatorT2;
                }
            } else if ((this.c0 & 1) == 1 && hf7Var2 != null) {
                View view8 = hf7Var2.b;
                if (hf7Var == null) {
                    View view9 = (View) view8.getParent();
                    if (R(p(view9, false), t(view9, false)).a) {
                        return null;
                    }
                }
                return S(viewGroup, view8, hf7Var, hf7Var2);
            }
        }
        return null;
    }

    public final String[] s() {
        return d0;
    }

    public final boolean w(hf7 hf7Var, hf7 hf7Var2) {
        if (hf7Var == null && hf7Var2 == null) {
            return false;
        }
        if (hf7Var != null && hf7Var2 != null && hf7Var2.a.containsKey("android:visibility:visibility") != hf7Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        r16 r16VarR = R(hf7Var, hf7Var2);
        if (r16VarR.a) {
            return r16VarR.c == 0 || r16VarR.d == 0;
        }
        return false;
    }
}
