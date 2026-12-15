package defpackage;

import android.text.SpannableStringBuilder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rz {
    public static final String b;
    public static final String c;
    public static final rz d;
    public static final rz e;
    public final boolean a;

    static {
        b40 b40Var = u87.c;
        b = Character.toString((char) 8206);
        c = Character.toString((char) 8207);
        d = new rz(false);
        e = new rz(true);
    }

    public rz(boolean z) {
        b40 b40Var = u87.a;
        this.a = z;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        qz qzVar = new qz(charSequence);
        qzVar.c = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = qzVar.c;
            if (i4 < qzVar.b && i == 0) {
                CharSequence charSequence2 = qzVar.a;
                char cCharAt = charSequence2.charAt(i4);
                qzVar.d = cCharAt;
                boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                int i5 = qzVar.c;
                if (zIsHighSurrogate) {
                    int iCodePointAt = Character.codePointAt(charSequence2, i5);
                    qzVar.c = Character.charCount(iCodePointAt) + qzVar.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    qzVar.c = i5 + 1;
                    char c2 = qzVar.d;
                    directionality = c2 < 1792 ? qz.e[c2] : Character.getDirectionality(c2);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
        }
        if (i != 0) {
            if (i2 == 0) {
                while (qzVar.c > 0) {
                    switch (qzVar.a()) {
                        case 14:
                        case 15:
                            if (i == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case 17:
                            if (i == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case 18:
                            i3++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i2;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        qz qzVar = new qz(charSequence);
        qzVar.c = qzVar.b;
        int i = 0;
        while (true) {
            int i2 = i;
            while (qzVar.c > 0) {
                byte bA = qzVar.a();
                if (bA == 0) {
                    if (i == 0) {
                        return -1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i == 0) {
                        return 1;
                    }
                    if (i2 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i2 == i) {
                                return -1;
                            }
                            i--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i) {
                                return 1;
                            }
                            i--;
                            break;
                        case 18:
                            i++;
                            break;
                        default:
                            if (i2 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        b40 b40Var = u87.c;
        if (charSequence == null) {
            return null;
        }
        boolean zJ = b40Var.j(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zJ2 = (zJ ? u87.b : u87.a).j(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = c;
        String str4 = b;
        boolean z = this.a;
        if (z || !(zJ2 || a(charSequence) == 1)) {
            str = (!z || (zJ2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zJ != z) {
            spannableStringBuilder.append(zJ ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zJ3 = (zJ ? u87.b : u87.a).j(charSequence.length(), charSequence);
        if (!z && (zJ3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zJ3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
