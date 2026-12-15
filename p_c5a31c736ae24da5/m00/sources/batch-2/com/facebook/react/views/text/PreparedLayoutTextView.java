package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.dr1;
import defpackage.f5;
import defpackage.nn5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002 !R.\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Landroid/view/ViewGroup;", "Lnn5;", "Lcom/facebook/react/views/text/PreparedLayout;", "value", "z", "Lcom/facebook/react/views/text/PreparedLayout;", "getPreparedLayout", "()Lcom/facebook/react/views/text/PreparedLayout;", "setPreparedLayout", "(Lcom/facebook/react/views/text/PreparedLayout;)V", "preparedLayout", "Luy4;", "A", "Luy4;", "getOverflow", "()Luy4;", "setOverflow", "(Luy4;)V", "overflow", "", "B", "Ljava/lang/Integer;", "getSelectionColor", "()Ljava/lang/Integer;", "setSelectionColor", "(Ljava/lang/Integer;)V", "selectionColor", "", "getText", "()Ljava/lang/CharSequence;", "text", "pa5", "qv4", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreparedLayoutTextView extends ViewGroup implements nn5 {
    public static final Paint C = new Paint();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public uy4 overflow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Integer selectionColor;
    public List x;
    public qv4 y;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public PreparedLayout preparedLayout;

    public final void a() {
        this.y = null;
        invalidate();
    }

    public final Object b(int i, int i2, Class cls) {
        float paragraphRight;
        float lineLeft;
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int i3 = 0;
        int iK = i2 - (paddingTop + (preparedLayout != null ? vl8.K(preparedLayout.c) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        int offsetForHorizontal = -1;
        if (preparedLayout2 != null) {
            Layout layout = preparedLayout2.a;
            int lineForVertical = layout.getLineForVertical(iK);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                lineLeft = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z = layout.getParagraphDirection(lineForVertical) == -1;
                float width = z ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
                lineLeft = width;
            }
            float f = paddingLeft;
            if (f >= lineLeft && f <= paragraphRight) {
                try {
                    offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        if (offsetForHorizontal >= 0) {
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                Object[] spans = spanned.getSpans(offsetForHorizontal, offsetForHorizontal, cls);
                spans.getClass();
                if (spans.length != 0) {
                    if (spans.length > 2) {
                        a66.m("Check failed.");
                        return null;
                    }
                    while (i3 < spans.length) {
                        int i4 = i3 + 1;
                        try {
                            Object obj = spans[i3];
                            int spanFlags = spanned.getSpanFlags(obj);
                            int i5 = spanFlags & 18;
                            int spanStart = (i5 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(obj) + 1 : spanned.getSpanStart(obj);
                            int spanEnd = (i5 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(obj) - 1 : spanned.getSpanEnd(obj);
                            if (offsetForHorizontal >= spanStart && offsetForHorizontal <= spanEnd) {
                                return obj;
                            }
                            i3 = i4;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            a66.k(e.getMessage());
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        f5 f5VarE = nw7.e(this);
        return ((f5VarE instanceof ku5) && ((ku5) f5VarE).m(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final uy4 getOverflow() {
        return this.overflow;
    }

    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    public final CharSequence getText() {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout != null) {
            return preparedLayout.a.getText();
        }
        return null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bd0[] bd0VarArr;
        int iK;
        canvas.getClass();
        if (this.overflow != uy4.y) {
            qx4.e(this, canvas, null);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.c : 0.0f));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.a : null;
        if (layout != null) {
            qv4 qv4Var = this.y;
            Paint paint = C;
            if (qv4Var != null) {
                Integer num = this.selectionColor;
                if (num != null) {
                    iK = num.intValue();
                } else {
                    Context context = getContext();
                    context.getClass();
                    iK = vj8.k(context);
                }
                paint.setColor(iK);
            }
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned == null || (bd0VarArr = (bd0[]) spanned.getSpans(0, spanned.length(), bd0.class)) == null) {
                bd0VarArr = new bd0[0];
            }
            if (spanned != null) {
                for (bd0 bd0Var : bd0VarArr) {
                    spanned.getSpanStart(bd0Var);
                    spanned.getSpanEnd(bd0Var);
                    bd0Var.getClass();
                }
            }
            int i = Build.VERSION.SDK_INT;
            qv4 qv4Var2 = this.y;
            if (i >= 34) {
                pa5.a.a(layout, canvas, qv4Var2 != null ? (Path) qv4Var2.z : null, paint);
            } else {
                layout.draw(canvas, qv4Var2 != null ? (Path) qv4Var2.z : null, paint, 0);
            }
            if (spanned != null) {
                for (bd0 bd0Var2 : bd0VarArr) {
                    bd0Var2.a(spanned.getSpanStart(bd0Var2), spanned.getSpanEnd(bd0Var2), canvas, layout);
                }
            }
            if (spanned != null) {
                lb[] lbVarArr = (lb[]) spanned.getSpans(0, spanned.length(), lb.class);
                lbVarArr.getClass();
                if (lbVarArr.length == 0) {
                    return;
                }
                System.nanoTime();
                if (lbVarArr.length <= 0) {
                    return;
                }
                try {
                    lb lbVar = lbVarArr[0];
                    spanned.getSpanStart(null);
                    spanned.getSpanEnd(null);
                    throw null;
                } catch (ArrayIndexOutOfBoundsException e) {
                    a66.k(e.getMessage());
                }
            }
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!this.x.isEmpty() && !z) {
            a();
        }
        super.onFocusChanged(z, i, rect);
        f5 f5VarE = nw7.e(this);
        if (f5VarE == null || !(f5VarE instanceof ku5)) {
            return;
        }
        ((ku5) f5VarE).r(z, i, rect);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3) {
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            fd7[] fd7VarArr = spanned != null ? (fd7[]) spanned.getSpans(0, spanned.length(), fd7.class) : null;
            if (fd7VarArr == null) {
                fd7VarArr = new fd7[0];
            }
            if (fd7VarArr.length <= 0) {
                a();
                return false;
            }
            fd7 fd7Var = fd7VarArr[0];
            throw null;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (b(x, y, fd7.class) != null) {
            q80.b();
            return false;
        }
        if (this.x.isEmpty()) {
            return super.onTouchEvent(motionEvent);
        }
        ClickableSpan clickableSpan = (ClickableSpan) b(x, y, ClickableSpan.class);
        if (clickableSpan == null) {
            a();
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked == 1) {
            a();
            if (!(clickableSpan instanceof aq5)) {
                clickableSpan.onClick(this);
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        view.getClass();
        super.onVisibilityChanged(view, i);
    }

    @Override // defpackage.nn5
    public final int reactTagForTouch(float f, float f2) {
        mo5 mo5Var = (mo5) b(vl8.K(f), vl8.K(f2), mo5.class);
        if (mo5Var != null) {
            int i = mo5Var.x;
            PreparedLayout preparedLayout = this.preparedLayout;
            Integer numValueOf = preparedLayout != null ? Integer.valueOf(preparedLayout.d[i]) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return getId();
    }

    public final void setOverflow(uy4 uy4Var) {
        uy4Var.getClass();
        if (this.overflow != uy4Var) {
            this.overflow = uy4Var;
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e */
    /* JADX WARN: Code duplicated, block: B:37:0x009f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [dr1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractList, java.util.ArrayList] */
    public final void setPreparedLayout(PreparedLayout preparedLayout) {
        CharSequence text;
        ki4 ki4Var;
        if (t73.d(this.preparedLayout, preparedLayout)) {
            return;
        }
        int i = 0;
        if (preparedLayout != null) {
            int i2 = ki4.b;
            Layout layout = preparedLayout.a;
            CharSequence text2 = layout.getText();
            Spanned spanned = text2 instanceof Spanned ? (Spanned) text2 : null;
            if (spanned == null) {
                ki4Var = null;
            } else {
                b07[] b07VarArr = (b07[]) spanned.getSpans(0, spanned.length(), b07.class);
                b07VarArr.getClass();
                if (b07VarArr.length == 0) {
                    ki4Var = null;
                } else {
                    SpannableString spannableString = new SpannableString(spanned);
                    if (b07VarArr.length > 0) {
                        try {
                            b07 b07Var = b07VarArr[0];
                            spannableString.getSpanStart(null);
                            spannableString.getSpanEnd(null);
                            spannableString.getSpanFlags(null);
                            spannableString.removeSpan(null);
                            throw null;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            a66.k(e.getMessage());
                            return;
                        }
                    }
                    ki4Var = new ki4(layout, spannableString);
                }
            }
            if (ki4Var != null) {
                preparedLayout = new PreparedLayout(ki4Var, preparedLayout.b, preparedLayout.c, preparedLayout.d, preparedLayout.e, preparedLayout.f);
            }
        } else {
            preparedLayout = null;
        }
        qv4 qv4Var = this.y;
        if (qv4Var != null) {
            if (preparedLayout != null) {
                Layout layout2 = preparedLayout.a;
                PreparedLayout preparedLayout2 = this.preparedLayout;
                if (String.valueOf(preparedLayout2 != null ? preparedLayout2.a.getText() : null).equals(layout2.getText().toString())) {
                    layout2.getSelectionPath(qv4Var.x, qv4Var.y, (Path) qv4Var.z);
                } else {
                    a();
                }
            } else {
                a();
            }
        }
        ?? arrayList = dr1.x;
        if (preparedLayout != null && (text = preparedLayout.a.getText()) != null && (text instanceof Spanned)) {
            arrayList = new ArrayList();
            while (i < text.length()) {
                Spanned spanned2 = (Spanned) text;
                int iNextSpanTransition = spanned2.nextSpanTransition(i, text.length(), ClickableSpan.class);
                Object[] spans = spanned2.getSpans(i, iNextSpanTransition, ClickableSpan.class);
                spans.getClass();
                ml0.m0(arrayList, spans);
                i = iNextSpanTransition;
            }
        }
        this.x = arrayList;
        this.preparedLayout = preparedLayout;
        invalidate();
    }

    public final void setSelectionColor(Integer num) {
        this.selectionColor = num;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
