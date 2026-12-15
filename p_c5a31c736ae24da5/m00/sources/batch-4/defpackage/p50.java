package defpackage;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p50 {
    public final int a;
    public final LinkedList b;
    public int c;

    public p50(int i, int i2, int i3) {
        q58.w(i > 0);
        q58.w(i2 >= 0);
        q58.w(i3 >= 0);
        this.a = i2;
        this.b = new LinkedList();
        this.c = i3;
    }

    public void a(Object obj) {
        this.b.add(obj);
    }

    public Object b() {
        return this.b.poll();
    }
}
