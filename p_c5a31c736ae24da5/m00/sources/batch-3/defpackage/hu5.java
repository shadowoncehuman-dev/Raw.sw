package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Trace;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.views.text.PreparedLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hu5 extends bh implements nn5 {
    public static final ViewGroup.LayoutParams Q = new ViewGroup.LayoutParams(0, 0);
    public int E;
    public TextUtils.TruncateAt F;
    public boolean G;
    public float H;
    public float I;
    public float J;
    public int K;
    public boolean L;
    public boolean M;
    public uy4 N;
    public Spannable O;
    public PreparedLayout P;

    private int getAvailableVerticalSpace() {
        return (getHeight() - getExtendedPaddingTop()) - getExtendedPaddingBottom();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (nw7.f(this) != null) {
            f5 f5VarE = nw7.e(this);
            if (f5VarE instanceof ly1) {
                return ((ly1) f5VarE).l(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        f5 f5VarE = nw7.e(this);
        return (f5VarE != null && getMovementMethod() == null && (f5VarE instanceof ku5) && ((ku5) f5VarE).m(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final void g() {
        if (!Float.isNaN(this.H)) {
            setTextSize(0, this.H);
        }
        if (Float.isNaN(this.J)) {
            return;
        }
        super.setLetterSpacing(this.J);
    }

    public int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public uy4 getOverflow() {
        return this.N;
    }

    public PreparedLayout getPreparedLayout() {
        return this.P;
    }

    public Spannable getSpanned() {
        return this.O;
    }

    public final void h(Canvas canvas, Spannable spannable, Layout layout, bd0[] bd0VarArr) {
        getPaint().setColor(getCurrentTextColor());
        getPaint().drawableState = getDrawableState();
        i(canvas, spannable, layout, bd0VarArr, true, true);
        canvas.save();
        canvas.translate(getCompoundPaddingLeft(), j(layout) + getExtendedPaddingTop());
        layout.draw(canvas);
        canvas.restore();
        i(canvas, spannable, layout, bd0VarArr, false, true);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(Canvas canvas, Spannable spannable, Layout layout, bd0[] bd0VarArr, boolean z, boolean z2) {
        if (bd0VarArr.length == 0) {
            return;
        }
        canvas.save();
        canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop() + (z2 ? j(layout) : 0));
        for (bd0 bd0Var : bd0VarArr) {
            int spanStart = spannable.getSpanStart(bd0Var);
            int spanEnd = spannable.getSpanEnd(bd0Var);
            if (z) {
                bd0Var.getClass();
            } else {
                bd0Var.a(spanStart, spanEnd, canvas, layout);
            }
        }
        canvas.restore();
    }

    public final int j(Layout layout) {
        int availableVerticalSpace = getAvailableVerticalSpace();
        if (layout.getHeight() >= availableVerticalSpace) {
            return 0;
        }
        int gravity = getGravity() & 112;
        if (gravity == 80) {
            return availableVerticalSpace - layout.getHeight();
        }
        if (gravity == 16) {
            return (availableVerticalSpace - layout.getHeight()) / 2;
        }
        return 0;
    }

    public final void k() {
        this.E = Integer.MAX_VALUE;
        this.G = false;
        this.K = 0;
        this.L = false;
        this.M = false;
        this.F = TextUtils.TruncateAt.END;
        this.H = Float.NaN;
        this.I = Float.NaN;
        this.J = 0.0f;
        this.N = uy4.y;
        this.O = null;
        this.P = null;
    }

    public final void l() {
        k();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (getBackground() instanceof go0) {
            Drawable background = getBackground();
            background.getClass();
            setBackground(((go0) background).y);
        }
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            lo4.o(this);
        }
        setLayoutParams(Q);
        TextUtils.TruncateAt truncateAt = null;
        setText((CharSequence) null);
        g();
        setGravity(8388659);
        setNumberOfLines(this.E);
        setAdjustFontSizeToFit(this.G);
        setLinkifyMask(this.K);
        setTextIsSelectable(this.L);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.F);
        setEnabled(true);
        if (i >= 26) {
            lo4.A(this);
        }
        setHyphenationFrequency(0);
        if (this.E != Integer.MAX_VALUE && !this.G) {
            truncateAt = this.F;
        }
        setEllipsize(truncateAt);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.L) {
            setTextIsSelectable(false);
        } else {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout;
        Trace.beginSection(xq7.V("ReactTextView.onDraw"));
        try {
            Spannable spanned = getSpanned();
            if (this.G && spanned != null && this.M) {
                this.M = false;
                n97.a(spanned, getWidth(), getHeight(), l78.y, this.I, this.E, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, Build.VERSION.SDK_INT < 26 ? -1 : getJustificationMode(), getPaint());
                spanned = spanned;
                setText(spanned);
            }
            uy4 uy4Var = this.N;
            uy4 uy4Var2 = uy4.y;
            if (uy4Var != uy4Var2) {
                canvas.getClass();
                qx4.e(this, canvas, null);
            }
            if (spanned == null || (layout = getLayout()) == null) {
                super.onDraw(canvas);
            } else {
                bd0[] bd0VarArr = (bd0[]) spanned.getSpans(0, spanned.length(), bd0.class);
                if (this.N == uy4Var2 && !this.L && getMovementMethod() == null) {
                    h(canvas, spanned, layout, bd0VarArr);
                } else if (bd0VarArr.length > 0) {
                    i(canvas, spanned, layout, bd0VarArr, true, false);
                    super.onDraw(canvas);
                    i(canvas, spanned, layout, bd0VarArr, false, false);
                } else {
                    super.onDraw(canvas);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        f5 f5VarE = nw7.e(this);
        if (f5VarE != null && (f5VarE instanceof ku5) && getMovementMethod() == null) {
            ((ku5) f5VarE).r(z, i, rect);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection(xq7.V("ReactTextView.onMeasure"));
        try {
            super.onMeasure(i, i2);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.G) {
            if (i == i3 && i2 == i4) {
                return;
            }
            this.M = true;
        }
    }

    public final int reactTagForTouch(float f, float f2) {
        int i;
        int i2;
        CharSequence text = getText();
        int id = getId();
        int i3 = (int) f;
        int i4 = (int) f2;
        Layout layout = getLayout();
        if (layout != null) {
            int lineForVertical = layout.getLineForVertical(i4);
            int lineLeft = (int) layout.getLineLeft(lineForVertical);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if ((text instanceof Spanned) && i3 >= lineLeft && i3 <= lineRight) {
                Spanned spanned = (Spanned) text;
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i3);
                    int i5 = 0;
                    if (this.P != null) {
                        mo5[] mo5VarArr = (mo5[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, mo5.class);
                        if (mo5VarArr != null) {
                            int length = text.length();
                            while (i5 < mo5VarArr.length) {
                                int spanStart = spanned.getSpanStart(mo5VarArr[i5]);
                                int spanEnd = spanned.getSpanEnd(mo5VarArr[i5]);
                                if (spanEnd >= offsetForHorizontal && (i2 = spanEnd - spanStart) <= length) {
                                    id = this.P.d[mo5VarArr[i5].x];
                                    length = i2;
                                }
                                i5++;
                            }
                            return id;
                        }
                    } else {
                        wt5[] wt5VarArr = (wt5[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, wt5.class);
                        if (wt5VarArr != null) {
                            int length2 = text.length();
                            while (i5 < wt5VarArr.length) {
                                int spanStart2 = spanned.getSpanStart(wt5VarArr[i5]);
                                int spanEnd2 = spanned.getSpanEnd(wt5VarArr[i5]);
                                if (spanEnd2 >= offsetForHorizontal && (i = spanEnd2 - spanStart2) <= length2) {
                                    id = wt5VarArr[i5].x;
                                    length2 = i;
                                }
                                i5++;
                            }
                            return id;
                        }
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    g12.g("ReactNative", "Crash in HorizontalMeasurementProvider: " + e.getMessage());
                }
            }
        }
        return id;
    }

    public void setAdjustFontSizeToFit(boolean z) {
        this.G = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        qx4.L(this, Integer.valueOf(i));
    }

    public void setBorderRadius(float f) {
        qx4.N(this, r30.values()[0], Float.isNaN(f) ? null : new pq3(ak4.A(f), qq3.x));
    }

    public void setBorderStyle(String str) {
        t30 t30VarL;
        if (str == null) {
            t30VarL = null;
        } else {
            t30.x.getClass();
            t30VarL = pr2.l(str);
        }
        qx4.O(this, t30VarL);
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i) {
        super.setBreakStrategy(i);
        this.M = true;
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt truncateAt) {
        this.F = truncateAt;
    }

    public void setFontSize(float f) {
        this.H = (float) (this.G ? Math.ceil(ak4.F(f, Float.NaN)) : Math.ceil(ak4.E(f)));
        g();
    }

    public void setGravityHorizontal(int i) {
        if (i == 0) {
            i = 8388611;
        }
        setGravity(i | (getGravity() & (-8388616)));
    }

    public void setGravityVertical(int i) {
        if (i == 0) {
            i = 48;
        }
        setGravity(i | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i) {
        super.setHyphenationFrequency(i);
        this.M = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
        this.M = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        this.J = ak4.E(f) / this.H;
        g();
    }

    public void setLinkifyMask(int i) {
        this.K = i;
    }

    public void setMinimumFontSize(float f) {
        this.I = f;
        this.M = true;
    }

    public void setNumberOfLines(int i) {
        if (i == 0) {
            i = Integer.MAX_VALUE;
        }
        this.E = i;
        setMaxLines(i);
        this.M = true;
    }

    public void setOverflow(String str) {
        uy4.x.getClass();
        this.N = kl4.e(str, uy4.y);
        invalidate();
    }

    public void setPreparedLayout(PreparedLayout preparedLayout) {
        this.P = preparedLayout;
    }

    public void setSpanned(Spannable spannable) {
        this.O = spannable;
        this.M = true;
    }

    public void setText(fu5 fu5Var) {
        Trace.beginSection(xq7.V("ReactTextView.setText(ReactTextUpdate)"));
        try {
            if (getLayoutParams() == null) {
                setLayoutParams(Q);
            }
            Spannable spannable = fu5Var.a;
            int i = this.K;
            if (i > 0) {
                Linkify.addLinks(spannable, i);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spannable);
            int i2 = fu5Var.c;
            if (i2 != getGravityHorizontal()) {
                setGravityHorizontal(i2);
            }
            int breakStrategy = getBreakStrategy();
            int i3 = fu5Var.d;
            if (breakStrategy != i3) {
                setBreakStrategy(i3);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                int justificationMode = getJustificationMode();
                int i4 = fu5Var.e;
                if (justificationMode != i4) {
                    setJustificationMode(i4);
                }
            }
            requestLayout();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z) {
        this.L = z;
        super.setTextIsSelectable(z);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
