package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wv0 extends k26 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ wv0(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public final long contentLength() {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return ((File) ((wv0) obj).c).length();
            case 1:
                return ((File) obj2).length();
            case 2:
                return ((x80) obj2).c();
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                try {
                    return ((InputStream) obj2).available();
                } catch (IOException unused) {
                    return 0L;
                }
            default:
                return ((k26) obj).contentLength();
        }
    }

    public final t94 contentType() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return (t94) ((wv0) obj).b;
            case 1:
                return (t94) obj;
            case 2:
                return (t94) obj;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return (t94) obj;
            default:
                return (t94) this.c;
        }
    }

    public boolean isOneShot() {
        switch (this.a) {
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return true;
            default:
                return super.isOneShot();
        }
    }

    public final void writeTo(p60 p60Var) throws IOException {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                lv5 lv5Var = new lv5(new yv0(p60Var, this, (i62) obj2));
                ((wv0) obj).writeTo(lv5Var);
                lv5Var.flush();
                return;
            case 1:
                File file = (File) obj2;
                file.getClass();
                vm vmVar = new vm(new FileInputStream(file), nb7.d);
                try {
                    p60Var.D(vmVar);
                    vmVar.close();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(vmVar, th);
                        throw th2;
                    }
                }
            case 2:
                p60Var.s0((x80) obj2);
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                vm vmVarE = null;
                try {
                    vmVarE = q40.E((InputStream) obj2);
                    p60Var.D(vmVarE);
                    try {
                        vmVarE.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th3) {
                    if (vmVarE != null) {
                        try {
                            vmVarE.close();
                            break;
                        } catch (RuntimeException e2) {
                            throw e2;
                        } catch (Exception unused2) {
                        }
                    }
                    throw th3;
                }
            default:
                ((k26) obj).writeTo(p60Var);
                return;
        }
    }
}
