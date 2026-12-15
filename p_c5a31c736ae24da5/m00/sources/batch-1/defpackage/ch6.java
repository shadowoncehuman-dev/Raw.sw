package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageView;
import com.facebook.react.bridge.ReactContext;
import com.swmansion.rnscreens.ScreenStackFragment;
import com.testranker.android.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ch6 extends uu5 {
    public Integer A;
    public Integer B;
    public Integer C;
    public String D;
    public boolean E;
    public boolean F;
    public boolean G;
    public zu4 H;
    public boolean I;
    public final int J;
    public bh6 x;
    public wg6 y;
    public Integer z;

    public ch6(z97 z97Var) {
        super(z97Var);
        this.x = bh6.x;
        this.y = wg6.x;
        this.D = "";
        this.E = true;
        this.G = true;
        this.J = t73.s(this);
    }

    private final of6 getHeaderConfig() {
        ViewParent parent = getParent();
        if (parent instanceof sf6) {
            return ((sf6) parent).getConfig();
        }
        return null;
    }

    private final ScreenStackFragment getScreenStackFragment() {
        of6 headerConfig = getHeaderConfig();
        if (headerConfig != null) {
            return headerConfig.getScreenFragment();
        }
        return null;
    }

    public static Unit i(ch6 ch6Var, gz0 gz0Var) {
        ScreenStackFragment screenStackFragment;
        gz0 gz0Var2;
        gz0Var.getClass();
        if (ch6Var.H == null) {
            zu4 zu4Var = new zu4(7);
            zu4Var.y = gz0Var;
            ch6Var.H = zu4Var;
        }
        ch6Var.r();
        if (ch6Var.F && (screenStackFragment = ch6Var.getScreenStackFragment()) != null && (gz0Var2 = screenStackFragment.H0) != null) {
            gz0Var2.setIconified(false);
            gz0Var2.requestFocusFromTouch();
        }
        return Unit.INSTANCE;
    }

    public static void j(ch6 ch6Var) {
        ch6Var.q(new r20(ch6Var.J, ch6Var.getId(), 22));
        ch6Var.setToolbarElementsVisibility(0);
    }

    public static void k(ch6 ch6Var) {
        ch6Var.q(new r20(ch6Var.J, ch6Var.getId(), 24));
        ch6Var.setToolbarElementsVisibility(8);
    }

    private final void setSearchViewListeners(oh6 oh6Var) {
        oh6Var.setOnQueryTextListener(new ax5(this));
        oh6Var.setOnQueryTextFocusChangeListener(new qi0(2, this));
        oh6Var.setOnCloseListener(new k84(9, this));
        oh6Var.setOnSearchClickListener(new pi0(14, this));
    }

    private final void setToolbarElementsVisibility(int i) {
        sf6 sf6Var;
        of6 headerConfig = getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() - 1 : 0;
        if (configSubviewsCount < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            of6 headerConfig2 = getHeaderConfig();
            if (headerConfig2 != null) {
                Object obj = headerConfig2.D.get(i2);
                obj.getClass();
                sf6Var = (sf6) obj;
            } else {
                sf6Var = null;
            }
            if ((sf6Var != null ? sf6Var.getType() : null) != rf6.B && sf6Var != null) {
                sf6Var.setHiddenBySearchBar$react_native_screens_release(i == 8);
            }
            if (i2 == configSubviewsCount) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final wg6 getAutoCapitalize() {
        return this.y;
    }

    public final boolean getAutoFocus() {
        return this.F;
    }

    public final Integer getHeaderIconColor() {
        return this.B;
    }

    public final Integer getHintTextColor() {
        return this.C;
    }

    public final bh6 getInputType() {
        return this.x;
    }

    public final String getPlaceholder() {
        return this.D;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.E;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.G;
    }

    public final Integer getTextColor() {
        return this.z;
    }

    public final Integer getTintColor() {
        return this.A;
    }

    public final void l() {
        gz0 gz0Var;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (gz0Var = screenStackFragment.H0) == null) {
            return;
        }
        gz0Var.clearFocus();
    }

    public final void m() {
        gz0 gz0Var;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (gz0Var = screenStackFragment.H0) == null) {
            return;
        }
        gz0Var.r("");
        gz0Var.setIconified(true);
    }

    public final void n() {
        gz0 gz0Var;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (gz0Var = screenStackFragment.H0) == null) {
            return;
        }
        gz0Var.r("");
    }

    public final void o() {
        gz0 gz0Var;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment == null || (gz0Var = screenStackFragment.H0) == null) {
            return;
        }
        gz0Var.setIconified(false);
        gz0Var.requestFocusFromTouch();
    }

    @Override // defpackage.uu5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.I0 = new i1(26, this);
        }
    }

    public final void p(String str) {
        ScreenStackFragment screenStackFragment;
        gz0 gz0Var;
        if (str == null || (screenStackFragment = getScreenStackFragment()) == null || (gz0Var = screenStackFragment.H0) == null) {
            return;
        }
        gz0Var.setText(str);
    }

    public final void q(ku1 ku1Var) {
        Context context = getContext();
        context.getClass();
        getId();
        t73.n((ReactContext) context).e(ku1Var);
    }

    public final void r() {
        Integer num;
        EditText editTextJ;
        ColorStateList textColors;
        ScreenStackFragment screenStackFragment = getScreenStackFragment();
        Integer numValueOf = null;
        gz0 gz0Var = screenStackFragment != null ? screenStackFragment.H0 : null;
        if (gz0Var != null) {
            if (!this.I) {
                setSearchViewListeners(gz0Var);
                this.I = true;
            }
            gz0Var.setInputType(this.x.a(this.y));
            zu4 zu4Var = this.H;
            if (zu4Var != null) {
                Integer num2 = this.z;
                Integer num3 = (Integer) zu4Var.z;
                if (num2 != null) {
                    if (num3 == null) {
                        EditText editTextJ2 = zu4Var.j();
                        if (editTextJ2 != null && (textColors = editTextJ2.getTextColors()) != null) {
                            numValueOf = Integer.valueOf(textColors.getDefaultColor());
                        }
                        zu4Var.z = numValueOf;
                    }
                    EditText editTextJ3 = zu4Var.j();
                    if (editTextJ3 != null) {
                        editTextJ3.setTextColor(num2.intValue());
                    }
                } else if (num3 != null && (editTextJ = zu4Var.j()) != null) {
                    editTextJ.setTextColor(num3.intValue());
                }
            }
            zu4 zu4Var2 = this.H;
            if (zu4Var2 != null) {
                gz0 gz0Var2 = (gz0) zu4Var2.y;
                Integer num4 = this.A;
                Drawable drawable = (Drawable) zu4Var2.A;
                if (num4 != null) {
                    if (drawable == null) {
                        zu4Var2.A = gz0Var2.findViewById(R.id.search_plate).getBackground();
                    }
                    gz0Var2.findViewById(R.id.search_plate).setBackgroundColor(num4.intValue());
                } else if (drawable != null) {
                    gz0Var2.findViewById(R.id.search_plate).setBackground(drawable);
                }
            }
            zu4 zu4Var3 = this.H;
            if (zu4Var3 != null) {
                Integer num5 = this.B;
                gz0 gz0Var3 = (gz0) zu4Var3.y;
                if (num5 != null) {
                    int iIntValue = num5.intValue();
                    ((ImageView) gz0Var3.findViewById(R.id.search_button)).setColorFilter(iIntValue);
                    ((ImageView) gz0Var3.findViewById(R.id.search_close_btn)).setColorFilter(iIntValue);
                }
            }
            zu4 zu4Var4 = this.H;
            if (zu4Var4 != null && (num = this.C) != null) {
                int iIntValue2 = num.intValue();
                EditText editTextJ4 = zu4Var4.j();
                if (editTextJ4 != null) {
                    editTextJ4.setHintTextColor(iIntValue2);
                }
            }
            zu4 zu4Var5 = this.H;
            if (zu4Var5 != null) {
                String str = this.D;
                boolean z = this.G;
                str.getClass();
                if (z) {
                    ((gz0) zu4Var5.y).setQueryHint(str);
                } else {
                    EditText editTextJ5 = zu4Var5.j();
                    if (editTextJ5 != null) {
                        editTextJ5.setHint(str);
                    }
                }
            }
            gz0Var.setOverrideBackAction(this.E);
        }
    }

    public final void setAutoCapitalize(wg6 wg6Var) {
        wg6Var.getClass();
        this.y = wg6Var;
    }

    public final void setAutoFocus(boolean z) {
        this.F = z;
    }

    public final void setHeaderIconColor(Integer num) {
        this.B = num;
    }

    public final void setHintTextColor(Integer num) {
        this.C = num;
    }

    public final void setInputType(bh6 bh6Var) {
        bh6Var.getClass();
        this.x = bh6Var;
    }

    public final void setPlaceholder(String str) {
        str.getClass();
        this.D = str;
    }

    public final void setShouldOverrideBackButton(boolean z) {
        this.E = z;
    }

    public final void setShouldShowHintSearchIcon(boolean z) {
        this.G = z;
    }

    public final void setTextColor(Integer num) {
        this.z = num;
    }

    public final void setTintColor(Integer num) {
        this.A = num;
    }
}
