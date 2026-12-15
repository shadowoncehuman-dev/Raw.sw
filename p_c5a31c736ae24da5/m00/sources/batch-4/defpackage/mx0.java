package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mx0 implements Parcelable {
    public static final Parcelable.Creator<mx0> CREATOR = new ia8(9);
    public final nx0 A;
    public final boolean A0;
    public final float B;
    public final CharSequence B0;
    public final float C;
    public final int C0;
    public final float D;
    public final boolean D0;
    public final qx0 E;
    public final boolean E0;
    public final xx0 F;
    public final String F0;
    public final boolean G;
    public final List G0;
    public final boolean H;
    public final float H0;
    public final boolean I;
    public final int I0;
    public final int J;
    public final String J0;
    public final boolean K;
    public int K0;
    public final boolean L;
    public Integer L0;
    public final boolean M;
    public Integer M0;
    public final boolean N;
    public Integer N0;
    public final int O;
    public final Integer O0;
    public float P;
    public boolean Q;
    public int R;
    public int S;
    public final float T;
    public final int U;
    public final float V;
    public final float W;
    public final float X;
    public final int Y;
    public final int Z;
    public final float a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public final int h0;
    public final int i0;
    public final CharSequence j0;
    public int k0;
    public Integer l0;
    public Uri m0;
    public Bitmap.CompressFormat n0;
    public int o0;
    public final int p0;
    public final int q0;
    public final wx0 r0;
    public final boolean s0;
    public final Rect t0;
    public final int u0;
    public final boolean v0;
    public final boolean w0;
    public final boolean x;
    public final boolean x0;
    public final boolean y;
    public final int y0;
    public px0 z;
    public final boolean z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ mx0(px0 px0Var, nx0 nx0Var, float f, float f2, float f3, qx0 qx0Var, xx0 xx0Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, float f4, boolean z7, int i2, int i3, float f5, int i4, float f6, float f7, float f8, int i5, int i6, float f9, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z8, boolean z9, float f10, int i15, String str, int i16, int i17, int i18) {
        boolean z10;
        int iArgb;
        px0 px0Var2 = (i16 & 4) != 0 ? px0.x : px0Var;
        nx0 nx0Var2 = (i16 & 8) != 0 ? nx0.x : nx0Var;
        float fApplyDimension = (i16 & 16) != 0 ? TypedValue.applyDimension(1, 10.0f, Resources.getSystem().getDisplayMetrics()) : f;
        float fApplyDimension2 = (i16 & 32) != 0 ? TypedValue.applyDimension(1, 3.0f, Resources.getSystem().getDisplayMetrics()) : f2;
        float fApplyDimension3 = (i16 & 64) != 0 ? TypedValue.applyDimension(1, 24.0f, Resources.getSystem().getDisplayMetrics()) : f3;
        qx0 qx0Var2 = (i16 & 128) != 0 ? qx0.y : qx0Var;
        xx0 xx0Var2 = (i16 & 256) != 0 ? xx0.x : xx0Var;
        boolean z11 = (i16 & 512) != 0 ? true : z;
        boolean z12 = (i16 & 1024) != 0 ? false : z2;
        boolean z13 = (i16 & 2048) != 0 ? true : z3;
        int iRgb = Color.rgb(153, 51, 153);
        boolean z14 = (i16 & 8192) != 0 ? true : z4;
        boolean z15 = (i16 & 16384) != 0 ? false : z5;
        boolean z16 = (32768 & i16) != 0 ? true : z6;
        int i19 = (131072 & i16) != 0 ? 4 : i;
        float f11 = (262144 & i16) != 0 ? 0.0f : f4;
        boolean z17 = (524288 & i16) != 0 ? false : z7;
        int i20 = (1048576 & i16) != 0 ? 1 : i2;
        int i21 = (2097152 & i16) != 0 ? 1 : i3;
        float fApplyDimension4 = (i16 & 4194304) != 0 ? TypedValue.applyDimension(1, 3.0f, Resources.getSystem().getDisplayMetrics()) : f5;
        int iArgb2 = (i16 & 8388608) != 0 ? Color.argb(170, 255, 255, 255) : i4;
        float fApplyDimension5 = (16777216 & i16) != 0 ? TypedValue.applyDimension(1, 2.0f, Resources.getSystem().getDisplayMetrics()) : f6;
        float fApplyDimension6 = (33554432 & i16) != 0 ? TypedValue.applyDimension(1, 5.0f, Resources.getSystem().getDisplayMetrics()) : f7;
        float fApplyDimension7 = (67108864 & i16) != 0 ? TypedValue.applyDimension(1, 14.0f, Resources.getSystem().getDisplayMetrics()) : f8;
        int i22 = (134217728 & i16) != 0 ? -1 : i5;
        int i23 = (268435456 & i16) != 0 ? -1 : i6;
        float fApplyDimension8 = (536870912 & i16) != 0 ? TypedValue.applyDimension(1, 1.0f, Resources.getSystem().getDisplayMetrics()) : f9;
        int iArgb3 = (i16 & 1073741824) != 0 ? Color.argb(170, 255, 255, 255) : i7;
        if ((i16 & Integer.MIN_VALUE) != 0) {
            z10 = false;
            iArgb = Color.argb(119, 0, 0, 0);
        } else {
            z10 = false;
            iArgb = i8;
        }
        this(true, true, px0Var2, nx0Var2, fApplyDimension, fApplyDimension2, fApplyDimension3, qx0Var2, xx0Var2, z11, z12, z13, iRgb, z14, z15, z16, true, i19, f11, z17, i20, i21, fApplyDimension4, iArgb2, fApplyDimension5, fApplyDimension6, fApplyDimension7, i22, i23, fApplyDimension8, iArgb3, iArgb, (i17 & 1) != 0 ? (int) TypedValue.applyDimension(1, 42.0f, Resources.getSystem().getDisplayMetrics()) : i9, (i17 & 2) != 0 ? (int) TypedValue.applyDimension(1, 42.0f, Resources.getSystem().getDisplayMetrics()) : i10, (i17 & 4) != 0 ? 40 : i11, (i17 & 8) != 0 ? 40 : i12, (i17 & 16) != 0 ? 99999 : i13, (i17 & 32) != 0 ? 99999 : i14, "", 0, null, null, Bitmap.CompressFormat.JPEG, 90, 0, 0, wx0.x, false, null, -1, true, true, false, 90, (i17 & 4194304) != 0 ? z10 : z8, (i17 & 8388608) != 0 ? z10 : z9, null, 0, false, false, null, dr1.x, (i17 & 1073741824) != 0 ? TypedValue.applyDimension(2, 20.0f, Resources.getSystem().getDisplayMetrics()) : f10, (i17 & Integer.MIN_VALUE) != 0 ? -1 : i15, (i18 & 1) != 0 ? "" : str, -1, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx0)) {
            return false;
        }
        mx0 mx0Var = (mx0) obj;
        return this.x == mx0Var.x && this.y == mx0Var.y && this.z == mx0Var.z && this.A == mx0Var.A && Float.compare(this.B, mx0Var.B) == 0 && Float.compare(this.C, mx0Var.C) == 0 && Float.compare(this.D, mx0Var.D) == 0 && this.E == mx0Var.E && this.F == mx0Var.F && this.G == mx0Var.G && this.H == mx0Var.H && this.I == mx0Var.I && this.J == mx0Var.J && this.K == mx0Var.K && this.L == mx0Var.L && this.M == mx0Var.M && this.N == mx0Var.N && this.O == mx0Var.O && Float.compare(this.P, mx0Var.P) == 0 && this.Q == mx0Var.Q && this.R == mx0Var.R && this.S == mx0Var.S && Float.compare(this.T, mx0Var.T) == 0 && this.U == mx0Var.U && Float.compare(this.V, mx0Var.V) == 0 && Float.compare(this.W, mx0Var.W) == 0 && Float.compare(this.X, mx0Var.X) == 0 && this.Y == mx0Var.Y && this.Z == mx0Var.Z && Float.compare(this.a0, mx0Var.a0) == 0 && this.b0 == mx0Var.b0 && this.c0 == mx0Var.c0 && this.d0 == mx0Var.d0 && this.e0 == mx0Var.e0 && this.f0 == mx0Var.f0 && this.g0 == mx0Var.g0 && this.h0 == mx0Var.h0 && this.i0 == mx0Var.i0 && t73.d(this.j0, mx0Var.j0) && this.k0 == mx0Var.k0 && t73.d(this.l0, mx0Var.l0) && t73.d(this.m0, mx0Var.m0) && this.n0 == mx0Var.n0 && this.o0 == mx0Var.o0 && this.p0 == mx0Var.p0 && this.q0 == mx0Var.q0 && this.r0 == mx0Var.r0 && this.s0 == mx0Var.s0 && t73.d(this.t0, mx0Var.t0) && this.u0 == mx0Var.u0 && this.v0 == mx0Var.v0 && this.w0 == mx0Var.w0 && this.x0 == mx0Var.x0 && this.y0 == mx0Var.y0 && this.z0 == mx0Var.z0 && this.A0 == mx0Var.A0 && t73.d(this.B0, mx0Var.B0) && this.C0 == mx0Var.C0 && this.D0 == mx0Var.D0 && this.E0 == mx0Var.E0 && t73.d(this.F0, mx0Var.F0) && t73.d(this.G0, mx0Var.G0) && Float.compare(this.H0, mx0Var.H0) == 0 && this.I0 == mx0Var.I0 && t73.d(this.J0, mx0Var.J0) && this.K0 == mx0Var.K0 && t73.d(this.L0, mx0Var.L0) && t73.d(this.M0, mx0Var.M0) && t73.d(this.N0, mx0Var.N0) && t73.d(this.O0, mx0Var.O0);
    }

    public final int hashCode() {
        int iD = d37.d(this.k0, (this.j0.hashCode() + d37.d(this.i0, d37.d(this.h0, d37.d(this.g0, d37.d(this.f0, d37.d(this.e0, d37.d(this.d0, d37.d(this.c0, d37.d(this.b0, dr0.b(this.a0, d37.d(this.Z, d37.d(this.Y, dr0.b(this.X, dr0.b(this.W, dr0.b(this.V, d37.d(this.U, dr0.b(this.T, d37.d(this.S, d37.d(this.R, bv0.c(dr0.b(this.P, d37.d(this.O, bv0.c(bv0.c(bv0.c(bv0.c(d37.d(this.J, bv0.c(bv0.c(bv0.c((this.F.hashCode() + ((this.E.hashCode() + dr0.b(this.D, dr0.b(this.C, dr0.b(this.B, (this.A.hashCode() + ((this.z.hashCode() + bv0.c(Boolean.hashCode(this.x) * 31, 31, this.y)) * 31)) * 31, 31), 31), 31)) * 31)) * 31, 31, this.G), 31, this.H), 31, this.I), 31), 31, this.K), 31, this.L), 31, this.M), 31, this.N), 31), 31), 31, this.Q), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31);
        Integer num = this.l0;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Uri uri = this.m0;
        int iC = bv0.c((this.r0.hashCode() + d37.d(this.q0, d37.d(this.p0, d37.d(this.o0, (this.n0.hashCode() + ((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31)) * 31, 31), 31), 31)) * 31, 31, this.s0);
        Rect rect = this.t0;
        int iC2 = bv0.c(bv0.c(d37.d(this.y0, bv0.c(bv0.c(bv0.c(d37.d(this.u0, (iC + (rect == null ? 0 : rect.hashCode())) * 31, 31), 31, this.v0), 31, this.w0), 31, this.x0), 31), 31, this.z0), 31, this.A0);
        CharSequence charSequence = this.B0;
        int iC3 = bv0.c(bv0.c(d37.d(this.C0, (iC2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31), 31, this.D0), 31, this.E0);
        String str = this.F0;
        int iHashCode2 = (iC3 + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.G0;
        int iD2 = d37.d(this.I0, dr0.b(this.H0, (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31), 31);
        String str2 = this.J0;
        int iD3 = d37.d(this.K0, (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        Integer num2 = this.L0;
        int iHashCode3 = (iD3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.M0;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.N0;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.O0;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        px0 px0Var = this.z;
        float f = this.P;
        boolean z = this.Q;
        int i = this.R;
        int i2 = this.S;
        int i3 = this.k0;
        Integer num = this.l0;
        Uri uri = this.m0;
        Bitmap.CompressFormat compressFormat = this.n0;
        int i4 = this.o0;
        int i5 = this.K0;
        Integer num2 = this.L0;
        Integer num3 = this.M0;
        Integer num4 = this.N0;
        StringBuilder sb = new StringBuilder("CropImageOptions(imageSourceIncludeGallery=");
        sb.append(this.x);
        sb.append(", imageSourceIncludeCamera=");
        sb.append(this.y);
        sb.append(", cropShape=");
        sb.append(px0Var);
        sb.append(", cornerShape=");
        sb.append(this.A);
        sb.append(", cropCornerRadius=");
        sb.append(this.B);
        sb.append(", snapRadius=");
        sb.append(this.C);
        sb.append(", touchRadius=");
        sb.append(this.D);
        sb.append(", guidelines=");
        sb.append(this.E);
        sb.append(", scaleType=");
        sb.append(this.F);
        sb.append(", showCropOverlay=");
        sb.append(this.G);
        sb.append(", showCropLabel=");
        sb.append(this.H);
        sb.append(", showProgressBar=");
        sb.append(this.I);
        sb.append(", progressBarColor=");
        sb.append(this.J);
        sb.append(", autoZoomEnabled=");
        sb.append(this.K);
        sb.append(", multiTouchEnabled=");
        sb.append(this.L);
        sb.append(", centerMoveEnabled=");
        sb.append(this.M);
        sb.append(", canChangeCropWindow=");
        sb.append(this.N);
        sb.append(", maxZoom=");
        sb.append(this.O);
        sb.append(", initialCropWindowPaddingRatio=");
        sb.append(f);
        sb.append(", fixAspectRatio=");
        sb.append(z);
        sb.append(", aspectRatioX=");
        dr0.r(sb, i, ", aspectRatioY=", i2, ", borderLineThickness=");
        sb.append(this.T);
        sb.append(", borderLineColor=");
        sb.append(this.U);
        sb.append(", borderCornerThickness=");
        sb.append(this.V);
        sb.append(", borderCornerOffset=");
        sb.append(this.W);
        sb.append(", borderCornerLength=");
        sb.append(this.X);
        sb.append(", borderCornerColor=");
        sb.append(this.Y);
        sb.append(", circleCornerFillColorHexValue=");
        sb.append(this.Z);
        sb.append(", guidelinesThickness=");
        sb.append(this.a0);
        sb.append(", guidelinesColor=");
        dr0.r(sb, this.b0, ", backgroundColor=", this.c0, ", minCropWindowWidth=");
        dr0.r(sb, this.d0, ", minCropWindowHeight=", this.e0, ", minCropResultWidth=");
        dr0.r(sb, this.f0, ", minCropResultHeight=", this.g0, ", maxCropResultWidth=");
        dr0.r(sb, this.h0, ", maxCropResultHeight=", this.i0, ", activityTitle=");
        sb.append((Object) this.j0);
        sb.append(", activityMenuIconColor=");
        sb.append(i3);
        sb.append(", activityMenuTextColor=");
        sb.append(num);
        sb.append(", customOutputUri=");
        sb.append(uri);
        sb.append(", outputCompressFormat=");
        sb.append(compressFormat);
        sb.append(", outputCompressQuality=");
        sb.append(i4);
        sb.append(", outputRequestWidth=");
        dr0.r(sb, this.p0, ", outputRequestHeight=", this.q0, ", outputRequestSizeOptions=");
        sb.append(this.r0);
        sb.append(", noOutputImage=");
        sb.append(this.s0);
        sb.append(", initialCropWindowRectangle=");
        sb.append(this.t0);
        sb.append(", initialRotation=");
        sb.append(this.u0);
        sb.append(", allowRotation=");
        sb.append(this.v0);
        sb.append(", allowFlipping=");
        sb.append(this.w0);
        sb.append(", allowCounterRotation=");
        sb.append(this.x0);
        sb.append(", rotationDegrees=");
        sb.append(this.y0);
        sb.append(", flipHorizontally=");
        sb.append(this.z0);
        sb.append(", flipVertically=");
        sb.append(this.A0);
        sb.append(", cropMenuCropButtonTitle=");
        sb.append((Object) this.B0);
        sb.append(", cropMenuCropButtonIcon=");
        sb.append(this.C0);
        sb.append(", skipEditing=");
        sb.append(this.D0);
        sb.append(", showIntentChooser=");
        sb.append(this.E0);
        sb.append(", intentChooserTitle=");
        sb.append(this.F0);
        sb.append(", intentChooserPriorityList=");
        sb.append(this.G0);
        sb.append(", cropperLabelTextSize=");
        sb.append(this.H0);
        sb.append(", cropperLabelTextColor=");
        sb.append(this.I0);
        sb.append(", cropperLabelText=");
        sb.append(this.J0);
        sb.append(", activityBackgroundColor=");
        sb.append(i5);
        sb.append(", toolbarColor=");
        sb.append(num2);
        sb.append(", toolbarTitleColor=");
        sb.append(num3);
        sb.append(", toolbarBackButtonColor=");
        sb.append(num4);
        sb.append(", toolbarTintColor=");
        sb.append(this.O0);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.x ? 1 : 0);
        parcel.writeInt(this.y ? 1 : 0);
        parcel.writeString(this.z.name());
        parcel.writeString(this.A.name());
        parcel.writeFloat(this.B);
        parcel.writeFloat(this.C);
        parcel.writeFloat(this.D);
        parcel.writeString(this.E.name());
        parcel.writeString(this.F.name());
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeInt(this.H ? 1 : 0);
        parcel.writeInt(this.I ? 1 : 0);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K ? 1 : 0);
        parcel.writeInt(this.L ? 1 : 0);
        parcel.writeInt(this.M ? 1 : 0);
        parcel.writeInt(this.N ? 1 : 0);
        parcel.writeInt(this.O);
        parcel.writeFloat(this.P);
        parcel.writeInt(this.Q ? 1 : 0);
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeFloat(this.T);
        parcel.writeInt(this.U);
        parcel.writeFloat(this.V);
        parcel.writeFloat(this.W);
        parcel.writeFloat(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.Z);
        parcel.writeFloat(this.a0);
        parcel.writeInt(this.b0);
        parcel.writeInt(this.c0);
        parcel.writeInt(this.d0);
        parcel.writeInt(this.e0);
        parcel.writeInt(this.f0);
        parcel.writeInt(this.g0);
        parcel.writeInt(this.h0);
        parcel.writeInt(this.i0);
        TextUtils.writeToParcel(this.j0, parcel, i);
        parcel.writeInt(this.k0);
        Integer num = this.l0;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeParcelable(this.m0, i);
        parcel.writeString(this.n0.name());
        parcel.writeInt(this.o0);
        parcel.writeInt(this.p0);
        parcel.writeInt(this.q0);
        parcel.writeString(this.r0.name());
        parcel.writeInt(this.s0 ? 1 : 0);
        parcel.writeParcelable(this.t0, i);
        parcel.writeInt(this.u0);
        parcel.writeInt(this.v0 ? 1 : 0);
        parcel.writeInt(this.w0 ? 1 : 0);
        parcel.writeInt(this.x0 ? 1 : 0);
        parcel.writeInt(this.y0);
        parcel.writeInt(this.z0 ? 1 : 0);
        parcel.writeInt(this.A0 ? 1 : 0);
        TextUtils.writeToParcel(this.B0, parcel, i);
        parcel.writeInt(this.C0);
        parcel.writeInt(this.D0 ? 1 : 0);
        parcel.writeInt(this.E0 ? 1 : 0);
        parcel.writeString(this.F0);
        parcel.writeStringList(this.G0);
        parcel.writeFloat(this.H0);
        parcel.writeInt(this.I0);
        parcel.writeString(this.J0);
        parcel.writeInt(this.K0);
        Integer num2 = this.L0;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.M0;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.N0;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        Integer num5 = this.O0;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num5.intValue());
        }
    }

    public mx0(boolean z, boolean z2, px0 px0Var, nx0 nx0Var, float f, float f2, float f3, qx0 qx0Var, xx0 xx0Var, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, boolean z9, int i2, float f4, boolean z10, int i3, int i4, float f5, int i5, float f6, float f7, float f8, int i6, int i7, float f9, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, Integer num, Uri uri, Bitmap.CompressFormat compressFormat, int i17, int i18, int i19, wx0 wx0Var, boolean z11, Rect rect, int i20, boolean z12, boolean z13, boolean z14, int i21, boolean z15, boolean z16, CharSequence charSequence2, int i22, boolean z17, boolean z18, String str, List list, float f10, int i23, String str2, int i24, Integer num2, Integer num3, Integer num4, Integer num5) {
        px0Var.getClass();
        nx0Var.getClass();
        qx0Var.getClass();
        xx0Var.getClass();
        charSequence.getClass();
        compressFormat.getClass();
        wx0Var.getClass();
        this.x = z;
        this.y = z2;
        this.z = px0Var;
        this.A = nx0Var;
        this.B = f;
        this.C = f2;
        this.D = f3;
        this.E = qx0Var;
        this.F = xx0Var;
        this.G = z3;
        this.H = z4;
        this.I = z5;
        this.J = i;
        this.K = z6;
        this.L = z7;
        this.M = z8;
        this.N = z9;
        this.O = i2;
        this.P = f4;
        this.Q = z10;
        this.R = i3;
        this.S = i4;
        this.T = f5;
        this.U = i5;
        this.V = f6;
        this.W = f7;
        this.X = f8;
        this.Y = i6;
        this.Z = i7;
        this.a0 = f9;
        this.b0 = i8;
        this.c0 = i9;
        this.d0 = i10;
        this.e0 = i11;
        this.f0 = i12;
        this.g0 = i13;
        this.h0 = i14;
        this.i0 = i15;
        this.j0 = charSequence;
        this.k0 = i16;
        this.l0 = num;
        this.m0 = uri;
        this.n0 = compressFormat;
        this.o0 = i17;
        this.p0 = i18;
        this.q0 = i19;
        this.r0 = wx0Var;
        this.s0 = z11;
        this.t0 = rect;
        this.u0 = i20;
        this.v0 = z12;
        this.w0 = z13;
        this.x0 = z14;
        this.y0 = i21;
        this.z0 = z15;
        this.A0 = z16;
        this.B0 = charSequence2;
        this.C0 = i22;
        this.D0 = z17;
        this.E0 = z18;
        this.F0 = str;
        this.G0 = list;
        this.H0 = f10;
        this.I0 = i23;
        this.J0 = str2;
        this.K0 = i24;
        this.L0 = num2;
        this.M0 = num3;
        this.N0 = num4;
        this.O0 = num5;
        if (i2 < 0) {
            p70.s("Cannot set max zoom to a number < 1");
            throw null;
        }
        if (f3 < 0.0f) {
            p70.s("Cannot set touch radius value to a number <= 0 ");
            throw null;
        }
        if (f4 < 0.0f || f4 >= 0.5d) {
            p70.s("Cannot set initial crop window padding value to a number < 0 or >= 0.5");
            throw null;
        }
        if (i3 <= 0) {
            p70.s("Cannot set aspect ratio value to a number less than or equal to 0.");
            throw null;
        }
        if (i4 <= 0) {
            p70.s("Cannot set aspect ratio value to a number less than or equal to 0.");
            throw null;
        }
        if (f5 < 0.0f) {
            p70.s("Cannot set line thickness value to a number less than 0.");
            throw null;
        }
        if (f6 < 0.0f) {
            p70.s("Cannot set corner thickness value to a number less than 0.");
            throw null;
        }
        if (f9 < 0.0f) {
            p70.s("Cannot set guidelines thickness value to a number less than 0.");
            throw null;
        }
        if (i11 < 0) {
            p70.s("Cannot set min crop window height value to a number < 0 ");
            throw null;
        }
        if (i12 < 0) {
            p70.s("Cannot set min crop result width value to a number < 0 ");
            throw null;
        }
        if (i13 < 0) {
            p70.s("Cannot set min crop result height value to a number < 0 ");
            throw null;
        }
        if (i14 < i12) {
            p70.s("Cannot set max crop result width to smaller value than min crop result width");
            throw null;
        }
        if (i15 < i13) {
            p70.s("Cannot set max crop result height to smaller value than min crop result height");
            throw null;
        }
        if (i18 < 0) {
            p70.s("Cannot set request width value to a number < 0 ");
            throw null;
        }
        if (i19 < 0) {
            p70.s("Cannot set request height value to a number < 0 ");
            throw null;
        }
        if (i21 < 0 || i21 > 360) {
            p70.s("Cannot set rotation degrees value to a number < 0 or > 360");
            throw null;
        }
    }
}
