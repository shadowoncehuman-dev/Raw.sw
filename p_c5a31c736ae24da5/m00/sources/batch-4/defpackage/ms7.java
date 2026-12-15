package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ms7 extends ns7 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public ms7(ms7 ms7Var, ok okVar) {
        os7 ks7Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = ms7Var.c;
        this.d = ms7Var.d;
        this.e = ms7Var.e;
        this.f = ms7Var.f;
        this.g = ms7Var.g;
        this.h = ms7Var.h;
        this.i = ms7Var.i;
        String str = ms7Var.k;
        this.k = str;
        if (str != null) {
            okVar.put(str, this);
        }
        matrix.set(ms7Var.j);
        ArrayList arrayList = ms7Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ms7) {
                this.b.add(new ms7((ms7) obj, okVar));
            } else {
                if (obj instanceof ls7) {
                    ls7 ls7Var = (ls7) obj;
                    ls7 ls7Var2 = new ls7(ls7Var);
                    ls7Var2.e = 0.0f;
                    ls7Var2.g = 1.0f;
                    ls7Var2.h = 1.0f;
                    ls7Var2.i = 0.0f;
                    ls7Var2.j = 1.0f;
                    ls7Var2.k = 0.0f;
                    ls7Var2.l = Paint.Cap.BUTT;
                    ls7Var2.m = Paint.Join.MITER;
                    ls7Var2.n = 4.0f;
                    ls7Var2.d = ls7Var.d;
                    ls7Var2.e = ls7Var.e;
                    ls7Var2.g = ls7Var.g;
                    ls7Var2.f = ls7Var.f;
                    ls7Var2.c = ls7Var.c;
                    ls7Var2.h = ls7Var.h;
                    ls7Var2.i = ls7Var.i;
                    ls7Var2.j = ls7Var.j;
                    ls7Var2.k = ls7Var.k;
                    ls7Var2.l = ls7Var.l;
                    ls7Var2.m = ls7Var.m;
                    ls7Var2.n = ls7Var.n;
                    ks7Var = ls7Var2;
                } else {
                    if (!(obj instanceof ks7)) {
                        a66.m("Unknown object in the tree!");
                        throw null;
                    }
                    ks7Var = new ks7((ks7) obj);
                }
                this.b.add(ks7Var);
                Object obj2 = ks7Var.b;
                if (obj2 != null) {
                    okVar.put(obj2, ks7Var);
                }
            }
        }
    }

    @Override // defpackage.ns7
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ns7) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.ns7
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((ns7) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public ms7() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
