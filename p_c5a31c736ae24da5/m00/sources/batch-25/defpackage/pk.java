package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pk extends v2 {
    public final /* synthetic */ qk A;
    public int z = -1;

    public pk(qk qkVar) {
        this.A = qkVar;
    }

    @Override // defpackage.v2
    public final void a() {
        int i;
        Object[] objArr;
        do {
            i = this.z + 1;
            this.z = i;
            objArr = this.A.x;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.x = 2;
            return;
        }
        Object obj = objArr[i];
        obj.getClass();
        this.y = obj;
        this.x = 1;
    }
}
