package defpackage;

import android.graphics.Insets;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import expo.modules.screenorientation.enums.OrientationAttr;
import expo.modules.screenorientation.enums.OrientationLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cf6 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ ef6 y;

    public /* synthetic */ cf6(ef6 ef6Var, int i) {
        this.x = i;
        this.y = ef6Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d */
    /* JADX WARN: Code duplicated, block: B:28:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe */
    /* JADX WARN: Code duplicated, block: B:49:0x0100 */
    public final Object invoke(Object obj) throws i83, um2, wm2 {
        int rotation;
        DisplayMetrics displayMetrics;
        ky4 ky4Var;
        ky4 ky4Var2;
        ky4 ky4Var3;
        ky4 ky4Var4;
        int i = this.x;
        ef6 ef6Var = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                OrientationLock orientationLock = (OrientationLock) objArr[0];
                try {
                    ef6Var.a().setRequestedOrientation(orientationLock.toPlatformInt$expo_screen_orientation_release());
                    return Unit.INSTANCE;
                } catch (a83 e) {
                    throw new i83(orientationLock.getValue(), e);
                }
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                ef6Var.a().setRequestedOrientation(((OrientationAttr) objArr2[0]).getValue());
                return Unit.INSTANCE;
            case 2:
                ((Object[]) obj).getClass();
                WindowManager windowManager = ef6Var.a().getWindowManager();
                ky4 ky4Var5 = ky4.y;
                if (windowManager != null) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30) {
                        Display display = ef6Var.a().getWindow().getContext().getDisplay();
                        if (display != null) {
                            rotation = display.getRotation();
                            if (i2 >= 30) {
                                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                                currentWindowMetrics.getClass();
                                Insets insetsC = p38.c(currentWindowMetrics.getWindowInsets(), WindowInsets.Type.systemBars());
                                insetsC.getClass();
                                displayMetrics = new DisplayMetrics();
                                displayMetrics.widthPixels = (currentWindowMetrics.getBounds().width() - l16.c(insetsC)) - e20.v(insetsC);
                                displayMetrics.heightPixels = (currentWindowMetrics.getBounds().height() - e20.r(insetsC)) - e20.x(insetsC);
                            } else {
                                displayMetrics = new DisplayMetrics();
                                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                            }
                            int i3 = displayMetrics.widthPixels;
                            int i4 = displayMetrics.heightPixels;
                            ky4Var = ky4.C;
                            ky4Var2 = ky4.A;
                            ky4Var3 = ky4.B;
                            ky4Var4 = ky4.z;
                            if (((rotation != 0 || rotation == 2) && i4 > i3) || ((rotation == 1 || rotation == 3) && i3 > i4)) {
                                if (rotation == 0) {
                                    ky4Var5 = ky4Var4;
                                } else if (rotation == 1) {
                                    ky4Var5 = ky4Var;
                                } else if (rotation == 2) {
                                    ky4Var5 = ky4Var2;
                                } else if (rotation == 3) {
                                    ky4Var5 = ky4Var3;
                                }
                            } else if (rotation == 0) {
                                ky4Var5 = ky4Var;
                            } else if (rotation == 1) {
                                ky4Var5 = ky4Var2;
                            } else if (rotation == 2) {
                                ky4Var5 = ky4Var3;
                            } else if (rotation == 3) {
                                ky4Var5 = ky4Var4;
                            }
                        }
                    } else {
                        rotation = windowManager.getDefaultDisplay().getRotation();
                        if (i2 >= 30) {
                            WindowMetrics currentWindowMetrics2 = windowManager.getCurrentWindowMetrics();
                            currentWindowMetrics2.getClass();
                            Insets insetsC2 = p38.c(currentWindowMetrics2.getWindowInsets(), WindowInsets.Type.systemBars());
                            insetsC2.getClass();
                            displayMetrics = new DisplayMetrics();
                            displayMetrics.widthPixels = (currentWindowMetrics2.getBounds().width() - l16.c(insetsC2)) - e20.v(insetsC2);
                            displayMetrics.heightPixels = (currentWindowMetrics2.getBounds().height() - e20.r(insetsC2)) - e20.x(insetsC2);
                        } else {
                            displayMetrics = new DisplayMetrics();
                            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                        }
                        int i5 = displayMetrics.widthPixels;
                        int i6 = displayMetrics.heightPixels;
                        ky4Var = ky4.C;
                        ky4Var2 = ky4.A;
                        ky4Var3 = ky4.B;
                        ky4Var4 = ky4.z;
                        if (rotation != 0) {
                            if (rotation == 0) {
                                ky4Var5 = ky4Var4;
                            } else if (rotation == 1) {
                                ky4Var5 = ky4Var;
                            } else if (rotation == 2) {
                                ky4Var5 = ky4Var2;
                            } else if (rotation == 3) {
                                ky4Var5 = ky4Var3;
                            }
                        } else if (rotation == 0) {
                            ky4Var5 = ky4Var4;
                        } else if (rotation == 1) {
                            ky4Var5 = ky4Var;
                        } else if (rotation == 2) {
                            ky4Var5 = ky4Var2;
                        } else if (rotation == 3) {
                            ky4Var5 = ky4Var3;
                        }
                    }
                }
                return Integer.valueOf(ky4Var5.x);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                ((Object[]) obj).getClass();
                try {
                    py4 py4Var = OrientationLock.Companion;
                    int requestedOrientation = ef6Var.a().getRequestedOrientation();
                    py4Var.getClass();
                    return py4.a(requestedOrientation);
                } catch (Exception e2) {
                    throw new um2("Could not get the current screen orientation lock", e2);
                }
            default:
                ((Object[]) obj).getClass();
                try {
                    return Integer.valueOf(ef6Var.a().getRequestedOrientation());
                } catch (Exception e3) {
                    throw new wm2("Could not get the current screen orientation platform lock", e3);
                }
        }
    }
}
