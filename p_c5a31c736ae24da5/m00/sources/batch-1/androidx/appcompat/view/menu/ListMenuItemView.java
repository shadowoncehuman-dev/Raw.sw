package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import defpackage.ac4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ListMenuItemView extends LinearLayout implements ac4, AbsListView.SelectionBoundsAdjuster {
    public TextView A;
    public CheckBox B;
    public TextView C;
    public ImageView D;
    public ImageView E;
    public LinearLayout F;
    public final Drawable G;
    public final int H;
    public final Context I;
    public boolean J;
    public final Drawable K;
    public final boolean L;
    public LayoutInflater M;
    public boolean N;
    public mb4 x;
    public ImageView y;
    public RadioButton z;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        zu4 zu4VarK = zu4.k(i, 0, getContext(), attributeSet, fi5.r);
        this.G = zu4VarK.e(5);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        this.H = typedArray.getResourceId(1, -1);
        this.J = typedArray.getBoolean(7, false);
        this.I = context;
        this.K = zu4VarK.e(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, com.testranker.android.R.attr.dropDownListViewStyle, 0);
        this.L = typedArrayObtainStyledAttributes.hasValue(0);
        zu4VarK.l();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.M == null) {
            this.M = LayoutInflater.from(getContext());
        }
        return this.M;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.D;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.E;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.E.getLayoutParams();
        rect.top = this.E.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035 */
    /* JADX WARN: Code duplicated, block: B:25:0x0053 */
    @Override // defpackage.ac4
    public final void c(mb4 mb4Var) {
        boolean z;
        int i;
        String string;
        this.x = mb4Var;
        boolean zIsVisible = mb4Var.isVisible();
        jb4 jb4Var = mb4Var.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(mb4Var.e);
        setCheckable(mb4Var.isCheckable());
        if (jb4Var.o()) {
            if ((jb4Var.n() ? mb4Var.j : mb4Var.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        jb4Var.n();
        if (z) {
            mb4 mb4Var2 = this.x;
            jb4 jb4Var2 = mb4Var2.n;
            if (jb4Var2.o()) {
                i = (jb4Var2.n() ? mb4Var2.j : mb4Var2.h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.C;
            mb4 mb4Var3 = this.x;
            jb4 jb4Var3 = mb4Var3.n;
            Context context = jb4Var3.a;
            char c = jb4Var3.n() ? mb4Var3.j : mb4Var3.h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(com.testranker.android.R.string.abc_prepend_shortcut_label));
                }
                int i2 = jb4Var3.n() ? mb4Var3.k : mb4Var3.i;
                mb4.b(i2, 65536, resources.getString(com.testranker.android.R.string.abc_menu_meta_shortcut_label), sb);
                mb4.b(i2, 4096, resources.getString(com.testranker.android.R.string.abc_menu_ctrl_shortcut_label), sb);
                mb4.b(i2, 2, resources.getString(com.testranker.android.R.string.abc_menu_alt_shortcut_label), sb);
                mb4.b(i2, 1, resources.getString(com.testranker.android.R.string.abc_menu_shift_shortcut_label), sb);
                mb4.b(i2, 4, resources.getString(com.testranker.android.R.string.abc_menu_sym_shortcut_label), sb);
                mb4.b(i2, 8, resources.getString(com.testranker.android.R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(com.testranker.android.R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(com.testranker.android.R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(com.testranker.android.R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.C.getVisibility() != i) {
            this.C.setVisibility(i);
        }
        setIcon(mb4Var.getIcon());
        setEnabled(mb4Var.isEnabled());
        setSubMenuArrowVisible(mb4Var.hasSubMenu());
        setContentDescription(mb4Var.q);
    }

    @Override // defpackage.ac4
    public mb4 getItemData() {
        return this.x;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.G);
        TextView textView = (TextView) findViewById(com.testranker.android.R.id.title);
        this.A = textView;
        int i = this.H;
        if (i != -1) {
            textView.setTextAppearance(this.I, i);
        }
        this.C = (TextView) findViewById(com.testranker.android.R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(com.testranker.android.R.id.submenuarrow);
        this.D = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.K);
        }
        this.E = (ImageView) findViewById(com.testranker.android.R.id.group_divider);
        this.F = (LinearLayout) findViewById(com.testranker.android.R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.y != null && this.J) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.y.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.z == null && this.B == null) {
            return;
        }
        if ((this.x.x & 4) != 0) {
            if (this.z == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(com.testranker.android.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.z = radioButton;
                LinearLayout linearLayout = this.F;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.z;
            view = this.B;
        } else {
            if (this.B == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(com.testranker.android.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.B = checkBox;
                LinearLayout linearLayout2 = this.F;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.B;
            view = this.z;
        }
        if (z) {
            compoundButton.setChecked(this.x.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.B;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.z;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.x.x & 4) != 0) {
            if (this.z == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(com.testranker.android.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.z = radioButton;
                LinearLayout linearLayout = this.F;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.z;
        } else {
            if (this.B == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(com.testranker.android.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.B = checkBox;
                LinearLayout linearLayout2 = this.F;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.B;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.N = z;
        this.J = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.E;
        if (imageView != null) {
            imageView.setVisibility((this.L || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        jb4 jb4Var = this.x.n;
        boolean z = this.N;
        if (z || this.J) {
            ImageView imageView = this.y;
            if (imageView == null && drawable == null && !this.J) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(com.testranker.android.R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.y = imageView2;
                LinearLayout linearLayout = this.F;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.J) {
                this.y.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.y;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.y.getVisibility() != 0) {
                this.y.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.A;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.A.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.A.getVisibility() != 0) {
                this.A.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.testranker.android.R.attr.listMenuViewStyle);
    }
}
