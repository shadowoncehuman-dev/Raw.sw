package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.util.Iterator;
import kotlin.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b82 implements dj6 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;
    public final Function d;

    public b82(dj6 dj6Var, Function1 function1, Function1 function2) {
        function1.getClass();
        this.b = dj6Var;
        this.c = function1;
        this.d = function2;
    }

    @Override // defpackage.dj6
    public final Iterator iterator() {
        switch (this.a) {
            case BinaryTag.BOOLEAN /* 0 */:
                return new z72(this);
            default:
                return new on1(this);
        }
    }

    public b82(File file, h82 h82Var, l82 l82Var) {
        this.b = file;
        this.c = h82Var;
        this.d = l82Var;
    }
}
