package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.WritableNativeMap;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.rnscreens.ScreenStackFragment;
import expo.modules.imagepicker.ExpoCropImageActivity;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class oy1 implements lw4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ oy1(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final h48 c(View view, h48 h48Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                View view2 = (View) obj;
                int i2 = ExpoCropImageActivity.b0;
                view.getClass();
                n53 n53VarH = h48Var.a.h(129);
                n53VarH.getClass();
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    of7.p("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return null;
                }
                layoutParams.height = n53VarH.b;
                view2.setLayoutParams(layoutParams);
                return h48Var;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                fk fkVar = (fk) obj;
                view.getClass();
                e48 e48Var = h48Var.a;
                fkVar.b = e48Var.h(647).b;
                fkVar.c = e48Var.h(647).d;
                fkVar.i();
                return h48Var;
            case 2:
                view.getClass();
                return (h48) ((im0) obj).invoke(view, h48Var);
            case 3:
                ss5 ss5Var = (ss5) obj;
                view.getClass();
                n53 n53VarH2 = h48Var.a.h(647);
                n53VarH2.getClass();
                zz6 zz6Var = ss5Var.y;
                if (zz6Var != null) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("left", ak4.A(n53VarH2.a));
                    writableNativeMap.putDouble("top", ak4.A(n53VarH2.b));
                    writableNativeMap.putDouble("bottom", ak4.A(n53VarH2.d));
                    writableNativeMap.putDouble("right", ak4.A(n53VarH2.c));
                    zz6Var.updateState(writableNativeMap);
                } else {
                    z97 z97Var = ss5Var.x;
                    z97Var.runOnNativeModulesQueueThread(new rs5(ss5Var, n53VarH2, z97Var));
                }
                return h48.b;
            case 4:
                view.getClass();
                ((so6) obj).d(h48Var);
                return h48Var;
            case 5:
                view.getClass();
                ((ScreenStackFragment) obj).k0(h48Var);
                return h48Var;
            case 6:
                i57 i57Var = (i57) obj;
                ArrayList arrayList = i57Var.b;
                e48 e48Var2 = h48Var.a;
                n53 n53VarB = n53.b(e48Var2.h(519), e48Var2.h(64));
                n53 n53VarB2 = n53.b(e48Var2.i(519), e48Var2.i(64));
                if (!n53VarB.equals(i57Var.c) || !n53VarB2.equals(i57Var.d)) {
                    i57Var.c = n53VarB;
                    i57Var.d = n53VarB2;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = ((ae5) arrayList.get(size)).a;
                        int size2 = arrayList2.size() - 1;
                        if (size2 >= 0) {
                            throw d37.h(size2, arrayList2);
                        }
                    }
                }
                return h48Var;
            default:
                return WindowsInsetsManager.b((WindowsInsetsManager) obj, view, h48Var);
        }
    }
}
