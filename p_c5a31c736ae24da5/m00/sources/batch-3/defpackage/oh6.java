package defpackage;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import expo.modules.notifications.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class oh6 extends wr3 implements xk0 {
    public static final yj0 G0;
    public int A0;
    public SearchableInfo B0;
    public Bundle C0;
    public final eh6 D0;
    public final eh6 E0;
    public final WeakHashMap F0;
    public final SearchView.SearchAutoComplete M;
    public final View N;
    public final View O;
    public final View P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public final ImageView T;
    public final View U;
    public nh6 V;
    public final Rect W;
    public final Rect a0;
    public final int[] b0;
    public final int[] c0;
    public final ImageView d0;
    public final Drawable e0;
    public final int f0;
    public final int g0;
    public final Intent h0;
    public final Intent i0;
    public final CharSequence j0;
    public kh6 k0;
    public jh6 l0;
    public View.OnFocusChangeListener m0;
    public View.OnClickListener n0;
    public boolean o0;
    public boolean p0;
    public sy0 q0;
    public boolean r0;
    public CharSequence s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public boolean w0;
    public String x0;
    public CharSequence y0;
    public boolean z0;

    static {
        yj0 yj0Var = null;
        if (Build.VERSION.SDK_INT < 29) {
            yj0 yj0Var2 = new yj0();
            yj0Var2.a = null;
            yj0Var2.b = null;
            yj0Var2.c = null;
            yj0.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                yj0Var2.a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                yj0Var2.b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                yj0Var2.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            yj0Var = yj0Var2;
        }
        G0 = yj0Var;
    }

    public oh6(Context context) {
        super(context, null, R.attr.searchViewStyle);
        this.W = new Rect();
        this.a0 = new Rect();
        this.b0 = new int[2];
        this.c0 = new int[2];
        gz0 gz0Var = (gz0) this;
        this.D0 = new eh6(gz0Var, 0);
        this.E0 = new eh6(gz0Var, 1);
        this.F0 = new WeakHashMap();
        i6 i6Var = new i6(5, gz0Var);
        gh6 gh6Var = new gh6(gz0Var);
        hh6 hh6Var = new hh6(gz0Var);
        lg lgVar = new lg(2, gz0Var);
        ws3 ws3Var = new ws3(1, gz0Var);
        dh6 dh6Var = new dh6(gz0Var);
        int[] iArr = fi5.u;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.searchViewStyle, 0);
        zu4 zu4Var = new zu4(context, typedArrayObtainStyledAttributes);
        nw7.o(this, context, iArr, null, typedArrayObtainStyledAttributes, R.attr.searchViewStyle, 0);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(20, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchView.SearchAutoComplete searchAutoComplete = (SearchView.SearchAutoComplete) findViewById(R.id.search_src_text);
        this.M = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.N = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.O = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.P = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.Q = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.R = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.S = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.T = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.d0 = imageView5;
        viewFindViewById.setBackground(zu4Var.e(21));
        viewFindViewById2.setBackground(zu4Var.e(26));
        imageView.setImageDrawable(zu4Var.e(24));
        imageView2.setImageDrawable(zu4Var.e(16));
        imageView3.setImageDrawable(zu4Var.e(12));
        imageView4.setImageDrawable(zu4Var.e(29));
        imageView5.setImageDrawable(zu4Var.e(24));
        this.e0 = zu4Var.e(23);
        yh7.I(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f0 = typedArrayObtainStyledAttributes.getResourceId(27, R.layout.abc_search_dropdown_item_icons_2line);
        this.g0 = typedArrayObtainStyledAttributes.getResourceId(13, 0);
        imageView.setOnClickListener(i6Var);
        imageView3.setOnClickListener(i6Var);
        imageView2.setOnClickListener(i6Var);
        imageView4.setOnClickListener(i6Var);
        searchAutoComplete.setOnClickListener(i6Var);
        searchAutoComplete.addTextChangedListener(dh6Var);
        searchAutoComplete.setOnEditorActionListener(hh6Var);
        searchAutoComplete.setOnItemClickListener(lgVar);
        searchAutoComplete.setOnItemSelectedListener(ws3Var);
        searchAutoComplete.setOnKeyListener(gh6Var);
        searchAutoComplete.setOnFocusChangeListener(new fh6(gz0Var));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(19, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.j0 = typedArrayObtainStyledAttributes.getText(14);
        this.s0 = typedArrayObtainStyledAttributes.getText(22);
        int i = typedArrayObtainStyledAttributes.getInt(6, -1);
        if (i != -1) {
            setImeOptions(i);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(5, -1);
        if (i2 != -1) {
            setInputType(i2);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(1, true));
        zu4Var.l();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.h0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.i0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.U = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new u30(1, gz0Var));
        }
        x(this.o0);
        u();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.u0 = true;
        super.clearFocus();
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.u0 = false;
    }

    public int getImeOptions() {
        return this.M.getImeOptions();
    }

    public int getInputType() {
        return this.M.getInputType();
    }

    public int getMaxWidth() {
        return this.v0;
    }

    public CharSequence getQuery() {
        return this.M.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.s0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.B0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.j0 : getContext().getText(this.B0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.g0;
    }

    public int getSuggestionRowLayout() {
        return this.f0;
    }

    public sy0 getSuggestionsAdapter() {
        return this.q0;
    }

    public final Intent j(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.y0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.C0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.B0.getSearchActivity());
        return intent;
    }

    public final Intent k(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.C0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void l() {
        int i = Build.VERSION.SDK_INT;
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        if (i >= 29) {
            ih6.a(searchAutoComplete);
            return;
        }
        yj0 yj0Var = G0;
        yj0Var.getClass();
        yj0.a();
        Method method = yj0Var.a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        yj0Var.getClass();
        yj0.a();
        Method method2 = yj0Var.b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void m() {
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.o0) {
            jh6 jh6Var = this.l0;
            if (jh6Var == null || !jh6Var.g()) {
                clearFocus();
                x(true);
            }
        }
    }

    public final void n(int i) {
        int position;
        String strG;
        Cursor cursor = this.q0.z;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intentJ = null;
            try {
                int i2 = f37.U;
                String strG2 = f37.g(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strG2 == null) {
                    strG2 = this.B0.getSuggestIntentAction();
                }
                if (strG2 == null) {
                    strG2 = "android.intent.action.SEARCH";
                }
                String strG3 = f37.g(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strG3 == null) {
                    strG3 = this.B0.getSuggestIntentData();
                }
                if (strG3 != null && (strG = f37.g(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strG3 = strG3 + "/" + Uri.encode(strG);
                }
                intentJ = j(strG2, strG3 == null ? null : Uri.parse(strG3), f37.g(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), f37.g(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e);
            }
            if (intentJ != null) {
                try {
                    getContext().startActivity(intentJ);
                } catch (RuntimeException e2) {
                    Log.e("SearchView", "Failed launch activity: " + intentJ, e2);
                }
            }
        }
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void o(int i) {
        Editable text = this.M.getText();
        Cursor cursor = this.q0.z;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i)) {
            setQuery(text);
            return;
        }
        String strC = this.q0.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    @Override // defpackage.xk0
    public final void onActionViewCollapsed() {
        r("");
        clearFocus();
        x(true);
        this.M.setImeOptions(this.A0);
        this.z0 = false;
    }

    @Override // defpackage.xk0
    public final void onActionViewExpanded() {
        if (this.z0) {
            return;
        }
        this.z0 = true;
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.A0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.D0);
        post(this.E0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchView.SearchAutoComplete searchAutoComplete = this.M;
            int[] iArr = this.b0;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.c0;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i6;
            int height = searchAutoComplete.getHeight() + i5;
            Rect rect = this.W;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.a0;
            rect2.set(i7, 0, i8, i9);
            nh6 nh6Var = this.V;
            if (nh6Var == null) {
                nh6 nh6Var2 = new nh6(searchAutoComplete, rect2, rect);
                this.V = nh6Var2;
                setTouchDelegate(nh6Var2);
            } else {
                nh6Var.b.set(rect2);
                Rect rect3 = nh6Var.d;
                rect3.set(rect2);
                int i10 = -nh6Var.e;
                rect3.inset(i10, i10);
                nh6Var.c.set(rect);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.p0) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.v0;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.v0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.v0) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof mh6)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        mh6 mh6Var = (mh6) parcelable;
        super.onRestoreInstanceState(((z0) mh6Var).x);
        x(mh6Var.z);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        mh6 mh6Var = new mh6(super.onSaveInstanceState());
        mh6Var.z = this.p0;
        return mh6Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.D0);
    }

    public final void p(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void q() {
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        kh6 kh6Var = this.k0;
        if (kh6Var != null) {
            String string = text.toString();
            ch6 ch6Var = (ch6) ((ax5) kh6Var).x;
            ch6Var.q(new zt5(ch6Var.J, ch6Var.getId(), string, 4));
        } else {
            if (this.B0 != null) {
                getContext().startActivity(j("android.intent.action.SEARCH", null, null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public final void r(String str) {
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        searchAutoComplete.setText(str);
        if (str != null) {
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.y0 = str;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.u0 || !isFocusable()) {
            return false;
        }
        if (this.p0) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.M.requestFocus(i, rect);
        if (zRequestFocus) {
            x(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        boolean zIsEmpty = TextUtils.isEmpty(this.M.getText());
        int i = (!zIsEmpty || (this.o0 && !this.z0)) ? 0 : 8;
        ImageView imageView = this.S;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void setAppSearchData(Bundle bundle) {
        this.C0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            m();
            return;
        }
        x(false);
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.n0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.o0 == z) {
            return;
        }
        this.o0 = z;
        x(z);
        u();
    }

    public void setImeOptions(int i) {
        this.M.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.M.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.v0 = i;
        requestLayout();
    }

    public void setOnCloseListener(jh6 jh6Var) {
        this.l0 = jh6Var;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.m0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(kh6 kh6Var) {
        this.k0 = kh6Var;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.n0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.s0 = charSequence;
        u();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.t0 = z;
        sy0 sy0Var = this.q0;
        if (sy0Var instanceof f37) {
            ((f37) sy0Var).M = z ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098 */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z;
        this.B0 = searchableInfo;
        Intent intent = null;
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.B0.getImeOptions());
            int inputType = this.B0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.B0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            sy0 sy0Var = this.q0;
            if (sy0Var != null) {
                sy0Var.b(null);
            }
            if (this.B0.getSuggestAuthority() != null) {
                f37 f37Var = new f37(getContext(), this, this.B0, this.F0);
                this.q0 = f37Var;
                searchAutoComplete.setAdapter(f37Var);
                ((f37) this.q0).M = this.t0 ? 2 : 1;
            }
            u();
        }
        SearchableInfo searchableInfo2 = this.B0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.B0.getVoiceSearchLaunchWebSearch()) {
                intent = this.h0;
            } else if (this.B0.getVoiceSearchLaunchRecognizer()) {
                intent = this.i0;
            }
            z = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.w0 = z;
        if (z) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        x(this.p0);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.r0 = z;
        x(this.p0);
    }

    public void setSuggestionsAdapter(sy0 sy0Var) {
        this.q0 = sy0Var;
        this.M.setAdapter(sy0Var);
    }

    public final void t() {
        int[] iArr = this.M.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.O.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.P.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void u() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z = this.o0;
        SearchView.SearchAutoComplete searchAutoComplete = this.M;
        CharSequence charSequence2 = charSequence;
        if (z) {
            Drawable drawable = this.e0;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void v() {
        this.P.setVisibility(((this.r0 || this.w0) && !this.p0 && (this.R.getVisibility() == 0 || this.T.getVisibility() == 0)) ? 0 : 8);
    }

    public final void w(boolean z) {
        boolean z2 = this.r0;
        this.R.setVisibility((!z2 || !(z2 || this.w0) || this.p0 || !hasFocus() || (!z && this.w0)) ? 8 : 0);
    }

    public final void x(boolean z) {
        this.p0 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.M.getText());
        this.Q.setVisibility(i2);
        w(!zIsEmpty);
        this.N.setVisibility(z ? 8 : 0);
        ImageView imageView = this.d0;
        imageView.setVisibility((imageView.getDrawable() == null || this.o0) ? 8 : 0);
        s();
        if (this.w0 && !this.p0 && zIsEmpty) {
            this.R.setVisibility(8);
            i = 0;
        }
        this.T.setVisibility(i);
        v();
    }

    public void setOnSuggestionListener(lh6 lh6Var) {
    }
}
