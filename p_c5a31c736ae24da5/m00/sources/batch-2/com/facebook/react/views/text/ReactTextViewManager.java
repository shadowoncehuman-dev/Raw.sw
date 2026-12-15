package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextDirectionHeuristics;
import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.testranker.android.R;
import defpackage.iy2;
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
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001sB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006" +
    "\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0017\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J7\u00107\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u0002022\u0006\u00106\u001a\u000202H\u0016¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\"H\u0007¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010?\u001a\u000202H\u0007¢\u0006\u0004\b@\u0010AJ!\u0010C\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010B\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bC\u0010;J\u001f\u0010E\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\"H\u0007¢\u0006\u0004\bE\u0010>J\u001f\u0010H\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010J\u001a\u00020FH\u0007¢\u0006\u0004\bK\u0010IJ!\u0010M\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bM\u0010;J\u001f\u0010O\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\"H\u0007¢\u0006\u0004\bO\u0010>J!\u0010Q\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bT\u0010;J'\u0010W\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010U" +
    "\u001a\u0002022\u0006\u0010V\u001a\u00020FH\u0007¢\u0006\u0004\bW\u0010XJ!\u0010Z\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010Y\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bZ\u0010;J'\u0010\\\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010U\u001a\u0002022\u0006\u0010[\u001a\u00020FH\u0007¢\u0006\u0004\b\\\u0010XJ)\u0010]\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010U\u001a\u0002022\b\u0010P\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b]\u0010^J\u001f\u0010`\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\"H\u0007¢\u0006\u0004\b`\u0010>J\u001f\u0010b\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\"H\u0007¢\u0006\u0004\bb\u0010>J!\u0010d\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010c\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bd\u0010;J'\u0010g\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010l\u001a\u00020k2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bl\u0010mR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\b¨\u0006t"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lhu5;", "Loo3;", "Liy2;", "Lnu5;", "reactTextViewManagerCallback", "<init>", "(Lnu5;)V", "Lz97;", "reactContext", "view", "prepareToRecycleView", "(Lz97;Lhu5;)Lhu5;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lhu5;)V", "context", "createViewInstance", "(Lz97;)Lhu5;", "", "extraData", "updateExtraData", "(Lhu5;Ljava/lang/Object;)V", "createShadowNodeInstance", "()Loo3;", "(Lnu5;)Loo3;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "onAfterUpdateTransaction", "", "needsCustomLayoutForChildren", "()Z", "Lot5;", "props",
    "Lzz6;", "stateWrapper", "updateState", "(Lhu5;Lot5;Lzz6;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "", "left", "top", "right", "bottom", "setPadding", "(Lhu5;IIII)V", "overflow", "setOverflow", "(Lhu5;Ljava/lang/String;)V", "accessible", "setAccessible", "(Lhu5;Z)V", "numberOfLines", "setNumberOfLines", "(Lhu5;I)V", "ellipsizeMode", "setEllipsizeMode", "adjustsFontSizeToFit", "setAdjustFontSizeToFit", "", "fontSize", "setFontSize", "(Lhu5;F)V", "letterSpacing", "setLetterSpacing", "textAlignVertical", "setTextAlignVertical", "isSelectable", "setSelectable", "color", "setSelectionColor", "(Lhu5;Ljava/lang/Integer;)V", "frequency", "setAndroidHyphenationFrequency", "index", "borderRadius", "setBorderRadius", "(Lhu5;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lhu5;ILjava/lang/Integer;)V", "includepad", "setIncludeFontPadding", "disabled", "setDisabled", "type", "setDataDetectorType", "Lg14;", "state", "getReactTextUpdate", "(Lhu5;Lot5;Lg14;)Ljava/lang/Object;", "Lcom/facebook/react/views/text/PreparedLayout;", "preparedLayout", "Lfu5;", "getReactTextUpdateFromPreparedLayout", "(Lhu5;Lcom/facebook/react/views/text/PreparedLayout;)Lfu5;", "Lnu5;", "getReactTextViewManagerCallback", "()Lnu5;", "setReactTextViewManagerCallback", "Companion", "lu5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactTextViewManager extends BaseViewManager<hu5, oo3> implements iy2, nu5 {
    public static final lu5 Companion = new lu5();
    public static final String REACT_CLASS = "RCTText";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private nu5 reactTextViewManagerCallback;

    public ReactTextViewManager(nu5 nu5Var) {
        this.reactTextViewManagerCallback = nu5Var;
        if (ak4.c.enableViewRecyclingForText()) {
            setupViewRecycling();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008d */
    /* JADX WARN: Code duplicated, block: B:4:0x003f */
    private final Object getReactTextUpdate(hu5 view, ot5 props, g14 state) {
        int i;
        int i2;
        g14 g14VarJ = state.J(0);
        g14 g14VarJ2 = state.J(1);
        r41 r41Var = n97.a;
        AssetManager assets = view.getContext().getAssets();
        assets.getClass();
        Context context = view.getContext();
        context.getClass();
        Spannable spannableH = n97.h(assets, yh7.p(context), g14VarJ, this.reactTextViewManagerCallback, null);
        view.setSpanned(spannableH);
        view.setMinimumFontSize((float) g14VarJ2.getDouble(6));
        view.setPreparedLayout(null);
        String string = g14VarJ2.getString(2);
        if (string == null) {
            i = 1;
        } else if (string.equals("simple")) {
            i = 0;
        } else if (string.equals("balanced")) {
            i = 2;
        } else {
            i = 1;
        }
        int i3 = Build.VERSION.SDK_INT;
        int iA = i3 < 26 ? 0 : gu5.a(view);
        Layout.Alignment alignmentI = n97.i(g14VarJ, spannableH, n97.j(g14VarJ));
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannableH, 0, spannableH.length());
        int i4 = m97.a[alignmentI.ordinal()];
        int i5 = 3;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    c82.b();
                    return null;
                }
                i5 = 1;
            } else if (!zIsRtl) {
                i5 = 5;
            }
        } else if (zIsRtl) {
            i5 = 5;
        }
        props.getClass();
        ReadableMap readableMap = props.a;
        if (readableMap.hasKey("textAlign")) {
            i2 = (!"justify".equals(readableMap.getString("textAlign")) || i3 < 26) ? 0 : 1;
        } else {
            i2 = iA;
        }
        return new fu5(spannableH, -1, i5, i, i2);
    }

    private final fu5 getReactTextUpdateFromPreparedLayout(hu5 view, PreparedLayout preparedLayout) {
        Layout layout = preparedLayout.a;
        CharSequence text = layout.getText();
        text.getClass();
        Spannable spannableString = text instanceof Spannable ? (Spannable) text : new SpannableString(text);
        view.setSpanned(spannableString);
        view.setPreparedLayout(preparedLayout);
        int i = mu5.a[layout.getAlignment().ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = i != 2 ? 8388611 : 8388613;
        }
        return new fu5(spannableString, -1, i2, preparedLayout.e, preparedLayout.f);
    }

    public oo3 createShadowNodeInstance() {
        return new oo3();
    }

    public hu5 createViewInstance(z97 context) {
        context.getClass();
        hu5 hu5Var = new hu5(context, null);
        hu5Var.N = uy4.y;
        hu5Var.k();
        return hu5Var;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(y14.R(new Pair("topTextLayout", bv0.p("registrationName", "onTextLayout"))));
        return exportedCustomDirectEventTypeConstants;
    }

    public String getName() {
        return "RCTText";
    }

    public final nu5 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    public Class<oo3> getShadowNodeClass() {
        return oo3.class;
    }

    @Override // defpackage.iy2
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    public void onAfterUpdateTransaction(hu5 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        view.setEllipsize((view.E == Integer.MAX_VALUE || view.G) ? null : view.F);
    }

    @Override // defpackage.nu5
    public void onPostProcessSpannable(Spannable text) {
        text.getClass();
        nu5 nu5Var = this.reactTextViewManagerCallback;
        if (nu5Var != null) {
            nu5Var.onPostProcessSpannable(text);
        }
    }

    public hu5 prepareToRecycleView(z97 reactContext, hu5 view) {
        reactContext.getClass();
        view.getClass();
        hu5 hu5Var = (hu5) super.prepareToRecycleView(reactContext, (View) view);
        if (hu5Var != null) {
            hu5Var.l();
            setSelectionColor(hu5Var, null);
        }
        return hu5Var;
    }

    @ls5(name = "accessible")
    public final void setAccessible(hu5 view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @ls5(name = "adjustsFontSizeToFit")
    public final void setAdjustFontSizeToFit(hu5 view, boolean adjustsFontSizeToFit) {
        view.getClass();
        view.setAdjustFontSizeToFit(adjustsFontSizeToFit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r4.equals("none") == false) goto L21;
     */
    @ls5(name = "android_hyphenationFrequency")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAndroidHyphenationFrequency(hu5 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            r2 = 0
            if (r4 == 0) goto L4d
            int r0 = r4.hashCode()
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L31
            r1 = 3154575(0x30228f, float:4.420501E-39)
            if (r0 == r1) goto L23
            r1 = 3387192(0x33af38, float:4.746467E-39)
            if (r0 == r1) goto L1a
            goto L39
        L1a:
            java.lang.String r0 = "none"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4d
            goto L39
        L23:
            java.lang.String r0 = "full"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2c
            goto L39
        L2c:
            r2 = 2
            r3.setHyphenationFrequency(r2)
            return
        L31:
            java.lang.String r0 = "normal"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
        L39:
            java.lang.String r0 = "Invalid android_hyphenationFrequency: "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            g12.s(r0, r4)
            r3.setHyphenationFrequency(r2)
            return
        L48:
            r2 = 1
            r3.setHyphenationFrequency(r2)
            return
        L4d:
            r3.setHyphenationFrequency(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.setAndroidHyphenationFrequency(hu5, java.lang.String):void");
    }

    @ms5(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(hu5 view, int index, Integer color) {
        view.getClass();
        qx4.M(view, zx3.values()[index], color);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(hu5 view, int index, float borderRadius) {
        view.getClass();
        qx4.N(view, r30.values()[index], Float.isNaN(borderRadius) ? null : new pq3(borderRadius, qq3.x));
    }

    @ls5(name = "borderStyle")
    public final void setBorderStyle(hu5 view, String borderStyle) {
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
    public final void setBorderWidth(hu5 view, int index, float width) {
        view.getClass();
        qx4.P(view, zx3.values()[index], Float.valueOf(width));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "dataDetectorType")
    public final void setDataDetectorType(hu5 view, String type) {
        view.getClass();
        if (type != null) {
            switch (type.hashCode()) {
                case -1192969641:
                    if (type.equals("phoneNumber")) {
                        view.setLinkifyMask(4);
                        return;
                    }
                    break;
                case 96673:
                    if (type.equals("all")) {
                        view.setLinkifyMask(15);
                        return;
                    }
                    break;
                case 3321850:
                    if (type.equals("link")) {
                        view.setLinkifyMask(1);
                        return;
                    }
                    break;
                case 96619420:
                    if (type.equals("email")) {
                        view.setLinkifyMask(2);
                        return;
                    }
                    break;
            }
        }
        view.setLinkifyMask(0);
    }

    @ls5(defaultBoolean = false, name = "disabled")
    public final void setDisabled(hu5 view, boolean disabled) {
        view.getClass();
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        if (r2.equals("tail") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "ellipsizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setEllipsizeMode(hu5 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L52
            int r0 = r2.hashCode()
            switch(r0) {
                case -1074341483: goto L33;
                case 3056464: goto L25;
                case 3198432: goto L16;
                case 3552336: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3b
        Ld:
            java.lang.String r0 = "tail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L52
            goto L3b
        L16:
            java.lang.String r0 = "head"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1f
            goto L3b
        L1f:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.START
            r1.setEllipsizeLocation(r0)
            return
        L25:
            java.lang.String r0 = "clip"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2e
            goto L3b
        L2e:
            r0 = 0
            r1.setEllipsizeLocation(r0)
            return
        L33:
            java.lang.String r0 = "middle"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4c
        L3b:
            java.lang.String r0 = "Invalid ellipsizeMode: "
            java.lang.String r0 = r0.concat(r2)
            java.lang.String r2 = "ReactNative"
            g12.s(r2, r0)
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r1.setEllipsizeLocation(r0)
            return
        L4c:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.MIDDLE
            r1.setEllipsizeLocation(r0)
            return
        L52:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r1.setEllipsizeLocation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.setEllipsizeMode(hu5, java.lang.String):void");
    }

    @ls5(name = "fontSize")
    public final void setFontSize(hu5 view, float fontSize) {
        view.getClass();
        view.setFontSize(fontSize);
    }

    @ls5(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(hu5 view, boolean includepad) {
        view.getClass();
        view.setIncludeFontPadding(includepad);
    }

    @ls5(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(hu5 view, float letterSpacing) {
        view.getClass();
        view.setLetterSpacing(letterSpacing);
    }

    @ls5(defaultInt = Integer.MAX_VALUE, name = "numberOfLines")
    public final void setNumberOfLines(hu5 view, int numberOfLines) {
        view.getClass();
        view.setNumberOfLines(numberOfLines);
    }

    @ls5(name = "overflow")
    public final void setOverflow(hu5 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
        uy4 overflow2 = view.getOverflow();
        overflow2.getClass();
        to.E(view, z75.B, overflow2);
    }

    public void setPadding(hu5 view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    public final void setReactTextViewManagerCallback(nu5 nu5Var) {
        this.reactTextViewManagerCallback = nu5Var;
    }

    @ls5(name = "selectable")
    public final void setSelectable(hu5 view, boolean isSelectable) {
        view.getClass();
        view.setTextIsSelectable(isSelectable);
    }

    @ls5(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(hu5 view, Integer color) {
        int iK;
        view.getClass();
        if (color != null) {
            iK = color.intValue();
        } else {
            Context context = view.getContext();
            context.getClass();
            iK = vj8.k(context);
        }
        view.setHighlightColor(iK);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r3.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlignVertical(hu5 r2, java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            r1 = 0
            if (r3 == 0) goto L52
            int r0 = r3.hashCode()
            switch(r0) {
                case -1383228885: goto L35;
                case -1364013995: goto L26;
                case 115029: goto L17;
                case 3005871: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L3d
        Le:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L52
            goto L3d
        L17:
            java.lang.String r0 = "top"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L20
            goto L3d
        L20:
            r1 = 48
            r2.setGravityVertical(r1)
            return
        L26:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2f
            goto L3d
        L2f:
            r1 = 16
            r2.setGravityVertical(r1)
            return
        L35:
            java.lang.String r0 = "bottom"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
        L3d:
            java.lang.String r0 = "Invalid textAlignVertical: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            g12.s(r0, r3)
            r2.setGravityVertical(r1)
            return
        L4c:
            r1 = 80
            r2.setGravityVertical(r1)
            return
        L52:
            r2.setGravityVertical(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.setTextAlignVertical(hu5, java.lang.String):void");
    }

    public void updateExtraData(hu5 view, Object extraData) {
        view.getClass();
        extraData.getClass();
        a67 a67Var = new a67("ReactTextViewManager.updateExtraData");
        try {
            fu5 fu5Var = (fu5) extraData;
            Spannable spannable = fu5Var.a;
            view.setText(fu5Var);
            ju5 ju5Var = new ju5(spannable);
            if (ju5Var.a.size() <= 0) {
                ju5Var = null;
            }
            view.setTag(R.id.accessibility_links, ju5Var);
            int i = ku5.y;
            nw7.p(view, new ku5(view.getImportantForAccessibility(), view, view.isFocusable()));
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

    public Object updateState(hu5 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        a67 a67Var = new a67("ReactTextViewManager.updateState");
        try {
            zx5 zx5Var = stateWrapper instanceof zx5 ? (zx5) stateWrapper : null;
            Object stateDataReference = zx5Var != null ? zx5Var.getStateDataReference() : null;
            if (stateDataReference instanceof PreparedLayout) {
                fu5 reactTextUpdateFromPreparedLayout = getReactTextUpdateFromPreparedLayout(view, (PreparedLayout) stateDataReference);
                j93.e(a67Var, null);
                return reactTextUpdateFromPreparedLayout;
            }
            ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
            Object reactTextUpdate = stateDataMapBuffer != null ? getReactTextUpdate(view, props, stateDataMapBuffer) : null;
            j93.e(a67Var, null);
            return reactTextUpdate;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                j93.e(a67Var, th);
                throw th2;
            }
        }
    }

    public void updateViewAccessibility(hu5 view) {
        view.getClass();
        int i = ku5.y;
        g07.C(view.getImportantForAccessibility(), view, view.isFocusable());
    }

    public final oo3 createShadowNodeInstance(nu5 reactTextViewManagerCallback) {
        return new oo3();
    }

    public /* synthetic */ ReactTextViewManager(nu5 nu5Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : nu5Var);
    }

    public ReactTextViewManager() {
        this(null, 1, null);
    }
}
