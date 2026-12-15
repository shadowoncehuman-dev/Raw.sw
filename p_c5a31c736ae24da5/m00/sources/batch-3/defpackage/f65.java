package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import expo.modules.notifications.R;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class f65 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ j65 y;

    public /* synthetic */ f65(j65 j65Var, int i) {
        this.x = i;
        this.y = j65Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        j65 j65Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                j65Var.k();
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                View view = j65Var.k;
                ViewGroup viewGroup = j65Var.f;
                if (viewGroup != null) {
                    viewGroup.setVisibility(j65Var.B ? 0 : 4);
                }
                if (view != null) {
                    int dimensionPixelSize = j65Var.a.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (j65Var.B) {
                            dimensionPixelSize = 0;
                        }
                        marginLayoutParams.bottomMargin = dimensionPixelSize;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    if (view instanceof ob1) {
                        ob1 ob1Var = (ob1) view;
                        Rect rect = ob1Var.x;
                        ValueAnimator valueAnimator = ob1Var.e0;
                        if (j65Var.B) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            ob1Var.g0 = true;
                            ob1Var.f0 = 0.0f;
                            ob1Var.invalidate(rect);
                        } else {
                            int i2 = j65Var.A;
                            if (i2 == 1) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                ob1Var.g0 = false;
                                ob1Var.f0 = 0.0f;
                                ob1Var.invalidate(rect);
                            } else if (i2 != 3) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                ob1Var.g0 = false;
                                ob1Var.f0 = 1.0f;
                                ob1Var.invalidate(rect);
                            }
                        }
                    }
                }
                for (View view2 : j65Var.z) {
                    view2.setVisibility((j65Var.B && j65.j(view2)) ? 4 : 0);
                }
                break;
            case 2:
                ValueAnimator valueAnimator2 = j65Var.s;
                View view3 = j65Var.l;
                e65 e65Var = j65Var.a;
                ViewGroup viewGroup2 = j65Var.h;
                ViewGroup viewGroup3 = j65Var.g;
                if (viewGroup3 != null && viewGroup2 != null) {
                    int width = (e65Var.getWidth() - e65Var.getPaddingLeft()) - e65Var.getPaddingRight();
                    while (viewGroup2.getChildCount() > 1) {
                        int childCount = viewGroup2.getChildCount() - 2;
                        View childAt = viewGroup2.getChildAt(childCount);
                        viewGroup2.removeViewAt(childCount);
                        viewGroup3.addView(childAt, 0);
                    }
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    int iC = j65.c(j65Var.j);
                    int childCount2 = viewGroup3.getChildCount() - 1;
                    for (int i3 = 0; i3 < childCount2; i3++) {
                        iC += j65.c(viewGroup3.getChildAt(i3));
                    }
                    if (iC > width) {
                        if (view3 != null) {
                            view3.setVisibility(0);
                            iC += j65.c(view3);
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i4 = 0; i4 < childCount2; i4++) {
                            View childAt2 = viewGroup3.getChildAt(i4);
                            iC -= j65.c(childAt2);
                            arrayList.add(childAt2);
                            if (iC <= width) {
                                if (!arrayList.isEmpty()) {
                                    viewGroup3.removeViews(0, arrayList.size());
                                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                        viewGroup2.addView((View) arrayList.get(i5), viewGroup2.getChildCount() - 1);
                                    }
                                }
                            }
                            break;
                        }
                        if (!arrayList.isEmpty()) {
                            viewGroup3.removeViews(0, arrayList.size());
                            while (i5 < arrayList.size()) {
                                viewGroup2.addView((View) arrayList.get(i5), viewGroup2.getChildCount() - 1);
                            }
                        }
                        break;
                    } else {
                        ViewGroup viewGroup4 = j65Var.i;
                        if (viewGroup4 != null && viewGroup4.getVisibility() == 0 && !valueAnimator2.isStarted()) {
                            j65Var.r.cancel();
                            valueAnimator2.start();
                            break;
                        }
                    }
                }
                break;
            case 3:
                j65Var.o.start();
                break;
            case 4:
                j65Var.n.start();
                break;
            case 5:
                j65Var.m.start();
                j65Var.e(j65Var.v, 2000L);
                break;
            default:
                j65Var.i(2);
                break;
        }
    }
}
