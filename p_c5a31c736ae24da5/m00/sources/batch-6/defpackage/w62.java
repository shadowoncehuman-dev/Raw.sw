package defpackage;

import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.types.Either;
import java.net.MalformedURLException;
import java.net.URI;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w62 extends i47 implements dk2 {
    public final /* synthetic */ d72 A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w62(rt0 rt0Var, d72 d72Var, int i) {
        super(3, rt0Var);
        this.x = i;
        this.A = d72Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        d72 d72Var = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                w62 w62Var = new w62(rt0Var, d72Var, 0);
                w62Var.z = objArr;
                return w62Var.invokeSuspend(Unit.INSTANCE);
            default:
                w62 w62Var2 = new w62(rt0Var, d72Var, 1);
                w62Var2.z = objArr;
                return w62Var2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws MalformedURLException {
        int i = this.x;
        ov0 ov0Var = ov0.x;
        switch (i) {
            case 0:
                Object[] objArr = this.z;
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
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                String str = (String) objArr[3];
                URI uri = (URI) obj2;
                d72 d72Var = this.A;
                xe1 xe1Var = d72Var.a;
                s62 s62Var = new s62(d72Var);
                this.z = null;
                this.y = 1;
                Object objA = w52.a(uri, (FileSystemPath) obj3, (DownloadOptions) obj4, str, xe1Var, s62Var, this);
                return objA == ov0Var ? ov0Var : objA;
            default:
                Object[] objArr2 = this.z;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    Object obj5 = objArr2[0];
                    Object obj6 = objArr2[1];
                    WriteOptions writeOptions = (WriteOptions) objArr2[2];
                    FileSystemFile fileSystemFile = (FileSystemFile) obj5;
                    ra1 ra1Var = xj1.a;
                    m91 m91Var = m91.x;
                    ar arVar = new ar(this.A, fileSystemFile, (Either) obj6, writeOptions, null, 4);
                    this.z = null;
                    this.y = 1;
                    if (qj8.F(m91Var, arVar, this) == ov0Var) {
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
