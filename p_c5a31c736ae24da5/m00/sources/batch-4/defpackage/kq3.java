package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kq3 {
    public static final /* synthetic */ int a = 0;

    static {
        s33.m("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", new String[]{"android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"});
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return 2L;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return 3L;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return 4L;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return 5L;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return 6L;
            default:
                p70.s(pa3.g(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static e64 b(d64 d64Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        r21 r21Var = new r21(22);
        r21Var.J("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = d64Var.a;
        Bundle bundle = d64Var.I;
        Integer num = d64Var.p;
        Uri uri2 = d64Var.m;
        if (charSequence != null) {
            r21Var.K("android.media.metadata.TITLE", charSequence);
        }
        CharSequence charSequence2 = d64Var.e;
        if (charSequence2 != null) {
            r21Var.K("android.media.metadata.DISPLAY_TITLE", charSequence2);
        }
        CharSequence charSequence3 = d64Var.f;
        if (charSequence3 != null) {
            r21Var.K("android.media.metadata.DISPLAY_SUBTITLE", charSequence3);
        }
        CharSequence charSequence4 = d64Var.g;
        if (charSequence4 != null) {
            r21Var.K("android.media.metadata.DISPLAY_DESCRIPTION", charSequence4);
        }
        CharSequence charSequence5 = d64Var.b;
        if (charSequence5 != null) {
            r21Var.K("android.media.metadata.ARTIST", charSequence5);
        }
        CharSequence charSequence6 = d64Var.c;
        if (charSequence6 != null) {
            r21Var.K("android.media.metadata.ALBUM", charSequence6);
        }
        CharSequence charSequence7 = d64Var.d;
        if (charSequence7 != null) {
            r21Var.K("android.media.metadata.ALBUM_ARTIST", charSequence7);
        }
        Integer num2 = d64Var.t;
        if (num2 != null) {
            r21Var.F("android.media.metadata.YEAR", num2.intValue());
        }
        CharSequence charSequence8 = d64Var.z;
        if (charSequence8 != null) {
            r21Var.K("android.media.metadata.WRITER", charSequence8);
        }
        CharSequence charSequence9 = d64Var.A;
        if (charSequence9 != null) {
            r21Var.K("android.media.metadata.COMPOSER", charSequence9);
        }
        if (uri != null) {
            r21Var.J("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            r21Var.J("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            r21Var.J("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            r21Var.J("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            r21Var.C("android.media.metadata.DISPLAY_ICON", bitmap);
            r21Var.C("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            r21Var.F("android.media.metadata.BT_FOLDER_TYPE", a(num.intValue()));
        }
        if (j == -9223372036854775807L && (l = d64Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        r21Var.F("android.media.metadata.DURATION", j);
        tl5 tl5VarD = d(d64Var.i);
        if (tl5VarD != null) {
            r21Var.I("android.media.metadata.USER_RATING", tl5VarD);
        }
        tl5 tl5VarD2 = d(d64Var.j);
        if (tl5VarD2 != null) {
            r21Var.I("android.media.metadata.RATING", tl5VarD2);
        }
        Integer num3 = d64Var.H;
        if (num3 != null) {
            r21Var.F("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num3.intValue());
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    r21Var.K(str2, (CharSequence) obj);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    r21Var.F(str2, ((Number) obj).longValue());
                }
            }
        }
        return new e64((Bundle) r21Var.x);
    }

    public static sl5 c(tl5 tl5Var) {
        if (tl5Var == null) {
            return null;
        }
        float f = tl5Var.y;
        int i = tl5Var.x;
        switch (i) {
            case 1:
                if (tl5Var.b()) {
                    return new vr2(i == 1 && f == 1.0f);
                }
                return new vr2();
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (tl5Var.b()) {
                    return new oa7(i == 2 && f == 1.0f);
                }
                return new oa7();
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return tl5Var.b() ? new zy6(tl5Var.a(), 3) : new zy6(3);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return tl5Var.b() ? new zy6(tl5Var.a(), 4) : new zy6(4);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return tl5Var.b() ? new zy6(tl5Var.a(), 5) : new zy6(5);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!tl5Var.b()) {
                    return new h25();
                }
                if (i != 6 || !tl5Var.b()) {
                    f = -1.0f;
                }
                return new h25(f);
            default:
                return null;
        }
    }

    public static tl5 d(sl5 sl5Var) {
        if (sl5Var != null) {
            int iE = e(sl5Var);
            if (!sl5Var.b()) {
                switch (iE) {
                    case 1:
                    case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    case ma5.LONG_FIELD_NUMBER /* 4 */:
                    case ma5.STRING_FIELD_NUMBER /* 5 */:
                    case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new tl5(-1.0f, iE);
                    default:
                        return null;
                }
            }
            switch (iE) {
                case 1:
                    return new tl5(((vr2) sl5Var).c ? 1.0f : 0.0f, 1);
                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    return new tl5(((oa7) sl5Var).c ? 1.0f : 0.0f, 2);
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                    return tl5.d(((zy6) sl5Var).c, iE);
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    return tl5.c(((h25) sl5Var).b);
            }
        }
        return null;
    }

    public static int e(sl5 sl5Var) {
        if (sl5Var instanceof vr2) {
            return 1;
        }
        if (sl5Var instanceof oa7) {
            return 2;
        }
        if (!(sl5Var instanceof zy6)) {
            return sl5Var instanceof h25 ? 6 : 0;
        }
        int i = ((zy6) sl5Var).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}
