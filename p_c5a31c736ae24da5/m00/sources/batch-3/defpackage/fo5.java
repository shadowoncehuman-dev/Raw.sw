package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.QwertyKeyListener;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import expo.modules.notifications.R;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fo5 extends vf {
    public static final QwertyKeyListener q0;
    public final InputMethodManager D;
    public final String E;
    public boolean F;
    public final int G;
    public final int H;
    public int I;
    public CopyOnWriteArrayList J;
    public int K;
    public int L;
    public String M;
    public List N;
    public boolean O;
    public ti6 P;
    public gt0 Q;
    public mg6 R;
    public bo5 S;
    public boolean T;
    public boolean U;
    public final wl6 V;
    public boolean W;
    public String a0;
    public int b0;
    public int c0;
    public String d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public String i0;
    public uy4 j0;
    public boolean k0;
    public zz6 l0;
    public boolean m0;
    public EventDispatcher n0;
    public co5 o0;
    public String p0;

    static {
        QwertyKeyListener instanceForFullKeyboard = QwertyKeyListener.getInstanceForFullKeyboard();
        instanceForFullKeyboard.getClass();
        q0 = instanceForFullKeyboard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo5(z97 z97Var) {
        super(z97Var, null, R.attr.editTextStyle);
        z97Var.getClass();
        this.E = fo5.class.getSimpleName();
        this.b0 = -1;
        this.c0 = -1;
        this.j0 = uy4.y;
        Object systemService = z97Var.getSystemService("input_method");
        systemService.getClass();
        this.D = (InputMethodManager) systemService;
        this.G = getGravity() & 8388615;
        this.H = getGravity() & 112;
        this.I = 0;
        this.F = false;
        this.O = false;
        this.J = null;
        this.K = getInputType();
        if (this.S == null) {
            this.S = new bo5();
        }
        this.R = null;
        wl6 wl6Var = new wl6();
        wl6Var.b = true;
        wl6Var.c = Float.NaN;
        wl6Var.d = Float.NaN;
        wl6Var.e = Float.NaN;
        wl6Var.g = u97.C;
        wl6Var.f = Float.NaN;
        this.V = wl6Var;
        b();
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 27) {
            setLayerType(1, null);
        }
        nw7.p(this, new eo5(this, isFocusable(), getImportantForAccessibility()));
        do5 do5Var = new do5(this);
        setCustomSelectionActionModeCallback(do5Var);
        setCustomInsertionActionModeCallback(do5Var);
    }

    private final co5 getTextWatcherDelegator() {
        if (this.o0 == null) {
            this.o0 = new co5(this);
        }
        return this.o0;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher textWatcher) {
        textWatcher.getClass();
        if (this.J == null) {
            this.J = new CopyOnWriteArrayList();
            super.addTextChangedListener(getTextWatcherDelegator());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.J;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(textWatcher);
        }
    }

    public final void b() {
        wl6 wl6Var = this.V;
        setTextSize(0, wl6Var.a());
        float fB = wl6Var.b();
        if (Float.isNaN(fB)) {
            return;
        }
        setLetterSpacing(fB);
    }

    public final int c(int i) {
        int length = 0;
        if (getText() != null) {
            Editable text = getText();
            if (text == null) {
                a66.m("Required value was null.");
                return 0;
            }
            length = text.length();
        }
        return (int) Math.max(0.0d, Math.min(i, length));
    }

    public final void d() {
        if (Build.VERSION.SDK_INT > 28 || !isInTouchMode()) {
            clearFocus();
        } else {
            View rootView = getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                int descendantFocusability = viewGroup.getDescendantFocusability();
                viewGroup.setDescendantFocusability(393216);
                clearFocus();
                viewGroup.setDescendantFocusability(descendantFocusability);
            } else {
                clearFocus();
            }
        }
        this.D.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    public final boolean e() {
        return (getInputType() & 131072) != 0;
    }

    public final void f(int i, int i2) {
        if (i == -1 || i2 == -1) {
            return;
        }
        super.setSelection(c(i), c(i2));
    }

    public final void finalize() {
        r41 r41Var = n97.a;
        n97.b.remove(Integer.valueOf(getId()));
    }

    public final void g(fu5 fu5Var) {
        wl6 wl6Var;
        boolean z;
        if ((getInputType() & 144) == 0 || !TextUtils.equals(getText(), fu5Var.a)) {
            int i = fu5Var.b;
            Spannable spannable = fu5Var.a;
            if (i >= this.I) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
                Editable text = getText();
                if (text == null) {
                    a66.m("Required value was null.");
                    return;
                }
                boolean z2 = false;
                Object[] spans = text.getSpans(0, length(), Object.class);
                int length = spans.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Object obj = spans[i2];
                    int spanFlags = text.getSpanFlags(obj);
                    boolean z3 = (spanFlags & 33) != 33 ? z2 : true;
                    if (obj instanceof mt5) {
                        text.removeSpan(obj);
                    }
                    if (z3) {
                        int spanStart = text.getSpanStart(obj);
                        int spanEnd = text.getSpanEnd(obj);
                        text.removeSpan(obj);
                        if (spanStart <= spannableStringBuilder.length() && spanEnd <= spannableStringBuilder.length()) {
                            int i3 = spanStart;
                            while (true) {
                                if (i3 >= spanEnd) {
                                    spannableStringBuilder.setSpan(obj, spanStart, spanEnd, spanFlags);
                                    break;
                                } else if (text.charAt(i3) != spannableStringBuilder.charAt(i3)) {
                                    break;
                                } else {
                                    i3++;
                                }
                            }
                        }
                    }
                    i2++;
                    z2 = false;
                }
                a3 a3VarP = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), jm5.class));
                while (true) {
                    boolean zHasNext = a3VarP.hasNext();
                    wl6Var = this.V;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = a3VarP.next();
                    jm5 jm5Var = (jm5) next;
                    jm5Var.getClass();
                    if (jm5Var.getSize() == wl6Var.a()) {
                        spannableStringBuilder.removeSpan(next);
                    }
                }
                a3 a3VarP2 = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fn5.class));
                while (a3VarP2.hasNext()) {
                    Object next2 = a3VarP2.next();
                    fn5 fn5Var = (fn5) next2;
                    fn5Var.getClass();
                    int backgroundColor = fn5Var.getBackgroundColor();
                    Integer numW = qx4.w(this);
                    if (numW != null && backgroundColor == numW.intValue()) {
                        spannableStringBuilder.removeSpan(next2);
                    }
                }
                a3 a3VarP3 = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lo5.class));
                while (a3VarP3.hasNext()) {
                    Object next3 = a3VarP3.next();
                    lo5 lo5Var = (lo5) next3;
                    lo5Var.getClass();
                    if (lo5Var.getForegroundColor() == getCurrentTextColor()) {
                        spannableStringBuilder.removeSpan(next3);
                    }
                }
                a3 a3VarP4 = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nt5.class));
                while (a3VarP4.hasNext()) {
                    Object next4 = a3VarP4.next();
                    if ((getPaintFlags() & 16) != 0) {
                        spannableStringBuilder.removeSpan(next4);
                    }
                }
                a3 a3VarP5 = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ou5.class));
                while (a3VarP5.hasNext()) {
                    Object next5 = a3VarP5.next();
                    if ((getPaintFlags() & 8) != 0) {
                        spannableStringBuilder.removeSpan(next5);
                    }
                }
                a3 a3VarP6 = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cz0.class));
                while (a3VarP6.hasNext()) {
                    Object next6 = a3VarP6.next();
                    cz0 cz0Var = (cz0) next6;
                    cz0Var.getClass();
                    if (cz0Var.x == wl6Var.b()) {
                        spannableStringBuilder.removeSpan(next6);
                    }
                }
                int i4 = this.c0;
                int i5 = i4 == -1 ? 0 : i4;
                int i6 = this.b0;
                if (i6 == -1) {
                    i6 = 400;
                }
                a3 a3VarP7 = ua1.p(spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), iz0.class));
                while (a3VarP7.hasNext()) {
                    Object next7 = a3VarP7.next();
                    iz0 iz0Var = (iz0) next7;
                    iz0Var.getClass();
                    int i7 = iz0Var.x;
                    if (i7 == -1) {
                        i7 = 0;
                    }
                    if (i7 == i5 && t73.d(iz0Var.B, this.a0)) {
                        int i8 = iz0Var.y;
                        if (i8 == -1) {
                            i8 = 400;
                        }
                        if (i8 == i6 && t73.d(iz0Var.z, getFontFeatureSettings()) && t73.d(iz0Var.A, this.d0)) {
                            spannableStringBuilder.removeSpan(next7);
                        }
                    }
                }
                this.m0 = true;
                if (spannable.length() == 0) {
                    setText((CharSequence) null);
                    z = false;
                } else {
                    Editable text2 = getText();
                    if (text2 == null) {
                        a66.m("Required value was null.");
                        return;
                    } else {
                        z = false;
                        text2.replace(0, length(), spannableStringBuilder);
                    }
                }
                this.m0 = z;
                int breakStrategy = getBreakStrategy();
                int i9 = fu5Var.d;
                if (breakStrategy != i9) {
                    setBreakStrategy(i9);
                }
                l();
            }
        }
    }

    public final boolean getDisableFullscreenUI() {
        return this.O;
    }

    public final boolean getDisableTextDiffing$ReactAndroid() {
        return this.m0;
    }

    public final List<String> getDragAndDropFilter() {
        return this.N;
    }

    public final int getGravityHorizontal$ReactAndroid() {
        return getGravity() & 8388615;
    }

    public final int getGravityVertical$ReactAndroid() {
        return getGravity() & 112;
    }

    public final int getNativeEventCount() {
        return this.I;
    }

    public final uy4 getOverflow$ReactAndroid() {
        return this.j0;
    }

    public final String getParsedFontVariationSettings$ReactAndroid() {
        return this.d0;
    }

    public final String getReturnKeyType() {
        return this.p0;
    }

    public final int getStagedAutoCapitalize$ReactAndroid() {
        return this.L;
    }

    public final int getStagedInputType() {
        return this.K;
    }

    public final zz6 getStateWrapper() {
        return this.l0;
    }

    public final String getSubmitBehavior() {
        return this.M;
    }

    public final void h() {
        if (this.W) {
            this.W = false;
            Typeface typeface = getTypeface();
            int i = this.c0;
            int i2 = this.b0;
            String str = this.a0;
            AssetManager assets = getContext().getAssets();
            assets.getClass();
            setTypeface(yh7.d(typeface, i, i2, str, assets));
            if (Build.VERSION.SDK_INT >= 26) {
                setFontVariationSettings(this.d0);
            }
            boolean z = (this.c0 == -1 && this.b0 == -1 && this.a0 == null && getFontFeatureSettings() == null && this.d0 == null) ? false : true;
            setPaintFlags(z ? getPaintFlags() | 128 : getPaintFlags() & (-129));
            setPaintFlags(z ? getPaintFlags() | 64 : getPaintFlags() & (-65));
        }
    }

    public final void i() {
        gt0 gt0Var = this.Q;
        if (gt0Var != null) {
            yt5 yt5Var = (yt5) gt0Var;
            fo5 fo5Var = (fo5) yt5Var.a;
            int width = fo5Var.getWidth();
            int height = fo5Var.getHeight();
            if (fo5Var.getLayout() != null) {
                width = fo5Var.getCompoundPaddingRight() + fo5Var.getLayout().getWidth() + fo5Var.getCompoundPaddingLeft();
                height = fo5Var.getCompoundPaddingBottom() + fo5Var.getLayout().getHeight() + fo5Var.getCompoundPaddingTop();
            }
            if (width != yt5Var.d || height != yt5Var.e) {
                yt5Var.e = height;
                yt5Var.d = width;
                EventDispatcher eventDispatcher = (EventDispatcher) yt5Var.b;
                if (eventDispatcher != null) {
                    eventDispatcher.e(new pn5(ak4.A(width), yt5Var.c, ak4.A(height), fo5Var.getId()));
                }
            }
        }
        ReactContext reactContextQ = t73.q(this);
        if (this.l0 != null || reactContextQ.isBridgeless()) {
            return;
        }
        dk4 dk4Var = new dk4(4);
        new SpannableStringBuilder(getText());
        getTextSize();
        getMinLines();
        getMaxLines();
        getInputType();
        getBreakStrategy();
        getHint();
        UIManagerModule uIManagerModule = (UIManagerModule) reactContextQ.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.setViewLocalData(getId(), dk4Var);
        }
    }

    @Override // android.view.View
    public final boolean isLayoutRequested() {
        return false;
    }

    public final boolean j() {
        boolean zRequestFocus = requestFocus(130, null);
        if (isInTouchMode() && getShowSoftInputOnFocus()) {
            this.D.showSoftInput(this, 0);
        }
        return zRequestFocus;
    }

    public final boolean k() {
        String str = this.M;
        if (str == null) {
            return !e();
        }
        return str.equals("submit") || str.equals("blurAndSubmit");
    }

    public final void l() {
        if (this.l0 == null || getId() == -1) {
            return;
        }
        Editable text = getText();
        boolean z = text == null || text.length() == 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (text != null && !z) {
            try {
                spannableStringBuilder.append(text.subSequence(0, text.length()));
            } catch (IndexOutOfBoundsException e) {
                ReactSoftExceptionLogger.logSoftException(this.E, e);
            }
        }
        if (z && getHint() != null) {
            CharSequence hint = getHint();
            hint.getClass();
            if (hint.length() > 0) {
                spannableStringBuilder.append(getHint());
            }
        }
        wl6 wl6Var = this.V;
        spannableStringBuilder.setSpan(new jm5(wl6Var.a()), 0, spannableStringBuilder.length(), 16711698);
        spannableStringBuilder.setSpan(new lo5(getCurrentTextColor()), 0, spannableStringBuilder.length(), 16711698);
        Integer numW = qx4.w(this);
        if (numW != null && numW.intValue() != 0) {
            spannableStringBuilder.setSpan(new fn5(numW.intValue()), 0, spannableStringBuilder.length(), 16711698);
        }
        int paintFlags = getPaintFlags() & 16;
        r87 r87Var = r87.y;
        if (paintFlags != 0) {
            spannableStringBuilder.setSpan(new nt5(0, r87Var), 0, spannableStringBuilder.length(), 16711698);
        }
        if ((getPaintFlags() & 8) != 0) {
            spannableStringBuilder.setSpan(new ou5(0, r87Var), 0, spannableStringBuilder.length(), 16711698);
        }
        float fB = wl6Var.b();
        if (!Float.isNaN(fB)) {
            spannableStringBuilder.setSpan(new cz0(fB), 0, spannableStringBuilder.length(), 16711698);
        }
        if (this.c0 != -1 || this.b0 != -1 || this.a0 != null || getFontFeatureSettings() != null || this.d0 != null) {
            int i = this.c0;
            int i2 = this.b0;
            String fontFeatureSettings = getFontFeatureSettings();
            String str = this.d0;
            String str2 = this.a0;
            AssetManager assets = getContext().getAssets();
            assets.getClass();
            Context context = getContext();
            context.getClass();
            spannableStringBuilder.setSpan(new iz0(i, i2, fontFeatureSettings, str, str2, assets, yh7.p(context)), 0, spannableStringBuilder.length(), 16711698);
        }
        float fC = wl6Var.c();
        if (!Float.isNaN(fC)) {
            spannableStringBuilder.setSpan(new dz0(fC), 0, spannableStringBuilder.length(), 16711698);
        }
        spannableStringBuilder.setSpan(new eu5(new TextPaint(getPaint())), 0, spannableStringBuilder.length(), 18);
        r41 r41Var = n97.a;
        n97.b.put(Integer.valueOf(getId()), spannableStringBuilder);
    }

    public final void m() {
        String str = this.p0;
        int i = 6;
        if (str != null) {
            switch (str.hashCode()) {
                case -1273775369:
                    if (str.equals("previous")) {
                        i = 7;
                    }
                    break;
                case -906336856:
                    if (str.equals("search")) {
                        i = 3;
                    }
                    break;
                case 3304:
                    if (str.equals("go")) {
                        i = 2;
                    }
                    break;
                case 3089282:
                    str.equals("done");
                    break;
                case 3377907:
                    if (str.equals("next")) {
                        i = 5;
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        i = 1;
                    }
                    break;
                case 3526536:
                    if (str.equals("send")) {
                        i = 4;
                    }
                    break;
            }
        }
        if (this.O) {
            i |= 33554432;
        }
        setImeOptions(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        setTextIsSelectable(true);
        f(selectionStart, selectionEnd);
        if (this.e0 && !this.g0) {
            j();
        }
        this.g0 = true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        gr5 gr5Var = ak4.c;
        if (gr5Var.enableBridgelessArchitecture() && gr5Var.enableFontScaleChangesUpdatingLayout()) {
            b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean zEquals;
        editorInfo.getClass();
        ReactContext reactContextQ = t73.q(this);
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && this.U) {
            EventDispatcher eventDispatcher = this.n0;
            if (eventDispatcher == null) {
                a66.m("Required value was null.");
                return null;
            }
            inputConnectionOnCreateInputConnection = new go5((kq1) inputConnectionOnCreateInputConnection, reactContextQ, this, eventDispatcher);
        }
        if (e()) {
            String str = this.M;
            if (str == null) {
                zEquals = !e();
            } else {
                zEquals = str.equals("blurAndSubmit");
            }
            if (zEquals || k()) {
                editorInfo.imeOptions &= -1073741825;
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        dragEvent.getClass();
        List list = this.N;
        if (list != null && dragEvent.getAction() == 1) {
            if (list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    return false;
                }
            } while (!dragEvent.getClipDescription().hasMimeType((String) it.next()));
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout;
        canvas.getClass();
        if (this.j0 != uy4.y) {
            qx4.e(this, canvas, null);
        }
        Editable text = getText();
        Spanned spanned = text != null ? text : null;
        if (spanned != null && (layout = getLayout()) != null) {
            int i = 0;
            bd0[] bd0VarArr = (bd0[]) spanned.getSpans(0, spanned.length(), bd0.class);
            bd0VarArr.getClass();
            if (bd0VarArr.length != 0) {
                float compoundPaddingLeft = getCompoundPaddingLeft();
                float extendedPaddingTop = getExtendedPaddingTop();
                int iSave = canvas.save();
                canvas.translate(compoundPaddingLeft, extendedPaddingTop);
                int i2 = 0;
                while (i2 < bd0VarArr.length) {
                    try {
                        int i3 = i2 + 1;
                        try {
                            bd0 bd0Var = bd0VarArr[i2];
                            spanned.getSpanStart(bd0Var);
                            spanned.getSpanEnd(bd0Var);
                            bd0Var.getClass();
                            i2 = i3;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave);
                        throw th;
                    }
                }
                canvas.restoreToCount(iSave);
                super.onDraw(canvas);
                float compoundPaddingLeft2 = getCompoundPaddingLeft();
                float extendedPaddingTop2 = getExtendedPaddingTop();
                int iSave2 = canvas.save();
                canvas.translate(compoundPaddingLeft2, extendedPaddingTop2);
                while (i < bd0VarArr.length) {
                    try {
                        int i4 = i + 1;
                        try {
                            bd0 bd0Var2 = bd0VarArr[i];
                            bd0Var2.a(spanned.getSpanStart(bd0Var2), spanned.getSpanEnd(bd0Var2), canvas, layout);
                            i = i4;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            throw new NoSuchElementException(e2.getMessage());
                        }
                    } catch (Throwable th2) {
                        canvas.restoreToCount(iSave2);
                        throw th2;
                    }
                }
                canvas.restoreToCount(iSave2);
                return;
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        ti6 ti6Var;
        super.onFocusChanged(z, i, rect);
        if (z && (ti6Var = this.P) != null) {
            ((yt5) ti6Var).c(getSelectionStart(), getSelectionEnd());
        }
        if (z && hasSelection() && isEnabled() && isInTouchMode() && getShowSoftInputOnFocus()) {
            this.D.showSoftInput(this, 0);
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        keyEvent.getClass();
        if (i != 66 || e()) {
            return super.onKeyUp(i, keyEvent);
        }
        this.D.hideSoftInputFromWindow(getWindowToken(), 0);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i();
        if (this.h0 && isFocused()) {
            selectAll();
            this.h0 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        mg6 mg6Var = this.R;
        if (mg6Var != null) {
            yt5 yt5Var = (yt5) mg6Var;
            fo5 fo5Var = (fo5) yt5Var.a;
            if (yt5Var.d == i && yt5Var.e == i2) {
                return;
            }
            d95 d95Var = dg6.k;
            dg6 dg6VarF = vl8.F(yt5Var.c, fo5Var.getId(), eg6.A, i, i2, 0.0f, 0.0f, 0, 0, fo5Var.getWidth(), fo5Var.getHeight());
            EventDispatcher eventDispatcher = (EventDispatcher) yt5Var.b;
            if (eventDispatcher != null) {
                eventDispatcher.e(dg6VarF);
            }
            yt5Var.d = i;
            yt5Var.e = i2;
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        ti6 ti6Var;
        super.onSelectionChanged(i, i2);
        if (this.P == null || !hasFocus() || (ti6Var = this.P) == null) {
            return;
        }
        ((yt5) ti6Var).c(i, i2);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            i = android.R.id.pasteAsPlainText;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.T = true;
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2 && this.T) {
            if (!canScrollVertically(-1) && !canScrollVertically(1) && !canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.T = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void removeTextChangedListener(TextWatcher textWatcher) {
        textWatcher.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = this.J;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(textWatcher);
            if (copyOnWriteArrayList.isEmpty()) {
                this.J = null;
                super.removeTextChangedListener(getTextWatcherDelegator());
            }
        }
    }

    public final void setAllowFontScaling(boolean z) {
        wl6 wl6Var = this.V;
        if (wl6Var.b != z) {
            wl6Var.b = z;
            b();
        }
    }

    public final void setAutoFocus(boolean z) {
        this.e0 = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        qx4.L(this, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        qx4.N(this, (r30) r30.L.get(0), Float.isNaN(f) ? null : new pq3(ak4.A(f), qq3.x));
    }

    public final void setBorderStyle(String str) {
        t30 t30VarL;
        if (str == null) {
            t30VarL = null;
        } else {
            t30.x.getClass();
            t30VarL = pr2.l(str);
        }
        qx4.O(this, t30VarL);
    }

    public final void setContentSizeWatcher(gt0 gt0Var) {
        this.Q = gt0Var;
    }

    public final void setContextMenuHidden(boolean z) {
        this.f0 = z;
    }

    public final void setDisableFullscreenUI(boolean z) {
        this.O = z;
        m();
    }

    public final void setDisableTextDiffing$ReactAndroid(boolean z) {
        this.m0 = z;
    }

    public final void setDragAndDropFilter(List<String> list) {
        this.N = list;
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.n0 = eventDispatcher;
    }

    public final void setFontFamily(String str) {
        this.a0 = str;
        this.W = true;
    }

    @Override // android.widget.TextView
    public void setFontFeatureSettings(String str) {
        if (t73.d(str, getFontFeatureSettings())) {
            return;
        }
        super.setFontFeatureSettings(str);
        this.W = true;
    }

    public final void setFontSize(float f) {
        this.V.c = f;
        b();
    }

    public final void setFontStyle(String str) {
        int i;
        if (t73.d(str, "italic")) {
            i = 2;
        } else {
            i = t73.d(str, "normal") ? 0 : -1;
        }
        if (i != this.c0) {
            this.c0 = i;
            this.W = true;
        }
    }

    public final void setFontWeight(String str) {
        int iE = yh7.E(str);
        if (iE != this.b0) {
            this.b0 = iE;
            this.W = true;
        }
    }

    public final void setGravityHorizontal$ReactAndroid(int i) {
        if (i == 0) {
            i = this.G;
        }
        setGravity(i | (getGravity() & (-8388616)));
    }

    public final void setGravityVertical$ReactAndroid(int i) {
        if (i == 0) {
            i = this.H;
        }
        setGravity(i | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        Typeface typeface = getTypeface();
        super.setInputType(i);
        this.K = i;
        setTypeface(typeface);
        if (e()) {
            setSingleLine(false);
        } else if ((getInputType() & 144) == 0) {
            setSingleLine(true);
        }
        if (this.k0 && !e() && isLaidOut() && getWidth() > 0 && getHeight() > 0) {
            forceLayout();
            measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            layout(getLeft(), getTop(), getRight(), getBottom());
        }
        this.k0 = e();
        setEllipsize(!e() ? TextUtils.TruncateAt.END : null);
        if (this.S == null) {
            this.S = new bo5();
        }
        bo5 bo5Var = this.S;
        if (bo5Var != null) {
            bo5Var.a = i;
        }
        super.setKeyListener(bo5Var);
    }

    public final void setLetterSpacingPt(float f) {
        this.V.e = f;
        b();
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        this.V.d = i;
    }

    public final void setMaxFontSizeMultiplier(float f) {
        wl6 wl6Var = this.V;
        if (f == wl6Var.f) {
            return;
        }
        if (f == 0.0f || f >= 1.0f || Float.isNaN(f)) {
            wl6Var.f = f;
        } else {
            g12.s("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            wl6Var.f = Float.NaN;
        }
        b();
    }

    public final void setNativeEventCount(int i) {
        this.I = i;
    }

    public final void setOnKeyPress(boolean z) {
        this.U = z;
    }

    public final void setOverflow(String str) {
        this.j0 = kl4.g(uy4.x, str);
        invalidate();
    }

    public final void setPlaceholder(String str) {
        if (!t73.d(str, this.i0)) {
            this.i0 = str;
            setHint(str);
        }
        setEllipsize(!e() ? TextUtils.TruncateAt.END : null);
    }

    public final void setReactFontVariationSettings$ReactAndroid(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            str = null;
        } else if (str != null && str.length() != 0) {
            if (u17.b0(m17.O0(str).toString(), "normal", true)) {
                str = "";
            } else {
                try {
                    FontVariationAxis.fromFontVariationSettings(str);
                } catch (IllegalArgumentException unused) {
                    g12.s("ReactNative", "Invalid fontVariationSettings: ".concat(str));
                    str = null;
                }
            }
        }
        if (t73.d(str, this.d0)) {
            return;
        }
        this.d0 = str;
        this.W = true;
    }

    public final void setReturnKeyType(String str) {
        this.p0 = str;
        m();
    }

    public final void setScrollWatcher(mg6 mg6Var) {
        this.R = mg6Var;
    }

    public final void setSelectTextOnFocus(boolean z) {
        setSelectAllOnFocus(z);
        this.h0 = z;
    }

    public final void setSelectionWatcher$ReactAndroid(ti6 ti6Var) {
        this.P = ti6Var;
    }

    public final void setSettingTextFromJS(boolean z) {
        this.F = z;
    }

    public final void setStagedAutoCapitalize$ReactAndroid(int i) {
        this.L = i;
    }

    public final void setStagedInputType(int i) {
        this.K = i;
    }

    public final void setStateWrapper(zz6 zz6Var) {
        this.l0 = zz6Var;
    }

    public final void setSubmitBehavior(String str) {
        this.M = str;
    }

    public final void setSettingTextFromState(boolean z) {
    }
}
