package defpackage;

import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.Log;
import java.util.HashMap;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ja6 {
    public l96 a;
    public o90 b;
    public HashMap c;

    /* JADX WARN: Multi-variable type inference failed */
    public static q96 c(o96 o96Var, String str) {
        q96 q96VarC;
        q96 q96Var = (q96) o96Var;
        if (str.equals(q96Var.c)) {
            return q96Var;
        }
        for (Object obj : o96Var.a()) {
            if (obj instanceof q96) {
                q96 q96Var2 = (q96) obj;
                if (str.equals(q96Var2.c)) {
                    return q96Var2;
                }
                if ((obj instanceof o96) && (q96VarC = c((o96) obj, str)) != null) {
                    return q96VarC;
                }
            }
        }
        return null;
    }

    public final k86 a() {
        int i;
        float fC;
        int i2;
        l96 l96Var = this.a;
        w86 w86Var = l96Var.r;
        w86 w86Var2 = l96Var.s;
        if (w86Var == null || w86Var.g() || (i = w86Var.y) == 9 || i == 2 || i == 3) {
            return new k86(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fC2 = w86Var.c();
        if (w86Var2 == null) {
            k86 k86Var = ((w96) this.a).o;
            fC = k86Var != null ? (k86Var.d * fC2) / k86Var.c : fC2;
        } else {
            if (w86Var2.g() || (i2 = w86Var2.y) == 9 || i2 == 2 || i2 == 3) {
                return new k86(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fC = w86Var2.c();
        }
        return new k86(0.0f, 0.0f, fC2, fC);
    }

    public final RectF b() {
        l96 l96Var = this.a;
        if (l96Var == null) {
            p70.s("SVG document is empty");
            return null;
        }
        k86 k86Var = ((w96) l96Var).o;
        if (k86Var == null) {
            return null;
        }
        k86Var.getClass();
        return new RectF(k86Var.a, k86Var.b, k86Var.a(), k86Var.b());
    }

    public final Picture d(int i, int i2) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        k86 k86Var = new k86(0.0f, 0.0f, i, i2);
        sa6 sa6Var = new sa6(0);
        sa6Var.y = canvasBeginRecording;
        sa6Var.z = this;
        l96 l96Var = this.a;
        if (l96Var == null) {
            Log.w("SVGAndroidRenderer", "Nothing to render. Document is empty.");
        } else {
            k86 k86Var2 = ((w96) l96Var).o;
            ta5 ta5Var = ((u96) l96Var).n;
            sa6Var.A = new qa6();
            sa6Var.B = new Stack();
            sa6Var.Q0((qa6) sa6Var.A, k96.a());
            qa6 qa6Var = (qa6) sa6Var.A;
            qa6Var.f = null;
            qa6Var.h = false;
            ((Stack) sa6Var.B).push(new qa6(qa6Var));
            sa6Var.D = new Stack();
            sa6Var.C = new Stack();
            Boolean bool = ((q96) l96Var).d;
            if (bool != null) {
                ((qa6) sa6Var.A).h = bool.booleanValue();
            }
            sa6Var.K0();
            k86 k86Var3 = new k86(k86Var);
            w86 w86Var = l96Var.r;
            if (w86Var != null) {
                k86Var3.c = w86Var.b(sa6Var, k86Var3.c);
            }
            w86 w86Var2 = l96Var.s;
            if (w86Var2 != null) {
                k86Var3.d = w86Var2.b(sa6Var, k86Var3.d);
            }
            sa6Var.w0(l96Var, k86Var3, k86Var2, ta5Var);
            sa6Var.J0();
        }
        picture.endRecording();
        return picture;
    }

    public final q96 e(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        String strReplace = str.replace("\\\n", "").replace("\\A", "\n");
        if (strReplace.length() <= 1 || !strReplace.startsWith("#")) {
            return null;
        }
        String strSubstring = strReplace.substring(1);
        HashMap map = this.c;
        if (strSubstring == null || strSubstring.length() == 0) {
            return null;
        }
        if (strSubstring.equals(((q96) this.a).c)) {
            return this.a;
        }
        if (map.containsKey(strSubstring)) {
            return (q96) map.get(strSubstring);
        }
        q96 q96VarC = c(this.a, strSubstring);
        map.put(strSubstring, q96VarC);
        return q96VarC;
    }
}
