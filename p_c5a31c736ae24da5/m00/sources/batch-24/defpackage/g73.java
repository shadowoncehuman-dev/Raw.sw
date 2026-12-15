package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class g73 implements sb0 {
    public final Method a;
    public final List b;
    public final Class c;

    public g73(Method method, List list) {
        this.a = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        this.c = returnType;
    }

    @Override // defpackage.sb0
    public final List a() {
        return this.b;
    }

    @Override // defpackage.sb0
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // defpackage.sb0
    public final boolean c() {
        return false;
    }

    public final void d(Object[] objArr) {
        objArr.getClass();
        List list = this.b;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        p70.s(dr0.l(sb, objArr.length, " were provided."));
    }

    @Override // defpackage.sb0
    public final Type getReturnType() {
        return this.c;
    }
}
