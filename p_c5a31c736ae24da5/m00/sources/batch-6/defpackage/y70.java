package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y70 implements df4 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ y70(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    public final cf4 b(Object obj, int i, int i2, hy4 hy4Var) {
        int i3 = this.a;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new cf4(new vu4(bArr), new r94(bArr, 1, (x70) obj2));
            case 1:
                return new cf4(new vu4(obj), new r94(obj.toString(), (s9) obj2));
            default:
                File file = (File) obj;
                return new cf4(new vu4(file), new m42(file, (n42) obj2, 0));
        }
    }
}
