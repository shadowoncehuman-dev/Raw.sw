package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f93 extends em7 {
    public final Object y;
    public boolean z;

    public f93(Object obj) {
        super(0);
        this.y = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.z;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.z) {
            of7.c();
            return null;
        }
        this.z = true;
        return this.y;
    }
}
