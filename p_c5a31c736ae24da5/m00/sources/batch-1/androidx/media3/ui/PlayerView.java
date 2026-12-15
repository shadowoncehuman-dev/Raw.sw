package androidx.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import com.testranker.android.R;
import defpackage.bi5;
import defpackage.c8;
import defpackage.c82;
import defpackage.q55;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PlayerView extends FrameLayout {
    public static final /* synthetic */ int h0 = 0;
    public final View A;
    public final boolean B;
    public final r21 C;
    public final ImageView D;
    public final ImageView E;
    public final SubtitleView F;
    public final View G;
    public final TextView H;
    public final e65 I;
    public final FrameLayout J;
    public final FrameLayout K;
    public final Handler L;
    public final Class M;
    public final Method N;
    public final Object O;
    public q55 P;
    public boolean Q;
    public d65 R;
    public n75 S;
    public int T;
    public int U;
    public Drawable V;
    public int W;
    public boolean a0;
    public CharSequence b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public final l75 x;
    public final AspectRatioFrameLayout y;
    public final View z;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        boolean z6;
        int i10;
        boolean z7;
        int i11;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        super(context, attributeSet, i);
        l75 l75Var = new l75(this);
        this.x = l75Var;
        this.L = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.y = null;
            this.z = null;
            this.A = null;
            this.B = false;
            this.C = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.I = null;
            this.J = null;
            this.K = null;
            this.M = null;
            this.N = null;
            this.O = null;
            ImageView imageView = new ImageView(context);
            Resources resources = getResources();
            String str = sq7.a;
            imageView.setImageDrawable(resources.getDrawable(2131231053, context.getTheme()));
            imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, bi5.d, i, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(42);
                int color = typedArrayObtainStyledAttributes.getColor(42, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(22, R.layout.exo_player_view);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(50, true);
                int i12 = typedArrayObtainStyledAttributes.getInt(3, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(9, 0);
                int i13 = typedArrayObtainStyledAttributes.getInt(15, 0);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(51, true);
                int i14 = typedArrayObtainStyledAttributes.getInt(45, 1);
                int i15 = typedArrayObtainStyledAttributes.getInt(28, 0);
                z = z9;
                i2 = typedArrayObtainStyledAttributes.getInt(38, 5000);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(4, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(35, 0);
                this.a0 = typedArrayObtainStyledAttributes.getBoolean(16, this.a0);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(13, true);
                typedArrayObtainStyledAttributes.recycle();
                z4 = z12;
                z2 = z10;
                z6 = z8;
                i9 = color;
                i3 = resourceId;
                i5 = resourceId2;
                i7 = i15;
                z3 = z11;
                i4 = integer;
                i10 = i12;
                z5 = zHasValue;
                i8 = i14;
                i6 = i13;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = 5000;
            i3 = R.layout.exo_player_view;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 1;
            i9 = 0;
            z5 = false;
            z6 = true;
            i10 = 1;
        }
        LayoutInflater.from(context).inflate(i3, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.y = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i7);
        }
        View viewFindViewById = findViewById(R.id.exo_shutter);
        this.z = viewFindViewById;
        if (viewFindViewById != null && z5) {
            viewFindViewById.setBackgroundColor(i9);
        }
        if (aspectRatioFrameLayout == null || i8 == 0) {
            this.A = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i8 == 2) {
                this.A = new TextureView(context);
                z7 = false;
            } else if (i8 != 3) {
                if (i8 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (Build.VERSION.SDK_INT >= 34) {
                        surfaceView.setSurfaceLifecycle(2);
                    }
                    this.A = surfaceView;
                } else {
                    try {
                        int i16 = ut7.y;
                        this.A = (View) ut7.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e) {
                        c82.m("video_decoder_gl_surface_view requires an ExoPlayer dependency", e);
                        throw 0;
                    }
                }
                z7 = false;
            } else {
                try {
                    int i17 = ou6.I;
                    this.A = (View) ou6.class.getConstructor(Context.class).newInstance(context);
                    z7 = true;
                } catch (Exception e2) {
                    c82.m("spherical_gl_surface_view requires an ExoPlayer dependency", e2);
                    throw 0;
                }
            }
            this.A.setLayoutParams(layoutParams);
            this.A.setOnClickListener(l75Var);
            this.A.setClickable(false);
            aspectRatioFrameLayout.addView(this.A, 0);
        }
        this.B = z7;
        this.C = Build.VERSION.SDK_INT == 34 ? new r21() : null;
        this.J = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.K = (FrameLayout) findViewById(R.id.exo_overlay);
        this.D = (ImageView) findViewById(R.id.exo_image);
        this.U = i6;
        try {
            cls = ExoPlayer.class;
            int i18 = ExoPlayer.a;
            Class<?>[] clsArr = new Class[1];
            i11 = 0;
            try {
                clsArr[0] = ImageOutput.class;
                method = cls.getMethod("setImageOutput", clsArr);
                objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new x02(1, this));
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                cls = null;
                objNewProxyInstance = null;
                method = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            i11 = 0;
        }
        this.M = cls;
        this.N = method;
        this.O = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.E = imageView2;
        this.T = (!z6 || i10 == 0 || imageView2 == null) ? i11 : i10;
        if (i5 != 0) {
            this.V = getContext().getDrawable(i5);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.F = subtitleView;
        if (subtitleView != null) {
            subtitleView.a();
            subtitleView.b();
        }
        View viewFindViewById2 = findViewById(R.id.exo_buffering);
        this.G = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.W = i4;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.H = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        e65 e65Var = (e65) findViewById(R.id.exo_controller);
        View viewFindViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (e65Var != null) {
            this.I = e65Var;
        } else if (viewFindViewById3 != null) {
            e65 e65Var2 = new e65(context, attributeSet);
            this.I = e65Var2;
            e65Var2.setId(R.id.exo_controller);
            e65Var2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(e65Var2, iIndexOfChild);
        } else {
            this.I = null;
        }
        e65 e65Var3 = this.I;
        this.c0 = e65Var3 != null ? i2 : i11;
        this.f0 = z2;
        this.d0 = z3;
        this.e0 = z4;
        this.Q = (!z || e65Var3 == null) ? i11 : 1;
        if (e65Var3 != null) {
            j65 j65Var = e65Var3.x;
            int i19 = j65Var.A;
            if (i19 != 3 && i19 != 2) {
                j65Var.f();
                j65Var.i(2);
            }
            e65 e65Var4 = this.I;
            l75 l75Var2 = this.x;
            e65Var4.getClass();
            l75Var2.getClass();
            e65Var4.H.add(l75Var2);
        }
        if (z) {
            setClickable(true);
        }
        l();
    }

    public static void a(PlayerView playerView, Bitmap bitmap) {
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        q55 q55Var = playerView.P;
        if (q55Var != null && q55Var.m0(30) && q55Var.d0().a(2)) {
            return;
        }
        ImageView imageView = playerView.D;
        if (imageView != null) {
            imageView.setVisibility(0);
            playerView.o();
        }
        View view = playerView.z;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.D;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        o();
    }

    private void setImageOutput(q55 q55Var) {
        Class cls = this.M;
        if (cls == null || !cls.isAssignableFrom(q55Var.getClass())) {
            return;
        }
        try {
            Method method = this.N;
            method.getClass();
            Object obj = this.O;
            obj.getClass();
            method.invoke(q55Var, obj);
        } catch (IllegalAccessException | InvocationTargetException e) {
            c82.o(e);
        }
    }

    public final boolean b() {
        q55 q55Var = this.P;
        return q55Var != null && this.O != null && q55Var.m0(30) && q55Var.d0().a(4);
    }

    public final void c() {
        ImageView imageView = this.D;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
        }
    }

    public final boolean d() {
        q55 q55Var = this.P;
        return q55Var != null && q55Var.m0(16) && this.P.g() && this.P.m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        r21 r21Var;
        SurfaceSyncGroup surfaceSyncGroup;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT != 34 || (r21Var = this.C) == null || !this.g0 || (surfaceSyncGroup = (SurfaceSyncGroup) r21Var.x) == null) {
            return;
        }
        surfaceSyncGroup.markSyncReady();
        r21Var.x = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        q55 q55Var = this.P;
        if (q55Var != null && q55Var.m0(16) && this.P.g()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        e65 e65Var = this.I;
        if (z && p() && !e65Var.j()) {
            e(true);
            return true;
        }
        if ((p() && e65Var.d(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            e(true);
            return true;
        }
        if (z && p()) {
            e(true);
        }
        return false;
    }

    public final void e(boolean z) {
        if (!(d() && this.e0) && p()) {
            e65 e65Var = this.I;
            boolean z2 = e65Var.j() && e65Var.getShowTimeoutMs() <= 0;
            boolean zG = g();
            if (z || z2 || zG) {
                h(zG);
            }
        }
    }

    public final boolean f(Drawable drawable) {
        ImageView imageView = this.E;
        if (imageView != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.T == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                AspectRatioFrameLayout aspectRatioFrameLayout = this.y;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width);
                }
                imageView.setScaleType(scaleType);
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        q55 q55Var = this.P;
        if (q55Var != null) {
            int iB0 = q55Var.b0();
            if (!this.d0) {
                return false;
            }
            if (this.P.m0(17) && this.P.y0().p()) {
                return false;
            }
            if (iB0 != 1 && iB0 != 4) {
                q55 q55Var2 = this.P;
                q55Var2.getClass();
                if (q55Var2.m()) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<c8> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.K;
        if (frameLayout != null) {
            arrayList.add(new c8(frameLayout));
        }
        e65 e65Var = this.I;
        if (e65Var != null) {
            arrayList.add(new c8(e65Var));
        }
        return e33.k(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.J;
        t78.o(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public int getArtworkDisplayMode() {
        return this.T;
    }

    public boolean getControllerAutoShow() {
        return this.d0;
    }

    public boolean getControllerHideOnTouch() {
        return this.f0;
    }

    public int getControllerShowTimeoutMs() {
        return this.c0;
    }

    public Drawable getDefaultArtwork() {
        return this.V;
    }

    public int getImageDisplayMode() {
        return this.U;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.K;
    }

    public q55 getPlayer() {
        return this.P;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.y;
        aspectRatioFrameLayout.getClass();
        return aspectRatioFrameLayout.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.F;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.T != 0;
    }

    public boolean getUseController() {
        return this.Q;
    }

    public View getVideoSurfaceView() {
        return this.A;
    }

    public final void h(boolean z) {
        if (p()) {
            int i = z ? 0 : this.c0;
            e65 e65Var = this.I;
            e65Var.setShowTimeoutMs(i);
            j65 j65Var = e65Var.x;
            e65 e65Var2 = j65Var.a;
            if (!e65Var2.l()) {
                e65Var2.setVisibility(0);
                e65Var2.m();
                ImageView imageView = e65Var2.S;
                if (imageView != null) {
                    imageView.requestFocus();
                }
            }
            j65Var.k();
        }
    }

    public final void i() {
        if (!p() || this.P == null) {
            return;
        }
        e65 e65Var = this.I;
        if (!e65Var.j()) {
            e(true);
        } else if (this.f0) {
            e65Var.g();
        }
    }

    public final void j() {
        q55 q55Var = this.P;
        nv7 nv7VarW = q55Var != null ? q55Var.w() : nv7.d;
        int i = nv7VarW.a;
        int i2 = nv7VarW.b;
        float f = this.B ? 0.0f : (i2 == 0 || i == 0) ? 0.0f : (i * nv7VarW.c) / i2;
        AspectRatioFrameLayout aspectRatioFrameLayout = this.y;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020 */
    public final void k() {
        boolean z;
        View view = this.G;
        if (view != null) {
            q55 q55Var = this.P;
            if (q55Var == null || q55Var.b0() != 2) {
                z = false;
            } else {
                int i = this.W;
                z = true;
                if (i != 2 && (i != 1 || !this.P.m())) {
                    z = false;
                }
            }
            view.setVisibility(z ? 0 : 8);
        }
    }

    public final void l() {
        e65 e65Var = this.I;
        if (e65Var == null || !this.Q) {
            setContentDescription(null);
        } else if (e65Var.j()) {
            setContentDescription(this.f0 ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    public final void m() {
        TextView textView = this.H;
        if (textView != null) {
            CharSequence charSequence = this.b0;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
            } else {
                q55 q55Var = this.P;
                if (q55Var != null) {
                    q55Var.R();
                }
                textView.setVisibility(8);
            }
        }
    }

    public final void n(boolean z) {
        byte[] bArr;
        Drawable drawable;
        q55 q55Var = this.P;
        boolean zF = false;
        boolean z2 = (q55Var == null || !q55Var.m0(30) || q55Var.d0().a.isEmpty()) ? false : true;
        boolean z3 = this.a0;
        ImageView imageView = this.E;
        View view = this.z;
        if (!z3 && (!z2 || z)) {
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            c();
        }
        if (z2) {
            q55 q55Var2 = this.P;
            boolean z4 = q55Var2 != null && q55Var2.m0(30) && q55Var2.d0().a(2);
            boolean zB = b();
            if (!z4 && !zB) {
                if (view != null) {
                    view.setVisibility(0);
                }
                c();
            }
            ImageView imageView2 = this.D;
            boolean z5 = (view == null || view.getVisibility() != 4 || imageView2 == null || (drawable = imageView2.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
            if (zB && !z4 && z5) {
                if (view != null) {
                    view.setVisibility(0);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    o();
                }
            } else if (z4 && !zB && z5) {
                c();
            }
            if (!z4 && !zB && this.T != 0) {
                imageView.getClass();
                if (q55Var != null && q55Var.m0(18) && (bArr = q55Var.O0().k) != null) {
                    zF = f(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                }
                if (zF || f(this.V)) {
                    return;
                }
            }
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
        }
    }

    public final void o() {
        Drawable drawable;
        AspectRatioFrameLayout aspectRatioFrameLayout;
        ImageView imageView = this.D;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.U == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (imageView.getVisibility() == 0 && (aspectRatioFrameLayout = this.y) != null) {
            aspectRatioFrameLayout.setAspectRatio(width);
        }
        imageView.setScaleType(scaleType);
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!p() || this.P == null) {
            return false;
        }
        e(true);
        return true;
    }

    public final boolean p() {
        if (!this.Q) {
            return false;
        }
        this.I.getClass();
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        i();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i) {
        t78.s(i == 0 || this.E != null);
        if (this.T != i) {
            this.T = i;
            n(false);
        }
    }

    public void setAspectRatioListener(hl hlVar) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.y;
        aspectRatioFrameLayout.getClass();
        aspectRatioFrameLayout.setAspectRatioListener(hlVar);
    }

    public void setControllerAnimationEnabled(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.d0 = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.e0 = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        this.I.getClass();
        this.f0 = z;
        l();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(u55 u55Var) {
        e65 e65Var = this.I;
        e65Var.getClass();
        this.S = null;
        e65Var.setOnFullScreenModeChangedListener(u55Var);
    }

    public void setControllerShowTimeoutMs(int i) {
        e65 e65Var = this.I;
        e65Var.getClass();
        this.c0 = i;
        if (e65Var.j()) {
            h(g());
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(d65 d65Var) {
        e65 e65Var = this.I;
        e65Var.getClass();
        d65 d65Var2 = this.R;
        if (d65Var2 == d65Var) {
            return;
        }
        if (d65Var2 != null) {
            e65Var.H.remove(d65Var2);
        }
        this.R = d65Var;
        if (d65Var != null) {
            e65Var.getClass();
            e65Var.H.add(d65Var);
            setControllerVisibilityListener((m75) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        t78.s(this.H != null);
        this.b0 = charSequence;
        m();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.V != drawable) {
            this.V = drawable;
            n(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
        this.g0 = z;
    }

    public void setErrorMessageProvider(ht1 ht1Var) {
        if (ht1Var != null) {
            m();
        }
    }

    public void setFullscreenButtonClickListener(n75 n75Var) {
        e65 e65Var = this.I;
        e65Var.getClass();
        this.S = n75Var;
        e65Var.setOnFullScreenModeChangedListener(this.x);
    }

    public void setFullscreenButtonState(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.o(z);
    }

    public void setImageDisplayMode(int i) {
        t78.s(this.D != null);
        if (this.U != i) {
            this.U = i;
            o();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            n(false);
        }
    }

    public void setMediaRouteButtonViewProvider(fy7 fy7Var) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setMediaRouteButtonViewProvider(fy7Var);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00e8 */
    public void setPlayer(q55 q55Var) {
        boolean z = true;
        t78.s(Looper.myLooper() == Looper.getMainLooper());
        t78.g(q55Var == null || q55Var.B0() == Looper.getMainLooper());
        q55 q55Var2 = this.P;
        if (q55Var2 == q55Var) {
            return;
        }
        View view = this.A;
        l75 l75Var = this.x;
        if (q55Var2 != null) {
            q55Var2.p0(l75Var);
            if (q55Var2.m0(27)) {
                if (view instanceof TextureView) {
                    q55Var2.v((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    q55Var2.r0((SurfaceView) view);
                }
            }
            Class cls = this.M;
            if (cls != null && cls.isAssignableFrom(q55Var2.getClass())) {
                try {
                    Method method = this.N;
                    method.getClass();
                    method.invoke(q55Var2, null);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    c82.o(e);
                    return;
                }
            }
        }
        SubtitleView subtitleView = this.F;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.P = q55Var;
        boolean zP = p();
        e65 e65Var = this.I;
        if (zP) {
            e65Var.setPlayer(q55Var);
        }
        k();
        m();
        n(true);
        if (q55Var == null) {
            if (e65Var != null) {
                e65Var.g();
                return;
            }
            return;
        }
        if (q55Var.m0(27)) {
            if (view instanceof TextureView) {
                q55Var.M0((TextureView) view);
            } else if (view instanceof SurfaceView) {
                q55Var.H((SurfaceView) view);
            }
            if (q55Var.m0(30)) {
                e33 e33Var = q55Var.d0().a;
                int i = 0;
                loop0: while (true) {
                    if (i >= e33Var.size()) {
                        z = false;
                        break;
                    }
                    if (((yd7) e33Var.get(i)).b.c == 2) {
                        yd7 yd7Var = (yd7) e33Var.get(i);
                        for (int i2 = 0; i2 < yd7Var.d.length; i2++) {
                            if (yd7Var.a(i2)) {
                                break loop0;
                            }
                        }
                    }
                    i++;
                }
                if (z) {
                    j();
                }
            } else {
                j();
            }
        }
        if (subtitleView != null && q55Var.m0(28)) {
            subtitleView.setCues(q55Var.g0().a);
        }
        q55Var.s(l75Var);
        setImageOutput(q55Var);
        e(false);
    }

    public void setRepeatToggleModes(int i) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.y;
        aspectRatioFrameLayout.getClass();
        aspectRatioFrameLayout.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.W != i) {
            this.W = i;
            k();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowFastForwardButton(z);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.z;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        e65 e65Var = this.I;
        e65Var.getClass();
        e65Var.setTimeBarScrubbingEnabled(z);
    }

    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        e65 e65Var = this.I;
        t78.s((z && e65Var == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.Q == z) {
            return;
        }
        this.Q = z;
        if (p()) {
            e65Var.setPlayer(this.P);
        } else if (e65Var != null) {
            e65Var.g();
            e65Var.setPlayer(null);
        }
        l();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.A;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public void setControllerVisibilityListener(m75 m75Var) {
        if (m75Var != null) {
            setControllerVisibilityListener((d65) null);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerView(Context context) {
        this(context, null);
    }
}
