package defpackage;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class by1 {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public by1(int i) {
        this.b = i;
        byte[] bArr = new byte[131];
        this.f = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.d) {
            int i3 = i2 - i;
            byte[] bArr2 = (byte[]) this.f;
            int length = bArr2.length;
            int i4 = this.c + i3;
            if (length < i4) {
                this.f = Arrays.copyOf(bArr2, i4 * 2);
            }
            System.arraycopy(bArr, i, (byte[]) this.f, this.c, i3);
            this.c += i3;
        }
    }

    public void b() {
        boolean z = this.d;
        kx kxVar = (kx) this.f;
        this.c = z ? kxVar.m() : kxVar.q();
    }

    public void c(View view, int i) {
        kx kxVar = (kx) this.f;
        int iR = Integer.MIN_VALUE == kxVar.a ? 0 : kxVar.r() - kxVar.a;
        if (iR >= 0) {
            boolean z = this.d;
            kx kxVar2 = (kx) this.f;
            if (z) {
                int iH = kxVar2.h(view);
                kx kxVar3 = (kx) this.f;
                this.c = (Integer.MIN_VALUE != kxVar3.a ? kxVar3.r() - kxVar3.a : 0) + iH;
            } else {
                this.c = kxVar2.k(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        kx kxVar4 = (kx) this.f;
        if (!z2) {
            int iK = kxVar4.k(view);
            int iQ = iK - ((kx) this.f).q();
            this.c = iK;
            if (iQ > 0) {
                int iM = (((kx) this.f).m() - Math.min(0, (((kx) this.f).m() - iR) - ((kx) this.f).h(view))) - (((kx) this.f).i(view) + iK);
                if (iM < 0) {
                    this.c -= Math.min(iQ, -iM);
                    return;
                }
                return;
            }
            return;
        }
        int iM2 = (kxVar4.m() - iR) - ((kx) this.f).h(view);
        this.c = ((kx) this.f).m() - iM2;
        if (iM2 > 0) {
            int i2 = this.c - ((kx) this.f).i(view);
            int iQ2 = ((kx) this.f).q();
            int iMin = i2 - (Math.min(((kx) this.f).k(view) - iQ2, 0) + iQ2);
            if (iMin < 0) {
                this.c = Math.min(iM2, -iMin) + this.c;
            }
        }
    }

    public boolean d(int i) {
        if (!this.d) {
            return false;
        }
        this.c -= i;
        this.d = false;
        this.e = true;
        return true;
    }

    public void e(int i) {
        this.d |= i > 0;
        this.b += i;
    }

    public void f() {
        switch (this.a) {
            case 1:
                this.b = -1;
                this.c = Integer.MIN_VALUE;
                this.d = false;
                this.e = false;
                break;
            default:
                this.d = false;
                this.e = false;
                break;
        }
    }

    public void g(int i) {
        t78.s(!this.d);
        boolean z = i == this.b;
        this.d = z;
        if (z) {
            this.c = 3;
            this.e = false;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
            default:
                return super.toString();
        }
    }

    public by1(v45 v45Var) {
        this.f = v45Var;
    }

    public by1() {
        f();
    }
}
