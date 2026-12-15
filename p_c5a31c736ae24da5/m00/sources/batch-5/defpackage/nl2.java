package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nl2 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = sq7.a;
            int i = Integer.parseInt(strGroup, 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008d */
    public final void b(jd4 jd4Var) {
        fd4 fd4Var;
        jd4Var.getClass();
        b33 b33VarJ = e33.j();
        fd4[] fd4VarArr = jd4Var.a;
        int length = fd4VarArr.length;
        int i = 0;
        while (true) {
            fd4 fd4Var2 = null;
            if (i >= length) {
                break;
            }
            fd4 fd4Var3 = fd4VarArr[i];
            if (om0.class.isAssignableFrom(fd4Var3.getClass())) {
                fd4 fd4Var4 = (fd4) om0.class.cast(fd4Var3);
                if (((om0) fd4Var4).c.equals("iTunSMPB")) {
                    fd4Var2 = fd4Var4;
                }
            }
            if (fd4Var2 != null) {
                b33VarJ.c(fd4Var2);
            }
            i++;
        }
        c33 c33VarM = b33VarJ.g().m(0);
        while (c33VarM.hasNext()) {
            if (a(((om0) c33VarM.next()).d)) {
                return;
            }
        }
        b33 b33VarJ2 = e33.j();
        for (fd4 fd4Var5 : fd4VarArr) {
            if (b73.class.isAssignableFrom(fd4Var5.getClass())) {
                fd4Var = (fd4) b73.class.cast(fd4Var5);
                b73 b73Var = (b73) fd4Var;
                if (!(b73Var.b.equals("com.apple.iTunes") && b73Var.c.equals("iTunSMPB"))) {
                    fd4Var = null;
                }
            } else {
                fd4Var = null;
            }
            if (fd4Var != null) {
                b33VarJ2.c(fd4Var);
            }
        }
        c33 c33VarM2 = b33VarJ2.g().m(0);
        while (c33VarM2.hasNext() && !a(((b73) c33VarM2.next()).d)) {
        }
    }
}
