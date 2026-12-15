package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tn1 extends gs1 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;
    public final pi0 i;
    public final qi0 j;
    public final sn1 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    /* JADX WARN: Type inference failed for: r0v2, types: [sn1] */
    public tn1(fs1 fs1Var) {
        super(fs1Var);
        this.i = new pi0(3, this);
        this.j = new qi0(1, this);
        this.k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: sn1
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                tn1 tn1Var = this.a;
                AutoCompleteTextView autoCompleteTextView = tn1Var.h;
                if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
                    return;
                }
                ((gs1) tn1Var).d.setImportantForAccessibility(z ? 2 : 1);
            }
        };
        this.o = Long.MAX_VALUE;
        this.f = hm5.c0(fs1Var.getContext(), R.attr.motionDurationShort3, 67);
        this.e = hm5.c0(fs1Var.getContext(), R.attr.motionDurationShort3, 50);
        this.g = hm5.d0(fs1Var.getContext(), R.attr.motionEasingLinearInterpolator, ic.a);
    }

    public final void a() {
        if (this.p.isTouchExplorationEnabled() && hm5.Y(this.h) && !((gs1) this).d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new ta(29, this));
    }

    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    public final View.OnClickListener f() {
        return this.i;
    }

    public final AccessibilityManager.TouchExplorationStateChangeListener h() {
        return this.k;
    }

    public final boolean i(int i) {
        return i != 0;
    }

    public final boolean k() {
        return this.n;
    }

    public final void l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            of7.n("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            return;
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: qn1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    tn1 tn1Var = this.x;
                    long j = jUptimeMillis - tn1Var.o;
                    if (j < 0 || j > 300) {
                        tn1Var.m = false;
                    }
                    tn1Var.t();
                    tn1Var.m = true;
                    tn1Var.o = SystemClock.uptimeMillis();
                }
                return false;
            }
        });
        this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: rn1
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                tn1 tn1Var = this.a;
                tn1Var.m = true;
                tn1Var.o = SystemClock.uptimeMillis();
                tn1Var.s(false);
            }
        });
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = ((gs1) this).a;
        textInputLayout.setErrorIconDrawable(null);
        if (editText.getInputType() == 0 && this.p.isTouchExplorationEnabled()) {
            ((gs1) this).d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    public final void m(v5 v5Var) {
        if (!hm5.Y(this.h)) {
            v5Var.j(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26 ? a.v(v5Var.a) : v5Var.f(4)) {
            v5Var.n(null);
        }
    }

    public final void n(AccessibilityEvent accessibilityEvent) {
        if (!this.p.isEnabled() || hm5.Y(this.h)) {
            return;
        }
        boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.n && !this.h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            t();
            this.m = true;
            this.o = SystemClock.uptimeMillis();
        }
    }

    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new vj0(3, this));
        this.r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.e);
        valueAnimatorOfFloat2.addUpdateListener(new vj0(3, this));
        this.q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new j6(3, this));
        this.p = (AccessibilityManager) ((gs1) this).c.getSystemService("accessibility");
    }

    public final void r() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void s(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    public final void t() {
        if (this.h == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.o;
        if (jUptimeMillis < 0 || jUptimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        s(!this.n);
        boolean z = this.n;
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (!z) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            this.h.showDropDown();
        }
    }
}
