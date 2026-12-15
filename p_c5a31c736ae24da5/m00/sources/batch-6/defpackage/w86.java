package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w86 implements Cloneable {
    public final float x;
    public final int y;

    public w86(float f) {
        this.x = f;
        this.y = 1;
    }

    public final float a(sa6 sa6Var) {
        if (this.y != 9) {
            return d(sa6Var);
        }
        qa6 qa6Var = (qa6) sa6Var.A;
        k86 k86Var = qa6Var.g;
        if (k86Var == null) {
            k86Var = qa6Var.f;
        }
        float f = this.x;
        if (k86Var == null) {
            return f;
        }
        float fSqrt = k86Var.c;
        float f2 = k86Var.d;
        if (fSqrt != f2) {
            fSqrt = (float) (Math.sqrt((f2 * f2) + (fSqrt * fSqrt)) / 1.414213562373095d);
        }
        return (f * fSqrt) / 100.0f;
    }

    public final float b(sa6 sa6Var, float f) {
        return this.y == 9 ? (this.x * f) / 100.0f : d(sa6Var);
    }

    public final float c() {
        float f;
        float f2;
        int iY = bv0.y(this.y);
        float f3 = this.x;
        if (iY == 0) {
            return f3;
        }
        if (iY == 3) {
            return f3 * 96.0f;
        }
        if (iY == 4) {
            f = f3 * 96.0f;
            f2 = 2.54f;
        } else if (iY == 5) {
            f = f3 * 96.0f;
            f2 = 25.4f;
        } else if (iY == 6) {
            f = f3 * 96.0f;
            f2 = 72.0f;
        } else {
            if (iY != 7) {
                return f3;
            }
            f = f3 * 96.0f;
            f2 = 6.0f;
        }
        return f / f2;
    }

    public final float d(sa6 sa6Var) {
        float textSize;
        int iY = bv0.y(this.y);
        float f = this.x;
        switch (iY) {
            case 1:
                textSize = ((qa6) sa6Var.A).d.getTextSize();
                break;
            case 2:
                textSize = ((qa6) sa6Var.A).d.getTextSize() / 2.0f;
                break;
            case 3:
                sa6Var.getClass();
                return f * 96.0f;
            case 4:
                sa6Var.getClass();
                return (f * 96.0f) / 2.54f;
            case 5:
                sa6Var.getClass();
                return (f * 96.0f) / 25.4f;
            case 6:
                sa6Var.getClass();
                return (f * 96.0f) / 72.0f;
            case 7:
                sa6Var.getClass();
                return (f * 96.0f) / 6.0f;
            case 8:
                qa6 qa6Var = (qa6) sa6Var.A;
                k86 k86Var = qa6Var.g;
                if (k86Var == null) {
                    k86Var = qa6Var.f;
                }
                if (k86Var != null) {
                    return (f * k86Var.c) / 100.0f;
                }
            default:
                return f;
        }
        return textSize * f;
    }

    public final float e(sa6 sa6Var) {
        if (this.y != 9) {
            return d(sa6Var);
        }
        qa6 qa6Var = (qa6) sa6Var.A;
        k86 k86Var = qa6Var.g;
        if (k86Var == null) {
            k86Var = qa6Var.f;
        }
        float f = this.x;
        return k86Var == null ? f : (f * k86Var.d) / 100.0f;
    }

    public final boolean f() {
        return this.x < 0.0f;
    }

    public final boolean g() {
        return this.x == 0.0f;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.x));
        switch (this.y) {
            case 1:
                str = "px";
                break;
            case 2:
                str = "em";
                break;
            case 3:
                str = "ex";
                break;
            case 4:
                str = "in";
                break;
            case 5:
                str = "cm";
                break;
            case 6:
                str = "mm";
                break;
            case 7:
                str = "pt";
                break;
            case 8:
                str = "pc";
                break;
            case 9:
                str = "percent";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        return sb.toString();
    }

    public w86(float f, int i) {
        this.x = f;
        this.y = i;
    }
}
