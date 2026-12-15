package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gb0 implements Serializable, Lazy {
    public static final gb0 y = new gb0(0);
    public final /* synthetic */ int x;

    public /* synthetic */ gb0(int i) {
        this.x = i;
    }

    @Override // kotlin.Lazy
    public boolean b() {
        return true;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        return null;
    }

    public String toString() {
        switch (this.x) {
            case 1:
                return "null";
            default:
                return super.toString();
        }
    }
}
