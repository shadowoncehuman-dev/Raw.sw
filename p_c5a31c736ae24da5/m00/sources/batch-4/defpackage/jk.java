package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jk implements Iterator, ni3 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public int x;
    public int y;
    public boolean z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jk(ok okVar, int i) {
        this(((np6) okVar).z);
        this.A = i;
        switch (i) {
            case 1:
                this.B = okVar;
                this(((np6) okVar).z);
                break;
            default:
                this.B = okVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y < this.x;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objF;
        if (!hasNext()) {
            of7.c();
            return null;
        }
        int i = this.y;
        int i2 = this.A;
        Object obj = this.B;
        switch (i2) {
            case 0:
                objF = ((ok) obj).f(i);
                break;
            case 1:
                objF = ((ok) obj).j(i);
                break;
            default:
                objF = ((tk) obj).y[i];
                break;
        }
        this.y++;
        this.z = true;
        return objF;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.z) {
            a66.m("Call next() before removing an element.");
            return;
        }
        int i = this.y - 1;
        this.y = i;
        int i2 = this.A;
        Object obj = this.B;
        switch (i2) {
            case 0:
                ((ok) obj).h(i);
                break;
            case 1:
                ((ok) obj).h(i);
                break;
            default:
                ((tk) obj).a(i);
                break;
        }
        this.x--;
        this.z = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jk(tk tkVar) {
        this(tkVar.z);
        this.A = 2;
        this.B = tkVar;
    }

    public jk(int i) {
        this.x = i;
    }
}
