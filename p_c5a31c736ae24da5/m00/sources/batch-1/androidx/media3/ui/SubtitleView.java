package androidx.media3.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import defpackage.a37;
import defpackage.a66;
import defpackage.cd0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SubtitleView extends FrameLayout {
    public float A;
    public float B;
    public boolean C;
    public boolean D;
    public int E;
    public a37 F;
    public View G;
    public List x;
    public dd0 y;
    public int z;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = Collections.EMPTY_LIST;
        this.y = dd0.g;
        this.z = 0;
        this.A = 0.0533f;
        this.B = 0.08f;
        this.C = true;
        this.D = true;
        cd0 cd0Var = new cd0(context, 0);
        this.F = cd0Var;
        this.G = cd0Var;
        addView(cd0Var);
        this.E = 1;
    }

    private List<ly0> getCuesWithStylingPreferencesApplied() {
        if (this.C && this.D) {
            return this.x;
        }
        ArrayList arrayList = new ArrayList(this.x.size());
        for (int i = 0; i < this.x.size(); i++) {
            ky0 ky0VarA = ((ly0) this.x.get(i)).a();
            if (!this.C) {
                ky0VarA.n = false;
                CharSequence charSequence = ky0VarA.a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        ky0VarA.a = SpannableString.valueOf(charSequence);
                        ky0VarA.b = null;
                    }
                    CharSequence charSequence2 = ky0VarA.a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof ho3)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                l70.z(ky0VarA);
            } else if (!this.D) {
                l70.z(ky0VarA);
            }
            arrayList.add(ky0VarA.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private dd0 getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean zIsInEditMode = isInEditMode();
        dd0 dd0Var = dd0.g;
        return (zIsInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) ? dd0Var : dd0.a(captioningManager.getUserStyle());
    }

    private <T extends View & a37> void setView(T t) {
        removeView(this.G);
        View view = this.G;
        if (view instanceof j28) {
            ((j28) view).y.destroy();
        }
        this.G = t;
        this.F = t;
        addView(t);
    }

    public final void a() {
        setStyle(getUserCaptionStyle());
    }

    public final void b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public final void c() {
        this.F.a(getCuesWithStylingPreferencesApplied(), this.y, this.A, this.z, this.B);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.D = z;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.C = z;
        c();
    }

    public void setBottomPaddingFraction(float f) {
        this.B = f;
        c();
    }

    public void setCues(List<ly0> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.x = list;
        c();
    }

    public void setFractionalTextSize(float f) {
        this.z = 0;
        this.A = f;
        c();
    }

    public void setStyle(dd0 dd0Var) {
        this.y = dd0Var;
        c();
    }

    public void setViewType(int i) {
        if (this.E == i) {
            return;
        }
        if (i == 1) {
            setView(new cd0(getContext(), 0));
        } else {
            if (i != 2) {
                a66.i();
                return;
            }
            setView(new j28(getContext()));
        }
        this.E = i;
    }

    public SubtitleView(Context context) {
        this(context, null);
    }
}
