package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class an0 implements ab0, ou4 {
    public final Type x;

    public /* synthetic */ an0(Type type) {
        this.x = type;
    }

    @Override // defpackage.ab0
    public Type l() {
        return this.x;
    }

    @Override // defpackage.ab0
    public Object n(wv4 wv4Var) {
        bn0 bn0Var = new bn0(wv4Var);
        wv4Var.i(new z98(8, bn0Var));
        return bn0Var;
    }

    public Object t0() {
        Type type = this.x;
        if (!(type instanceof ParameterizedType)) {
            q80.d(type, "Invalid EnumMap type: ");
            return null;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        q80.d(type, "Invalid EnumMap type: ");
        return null;
    }
}
