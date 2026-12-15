package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ob6 extends yk2 implements dk2 {
    public static final ob6 x = new ob6(3, pb6.class, "handleOnInsetsChange", "handleOnInsetsChange(Lcom/th3rdwave/safeareacontext/SafeAreaProvider;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V", 1);

    public final Object g(Object obj, Object obj2, Object obj3) {
        mb6 mb6Var = (mb6) obj;
        dp1 dp1Var = (dp1) obj2;
        mw5 mw5Var = (mw5) obj3;
        mb6Var.getClass();
        dp1Var.getClass();
        mw5Var.getClass();
        Context context = mb6Var.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        t73.n(reactContext).e(new p53(t73.r(reactContext), mb6Var.getId(), dp1Var, mw5Var));
        return Unit.INSTANCE;
    }
}
