package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class os7 extends ns7 {
    public v15[] a;
    public String b;
    public int c;

    public os7(os7 os7Var) {
        this.a = null;
        this.c = 0;
        this.b = os7Var.b;
        v15[] v15VarArr = os7Var.a;
        v15[] v15VarArr2 = new v15[v15VarArr.length];
        for (int i = 0; i < v15VarArr.length; i++) {
            v15VarArr2[i] = new v15(v15VarArr[i]);
        }
        this.a = v15VarArr2;
    }

    public v15[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(v15[] v15VarArr) {
        v15[] v15VarArr2 = this.a;
        if (v15VarArr2 != null && v15VarArr != null && v15VarArr2.length == v15VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= v15VarArr2.length) {
                    v15[] v15VarArr3 = this.a;
                    for (int i2 = 0; i2 < v15VarArr.length; i2++) {
                        v15VarArr3[i2].a = v15VarArr[i2].a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = v15VarArr[i2].b;
                            if (i3 < fArr.length) {
                                v15VarArr3[i2].b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                v15 v15Var = v15VarArr2[i];
                char c = v15Var.a;
                v15 v15Var2 = v15VarArr[i];
                if (c != v15Var2.a || v15Var.b.length != v15Var2.b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        v15[] v15VarArr4 = new v15[v15VarArr.length];
        for (int i4 = 0; i4 < v15VarArr.length; i4++) {
            v15VarArr4[i4] = new v15(v15VarArr[i4]);
        }
        this.a = v15VarArr4;
    }

    public os7() {
        this.a = null;
        this.c = 0;
    }
}
