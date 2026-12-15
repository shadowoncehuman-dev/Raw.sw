package defpackage;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import expo.modules.imagepicker.ExpoCropImageActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ny1 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ExpoCropImageActivity y;

    public /* synthetic */ ny1(ExpoCropImageActivity expoCropImageActivity, int i) {
        this.x = i;
        this.y = expoCropImageActivity;
    }

    public final Object invoke(Object obj) {
        Drawable drawableMutate;
        Drawable drawableMutate2;
        Drawable drawableMutate3;
        int i = this.x;
        ExpoCropImageActivity expoCropImageActivity = this.y;
        switch (i) {
            case 0:
                MenuItem menuItem = (MenuItem) obj;
                int i2 = ExpoCropImageActivity.b0;
                menuItem.getClass();
                mx0 mx0Var = expoCropImageActivity.Y;
                ColorFilter porterDuffColorFilter = null;
                if (mx0Var == null) {
                    t73.J("cropImageOptions");
                    throw null;
                }
                int i3 = mx0Var.k0;
                Drawable icon = menuItem.getIcon();
                if (icon != null && (drawableMutate = icon.mutate()) != null) {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            Object objI = yi.i(10);
                            if (objI != null) {
                                porterDuffColorFilter = yi.a(i3, objI);
                            }
                        } else {
                            PorterDuff.Mode modeD = yh7.D(10);
                            if (modeD != null) {
                                porterDuffColorFilter = new PorterDuffColorFilter(i3, modeD);
                            }
                        }
                        drawableMutate.setColorFilter(porterDuffColorFilter);
                        menuItem.setIcon(drawableMutate);
                    } catch (Exception e) {
                        Log.w("ExpoCropImage", "Failed to update menu item icon color", e);
                    }
                    break;
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                MenuItem menuItem2 = (MenuItem) obj;
                int i4 = ExpoCropImageActivity.b0;
                menuItem2.getClass();
                int i5 = expoCropImageActivity.W;
                Drawable icon2 = menuItem2.getIcon();
                if (icon2 != null && (drawableMutate2 = icon2.mutate()) != null) {
                    drawableMutate2.setTint(i5);
                }
                return Unit.INSTANCE;
            case 2:
                int i6 = ExpoCropImageActivity.b0;
                ((mw4) obj).getClass();
                expoCropImageActivity.setResult(0);
                expoCropImageActivity.finish();
                return Unit.INSTANCE;
            default:
                MenuItem menuItem3 = (MenuItem) obj;
                int i7 = ExpoCropImageActivity.b0;
                menuItem3.getClass();
                int i8 = expoCropImageActivity.W;
                Drawable icon3 = menuItem3.getIcon();
                if (icon3 != null && (drawableMutate3 = icon3.mutate()) != null) {
                    drawableMutate3.setTint(i8);
                }
                return Unit.INSTANCE;
        }
    }
}
