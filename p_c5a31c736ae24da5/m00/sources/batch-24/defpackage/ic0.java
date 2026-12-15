package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ic0 implements sb0 {
    public final Member a;
    public final Type b;
    public final Class c;
    public final List d;

    public ic0(Member member, Type type, Class cls, Type[] typeArr) {
        List listX0;
        this.a = member;
        this.b = type;
        this.c = cls;
        if (cls != null) {
            o90 o90Var = new o90(2);
            ArrayList arrayList = o90Var.b;
            o90Var.b(cls);
            o90Var.d(typeArr);
            listX0 = hl0.T(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            listX0 = zk.x0(typeArr);
        }
        this.d = listX0;
    }

    @Override // defpackage.sb0
    public final List a() {
        return this.d;
    }

    @Override // defpackage.sb0
    public final Member b() {
        return this.a;
    }

    @Override // defpackage.sb0
    public final boolean c() {
        return false;
    }

    public void d(Object[] objArr) {
        objArr.getClass();
        List list = this.d;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        p70.s(dr0.l(sb, objArr.length, " were provided."));
    }

    public final void e(Object obj) {
        if (obj == null || !this.a.getDeclaringClass().isInstance(obj)) {
            p70.s("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // defpackage.sb0
    public final Type getReturnType() {
        return this.b;
    }
}
