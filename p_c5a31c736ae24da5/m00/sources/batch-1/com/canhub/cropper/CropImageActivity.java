package com.canhub.cropper;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;
import defpackage.a51;
import defpackage.re;
import defpackage.rx0;
import defpackage.ua1;
import defpackage.vx0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CropImageActivity extends re implements vx0, rx0 {
    public static final /* synthetic */ int d0 = 0;
    public Uri W;
    public mx0 X;
    public CropImageView Y;
    public d74 Z;
    public Uri a0;
    public final x7 b0 = n(new fx0(this, 0), new k7(0));
    public final x7 c0 = n(new fx0(this, 1), new k7(4));

    /* JADX WARN: Code duplicated, block: B:14:0x002f */
    public static void w(Menu menu, int i, int i2) {
        Drawable icon;
        ColorFilter porterDuffColorFilter;
        MenuItem menuItemFindItem = menu.findItem(i);
        if (menuItemFindItem == null || (icon = menuItemFindItem.getIcon()) == null) {
            return;
        }
        try {
            icon.mutate();
            if (Build.VERSION.SDK_INT >= 29) {
                Object objI = yi.i(10);
                if (objI != null) {
                    porterDuffColorFilter = yi.a(i2, objI);
                } else {
                    porterDuffColorFilter = null;
                }
            } else {
                PorterDuff.Mode modeD = yh7.D(10);
                if (modeD != null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(i2, modeD);
                } else {
                    porterDuffColorFilter = null;
                }
            }
            icon.setColorFilter(porterDuffColorFilter);
            menuItemFindItem.setIcon(icon);
        } catch (Exception e) {
            Log.w("AIC", "Failed to update menu item color", e);
        }
    }

    @Override // defpackage.rx0
    public final void c(CropImageView cropImageView, ox0 ox0Var) {
        u((Uri) ox0Var.A, (Exception) ox0Var.B, ox0Var.y);
    }

    @Override // defpackage.vx0
    public final void g(CropImageView cropImageView, Uri uri, Exception exc) {
        CropImageView cropImageView2;
        CropImageView cropImageView3;
        if (exc != null) {
            u(null, exc, 1);
            return;
        }
        mx0 mx0Var = this.X;
        if (mx0Var == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        Rect rect = mx0Var.t0;
        if (rect != null && (cropImageView3 = this.Y) != null) {
            cropImageView3.setCropRect(rect);
        }
        mx0 mx0Var2 = this.X;
        if (mx0Var2 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        int i = mx0Var2.u0;
        if (i > 0 && (cropImageView2 = this.Y) != null) {
            cropImageView2.setRotatedDegrees(i);
        }
        mx0 mx0Var3 = this.X;
        if (mx0Var3 == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (mx0Var3.D0) {
            t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e */
    /* JADX WARN: Code duplicated, block: B:82:0x018a */
    /* JADX WARN: Code duplicated, block: B:84:0x019d */
    /* JADX WARN: Code duplicated, block: B:85:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9 */
    @Override // defpackage.xf2, defpackage.un0, defpackage.tn0, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        Uri uri;
        mx0 mx0Var;
        Uri uriK;
        PackageManager.NameNotFoundException e;
        ArrayList arrayList;
        Intent intent;
        List<ResolveInfo> listQueryIntentActivities;
        Intent intent2;
        super.onCreate(bundle);
        Throwable th = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.crop_image_activity, (ViewGroup) null, false);
        if (viewInflate == null) {
            of7.p("rootView");
            return;
        }
        View view = (CropImageView) viewInflate;
        this.Z = new d74(view, view, 9, false);
        setContentView(view);
        d74 d74Var = this.Z;
        if (d74Var == null) {
            t73.J("binding");
            throw null;
        }
        this.Y = (CropImageView) d74Var.z;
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
        this.W = uri;
        if (bundleExtra != null) {
            Parcelable parcelable2 = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
            if (!(parcelable2 instanceof mx0)) {
                parcelable2 = null;
            }
            mx0Var = (mx0) parcelable2;
            if (mx0Var == null) {
                th = null;
                mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
            }
        } else {
            th = null;
            mx0Var = new mx0(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1, 63);
        }
        this.X = mx0Var;
        if (bundle == null) {
            Uri uri2 = this.W;
            if (uri2 == null || uri2.equals(Uri.EMPTY)) {
                mx0 mx0Var2 = this.X;
                if (mx0Var2 == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                boolean z = mx0Var2.y;
                if (mx0Var2.E0) {
                    k71 k71Var = new k71(this, new jm4(10, this));
                    mx0 mx0Var3 = this.X;
                    if (mx0Var3 == null) {
                        t73.J("cropImageOptions");
                        throw null;
                    }
                    boolean z2 = mx0Var3.y;
                    String str = mx0Var3.F0;
                    if (str != null) {
                        if (m17.s0(str)) {
                            str = null;
                        }
                        if (str != null) {
                            k71Var.z = str;
                        }
                    }
                    List list = mx0Var3.G0;
                    if (list != null) {
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list != null) {
                            k71Var.A = list;
                        }
                    }
                    if (z2) {
                        File fileCreateTempFile = File.createTempFile("tmp_image_file", ".png", getCacheDir());
                        fileCreateTempFile.createNewFile();
                        fileCreateTempFile.deleteOnExit();
                        uriK = ua1.k(this, fileCreateTempFile);
                    } else {
                        uriK = null;
                    }
                    boolean z3 = mx0Var3.x;
                    k71Var.B = uriK;
                    ArrayList arrayList2 = new ArrayList();
                    PackageManager packageManager = getPackageManager();
                    String packageName = getPackageName();
                    try {
                        try {
                            String[] strArr = (Build.VERSION.SDK_INT >= 33 ? o5.z(getPackageManager(), packageName, o5.A()) : getPackageManager().getPackageInfo(packageName, 4096)).requestedPermissions;
                            if (strArr != null) {
                                int length = strArr.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        String str2 = strArr[i];
                                        if (str2 == null || !str2.equalsIgnoreCase("android.permission.CAMERA")) {
                                            i++;
                                        } else if (checkSelfPermission("android.permission.CAMERA") == 0) {
                                        }
                                    }
                                    if (z2) {
                                        packageManager.getClass();
                                        arrayList = new ArrayList();
                                        intent = new Intent("android.media.action.IMAGE_CAPTURE");
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            listQueryIntentActivities = o5.t(packageManager, intent, o5.h());
                                        } else {
                                            listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                                        }
                                        listQueryIntentActivities.getClass();
                                        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                                            Intent intent3 = new Intent(intent);
                                            ActivityInfo activityInfo = resolveInfo.activityInfo;
                                            intent3.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                                            intent3.setPackage(resolveInfo.activityInfo.packageName);
                                            grantUriPermission(resolveInfo.activityInfo.packageName, (Uri) k71Var.B, 3);
                                            intent3.putExtra("output", (Uri) k71Var.B);
                                            arrayList.add(intent3);
                                        }
                                        arrayList2.addAll(arrayList);
                                    }
                                }
                            } else if (z2) {
                                packageManager.getClass();
                                arrayList = new ArrayList();
                                intent = new Intent("android.media.action.IMAGE_CAPTURE");
                                if (Build.VERSION.SDK_INT >= 33) {
                                    listQueryIntentActivities = o5.t(packageManager, intent, o5.h());
                                } else {
                                    listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                                }
                                listQueryIntentActivities.getClass();
                                while (r8.hasNext()) {
                                    Intent intent4 = new Intent(intent);
                                    ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                                    intent4.setComponent(new ComponentName(activityInfo2.packageName, activityInfo2.name));
                                    intent4.setPackage(resolveInfo.activityInfo.packageName);
                                    grantUriPermission(resolveInfo.activityInfo.packageName, (Uri) k71Var.B, 3);
                                    intent4.putExtra("output", (Uri) k71Var.B);
                                    arrayList.add(intent4);
                                }
                                arrayList2.addAll(arrayList);
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (PackageManager.NameNotFoundException e3) {
                        e = e3;
                        th = null;
                    }
                    if (z3) {
                        packageManager.getClass();
                        ArrayList arrayListD = k71Var.d(packageManager, "android.intent.action.GET_CONTENT");
                        if (arrayListD.isEmpty()) {
                            arrayListD = k71Var.d(packageManager, "android.intent.action.PICK");
                        }
                        arrayList2.addAll(arrayListD);
                    }
                    if (arrayList2.isEmpty()) {
                        intent2 = new Intent();
                    } else {
                        Intent intent5 = new Intent("android.intent.action.CHOOSER", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        if (z3) {
                            intent5.setAction("android.intent.action.PICK");
                            intent5.setType("image/*");
                        }
                        intent2 = intent5;
                    }
                    Intent intentCreateChooser = Intent.createChooser(intent2, (String) k71Var.z);
                    intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                    ((x7) k71Var.C).a(intentCreateChooser);
                } else {
                    th = null;
                    boolean z4 = mx0Var2.x;
                    if (z4 && z) {
                        d70 d70Var = new d70(1, this, CropImageActivity.class, "openSource", "openSource(Lcom/canhub/cropper/CropImageActivity$Source;)V", 0, 1);
                        m9 m9Var = new m9(this);
                        i9 i9Var = m9Var.a;
                        i9Var.m = false;
                        i9Var.n = new gx0(this);
                        i9Var.d = i9Var.a.getText(R.string.pick_image_chooser_title);
                        String[] strArr2 = {getString(R.string.pick_image_camera), getString(R.string.pick_image_gallery)};
                        hx0 hx0Var = new hx0(0, d70Var);
                        i9Var.o = strArr2;
                        i9Var.q = hx0Var;
                        m9Var.create().show();
                    } else if (z4) {
                        this.b0.a("image/*");
                    } else if (z) {
                        File fileCreateTempFile2 = File.createTempFile("tmp_image_file", ".png", getCacheDir());
                        fileCreateTempFile2.createNewFile();
                        fileCreateTempFile2.deleteOnExit();
                        Uri uriK2 = ua1.k(this, fileCreateTempFile2);
                        this.a0 = uriK2;
                        this.c0.a(uriK2);
                    } else {
                        finish();
                    }
                }
            } else {
                CropImageView cropImageView = this.Y;
                if (cropImageView != null) {
                    cropImageView.setImageUriAsync(this.W);
                }
                th = null;
            }
        } else {
            th = null;
            String string = bundle.getString("bundle_key_tmp_uri");
            this.a0 = string != null ? Uri.parse(string) : null;
        }
        mx0 mx0Var4 = this.X;
        if (mx0Var4 == null) {
            t73.J("cropImageOptions");
            throw th;
        }
        int i2 = mx0Var4.K0;
        d74 d74Var2 = this.Z;
        if (d74Var2 == null) {
            t73.J("binding");
            throw th;
        }
        ((CropImageView) d74Var2.y).setBackgroundColor(i2);
        q58 q58VarR = r();
        if (q58VarR != null) {
            mx0 mx0Var5 = this.X;
            if (mx0Var5 == null) {
                t73.J("cropImageOptions");
                throw th;
            }
            CharSequence charSequence = mx0Var5.j0;
            if (charSequence.length() == 0) {
                charSequence = "";
            }
            setTitle(charSequence);
            q58VarR.L0(true);
            mx0 mx0Var6 = this.X;
            if (mx0Var6 == null) {
                t73.J("cropImageOptions");
                throw th;
            }
            Integer num = mx0Var6.L0;
            if (num != null) {
                q58VarR.J0(new ColorDrawable(num.intValue()));
            }
            mx0 mx0Var7 = this.X;
            if (mx0Var7 == null) {
                t73.J("cropImageOptions");
                throw th;
            }
            Integer num2 = mx0Var7.M0;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                SpannableString spannableString = new SpannableString(getTitle());
                spannableString.setSpan(new ForegroundColorSpan(iIntValue), 0, spannableString.length(), 33);
                setTitle(spannableString);
            }
            mx0 mx0Var8 = this.X;
            if (mx0Var8 == null) {
                t73.J("cropImageOptions");
                throw th;
            }
            Integer num3 = mx0Var8.N0;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                try {
                    Drawable drawable = getDrawable(R.drawable.ic_arrow_back_24);
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(iIntValue2, PorterDuff.Mode.SRC_ATOP));
                    }
                    q58VarR.N0(drawable);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }
        a51.b(a(), new i1(4, this));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        Exception e;
        Drawable drawable;
        CharSequence title;
        menu.getClass();
        mx0 mx0Var = this.X;
        if (mx0Var == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (!mx0Var.D0) {
            getMenuInflater().inflate(R.menu.crop_image_menu, menu);
            mx0 mx0Var2 = this.X;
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
            mx0 mx0Var3 = this.X;
            if (mx0Var3 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            if (!mx0Var3.w0) {
                menu.removeItem(R.id.ic_flip_24);
            }
            mx0 mx0Var4 = this.X;
            if (mx0Var4 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            if (mx0Var4.B0 != null) {
                MenuItem menuItemFindItem = menu.findItem(R.id.crop_image_menu_crop);
                mx0 mx0Var5 = this.X;
                if (mx0Var5 == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                menuItemFindItem.setTitle(mx0Var5.B0);
            }
            try {
                mx0 mx0Var6 = this.X;
                if (mx0Var6 == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                int i = mx0Var6.C0;
                if (i != 0) {
                    drawable = getDrawable(i);
                    try {
                        menu.findItem(R.id.crop_image_menu_crop).setIcon(drawable);
                    } catch (Exception e2) {
                        e = e2;
                        Log.w("AIC", "Failed to read menu crop drawable", e);
                    }
                } else {
                    drawable = null;
                }
                mx0 mx0Var7 = this.X;
                if (mx0Var7 == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                int i2 = mx0Var7.k0;
                if (i2 != 0) {
                    w(menu, R.id.ic_rotate_left_24, i2);
                    mx0 mx0Var8 = this.X;
                    if (mx0Var8 == null) {
                        t73.J("cropImageOptions");
                        throw null;
                    }
                    w(menu, R.id.ic_rotate_right_24, mx0Var8.k0);
                    mx0 mx0Var9 = this.X;
                    if (mx0Var9 == null) {
                        t73.J("cropImageOptions");
                        throw null;
                    }
                    w(menu, R.id.ic_flip_24, mx0Var9.k0);
                    if (drawable != null) {
                        mx0 mx0Var10 = this.X;
                        if (mx0Var10 == null) {
                            t73.J("cropImageOptions");
                            throw null;
                        }
                        w(menu, R.id.crop_image_menu_crop, mx0Var10.k0);
                    }
                }
                mx0 mx0Var11 = this.X;
                if (mx0Var11 == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                Integer num = mx0Var11.l0;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Iterator it = hl0.T(new Integer[]{Integer.valueOf(R.id.ic_rotate_left_24), Integer.valueOf(R.id.ic_rotate_right_24), Integer.valueOf(R.id.ic_flip_24), Integer.valueOf(R.id.ic_flip_24_horizontally), Integer.valueOf(R.id.ic_flip_24_vertically), Integer.valueOf(R.id.crop_image_menu_crop)}).iterator();
                    while (it.hasNext()) {
                        MenuItem menuItemFindItem2 = menu.findItem(((Number) it.next()).intValue());
                        if (menuItemFindItem2 != null && (title = menuItemFindItem2.getTitle()) != null && (!m17.s0(title))) {
                            try {
                                SpannableString spannableString = new SpannableString(title);
                                spannableString.setSpan(new ForegroundColorSpan(iIntValue), 0, spannableString.length(), 33);
                                menuItemFindItem2.setTitle(spannableString);
                            } catch (Exception e3) {
                                Log.w("AIC", "Failed to update menu item color", e3);
                            }
                        }
                    }
                }
            } catch (Exception e4) {
                e = e4;
                drawable = null;
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == R.id.crop_image_menu_crop) {
            t();
            return true;
        }
        if (itemId == R.id.ic_rotate_left_24) {
            mx0 mx0Var = this.X;
            if (mx0Var == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            int i = -mx0Var.y0;
            CropImageView cropImageView = this.Y;
            if (cropImageView != null) {
                cropImageView.f(i);
                return true;
            }
        } else if (itemId == R.id.ic_rotate_right_24) {
            mx0 mx0Var2 = this.X;
            if (mx0Var2 == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            int i2 = mx0Var2.y0;
            CropImageView cropImageView2 = this.Y;
            if (cropImageView2 != null) {
                cropImageView2.f(i2);
                return true;
            }
        } else if (itemId == R.id.ic_flip_24_horizontally) {
            CropImageView cropImageView3 = this.Y;
            if (cropImageView3 != null) {
                cropImageView3.I = !cropImageView3.I;
                cropImageView3.a(cropImageView3.getWidth(), cropImageView3.getHeight(), true, false);
                return true;
            }
        } else {
            if (itemId != R.id.ic_flip_24_vertically) {
                if (itemId != 16908332) {
                    return super.onOptionsItemSelected(menuItem);
                }
                v();
                return true;
            }
            CropImageView cropImageView4 = this.Y;
            if (cropImageView4 != null) {
                cropImageView4.J = !cropImageView4.J;
                cropImageView4.a(cropImageView4.getWidth(), cropImageView4.getHeight(), true, false);
            }
        }
        return true;
    }

    @Override // defpackage.un0, defpackage.tn0, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putString("bundle_key_tmp_uri", String.valueOf(this.a0));
    }

    @Override // defpackage.re, defpackage.xf2, android.app.Activity
    public final void onStart() {
        super.onStart();
        CropImageView cropImageView = this.Y;
        if (cropImageView != null) {
            cropImageView.setOnSetImageUriCompleteListener(this);
        }
        CropImageView cropImageView2 = this.Y;
        if (cropImageView2 != null) {
            cropImageView2.setOnCropImageCompleteListener(this);
        }
    }

    @Override // defpackage.re, defpackage.xf2, android.app.Activity
    public final void onStop() {
        super.onStop();
        CropImageView cropImageView = this.Y;
        if (cropImageView != null) {
            cropImageView.setOnSetImageUriCompleteListener(null);
        }
        CropImageView cropImageView2 = this.Y;
        if (cropImageView2 != null) {
            cropImageView2.setOnCropImageCompleteListener(null);
        }
    }

    public final void t() {
        mx0 mx0Var = this.X;
        if (mx0Var == null) {
            t73.J("cropImageOptions");
            throw null;
        }
        if (mx0Var.s0) {
            u(null, null, 1);
            return;
        }
        CropImageView cropImageView = this.Y;
        if (cropImageView != null) {
            if (mx0Var == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            Bitmap.CompressFormat compressFormat = mx0Var.n0;
            if (mx0Var == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            int i = mx0Var.o0;
            if (mx0Var == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            int i2 = mx0Var.p0;
            if (mx0Var == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            int i3 = mx0Var.q0;
            if (mx0Var == null) {
                t73.J("cropImageOptions");
                throw null;
            }
            wx0 wx0Var = mx0Var.r0;
            if (mx0Var != null) {
                cropImageView.c(compressFormat, i, i2, i3, wx0Var, mx0Var.m0);
            } else {
                t73.J("cropImageOptions");
                throw null;
            }
        }
    }

    public final void u(Uri uri, Exception exc, int i) {
        int i2 = exc != null ? 204 : -1;
        CropImageView cropImageView = this.Y;
        Uri imageUri = cropImageView != null ? cropImageView.getImageUri() : null;
        CropImageView cropImageView2 = this.Y;
        float[] cropPoints = cropImageView2 != null ? cropImageView2.getCropPoints() : null;
        CropImageView cropImageView3 = this.Y;
        Rect cropRect = cropImageView3 != null ? cropImageView3.getCropRect() : null;
        CropImageView cropImageView4 = this.Y;
        int rotatedDegrees = cropImageView4 != null ? cropImageView4.getRotatedDegrees() : 0;
        CropImageView cropImageView5 = this.Y;
        Rect wholeImageRect = cropImageView5 != null ? cropImageView5.getWholeImageRect() : null;
        cropPoints.getClass();
        ex0 ex0Var = new ex0(imageUri, uri, exc, cropPoints, cropRect, wholeImageRect, rotatedDegrees, i);
        Intent intent = new Intent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", ex0Var);
        setResult(i2, intent);
        finish();
    }

    public final void v() {
        setResult(0);
        finish();
    }
}
