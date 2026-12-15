package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vb0 extends yb0 implements o40 {
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb0(Field field, Object obj) {
        super(field, false);
        field.getClass();
        this.e = obj;
    }

    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return ((Field) ((ic0) this).a).get(this.e);
    }
}
