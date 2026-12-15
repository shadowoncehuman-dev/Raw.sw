package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.testranker.android.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e65 extends FrameLayout {
    public static final float[] f1;
    public final t55 A;
    public final Drawable A0;
    public final Class B;
    public final float B0;
    public final Method C;
    public final float C0;
    public final Method D;
    public final String D0;
    public final Class E;
    public final String E0;
    public final Method F;
    public final Drawable F0;
    public final Method G;
    public final Drawable G0;
    public final CopyOnWriteArrayList H;
    public final String H0;
    public final RecyclerView I;
    public final String I0;
    public final z55 J;
    public final Drawable J0;
    public final w55 K;
    public final Drawable K0;
    public final s55 L;
    public final String L0;
    public final s55 M;
    public final String M0;
    public final k66 N;
    public q55 N0;
    public final PopupWindow O;
    public u55 O0;
    public final int P;
    public boolean P0;
    public final ImageView Q;
    public boolean Q0;
    public final ImageView R;
    public boolean R0;
    public final ImageView S;
    public boolean S0;
    public final View T;
    public boolean T0;
    public final View U;
    public boolean U0;
    public final TextView V;
    public int V0;
    public final TextView W;
    public boolean W0;
    public int X0;
    public int Y0;
    public long[] Z0;
    public final ImageView a0;
    public boolean[] a1;
    public final ImageView b0;
    public final long[] b1;
    public final ImageView c0;
    public final boolean[] c1;
    public final ImageView d0;
    public long d1;
    public final ImageView e0;
    public boolean e1;
    public final ImageView f0;
    public final View g0;
    public final View h0;
    public final View i0;
    public final TextView j0;
    public final TextView k0;
    public final ob1 l0;
    public final StringBuilder m0;
    public final Formatter n0;
    public final hb7 o0;
    public final jb7 p0;
    public final h35 q0;
    public final Drawable r0;
    public final Drawable s0;
    public final Drawable t0;
    public final Drawable u0;
    public final Drawable v0;
    public final String w0;
    public final j65 x;
    public final String x0;
    public final Resources y;
    public final String y0;
    public final Handler z;
    public final Drawable z0;

    static {
        z54.a("media3.ui");
        f1 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:100:0x047d */
    /* JADX WARN: Code duplicated, block: B:104:0x063d */
    /* JADX WARN: Code duplicated, block: B:31:0x0270 */
    /* JADX WARN: Code duplicated, block: B:34:0x0288 */
    /* JADX WARN: Code duplicated, block: B:35:0x028b */
    /* JADX WARN: Code duplicated, block: B:39:0x02a6 */
    /* JADX WARN: Code duplicated, block: B:42:0x02b7 */
    /* JADX WARN: Code duplicated, block: B:45:0x02c7 */
    /* JADX WARN: Code duplicated, block: B:48:0x02d7 */
    /* JADX WARN: Code duplicated, block: B:51:0x02ee */
    /* JADX WARN: Code duplicated, block: B:53:0x02f2 */
    /* JADX WARN: Code duplicated, block: B:54:0x02f4 */
    /* JADX WARN: Code duplicated, block: B:55:0x0316 */
    /* JADX WARN: Code duplicated, block: B:58:0x031d */
    /* JADX WARN: Code duplicated, block: B:61:0x0340 */
    /* JADX WARN: Code duplicated, block: B:64:0x0353 */
    /* JADX WARN: Code duplicated, block: B:67:0x0370 */
    /* JADX WARN: Code duplicated, block: B:70:0x0388 */
    /* JADX WARN: Code duplicated, block: B:71:0x0398 */
    /* JADX WARN: Code duplicated, block: B:74:0x03ce */
    /* JADX WARN: Code duplicated, block: B:75:0x03df */
    /* JADX WARN: Code duplicated, block: B:77:0x03e2 */
    /* JADX WARN: Code duplicated, block: B:78:0x03ea */
    /* JADX WARN: Code duplicated, block: B:81:0x03f2 */
    /* JADX WARN: Code duplicated, block: B:84:0x040b */
    /* JADX WARN: Code duplicated, block: B:85:0x041c */
    /* JADX WARN: Code duplicated, block: B:87:0x041f */
    /* JADX WARN: Code duplicated, block: B:88:0x0427 */
    /* JADX WARN: Code duplicated, block: B:91:0x042f */
    /* JADX WARN: Code duplicated, block: B:94:0x0441 */
    /* JADX WARN: Code duplicated, block: B:97:0x0453 */
    public e65(Context context, AttributeSet attributeSet) throws NoSuchMethodException {
        int resourceId;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        int i10;
        boolean z7;
        boolean z8;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Class<ExoPlayer> cls;
        Method method;
        Method method2;
        Class<?> cls2;
        Method method3;
        Method method4;
        ImageView imageView;
        ImageView imageView2;
        pi0 pi0Var;
        int i16;
        ImageView imageView3;
        pi0 pi0Var2;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        ob1 ob1Var;
        View viewFindViewById4;
        Handler.Callback callback;
        ob1 ob1Var2;
        Resources resources;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        Typeface typefaceA;
        ImageView imageView7;
        TextView textView;
        View view;
        ImageView imageView8;
        TextView textView2;
        View view2;
        ImageView imageView9;
        ImageView imageView10;
        ImageView imageView11;
        super(context, null, 0);
        Class cls3 = Boolean.TYPE;
        this.S0 = true;
        this.V0 = 5000;
        this.Y0 = 0;
        this.X0 = 200;
        int i17 = R.drawable.exo_styled_controls_previous;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, bi5.c, 0, 0);
            try {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(6, R.layout.exo_player_control_view);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(12, R.drawable.exo_styled_controls_play);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(11, R.drawable.exo_styled_controls_pause);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(10, R.drawable.exo_styled_controls_next);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(7, R.drawable.exo_styled_controls_simple_fastforward);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(15, R.drawable.exo_styled_controls_previous);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(20, R.drawable.exo_styled_controls_simple_rewind);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(9, R.drawable.exo_styled_controls_fullscreen_exit);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.exo_styled_controls_fullscreen_enter);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(17, R.drawable.exo_styled_controls_repeat_off);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(18, R.drawable.exo_styled_controls_repeat_one);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(16, R.drawable.exo_styled_controls_repeat_all);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(35, R.drawable.exo_styled_controls_shuffle_on);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(34, R.drawable.exo_styled_controls_shuffle_off);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(37, R.drawable.exo_styled_controls_subtitle_on);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(36, R.drawable.exo_styled_controls_subtitle_off);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(42, R.drawable.exo_styled_controls_vr);
                this.V0 = typedArrayObtainStyledAttributes.getInt(32, this.V0);
                this.Y0 = typedArrayObtainStyledAttributes.getInt(19, this.Y0);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(29, true);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(26, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(28, true);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(27, true);
                z7 = typedArrayObtainStyledAttributes.getBoolean(30, false);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(31, false);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(33, false);
                this.W0 = typedArrayObtainStyledAttributes.getBoolean(39, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(38, this.X0));
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                typedArrayObtainStyledAttributes.recycle();
                i = resourceId2;
                i2 = resourceId3;
                i3 = resourceId4;
                i4 = resourceId10;
                i5 = resourceId11;
                i6 = resourceId12;
                i7 = resourceId13;
                z2 = z9;
                z3 = z10;
                z4 = z11;
                i17 = resourceId7;
                z6 = z13;
                z5 = z14;
                z = z15;
                i8 = resourceId8;
                i9 = resourceId9;
                i10 = resourceId5;
                z8 = z12;
                i12 = resourceId14;
                i13 = resourceId15;
                i14 = resourceId16;
                i15 = resourceId17;
                i11 = resourceId6;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            resourceId = R.drawable.exo_styled_controls_vr;
            i = R.layout.exo_player_control_view;
            i2 = R.drawable.exo_styled_controls_play;
            i3 = R.drawable.exo_styled_controls_pause;
            i4 = R.drawable.exo_styled_controls_fullscreen_enter;
            i5 = R.drawable.exo_styled_controls_repeat_off;
            i6 = R.drawable.exo_styled_controls_repeat_one;
            i7 = R.drawable.exo_styled_controls_repeat_all;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = false;
            z6 = false;
            i8 = R.drawable.exo_styled_controls_simple_rewind;
            i9 = R.drawable.exo_styled_controls_fullscreen_exit;
            i10 = R.drawable.exo_styled_controls_next;
            z7 = false;
            z8 = true;
            i11 = R.drawable.exo_styled_controls_simple_fastforward;
            i12 = R.drawable.exo_styled_controls_shuffle_on;
            i13 = R.drawable.exo_styled_controls_shuffle_off;
            i14 = R.drawable.exo_styled_controls_subtitle_on;
            i15 = R.drawable.exo_styled_controls_subtitle_off;
        }
        LayoutInflater.from(context).inflate(i, this);
        setDescendantFocusability(262144);
        this.A = new t55(this);
        this.H = new CopyOnWriteArrayList();
        this.o0 = new hb7();
        this.p0 = new jb7();
        StringBuilder sb = new StringBuilder();
        this.m0 = sb;
        boolean z16 = z7;
        this.n0 = new Formatter(sb, Locale.getDefault());
        this.Z0 = new long[0];
        this.a1 = new boolean[0];
        this.b1 = new long[0];
        this.c1 = new boolean[0];
        this.q0 = new h35(2, this);
        try {
            cls = ExoPlayer.class;
            int i18 = ExoPlayer.a;
            try {
                try {
                    method = cls.getMethod("setScrubbingModeEnabled", cls3);
                    try {
                        method2 = cls.getMethod("isScrubbingModeEnabled", null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        method2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                    method = null;
                    method2 = null;
                    this.B = cls;
                    this.C = method;
                    this.D = method2;
                    try {
                        cls2 = Class.forName("androidx.media3.transformer.CompositionPlayer");
                        try {
                            method3 = cls2.getMethod("setScrubbingModeEnabled", cls3);
                            try {
                                method4 = cls2.getMethod("isScrubbingModeEnabled", null);
                            } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                                method4 = null;
                            }
                        } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                            method3 = null;
                            method4 = null;
                            this.E = cls2;
                            this.F = method3;
                            this.G = method4;
                            this.j0 = (TextView) findViewById(R.id.exo_duration);
                            this.k0 = (TextView) findViewById(R.id.exo_position);
                            imageView = (ImageView) findViewById(R.id.exo_subtitle);
                            this.d0 = imageView;
                            if (imageView != null) {
                                imageView.setOnClickListener(this.A);
                            }
                            imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
                            this.e0 = imageView2;
                            pi0Var = new pi0(7, this);
                            if (imageView2 == null) {
                                i16 = 8;
                            } else {
                                i16 = 8;
                                imageView2.setVisibility(8);
                                imageView2.setOnClickListener(pi0Var);
                            }
                            imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
                            this.f0 = imageView3;
                            pi0Var2 = new pi0(7, this);
                            if (imageView3 != null) {
                                imageView3.setVisibility(i16);
                                imageView3.setOnClickListener(pi0Var2);
                            }
                            viewFindViewById = findViewById(R.id.exo_settings);
                            this.g0 = viewFindViewById;
                            if (viewFindViewById != null) {
                                viewFindViewById.setOnClickListener(this.A);
                            }
                            viewFindViewById2 = findViewById(R.id.exo_playback_speed);
                            this.h0 = viewFindViewById2;
                            if (viewFindViewById2 != null) {
                                viewFindViewById2.setOnClickListener(this.A);
                            }
                            viewFindViewById3 = findViewById(R.id.exo_audio_track);
                            this.i0 = viewFindViewById3;
                            if (viewFindViewById3 != null) {
                                viewFindViewById3.setOnClickListener(this.A);
                            }
                            ob1Var = (ob1) findViewById(R.id.exo_progress);
                            viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
                            if (ob1Var != null) {
                                this.l0 = ob1Var;
                                callback = null;
                            } else if (viewFindViewById4 != null) {
                                ob1 ob1Var3 = new ob1(context, attributeSet);
                                ob1Var3.setId(R.id.exo_progress);
                                ob1Var3.setLayoutParams(viewFindViewById4.getLayoutParams());
                                ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
                                int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
                                viewGroup.removeView(viewFindViewById4);
                                viewGroup.addView(ob1Var3, iIndexOfChild);
                                this.l0 = ob1Var3;
                                callback = null;
                            } else {
                                callback = null;
                                this.l0 = null;
                            }
                            ob1Var2 = this.l0;
                            if (ob1Var2 != null) {
                                t55 t55Var = this.A;
                                t55Var.getClass();
                                ob1Var2.U.add(t55Var);
                            }
                            this.z = sq7.p(callback);
                            resources = context.getResources();
                            this.y = resources;
                            imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
                            this.S = imageView4;
                            if (imageView4 != null) {
                                imageView4.setOnClickListener(this.A);
                            }
                            imageView5 = (ImageView) findViewById(R.id.exo_prev);
                            this.Q = imageView5;
                            if (imageView5 != null) {
                                imageView5.setImageDrawable(resources.getDrawable(i17, context.getTheme()));
                                imageView5.setOnClickListener(this.A);
                            }
                            imageView6 = (ImageView) findViewById(R.id.exo_next);
                            this.R = imageView6;
                            if (imageView6 != null) {
                                imageView6.setImageDrawable(resources.getDrawable(i10, context.getTheme()));
                                imageView6.setOnClickListener(this.A);
                            }
                            ThreadLocal threadLocal = i46.a;
                            if (context.isRestricted()) {
                                typefaceA = null;
                            } else {
                                typefaceA = i46.a(context, R.font.roboto_medium_numbers, new TypedValue(), 0, null, false, false);
                            }
                            imageView7 = (ImageView) findViewById(R.id.exo_rew);
                            textView = (TextView) findViewById(R.id.exo_rew_with_amount);
                            if (imageView7 != null) {
                                imageView7.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                                this.U = imageView7;
                                this.W = null;
                            } else if (textView != null) {
                                textView.setTypeface(typefaceA);
                                this.W = textView;
                                this.U = textView;
                            } else {
                                this.W = null;
                                this.U = null;
                            }
                            view = this.U;
                            if (view != null) {
                                view.setOnClickListener(this.A);
                            }
                            imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
                            textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                            if (imageView8 != null) {
                                imageView8.setImageDrawable(resources.getDrawable(i11, context.getTheme()));
                                this.T = imageView8;
                                this.V = null;
                            } else if (textView2 != null) {
                                textView2.setTypeface(typefaceA);
                                this.V = textView2;
                                this.T = textView2;
                            } else {
                                this.V = null;
                                this.T = null;
                            }
                            view2 = this.T;
                            if (view2 != null) {
                                view2.setOnClickListener(this.A);
                            }
                            imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                            this.a0 = imageView9;
                            if (imageView9 != null) {
                                imageView9.setOnClickListener(this.A);
                            }
                            imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
                            this.b0 = imageView10;
                            if (imageView10 != null) {
                                imageView10.setOnClickListener(this.A);
                            }
                            this.B0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                            this.C0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                            imageView11 = (ImageView) findViewById(R.id.exo_vr);
                            this.c0 = imageView11;
                            if (imageView11 != null) {
                                imageView11.setImageDrawable(resources.getDrawable(resourceId, context.getTheme()));
                                n(imageView11, false);
                            }
                            j65 j65Var = new j65(this);
                            this.x = j65Var;
                            j65Var.D = z;
                            z55 z55Var = new z55(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                            this.J = z55Var;
                            this.P = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                            RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                            this.I = recyclerView;
                            recyclerView.setAdapter(z55Var);
                            getContext();
                            recyclerView.setLayoutManager(new LinearLayoutManager(1));
                            PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                            this.O = popupWindow;
                            popupWindow.setOnDismissListener(this.A);
                            this.e1 = true;
                            Resources resources2 = getResources();
                            k66 k66Var = new k66();
                            resources2.getClass();
                            k66Var.x = resources2;
                            this.N = k66Var;
                            this.F0 = resources.getDrawable(i14, context.getTheme());
                            this.G0 = resources.getDrawable(i15, context.getTheme());
                            this.H0 = resources.getString(R.string.exo_controls_cc_enabled_description);
                            this.I0 = resources.getString(R.string.exo_controls_cc_disabled_description);
                            this.L = new s55(this, 1);
                            this.M = new s55(this, 0);
                            this.K = new w55(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1);
                            this.r0 = resources.getDrawable(i2, context.getTheme());
                            this.s0 = resources.getDrawable(i3, context.getTheme());
                            this.J0 = resources.getDrawable(i9, context.getTheme());
                            this.K0 = resources.getDrawable(i4, context.getTheme());
                            this.t0 = resources.getDrawable(i5, context.getTheme());
                            this.u0 = resources.getDrawable(i6, context.getTheme());
                            this.v0 = resources.getDrawable(i7, context.getTheme());
                            this.z0 = resources.getDrawable(i12, context.getTheme());
                            this.A0 = resources.getDrawable(i13, context.getTheme());
                            this.L0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                            this.M0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                            this.w0 = resources.getString(R.string.exo_controls_repeat_off_description);
                            this.x0 = resources.getString(R.string.exo_controls_repeat_one_description);
                            this.y0 = resources.getString(R.string.exo_controls_repeat_all_description);
                            this.D0 = resources.getString(R.string.exo_controls_shuffle_on_description);
                            this.E0 = resources.getString(R.string.exo_controls_shuffle_off_description);
                            j65Var.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                            j65Var.h(this.T, z3);
                            j65Var.h(this.U, z2);
                            j65Var.h(imageView5, z4);
                            j65Var.h(imageView6, z8);
                            j65Var.h(imageView10, z16);
                            j65Var.h(this.d0, z6);
                            j65Var.h(imageView11, z5);
                            j65Var.h(imageView9, this.Y0 != 0);
                            addOnLayoutChangeListener(new md0(3, this));
                        }
                    } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                        cls2 = null;
                    }
                    this.E = cls2;
                    this.F = method3;
                    this.G = method4;
                    this.j0 = (TextView) findViewById(R.id.exo_duration);
                    this.k0 = (TextView) findViewById(R.id.exo_position);
                    imageView = (ImageView) findViewById(R.id.exo_subtitle);
                    this.d0 = imageView;
                    if (imageView != null) {
                        imageView.setOnClickListener(this.A);
                    }
                    imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
                    this.e0 = imageView2;
                    pi0Var = new pi0(7, this);
                    if (imageView2 == null) {
                        i16 = 8;
                    } else {
                        i16 = 8;
                        imageView2.setVisibility(8);
                        imageView2.setOnClickListener(pi0Var);
                    }
                    imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
                    this.f0 = imageView3;
                    pi0Var2 = new pi0(7, this);
                    if (imageView3 != null) {
                        imageView3.setVisibility(i16);
                        imageView3.setOnClickListener(pi0Var2);
                    }
                    viewFindViewById = findViewById(R.id.exo_settings);
                    this.g0 = viewFindViewById;
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.A);
                    }
                    viewFindViewById2 = findViewById(R.id.exo_playback_speed);
                    this.h0 = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(this.A);
                    }
                    viewFindViewById3 = findViewById(R.id.exo_audio_track);
                    this.i0 = viewFindViewById3;
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setOnClickListener(this.A);
                    }
                    ob1Var = (ob1) findViewById(R.id.exo_progress);
                    viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
                    if (ob1Var != null) {
                        this.l0 = ob1Var;
                        callback = null;
                    } else if (viewFindViewById4 != null) {
                        ob1 ob1Var4 = new ob1(context, attributeSet);
                        ob1Var4.setId(R.id.exo_progress);
                        ob1Var4.setLayoutParams(viewFindViewById4.getLayoutParams());
                        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4.getParent();
                        int iIndexOfChild2 = viewGroup2.indexOfChild(viewFindViewById4);
                        viewGroup2.removeView(viewFindViewById4);
                        viewGroup2.addView(ob1Var4, iIndexOfChild2);
                        this.l0 = ob1Var4;
                        callback = null;
                    } else {
                        callback = null;
                        this.l0 = null;
                    }
                    ob1Var2 = this.l0;
                    if (ob1Var2 != null) {
                        t55 t55Var2 = this.A;
                        t55Var2.getClass();
                        ob1Var2.U.add(t55Var2);
                    }
                    this.z = sq7.p(callback);
                    resources = context.getResources();
                    this.y = resources;
                    imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
                    this.S = imageView4;
                    if (imageView4 != null) {
                        imageView4.setOnClickListener(this.A);
                    }
                    imageView5 = (ImageView) findViewById(R.id.exo_prev);
                    this.Q = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(resources.getDrawable(i17, context.getTheme()));
                        imageView5.setOnClickListener(this.A);
                    }
                    imageView6 = (ImageView) findViewById(R.id.exo_next);
                    this.R = imageView6;
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(resources.getDrawable(i10, context.getTheme()));
                        imageView6.setOnClickListener(this.A);
                    }
                    ThreadLocal threadLocal2 = i46.a;
                    if (context.isRestricted()) {
                        typefaceA = null;
                    } else {
                        typefaceA = i46.a(context, R.font.roboto_medium_numbers, new TypedValue(), 0, null, false, false);
                    }
                    imageView7 = (ImageView) findViewById(R.id.exo_rew);
                    textView = (TextView) findViewById(R.id.exo_rew_with_amount);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                        this.U = imageView7;
                        this.W = null;
                    } else if (textView != null) {
                        textView.setTypeface(typefaceA);
                        this.W = textView;
                        this.U = textView;
                    } else {
                        this.W = null;
                        this.U = null;
                    }
                    view = this.U;
                    if (view != null) {
                        view.setOnClickListener(this.A);
                    }
                    imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
                    textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                    if (imageView8 != null) {
                        imageView8.setImageDrawable(resources.getDrawable(i11, context.getTheme()));
                        this.T = imageView8;
                        this.V = null;
                    } else if (textView2 != null) {
                        textView2.setTypeface(typefaceA);
                        this.V = textView2;
                        this.T = textView2;
                    } else {
                        this.V = null;
                        this.T = null;
                    }
                    view2 = this.T;
                    if (view2 != null) {
                        view2.setOnClickListener(this.A);
                    }
                    imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                    this.a0 = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(this.A);
                    }
                    imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
                    this.b0 = imageView10;
                    if (imageView10 != null) {
                        imageView10.setOnClickListener(this.A);
                    }
                    this.B0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                    this.C0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                    imageView11 = (ImageView) findViewById(R.id.exo_vr);
                    this.c0 = imageView11;
                    if (imageView11 != null) {
                        imageView11.setImageDrawable(resources.getDrawable(resourceId, context.getTheme()));
                        n(imageView11, false);
                    }
                    j65 j65Var2 = new j65(this);
                    this.x = j65Var2;
                    j65Var2.D = z;
                    z55 z55Var2 = new z55(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                    this.J = z55Var2;
                    this.P = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                    RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                    this.I = recyclerView2;
                    recyclerView2.setAdapter(z55Var2);
                    getContext();
                    recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                    PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
                    this.O = popupWindow2;
                    popupWindow2.setOnDismissListener(this.A);
                    this.e1 = true;
                    Resources resources3 = getResources();
                    k66 k66Var2 = new k66();
                    resources3.getClass();
                    k66Var2.x = resources3;
                    this.N = k66Var2;
                    this.F0 = resources.getDrawable(i14, context.getTheme());
                    this.G0 = resources.getDrawable(i15, context.getTheme());
                    this.H0 = resources.getString(R.string.exo_controls_cc_enabled_description);
                    this.I0 = resources.getString(R.string.exo_controls_cc_disabled_description);
                    this.L = new s55(this, 1);
                    this.M = new s55(this, 0);
                    this.K = new w55(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1);
                    this.r0 = resources.getDrawable(i2, context.getTheme());
                    this.s0 = resources.getDrawable(i3, context.getTheme());
                    this.J0 = resources.getDrawable(i9, context.getTheme());
                    this.K0 = resources.getDrawable(i4, context.getTheme());
                    this.t0 = resources.getDrawable(i5, context.getTheme());
                    this.u0 = resources.getDrawable(i6, context.getTheme());
                    this.v0 = resources.getDrawable(i7, context.getTheme());
                    this.z0 = resources.getDrawable(i12, context.getTheme());
                    this.A0 = resources.getDrawable(i13, context.getTheme());
                    this.L0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                    this.M0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                    this.w0 = resources.getString(R.string.exo_controls_repeat_off_description);
                    this.x0 = resources.getString(R.string.exo_controls_repeat_one_description);
                    this.y0 = resources.getString(R.string.exo_controls_repeat_all_description);
                    this.D0 = resources.getString(R.string.exo_controls_shuffle_on_description);
                    this.E0 = resources.getString(R.string.exo_controls_shuffle_off_description);
                    j65Var2.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                    j65Var2.h(this.T, z3);
                    j65Var2.h(this.U, z2);
                    j65Var2.h(imageView5, z4);
                    j65Var2.h(imageView6, z8);
                    j65Var2.h(imageView10, z16);
                    j65Var2.h(this.d0, z6);
                    j65Var2.h(imageView11, z5);
                    j65Var2.h(imageView9, this.Y0 != 0);
                    addOnLayoutChangeListener(new md0(3, this));
                }
                cls2 = Class.forName("androidx.media3.transformer.CompositionPlayer");
                try {
                    method3 = cls2.getMethod("setScrubbingModeEnabled", cls3);
                    try {
                        method4 = cls2.getMethod("isScrubbingModeEnabled", null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused6) {
                        method4 = null;
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused7) {
                    method3 = null;
                    method4 = null;
                    this.E = cls2;
                    this.F = method3;
                    this.G = method4;
                    this.j0 = (TextView) findViewById(R.id.exo_duration);
                    this.k0 = (TextView) findViewById(R.id.exo_position);
                    imageView = (ImageView) findViewById(R.id.exo_subtitle);
                    this.d0 = imageView;
                    if (imageView != null) {
                        imageView.setOnClickListener(this.A);
                    }
                    imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
                    this.e0 = imageView2;
                    pi0Var = new pi0(7, this);
                    if (imageView2 == null) {
                        i16 = 8;
                    } else {
                        i16 = 8;
                        imageView2.setVisibility(8);
                        imageView2.setOnClickListener(pi0Var);
                    }
                    imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
                    this.f0 = imageView3;
                    pi0Var2 = new pi0(7, this);
                    if (imageView3 != null) {
                        imageView3.setVisibility(i16);
                        imageView3.setOnClickListener(pi0Var2);
                    }
                    viewFindViewById = findViewById(R.id.exo_settings);
                    this.g0 = viewFindViewById;
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(this.A);
                    }
                    viewFindViewById2 = findViewById(R.id.exo_playback_speed);
                    this.h0 = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(this.A);
                    }
                    viewFindViewById3 = findViewById(R.id.exo_audio_track);
                    this.i0 = viewFindViewById3;
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setOnClickListener(this.A);
                    }
                    ob1Var = (ob1) findViewById(R.id.exo_progress);
                    viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
                    if (ob1Var != null) {
                        this.l0 = ob1Var;
                        callback = null;
                    } else if (viewFindViewById4 != null) {
                        ob1 ob1Var5 = new ob1(context, attributeSet);
                        ob1Var5.setId(R.id.exo_progress);
                        ob1Var5.setLayoutParams(viewFindViewById4.getLayoutParams());
                        ViewGroup viewGroup3 = (ViewGroup) viewFindViewById4.getParent();
                        int iIndexOfChild3 = viewGroup3.indexOfChild(viewFindViewById4);
                        viewGroup3.removeView(viewFindViewById4);
                        viewGroup3.addView(ob1Var5, iIndexOfChild3);
                        this.l0 = ob1Var5;
                        callback = null;
                    } else {
                        callback = null;
                        this.l0 = null;
                    }
                    ob1Var2 = this.l0;
                    if (ob1Var2 != null) {
                        t55 t55Var3 = this.A;
                        t55Var3.getClass();
                        ob1Var2.U.add(t55Var3);
                    }
                    this.z = sq7.p(callback);
                    resources = context.getResources();
                    this.y = resources;
                    imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
                    this.S = imageView4;
                    if (imageView4 != null) {
                        imageView4.setOnClickListener(this.A);
                    }
                    imageView5 = (ImageView) findViewById(R.id.exo_prev);
                    this.Q = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(resources.getDrawable(i17, context.getTheme()));
                        imageView5.setOnClickListener(this.A);
                    }
                    imageView6 = (ImageView) findViewById(R.id.exo_next);
                    this.R = imageView6;
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(resources.getDrawable(i10, context.getTheme()));
                        imageView6.setOnClickListener(this.A);
                    }
                    ThreadLocal threadLocal3 = i46.a;
                    if (context.isRestricted()) {
                        typefaceA = null;
                    } else {
                        typefaceA = i46.a(context, R.font.roboto_medium_numbers, new TypedValue(), 0, null, false, false);
                    }
                    imageView7 = (ImageView) findViewById(R.id.exo_rew);
                    textView = (TextView) findViewById(R.id.exo_rew_with_amount);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
                        this.U = imageView7;
                        this.W = null;
                    } else if (textView != null) {
                        textView.setTypeface(typefaceA);
                        this.W = textView;
                        this.U = textView;
                    } else {
                        this.W = null;
                        this.U = null;
                    }
                    view = this.U;
                    if (view != null) {
                        view.setOnClickListener(this.A);
                    }
                    imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
                    textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                    if (imageView8 != null) {
                        imageView8.setImageDrawable(resources.getDrawable(i11, context.getTheme()));
                        this.T = imageView8;
                        this.V = null;
                    } else if (textView2 != null) {
                        textView2.setTypeface(typefaceA);
                        this.V = textView2;
                        this.T = textView2;
                    } else {
                        this.V = null;
                        this.T = null;
                    }
                    view2 = this.T;
                    if (view2 != null) {
                        view2.setOnClickListener(this.A);
                    }
                    imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                    this.a0 = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(this.A);
                    }
                    imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
                    this.b0 = imageView10;
                    if (imageView10 != null) {
                        imageView10.setOnClickListener(this.A);
                    }
                    this.B0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                    this.C0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                    imageView11 = (ImageView) findViewById(R.id.exo_vr);
                    this.c0 = imageView11;
                    if (imageView11 != null) {
                        imageView11.setImageDrawable(resources.getDrawable(resourceId, context.getTheme()));
                        n(imageView11, false);
                    }
                    j65 j65Var3 = new j65(this);
                    this.x = j65Var3;
                    j65Var3.D = z;
                    z55 z55Var3 = new z55(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
                    this.J = z55Var3;
                    this.P = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                    RecyclerView recyclerView3 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                    this.I = recyclerView3;
                    recyclerView3.setAdapter(z55Var3);
                    getContext();
                    recyclerView3.setLayoutManager(new LinearLayoutManager(1));
                    PopupWindow popupWindow3 = new PopupWindow((View) recyclerView3, -2, -2, true);
                    this.O = popupWindow3;
                    popupWindow3.setOnDismissListener(this.A);
                    this.e1 = true;
                    Resources resources4 = getResources();
                    k66 k66Var3 = new k66();
                    resources4.getClass();
                    k66Var3.x = resources4;
                    this.N = k66Var3;
                    this.F0 = resources.getDrawable(i14, context.getTheme());
                    this.G0 = resources.getDrawable(i15, context.getTheme());
                    this.H0 = resources.getString(R.string.exo_controls_cc_enabled_description);
                    this.I0 = resources.getString(R.string.exo_controls_cc_disabled_description);
                    this.L = new s55(this, 1);
                    this.M = new s55(this, 0);
                    this.K = new w55(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1);
                    this.r0 = resources.getDrawable(i2, context.getTheme());
                    this.s0 = resources.getDrawable(i3, context.getTheme());
                    this.J0 = resources.getDrawable(i9, context.getTheme());
                    this.K0 = resources.getDrawable(i4, context.getTheme());
                    this.t0 = resources.getDrawable(i5, context.getTheme());
                    this.u0 = resources.getDrawable(i6, context.getTheme());
                    this.v0 = resources.getDrawable(i7, context.getTheme());
                    this.z0 = resources.getDrawable(i12, context.getTheme());
                    this.A0 = resources.getDrawable(i13, context.getTheme());
                    this.L0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                    this.M0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                    this.w0 = resources.getString(R.string.exo_controls_repeat_off_description);
                    this.x0 = resources.getString(R.string.exo_controls_repeat_one_description);
                    this.y0 = resources.getString(R.string.exo_controls_repeat_all_description);
                    this.D0 = resources.getString(R.string.exo_controls_shuffle_on_description);
                    this.E0 = resources.getString(R.string.exo_controls_shuffle_off_description);
                    j65Var3.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                    j65Var3.h(this.T, z3);
                    j65Var3.h(this.U, z2);
                    j65Var3.h(imageView5, z4);
                    j65Var3.h(imageView6, z8);
                    j65Var3.h(imageView10, z16);
                    j65Var3.h(this.d0, z6);
                    j65Var3.h(imageView11, z5);
                    j65Var3.h(imageView9, this.Y0 != 0);
                    addOnLayoutChangeListener(new md0(3, this));
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused8) {
                cls2 = null;
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused9) {
            cls = null;
        }
        this.B = cls;
        this.C = method;
        this.D = method2;
        this.E = cls2;
        this.F = method3;
        this.G = method4;
        this.j0 = (TextView) findViewById(R.id.exo_duration);
        this.k0 = (TextView) findViewById(R.id.exo_position);
        imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.d0 = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.A);
        }
        imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.e0 = imageView2;
        pi0Var = new pi0(7, this);
        if (imageView2 == null) {
            i16 = 8;
        } else {
            i16 = 8;
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(pi0Var);
        }
        imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.f0 = imageView3;
        pi0Var2 = new pi0(7, this);
        if (imageView3 != null) {
            imageView3.setVisibility(i16);
            imageView3.setOnClickListener(pi0Var2);
        }
        viewFindViewById = findViewById(R.id.exo_settings);
        this.g0 = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.A);
        }
        viewFindViewById2 = findViewById(R.id.exo_playback_speed);
        this.h0 = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this.A);
        }
        viewFindViewById3 = findViewById(R.id.exo_audio_track);
        this.i0 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.A);
        }
        ob1Var = (ob1) findViewById(R.id.exo_progress);
        viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (ob1Var != null) {
            this.l0 = ob1Var;
            callback = null;
        } else if (viewFindViewById4 != null) {
            ob1 ob1Var6 = new ob1(context, attributeSet);
            ob1Var6.setId(R.id.exo_progress);
            ob1Var6.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup4 = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild4 = viewGroup4.indexOfChild(viewFindViewById4);
            viewGroup4.removeView(viewFindViewById4);
            viewGroup4.addView(ob1Var6, iIndexOfChild4);
            this.l0 = ob1Var6;
            callback = null;
        } else {
            callback = null;
            this.l0 = null;
        }
        ob1Var2 = this.l0;
        if (ob1Var2 != null) {
            t55 t55Var4 = this.A;
            t55Var4.getClass();
            ob1Var2.U.add(t55Var4);
        }
        this.z = sq7.p(callback);
        resources = context.getResources();
        this.y = resources;
        imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
        this.S = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(this.A);
        }
        imageView5 = (ImageView) findViewById(R.id.exo_prev);
        this.Q = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(resources.getDrawable(i17, context.getTheme()));
            imageView5.setOnClickListener(this.A);
        }
        imageView6 = (ImageView) findViewById(R.id.exo_next);
        this.R = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(resources.getDrawable(i10, context.getTheme()));
            imageView6.setOnClickListener(this.A);
        }
        ThreadLocal threadLocal4 = i46.a;
        if (context.isRestricted()) {
            typefaceA = null;
        } else {
            typefaceA = i46.a(context, R.font.roboto_medium_numbers, new TypedValue(), 0, null, false, false);
        }
        imageView7 = (ImageView) findViewById(R.id.exo_rew);
        textView = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(resources.getDrawable(i8, context.getTheme()));
            this.U = imageView7;
            this.W = null;
        } else if (textView != null) {
            textView.setTypeface(typefaceA);
            this.W = textView;
            this.U = textView;
        } else {
            this.W = null;
            this.U = null;
        }
        view = this.U;
        if (view != null) {
            view.setOnClickListener(this.A);
        }
        imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
        textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(resources.getDrawable(i11, context.getTheme()));
            this.T = imageView8;
            this.V = null;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceA);
            this.V = textView2;
            this.T = textView2;
        } else {
            this.V = null;
            this.T = null;
        }
        view2 = this.T;
        if (view2 != null) {
            view2.setOnClickListener(this.A);
        }
        imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.a0 = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(this.A);
        }
        imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
        this.b0 = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(this.A);
        }
        this.B0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.C0 = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView11 = (ImageView) findViewById(R.id.exo_vr);
        this.c0 = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(resources.getDrawable(resourceId, context.getTheme()));
            n(imageView11, false);
        }
        j65 j65Var4 = new j65(this);
        this.x = j65Var4;
        j65Var4.D = z;
        z55 z55Var4 = new z55(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
        this.J = z55Var4;
        this.P = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView4 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.I = recyclerView4;
        recyclerView4.setAdapter(z55Var4);
        getContext();
        recyclerView4.setLayoutManager(new LinearLayoutManager(1));
        PopupWindow popupWindow4 = new PopupWindow((View) recyclerView4, -2, -2, true);
        this.O = popupWindow4;
        popupWindow4.setOnDismissListener(this.A);
        this.e1 = true;
        Resources resources5 = getResources();
        k66 k66Var4 = new k66();
        resources5.getClass();
        k66Var4.x = resources5;
        this.N = k66Var4;
        this.F0 = resources.getDrawable(i14, context.getTheme());
        this.G0 = resources.getDrawable(i15, context.getTheme());
        this.H0 = resources.getString(R.string.exo_controls_cc_enabled_description);
        this.I0 = resources.getString(R.string.exo_controls_cc_disabled_description);
        this.L = new s55(this, 1);
        this.M = new s55(this, 0);
        this.K = new w55(this, resources.getStringArray(R.array.exo_controls_playback_speeds), f1);
        this.r0 = resources.getDrawable(i2, context.getTheme());
        this.s0 = resources.getDrawable(i3, context.getTheme());
        this.J0 = resources.getDrawable(i9, context.getTheme());
        this.K0 = resources.getDrawable(i4, context.getTheme());
        this.t0 = resources.getDrawable(i5, context.getTheme());
        this.u0 = resources.getDrawable(i6, context.getTheme());
        this.v0 = resources.getDrawable(i7, context.getTheme());
        this.z0 = resources.getDrawable(i12, context.getTheme());
        this.A0 = resources.getDrawable(i13, context.getTheme());
        this.L0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.M0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.w0 = resources.getString(R.string.exo_controls_repeat_off_description);
        this.x0 = resources.getString(R.string.exo_controls_repeat_one_description);
        this.y0 = resources.getString(R.string.exo_controls_repeat_all_description);
        this.D0 = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.E0 = resources.getString(R.string.exo_controls_shuffle_off_description);
        j65Var4.h((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        j65Var4.h(this.T, z3);
        j65Var4.h(this.U, z2);
        j65Var4.h(imageView5, z4);
        j65Var4.h(imageView6, z8);
        j65Var4.h(imageView10, z16);
        j65Var4.h(this.d0, z6);
        j65Var4.h(imageView11, z5);
        j65Var4.h(imageView9, this.Y0 != 0);
        addOnLayoutChangeListener(new md0(3, this));
    }

    public static void a(e65 e65Var, q55 q55Var, long j) {
        if (e65Var.T0) {
            if (q55Var.m0(17) && q55Var.m0(10)) {
                kb7 kb7VarY0 = q55Var.y0();
                int iO = kb7VarY0.o();
                int i = 0;
                while (true) {
                    long jC0 = sq7.c0(kb7VarY0.m(i, e65Var.p0, 0L).l);
                    if (j < jC0) {
                        break;
                    }
                    if (i == iO - 1) {
                        j = jC0;
                        break;
                    } else {
                        j -= jC0;
                        i++;
                    }
                }
                q55Var.j(i, j);
            }
        } else if (q55Var.m0(5)) {
            q55Var.M(j);
        }
        e65Var.s();
    }

    public static boolean c(q55 q55Var, jb7 jb7Var) {
        kb7 kb7VarY0;
        int iO;
        if (q55Var.m0(17) && (iO = (kb7VarY0 = q55Var.y0()).o()) > 1 && iO <= 100) {
            for (int i = 0; i < iO; i++) {
                if (kb7VarY0.m(i, jb7Var, 0L).l != -9223372036854775807L) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        q55 q55Var = this.N0;
        if (q55Var == null || !q55Var.m0(13)) {
            return;
        }
        q55 q55Var2 = this.N0;
        q55Var2.a(new b55(f, q55Var2.e().b));
    }

    public final boolean d(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        q55 q55Var = this.N0;
        if (q55Var == null) {
            return false;
        }
        if (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87 && keyCode != 88) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                if (q55Var.b0() != 4 && q55Var.m0(12)) {
                    q55Var.L0();
                }
            } else if (keyCode == 89 && q55Var.m0(11)) {
                q55Var.N0();
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 79 || keyCode == 85) {
                    if (sq7.Y(q55Var, this.S0)) {
                        sq7.G(q55Var);
                    } else if (q55Var.m0(1)) {
                        q55Var.pause();
                    }
                } else if (keyCode != 87) {
                    if (keyCode != 88) {
                        if (keyCode == 126) {
                            sq7.G(q55Var);
                        } else if (keyCode == 127) {
                            String str = sq7.a;
                            if (q55Var.m0(1)) {
                                q55Var.pause();
                            }
                        }
                    } else if (q55Var.m0(7)) {
                        q55Var.Q();
                    }
                } else if (q55Var.m0(9)) {
                    q55Var.K0();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return d(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e(uw5 uw5Var, View view) {
        this.I.setAdapter(uw5Var);
        u();
        this.e1 = false;
        PopupWindow popupWindow = this.O;
        popupWindow.dismiss();
        this.e1 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i = this.P;
        popupWindow.showAsDropDown(view, width - i, (-popupWindow.getHeight()) - i);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033 */
    /* JADX WARN: Code duplicated, block: B:22:0x0078 */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 */
    public final g06 f(zd7 zd7Var, int i) {
        String strM;
        String string;
        ek8.f(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        e33 e33Var = zd7Var.a;
        int i2 = 0;
        int i3 = 0;
        while (i2 < e33Var.size()) {
            yd7 yd7Var = (yd7) e33Var.get(i2);
            if (yd7Var.b.c == i) {
                int i4 = 0;
                while (i4 < yd7Var.a) {
                    if (yd7Var.a(i4)) {
                        ue2 ue2Var = yd7Var.b.d[i4];
                        int i5 = ue2Var.e;
                        int i6 = ue2Var.j;
                        if ((i5 & 2) == 0) {
                            k66 k66Var = this.N;
                            Resources resources = (Resources) k66Var.x;
                            Resources resources2 = (Resources) k66Var.x;
                            String str = ue2Var.n;
                            int i7 = ue2Var.F;
                            int i8 = ue2Var.v;
                            int i9 = ue2Var.u;
                            int i10 = i3;
                            String str2 = ue2Var.k;
                            int i11 = je4.i(str);
                            if (i11 == -1) {
                                if (je4.j(str2) != null) {
                                    i11 = 2;
                                } else if (je4.b(str2) != null) {
                                    i11 = 1;
                                } else if (i9 != -1 || i8 != -1) {
                                    i11 = 2;
                                } else if (i7 == -1 && ue2Var.G == -1) {
                                    i11 = -1;
                                } else {
                                    i11 = 1;
                                }
                            }
                            if (i11 == 2) {
                                strM = k66Var.t(new String[]{k66Var.n(ue2Var), (i9 == -1 || i8 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i9), Integer.valueOf(i8)), i6 != -1 ? resources2.getString(R.string.exo_track_bitrate, Float.valueOf(i6 / 1000000.0f)) : ""});
                            } else if (i11 == 1) {
                                String strM2 = k66Var.m(ue2Var);
                                if (i7 == -1 || i7 < 1) {
                                    string = "";
                                } else if (i7 == 1) {
                                    string = resources.getString(R.string.exo_track_mono);
                                } else if (i7 == 2) {
                                    string = resources.getString(R.string.exo_track_stereo);
                                } else if (i7 == 6 || i7 == 7) {
                                    string = resources.getString(R.string.exo_track_surround_5_point_1);
                                } else {
                                    string = i7 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1);
                                }
                                strM = k66Var.t(new String[]{strM2, string, i6 != -1 ? resources2.getString(R.string.exo_track_bitrate, Float.valueOf(i6 / 1000000.0f)) : ""});
                            } else {
                                strM = k66Var.m(ue2Var);
                            }
                            if (strM.isEmpty()) {
                                String str3 = ue2Var.d;
                                strM = (str3 == null || str3.trim().isEmpty()) ? resources.getString(R.string.exo_track_unknown) : resources.getString(R.string.exo_track_unknown_name, str3);
                            }
                            b65 b65Var = new b65(zd7Var, i2, i4, strM);
                            i3 = i10 + 1;
                            int iB = x23.b(objArrCopyOf.length, i3);
                            if (iB > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
                            }
                            objArrCopyOf[i10] = b65Var;
                        }
                    }
                    i4++;
                    e33Var = e33Var;
                    yd7Var = yd7Var;
                }
            }
            i2++;
            e33Var = e33Var;
        }
        return e33.i(i3, objArrCopyOf);
    }

    public final void g() {
        j65 j65Var = this.x;
        int i = j65Var.A;
        if (i == 3 || i == 2) {
            return;
        }
        j65Var.f();
        if (!j65Var.D) {
            j65Var.i(2);
        } else if (j65Var.A == 1) {
            j65Var.n.start();
        } else {
            j65Var.o.start();
        }
    }

    public q55 getPlayer() {
        return this.N0;
    }

    public int getRepeatToggleModes() {
        return this.Y0;
    }

    public boolean getShowShuffleButton() {
        return this.x.b(this.b0);
    }

    public boolean getShowSubtitleButton() {
        return this.x.b(this.d0);
    }

    public int getShowTimeoutMs() {
        return this.V0;
    }

    public boolean getShowVrButton() {
        return this.x.b(this.c0);
    }

    public final boolean h(q55 q55Var) {
        Class cls;
        return (q55Var == null || (cls = this.E) == null || !cls.isAssignableFrom(q55Var.getClass())) ? false : true;
    }

    public final boolean i(q55 q55Var) {
        Class cls;
        return (q55Var == null || (cls = this.B) == null || !cls.isAssignableFrom(q55Var.getClass())) ? false : true;
    }

    public final boolean j() {
        j65 j65Var = this.x;
        return j65Var.A == 0 && j65Var.a.l();
    }

    public final boolean k(q55 q55Var) {
        Throwable e;
        try {
            if (i(q55Var)) {
                Method method = this.D;
                method.getClass();
                Object objInvoke = method.invoke(q55Var, null);
                objInvoke.getClass();
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
            if (h(q55Var)) {
                Method method2 = this.G;
                method2.getClass();
                Object objInvoke2 = method2.invoke(q55Var, null);
                objInvoke2.getClass();
                if (((Boolean) objInvoke2).booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (IllegalAccessException e2) {
            e = e2;
            c82.o(e);
            return false;
        } catch (InvocationTargetException e3) {
            e = e3;
            c82.o(e);
            return false;
        }
    }

    public final boolean l() {
        return getVisibility() == 0;
    }

    public final void m() {
        q();
        p();
        t();
        v();
        x();
        r();
        w();
    }

    public final void n(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.B0 : this.C0);
    }

    public final void o(boolean z) {
        n75 n75Var;
        if (this.P0 == z) {
            return;
        }
        this.P0 = z;
        String str = this.M0;
        Drawable drawable = this.K0;
        String str2 = this.L0;
        Drawable drawable2 = this.J0;
        ImageView imageView = this.e0;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            } else {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            }
        }
        ImageView imageView2 = this.f0;
        if (imageView2 != null) {
            if (z) {
                imageView2.setImageDrawable(drawable2);
                imageView2.setContentDescription(str2);
            } else {
                imageView2.setImageDrawable(drawable);
                imageView2.setContentDescription(str);
            }
        }
        u55 u55Var = this.O0;
        if (u55Var == null || (n75Var = ((l75) u55Var).z.S) == null) {
            return;
        }
        n75Var.a(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j65 j65Var = this.x;
        j65Var.a.addOnLayoutChangeListener(j65Var.y);
        this.Q0 = true;
        if (j()) {
            j65Var.g();
        }
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j65 j65Var = this.x;
        j65Var.a.removeOnLayoutChangeListener(j65Var.y);
        this.Q0 = false;
        removeCallbacks(this.q0);
        j65Var.f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.x.b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void p() {
        boolean zM0;
        boolean zM1;
        boolean zM2;
        boolean zM3;
        boolean zM4;
        if (l() && this.Q0) {
            q55 q55Var = this.N0;
            if (q55Var != null) {
                zM0 = (this.R0 && c(q55Var, this.p0)) ? q55Var.m0(10) : q55Var.m0(5);
                zM2 = q55Var.m0(7);
                zM3 = q55Var.m0(11);
                zM4 = q55Var.m0(12);
                zM1 = q55Var.m0(9);
            } else {
                zM0 = false;
                zM1 = false;
                zM2 = false;
                zM3 = false;
                zM4 = false;
            }
            Resources resources = this.y;
            View view = this.U;
            if (zM3) {
                q55 q55Var2 = this.N0;
                int iR0 = (int) ((q55Var2 != null ? q55Var2.R0() : 5000L) / 1000);
                TextView textView = this.W;
                if (textView != null) {
                    textView.setText(String.valueOf(iR0));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, iR0, Integer.valueOf(iR0)));
                }
            }
            View view2 = this.T;
            if (zM4) {
                q55 q55Var3 = this.N0;
                int iU = (int) ((q55Var3 != null ? q55Var3.U() : 15000L) / 1000);
                TextView textView2 = this.V;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(iU));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, iU, Integer.valueOf(iU)));
                }
            }
            n(this.Q, zM2);
            n(view, zM3);
            n(view2, zM4);
            n(this.R, zM1);
            ob1 ob1Var = this.l0;
            if (ob1Var != null) {
                ob1Var.setEnabled(zM0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051 */
    public final void q() {
        ImageView imageView;
        boolean z;
        if (l() && this.Q0 && (imageView = this.S) != null) {
            boolean zY = sq7.Y(this.N0, this.S0);
            Drawable drawable = zY ? this.r0 : this.s0;
            int i = zY ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(this.y.getString(i));
            q55 q55Var = this.N0;
            if (q55Var != null) {
                z = true;
                if (!q55Var.m0(1) || (q55Var.m0(17) && q55Var.y0().p())) {
                    z = false;
                }
            } else {
                z = false;
            }
            n(imageView, z);
        }
    }

    public final void r() {
        w55 w55Var;
        q55 q55Var = this.N0;
        if (q55Var == null) {
            return;
        }
        float f = q55Var.e().a;
        float f2 = Float.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        while (true) {
            w55Var = this.K;
            float[] fArr = w55Var.e;
            if (i >= fArr.length) {
                break;
            }
            float fAbs = Math.abs(f - fArr[i]);
            if (fAbs < f2) {
                i2 = i;
                f2 = fAbs;
            }
            i++;
        }
        w55Var.f = i2;
        String str = w55Var.d[i2];
        z55 z55Var = this.J;
        z55Var.e[0] = str;
        n(this.g0, z55Var.e(1) || z55Var.e(0));
    }

    public final void s() {
        long jV;
        long jH0;
        if (l() && this.Q0) {
            q55 q55Var = this.N0;
            if (q55Var == null || !q55Var.m0(16)) {
                jV = 0;
                jH0 = 0;
            } else {
                jV = q55Var.V() + this.d1;
                jH0 = q55Var.H0() + this.d1;
            }
            TextView textView = this.k0;
            if (textView != null && !this.U0) {
                textView.setText(sq7.D(this.m0, this.n0, jV));
            }
            ob1 ob1Var = this.l0;
            if (ob1Var != null) {
                ob1Var.setPosition(jV);
                if (k(q55Var)) {
                    jH0 = jV;
                }
                ob1Var.setBufferedPosition(jH0);
            }
            h35 h35Var = this.q0;
            removeCallbacks(h35Var);
            int iB0 = q55Var == null ? 1 : q55Var.b0();
            if (q55Var != null && q55Var.f0()) {
                long jMin = Math.min(ob1Var != null ? ob1Var.getPreferredUpdateDelay() : 1000L, 1000 - (jV % 1000));
                float f = q55Var.e().a;
                postDelayed(h35Var, sq7.k(f > 0.0f ? (long) (jMin / f) : 1000L, this.X0, 1000L));
            } else {
                if (iB0 == 4 || iB0 == 1) {
                    return;
                }
                postDelayed(h35Var, 1000L);
            }
        }
    }

    public void setAnimationEnabled(boolean z) {
        this.x.D = z;
    }

    public void setMediaRouteButtonViewProvider(fy7 fy7Var) {
        View viewFindViewById = findViewById(R.id.exo_media_route_button_placeholder);
        if (viewFindViewById == null) {
            a66.m("The media route button placeholder is missing.");
            return;
        }
        if (fy7Var == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            a66.m("The media route button placeholder has no parent view.");
            return;
        }
        et3 et3VarA = fy7Var.a();
        zu4 zu4Var = new zu4(4, this, viewFindViewById, viewGroup, false);
        Handler handler = this.z;
        Objects.requireNonNull(handler);
        et3VarA.h(new jl2(et3VarA, 0, zu4Var), new fs(handler, 1));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(u55 u55Var) {
        this.O0 = u55Var;
        boolean z = u55Var != null;
        ImageView imageView = this.e0;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = u55Var != null;
        ImageView imageView2 = this.f0;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(q55 q55Var) {
        t78.s(Looper.myLooper() == Looper.getMainLooper());
        t78.g(q55Var == null || q55Var.B0() == Looper.getMainLooper());
        q55 q55Var2 = this.N0;
        if (q55Var2 == q55Var) {
            return;
        }
        t55 t55Var = this.A;
        if (q55Var2 != null) {
            q55Var2.p0(t55Var);
        }
        this.N0 = q55Var;
        if (q55Var != null) {
            q55Var.s(t55Var);
        }
        m();
    }

    public void setRepeatToggleModes(int i) {
        this.Y0 = i;
        q55 q55Var = this.N0;
        if (q55Var != null && q55Var.m0(15)) {
            int iX0 = this.N0.x0();
            if (i == 0 && iX0 != 0) {
                this.N0.n0(0);
            } else if (i == 1 && iX0 == 2) {
                this.N0.n0(1);
            } else if (i == 2 && iX0 == 1) {
                this.N0.n0(2);
            }
        }
        this.x.h(this.a0, i != 0);
        t();
    }

    public void setShowFastForwardButton(boolean z) {
        this.x.h(this.T, z);
        p();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.R0 = z;
        w();
    }

    public void setShowNextButton(boolean z) {
        this.x.h(this.R, z);
        p();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.S0 = z;
        q();
    }

    public void setShowPreviousButton(boolean z) {
        this.x.h(this.Q, z);
        p();
    }

    public void setShowRewindButton(boolean z) {
        this.x.h(this.U, z);
        p();
    }

    public void setShowShuffleButton(boolean z) {
        this.x.h(this.b0, z);
        v();
    }

    public void setShowSubtitleButton(boolean z) {
        this.x.h(this.d0, z);
    }

    public void setShowTimeoutMs(int i) {
        this.V0 = i;
        if (j()) {
            this.x.g();
        }
    }

    public void setShowVrButton(boolean z) {
        this.x.h(this.c0, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.X0 = sq7.j(i, 16, 1000);
    }

    public void setTimeBarScrubbingEnabled(boolean z) {
        this.W0 = z;
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.c0;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            n(imageView, onClickListener != null);
        }
    }

    public final void t() {
        ImageView imageView;
        if (l() && this.Q0 && (imageView = this.a0) != null) {
            if (this.Y0 == 0) {
                n(imageView, false);
                return;
            }
            q55 q55Var = this.N0;
            String str = this.w0;
            Drawable drawable = this.t0;
            if (q55Var == null || !q55Var.m0(15)) {
                n(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            n(imageView, true);
            int iX0 = q55Var.x0();
            if (iX0 == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (iX0 == 1) {
                imageView.setImageDrawable(this.u0);
                imageView.setContentDescription(this.x0);
            } else {
                if (iX0 != 2) {
                    return;
                }
                imageView.setImageDrawable(this.v0);
                imageView.setContentDescription(this.y0);
            }
        }
    }

    public final void u() {
        RecyclerView recyclerView = this.I;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i = this.P;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), width - (i * 2));
        PopupWindow popupWindow = this.O;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - (i * 2), recyclerView.getMeasuredHeight()));
    }

    public final void v() {
        ImageView imageView;
        if (l() && this.Q0 && (imageView = this.b0) != null) {
            q55 q55Var = this.N0;
            if (!this.x.b(imageView)) {
                n(imageView, false);
                return;
            }
            String str = this.E0;
            Drawable drawable = this.A0;
            if (q55Var == null || !q55Var.m0(14)) {
                n(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            n(imageView, true);
            if (q55Var.F0()) {
                drawable = this.z0;
            }
            imageView.setImageDrawable(drawable);
            if (q55Var.F0()) {
                str = this.D0;
            }
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x013e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r2v11, types: [kb7] */
    /* JADX WARN: Type inference failed for: r2v13, types: [kb7] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r4v12, types: [f8] */
    /* JADX WARN: Type inference failed for: r7v3, types: [hb7] */
    public final void w() {
        boolean z;
        long jO;
        int i;
        ?? r22;
        boolean z2;
        boolean[] zArr;
        boolean z3;
        q55 q55Var = this.N0;
        if (q55Var == null) {
            return;
        }
        boolean z4 = this.R0;
        jb7 jb7Var = this.p0;
        boolean z5 = false;
        boolean z6 = true;
        this.T0 = z4 && c(q55Var, jb7Var);
        long j = 0;
        this.d1 = 0L;
        kb7 kb7VarY0 = q55Var.m0(17) ? q55Var.y0() : kb7.a;
        long j2 = -9223372036854775807L;
        if (kb7VarY0.p()) {
            z = true;
            if (q55Var.m0(16)) {
                long jT = q55Var.t();
                if (jT != -9223372036854775807L) {
                    jO = sq7.O(jT);
                } else {
                    jO = 0;
                }
            } else {
                jO = 0;
            }
            i = 0;
        } else {
            int iL0 = q55Var.l0();
            boolean z7 = this.T0;
            int i2 = z7 ? 0 : iL0;
            int iO = z7 ? kb7VarY0.o() - 1 : iL0;
            i = 0;
            long j3 = 0;
            ?? r2 = kb7VarY0;
            while (i2 <= iO) {
                long j4 = j;
                if (i2 == iL0) {
                    this.d1 = sq7.c0(j3);
                }
                r2.n(i2, jb7Var);
                if (jb7Var.l == j2) {
                    t78.s(this.T0 ^ z6);
                    break;
                }
                int i3 = jb7Var.m;
                ?? r3 = r2;
                while (i3 <= jb7Var.n) {
                    ?? r7 = this.o0;
                    r3.f(i3, r7, z5);
                    long j5 = j2;
                    f8 f8Var = ((hb7) r7).g;
                    f8Var.getClass();
                    int i4 = f8Var.a;
                    ?? r4 = r3;
                    for (?? r10 = z5; r10 < i4; r10++) {
                        r7.d(r10);
                        long j6 = ((hb7) r7).e;
                        if (j6 >= j4) {
                            long[] jArr = this.Z0;
                            if (i == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.Z0 = Arrays.copyOf(jArr, length);
                                this.a1 = Arrays.copyOf(this.a1, length);
                            }
                            this.Z0[i] = sq7.c0(j6 + j3);
                            boolean[] zArr2 = this.a1;
                            d8 d8VarA = ((hb7) r7).g.a(r10);
                            int i5 = d8VarA.a;
                            if (i5 != -1) {
                                int i6 = 0;
                                ?? r5 = r4;
                                while (true) {
                                    if (i6 >= i5) {
                                        zArr = zArr2;
                                        r22 = r5;
                                        z2 = true;
                                        z3 = false;
                                        break;
                                    }
                                    zArr = zArr2;
                                    int i7 = d8VarA.e[i6];
                                    ?? r23 = r5;
                                    z2 = true;
                                    if (i7 == 0 || i7 == 1) {
                                        z3 = true;
                                        r22 = r23;
                                        break;
                                    } else {
                                        i6++;
                                        zArr2 = zArr;
                                        r5 = r23;
                                    }
                                }
                            } else {
                                zArr = zArr2;
                                r22 = r4;
                                z2 = true;
                                z3 = true;
                            }
                            zArr[i] = !z3;
                            i++;
                        } else {
                            r22 = r4;
                            z2 = true;
                        }
                        z6 = z2;
                        iL0 = iL0;
                        r4 = r22;
                        j4 = 0;
                    }
                    i3++;
                    j2 = j5;
                    r3 = r4;
                    z5 = false;
                    j4 = 0;
                }
                j3 += jb7Var.l;
                i2++;
                z6 = z6;
                r2 = r3;
                z5 = false;
                j = 0;
            }
            z = z6;
            jO = j3;
        }
        long jC0 = sq7.c0(jO);
        TextView textView = this.j0;
        if (textView != null) {
            textView.setText(sq7.D(this.m0, this.n0, jC0));
        }
        ob1 ob1Var = this.l0;
        if (ob1Var != null) {
            ob1Var.setDuration(jC0);
            long[] jArr2 = this.b1;
            int length2 = jArr2.length;
            int i8 = i + length2;
            long[] jArr3 = this.Z0;
            if (i8 > jArr3.length) {
                this.Z0 = Arrays.copyOf(jArr3, i8);
                this.a1 = Arrays.copyOf(this.a1, i8);
            }
            System.arraycopy(jArr2, 0, this.Z0, i, length2);
            System.arraycopy(this.c1, 0, this.a1, i, length2);
            long[] jArr4 = this.Z0;
            boolean[] zArr3 = this.a1;
            if (i8 != 0 && (jArr4 == null || zArr3 == null)) {
                z = false;
            }
            t78.g(z);
            ob1Var.m0 = i8;
            ob1Var.n0 = jArr4;
            ob1Var.o0 = zArr3;
            ob1Var.e();
        }
        s();
    }

    public final void x() {
        s55 s55Var = this.L;
        s55Var.getClass();
        List list = Collections.EMPTY_LIST;
        s55Var.d = list;
        s55 s55Var2 = this.M;
        s55Var2.getClass();
        s55Var2.d = list;
        q55 q55Var = this.N0;
        ImageView imageView = this.d0;
        if (q55Var != null && q55Var.m0(30) && this.N0.m0(29)) {
            zd7 zd7VarD0 = this.N0.d0();
            g06 g06VarF = f(zd7VarD0, 1);
            s55Var2.d = g06VarF;
            e65 e65Var = s55Var2.g;
            q55 q55Var2 = e65Var.N0;
            z55 z55Var = e65Var.J;
            q55Var2.getClass();
            vd7 vd7VarG0 = q55Var2.G0();
            if (g06VarF.isEmpty()) {
                z55Var.e[1] = e65Var.getResources().getString(R.string.exo_track_selection_none);
            } else if (s55Var2.e(vd7VarG0)) {
                for (int i = 0; i < g06VarF.A; i++) {
                    b65 b65Var = (b65) g06VarF.get(i);
                    if (b65Var.a.e[b65Var.b]) {
                        z55Var.e[1] = b65Var.c;
                        break;
                    }
                }
            } else {
                z55Var.e[1] = e65Var.getResources().getString(R.string.exo_track_selection_auto);
            }
            if (this.x.b(imageView)) {
                s55Var.f(f(zd7VarD0, 3));
            } else {
                s55Var.f(g06.B);
            }
        }
        n(imageView, s55Var.a() > 0);
        z55 z55Var2 = this.J;
        n(this.g0, z55Var2.e(1) || z55Var2.e(0));
    }

    public void setProgressUpdateListener(x55 x55Var) {
    }
}
