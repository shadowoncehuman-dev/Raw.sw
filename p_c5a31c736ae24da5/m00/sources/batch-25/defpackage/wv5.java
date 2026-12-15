package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class wv5 extends o46 {
    public final Object A;
    public final q60 B;
    public final /* synthetic */ int y;
    public final long z;

    public /* synthetic */ wv5(Object obj, long j, q60 q60Var, int i) {
        this.y = i;
        this.A = obj;
        this.z = j;
        this.B = q60Var;
    }

    @Override // defpackage.o46
    public final q60 B() {
        int i = this.y;
        q60 q60Var = this.B;
        switch (i) {
            case 0:
                return (mv5) q60Var;
            default:
                return q60Var;
        }
    }

    @Override // defpackage.o46
    public final long q() {
        switch (this.y) {
            case 0:
                break;
        }
        return this.z;
    }

    @Override // defpackage.o46
    public final t94 w() {
        int i = this.y;
        Object obj = this.A;
        switch (i) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = t94.d;
                try {
                    return ej2.m(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (t94) obj;
        }
    }
}
