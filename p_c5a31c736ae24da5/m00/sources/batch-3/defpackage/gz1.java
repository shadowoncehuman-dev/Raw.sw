package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.image.Image;
import expo.modules.kotlin.types.Either;
import java.io.File;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gz1 extends i47 implements dk2 {
    public String A;
    public ReactApplicationContext B;
    public File C;
    public int D;
    public boolean E;
    public int x;
    public /* synthetic */ Object[] y;
    public final /* synthetic */ kz1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz1(rt0 rt0Var, kz1 kz1Var) {
        super(3, rt0Var);
        this.z = kz1Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        gz1 gz1Var = new gz1((rt0) obj3, this.z);
        gz1Var.y = (Object[]) obj2;
        return gz1Var.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v0, types: [gz1, rt0] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r13v3 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        int i;
        String str;
        ReactApplicationContext reactApplicationContext;
        File file;
        ?? r0 = this.y;
        int i2 = this.x;
        ov0 ov0Var = ov0.x;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        boolean z = this.E;
                        i = this.D;
                        reactApplicationContext = this.B;
                        str = this.A;
                        tn2.C(obj);
                        r0 = z;
                    } else {
                        if (i2 != 2) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z2 = this.E;
                        File file2 = this.C;
                        tn2.C(obj);
                        r0 = z2;
                        this = file2;
                    }
                    File file3 = (File) obj;
                    if (r0 != 0) {
                        this.delete();
                    }
                    return file3;
                }
                tn2.C(obj);
                i = 0;
                ?? r13 = r0[0];
                str = (String) r0[1];
                Either either = (Either) r13;
                ReactApplicationContext reactApplicationContextF = this.z.getAppContext().b.f();
                if (reactApplicationContextF == null) {
                    of7.o();
                    return null;
                }
                iz5.a.b(Image.class);
                either.getClass();
                boolean zB = either.b(1);
                ra1 ra1Var = xj1.a;
                m91 m91Var = m91.x;
                cz1 cz1Var = new cz1(zB, either, reactApplicationContextF, null);
                this.y = null;
                this.A = str;
                this.B = reactApplicationContextF;
                this.D = 0;
                this.E = zB;
                this.x = 1;
                obj = qj8.F(m91Var, cz1Var, this);
                if (obj != ov0Var) {
                    reactApplicationContext = reactApplicationContextF;
                    r0 = zB;
                }
                return ov0Var;
                ho2 ho2Var = new ho2(file.toURI().toString(), hr2.a, str, file.getAbsolutePath());
                ra1 ra1Var2 = xj1.a;
                m91 m91Var2 = m91.x;
                li liVar = new li(reactApplicationContext, ho2Var, null, 8);
                this.y = null;
                this.A = null;
                this.B = null;
                this.C = file;
                this.D = i;
                this.E = r0;
                this.x = 2;
                Object objF = qj8.F(m91Var2, liVar, this);
                if (objF != ov0Var) {
                    obj = objF;
                    this = file;
                    r0 = r0;
                    File file4 = (File) obj;
                    if (r0 != 0) {
                        this.delete();
                    }
                    return file4;
                }
                return ov0Var;
            } catch (Throwable th2) {
                th = th2;
                this = file;
                if (r0 != 0) {
                    this.delete();
                }
                throw th;
            }
            file = (File) obj;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
