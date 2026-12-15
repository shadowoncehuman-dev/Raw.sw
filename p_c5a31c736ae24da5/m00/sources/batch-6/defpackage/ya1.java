package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ya1 extends ko8 {
    public boolean A;
    public be1 B;
    public final boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(ut6 ut6Var, boolean z) {
        super(ut6Var);
        ut6Var.getClass();
        this.z = z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0027 */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2 */
    public final be1 h1(Context context) {
        int i;
        be1 be1Var;
        Animator animatorLoadAnimator;
        int iB;
        if (this.A) {
            return this.B;
        }
        ut6 ut6Var = (ut6) ((ko8) this).y;
        uf2 uf2Var = ut6Var.c;
        boolean z = ut6Var.a == 2;
        sf2 sf2Var = uf2Var.h0;
        int i2 = sf2Var == null ? 0 : sf2Var.f;
        if (this.z) {
            if (z) {
                if (sf2Var == null) {
                    i = 0;
                } else {
                    i = sf2Var.d;
                }
            } else if (sf2Var == null) {
                i = 0;
            } else {
                i = sf2Var.e;
            }
        } else if (z) {
            if (sf2Var == null) {
                i = 0;
            } else {
                i = sf2Var.b;
            }
        } else if (sf2Var == null) {
            i = 0;
        } else {
            i = sf2Var.c;
        }
        uf2Var.X(0, 0, 0, 0);
        ViewGroup viewGroup = uf2Var.d0;
        be1 be1Var2 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            uf2Var.d0.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = uf2Var.d0;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animator animatorD = uf2Var.D(z);
            if (animatorD != null) {
                be1Var2 = new be1(animatorD);
            } else {
                if (i == 0 && i2 != 0) {
                    if (i2 == 4097) {
                        iB = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                    } else if (i2 == 8194) {
                        iB = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                    } else if (i2 == 8197) {
                        iB = z ? vj8.B(context, android.R.attr.activityCloseEnterAnimation) : vj8.B(context, android.R.attr.activityCloseExitAnimation);
                    } else if (i2 == 4099) {
                        iB = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                    } else if (i2 != 4100) {
                        iB = -1;
                    } else {
                        iB = z ? vj8.B(context, android.R.attr.activityOpenEnterAnimation) : vj8.B(context, android.R.attr.activityOpenExitAnimation);
                    }
                    i = iB;
                }
                if (i != 0) {
                    boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i));
                    if (zEquals) {
                        try {
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation != null) {
                                be1Var = new be1(animationLoadAnimation);
                                be1Var2 = be1Var;
                            }
                        } catch (Resources.NotFoundException e) {
                            throw e;
                        } catch (RuntimeException unused) {
                            try {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                                if (animatorLoadAnimator != null) {
                                    be1Var = new be1(animatorLoadAnimator);
                                    be1Var2 = be1Var;
                                }
                            } catch (RuntimeException e2) {
                                if (zEquals) {
                                    throw e2;
                                }
                                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
                                if (animationLoadAnimation2 != null) {
                                    be1Var2 = new be1(animationLoadAnimation2);
                                }
                            }
                        }
                    } else {
                        try {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                            if (animatorLoadAnimator != null) {
                                be1Var = new be1(animatorLoadAnimator);
                                be1Var2 = be1Var;
                            }
                        } catch (RuntimeException e3) {
                            if (zEquals) {
                                throw e3;
                            }
                            Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation3 != null) {
                                be1Var2 = new be1(animationLoadAnimation3);
                            }
                        }
                    }
                }
            }
        }
        this.B = be1Var2;
        this.A = true;
        return be1Var2;
    }
}
