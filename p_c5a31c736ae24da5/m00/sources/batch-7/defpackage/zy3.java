package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zy3 {
    public HashMap c;
    public HashMap d;
    public float e;
    public HashMap f;
    public ArrayList g;
    public rt6 h;
    public ky3 i;
    public ArrayList j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public final k25 a = new k25();
    public final HashSet b = new HashSet();
    public int p = 0;

    public final void a(String str) {
        mx3.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (long) (((this.m - this.l) / this.n) * 1000.0f);
    }

    public final Map c() {
        float fC = cr7.c();
        if (fC != this.e) {
            for (Map.Entry entry : this.d.entrySet()) {
                HashMap map = this.d;
                String str = (String) entry.getKey();
                rz3 rz3Var = (rz3) entry.getValue();
                float f = this.e / fC;
                int i = (int) (rz3Var.a * f);
                int i2 = (int) (rz3Var.b * f);
                rz3 rz3Var2 = new rz3(i, rz3Var.c, i2, rz3Var.d, rz3Var.e);
                Bitmap bitmap = rz3Var.f;
                if (bitmap != null) {
                    rz3Var2.f = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                }
                map.put(str, rz3Var2);
            }
        }
        this.e = fC;
        return this.d;
    }

    public final z14 d(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            z14 z14Var = (z14) this.g.get(i);
            String str2 = z14Var.a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return z14Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            sb.append(((mo3) it.next()).a("\t"));
        }
        return sb.toString();
    }
}
