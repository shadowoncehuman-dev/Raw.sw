package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ee1 implements yd1 {
    public final w28 d;
    public int f;
    public int g;
    public w28 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public sh1 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public ee1(w28 w28Var) {
        this.d = w28Var;
    }

    public final void a(yd1 yd1Var) {
        ArrayList<ee1> arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((ee1) it.next()).j) {
                return;
            }
        }
        this.c = true;
        w28 w28Var = this.a;
        if (w28Var != null) {
            w28Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        ee1 ee1Var = null;
        int i = 0;
        for (ee1 ee1Var2 : arrayList) {
            if (!(ee1Var2 instanceof sh1)) {
                i++;
                ee1Var = ee1Var2;
            }
        }
        if (ee1Var != null && i == 1 && ee1Var.j) {
            sh1 sh1Var = this.i;
            if (sh1Var != null) {
                if (!sh1Var.j) {
                    return;
                } else {
                    this.f = this.h * sh1Var.g;
                }
            }
            d(ee1Var.g + this.f);
        }
        w28 w28Var2 = this.a;
        if (w28Var2 != null) {
            w28Var2.a(this);
        }
    }

    public final void b(w28 w28Var) {
        this.k.add(w28Var);
        if (this.j) {
            w28Var.a(w28Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (yd1 yd1Var : this.k) {
            yd1Var.a(yd1Var);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.h0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
