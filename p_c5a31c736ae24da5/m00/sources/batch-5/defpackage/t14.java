package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t14 extends q3 {
    public final /* synthetic */ Map.Entry x;
    public final /* synthetic */ v14 y;

    public t14(Map.Entry entry, v14 v14Var) {
        this.x = entry;
        this.y = v14Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.x.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.x;
        return this.y.o(entry.getKey(), entry.getValue());
    }
}
