package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d31 implements i37 {
    public final /* synthetic */ int a;

    public /* synthetic */ d31(int i) {
        this.a = i;
    }

    @Override // defpackage.i37
    public final Object get() {
        int i;
        switch (this.a) {
            case 0:
                return t78.G(t1.h);
            case 1:
                int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
                if (iMin < 16777216) {
                    i = 1048576;
                } else {
                    i = iMin < 33554432 ? 2097152 : 4194304;
                }
                return new na4(i, Integer.MAX_VALUE, i, i / 8);
            case 2:
                return Boolean.TRUE;
            default:
                return Boolean.FALSE;
        }
    }
}
