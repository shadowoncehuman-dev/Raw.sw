package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class we1 extends qj8 {
    public final /* synthetic */ st1 i;
    public final /* synthetic */ LinkedHashSet j;
    public final /* synthetic */ boolean k;

    public we1(st1 st1Var, LinkedHashSet linkedHashSet, boolean z) {
        this.i = st1Var;
        this.j = linkedHashSet;
        this.k = z;
    }

    public static /* synthetic */ void H(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public final void A(fb0 fb0Var, Collection collection) {
        if (fb0Var == null) {
            H(3);
            throw null;
        }
        if (!this.k || fb0Var.k() == 2) {
            fb0Var.g0(collection);
        }
    }

    public final void a(fb0 fb0Var) {
        if (fb0Var == null) {
            H(0);
            throw null;
        }
        xy4.r(fb0Var, new c1(12, this));
        this.j.add(fb0Var);
    }

    public final void g(fb0 fb0Var, fb0 fb0Var2) {
        if (fb0Var2 != null) {
            return;
        }
        H(2);
        throw null;
    }
}
