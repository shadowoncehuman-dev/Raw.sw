package defpackage;

import java.lang.reflect.Field;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zb0 extends cc0 implements o40 {
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb0(Field field, boolean z, Object obj) {
        super(field, z, false);
        field.getClass();
        this.g = obj;
    }

    public final Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        d(objArr);
        ((Field) ((ic0) this).a).set(this.g, zk.d0(objArr));
        return Unit.INSTANCE;
    }
}
