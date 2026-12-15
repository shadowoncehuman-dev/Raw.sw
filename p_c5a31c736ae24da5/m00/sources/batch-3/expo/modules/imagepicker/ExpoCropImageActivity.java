package expo.modules.imagepicker;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.canhub.cropper.CropImageView;
import defpackage.fw7;
import defpackage.i48;
import expo.modules.notifications.R;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ExpoCropImageActivity extends re implements vx0, rx0 {
    public static final /* synthetic */ int b0 = 0;
    public int W = -16777216;
    public Uri X;
    public mx0 Y;
    public CropImageView Z;
    public d74 a0;

    public static void u(Menu menu, Function1 function1) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menu.getItem(i);
            function1.invoke(item);
            SubMenu subMenu = item.getSubMenu();
            if (subMenu != null) {
                u(subMenu, function1);
            }
        }
    }

    public final void c(CropImageView cropImageView, ox0 ox0Var) {
        if (((Exception) ox0Var.B) != null) {
            setResult(204);
            finish();
        } else {
            setResult(-1);
            finish();
        }
    }

    public final void g(CropImageView cropImageView, Uri uri, Exception exc) {
        CropImageView cropImageView2;
        CropImageView cropImageView3;
        if (exc != null) {
            setResult(204);
            finish();
            return;
        }
        mx0 mx0Var = this.Y;
        if (mx0Var == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        Rect rect = mx0Var.t0;
        if (rect != null && (cropImageView3 = this.Z) != null) {
            cropImageView3.setCropRect(rect);
        }
        mx0 mx0Var2 = this.Y;
        if (mx0Var2 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        int i = mx0Var2.u0;
        if (i > 0 && (cropImageView2 = this.Z) != null) {
            cropImageView2.setRotatedDegrees(i);
        }
        mx0 mx0Var3 = this.Y;
        if (mx0Var3 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (mx0Var3.D0) {
            t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036 */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri uri;
        mx0 mx0Var;
        qx4 j48Var;
        CropImageView cropImageView;
        super.onCreate(bundle);
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        if (bundleExtra != null) {
            Parcelable parcelable = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
            if (!(parcelable instanceof Uri)) {
                parcelable = null;
            }
            uri = (Uri) parcelable;
        } else {
            uri = null;
        }
        this.X = uri;
        if (uri == null) {
            p70.s("Crop image source URI is required but was not provided.");
            return;
        }
        if (bundleExtra != null) {
            Parcelable parcelable2 = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
            if (!(parcelable2 instanceof mx0)) {
                parcelable2 = null;
            }
            mx0Var = (mx0) parcelable2;
            if (mx0Var == null) {
                mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
            }
        } else {
            mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
        }
        this.Y = mx0Var;
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        int iIntValue = z ? -16777216 : -1;
        int iIntValue2 = z ? -1 : -16777216;
        Resources.Theme theme = getTheme();
        theme.getClass();
        Integer numQ = l70.q(theme, R.attr.expoCropBackButtonIconColor);
        if (numQ == null) {
            Resources resources = getResources();
            resources.getClass();
            numQ = l70.m(resources, R.color.expoCropBackButtonIconColor);
        }
        Resources.Theme theme2 = getTheme();
        theme2.getClass();
        Integer numQ2 = l70.q(theme2, R.attr.expoCropBackgroundColor);
        if (numQ2 == null) {
            Resources resources2 = getResources();
            resources2.getClass();
            numQ2 = l70.m(resources2, R.color.expoCropBackgroundColor);
        }
        Resources.Theme theme3 = getTheme();
        theme3.getClass();
        Integer numQ3 = l70.q(theme3, R.attr.expoCropToolbarActionTextColor);
        if (numQ3 == null) {
            Resources resources3 = getResources();
            resources3.getClass();
            numQ3 = l70.m(resources3, R.color.expoCropToolbarActionTextColor);
        }
        Resources.Theme theme4 = getTheme();
        theme4.getClass();
        Integer numQ4 = l70.q(theme4, R.attr.expoCropToolbarColor);
        if (numQ4 == null) {
            Resources resources4 = getResources();
            resources4.getClass();
            numQ4 = l70.m(resources4, R.color.expoCropToolbarColor);
        }
        Resources.Theme theme5 = getTheme();
        theme5.getClass();
        Integer numQ5 = l70.q(theme5, R.attr.expoCropToolbarIconColor);
        if (numQ5 == null) {
            Resources resources5 = getResources();
            resources5.getClass();
            numQ5 = l70.m(resources5, R.color.expoCropToolbarIconColor);
        }
        int iIntValue3 = numQ2 != null ? numQ2.intValue() : iIntValue;
        if (numQ4 != null) {
            iIntValue = numQ4.intValue();
        }
        int iIntValue4 = numQ5 != null ? numQ5.intValue() : iIntValue2;
        if (numQ3 != null) {
            iIntValue2 = numQ3.intValue();
        }
        int iIntValue5 = numQ != null ? numQ.intValue() : iIntValue4;
        mx0 mx0Var2 = this.Y;
        if (mx0Var2 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        this.W = iIntValue4;
        mx0Var2.K0 = iIntValue3;
        mx0Var2.k0 = iIntValue4;
        mx0Var2.l0 = Integer.valueOf(iIntValue2);
        mx0Var2.N0 = Integer.valueOf(iIntValue5);
        mx0Var2.L0 = Integer.valueOf(iIntValue);
        mx0Var2.M0 = Integer.valueOf(iIntValue4);
        View viewInflate = getLayoutInflater().inflate(R.layout.crop_image_activity, (ViewGroup) null, false);
        if (viewInflate == null) {
            of7.p("rootView");
            return;
        }
        View view = (CropImageView) viewInflate;
        this.a0 = new d74(view, view, 9, false);
        setContentView(view);
        d74 d74Var = this.a0;
        if (d74Var == null) {
            t73.J("binding");
            throw null;
        }
        CropImageView cropImageView2 = (CropImageView) d74Var.z;
        this.Z = cropImageView2;
        py1 py1Var = new py1();
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(cropImageView2, py1Var);
        q58 q58VarR = r();
        if (q58VarR != null) {
            q58VarR.M0(0.0f);
        }
        Window window = getWindow();
        View view2 = new View(window.getContext());
        view2.setBackgroundColor(iIntValue);
        window.getDecorView();
        zj4.D(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int i2 = i >= 30 ? 3 : 1;
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (dr7.a(attributes) != i2) {
                dr7.e(attributes, i2);
                window.setAttributes(attributes);
            }
        }
        if (i >= 29) {
            vy7.f(window);
            vy7.j(window);
        }
        d66 d66Var = new d66(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            j48Var = new l48(window, d66Var);
        } else if (i3 >= 30) {
            j48Var = new k48(window, d66Var);
        } else {
            j48Var = i3 >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
        }
        boolean z2 = !z;
        j48Var.K(z2);
        j48Var.J(z2);
        window.getDecorView().setBackgroundColor(iIntValue3);
        window.addContentView(view2, new ViewGroup.LayoutParams(-1, 0));
        fw7.c(window.getDecorView(), new oy1(0, view2));
        if (bundle == null && (cropImageView = this.Z) != null) {
            cropImageView.setImageUriAsync(this.X);
        }
        mx0 mx0Var3 = this.Y;
        if (mx0Var3 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        int i4 = mx0Var3.K0;
        d74 d74Var2 = this.a0;
        if (d74Var2 == null) {
            t73.J("binding");
            throw null;
        }
        ((CropImageView) d74Var2.y).setBackgroundColor(i4);
        q58 q58VarR2 = r();
        if (q58VarR2 != null) {
            mx0 mx0Var4 = this.Y;
            if (mx0Var4 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            CharSequence charSequence = mx0Var4.j0;
            if (charSequence.length() == 0) {
                charSequence = "";
            }
            setTitle(charSequence);
            q58VarR2.L0(true);
            mx0 mx0Var5 = this.Y;
            if (mx0Var5 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            Integer num = mx0Var5.L0;
            q58VarR2.J0(num != null ? new ColorDrawable(num.intValue()) : null);
            mx0 mx0Var6 = this.Y;
            if (mx0Var6 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            Integer num2 = mx0Var6.M0;
            if (num2 != null) {
                int iIntValue6 = num2.intValue();
                SpannableString spannableString = new SpannableString(getTitle());
                spannableString.setSpan(new ForegroundColorSpan(iIntValue6), 0, spannableString.length(), 33);
                setTitle(spannableString);
            }
            mx0 mx0Var7 = this.Y;
            if (mx0Var7 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            Integer num3 = mx0Var7.N0;
            if (num3 != null) {
                int iIntValue7 = num3.intValue();
                try {
                    Drawable drawable = getDrawable(R.drawable.ic_arrow_back_24);
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(iIntValue7, PorterDuff.Mode.SRC_ATOP));
                    }
                    q58VarR2.N0(drawable);
                } catch (Exception e) {
                    Log.w("ExpoCropImage", "Failed to set back button color", e);
                }
            }
        }
        a51.b(a(), new ny1(this, 2));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.getClass();
        mx0 mx0Var = this.Y;
        if (mx0Var == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (mx0Var.D0) {
            return true;
        }
        getMenuInflater().inflate(R.menu.crop_image_menu, menu);
        mx0 mx0Var2 = this.Y;
        if (mx0Var2 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (!mx0Var2.v0) {
            menu.removeItem(R.id.ic_rotate_left_24);
            menu.removeItem(R.id.ic_rotate_right_24);
        } else if (mx0Var2.x0) {
            menu.findItem(R.id.ic_rotate_left_24).setVisible(true);
        }
        mx0 mx0Var3 = this.Y;
        if (mx0Var3 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (!mx0Var3.w0) {
            menu.removeItem(R.id.ic_flip_24);
        }
        mx0 mx0Var4 = this.Y;
        if (mx0Var4 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (mx0Var4.B0 != null) {
            MenuItem menuItemFindItem = menu.findItem(R.id.crop_image_menu_crop);
            mx0 mx0Var5 = this.Y;
            if (mx0Var5 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            menuItemFindItem.setTitle(mx0Var5.B0);
        }
        try {
            mx0 mx0Var6 = this.Y;
            if (mx0Var6 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            int i = mx0Var6.C0;
            if (i != 0) {
                menu.findItem(R.id.crop_image_menu_crop).setIcon(getDrawable(i));
            }
            mx0 mx0Var7 = this.Y;
            if (mx0Var7 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            if (mx0Var7.k0 != 0) {
                u(menu, new ny1(this, 0));
            }
            mx0 mx0Var8 = this.Y;
            if (mx0Var8 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            Integer num = mx0Var8.l0;
            if (num != null) {
                u(menu, new nl0(this, num.intValue()));
            }
            u(menu, new ny1(this, 1));
            return true;
        } catch (Exception e) {
            Log.w("ExpoCropImage", "Failed to read menu crop drawable", e);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        View decorView = getWindow().getDecorView();
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(decorView, null);
        CropImageView cropImageView = this.Z;
        if (cropImageView != null) {
            fw7.c(cropImageView, null);
        }
        this.Z = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == R.id.crop_image_menu_crop) {
            t();
        } else if (itemId == R.id.ic_rotate_left_24) {
            CropImageView cropImageView = this.Z;
            if (cropImageView != null) {
                mx0 mx0Var = this.Y;
                if (mx0Var == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                cropImageView.f(-mx0Var.y0);
            }
        } else if (itemId == R.id.ic_rotate_right_24) {
            CropImageView cropImageView2 = this.Z;
            if (cropImageView2 != null) {
                mx0 mx0Var2 = this.Y;
                if (mx0Var2 == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                cropImageView2.f(mx0Var2.y0);
            }
        } else if (itemId == R.id.ic_flip_24_horizontally) {
            CropImageView cropImageView3 = this.Z;
            if (cropImageView3 != null) {
                cropImageView3.I = !cropImageView3.I;
                cropImageView3.a(cropImageView3.getWidth(), cropImageView3.getHeight(), true, false);
            }
        } else if (itemId == R.id.ic_flip_24_vertically) {
            CropImageView cropImageView4 = this.Z;
            if (cropImageView4 != null) {
                cropImageView4.J = !cropImageView4.J;
                cropImageView4.a(cropImageView4.getWidth(), cropImageView4.getHeight(), true, false);
            }
        } else {
            if (itemId != 16908332) {
                return super.onOptionsItemSelected(menuItem);
            }
            setResult(0);
            finish();
        }
        return true;
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        menu.getClass();
        boolean zOnPrepareOptionsMenu = super.onPrepareOptionsMenu(menu);
        u(menu, new ny1(this, 3));
        return zOnPrepareOptionsMenu;
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        CropImageView cropImageView = this.Z;
        if (cropImageView != null) {
            cropImageView.setOnSetImageUriCompleteListener(this);
        }
        CropImageView cropImageView2 = this.Z;
        if (cropImageView2 != null) {
            cropImageView2.setOnCropImageCompleteListener(this);
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        CropImageView cropImageView = this.Z;
        if (cropImageView != null) {
            cropImageView.setOnSetImageUriCompleteListener(null);
        }
        CropImageView cropImageView2 = this.Z;
        if (cropImageView2 != null) {
            cropImageView2.setOnCropImageCompleteListener(null);
        }
    }

    public final void t() {
        mx0 mx0Var = this.Y;
        if (mx0Var == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (mx0Var.s0) {
            setResult(-1);
            finish();
        } else {
            CropImageView cropImageView = this.Z;
            if (cropImageView != null) {
                cropImageView.c(mx0Var.n0, mx0Var.o0, mx0Var.p0, mx0Var.q0, mx0Var.r0, mx0Var.m0);
            }
        }
    }
}
