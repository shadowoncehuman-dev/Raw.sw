package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z implements dy7 {
    public static final y[] d = new y[0];
    public static final int[] e = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048};
    public int a;
    public boolean b;
    public Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(int i, boolean z) {
        this(10);
        switch (i) {
            case 1:
                this.c = new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN};
                break;
            default:
                break;
        }
    }

    public void a() {
        this.b = true;
    }

    public void b() {
        ActionBarContextView.a((ActionBarContextView) this.c);
        this.b = false;
    }

    public void c() {
        if (this.b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.C = null;
        ActionBarContextView.b(actionBarContextView, this.a);
    }

    public void d(y yVar) {
        if (yVar == null) {
            of7.p("'element' cannot be null");
            return;
        }
        y[] yVarArr = (y[]) this.c;
        int length = yVarArr.length;
        int i = this.a + 1;
        if (this.b | (i > length)) {
            y[] yVarArr2 = new y[Math.max(yVarArr.length, (i >> 1) + i)];
            System.arraycopy((y[]) this.c, 0, yVarArr2, 0, this.a);
            this.c = yVarArr2;
            this.b = false;
        }
        ((y[]) this.c)[this.a] = yVar;
        this.a = i;
    }

    public y e(int i) {
        if (i < this.a) {
            return ((y[]) this.c)[i];
        }
        throw new ArrayIndexOutOfBoundsException(i + " >= " + this.a);
    }

    public y[] f() {
        int i = this.a;
        if (i == 0) {
            return d;
        }
        y[] yVarArr = (y[]) this.c;
        if (yVarArr.length == i) {
            this.b = true;
            return yVarArr;
        }
        y[] yVarArr2 = new y[i];
        System.arraycopy(yVarArr, 0, yVarArr2, 0, i);
        return yVarArr2;
    }

    public z(int i) {
        if (i < 0) {
            p70.s("'initialCapacity' must not be negative");
            throw null;
        }
        this.c = i == 0 ? d : new y[i];
        this.a = 0;
        this.b = false;
    }

    public z(bq6 bq6Var, int i, boolean z) {
        this.c = bq6Var;
        this.a = i;
        this.b = z;
    }
}
