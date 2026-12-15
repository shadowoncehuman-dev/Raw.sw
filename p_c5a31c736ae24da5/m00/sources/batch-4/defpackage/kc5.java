package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kc5 {
    public boolean g;
    public final cm2 h;
    public int c = 0;
    public int b = 0;
    public int d = 0;
    public int f = 0;
    public int e = 0;
    public int a = 0;

    public kc5(cm2 cm2Var) {
        this.h = cm2Var;
    }

    public final boolean a(p85 p85Var) {
        int i;
        int i2 = this.e;
        while (this.a != 6 && (i = p85Var.read()) != -1) {
            try {
                int i3 = this.c;
                this.c = i3 + 1;
                if (this.g) {
                    this.a = 6;
                    this.g = false;
                    return false;
                }
                int i4 = this.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.a = 5;
                                } else if (i4 != 5) {
                                    q58.w(false);
                                } else {
                                    int i5 = ((this.b << 8) + i) - 2;
                                    vj8.A(p85Var, i5);
                                    this.c += i5;
                                    this.a = 2;
                                }
                            } else if (i == 255) {
                                this.a = 3;
                            } else if (i == 0) {
                                this.a = 2;
                            } else if (i == 217) {
                                this.g = true;
                                int i6 = i3 - 1;
                                int i7 = this.d;
                                if (i7 > 0) {
                                    this.f = i6;
                                }
                                this.d = i7 + 1;
                                this.e = i7;
                                this.a = 2;
                            } else {
                                if (i == 218) {
                                    int i8 = i3 - 1;
                                    int i9 = this.d;
                                    if (i9 > 0) {
                                        this.f = i8;
                                    }
                                    this.d = i9 + 1;
                                    this.e = i9;
                                }
                                if (i == 1 || ((i >= 208 && i <= 215) || i == 217 || i == 216)) {
                                    this.a = 2;
                                } else {
                                    this.a = 4;
                                }
                            }
                        } else if (i == 255) {
                            this.a = 3;
                        }
                    } else if (i == 216) {
                        this.a = 2;
                    } else {
                        this.a = 6;
                    }
                } else if (i == 255) {
                    this.a = 1;
                } else {
                    this.a = 6;
                }
                this.b = i;
            } catch (IOException e) {
                v05.X(e);
                throw null;
            }
        }
        return (this.a == 6 || this.e == i2) ? false : true;
    }

    public final boolean b(or1 or1Var) {
        if (this.a == 6 || or1Var.B() <= this.c) {
            return false;
        }
        InputStream inputStreamW = or1Var.w();
        inputStreamW.getClass();
        cm2 cm2Var = this.h;
        p85 p85Var = new p85(inputStreamW, (byte[]) cm2Var.get(16384), cm2Var);
        try {
            try {
                vj8.A(p85Var, this.c);
                boolean zA = a(p85Var);
                ek0.a(p85Var);
                return zA;
            } catch (IOException e) {
                v05.X(e);
                throw null;
            }
        } catch (Throwable th) {
            ek0.a(p85Var);
            throw th;
        }
    }
}
