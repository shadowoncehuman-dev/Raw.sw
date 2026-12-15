package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.testranker.android.MainActivity;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u9 implements nx {
    public Object A;
    public Object B;
    public Object C;
    public Object x;
    public boolean y;
    public Object z;

    public u9(MainActivity mainActivity) {
        this.z = mainActivity;
    }

    public static boolean b() {
        if (!Build.MANUFACTURER.equals("Amazon")) {
            return false;
        }
        String str = Build.MODEL;
        return str.startsWith("AF") || str.startsWith("KF");
    }

    public void a() {
        int i;
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = (MainActivity) this.z;
        Resources.Theme theme = mainActivity.getTheme();
        if (theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true)) {
            this.x = Integer.valueOf(typedValue.resourceId);
            this.A = Integer.valueOf(typedValue.data);
        }
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            this.B = l70.o(mainActivity, typedValue.resourceId);
        }
        if (theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true)) {
            this.y = typedValue.resourceId == R.dimen.splashscreen_icon_size_with_background;
        }
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        mainActivity.setTheme(i);
    }

    public void c(a66 a66Var) {
        float dimension;
        this.C = a66Var;
        MainActivity mainActivity = (MainActivity) this.z;
        hq6 hq6Var = new hq6(mainActivity);
        Integer num = (Integer) this.x;
        Integer num2 = (Integer) this.A;
        ViewGroup viewGroupI0 = ((ba5) hq6Var.x).I0();
        if (num != null && num.intValue() != 0) {
            viewGroupI0.setBackgroundResource(num.intValue());
        } else if (num2 != null) {
            viewGroupI0.setBackgroundColor(num2.intValue());
        } else {
            viewGroupI0.setBackground(mainActivity.getWindow().getDecorView().getBackground());
        }
        Drawable drawable = (Drawable) this.B;
        if (drawable != null) {
            ImageView imageView = (ImageView) viewGroupI0.findViewById(R.id.splashscreen_icon_view);
            if (this.y) {
                Drawable drawableO = l70.o(imageView.getContext(), R.drawable.icon_background);
                dimension = imageView.getResources().getDimension(R.dimen.splashscreen_icon_size_with_background) * 0.6666667f;
                if (drawableO != null) {
                    imageView.setBackground(new b24(drawableO, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(R.dimen.splashscreen_icon_size_no_background) * 0.6666667f;
            }
            imageView.setImageDrawable(new b24(drawable, dimension));
        }
        viewGroupI0.addOnLayoutChangeListener(new su6(this, hq6Var));
    }

    public void d(xp0 xp0Var) {
        d88 d88Var = (d88) ((zo2) this.C).G.get((de) this.x);
        if (d88Var != null) {
            d88Var.p(xp0Var);
        }
    }

    public void x(xp0 xp0Var) {
        ((zo2) this.C).K.post(new jl2(this, xp0Var, 28, false));
    }
}
