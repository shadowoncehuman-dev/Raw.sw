package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;
import com.testranker.android.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ku5 extends om5 {
    public static final /* synthetic */ int y = 0;
    public final ju5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku5(int i, View view, boolean z) {
        super(i, view, z);
        view.getClass();
        this.x = (ju5) ((om5) this).q.getTag(R.id.accessibility_links);
    }

    public final Layout A() {
        View view = ((om5) this).q;
        if (view instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
            if (preparedLayout != null) {
                return preparedLayout.a;
            }
            return null;
        }
        if (view instanceof hu5) {
            hu5 hu5Var = (hu5) view;
            if (hu5Var.getPreparedLayout() != null) {
                PreparedLayout preparedLayout2 = hu5Var.getPreparedLayout();
                if (preparedLayout2 != null) {
                    return preparedLayout2.a;
                }
                return null;
            }
        }
        if (view instanceof TextView) {
            return ((TextView) view).getLayout();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040 */
    /* JADX WARN: Code duplicated, block: B:26:0x0044 */
    /* JADX WARN: Code duplicated, block: B:28:0x004e */
    public final Spanned B() {
        CharSequence text;
        View view = ((om5) this).q;
        if (view instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
            CharSequence text2 = preparedLayout != null ? preparedLayout.a.getText() : null;
            if (text2 instanceof Spanned) {
                return (Spanned) text2;
            }
        } else if (view instanceof hu5) {
            hu5 hu5Var = (hu5) view;
            if (hu5Var.getPreparedLayout() != null) {
                PreparedLayout preparedLayout2 = hu5Var.getPreparedLayout();
                CharSequence text3 = preparedLayout2 != null ? preparedLayout2.a.getText() : null;
                if (text3 instanceof Spanned) {
                    return (Spanned) text3;
                }
            } else if (view instanceof TextView) {
                text = ((TextView) view).getText();
                if (text instanceof Spanned) {
                    return (Spanned) text;
                }
            }
        } else if (view instanceof TextView) {
            text = ((TextView) view).getText();
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
        }
        return null;
    }

    public final rr5 b(View view) {
        view.getClass();
        if (this.x != null) {
            return y(view);
        }
        return null;
    }

    public final void d(v5 v5Var, View view) {
        view.getClass();
        super.d(v5Var, view);
        if (view instanceof PreparedLayoutTextView) {
            v5Var.q(((PreparedLayoutTextView) view).getText());
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075 */
    /* JADX WARN: Code duplicated, block: B:41:? */
    public final int n(float f, float f2) {
        Spanned spannedB;
        ju5 ju5Var = this.x;
        if (ju5Var == null) {
            return Integer.MIN_VALUE;
        }
        ArrayList<iu5> arrayList = ju5Var.a;
        if (arrayList.size() == 0) {
            return Integer.MIN_VALUE;
        }
        View view = ((om5) this).q;
        if (!(view instanceof TextView) && !(view instanceof PreparedLayoutTextView)) {
            return Integer.MIN_VALUE;
        }
        float paddingLeft = f - view.getPaddingLeft();
        float paddingTop = f2 - view.getPaddingTop();
        float scrollX = paddingLeft + view.getScrollX();
        float scrollY = paddingTop + view.getScrollY();
        Layout layoutA = A();
        if (layoutA == null) {
            return Integer.MIN_VALUE;
        }
        int offsetForHorizontal = layoutA.getOffsetForHorizontal(layoutA.getLineForVertical((int) scrollY), scrollX);
        ClickableSpan clickableSpan = (ClickableSpan) z(offsetForHorizontal, offsetForHorizontal);
        if (clickableSpan == null || (spannedB = B()) == null) {
            return Integer.MIN_VALUE;
        }
        int spanStart = spannedB.getSpanStart(clickableSpan);
        int spanEnd = spannedB.getSpanEnd(clickableSpan);
        for (iu5 iu5Var : arrayList) {
            if (iu5Var.b == spanStart && iu5Var.c == spanEnd) {
                if (iu5Var != null) {
                    return iu5Var.d;
                }
                return Integer.MIN_VALUE;
            }
        }
        iu5Var = null;
        if (iu5Var != null) {
            return iu5Var.d;
        }
        return Integer.MIN_VALUE;
    }

    public final void o(ArrayList arrayList) {
        ju5 ju5Var = this.x;
        if (ju5Var == null) {
            return;
        }
        int size = ju5Var.a.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    public final boolean s(int i, int i2) {
        iu5 iu5VarA;
        ClickableSpan clickableSpan;
        ju5 ju5Var = this.x;
        if (ju5Var == null || (iu5VarA = ju5Var.a(i)) == null || (clickableSpan = (ClickableSpan) z(iu5VarA.b, iu5VarA.c)) == null || i2 != 16) {
            return false;
        }
        clickableSpan.onClick(((om5) this).q);
        return true;
    }

    public final void u(int i, v5 v5Var) {
        Layout layoutA;
        Rect rect;
        ju5 ju5Var = this.x;
        if (ju5Var == null) {
            v5Var.l("");
            v5Var.i(new Rect(0, 0, 1, 1));
            return;
        }
        iu5 iu5VarA = ju5Var.a(i);
        if (iu5VarA == null) {
            v5Var.l("");
            v5Var.i(new Rect(0, 0, 1, 1));
            return;
        }
        View view = ((om5) this).q;
        if (((view instanceof TextView) || (view instanceof PreparedLayoutTextView)) && (layoutA = A()) != null) {
            int i2 = iu5VarA.b;
            int i3 = iu5VarA.c;
            int lineForOffset = layoutA.getLineForOffset(i2);
            int lineEnd = layoutA.getLineEnd(lineForOffset);
            int lineForOffset2 = layoutA.getLineForOffset(i3);
            int lineEnd2 = layoutA.getLineEnd(lineForOffset2);
            if (i2 > lineEnd || i3 > lineEnd2) {
                rect = null;
            } else {
                Rect rect2 = new Rect();
                double primaryHorizontal = layoutA.getPrimaryHorizontal(i2);
                boolean z = lineForOffset != lineForOffset2;
                layoutA.getLineBounds(lineForOffset, rect2);
                int paddingTop = view.getPaddingTop() + view.getScrollY();
                rect2.top += paddingTop;
                rect2.bottom += paddingTop;
                rect2.left = (int) (((primaryHorizontal + ((double) view.getPaddingLeft())) - ((double) view.getScrollX())) + ((double) rect2.left));
                rect = z ? new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom) : new Rect(rect2.left, rect2.top, (int) layoutA.getPrimaryHorizontal(i3), rect2.bottom);
            }
        } else {
            rect = new Rect(0, 0, view.getWidth(), view.getHeight());
        }
        if (rect == null) {
            v5Var.l("");
            v5Var.i(new Rect(0, 0, 1, 1));
            return;
        }
        v5Var.l(iu5VarA.a);
        v5Var.a(16);
        v5Var.i(rect);
        v5Var.k(true);
        v5Var.o(view.getResources().getString(R.string.link_description));
        lm5.x.getClass();
        v5Var.j(de4.q(lm5.z));
    }

    public final void v(int i, boolean z) {
        iu5 iu5VarA;
        ClickableSpan clickableSpan;
        ju5 ju5Var = this.x;
        if (ju5Var == null || (iu5VarA = ju5Var.a(i)) == null || (clickableSpan = (ClickableSpan) z(iu5VarA.b, iu5VarA.c)) == null) {
            return;
        }
        boolean z2 = clickableSpan instanceof kn5;
        View view = ((om5) this).q;
        if (z2 && (view instanceof TextView)) {
            kn5 kn5Var = (kn5) clickableSpan;
            kn5Var.y = z;
            kn5Var.z = ((TextView) view).getHighlightColor();
            view.invalidate();
            return;
        }
        if (view instanceof PreparedLayoutTextView) {
            if (!z) {
                ((PreparedLayoutTextView) view).a();
                return;
            }
            PreparedLayoutTextView preparedLayoutTextView = (PreparedLayoutTextView) view;
            int i2 = iu5VarA.b;
            int i3 = iu5VarA.c;
            PreparedLayout preparedLayout = preparedLayoutTextView.z;
            if (preparedLayout == null) {
                a66.m("Required value was null.");
                return;
            }
            Layout layout = preparedLayout.a;
            if (i2 < 0 || i3 > layout.getText().length() || i2 >= i3) {
                int length = layout.getText().length();
                StringBuilder sbN = dr0.n(i2, "setSelection start and end are not in valid range. start: ", i3, ", end: ", ", text length: ");
                sbN.append(length);
                throw new IllegalArgumentException(sbN.toString());
            }
            qv4 qv4Var = preparedLayoutTextView.y;
            if (qv4Var == null) {
                Path path = new Path();
                layout.getSelectionPath(i2, i3, path);
                qv4 qv4Var2 = new qv4();
                qv4Var2.x = i2;
                qv4Var2.y = i3;
                qv4Var2.z = path;
                preparedLayoutTextView.y = qv4Var2;
            } else {
                qv4Var.x = i2;
                qv4Var.y = i3;
                layout.getSelectionPath(i2, i3, (Path) qv4Var.z);
            }
            preparedLayoutTextView.invalidate();
        }
    }

    public final Object z(int i, int i2) {
        Spanned spannedB = B();
        if (spannedB == null) {
            return null;
        }
        Object[] spans = spannedB.getSpans(i, i2, ClickableSpan.class);
        spans.getClass();
        if (spans.length == 0) {
            return null;
        }
        return spans[0];
    }
}
