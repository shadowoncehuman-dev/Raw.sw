package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.testranker.android.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class je2 {
    public static final /* synthetic */ wj3[] j = {iz5.a.d(new ji4(je2.class, "eventEmitter", "getEventEmitter$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetDialogEventEmitter;", 0))};
    public ce2 a = new ce2(false, dr1.x, false, 0, -1.0f, null);
    public final de2 b;
    public final ie2 c;
    public final FrameLayout d;
    public final c71 e;
    public final be2 f;
    public final fk g;
    public final xf7 h;
    public final p30 i;

    public je2(Context context, fe2 fe2Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_Material3_DayNight_NoActionBar);
        de2 de2Var = new de2(contextThemeWrapper, fe2Var);
        this.b = de2Var;
        TypedValue typedValue = new TypedValue();
        ie2 ie2Var = new ie2(contextThemeWrapper, contextThemeWrapper.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
        ie2Var.G = true;
        ie2Var.H = true;
        ie2Var.M = new g40(0, ie2Var);
        ie2Var.d().h(1);
        TypedArray typedArrayObtainStyledAttributes = ie2Var.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        ie2Var.K = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = ie2Var.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        ie2Var.K = typedArrayObtainStyledAttributes2.getBoolean(0, false);
        typedArrayObtainStyledAttributes2.recycle();
        ie2Var.setContentView(de2Var);
        ie2Var.setCanceledOnTouchOutside(false);
        this.c = ie2Var;
        FrameLayout frameLayout = (FrameLayout) ie2Var.findViewById(R.id.design_bottom_sheet);
        this.d = frameLayout;
        c71 c71Var = frameLayout != null ? new c71(frameLayout, new i1(10, this)) : null;
        this.e = c71Var;
        wq6 wq6Var = new wq6();
        wq6Var.y = ie2Var;
        uh1 uh1Var = new uh1(context);
        uh1Var.setLayoutParams(new iu0(-1, -1));
        wq6Var.z = uh1Var;
        be2 be2Var = new be2(frameLayout);
        this.f = be2Var;
        fk fkVar = new fk(ie2Var, de2Var, frameLayout, c71Var);
        this.g = fkVar;
        xf7 xf7Var = new xf7(ie2Var, frameLayout, wq6Var, new jd(22, this));
        this.h = xf7Var;
        this.i = new p30(3, this);
        if (frameLayout != null) {
            BottomSheetBehavior.E(frameLayout).x(new g40(2, wq6Var));
        }
        t58 t58Var = (t58) xf7Var.j;
        ((ie2) t58Var.y).setOnCancelListener(new oe2(0, t58Var));
        ((uh1) ((wq6) t58Var.z).z).setOnClickListener(new pi0(4, t58Var));
        if (be2Var.h && frameLayout != null) {
            frameLayout.setClipToOutline(true);
        }
        oy1 oy1Var = new oy1(1, fkVar);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(de2Var, oy1Var);
        if (frameLayout != null) {
            if (!frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
                frameLayout.addOnLayoutChangeListener(new ke2());
            } else {
                nw7.r(frameLayout, null);
            }
        }
        if (c71Var != null) {
            ((BottomSheetBehavior) c71Var.e).x((g40) c71Var.f);
        }
    }
}
