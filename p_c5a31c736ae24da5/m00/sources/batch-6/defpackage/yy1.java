package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.records.CachePolicy;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.EitherOfThree;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yy1 implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ kz1 y;

    public /* synthetic */ yy1(kz1 kz1Var, int i) {
        this.x = i;
        this.y = kz1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        wo3 wo3Var;
        int i = this.x;
        kz1 kz1Var = this.y;
        switch (i) {
            case 0:
                ExpoImageViewWrapper expoImageViewWrapper = (ExpoImageViewWrapper) obj;
                EitherOfThree eitherOfThree = (EitherOfThree) obj2;
                expoImageViewWrapper.getClass();
                if (eitherOfThree == null) {
                    expoImageViewWrapper.setSources$expo_image_release(dr1.x);
                } else {
                    jz5 jz5Var = iz5.a;
                    jz5Var.b(List.class);
                    if (eitherOfThree.b(0)) {
                        jz5Var.b(List.class);
                        expoImageViewWrapper.setSources$expo_image_release((List) eitherOfThree.a(0));
                    } else {
                        jz5Var.b(SharedRef.class);
                        if (eitherOfThree.b(1)) {
                            jz5Var.b(SharedRef.class);
                            expoImageViewWrapper.setSources$expo_image_release(hl0.S(new c61((Drawable) ((SharedRef) eitherOfThree.a(1)).z)));
                        } else {
                            jz5Var.b(SharedRef.class);
                            Bitmap bitmap = (Bitmap) ((SharedRef) eitherOfThree.a(2)).z;
                            ReactApplicationContext reactApplicationContextF = kz1Var.getAppContext().b.f();
                            if (reactApplicationContextF == null) {
                                of7.o();
                                return null;
                            }
                            expoImageViewWrapper.setSources$expo_image_release(hl0.S(new c61(new BitmapDrawable(reactApplicationContextF.getResources(), bitmap))));
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                String str = (String) obj3;
                ReactApplicationContext reactApplicationContextF2 = kz1Var.getAppContext().b.f();
                if (reactApplicationContextF2 != null) {
                    try {
                        ((File) ((n26) a.c(reactApplicationContextF2).h().z(new go2(str)).h()).A(Integer.MIN_VALUE, Integer.MIN_VALUE).get()).getAbsolutePath();
                        break;
                    } catch (Exception unused) {
                    }
                }
                return Unit.INSTANCE;
            default:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var = (cd5) obj2;
                objArr.getClass();
                cd5Var.getClass();
                Object obj4 = objArr[0];
                Object obj5 = objArr[1];
                Map map = (Map) objArr[2];
                CachePolicy cachePolicy = (CachePolicy) obj5;
                List<String> list = (List) obj4;
                ReactApplicationContext reactApplicationContextF3 = kz1Var.getAppContext().b.f();
                if (reactApplicationContextF3 != null) {
                    wx5 wx5Var = new wx5();
                    vx5 vx5Var = new vx5();
                    if (map != null) {
                        uo3 uo3Var = new uo3();
                        for (Map.Entry entry : map.entrySet()) {
                            uo3Var.a((String) entry.getKey(), (String) entry.getValue());
                        }
                        uo3Var.a = true;
                        wo3Var = new wo3(uo3Var.b);
                    } else {
                        wo3Var = hr2.a;
                    }
                    for (String str2 : list) {
                        z26 z26VarC = a.c(reactApplicationContextF3);
                        n26 n26VarZ = z26VarC.d(Drawable.class).z(new go2(str2, wo3Var));
                        n26VarZ.getClass();
                        qy qyVarE = ((n26) n26VarZ.m(f10.y, 100)).e(kp4.g);
                        qyVarE.getClass();
                        n26 n26Var = (n26) qyVarE;
                        if (cachePolicy == CachePolicy.MEMORY) {
                            qy qyVarD = n26Var.d(qi1.b);
                            qyVarD.getClass();
                            n26Var = (n26) qyVarD;
                        }
                        n26Var.y(new bz1(vx5Var, cd5Var, wx5Var, list)).A(Integer.MIN_VALUE, Integer.MIN_VALUE);
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
