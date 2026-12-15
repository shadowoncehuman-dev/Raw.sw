package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zr0 implements ou4 {
    public final /* synthetic */ int x;
    public final String y;

    public /* synthetic */ zr0(String str, int i) {
        this.x = i;
        this.y = str;
    }

    public Object t0() {
        throw new wd3(this.y);
    }

    public String toString() {
        switch (this.x) {
            case 1:
                return this.y;
            default:
                return super.toString();
        }
    }
}
