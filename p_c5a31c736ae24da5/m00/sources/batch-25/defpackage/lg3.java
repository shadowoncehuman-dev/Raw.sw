package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lg3 extends xq7 {
    public final Field i;

    public lg3(Field field) {
        field.getClass();
        this.i = field;
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        Field field = this.i;
        String name = field.getName();
        name.getClass();
        sb.append(ff3.a(name));
        sb.append("()");
        Class<?> type = field.getType();
        type.getClass();
        sb.append(by5.b(type));
        return sb.toString();
    }
}
