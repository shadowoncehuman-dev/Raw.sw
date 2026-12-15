package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jp4 implements hh7 {
    @Override // defpackage.hh7
    public boolean a() {
        return true;
    }

    @Override // defpackage.hh7
    public final Object b(Object obj, mh mhVar, boolean z) throws pq4 {
        mhVar.getClass();
        if (obj != null) {
            return d(obj, mhVar, z);
        }
        throw new pq4();
    }

    public abstract Object d(Object obj, mh mhVar, boolean z);
}
