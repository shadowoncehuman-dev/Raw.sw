package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e08 implements fd4 {
    public final String a;
    public final String b;

    public e08(String str, String str2) {
        this.a = ml6.R(str);
        this.b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(c64 c64Var) {
        String str = this.a;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    b = 0;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    b = 1;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    b = 2;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    b = 3;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    b = 4;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b = 5;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b = 6;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    b = 7;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b = 8;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b = 9;
                }
                break;
        }
        String str2 = this.b;
        switch (b) {
            case 0:
                Integer numS = ml6.S(str2);
                if (numS != null) {
                    c64Var.o = numS;
                }
                break;
            case 1:
                Integer numS2 = ml6.S(str2);
                if (numS2 != null) {
                    c64Var.C = numS2;
                }
                break;
            case 2:
                Integer numS3 = ml6.S(str2);
                if (numS3 != null) {
                    c64Var.n = numS3;
                }
                break;
            case 3:
                c64Var.c = str2;
                break;
            case 4:
                c64Var.D = str2;
                break;
            case 5:
                c64Var.a = str2;
                break;
            case 6:
                c64Var.g = str2;
                break;
            case 7:
                Integer numS4 = ml6.S(str2);
                if (numS4 != null) {
                    c64Var.B = numS4;
                }
                break;
            case 8:
                c64Var.d = str2;
                break;
            case 9:
                c64Var.b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e08.class == obj.getClass()) {
            e08 e08Var = (e08) obj;
            if (this.a.equals(e08Var.a) && this.b.equals(e08Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + dr0.c(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
