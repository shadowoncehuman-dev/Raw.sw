package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e12 extends ng0 {
    public static final int k = ng0.a("fcTL");
    public int c;
    public int d;
    public int e;
    public int f;
    public short g;
    public short h;
    public byte i;
    public byte j;

    public final void b(s sVar) {
        sVar.c();
        this.c = sVar.c();
        this.d = sVar.c();
        this.e = sVar.c();
        this.f = sVar.c();
        ThreadLocal threadLocal = s.x;
        byte[] bArr = (byte[]) threadLocal.get();
        if (bArr == null) {
            bArr = new byte[4];
            threadLocal.set(bArr);
        }
        sVar.read(bArr, 0, 2);
        this.g = (short) (((bArr[0] & 255) << 8) | (bArr[1] & 255));
        byte[] bArr2 = (byte[]) threadLocal.get();
        if (bArr2 == null) {
            bArr2 = new byte[4];
            threadLocal.set(bArr2);
        }
        sVar.read(bArr2, 0, 2);
        this.h = (short) ((bArr2[1] & 255) | ((bArr2[0] & 255) << 8));
        this.i = sVar.peek();
        this.j = sVar.peek();
    }
}
