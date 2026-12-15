package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tl4 extends FrameLayout implements pl4 {
    public mb4 A;
    public ColorStateList B;
    public final TextView x;
    public boolean y;
    public boolean z;

    public tl4(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.m3_navigation_menu_subheader, (ViewGroup) this, true);
        this.x = (TextView) findViewById(R.id.navigation_menu_subheader_label);
    }

    public final void a() {
        mb4 mb4Var = this.A;
        if (mb4Var != null) {
            setVisibility((!mb4Var.isVisible() || (!this.y && this.z)) ? 8 : 0);
        }
    }

    public final void c(mb4 mb4Var) {
        this.A = mb4Var;
        mb4Var.setCheckable(false);
        this.x.setText(mb4Var.e);
        a();
    }

    public mb4 getItemData() {
        return this.A;
    }

    public void setExpanded(boolean z) {
        this.y = z;
        a();
    }

    public void setOnlyShowWhenExpanded(boolean z) {
        this.z = z;
        a();
    }

    public void setTextAppearance(int i) {
        TextView textView = this.x;
        textView.setTextAppearance(i);
        ColorStateList colorStateList = this.B;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        if (colorStateList != null) {
            this.x.setTextColor(colorStateList);
        }
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }
}
