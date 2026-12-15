package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g66 implements dv0, ev0 {
    public static final g66 y = new g66(0);
    public static final g66 z = new g66(1);
    public final /* synthetic */ int x;

    public /* synthetic */ g66(int i) {
        this.x = i;
    }

    @Override // defpackage.fv0
    public final Object fold(Object obj, Function2 function2) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return function2.invoke(obj, this);
    }

    @Override // defpackage.fv0
    public final dv0 get(ev0 ev0Var) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return u53.p(this, ev0Var);
    }

    @Override // defpackage.dv0
    public final ev0 getKey() {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return y;
            default:
                return this;
        }
    }

    @Override // defpackage.fv0
    public final fv0 minusKey(ev0 ev0Var) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return u53.z(this, ev0Var);
    }

    @Override // defpackage.fv0
    public final fv0 plus(fv0 fv0Var) {
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                break;
        }
        return u53.D(this, fv0Var);
    }
}
