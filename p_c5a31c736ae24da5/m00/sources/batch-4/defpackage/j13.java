package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.imagepicker.ImagePickerOptions;
import java.io.File;
import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j13 extends i47 implements dk2 {
    public ImagePickerOptions A;
    public File B;
    public int C;
    public int x;
    public /* synthetic */ Object[] y;
    public final /* synthetic */ n13 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j13(rt0 rt0Var, n13 n13Var) {
        super(3, rt0Var);
        this.z = n13Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        j13 j13Var = new j13((rt0) obj3, this.z);
        j13Var.y = (Object[]) obj2;
        return j13Var.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        ImagePickerOptions imagePickerOptions;
        int i;
        File fileE;
        Throwable th;
        File file;
        Uri uriFromFile;
        Object[] objArr = this.y;
        int i2 = this.x;
        n13 n13Var = this.z;
        ov0 ov0Var = ov0.x;
        try {
            if (i2 == 0) {
                tn2.C(obj);
                imagePickerOptions = (ImagePickerOptions) objArr[0];
                Intent intent = new Intent(imagePickerOptions.getNativeMediaTypes().toCameraIntentAction());
                if (intent.resolveActivity(n13Var.getAppContext().i().getApplication().getPackageManager()) == null) {
                    throw new me4(dr0.j("Failed to resolve activity to handle the intent of type '", intent.getType(), "'"), null);
                }
                this.y = null;
                this.A = imagePickerOptions;
                this.C = 0;
                this.x = 1;
                xc0 xc0Var = new xc0(1, ej2.u(this));
                xc0Var.u();
                p25 p25VarG = n13Var.getAppContext().g();
                if (p25VarG == null) {
                    xc0Var.resumeWith(new z46(new wv1(iz5.a.b(p25.class))));
                } else {
                    k13 k13Var = new k13(xc0Var);
                    String[] strArr = (String[]) zk.c0(new String[]{Build.VERSION.SDK_INT < 29 ? "android.permission.WRITE_EXTERNAL_STORAGE" : null, "android.permission.CAMERA"}).toArray(new String[0]);
                    ((y25) p25VarG).h(k13Var, (String[]) Arrays.copyOf(strArr, strArr.length));
                }
                Object objS = xc0Var.s();
                if (objS != ov0Var) {
                    objS = Unit.INSTANCE;
                }
                if (objS != ov0Var) {
                    i = 0;
                }
                return ov0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file = this.B;
                try {
                    tn2.C(obj);
                    file.delete();
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    file.delete();
                    throw th;
                }
            }
            i = this.C;
            imagePickerOptions = this.A;
            tn2.C(obj);
            ReactApplicationContext reactApplicationContextF = n13Var.getAppContext().b.f();
            if (reactApplicationContextF == null) {
                throw new IllegalArgumentException("React Application Context is null");
            }
            try {
                uriFromFile = vl8.m(fileE, reactApplicationContextF);
            } catch (Exception unused) {
                uriFromFile = Uri.fromFile(fileE);
                uriFromFile.getClass();
            }
            String string = uriFromFile.toString();
            string.getClass();
            w31 w31Var = new w31(n13Var, imagePickerOptions.toCameraContractOptions(string), null, 1);
            this.y = null;
            this.A = null;
            this.B = fileE;
            this.C = i;
            this.x = 2;
            Object objC = n13.c(n13Var, w31Var, imagePickerOptions, this);
            if (objC != ov0Var) {
                obj = objC;
                file = fileE;
                file.delete();
                return obj;
            }
            return ov0Var;
        } catch (Throwable th3) {
            th = th3;
            file = fileE;
            file.delete();
            throw th;
        }
        fileE = vl8.e(n13Var.getAppContext().c(), imagePickerOptions.getNativeMediaTypes().toFileExtension());
    }
}
