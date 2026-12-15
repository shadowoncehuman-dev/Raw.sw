package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.testranker.android.R;
import defpackage.dr1;
import defpackage.hy2;
import defpackage.nu5;
import defpackage.to;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = "RCTText")
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 Y2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u00042\u00020\u0005:\u0001ZB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)" +
    "\u0010*J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010*J!\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b7\u0010&J'\u00109\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00108\u001a\u000202H\u0007¢\u0006\u0004\b9\u00105J)\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010<\u001a\u00020'H\u0007¢\u0006\u0004\b=\u0010*J7\u0010B\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020-H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030DH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u0010I\u001a\u00020H2\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020-2\u0006\u0010G\u001a\u00020\u0002H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020'H\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00112\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010X¨" +
    "\u0006["}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Loo3;", "Lhy2;", "Lnu5;", "reactTextViewManagerCallback", "<init>", "(Lnu5;)V", "Lz97;", "reactContext", "view", "prepareToRecycleView", "(Lz97;Lcom/facebook/react/views/text/PreparedLayoutTextView;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)V", "context", "createViewInstance", "(Lz97;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Object;)V", "Lot5;", "props", "Lzz6;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Lot5;Lzz6;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/String;)V", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Z)V", "isSelectable", "setSelectable", "", "color", "setSelectionColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Integer;)V", "index", "", "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;ILjava/lang/Integer;)V", "disabled", "setDisabled", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IIII)V", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "parent", "Landroid/view/View;", "child", "addView", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Landroid/view/View;I)V", "getChildAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)Landroid/view/View;",
    "removeViewAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)V", "getChildCount", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)I", "needsCustomLayoutForChildren", "()Z", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "Lnu5;", "Companion", "qa5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreparedLayoutTextViewManager extends BaseViewManager<PreparedLayoutTextView, oo3> implements hy2, nu5 {
    public static final qa5 Companion = new qa5();
    public static final String REACT_CLASS = "RCTText";
    private final nu5 reactTextViewManagerCallback;

    public /* synthetic */ PreparedLayoutTextViewManager(nu5 nu5Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : nu5Var);
    }

    @Override // defpackage.hy2
    public void addView(PreparedLayoutTextView parent, View child, int index) {
        parent.getClass();
        child.getClass();
        parent.addView(child, index);
    }

    public PreparedLayoutTextView createViewInstance(z97 context) {
        context.getClass();
        PreparedLayoutTextView preparedLayoutTextView = new PreparedLayoutTextView(context);
        preparedLayoutTextView.x = dr1.x;
        preparedLayoutTextView.overflow = uy4.y;
        preparedLayoutTextView.setWillNotDraw(false);
        return preparedLayoutTextView;
    }

    @Override // defpackage.hy2
    public View getChildAt(PreparedLayoutTextView parent, int index) {
        parent.getClass();
        return parent.getChildAt(index);
    }

    @Override // defpackage.hy2
    public int getChildCount(PreparedLayoutTextView parent) {
        parent.getClass();
        return parent.getChildCount();
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topTextLayout", y14.R(new Pair("registrationName", "onTextLayout")));
        return exportedCustomDirectEventTypeConstants;
    }

    public String getName() {
        return "RCTText";
    }

    public Class<? extends oo3> getShadowNodeClass() {
        return oo3.class;
    }

    @Override // defpackage.iy2
    public boolean needsCustomLayoutForChildren() {
        return false;
    }

    @Override // defpackage.nu5
    public void onPostProcessSpannable(Spannable text) {
        text.getClass();
        nu5 nu5Var = this.reactTextViewManagerCallback;
        if (nu5Var != null) {
            nu5Var.onPostProcessSpannable(text);
        }
    }

    public PreparedLayoutTextView prepareToRecycleView(z97 reactContext, PreparedLayoutTextView view) {
        reactContext.getClass();
        view.getClass();
        PreparedLayoutTextView preparedLayoutTextView = (PreparedLayoutTextView) super.prepareToRecycleView(reactContext, (View) view);
        if (preparedLayoutTextView != null) {
            if (preparedLayoutTextView.getBackground() instanceof go0) {
                Drawable background = preparedLayoutTextView.getBackground();
                background.getClass();
                preparedLayoutTextView.setBackground(((go0) background).y);
            }
            preparedLayoutTextView.setOverflow(uy4.y);
            preparedLayoutTextView.x = dr1.x;
            preparedLayoutTextView.y = null;
            preparedLayoutTextView.selectionColor = null;
            preparedLayoutTextView.setPreparedLayout(null);
        }
        return preparedLayoutTextView;
    }

    @Override // defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.hy2
    public void removeViewAt(PreparedLayoutTextView parent, int index) {
        parent.getClass();
        parent.removeViewAt(index);
    }

    @ls5(name = "accessible")
    public final void setAccessible(PreparedLayoutTextView view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @ms5(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public final void setBorderColor(PreparedLayoutTextView view, int index, Integer color) {
        view.getClass();
        qx4.M(view, zx3.values()[index], color);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(PreparedLayoutTextView view, int index, float borderRadius) {
        view.getClass();
        qx4.N(view, r30.values()[index], Float.isNaN(borderRadius) ? null : new pq3(borderRadius, qq3.x));
    }

    @ls5(name = "borderStyle")
    public final void setBorderStyle(PreparedLayoutTextView view, String borderStyle) {
        t30 t30VarL;
        view.getClass();
        if (borderStyle == null) {
            t30VarL = null;
        } else {
            t30.x.getClass();
            t30VarL = pr2.l(borderStyle);
        }
        qx4.O(view, t30VarL);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth(PreparedLayoutTextView view, int index, float width) {
        view.getClass();
        qx4.P(view, zx3.values()[index], Float.valueOf(width));
    }

    @ls5(defaultBoolean = false, name = "disabled")
    public final void setDisabled(PreparedLayoutTextView view, boolean disabled) {
        view.getClass();
        view.setEnabled(!disabled);
    }

    @ls5(name = "overflow")
    public final void setOverflow(PreparedLayoutTextView view, String overflow) {
        view.getClass();
        view.setOverflow(kl4.g(uy4.x, overflow));
        to.E(view, z75.B, view.getOverflow());
    }

    public void setPadding(PreparedLayoutTextView view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    @ls5(defaultBoolean = false, name = "selectable")
    public final void setSelectable(PreparedLayoutTextView view, boolean isSelectable) {
        view.getClass();
        if (isSelectable) {
            a66.m("selectable Text should use SelectableTextViewManager instead of PreparedLayoutViewManager");
        }
    }

    @ls5(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(PreparedLayoutTextView view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setSelectionColor(color);
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setSelectionColor(Integer.valueOf(vj8.k(context)));
    }

    public void updateExtraData(PreparedLayoutTextView view, Object extraData) {
        view.getClass();
        extraData.getClass();
        a67 a67Var = new a67("PreparedLayoutTextViewManager.updateExtraData");
        try {
            PreparedLayout preparedLayout = (PreparedLayout) extraData;
            Layout layout = preparedLayout.a;
            view.setPreparedLayout(preparedLayout);
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                ju5 ju5Var = new ju5((Spanned) text);
                if (ju5Var.a.size() <= 0) {
                    ju5Var = null;
                }
                view.setTag(R.id.accessibility_links, ju5Var);
                int i = ku5.y;
                nw7.p(view, new ku5(view.getImportantForAccessibility(), view, view.isFocusable()));
            }
            j93.e(a67Var, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(a67Var, th);
                throw th2;
            }
        }
    }

    public Object updateState(PreparedLayoutTextView view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        zx5 zx5Var = stateWrapper instanceof zx5 ? (zx5) stateWrapper : null;
        if (zx5Var != null) {
            return zx5Var.getStateDataReference();
        }
        return null;
    }

    public void updateViewAccessibility(PreparedLayoutTextView view) {
        view.getClass();
        int i = ku5.y;
        g07.C(view.getImportantForAccessibility(), view, view.isFocusable());
    }

    public PreparedLayoutTextViewManager() {
        this(null, 1, null);
    }

    public PreparedLayoutTextViewManager(nu5 nu5Var) {
        this.reactTextViewManagerCallback = nu5Var;
        setupViewRecycling();
    }
}
