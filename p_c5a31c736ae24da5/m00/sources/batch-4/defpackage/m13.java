package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import expo.modules.imagepicker.ImagePickerOptions;
import expo.modules.sqlite.SQLiteModule;
import java.io.File;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m13 extends i47 implements Function1 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Serializable B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Serializable D;
    public final /* synthetic */ int x;
    public int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m13(Object obj, Object obj2, Serializable serializable, Object obj3, Serializable serializable2, rt0 rt0Var, int i) {
        super(1, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
        this.B = serializable;
        this.C = obj3;
        this.D = serializable2;
    }

    public final rt0 create(rt0 rt0Var) {
        int i = this.x;
        Serializable serializable = this.D;
        Object obj = this.C;
        Serializable serializable2 = this.B;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case 0:
                return new m13((n13) obj3, (Uri) obj2, (ImagePickerOptions) serializable2, (File) obj, (Bitmap.CompressFormat) serializable, rt0Var, 0);
            default:
                return new m13((SQLiteModule) obj3, (xj4) obj2, (yx5) serializable2, (xj4) obj, (yx5) serializable, rt0Var, 1);
        }
    }

    public final Object invoke(Object obj) {
        rt0 rt0Var = (rt0) obj;
        switch (this.x) {
            case 0:
                break;
        }
        return ((m13) create(rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.x;
        Serializable serializable = this.D;
        Object obj2 = this.C;
        Serializable serializable2 = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                int i2 = this.y;
                if (i2 != 0) {
                    if (i2 == 1) {
                        tn2.C(obj);
                        return obj;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj);
                xh xhVar = ((n13) obj4).d;
                if (xhVar == null) {
                    t73.J("cropImageLauncher");
                    throw null;
                }
                String string = ((Uri) obj3).toString();
                string.getClass();
                lx0 lx0Var = new lx0(string, (ImagePickerOptions) serializable2, (File) obj2, (Bitmap.CompressFormat) serializable);
                this.y = 1;
                Object objA = xhVar.a(lx0Var, this);
                return objA == ov0Var ? ov0Var : objA;
            default:
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    xj4 xj4Var = (xj4) obj3;
                    xj4Var.getClass();
                    String str = (String) ((yx5) serializable2).x;
                    xj4 xj4Var2 = (xj4) obj2;
                    xj4Var2.getClass();
                    String str2 = (String) ((yx5) serializable).x;
                    this.y = 1;
                    if (SQLiteModule.access$backupDatabaseAsync((SQLiteModule) obj4, xj4Var, str, xj4Var2, str2, this) == ov0Var) {
                        return ov0Var;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
