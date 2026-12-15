package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jh4 extends qr7 {
    public final ArrayList a;
    public final Map b;

    public jh4(ArrayList arrayList) {
        this.a = arrayList;
        this.b = x14.a0(arrayList);
    }

    @Override // defpackage.qr7
    public final boolean a(vi4 vi4Var) {
        return this.b.containsKey(vi4Var);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.a + ')';
    }
}
