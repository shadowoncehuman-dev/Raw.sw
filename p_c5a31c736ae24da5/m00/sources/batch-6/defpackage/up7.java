package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class up7 implements dv0 {
    public final up7 x;
    public final c41 y;

    public up7(up7 up7Var, c41 c41Var) {
        this.x = up7Var;
        this.y = c41Var;
    }

    public final void a(c41 c41Var) {
        if (this.y == c41Var) {
            a66.m("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        up7 up7Var = this.x;
        if (up7Var != null) {
            up7Var.a(c41Var);
        }
    }

    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final dv0 get(ev0 ev0Var) {
        return u53.p(this, ev0Var);
    }

    public final ev0 getKey() {
        return uo4.G;
    }

    public final fv0 minusKey(ev0 ev0Var) {
        return u53.z(this, ev0Var);
    }

    public final fv0 plus(fv0 fv0Var) {
        return u53.D(this, fv0Var);
    }
}
