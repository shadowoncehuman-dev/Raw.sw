package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iv6 implements Iterator {
    public final mf0 A;
    public int C;
    public final /* synthetic */ int D;
    public final /* synthetic */ kv6 E;
    public String y;
    public final CharSequence z;
    public int x = 2;
    public int B = 0;

    public iv6(kv6 kv6Var, qi2 qi2Var, CharSequence charSequence, int i) {
        this.D = i;
        this.E = kv6Var;
        this.A = (mf0) qi2Var.z;
        this.C = qi2Var.y;
        this.z = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int length;
        mf0 mf0Var;
        t78.s(this.x != 4);
        int iY = bv0.y(this.x);
        if (iY == 0) {
            return true;
        }
        if (iY != 2) {
            this.x = 4;
            int i = this.B;
            while (true) {
                int length2 = this.B;
                if (length2 != -1) {
                    int i2 = this.D;
                    kv6 kv6Var = this.E;
                    CharSequence charSequence = this.z;
                    switch (i2) {
                        case 0:
                            jf0 jf0Var = (jf0) ((jv6) kv6Var).x;
                            int length3 = charSequence.length();
                            t78.p(length2, length3);
                            while (true) {
                                if (length2 >= length3) {
                                    length2 = -1;
                                } else if (!jf0Var.c(charSequence.charAt(length2))) {
                                    length2++;
                                }
                                break;
                            }
                            break;
                        default:
                            String str = (String) ((g36) kv6Var).x;
                            int length4 = str.length();
                            int length5 = charSequence.length() - length4;
                            while (true) {
                                if (length2 > length5) {
                                    length2 = -1;
                                    break;
                                } else {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= length4) {
                                            break;
                                        } else if (charSequence.charAt(i3 + length2) != str.charAt(i3)) {
                                            length2++;
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                            }
                            break;
                    }
                    if (length2 == -1) {
                        length2 = charSequence.length();
                        this.B = -1;
                    } else {
                        switch (i2) {
                            case 0:
                                length = length2 + 1;
                                break;
                            default:
                                length = ((String) ((g36) kv6Var).x).length() + length2;
                                break;
                        }
                        this.B = length;
                    }
                    int i4 = this.B;
                    if (i4 == i) {
                        int i5 = i4 + 1;
                        this.B = i5;
                        if (i5 > charSequence.length()) {
                            this.B = -1;
                        }
                    } else {
                        while (true) {
                            mf0Var = this.A;
                            if (i < length2 && mf0Var.c(charSequence.charAt(i))) {
                                i++;
                            }
                        }
                        while (length2 > i && mf0Var.c(charSequence.charAt(length2 - 1))) {
                            length2--;
                        }
                        int i6 = this.C;
                        if (i6 == 1) {
                            length2 = charSequence.length();
                            this.B = -1;
                            while (length2 > i && mf0Var.c(charSequence.charAt(length2 - 1))) {
                                length2--;
                            }
                        } else {
                            this.C = i6 - 1;
                        }
                        string = charSequence.subSequence(i, length2).toString();
                    }
                } else {
                    this.x = 3;
                    string = null;
                }
            }
            this.y = string;
            if (this.x != 3) {
                this.x = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            of7.c();
            return null;
        }
        this.x = 2;
        String str = this.y;
        this.y = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
