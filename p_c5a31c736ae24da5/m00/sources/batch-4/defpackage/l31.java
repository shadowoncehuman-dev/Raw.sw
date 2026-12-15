package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l31 extends go3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ c41 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l31(c41 c41Var, int i) {
        super(0);
        this.x = i;
        this.y = c41Var;
    }

    public final Object invoke() throws IOException {
        switch (this.x) {
            case 0:
                return ((l52) this.y.G.getValue()).b;
            default:
                i52 i52Var = this.y.x;
                File canonicalFile = ((File) i52Var.b.invoke()).getCanonicalFile();
                synchronized (i52.d) {
                    String absolutePath = canonicalFile.getAbsolutePath();
                    LinkedHashSet linkedHashSet = i52.c;
                    if (linkedHashSet.contains(absolutePath)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    absolutePath.getClass();
                    linkedHashSet.add(absolutePath);
                }
                return new l52(canonicalFile, (mq6) i52Var.a.invoke(canonicalFile), new h52(0, canonicalFile));
        }
    }
}
