package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.view.MenuItem;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nf implements l45, mg1 {
    public Object a;
    public Object b;

    public nf(w10 w10Var, dk4 dk4Var, k71 k71Var) {
        this.a = w10Var;
        this.b = k71Var;
        if (w10Var instanceof vn1) {
            dk4Var.getClass();
        }
    }

    @Override // defpackage.l45
    public s71 b(or1 or1Var, Bitmap.Config config) {
        boolean z = config != Bitmap.Config.ARGB_8888;
        try {
            InputStream inputStreamW = or1Var.w();
            inputStreamW.getClass();
            k71 k71Var = (k71) this.b;
            InputStream inputStreamW2 = or1Var.w();
            int i = or1Var.D;
            config.getClass();
            Bitmap bitmapC = k71Var.c(inputStreamW, k71Var.b(i, inputStreamW2, config), null);
            pr2 pr2Var = s71.C;
            if (bitmapC == null) {
                return null;
            }
            return s71.o0(bitmapC, (w10) this.a, pr2Var);
        } catch (RuntimeException e) {
            if (z) {
                return b(or1Var, Bitmap.Config.ARGB_8888);
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f */
    @Override // defpackage.l45
    public s71 d(or1 or1Var, Bitmap.Config config, int i, ColorSpace colorSpace) {
        boolean z;
        s71 s71Var = or1Var.x;
        sz2 sz2Var = or1Var.y;
        if (sz2Var == i91.a || sz2Var == i91.l) {
            s71Var.getClass();
            wa4 wa4Var = (wa4) s71Var.J();
            if (i >= 2 && wa4Var.i(i - 2) == -1 && wa4Var.i(i - 1) == -39) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        boolean z2 = config != Bitmap.Config.ARGB_8888;
        InputStream inputStreamW = or1Var.w();
        inputStreamW.getClass();
        try {
            k71 k71Var = (k71) this.b;
            InputStream inputStreamW2 = or1Var.w();
            int i2 = or1Var.D;
            int iB = or1Var.B();
            config.getClass();
            BitmapFactory.Options optionsB = k71Var.b(i2, inputStreamW2, config);
            if (iB > i) {
                inputStreamW = new pr3(inputStreamW, i);
            }
            if (!z) {
                inputStreamW = new f77(inputStreamW, k71.D);
            }
            try {
                Bitmap bitmapC = k71Var.c(inputStreamW, optionsB, colorSpace);
                try {
                    inputStreamW.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                pr2 pr2Var = s71.C;
                if (bitmapC == null) {
                    return null;
                }
                return s71.o0(bitmapC, (w10) this.a, pr2Var);
            } catch (Throwable th) {
                try {
                    inputStreamW.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (RuntimeException e3) {
            if (z2) {
                return d(or1Var, Bitmap.Config.ARGB_8888, i, colorSpace);
            }
            throw e3;
        }
    }

    public void e() {
        mf mfVar = (mf) this.a;
        if (mfVar != null) {
            try {
                ((qf) this.b).H.unregisterReceiver(mfVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter f();

    public abstract int g();

    public MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof s37)) {
            return menuItem;
        }
        s37 s37Var = (s37) menuItem;
        if (((np6) this.b) == null) {
            this.b = new np6(0);
        }
        MenuItem menuItem2 = (MenuItem) ((np6) this.b).get(s37Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        qb4 qb4Var = new qb4((Context) this.a, s37Var);
        ((np6) this.b).put(s37Var, qb4Var);
        return qb4Var;
    }

    public abstract void i();

    public abstract void j();

    public void k() {
        e();
        IntentFilter intentFilterF = f();
        if (intentFilterF.countActions() == 0) {
            return;
        }
        if (((mf) this.a) == null) {
            this.a = new mf(0, this);
        }
        ((qf) this.b).H.registerReceiver((mf) this.a, intentFilterF);
    }

    public nf(Context context) {
        this.a = context;
    }

    public nf(qf qfVar) {
        this.b = qfVar;
    }
}
