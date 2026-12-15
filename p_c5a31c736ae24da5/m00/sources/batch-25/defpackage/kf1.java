package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kf1 extends qj8 {
    public final /* synthetic */ int i;
    public final /* synthetic */ AbstractCollection j;

    public /* synthetic */ kf1(AbstractCollection abstractCollection, int i) {
        this.i = i;
        this.j = abstractCollection;
    }

    public static /* synthetic */ void H(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public final void a(fb0 fb0Var) {
        int i = this.i;
        AbstractCollection abstractCollection = this.j;
        switch (i) {
            case 0:
                fb0Var.getClass();
                xy4.r(fb0Var, null);
                ((ArrayList) abstractCollection).add(fb0Var);
                return;
            default:
                if (fb0Var == null) {
                    H(0);
                    throw null;
                }
                xy4.r(fb0Var, null);
                ((LinkedHashSet) abstractCollection).add(fb0Var);
                return;
        }
    }

    public final void g(fb0 fb0Var, fb0 fb0Var2) {
        switch (this.i) {
            case 0:
                fb0Var2.getClass();
                if (fb0Var2 instanceof vk2) {
                    ((vk2) fb0Var2).q1(qf1.a, fb0Var);
                    return;
                }
                return;
            default:
                if (fb0Var2 != null) {
                    return;
                }
                H(2);
                throw null;
        }
    }
}
