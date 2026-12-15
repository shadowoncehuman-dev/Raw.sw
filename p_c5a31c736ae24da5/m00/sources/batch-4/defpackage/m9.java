package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m9 {
    public final i9 a;
    public final int b;

    public m9(Context context, int i) {
        this.a = new i9(new ContextThemeWrapper(context, n9.f(context, i)));
        this.b = i;
    }

    public n9 create() {
        i9 i9Var = this.a;
        n9 n9Var = new n9(i9Var.a, this.b);
        View view = i9Var.e;
        l9 l9Var = n9Var.C;
        if (view != null) {
            l9Var.w = view;
        } else {
            CharSequence charSequence = i9Var.d;
            if (charSequence != null) {
                l9Var.d = charSequence;
                TextView textView = l9Var.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = i9Var.c;
            if (drawable != null) {
                l9Var.s = drawable;
                ImageView imageView = l9Var.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    l9Var.t.setImageDrawable(drawable);
                }
            }
        }
        String str = i9Var.f;
        if (str != null) {
            l9Var.e = str;
            TextView textView2 = l9Var.v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        CharSequence charSequence2 = i9Var.g;
        if (charSequence2 != null) {
            l9Var.c(-1, charSequence2, i9Var.h);
        }
        CharSequence charSequence3 = i9Var.i;
        if (charSequence3 != null) {
            l9Var.c(-2, charSequence3, i9Var.j);
        }
        String str2 = i9Var.k;
        if (str2 != null) {
            l9Var.c(-3, str2, i9Var.l);
        }
        if (i9Var.o != null || i9Var.p != null) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) i9Var.b.inflate(l9Var.A, (ViewGroup) null);
            int i = i9Var.s ? l9Var.B : l9Var.C;
            ListAdapter k9Var = i9Var.p;
            if (k9Var == null) {
                k9Var = new k9(i9Var.a, i, R.id.text1, i9Var.o);
            }
            l9Var.x = k9Var;
            l9Var.y = i9Var.t;
            if (i9Var.q != null) {
                recycleListView.setOnItemClickListener(new h9(i9Var, 0, l9Var));
            }
            if (i9Var.s) {
                recycleListView.setChoiceMode(1);
            }
            l9Var.f = recycleListView;
        }
        View view2 = i9Var.r;
        if (view2 != null) {
            l9Var.g = view2;
            l9Var.h = false;
        }
        n9Var.setCancelable(i9Var.m);
        if (i9Var.m) {
            n9Var.setCanceledOnTouchOutside(true);
        }
        n9Var.setOnCancelListener(null);
        n9Var.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = i9Var.n;
        if (onKeyListener != null) {
            n9Var.setOnKeyListener(onKeyListener);
        }
        return n9Var;
    }

    public Context getContext() {
        return this.a.a;
    }

    public m9 setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        i9 i9Var = this.a;
        i9Var.i = i9Var.a.getText(i);
        i9Var.j = onClickListener;
        return this;
    }

    public m9 setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        i9 i9Var = this.a;
        i9Var.g = i9Var.a.getText(i);
        i9Var.h = onClickListener;
        return this;
    }

    public m9 setTitle(CharSequence charSequence) {
        this.a.d = charSequence;
        return this;
    }

    public m9 setView(View view) {
        this.a.r = view;
        return this;
    }

    public m9(Context context) {
        this(context, n9.f(context, 0));
    }
}
