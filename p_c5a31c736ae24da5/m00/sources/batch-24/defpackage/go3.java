package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class go3 implements mk2, Serializable {
    private final int arity;

    public go3(int i) {
        this.arity = i;
    }

    @Override // defpackage.mk2
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strI = iz5.a.i(this);
        strI.getClass();
        return strI;
    }
}
