package defpackage;

import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sd1 implements Iterator, ni3 {
    public l63 A;
    public int B;
    public final /* synthetic */ td1 C;
    public int x = -1;
    public int y;
    public int z;

    public sd1(td1 td1Var) {
        this.C = td1Var;
        int iH = j93.h(0, 0, td1Var.a.length());
        this.y = iH;
        this.z = iH;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 */
    /* JADX WARN: Code duplicated, block: B:13:0x0036 */
    /* JADX WARN: Code duplicated, block: B:15:0x0046 */
    /* JADX WARN: Code duplicated, block: B:16:0x005a */
    /* JADX WARN: Code duplicated, block: B:18:0x0077 */
    public final void a() {
        Pair pair;
        td1 td1Var = this.C;
        CharSequence charSequence = td1Var.a;
        int i = this.z;
        if (i < 0) {
            this.x = 0;
            this.A = null;
            return;
        }
        int i2 = td1Var.b;
        if (i2 > 0) {
            int i3 = this.B + 1;
            this.B = i3;
            if (i3 >= i2) {
                int i4 = this.y;
                charSequence.getClass();
                this.A = new l63(i4, charSequence.length() - 1, 1);
                this.z = -1;
            } else if (i > charSequence.length()) {
                int i5 = this.y;
                charSequence.getClass();
                this.A = new l63(i5, charSequence.length() - 1, 1);
                this.z = -1;
            } else {
                pair = (Pair) td1Var.c.invoke(charSequence, Integer.valueOf(this.z));
                if (pair == null) {
                    int i6 = this.y;
                    charSequence.getClass();
                    this.A = new l63(i6, charSequence.length() - 1, 1);
                    this.z = -1;
                } else {
                    int iIntValue = ((Number) pair.x).intValue();
                    int iIntValue2 = ((Number) pair.y).intValue();
                    this.A = j93.Y(this.y, iIntValue);
                    int i7 = iIntValue + iIntValue2;
                    this.y = i7;
                    this.z = i7 + (iIntValue2 == 0 ? 1 : 0);
                }
            }
        } else if (i > charSequence.length()) {
            int i8 = this.y;
            charSequence.getClass();
            this.A = new l63(i8, charSequence.length() - 1, 1);
            this.z = -1;
        } else {
            pair = (Pair) td1Var.c.invoke(charSequence, Integer.valueOf(this.z));
            if (pair == null) {
                int i9 = this.y;
                charSequence.getClass();
                this.A = new l63(i9, charSequence.length() - 1, 1);
                this.z = -1;
            } else {
                int iIntValue3 = ((Number) pair.x).intValue();
                int iIntValue4 = ((Number) pair.y).intValue();
                this.A = j93.Y(this.y, iIntValue3);
                int i10 = iIntValue3 + iIntValue4;
                this.y = i10;
                this.z = i10 + (iIntValue4 == 0 ? 1 : 0);
            }
        }
        this.x = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.x == -1) {
            a();
        }
        return this.x == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.x == -1) {
            a();
        }
        if (this.x == 0) {
            of7.c();
            return null;
        }
        l63 l63Var = this.A;
        l63Var.getClass();
        this.A = null;
        this.x = -1;
        return l63Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
