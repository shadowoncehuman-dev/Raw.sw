package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ia8 implements Parcelable.Creator {
    public static final ia8 b = new ia8(0);
    public final /* synthetic */ int a;

    public /* synthetic */ ia8(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Bundle bundle;
        Bundle bundle2;
        boolean z5 = false;
        Uri mediaUri = null;
        switch (this.a) {
            case 0:
                char c = 1;
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return ee.A;
                }
                int iA0 = xq7.a0(parcel);
                boolean zI = false;
                hn0 hn0Var = null;
                while (parcel.dataPosition() < iA0) {
                    int i = parcel.readInt();
                    char c2 = (char) i;
                    char c3 = c;
                    if (c2 == c3) {
                        hn0Var = (hn0) xq7.q(parcel, i, hn0.CREATOR);
                    } else if (c2 != 2) {
                        xq7.P(parcel, i);
                    } else {
                        zI = xq7.I(parcel, i);
                    }
                    c = c3;
                }
                xq7.x(parcel, iA0);
                return new ee(hn0Var, zI);
            case 1:
                u6 u6Var = new u6();
                u6Var.x = parcel.readInt();
                return u6Var;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                parcel.getClass();
                return new h7(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                og ogVar = new og(parcel);
                ogVar.x = parcel.readByte() != 0;
                return ogVar;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return new pv(parcel);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return new qv(parcel);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                jw jwVar = new jw();
                jwVar.F = 255;
                jwVar.H = -2;
                jwVar.I = -2;
                jwVar.J = -2;
                jwVar.Q = Boolean.TRUE;
                jwVar.x = parcel.readInt();
                jwVar.y = (Integer) parcel.readSerializable();
                jwVar.z = (Integer) parcel.readSerializable();
                jwVar.A = (Integer) parcel.readSerializable();
                jwVar.B = (Integer) parcel.readSerializable();
                jwVar.C = (Integer) parcel.readSerializable();
                jwVar.D = (Integer) parcel.readSerializable();
                jwVar.E = (Integer) parcel.readSerializable();
                jwVar.F = parcel.readInt();
                jwVar.G = parcel.readString();
                jwVar.H = parcel.readInt();
                jwVar.I = parcel.readInt();
                jwVar.J = parcel.readInt();
                jwVar.L = parcel.readString();
                jwVar.M = parcel.readString();
                jwVar.N = parcel.readInt();
                jwVar.P = (Integer) parcel.readSerializable();
                jwVar.R = (Integer) parcel.readSerializable();
                jwVar.S = (Integer) parcel.readSerializable();
                jwVar.T = (Integer) parcel.readSerializable();
                jwVar.U = (Integer) parcel.readSerializable();
                jwVar.V = (Integer) parcel.readSerializable();
                jwVar.W = (Integer) parcel.readSerializable();
                jwVar.Z = (Integer) parcel.readSerializable();
                jwVar.X = (Integer) parcel.readSerializable();
                jwVar.Y = (Integer) parcel.readSerializable();
                jwVar.Q = (Boolean) parcel.readSerializable();
                jwVar.K = (Locale) parcel.readSerializable();
                jwVar.a0 = (Boolean) parcel.readSerializable();
                jwVar.b0 = (Integer) parcel.readSerializable();
                return jwVar;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return new wa0((dg4) parcel.readParcelable(dg4.class.getClassLoader()), (dg4) parcel.readParcelable(dg4.class.getClassLoader()), (q41) parcel.readParcelable(q41.class.getClassLoader()), (dg4) parcel.readParcelable(dg4.class.getClassLoader()), parcel.readInt());
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                parcel.getClass();
                Uri uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
                Uri uri2 = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
                Exception exc = (Exception) parcel.readSerializable();
                float[] fArrCreateFloatArray = parcel.createFloatArray();
                fArrCreateFloatArray.getClass();
                return new ex0(uri, uri2, exc, fArrCreateFloatArray, (Rect) parcel.readParcelable(Rect.class.getClassLoader()), (Rect) parcel.readParcelable(Rect.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 9:
                parcel.getClass();
                boolean z6 = parcel.readInt() != 0;
                boolean z7 = parcel.readInt() != 0;
                px0 px0VarValueOf = px0.valueOf(parcel.readString());
                nx0 nx0VarValueOf = nx0.valueOf(parcel.readString());
                float f = parcel.readFloat();
                float f2 = parcel.readFloat();
                boolean z8 = false;
                float f3 = parcel.readFloat();
                qx0 qx0VarValueOf = qx0.valueOf(parcel.readString());
                xx0 xx0VarValueOf = xx0.valueOf(parcel.readString());
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                if (parcel.readInt() != 0) {
                    z = true;
                    z2 = true;
                } else {
                    z = true;
                    z2 = false;
                }
                boolean z9 = parcel.readInt() != 0 ? z : false;
                int i2 = parcel.readInt();
                boolean z10 = z;
                if (parcel.readInt() == 0) {
                    z = false;
                }
                boolean z11 = parcel.readInt() != 0 ? z10 : false;
                if (parcel.readInt() != 0) {
                    z5 = z10;
                }
                boolean z12 = parcel.readInt() != 0 ? z10 : false;
                int i3 = parcel.readInt();
                float f4 = parcel.readFloat();
                if (parcel.readInt() != 0) {
                    z5 = z10;
                }
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                float f5 = parcel.readFloat();
                int i6 = parcel.readInt();
                float f6 = parcel.readFloat();
                float f7 = parcel.readFloat();
                float f8 = parcel.readFloat();
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                float f9 = parcel.readFloat();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                int i12 = parcel.readInt();
                int i13 = parcel.readInt();
                int i14 = parcel.readInt();
                int i15 = parcel.readInt();
                int i16 = parcel.readInt();
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                CharSequence charSequence = (CharSequence) creator.createFromParcel(parcel);
                int i17 = parcel.readInt();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Uri uri3 = (Uri) parcel.readParcelable(mx0.class.getClassLoader());
                Bitmap.CompressFormat compressFormatValueOf = Bitmap.CompressFormat.valueOf(parcel.readString());
                Integer num = numValueOf;
                boolean z13 = true;
                int i18 = parcel.readInt();
                int i19 = parcel.readInt();
                int i20 = parcel.readInt();
                wx0 wx0VarValueOf = wx0.valueOf(parcel.readString());
                if (parcel.readInt() == 0) {
                    z13 = false;
                }
                Rect rect = (Rect) parcel.readParcelable(mx0.class.getClassLoader());
                int i21 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z3 = false;
                    z4 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                if (parcel.readInt() == 0) {
                    z13 = z3;
                }
                boolean z14 = parcel.readInt() != 0 ? true : z3;
                int i22 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    z13 = z3;
                }
                boolean z15 = parcel.readInt() != 0 ? true : z3;
                CharSequence charSequence2 = (CharSequence) creator.createFromParcel(parcel);
                boolean z16 = true;
                int i23 = parcel.readInt();
                boolean z17 = parcel.readInt() != 0 ? true : z3;
                if (parcel.readInt() == 0) {
                    z16 = z3;
                }
                return new mx0(z6, z7, px0VarValueOf, nx0VarValueOf, f, f2, f3, qx0VarValueOf, xx0VarValueOf, z8, z2, z9, i2, z, z11, z5, z12, i3, f4, z5, i4, i5, f5, i6, f6, f7, f8, i7, i8, f9, i9, i10, i11, i12, i13, i14, i15, i16, charSequence, i17, num, uri3, compressFormatValueOf, i18, i19, i20, wx0VarValueOf, z13, rect, i21, z4, z13, z14, i22, z13, z15, charSequence2, i23, z17, z16, parcel.readString(), parcel.createStringArrayList(), parcel.readFloat(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            case 10:
                return new yy0(parcel);
            case 11:
                return new q41(parcel.readLong());
            case 12:
                return new rm1(parcel);
            case 13:
                return new qm1(parcel);
            case 14:
                gg2 gg2Var = new gg2();
                gg2Var.x = parcel.readString();
                gg2Var.y = parcel.readInt();
                return gg2Var;
            case 15:
                mg2 mg2Var = new mg2();
                mg2Var.B = null;
                mg2Var.C = new ArrayList();
                mg2Var.D = new ArrayList();
                mg2Var.x = parcel.createStringArrayList();
                mg2Var.y = parcel.createStringArrayList();
                mg2Var.z = (pv[]) parcel.createTypedArray(pv.CREATOR);
                mg2Var.A = parcel.readInt();
                mg2Var.B = parcel.readString();
                mg2Var.C = parcel.createStringArrayList();
                mg2Var.D = parcel.createTypedArrayList(qv.CREATOR);
                mg2Var.E = parcel.createTypedArrayList(gg2.CREATOR);
                return mg2Var;
            case 16:
                return new tg2(parcel);
            case 17:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new v63((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 18:
                yr3 yr3Var = new yr3();
                yr3Var.x = parcel.readInt();
                yr3Var.y = parcel.readInt();
                yr3Var.z = parcel.readInt() == 1;
                return yr3Var;
            case 19:
                oy3 oy3Var = new oy3(parcel);
                oy3Var.x = parcel.readString();
                oy3Var.z = parcel.readFloat();
                oy3Var.A = parcel.readInt() == 1;
                oy3Var.B = parcel.readString();
                oy3Var.C = parcel.readInt();
                oy3Var.D = parcel.readInt();
                return oy3Var;
            case 20:
                e34 e34Var = new e34(parcel);
                e34Var.x = ((Integer) parcel.readValue(e34.class.getClassLoader())).intValue();
                return e34Var;
            case 21:
                return new MediaBrowserCompat.MediaItem(parcel);
            case 22:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle bundleN = sq7.n(mediaDescription.getExtras());
                if (bundleN != null) {
                    bundleN = new Bundle(bundleN);
                }
                if (bundleN != null) {
                    Uri uri4 = (Uri) bundleN.getParcelable("android.support.v4.media.description.MEDIA_URI");
                    if (uri4 == null) {
                        bundle = bundleN;
                    } else if (bundleN.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleN.size() == 2) {
                        bundle = null;
                    } else {
                        bundleN.remove("android.support.v4.media.description.MEDIA_URI");
                        bundleN.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                        bundle = bundleN;
                    }
                    mediaUri = uri4;
                } else {
                    bundle = bundleN;
                }
                if (mediaUri == null) {
                    mediaUri = mediaDescription.getMediaUri();
                }
                g54 g54Var = new g54(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
                g54Var.G = mediaDescription;
                return g54Var;
            case 23:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription2 = (MediaDescription) objCreateFromParcel;
                String strG = e54.g(mediaDescription2);
                CharSequence charSequenceI = e54.i(mediaDescription2);
                CharSequence charSequenceH = e54.h(mediaDescription2);
                CharSequence charSequenceC = e54.c(mediaDescription2);
                Bitmap bitmapE = e54.e(mediaDescription2);
                Uri uriF = e54.f(mediaDescription2);
                Bundle bundleD = e54.d(mediaDescription2);
                if (bundleD != null) {
                    bundleD = e74.F(bundleD);
                }
                Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriA == null) {
                    bundle2 = bundleD;
                } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
                    bundle2 = null;
                } else {
                    bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle2 = bundleD;
                }
                if (uriA == null) {
                    uriA = f54.a(mediaDescription2);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle2, uriA);
                mediaDescriptionCompat.F = mediaDescription2;
                return mediaDescriptionCompat;
            case 24:
                return new e64(parcel);
            case 25:
                return new MediaMetadataCompat(parcel);
            case 26:
                return new b74(parcel);
            case 27:
                return new MediaSessionCompat.QueueItem(parcel);
            case 28:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new c74(token, null);
            default:
                return new MediaSessionCompat.Token(parcel.readParcelable(null));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ee[i];
            case 1:
                return new u6[i];
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return new h7[i];
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return new og[i];
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return new pv[i];
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return new qv[i];
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return new jw[i];
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return new wa0[i];
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return new ex0[i];
            case 9:
                return new mx0[i];
            case 10:
                return new yy0[i];
            case 11:
                return new q41[i];
            case 12:
                return new rm1[i];
            case 13:
                return new qm1[i];
            case 14:
                return new gg2[i];
            case 15:
                return new mg2[i];
            case 16:
                return new tg2[i];
            case 17:
                return new v63[i];
            case 18:
                return new yr3[i];
            case 19:
                return new oy3[i];
            case 20:
                return new e34[i];
            case 21:
                return new MediaBrowserCompat.MediaItem[i];
            case 22:
                return new g54[i];
            case 23:
                return new MediaDescriptionCompat[i];
            case 24:
                return new e64[i];
            case 25:
                return new MediaMetadataCompat[i];
            case 26:
                return new b74[i];
            case 27:
                return new MediaSessionCompat.QueueItem[i];
            case 28:
                return new c74[i];
            default:
                return new MediaSessionCompat.Token[i];
        }
    }
}
