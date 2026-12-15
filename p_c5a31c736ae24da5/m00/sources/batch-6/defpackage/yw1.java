package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import io.sentry.a2;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yw1 {
    public static final vw1 W;
    public static final vw1[][] X;
    public static final vw1[] Y;
    public static final HashMap[] Z;
    public static final HashMap[] a0;
    public static final Set b0;
    public static final HashMap c0;
    public static final Charset d0;
    public static final byte[] e0;
    public static final byte[] f0;
    public static final Pattern g0;
    public static final Pattern h0;
    public static final Pattern i0;
    public String a;
    public FileDescriptor b;
    public AssetManager.AssetInputStream c;
    public int d;
    public final boolean e;
    public final HashMap[] f;
    public final HashSet g;
    public ByteOrder h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public byte[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public uw1 t;
    public boolean u;
    public static final boolean v = Log.isLoggable("ExifInterface", 3);
    public static final List w = Arrays.asList(1, 6, 3, 8);
    public static final List x = Arrays.asList(2, 7, 4, 5);
    public static final int[] y = {8, 8, 8};
    public static final int[] z = {8};
    public static final byte[] A = {-1, -40, -1};
    public static final byte[] B = {102, 116, 121, 112};
    public static final byte[] C = {109, 105, 102, 49};
    public static final byte[] D = {104, 101, 105, 99};
    public static final byte[] E = {97, 118, 105, 102};
    public static final byte[] F = {97, 118, 105, 115};
    public static final byte[] G = {79, 76, 89, 77, 80, 0};
    public static final byte[] H = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] I = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] J = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    public static final byte[] K = {82, 73, 70, 70};
    public static final byte[] L = {87, 69, 66, 80};
    public static final byte[] M = {69, 88, 73, 70};
    public static final byte[] N = {-99, 1, 42};
    public static final byte[] O = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] Q = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] R = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] S = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] T = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] U = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] V = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        vw1[] vw1VarArr = {new vw1("NewSubfileType", 254, 4), new vw1("SubfileType", 255, 4), new vw1("ImageWidth", 256, 3, 4), new vw1("ImageLength", 257, 3, 4), new vw1("BitsPerSample", 258, 3), new vw1("Compression", 259, 3), new vw1("PhotometricInterpretation", 262, 3), new vw1("ImageDescription", 270, 2), new vw1("Make", 271, 2), new vw1("Model", 272, 2), new vw1("StripOffsets", 273, 3, 4), new vw1("Orientation", 274, 3), new vw1("SamplesPerPixel", 277, 3), new vw1("RowsPerStrip", 278, 3, 4), new vw1("StripByteCounts", 279, 3, 4), new vw1("XResolution", 282, 5), new vw1("YResolution", 283, 5), new vw1("PlanarConfiguration", 284, 3), new vw1("ResolutionUnit", 296, 3), new vw1("TransferFunction", 301, 3), new vw1("Software", 305, 2), new vw1("DateTime", 306, 2), new vw1("Artist", 315, 2), new vw1("WhitePoint", 318, 5), new vw1("PrimaryChromaticities", 319, 5), new vw1("SubIFDPointer", 330, 4), new vw1("JPEGInterchangeFormat", 513, 4), new vw1("JPEGInterchangeFormatLength", 514, 4), new vw1("YCbCrCoefficients", 529, 5), new vw1("YCbCrSubSampling", 530, 3), new vw1("YCbCrPositioning", 531, 3), new vw1("ReferenceBlackWhite", 532, 5), new vw1("Copyright", 33432, 2), new vw1("ExifIFDPointer", 34665, 4), new vw1("GPSInfoIFDPointer", 34853, 4), new vw1("SensorTopBorder", 4, 4), new vw1("SensorLeftBorder", 5, 4), new vw1("SensorBottomBorder", 6, 4), new vw1("SensorRightBorder", 7, 4), new vw1("ISO", 23, 3), new vw1("JpgFromRaw", 46, 7), new vw1("Xmp", 700, 1)};
        vw1[] vw1VarArr2 = {new vw1("ExposureTime", 33434, 5), new vw1("FNumber", 33437, 5), new vw1("ExposureProgram", 34850, 3), new vw1("SpectralSensitivity", 34852, 2), new vw1("PhotographicSensitivity", 34855, 3), new vw1("OECF", 34856, 7), new vw1("SensitivityType", 34864, 3), new vw1("StandardOutputSensitivity", 34865, 4), new vw1("RecommendedExposureIndex", 34866, 4), new vw1("ISOSpeed", 34867, 4), new vw1("ISOSpeedLatitudeyyy", 34868, 4), new vw1("ISOSpeedLatitudezzz", 34869, 4), new vw1("ExifVersion", 36864, 2), new vw1("DateTimeOriginal", 36867, 2), new vw1("DateTimeDigitized", 36868, 2), new vw1("OffsetTime", 36880, 2), new vw1("OffsetTimeOriginal", 36881, 2), new vw1("OffsetTimeDigitized", 36882, 2), new vw1("ComponentsConfiguration", 37121, 7), new vw1("CompressedBitsPerPixel", 37122, 5), new vw1("ShutterSpeedValue", 37377, 10), new vw1("ApertureValue", 37378, 5), new vw1("BrightnessValue", 37379, 10), new vw1("ExposureBiasValue", 37380, 10), new vw1("MaxApertureValue", 37381, 5), new vw1("SubjectDistance", 37382, 5), new vw1("MeteringMode", 37383, 3), new vw1("LightSource", 37384, 3), new vw1("Flash", 37385, 3), new vw1("FocalLength", 37386, 5), new vw1("SubjectArea", 37396, 3), new vw1("MakerNote", 37500, 7), new vw1("UserComment", 37510, 7), new vw1("SubSecTime", 37520, 2), new vw1("SubSecTimeOriginal", 37521, 2), new vw1("SubSecTimeDigitized", 37522, 2), new vw1("FlashpixVersion", 40960, 7), new vw1("ColorSpace", 40961, 3), new vw1("PixelXDimension", 40962, 3, 4), new vw1("PixelYDimension", 40963, 3, 4), new vw1("RelatedSoundFile", 40964, 2), new vw1("InteroperabilityIFDPointer", 40965, 4), new vw1("FlashEnergy", 41483, 5), new vw1("SpatialFrequencyResponse", 41484, 7), new vw1("FocalPlaneXResolution", 41486, 5), new vw1("FocalPlaneYResolution", 41487, 5), new vw1("FocalPlaneResolutionUnit", 41488, 3), new vw1("SubjectLocation", 41492, 3), new vw1("ExposureIndex", 41493, 5), new vw1("SensingMethod", 41495, 3), new vw1("FileSource", 41728, 7), new vw1("SceneType", 41729, 7), new vw1("CFAPattern", 41730, 7), new vw1("CustomRendered", 41985, 3), new vw1("ExposureMode", 41986, 3), new vw1("WhiteBalance", 41987, 3), new vw1("DigitalZoomRatio", 41988, 5), new vw1("FocalLengthIn35mmFilm", 41989, 3), new vw1("SceneCaptureType", 41990, 3), new vw1("GainControl", 41991, 3), new vw1("Contrast", 41992, 3), new vw1("Saturation", 41993, 3), new vw1("Sharpness", 41994, 3), new vw1("DeviceSettingDescription", 41995, 7), new vw1("SubjectDistanceRange", 41996, 3), new vw1("ImageUniqueID", 42016, 2), new vw1("CameraOwnerName", 42032, 2), new vw1("BodySerialNumber", 42033, 2), new vw1("LensSpecification", 42034, 5), new vw1("LensMake", 42035, 2), new vw1("LensModel", 42036, 2), new vw1("Gamma", 42240, 5), new vw1("DNGVersion", 50706, 1), new vw1("DefaultCropSize", 50720, 3, 4)};
        vw1[] vw1VarArr3 = {new vw1("GPSVersionID", 0, 1), new vw1("GPSLatitudeRef", 1, 2), new vw1("GPSLatitude", 2, 5, 10), new vw1("GPSLongitudeRef", 3, 2), new vw1("GPSLongitude", 4, 5, 10), new vw1("GPSAltitudeRef", 5, 1), new vw1("GPSAltitude", 6, 5), new vw1("GPSTimeStamp", 7, 5), new vw1("GPSSatellites", 8, 2), new vw1("GPSStatus", 9, 2), new vw1("GPSMeasureMode", 10, 2), new vw1("GPSDOP", 11, 5), new vw1("GPSSpeedRef", 12, 2), new vw1("GPSSpeed", 13, 5), new vw1("GPSTrackRef", 14, 2), new vw1("GPSTrack", 15, 5), new vw1("GPSImgDirectionRef", 16, 2), new vw1("GPSImgDirection", 17, 5), new vw1("GPSMapDatum", 18, 2), new vw1("GPSDestLatitudeRef", 19, 2), new vw1("GPSDestLatitude", 20, 5), new vw1("GPSDestLongitudeRef", 21, 2), new vw1("GPSDestLongitude", 22, 5), new vw1("GPSDestBearingRef", 23, 2), new vw1("GPSDestBearing", 24, 5), new vw1("GPSDestDistanceRef", 25, 2), new vw1("GPSDestDistance", 26, 5), new vw1("GPSProcessingMethod", 27, 7), new vw1("GPSAreaInformation", 28, 7), new vw1("GPSDateStamp", 29, 2), new vw1("GPSDifferential", 30, 3), new vw1("GPSHPositioningError", 31, 5)};
        vw1[] vw1VarArr4 = {new vw1("InteroperabilityIndex", 1, 2)};
        vw1[] vw1VarArr5 = {new vw1("NewSubfileType", 254, 4), new vw1("SubfileType", 255, 4), new vw1("ThumbnailImageWidth", 256, 3, 4), new vw1("ThumbnailImageLength", 257, 3, 4), new vw1("BitsPerSample", 258, 3), new vw1("Compression", 259, 3), new vw1("PhotometricInterpretation", 262, 3), new vw1("ImageDescription", 270, 2), new vw1("Make", 271, 2), new vw1("Model", 272, 2), new vw1("StripOffsets", 273, 3, 4), new vw1("ThumbnailOrientation", 274, 3), new vw1("SamplesPerPixel", 277, 3), new vw1("RowsPerStrip", 278, 3, 4), new vw1("StripByteCounts", 279, 3, 4), new vw1("XResolution", 282, 5), new vw1("YResolution", 283, 5), new vw1("PlanarConfiguration", 284, 3), new vw1("ResolutionUnit", 296, 3), new vw1("TransferFunction", 301, 3), new vw1("Software", 305, 2), new vw1("DateTime", 306, 2), new vw1("Artist", 315, 2), new vw1("WhitePoint", 318, 5), new vw1("PrimaryChromaticities", 319, 5), new vw1("SubIFDPointer", 330, 4), new vw1("JPEGInterchangeFormat", 513, 4), new vw1("JPEGInterchangeFormatLength", 514, 4), new vw1("YCbCrCoefficients", 529, 5), new vw1("YCbCrSubSampling", 530, 3), new vw1("YCbCrPositioning", 531, 3), new vw1("ReferenceBlackWhite", 532, 5), new vw1("Copyright", 33432, 2), new vw1("ExifIFDPointer", 34665, 4), new vw1("GPSInfoIFDPointer", 34853, 4), new vw1("DNGVersion", 50706, 1), new vw1("DefaultCropSize", 50720, 3, 4)};
        W = new vw1("StripOffsets", 273, 3);
        X = new vw1[][]{vw1VarArr, vw1VarArr2, vw1VarArr3, vw1VarArr4, vw1VarArr5, vw1VarArr, new vw1[]{new vw1("ThumbnailImage", 256, 7), new vw1("CameraSettingsIFDPointer", 8224, 4), new vw1("ImageProcessingIFDPointer", 8256, 4)}, new vw1[]{new vw1("PreviewImageStart", 257, 4), new vw1("PreviewImageLength", 258, 4)}, new vw1[]{new vw1("AspectFrame", 4371, 3)}, new vw1[]{new vw1("ColorSpace", 55, 3)}};
        Y = new vw1[]{new vw1("SubIFDPointer", 330, 4), new vw1("ExifIFDPointer", 34665, 4), new vw1("GPSInfoIFDPointer", 34853, 4), new vw1("InteroperabilityIFDPointer", 40965, 4), new vw1("CameraSettingsIFDPointer", 8224, 1), new vw1("ImageProcessingIFDPointer", 8256, 1)};
        Z = new HashMap[10];
        a0 = new HashMap[10];
        b0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        c0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        d0 = charsetForName;
        e0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            vw1[][] vw1VarArr6 = X;
            if (i >= vw1VarArr6.length) {
                HashMap map = c0;
                vw1[] vw1VarArr7 = Y;
                map.put(Integer.valueOf(vw1VarArr7[0].a), 5);
                map.put(Integer.valueOf(vw1VarArr7[1].a), 1);
                map.put(Integer.valueOf(vw1VarArr7[2].a), 2);
                map.put(Integer.valueOf(vw1VarArr7[3].a), 3);
                map.put(Integer.valueOf(vw1VarArr7[4].a), 7);
                map.put(Integer.valueOf(vw1VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                g0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                h0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                i0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            Z[i] = new HashMap();
            a0[i] = new HashMap();
            for (vw1 vw1Var : vw1VarArr6[i]) {
                Z[i].put(Integer.valueOf(vw1Var.a), vw1Var);
                a0[i].put(vw1Var.b, vw1Var);
            }
            i++;
        }
    }

    public yw1(InputStream inputStream) throws IOException {
        vw1[][] vw1VarArr = X;
        this.f = new HashMap[vw1VarArr.length];
        this.g = new HashSet(vw1VarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.e = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                if (v) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.c = null;
                this.b = null;
            }
        } else {
            this.c = null;
            this.b = null;
        }
        v(inputStream);
    }

    public static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d2 / 60.0d) + d;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Pair r(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairR = r(strArrSplit[0]);
            if (((Integer) pairR.first).intValue() == 2) {
                return pairR;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairR2 = r(strArrSplit[i]);
                int iIntValue = (((Integer) pairR2.first).equals(pairR.first) || ((Integer) pairR2.second).equals(pairR.first)) ? ((Integer) pairR.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairR.second).intValue() == -1 || !(((Integer) pairR2.first).equals(pairR.second) || ((Integer) pairR2.second).equals(pairR.second))) ? -1 : ((Integer) pairR.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairR = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairR = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairR;
        }
        if (!str.contains("/")) {
            try {
                long j = Long.parseLong(str);
                if (j < 0 || j > 65535) {
                    return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                }
                return new Pair(3, 4);
            } catch (NumberFormatException unused) {
                try {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                } catch (NumberFormatException unused2) {
                    return new Pair(2, -1);
                }
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder y(sw1 sw1Var) {
        short s = sw1Var.readShort();
        boolean z2 = v;
        if (s == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            a2.m(Integer.toHexString(s), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210 */
    /* JADX WARN: Code duplicated, block: B:103:0x0214 */
    /* JADX WARN: Code duplicated, block: B:108:0x0221 */
    /* JADX WARN: Code duplicated, block: B:109:0x0226 */
    /* JADX WARN: Code duplicated, block: B:110:0x0232 */
    /* JADX WARN: Code duplicated, block: B:112:0x0239 */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 */
    /* JADX WARN: Code duplicated, block: B:119:0x025b */
    /* JADX WARN: Code duplicated, block: B:127:0x0299 */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1 */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0 */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee */
    /* JADX WARN: Code duplicated, block: B:137:0x02f9 */
    /* JADX WARN: Code duplicated, block: B:139:0x0301 */
    /* JADX WARN: Code duplicated, block: B:148:0x032b */
    /* JADX WARN: Code duplicated, block: B:175:0x032e */
    /* JADX WARN: Code duplicated, block: B:71:0x014f */
    /* JADX WARN: Code duplicated, block: B:72:0x0158 */
    /* JADX WARN: Code duplicated, block: B:74:0x0160 */
    /* JADX WARN: Code duplicated, block: B:76:0x0166 */
    /* JADX WARN: Code duplicated, block: B:77:0x017a */
    /* JADX WARN: Code duplicated, block: B:80:0x0181 */
    /* JADX WARN: Code duplicated, block: B:82:0x018b */
    /* JADX WARN: Code duplicated, block: B:83:0x018d */
    /* JADX WARN: Code duplicated, block: B:84:0x0191 */
    /* JADX WARN: Code duplicated, block: B:86:0x0194 */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8 */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb */
    /* JADX WARN: Code duplicated, block: B:95:0x0206 */
    /* JADX WARN: Code duplicated, block: B:97:0x0209 */
    /* JADX WARN: Code duplicated, block: B:99:0x020c */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void A(xw1 xw1Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strG;
        int i3;
        int i4 = ((sw1) xw1Var).y;
        int i5 = ((sw1) xw1Var).B;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.g;
        hashSet2.add(numValueOf);
        short s = xw1Var.readShort();
        boolean z3 = v;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s));
        }
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (true) {
            mapArr = this.f;
            if (s2 >= s) {
                break;
            }
            int unsignedShort2 = xw1Var.readUnsignedShort();
            int unsignedShort3 = xw1Var.readUnsignedShort();
            int i6 = xw1Var.readInt();
            long j6 = ((long) ((sw1) xw1Var).y) + 4;
            short s3 = s;
            vw1 vw1Var = (vw1) Z[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), vw1Var != null ? vw1Var.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (vw1Var != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = U;
                    if (unsignedShort3 < iArr.length) {
                        int i7 = vw1Var.c;
                        if (i7 == 7 || unsignedShort3 == 7 || i7 == unsignedShort3 || (i2 = vw1Var.d) == unsignedShort3 || (((i7 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i7 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i7 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i7;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + T[unsignedShort3] + ") is unexpected for tag: " + vw1Var.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = xw1Var.readInt();
                            if (z3) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.d == 7) {
                                if ("MakerNote".equals(vw1Var.b)) {
                                    this.q = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(vw1Var.b)) {
                                    this.r = i3;
                                    this.s = i6;
                                    uw1 uw1VarF = uw1.f(6, this.h);
                                    uw1 uw1VarC = uw1.c(this.r, this.h);
                                    uw1 uw1VarC2 = uw1.c(this.s, this.h);
                                    mapArr[4].put("Compression", uw1VarF);
                                    mapArr[4].put("JPEGInterchangeFormat", uw1VarC);
                                    mapArr[4].put("JPEGInterchangeFormatLength", uw1VarC2);
                                }
                            }
                            xw1Var.i(i3);
                        } else {
                            j = j3;
                            unsignedShort2 = unsignedShort2;
                            vw1Var = vw1Var;
                        }
                        num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                        if (z3) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) xw1Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = xw1Var.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = xw1Var.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), vw1Var.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3) {
                                        strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strG = strG + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strG);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        xw1Var.i(j5);
                                        A(xw1Var, num.intValue());
                                    } else if (z3) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                xw1Var.i(j);
                            } else {
                                unsignedShort = xw1Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), vw1Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3) {
                                    strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strG = strG + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strG);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3) {
                                    strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strG = strG + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strG);
                                }
                            }
                            xw1Var.i(j);
                        } else {
                            hashSet = hashSet2;
                            j4 = j;
                            int i8 = ((sw1) xw1Var).y + this.p;
                            byte[] bArr = new byte[(int) j2];
                            xw1Var.readFully(bArr);
                            uw1 uw1Var = new uw1(i8, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str = vw1Var.b;
                            map.put(str, uw1Var);
                            if ("DNGVersion".equals(str)) {
                                this.d = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && uw1Var.j(this.h).contains("PENTAX")) || ("Compression".equals(str) && uw1Var.i(this.h) == 65535)) {
                                this.d = 8;
                            }
                            if (((sw1) xw1Var).y != j4) {
                                xw1Var.i(j4);
                            }
                        }
                    } else {
                        xw1Var.i(j);
                        hashSet = hashSet2;
                    }
                    s2 = (short) (s2 + 1);
                    hashSet2 = hashSet;
                    s = s3;
                    z3 = z3;
                }
                j = j6;
                if (z3) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    xw1Var.i(j);
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = xw1Var.readInt();
                        if (z3) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.d == 7) {
                            if ("MakerNote".equals(vw1Var.b)) {
                                this.q = i3;
                            } else if (i != 6) {
                            }
                        }
                        xw1Var.i(i3);
                    } else {
                        j = j3;
                        unsignedShort2 = unsignedShort2;
                        vw1Var = vw1Var;
                    }
                    num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                    if (z3) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) xw1Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = xw1Var.readInt();
                            } else {
                                unsignedShort = xw1Var.readShort();
                            }
                            if (z3) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), vw1Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3) {
                                    strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strG = strG + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strG);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3) {
                                    strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strG = strG + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strG);
                                }
                            }
                            xw1Var.i(j);
                        } else {
                            unsignedShort = xw1Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), vw1Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3) {
                                strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strG = strG + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strG);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3) {
                                strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strG = strG + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strG);
                            }
                        }
                        xw1Var.i(j);
                    } else {
                        hashSet = hashSet2;
                        j4 = j;
                        int i9 = ((sw1) xw1Var).y + this.p;
                        byte[] bArr2 = new byte[(int) j2];
                        xw1Var.readFully(bArr2);
                        uw1 uw1Var2 = new uw1(i9, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str = vw1Var.b;
                        map2.put(str, uw1Var2);
                        if ("DNGVersion".equals(str)) {
                            this.d = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.d = 8;
                        if (((sw1) xw1Var).y != j4) {
                            xw1Var.i(j4);
                        }
                    }
                }
                s2 = (short) (s2 + 1);
                hashSet2 = hashSet;
                s = s3;
                z3 = z3;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                xw1Var.i(j);
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = xw1Var.readInt();
                    if (z3) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.d == 7) {
                        if ("MakerNote".equals(vw1Var.b)) {
                            this.q = i3;
                        } else if (i != 6) {
                        }
                    }
                    xw1Var.i(i3);
                } else {
                    j = j3;
                    unsignedShort2 = unsignedShort2;
                    vw1Var = vw1Var;
                }
                num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                if (z3) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) xw1Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = xw1Var.readInt();
                        } else {
                            unsignedShort = xw1Var.readShort();
                        }
                        if (z3) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), vw1Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3) {
                                strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strG = strG + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strG);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3) {
                                strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strG = strG + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strG);
                            }
                        }
                        xw1Var.i(j);
                    } else {
                        unsignedShort = xw1Var.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), vw1Var.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3) {
                            strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strG = strG + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strG);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3) {
                            strG = dr0.g(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strG = strG + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strG);
                        }
                    }
                    xw1Var.i(j);
                } else {
                    hashSet = hashSet2;
                    j4 = j;
                    int i10 = ((sw1) xw1Var).y + this.p;
                    byte[] bArr3 = new byte[(int) j2];
                    xw1Var.readFully(bArr3);
                    uw1 uw1Var3 = new uw1(i10, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str = vw1Var.b;
                    map3.put(str, uw1Var3);
                    if ("DNGVersion".equals(str)) {
                        this.d = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.d = 8;
                    if (((sw1) xw1Var).y != j4) {
                        xw1Var.i(j4);
                    }
                }
            }
            s2 = (short) (s2 + 1);
            hashSet2 = hashSet;
            s = s3;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        boolean z4 = z3;
        int i11 = xw1Var.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i11)));
        }
        long j7 = i11;
        if (j7 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i11);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i11))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i11);
                return;
            }
            return;
        }
        xw1Var.i(j7);
        if (mapArr[4].isEmpty()) {
            A(xw1Var, 4);
        } else if (mapArr[5].isEmpty()) {
            A(xw1Var, 5);
        }
    }

    public final void B(String str) {
        for (int i = 0; i < X.length; i++) {
            this.f[i].remove(str);
        }
    }

    public final void C(String str, int i, String str2) {
        HashMap[] mapArr = this.f;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (uw1) map.get(str));
        mapArr[i].remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014b */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3 */
    /* JADX WARN: Code duplicated, block: B:87:0x0102 */
    public final void D() throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        FileInputStream fileInputStream;
        Exception e2;
        FileOutputStream fileOutputStream2;
        Throwable th2;
        Exception e3;
        Throwable th3;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        int i = this.d;
        if (i != 4 && i != 13 && i != 14) {
            c82.l("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
            return;
        }
        if (this.b == null && this.a == null) {
            c82.l("ExifInterface does not support saving attributes for the current input.");
            return;
        }
        if (this.i && this.j && !this.k) {
            c82.l("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
            return;
        }
        int i2 = this.o;
        Closeable closeable = null;
        this.n = (i2 == 6 || i2 == 7) ? p() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.a != null) {
                fileInputStream = new FileInputStream(this.a);
            } else {
                Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    vv.l(fileInputStream, fileOutputStream);
                    vv.h(fileInputStream);
                    vv.h(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.a != null) {
                                        fileOutputStream2 = new FileOutputStream(this.a);
                                    } else {
                                        Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(this.b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i3 = this.d;
                                                if (i3 == 4) {
                                                    E(bufferedInputStream, bufferedOutputStream);
                                                } else if (i3 == 13) {
                                                    F(bufferedInputStream, bufferedOutputStream);
                                                } else if (i3 == 14) {
                                                    G(bufferedInputStream, bufferedOutputStream);
                                                }
                                                vv.h(bufferedInputStream);
                                                vv.h(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.n = null;
                                            } catch (Exception e4) {
                                                e2 = e4;
                                                closeable = fileInputStream3;
                                                try {
                                                    try {
                                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                        try {
                                                            if (this.a != null) {
                                                                fileOutputStream3 = new FileOutputStream(this.a);
                                                            } else {
                                                                Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                                                                fileOutputStream3 = new FileOutputStream(this.b);
                                                            }
                                                            fileOutputStream2 = fileOutputStream3;
                                                            vv.l(fileInputStream2, fileOutputStream2);
                                                            vv.h(fileInputStream2);
                                                            vv.h(fileOutputStream2);
                                                            throw new IOException("Failed to save new file", e2);
                                                        } catch (Exception e5) {
                                                            e3 = e5;
                                                            closeable = fileInputStream2;
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e3);
                                                        } catch (Throwable th4) {
                                                            th3 = th4;
                                                            closeable = fileInputStream2;
                                                            vv.h(closeable);
                                                            vv.h(fileOutputStream2);
                                                            throw th3;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th3 = th5;
                                                    }
                                                } catch (Exception e6) {
                                                    e3 = e6;
                                                }
                                            }
                                        } catch (Exception e7) {
                                            e2 = e7;
                                        } catch (Throwable th6) {
                                            th2 = th6;
                                            closeable = bufferedInputStream;
                                            vv.h(closeable);
                                            vv.h(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th2;
                                        }
                                    } catch (Exception e8) {
                                        e2 = e8;
                                        closeable = fileInputStream3;
                                        try {
                                            try {
                                                fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                try {
                                                    if (this.a != null) {
                                                        fileOutputStream3 = new FileOutputStream(this.a);
                                                    } else {
                                                        Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                                                        fileOutputStream3 = new FileOutputStream(this.b);
                                                    }
                                                    fileOutputStream2 = fileOutputStream3;
                                                    vv.l(fileInputStream2, fileOutputStream2);
                                                    vv.h(fileInputStream2);
                                                    vv.h(fileOutputStream2);
                                                    throw new IOException("Failed to save new file", e2);
                                                } catch (Exception e9) {
                                                    e3 = e9;
                                                    closeable = fileInputStream2;
                                                    throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e3);
                                                } catch (Throwable th7) {
                                                    th3 = th7;
                                                    closeable = fileInputStream2;
                                                    vv.h(closeable);
                                                    vv.h(fileOutputStream2);
                                                    throw th3;
                                                }
                                            } catch (Throwable th8) {
                                                th3 = th8;
                                            }
                                        } catch (Exception e10) {
                                            e3 = e10;
                                        }
                                    }
                                } catch (Exception e11) {
                                    e2 = e11;
                                    fileOutputStream2 = null;
                                }
                            } catch (Throwable th9) {
                                th2 = th9;
                            }
                        } catch (Throwable th10) {
                            th2 = th10;
                            vv.h(closeable);
                            vv.h(0);
                            if (0 == 0) {
                                fileCreateTempFile.delete();
                            }
                            throw th2;
                        }
                    } catch (Exception e12) {
                        e2 = e12;
                        fileOutputStream2 = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    closeable = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th11) {
                        th = th11;
                        vv.h(closeable);
                        vv.h(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    closeable = fileInputStream;
                    vv.h(closeable);
                    vv.h(fileOutputStream);
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                fileOutputStream = null;
            } catch (Throwable th13) {
                th = th13;
                fileOutputStream = null;
            }
        } catch (Exception e15) {
            e = e15;
            fileOutputStream = null;
        } catch (Throwable th14) {
            th = th14;
            fileOutputStream = null;
        }
    }

    public final void E(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        byte[] bArr;
        if (v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        sw1 sw1Var = new sw1(bufferedInputStream);
        tw1 tw1Var = new tw1(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (sw1Var.readByte() != -1) {
            c82.l("Invalid marker");
            return;
        }
        tw1Var.e(-1);
        if (sw1Var.readByte() != -40) {
            c82.l("Invalid marker");
            return;
        }
        tw1Var.e(-40);
        tw1Var.e(-1);
        tw1Var.e(-31);
        this.p = M(tw1Var);
        uw1 uw1Var = this.t;
        byte[] bArr2 = f0;
        if (uw1Var != null) {
            tw1Var.write(-1);
            tw1Var.e(-31);
            tw1Var.w(bArr2.length + 2 + this.t.d.length);
            tw1Var.write(bArr2);
            tw1Var.write(this.t.d);
            this.u = true;
        }
        byte[] bArr3 = new byte[4096];
        while (sw1Var.readByte() == -1) {
            byte b = sw1Var.readByte();
            if (b == -39 || b == -38) {
                tw1Var.e(-1);
                tw1Var.e(b);
                vv.l(sw1Var, tw1Var);
                return;
            }
            if (b != -31) {
                tw1Var.e(-1);
                tw1Var.e(b);
                int unsignedShort = sw1Var.readUnsignedShort();
                tw1Var.w(unsignedShort);
                int i = unsignedShort - 2;
                if (i < 0) {
                    c82.l("Invalid length");
                    return;
                }
                while (i > 0) {
                    int i2 = sw1Var.read(bArr3, 0, Math.min(i, 4096));
                    if (i2 < 0) {
                        break;
                    }
                    tw1Var.write(bArr3, 0, i2);
                    i -= i2;
                }
            } else {
                int unsignedShort2 = sw1Var.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    c82.l("Invalid length");
                    return;
                }
                int length2 = bArr2.length;
                byte[] bArr4 = e0;
                if (length >= length2) {
                    bArr = new byte[bArr2.length];
                } else {
                    bArr = length >= bArr4.length ? new byte[bArr4.length] : null;
                }
                if (bArr != null) {
                    sw1Var.readFully(bArr);
                    if (vv.F(bArr, bArr4) || vv.F(bArr, bArr2)) {
                        sw1Var.e(length - bArr.length);
                    }
                }
                tw1Var.e(-1);
                tw1Var.e(b);
                tw1Var.w(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    tw1Var.write(bArr);
                }
                while (length > 0) {
                    int i3 = sw1Var.read(bArr3, 0, Math.min(length, 4096));
                    if (i3 < 0) {
                        break;
                    }
                    tw1Var.write(bArr3, 0, i3);
                    length -= i3;
                }
            }
        }
        c82.l("Invalid marker");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043 */
    /* JADX WARN: Code duplicated, block: B:19:0x0066 */
    /* JADX WARN: Code duplicated, block: B:28:0x007c */
    /* JADX WARN: Code duplicated, block: B:32:0x008d */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 */
    /* JADX WARN: Code duplicated, block: B:43:0x006e */
    /* JADX WARN: Code duplicated, block: B:46:0x0057 */
    /* JADX WARN: Code duplicated, block: B:47:0x0088 */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 */
    /* JADX WARN: Code duplicated, block: B:58:0x0041 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0075 -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: oOooOO00oo0 in pass: RegionMakerVisitor
        ooo0oOOo0o0Oo.oOooOO00oo0: Regions count limit reached at block B:10:0x0041
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
        	at Oo00oo0OoO0o00.O00oOoOoO0oo.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
        */
    public final void F(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = defpackage.yw1.v
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L24:
            sw1 r0 = new sw1
            r0.<init>(r9)
            tw1 r9 = new tw1
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = defpackage.yw1.I
            int r10 = r10.length
            vv.k(r0, r9, r10)
            uw1 r10 = r8.t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.u
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            vv.l(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.i(r3)
            r9.i(r4)
            int r3 = r3 + 4
            vv.k(r0, r9, r3)
            int r3 = r8.p
            if (r3 != 0) goto L6a
            r8.N(r9)
            r1 = r2
        L6a:
            uw1 r3 = r8.t
            if (r3 == 0) goto L41
            boolean r3 = r8.u
            if (r3 != 0) goto L41
            r8.O(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.N(r9)
            int r3 = r3 + 4
            r0.e(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = defpackage.yw1.J
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            uw1 r10 = r8.t
            if (r10 == 0) goto La9
            r8.O(r9)
        La9:
            r0.e(r6)
            goto L75
        Lad:
            r9.i(r3)
            r9.i(r4)
            r9.write(r7)
            vv.k(r0, r9, r6)
            goto L41
        Lba:
            r9.i(r3)
            r9.i(r4)
            int r3 = r3 + 4
            vv.k(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw1.F(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Code duplicated, block: B:116:0x027e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.io.BufferedOutputStream, java.io.OutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.ByteArrayOutputStream] */
    public final void G(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        Throwable th;
        Exception e;
        ?? r1;
        int i;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int iM;
        byte[] bArr;
        boolean z3;
        tw1 tw1Var;
        if (v) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + ((Object) bufferedOutputStream) + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        sw1 sw1Var = new sw1(bufferedInputStream, byteOrder);
        tw1 tw1Var2 = new tw1(bufferedOutputStream, byteOrder);
        byte[] bArr2 = K;
        vv.k(sw1Var, tw1Var2, bArr2.length);
        int i5 = sw1Var.readInt();
        byte[] bArr3 = L;
        sw1Var.e(bArr3.length);
        ?? r7 = 0;
        r7 = 0;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    tw1 tw1Var3 = new tw1(byteArrayOutputStream, byteOrder);
                    int i6 = this.p;
                    try {
                        try {
                            try {
                                try {
                                    if (i6 != 0) {
                                        vv.k(sw1Var, tw1Var3, (i6 - ((bArr2.length + 4) + bArr3.length)) - 8);
                                        sw1Var.e(4);
                                        int i7 = sw1Var.readInt();
                                        if (i7 % 2 != 0) {
                                            i7++;
                                        }
                                        sw1Var.e(i7);
                                        iM = M(tw1Var3);
                                    } else {
                                        byte[] bArr4 = new byte[4];
                                        sw1Var.readFully(bArr4);
                                        byte[] bArr5 = O;
                                        boolean zEquals = Arrays.equals(bArr4, bArr5);
                                        byte[] bArr6 = Q;
                                        byte[] bArr7 = P;
                                        if (!zEquals) {
                                            if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                                                int i8 = sw1Var.readInt();
                                                int i9 = i8 % 2 == 1 ? i8 + 1 : i8;
                                                boolean z4 = true;
                                                byte[] bArr8 = new byte[3];
                                                boolean zEquals2 = Arrays.equals(bArr4, bArr6);
                                                i = -1;
                                                byte[] bArr9 = N;
                                                if (zEquals2) {
                                                    sw1Var.readFully(bArr8);
                                                    byte[] bArr10 = new byte[3];
                                                    sw1Var.readFully(bArr10);
                                                    if (!Arrays.equals(bArr9, bArr10)) {
                                                        throw new IOException("Error checking VP8 signature");
                                                    }
                                                    i3 = sw1Var.readInt();
                                                    i5 = i5;
                                                    i9 -= 10;
                                                    i4 = (i3 >> 16) & 16383;
                                                    i2 = i3 & 16383;
                                                    z2 = false;
                                                } else {
                                                    i5 = i5;
                                                    if (!Arrays.equals(bArr4, bArr7)) {
                                                        i2 = 0;
                                                        i3 = 0;
                                                        z2 = false;
                                                        i4 = 0;
                                                    } else {
                                                        if (sw1Var.readByte() != 47) {
                                                            throw new IOException("Error checking VP8L signature");
                                                        }
                                                        i3 = sw1Var.readInt();
                                                        i2 = (i3 & 16383) + 1;
                                                        i4 = ((i3 & 268419072) >>> 14) + 1;
                                                        if ((i3 & 268435456) == 0) {
                                                            z4 = false;
                                                        }
                                                        i9 -= 5;
                                                        z2 = z4;
                                                    }
                                                }
                                                tw1Var3.write(bArr5);
                                                tw1Var3.i(10);
                                                byte[] bArr11 = new byte[10];
                                                if (z2) {
                                                    bArr11[0] = (byte) (bArr11[0] | 16);
                                                }
                                                bArr11[0] = (byte) (bArr11[0] | 8);
                                                int i10 = i2 - 1;
                                                bufferedOutputStream = byteArrayOutputStream;
                                                int i11 = i4 - 1;
                                                tw1Var2 = tw1Var2;
                                                bArr11[4] = (byte) i10;
                                                bArr11[5] = (byte) (i10 >> 8);
                                                bArr11[6] = (byte) (i10 >> 16);
                                                bArr11[7] = (byte) i11;
                                                bArr11[8] = (byte) (i11 >> 8);
                                                bArr11[9] = (byte) (i11 >> 16);
                                                tw1Var3.write(bArr11);
                                                tw1Var3.write(bArr4);
                                                tw1Var3.i(i8);
                                                if (Arrays.equals(bArr4, bArr6)) {
                                                    tw1Var3.write(bArr8);
                                                    tw1Var3.write(bArr9);
                                                    tw1Var3.i(i3);
                                                } else if (Arrays.equals(bArr4, bArr7)) {
                                                    tw1Var3.write(47);
                                                    tw1Var3.i(i3);
                                                }
                                                vv.k(sw1Var, tw1Var3, i9);
                                                iM = M(tw1Var3);
                                            } else {
                                                iM = -1;
                                            }
                                            vv.k(sw1Var, tw1Var3, (i5 + 8) - sw1Var.y);
                                            tw1Var = tw1Var2;
                                            tw1Var.i(bufferedOutputStream.size() + bArr3.length);
                                            tw1Var.write(bArr3);
                                            if (iM != i) {
                                                this.p = tw1Var.x.size() + iM;
                                            }
                                            r1 = bufferedOutputStream;
                                            try {
                                                r1.writeTo(tw1Var);
                                                vv.l(sw1Var, tw1Var);
                                                vv.h(r1);
                                                return;
                                            } catch (Exception e2) {
                                                e = e2;
                                                r7 = r1;
                                                throw new IOException("Failed to save WebP file", e);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r7 = r1;
                                                vv.h(r7);
                                                throw th;
                                            }
                                        }
                                        int i12 = sw1Var.readInt();
                                        byte[] bArr12 = new byte[i12 % 2 == 1 ? i12 + 1 : i12];
                                        sw1Var.readFully(bArr12);
                                        byte b = (byte) (bArr12[0] | 8);
                                        bArr12[0] = b;
                                        boolean z5 = ((b >> 1) & 1) == 1;
                                        tw1Var3.write(bArr5);
                                        tw1Var3.i(i12);
                                        tw1Var3.write(bArr12);
                                        if (z5) {
                                            byte[] bArr13 = R;
                                            do {
                                                bArr = new byte[4];
                                                sw1Var.readFully(bArr);
                                                int i13 = sw1Var.readInt();
                                                tw1Var3.write(bArr);
                                                tw1Var3.i(i13);
                                                if (i13 % 2 == 1) {
                                                    i13++;
                                                }
                                                vv.k(sw1Var, tw1Var3, i13);
                                            } while (!Arrays.equals(bArr, bArr13));
                                            while (true) {
                                                byte[] bArr14 = new byte[4];
                                                try {
                                                    sw1Var.readFully(bArr14);
                                                    z3 = !Arrays.equals(bArr14, S);
                                                } catch (EOFException unused) {
                                                    z3 = true;
                                                }
                                                if (z3) {
                                                    break;
                                                }
                                                int i14 = sw1Var.readInt();
                                                tw1Var3.write(bArr14);
                                                tw1Var3.i(i14);
                                                if (i14 % 2 == 1) {
                                                    i14++;
                                                }
                                                vv.k(sw1Var, tw1Var3, i14);
                                            }
                                            iM = M(tw1Var3);
                                        } else {
                                            while (true) {
                                                byte[] bArr15 = new byte[4];
                                                sw1Var.readFully(bArr15);
                                                int i15 = sw1Var.readInt();
                                                tw1Var3.write(bArr15);
                                                tw1Var3.i(i15);
                                                if (i15 % 2 == 1) {
                                                    i15++;
                                                }
                                                vv.k(sw1Var, tw1Var3, i15);
                                                if (Arrays.equals(bArr15, bArr6) || (bArr7 != null && Arrays.equals(bArr15, bArr7))) {
                                                    break;
                                                }
                                            }
                                            iM = M(tw1Var3);
                                        }
                                    }
                                    r1.writeTo(tw1Var);
                                    vv.l(sw1Var, tw1Var);
                                    vv.h(r1);
                                    return;
                                } catch (Exception e3) {
                                    e = e3;
                                    r7 = r1;
                                    throw new IOException("Failed to save WebP file", e);
                                } catch (Throwable th3) {
                                    th = th3;
                                    r7 = r1;
                                    vv.h(r7);
                                    throw th;
                                }
                                i = -1;
                                bufferedOutputStream = byteArrayOutputStream;
                                vv.k(sw1Var, tw1Var3, (i5 + 8) - sw1Var.y);
                                tw1Var = tw1Var2;
                                tw1Var.i(bufferedOutputStream.size() + bArr3.length);
                                tw1Var.write(bArr3);
                                if (iM != i) {
                                    this.p = tw1Var.x.size() + iM;
                                }
                                r1 = bufferedOutputStream;
                            } catch (Exception e4) {
                                e = e4;
                                r7 = byteArrayOutputStream;
                                throw new IOException("Failed to save WebP file", e);
                            } catch (Throwable th4) {
                                th = th4;
                                r7 = byteArrayOutputStream;
                                vv.h(r7);
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            r7 = bufferedOutputStream;
                            throw new IOException("Failed to save WebP file", e);
                        } catch (Throwable th5) {
                            th = th5;
                            r7 = bufferedOutputStream;
                            vv.h(r7);
                            throw th;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        r1 = bufferedOutputStream;
                    } catch (Throwable th6) {
                        th = th6;
                        r1 = bufferedOutputStream;
                    }
                } catch (Exception e7) {
                    e = e7;
                    r1 = byteArrayOutputStream;
                } catch (Throwable th7) {
                    th = th7;
                    r1 = byteArrayOutputStream;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02d8 */
    /* JADX WARN: Code duplicated, block: B:141:0x02da */
    /* JADX WARN: Code duplicated, block: B:142:0x02ed */
    /* JADX WARN: Code duplicated, block: B:145:0x02f9 */
    /* JADX WARN: Code duplicated, block: B:148:0x0318 */
    /* JADX WARN: Code duplicated, block: B:150:0x032e */
    /* JADX WARN: Code duplicated, block: B:153:0x033a */
    /* JADX WARN: Code duplicated, block: B:156:0x0382 */
    /* JADX WARN: Code duplicated, block: B:158:0x03a1 */
    /* JADX WARN: Code duplicated, block: B:161:0x03b2 */
    /* JADX WARN: Code duplicated, block: B:164:0x03d1 */
    /* JADX WARN: Code duplicated, block: B:166:0x03e9 */
    /* JADX WARN: Code duplicated, block: B:169:0x03f9 */
    /* JADX WARN: Code duplicated, block: B:171:0x042b */
    /* JADX WARN: Code duplicated, block: B:174:0x043c */
    /* JADX WARN: Code duplicated, block: B:176:0x0453 */
    /* JADX WARN: Code duplicated, block: B:179:0x0464 */
    /* JADX WARN: Code duplicated, block: B:181:0x047b */
    /* JADX WARN: Code duplicated, block: B:182:0x0489 */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x02da, please report this as an issue */
    public final void H(String str, String str2) {
        boolean z2;
        String str3;
        vw1 vw1Var;
        int[] iArr;
        String[] strArrSplit;
        int[] iArr2;
        int i;
        String[] strArrSplit2;
        long[] jArr;
        int i2;
        int i3;
        String[] strArrSplit3;
        ww1[] ww1VarArr;
        int i4;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i5;
        ByteBuffer byteBufferWrap;
        int i6;
        String[] strArrSplit5;
        int length2;
        ww1[] ww1VarArr2;
        int i7;
        ByteBuffer byteBufferWrap2;
        int i8;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i9;
        ByteBuffer byteBufferWrap3;
        int i10;
        ww1 ww1Var;
        long j;
        long j2;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            of7.p("tag shouldn't be null");
            return;
        }
        boolean zEquals = "ISOSpeedRatings".equals(str4);
        boolean z3 = v;
        if (zEquals) {
            if (z3) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        String str5 = "/";
        if (strReplaceAll == null) {
            z2 = z3;
            str3 = "/";
        } else if (!b0.contains(str4) || strReplaceAll.contains("/")) {
            z2 = z3;
            str3 = "/";
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = g0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) {
                boolean zFind = h0.matcher(strReplaceAll).find();
                boolean zFind2 = i0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        } else {
            try {
                double d = Double.parseDouble(strReplaceAll);
                long j3 = 1;
                if (d >= 9.223372036854776E18d || d <= -9.223372036854776E18d) {
                    z2 = z3;
                    str3 = "/";
                    ww1Var = new ww1(d > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
                } else {
                    double dAbs = Math.abs(d);
                    long j4 = 0;
                    long j5 = 1;
                    double d2 = dAbs;
                    long j6 = 0;
                    while (true) {
                        double d3 = d2 % 1.0d;
                        long j7 = (long) (d2 - d3);
                        str3 = str5;
                        j = (j7 * j3) + j6;
                        j2 = (j7 * j4) + j5;
                        d2 = 1.0d / d3;
                        z2 = z3;
                        if (Math.abs(dAbs - (j / j2)) <= 1.0E-8d * dAbs) {
                            break;
                        }
                        z3 = z2;
                        j5 = j4;
                        j4 = j2;
                        j6 = j3;
                        j3 = j;
                        str5 = str3;
                    }
                    if (d < 0.0d) {
                        j = -j;
                    }
                    ww1Var = new ww1(j, j2);
                }
                strReplaceAll = ww1Var.toString();
            } catch (NumberFormatException unused) {
                Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                return;
            }
        }
        boolean zEquals2 = "Xmp".equals(str4);
        int i11 = 12;
        int i12 = 9;
        int i13 = 4;
        HashMap[] mapArr = this.f;
        int i14 = 0;
        if (zEquals2) {
            boolean z4 = mapArr[0].containsKey("Xmp") || mapArr[5].containsKey("Xmp");
            int i15 = this.d;
            char c = i15 != 4 ? (i15 == 9 || i15 == 15 || i15 == 12 || i15 == 13) ? (char) 2 : (char) 1 : (char) 3;
            if ((c == 2 && (this.t != null || !z4)) || (c == 3 && !z4)) {
                this.t = strReplaceAll != null ? uw1.a(strReplaceAll) : null;
                return;
            }
        }
        int i16 = 0;
        while (i16 < X.length) {
            if ((i16 != i13 || this.i) && (vw1Var = (vw1) a0[i16].get(str4)) != null) {
                int i17 = vw1Var.d;
                int i18 = vw1Var.c;
                if (strReplaceAll != null) {
                    Pair pairR = r(strReplaceAll);
                    int i19 = -1;
                    if (i18 == ((Integer) pairR.first).intValue() || i18 == ((Integer) pairR.second).intValue()) {
                        i17 = i18;
                        iArr = U;
                        switch (i17) {
                            case 1:
                                str3 = str3;
                                mapArr[i16].put(str4, uw1.a(strReplaceAll));
                                break;
                            case 2:
                            case 7:
                                str3 = str3;
                                mapArr[i16].put(str4, uw1.b(strReplaceAll));
                                break;
                            case 3:
                                str3 = str3;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i < strArrSplit.length) {
                                    iArr2[i] = Integer.parseInt(strArrSplit[i]);
                                }
                                mapArr[i16].put(str4, uw1.g(iArr2, this.h));
                                break;
                            case 4:
                                str3 = str3;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i2 < strArrSplit2.length) {
                                    jArr[i2] = Long.parseLong(strArrSplit2[i2]);
                                }
                                mapArr[i16].put(str4, uw1.d(jArr, this.h));
                                break;
                            case 5:
                                i3 = -1;
                                str3 = str3;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                ww1VarArr = new ww1[strArrSplit3.length];
                                i4 = i14;
                                while (i4 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i4].split(str3, i3);
                                    ww1VarArr[i4] = new ww1((long) Double.parseDouble(strArrSplit7[i14]), (long) Double.parseDouble(strArrSplit7[1]));
                                    i4++;
                                    i3 = -1;
                                }
                                mapArr[i16].put(str4, uw1.e(ww1VarArr, this.h));
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i17);
                                }
                                break;
                            case 9:
                                int i20 = i12;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i5 < strArrSplit4.length) {
                                    iArr3[i5] = Integer.parseInt(strArrSplit4[i5]);
                                }
                                HashMap map = mapArr[i16];
                                ByteOrder byteOrder = this.h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i20] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i6 < length) {
                                    byteBufferWrap.putInt(iArr3[i6]);
                                }
                                map.put(str4, new uw1(byteBufferWrap.array(), i20, length));
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                ww1VarArr2 = new ww1[length2];
                                i7 = i14;
                                while (i7 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i7].split(str3, i19);
                                    ww1VarArr2[i7] = new ww1((long) Double.parseDouble(strArrSplit8[i14]), (long) Double.parseDouble(strArrSplit8[1]));
                                    i7++;
                                    i12 = i12;
                                    strArrSplit5 = strArrSplit5;
                                    i19 = -1;
                                }
                                HashMap map2 = mapArr[i16];
                                ByteOrder byteOrder2 = this.h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder2);
                                while (i8 < length2) {
                                    ww1 ww1Var2 = ww1VarArr2[i8];
                                    byteBufferWrap2.putInt((int) ww1Var2.a);
                                    byteBufferWrap2.putInt((int) ww1Var2.b);
                                }
                                map2.put(str4, new uw1(byteBufferWrap2.array(), 10, length2));
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i9 < strArrSplit6.length) {
                                    dArr[i9] = Double.parseDouble(strArrSplit6[i9]);
                                }
                                HashMap map3 = mapArr[i16];
                                ByteOrder byteOrder3 = this.h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[i11] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                while (i10 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i10]);
                                }
                                map3.put(str4, new uw1(byteBufferWrap3.array(), i11, length3));
                                break;
                        }
                    } else if (i17 != -1 && (i17 == ((Integer) pairR.first).intValue() || i17 == ((Integer) pairR.second).intValue())) {
                        i14 = i14;
                        iArr = U;
                        switch (i17) {
                            case 1:
                                str3 = str3;
                                mapArr[i16].put(str4, uw1.a(strReplaceAll));
                                break;
                            case 2:
                            case 7:
                                str3 = str3;
                                mapArr[i16].put(str4, uw1.b(strReplaceAll));
                                break;
                            case 3:
                                str3 = str3;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i = i14; i < strArrSplit.length; i++) {
                                    iArr2[i] = Integer.parseInt(strArrSplit[i]);
                                }
                                mapArr[i16].put(str4, uw1.g(iArr2, this.h));
                                break;
                            case 4:
                                str3 = str3;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i2 = i14; i2 < strArrSplit2.length; i2++) {
                                    jArr[i2] = Long.parseLong(strArrSplit2[i2]);
                                }
                                mapArr[i16].put(str4, uw1.d(jArr, this.h));
                                break;
                            case 5:
                                i3 = -1;
                                str3 = str3;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                ww1VarArr = new ww1[strArrSplit3.length];
                                i4 = i14;
                                while (i4 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i4].split(str3, i3);
                                    ww1VarArr[i4] = new ww1((long) Double.parseDouble(strArrSplit9[i14]), (long) Double.parseDouble(strArrSplit9[1]));
                                    i4++;
                                    i3 = -1;
                                }
                                mapArr[i16].put(str4, uw1.e(ww1VarArr, this.h));
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i17);
                                }
                                break;
                            case 9:
                                int i21 = i12;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i5 = i14; i5 < strArrSplit4.length; i5++) {
                                    iArr3[i5] = Integer.parseInt(strArrSplit4[i5]);
                                }
                                HashMap map4 = mapArr[i16];
                                ByteOrder byteOrder4 = this.h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i21] * length]);
                                byteBufferWrap.order(byteOrder4);
                                for (i6 = i14; i6 < length; i6++) {
                                    byteBufferWrap.putInt(iArr3[i6]);
                                }
                                map4.put(str4, new uw1(byteBufferWrap.array(), i21, length));
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                ww1VarArr2 = new ww1[length2];
                                i7 = i14;
                                while (i7 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i7].split(str3, i19);
                                    ww1VarArr2[i7] = new ww1((long) Double.parseDouble(strArrSplit10[i14]), (long) Double.parseDouble(strArrSplit10[1]));
                                    i7++;
                                    i12 = i12;
                                    strArrSplit5 = strArrSplit5;
                                    i19 = -1;
                                }
                                HashMap map5 = mapArr[i16];
                                ByteOrder byteOrder5 = this.h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder5);
                                for (i8 = i14; i8 < length2; i8++) {
                                    ww1 ww1Var3 = ww1VarArr2[i8];
                                    byteBufferWrap2.putInt((int) ww1Var3.a);
                                    byteBufferWrap2.putInt((int) ww1Var3.b);
                                }
                                map5.put(str4, new uw1(byteBufferWrap2.array(), 10, length2));
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i9 = i14; i9 < strArrSplit6.length; i9++) {
                                    dArr[i9] = Double.parseDouble(strArrSplit6[i9]);
                                }
                                HashMap map6 = mapArr[i16];
                                ByteOrder byteOrder6 = this.h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[i11] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                for (i10 = i14; i10 < length3; i10++) {
                                    byteBufferWrap3.putDouble(dArr[i10]);
                                }
                                map6.put(str4, new uw1(byteBufferWrap3.array(), i11, length3));
                                break;
                        }
                    } else if (i18 == 1 || i18 == 7 || i18 == 2) {
                        i17 = i18;
                        iArr = U;
                        switch (i17) {
                            case 1:
                                str3 = str3;
                                mapArr[i16].put(str4, uw1.a(strReplaceAll));
                                break;
                            case 2:
                            case 7:
                                str3 = str3;
                                mapArr[i16].put(str4, uw1.b(strReplaceAll));
                                break;
                            case 3:
                                str3 = str3;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i < strArrSplit.length) {
                                    iArr2[i] = Integer.parseInt(strArrSplit[i]);
                                }
                                mapArr[i16].put(str4, uw1.g(iArr2, this.h));
                                break;
                            case 4:
                                str3 = str3;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i2 < strArrSplit2.length) {
                                    jArr[i2] = Long.parseLong(strArrSplit2[i2]);
                                }
                                mapArr[i16].put(str4, uw1.d(jArr, this.h));
                                break;
                            case 5:
                                i3 = -1;
                                str3 = str3;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                ww1VarArr = new ww1[strArrSplit3.length];
                                i4 = i14;
                                while (i4 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i4].split(str3, i3);
                                    ww1VarArr[i4] = new ww1((long) Double.parseDouble(strArrSplit11[i14]), (long) Double.parseDouble(strArrSplit11[1]));
                                    i4++;
                                    i3 = -1;
                                }
                                mapArr[i16].put(str4, uw1.e(ww1VarArr, this.h));
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i17);
                                }
                                break;
                            case 9:
                                int i22 = i12;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i5 < strArrSplit4.length) {
                                    iArr3[i5] = Integer.parseInt(strArrSplit4[i5]);
                                }
                                HashMap map7 = mapArr[i16];
                                ByteOrder byteOrder7 = this.h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i22] * length]);
                                byteBufferWrap.order(byteOrder7);
                                while (i6 < length) {
                                    byteBufferWrap.putInt(iArr3[i6]);
                                }
                                map7.put(str4, new uw1(byteBufferWrap.array(), i22, length));
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                ww1VarArr2 = new ww1[length2];
                                i7 = i14;
                                while (i7 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i7].split(str3, i19);
                                    ww1VarArr2[i7] = new ww1((long) Double.parseDouble(strArrSplit12[i14]), (long) Double.parseDouble(strArrSplit12[1]));
                                    i7++;
                                    i12 = i12;
                                    strArrSplit5 = strArrSplit5;
                                    i19 = -1;
                                }
                                HashMap map8 = mapArr[i16];
                                ByteOrder byteOrder8 = this.h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder8);
                                while (i8 < length2) {
                                    ww1 ww1Var4 = ww1VarArr2[i8];
                                    byteBufferWrap2.putInt((int) ww1Var4.a);
                                    byteBufferWrap2.putInt((int) ww1Var4.b);
                                }
                                map8.put(str4, new uw1(byteBufferWrap2.array(), 10, length2));
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i9 < strArrSplit6.length) {
                                    dArr[i9] = Double.parseDouble(strArrSplit6[i9]);
                                }
                                HashMap map9 = mapArr[i16];
                                ByteOrder byteOrder9 = this.h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[i11] * length3]);
                                byteBufferWrap3.order(byteOrder9);
                                while (i10 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i10]);
                                }
                                map9.put(str4, new uw1(byteBufferWrap3.array(), i11, length3));
                                break;
                        }
                    } else if (z2) {
                        StringBuilder sbN = bv0.n("Given tag (", str4, ") value didn't match with one of expected formats: ");
                        String[] strArr = T;
                        sbN.append(strArr[i18]);
                        sbN.append(i17 == -1 ? "" : ", " + strArr[i17]);
                        sbN.append(" (guess: ");
                        sbN.append(strArr[((Integer) pairR.first).intValue()]);
                        sbN.append(((Integer) pairR.second).intValue() != -1 ? ", " + strArr[((Integer) pairR.second).intValue()] : "");
                        sbN.append(")");
                        Log.d("ExifInterface", sbN.toString());
                    }
                } else {
                    mapArr[i16].remove(str4);
                }
                i14 = i14;
            } else {
                i14 = i14;
            }
            i16++;
            i14 = i14;
            str3 = str3;
            i11 = 12;
            i12 = 9;
            i13 = 4;
        }
    }

    public final void I(sw1 sw1Var) throws Throwable {
        String str;
        uw1 uw1Var;
        int i;
        HashMap map = this.f[4];
        uw1 uw1Var2 = (uw1) map.get("Compression");
        if (uw1Var2 == null) {
            this.o = 6;
            s(sw1Var, map);
            return;
        }
        int i2 = uw1Var2.i(this.h);
        this.o = i2;
        int i3 = 1;
        if (i2 != 1) {
            if (i2 == 6) {
                s(sw1Var, map);
                return;
            } else if (i2 != 7) {
                return;
            }
        }
        uw1 uw1Var3 = (uw1) map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (uw1Var3 != null) {
            int[] iArr = (int[]) uw1Var3.k(this.h);
            int[] iArr2 = y;
            if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (uw1Var = (uw1) map.get("PhotometricInterpretation")) != null && (((i = uw1Var.i(this.h)) == 1 && Arrays.equals(iArr, z)) || (i == 6 && Arrays.equals(iArr, iArr2))))) {
                uw1 uw1Var4 = (uw1) map.get("StripOffsets");
                uw1 uw1Var5 = (uw1) map.get("StripByteCounts");
                if (uw1Var4 == null || uw1Var5 == null) {
                    return;
                }
                long[] jArrJ = vv.j(uw1Var4.k(this.h));
                long[] jArrJ2 = vv.j(uw1Var5.k(this.h));
                if (jArrJ == null || jArrJ.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrJ2 == null || jArrJ2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrJ.length != jArrJ2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrJ2) {
                    j += j2;
                }
                int i4 = (int) j;
                byte[] bArr = new byte[i4];
                this.k = true;
                this.j = true;
                this.i = true;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (i5 < jArrJ.length) {
                    int i8 = (int) jArrJ[i5];
                    int i9 = (int) jArrJ2[i5];
                    if (i5 < jArrJ.length - i3) {
                        str = str2;
                        if (i8 + i9 != jArrJ[i5 + 1]) {
                            this.k = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i10 = i8 - i6;
                    if (i10 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        sw1Var.e(i10);
                        int i11 = i6 + i10;
                        byte[] bArr2 = new byte[i9];
                        try {
                            sw1Var.readFully(bArr2);
                            i6 = i11 + i9;
                            System.arraycopy(bArr2, 0, bArr, i7, i9);
                            i7 += i9;
                            i5++;
                            str2 = str3;
                            i3 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i9 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i10 + " bytes.");
                        return;
                    }
                }
                this.n = bArr;
                if (this.k) {
                    this.l = (int) jArrJ[0];
                    this.m = i4;
                    return;
                }
                return;
            }
        }
        if (v) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void J(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.f;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = v;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        uw1 uw1Var = (uw1) mapArr[i].get("ImageLength");
        uw1 uw1Var2 = (uw1) mapArr[i].get("ImageWidth");
        uw1 uw1Var3 = (uw1) mapArr[i2].get("ImageLength");
        uw1 uw1Var4 = (uw1) mapArr[i2].get("ImageWidth");
        if (uw1Var == null || uw1Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (uw1Var3 == null || uw1Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i3 = uw1Var.i(this.h);
        int i4 = uw1Var2.i(this.h);
        int i5 = uw1Var3.i(this.h);
        int i6 = uw1Var4.i(this.h);
        if (i3 >= i5 || i4 >= i6) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void K(xw1 xw1Var, int i) throws Throwable {
        uw1 uw1VarF;
        uw1 uw1VarF2;
        HashMap[] mapArr = this.f;
        uw1 uw1Var = (uw1) mapArr[i].get("DefaultCropSize");
        uw1 uw1Var2 = (uw1) mapArr[i].get("SensorTopBorder");
        uw1 uw1Var3 = (uw1) mapArr[i].get("SensorLeftBorder");
        uw1 uw1Var4 = (uw1) mapArr[i].get("SensorBottomBorder");
        uw1 uw1Var5 = (uw1) mapArr[i].get("SensorRightBorder");
        if (uw1Var != null) {
            int i2 = uw1Var.a;
            ByteOrder byteOrder = this.h;
            if (i2 == 5) {
                ww1[] ww1VarArr = (ww1[]) uw1Var.k(byteOrder);
                if (ww1VarArr == null || ww1VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(ww1VarArr));
                    return;
                } else {
                    uw1VarF = uw1.e(new ww1[]{ww1VarArr[0]}, this.h);
                    uw1VarF2 = uw1.e(new ww1[]{ww1VarArr[1]}, this.h);
                }
            } else {
                int[] iArr = (int[]) uw1Var.k(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                uw1VarF = uw1.f(iArr[0], this.h);
                uw1VarF2 = uw1.f(iArr[1], this.h);
            }
            mapArr[i].put("ImageWidth", uw1VarF);
            mapArr[i].put("ImageLength", uw1VarF2);
            return;
        }
        if (uw1Var2 != null && uw1Var3 != null && uw1Var4 != null && uw1Var5 != null) {
            int i3 = uw1Var2.i(this.h);
            int i4 = uw1Var4.i(this.h);
            int i5 = uw1Var5.i(this.h);
            int i6 = uw1Var3.i(this.h);
            if (i4 <= i3 || i5 <= i6) {
                return;
            }
            uw1 uw1VarF3 = uw1.f(i4 - i3, this.h);
            uw1 uw1VarF4 = uw1.f(i5 - i6, this.h);
            mapArr[i].put("ImageLength", uw1VarF3);
            mapArr[i].put("ImageWidth", uw1VarF4);
            return;
        }
        uw1 uw1Var6 = (uw1) mapArr[i].get("ImageLength");
        uw1 uw1Var7 = (uw1) mapArr[i].get("ImageWidth");
        if (uw1Var6 == null || uw1Var7 == null) {
            uw1 uw1Var8 = (uw1) mapArr[i].get("JPEGInterchangeFormat");
            uw1 uw1Var9 = (uw1) mapArr[i].get("JPEGInterchangeFormatLength");
            if (uw1Var8 == null || uw1Var9 == null) {
                return;
            }
            int i7 = uw1Var8.i(this.h);
            int i8 = uw1Var8.i(this.h);
            xw1Var.i(i7);
            byte[] bArr = new byte[i8];
            xw1Var.readFully(bArr);
            g(new sw1(bArr), i7, i);
        }
    }

    public final void L() throws Throwable {
        J(0, 5);
        J(0, 4);
        J(5, 4);
        HashMap[] mapArr = this.f;
        uw1 uw1Var = (uw1) mapArr[1].get("PixelXDimension");
        uw1 uw1Var2 = (uw1) mapArr[1].get("PixelYDimension");
        if (uw1Var != null && uw1Var2 != null) {
            mapArr[0].put("ImageWidth", uw1Var);
            mapArr[0].put("ImageLength", uw1Var2);
        }
        if (mapArr[4].isEmpty() && u(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!u(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        C("ThumbnailOrientation", 0, "Orientation");
        C("ThumbnailImageLength", 0, "ImageLength");
        C("ThumbnailImageWidth", 0, "ImageWidth");
        C("ThumbnailOrientation", 5, "Orientation");
        C("ThumbnailImageLength", 5, "ImageLength");
        C("ThumbnailImageWidth", 5, "ImageWidth");
        C("Orientation", 4, "ThumbnailOrientation");
        C("ImageLength", 4, "ThumbnailImageLength");
        C("ImageWidth", 4, "ThumbnailImageWidth");
    }

    public final int M(tw1 tw1Var) {
        HashMap[] mapArr;
        int i;
        int[] iArr;
        int i2;
        vw1[][] vw1VarArr = X;
        int[] iArr2 = new int[vw1VarArr.length];
        int[] iArr3 = new int[vw1VarArr.length];
        vw1[] vw1VarArr2 = Y;
        for (vw1 vw1Var : vw1VarArr2) {
            B(vw1Var.b);
        }
        if (this.i) {
            if (this.j) {
                B("StripOffsets");
                B("StripByteCounts");
            } else {
                B("JPEGInterchangeFormat");
                B("JPEGInterchangeFormatLength");
            }
        }
        int i3 = 0;
        while (true) {
            int length = vw1VarArr.length;
            mapArr = this.f;
            if (i3 >= length) {
                break;
            }
            Iterator it = mapArr[i3].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i3++;
        }
        if (mapArr[1].isEmpty()) {
            i = 1;
        } else {
            i = 1;
            mapArr[0].put(vw1VarArr2[1].b, uw1.c(0L, this.h));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(vw1VarArr2[2].b, uw1.c(0L, this.h));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[i].put(vw1VarArr2[3].b, uw1.c(0L, this.h));
        }
        int i4 = 4;
        if (this.i) {
            if (this.j) {
                mapArr[4].put("StripOffsets", uw1.f(0, this.h));
                mapArr[4].put("StripByteCounts", uw1.f(this.m, this.h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", uw1.c(0L, this.h));
                mapArr[4].put("JPEGInterchangeFormatLength", uw1.c(this.m, this.h));
            }
        }
        int i5 = 0;
        while (true) {
            int length2 = vw1VarArr.length;
            iArr = U;
            if (i5 >= length2) {
                break;
            }
            Iterator it2 = mapArr[i5].entrySet().iterator();
            int i6 = 0;
            while (it2.hasNext()) {
                uw1 uw1Var = (uw1) ((Map.Entry) it2.next()).getValue();
                uw1Var.getClass();
                int i7 = iArr[uw1Var.a] * uw1Var.b;
                if (i7 > 4) {
                    i6 += i7;
                }
            }
            iArr3[i5] = iArr3[i5] + i6;
            i5++;
        }
        int size = 8;
        for (int i8 = 0; i8 < vw1VarArr.length; i8++) {
            if (!mapArr[i8].isEmpty()) {
                iArr2[i8] = size;
                size = (mapArr[i8].size() * 12) + 6 + iArr3[i8] + size;
            }
        }
        if (this.i) {
            if (this.j) {
                mapArr[4].put("StripOffsets", uw1.f(size, this.h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", uw1.c(size, this.h));
            }
            this.l = size;
            size += this.m;
        }
        if (this.d == 4) {
            size += 8;
        }
        if (v) {
            for (int i9 = 0; i9 < vw1VarArr.length; i9++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i9), Integer.valueOf(iArr2[i9]), Integer.valueOf(mapArr[i9].size()), Integer.valueOf(iArr3[i9]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[i].isEmpty()) {
            mapArr[0].put(vw1VarArr2[i].b, uw1.c(iArr2[i], this.h));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(vw1VarArr2[2].b, uw1.c(iArr2[2], this.h));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[i].put(vw1VarArr2[3].b, uw1.c(iArr2[3], this.h));
        }
        int i10 = this.d;
        if (i10 == 4) {
            if (size > 65535) {
                a66.m(bv0.g("Size of exif data (", size, " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
                return 0;
            }
            tw1Var.w(size);
            tw1Var.write(e0);
        } else if (i10 == 13) {
            tw1Var.i(size);
            tw1Var.i(1700284774);
        } else if (i10 == 14) {
            tw1Var.write(M);
            tw1Var.i(size);
        }
        int size2 = tw1Var.x.size();
        tw1Var.p(this.h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        tw1Var.y = this.h;
        tw1Var.w(42);
        tw1Var.q(8L);
        int i11 = 0;
        while (i11 < vw1VarArr.length) {
            if (mapArr[i11].isEmpty()) {
                i2 = i4;
            } else {
                tw1Var.w(mapArr[i11].size());
                int size3 = (mapArr[i11].size() * 12) + iArr2[i11] + 2 + i4;
                for (Map.Entry entry : mapArr[i11].entrySet()) {
                    int i12 = ((vw1) a0[i11].get(entry.getKey())).a;
                    uw1 uw1Var2 = (uw1) entry.getValue();
                    uw1Var2.getClass();
                    int i13 = uw1Var2.b;
                    int i14 = uw1Var2.a;
                    int i15 = iArr[i14] * i13;
                    tw1Var.w(i12);
                    tw1Var.w(i14);
                    tw1Var.i(i13);
                    if (i15 > 4) {
                        tw1Var.q(size3);
                        size3 += i15;
                    } else {
                        tw1Var.write(uw1Var2.d);
                        if (i15 < 4) {
                            while (i15 < 4) {
                                tw1Var.e(0);
                                i15++;
                            }
                        }
                    }
                    i4 = 4;
                }
                int i16 = i4;
                if (i11 != 0 || mapArr[i16].isEmpty()) {
                    tw1Var.q(0L);
                } else {
                    tw1Var.q(iArr2[i16]);
                }
                Iterator it3 = mapArr[i11].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((uw1) ((Map.Entry) it3.next()).getValue()).d;
                    if (bArr.length > 4) {
                        tw1Var.write(bArr, 0, bArr.length);
                    }
                }
                i2 = 4;
            }
            i11++;
            i4 = i2;
        }
        if (this.i) {
            tw1Var.write(p());
        }
        if (this.d == 14 && size % 2 == i) {
            tw1Var.e(0);
        }
        tw1Var.y = ByteOrder.BIG_ENDIAN;
        return size2;
    }

    public final void N(tw1 tw1Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.p = tw1Var.x.size() + M(new tw1(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        tw1Var.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        tw1Var.i((int) crc32.getValue());
    }

    public final void O(tw1 tw1Var) {
        tw1Var.i(this.t.d.length + 22);
        CRC32 crc32 = new CRC32();
        tw1Var.i(1767135348);
        crc32.update(105);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = J;
        tw1Var.write(bArr);
        crc32.update(bArr);
        tw1Var.write(this.t.d);
        crc32.update(this.t.d);
        tw1Var.i((int) crc32.getValue());
        this.u = true;
    }

    public final void a() {
        String strC = c("DateTimeOriginal");
        HashMap[] mapArr = this.f;
        if (strC != null && c("DateTime") == null) {
            mapArr[0].put("DateTime", uw1.b(strC));
        }
        if (c("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", uw1.c(0L, this.h));
        }
        if (c("ImageLength") == null) {
            mapArr[0].put("ImageLength", uw1.c(0L, this.h));
        }
        if (c("Orientation") == null) {
            mapArr[0].put("Orientation", uw1.c(0L, this.h));
        }
        if (c("LightSource") == null) {
            mapArr[1].put("LightSource", uw1.c(0L, this.h));
        }
    }

    public final String c(String str) {
        if (str == null) {
            of7.p("tag shouldn't be null");
            return null;
        }
        uw1 uw1VarE = e(str);
        if (uw1VarE != null) {
            int i = uw1VarE.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                ww1[] ww1VarArr = (ww1[]) uw1VarE.k(this.h);
                if (ww1VarArr == null || ww1VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(ww1VarArr));
                    return null;
                }
                ww1 ww1Var = ww1VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (ww1Var.a / ww1Var.b));
                ww1 ww1Var2 = ww1VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (ww1Var2.a / ww1Var2.b));
                ww1 ww1Var3 = ww1VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (ww1Var3.a / ww1Var3.b)));
            }
            boolean zContains = b0.contains(str);
            ByteOrder byteOrder = this.h;
            if (!zContains) {
                return uw1VarE.j(byteOrder);
            }
            try {
                return Double.toString(uw1VarE.h(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int d(int i, String str) {
        if (str == null) {
            of7.p("tag shouldn't be null");
            return 0;
        }
        uw1 uw1VarE = e(str);
        if (uw1VarE != null) {
            try {
                return uw1VarE.i(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public final uw1 e(String str) {
        uw1 uw1Var;
        int i;
        uw1 uw1Var2;
        if (str == null) {
            of7.p("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.d) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (uw1Var2 = this.t) != null)) {
            return uw1Var2;
        }
        for (int i2 = 0; i2 < X.length; i2++) {
            uw1 uw1Var3 = (uw1) this.f[i2].get(str);
            if (uw1Var3 != null) {
                return uw1Var3;
            }
        }
        if (!"Xmp".equals(str) || (uw1Var = this.t) == null) {
            return null;
        }
        return uw1Var;
    }

    public final void f(xw1 xw1Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            c82.r("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i == 15 && i3 < 31) {
            c82.r("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new rw1(xw1Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", uw1.f(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", uw1.f(Integer.parseInt(strExtractMetadata3), this.h));
                }
                if (strExtractMetadata2 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata2);
                    if (i4 == 90) {
                        i2 = 6;
                    } else if (i4 != 180) {
                        i2 = i4 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", uw1.f(i2, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    xw1Var.i(i5);
                    byte[] bArr = new byte[6];
                    xw1Var.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, e0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    xw1Var.readFully(bArr2);
                    this.p = i7;
                    z(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata8);
                    int i10 = Integer.parseInt(strExtractMetadata9);
                    long j = i9;
                    xw1Var.i(j);
                    byte[] bArr3 = new byte[i10];
                    xw1Var.readFully(bArr3);
                    this.t = new uw1(j, bArr3, 1, i10);
                    this.u = true;
                }
                if (v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ab */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc */
    /* JADX WARN: Code duplicated, block: B:56:0x014d */
    /* JADX WARN: Code duplicated, block: B:73:0x0154 */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a3. Please report as an issue. */
    public final void g(sw1 sw1Var, int i, int i2) throws Throwable {
        String str;
        String str2;
        boolean z2 = v;
        if (z2) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + sw1Var);
        }
        sw1Var.z = ByteOrder.BIG_ENDIAN;
        byte b = sw1Var.readByte();
        byte b2 = -1;
        if (b != -1) {
            a2.m(Integer.toHexString(b & 255), "Invalid marker: ");
            return;
        }
        if (sw1Var.readByte() != -40) {
            a2.m(Integer.toHexString(b & 255), "Invalid marker: ");
            return;
        }
        int i3 = 2;
        while (true) {
            byte b3 = sw1Var.readByte();
            if (b3 != b2) {
                a2.m(Integer.toHexString(b3 & 255), "Invalid marker:");
                return;
            }
            byte b4 = sw1Var.readByte();
            if (z2) {
                Log.d("ExifInterface", "Found JPEG segment indicator: " + Integer.toHexString(b4 & 255));
            }
            if (b4 == -39 || b4 == -38) {
                sw1Var.z = this.h;
                return;
            }
            int unsignedShort = sw1Var.readUnsignedShort();
            int i4 = unsignedShort - 2;
            int i5 = i3 + 4;
            if (z2) {
                Log.d("ExifInterface", "JPEG segment: " + Integer.toHexString(b4 & 255) + " (length: " + unsignedShort + ")");
            }
            if (i4 < 0) {
                c82.l("Invalid length");
                return;
            }
            if (b4 != -31) {
                HashMap[] mapArr = this.f;
                if (b4 != -2) {
                    switch (b4) {
                        default:
                            switch (b4) {
                                default:
                                    switch (b4) {
                                        default:
                                            switch (b4) {
                                            }
                                        case -55:
                                        case -54:
                                        case -53:
                                            sw1Var.e(1);
                                            HashMap map = mapArr[i2];
                                            if (i2 != 4) {
                                                str = "ImageLength";
                                            } else {
                                                str = "ThumbnailImageLength";
                                            }
                                            map.put(str, uw1.c(sw1Var.readUnsignedShort(), this.h));
                                            HashMap map2 = mapArr[i2];
                                            if (i2 != 4) {
                                                str2 = "ImageWidth";
                                            } else {
                                                str2 = "ThumbnailImageWidth";
                                            }
                                            map2.put(str2, uw1.c(sw1Var.readUnsignedShort(), this.h));
                                            i4 = unsignedShort - 7;
                                            break;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    sw1Var.e(1);
                                    HashMap map3 = mapArr[i2];
                                    if (i2 != 4) {
                                        str = "ImageLength";
                                    } else {
                                        str = "ThumbnailImageLength";
                                    }
                                    map3.put(str, uw1.c(sw1Var.readUnsignedShort(), this.h));
                                    HashMap map4 = mapArr[i2];
                                    if (i2 != 4) {
                                        str2 = "ImageWidth";
                                    } else {
                                        str2 = "ThumbnailImageWidth";
                                    }
                                    map4.put(str2, uw1.c(sw1Var.readUnsignedShort(), this.h));
                                    i4 = unsignedShort - 7;
                                    break;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            sw1Var.e(1);
                            HashMap map5 = mapArr[i2];
                            if (i2 != 4) {
                                str = "ImageLength";
                            } else {
                                str = "ThumbnailImageLength";
                            }
                            map5.put(str, uw1.c(sw1Var.readUnsignedShort(), this.h));
                            HashMap map6 = mapArr[i2];
                            if (i2 != 4) {
                                str2 = "ImageWidth";
                            } else {
                                str2 = "ThumbnailImageWidth";
                            }
                            map6.put(str2, uw1.c(sw1Var.readUnsignedShort(), this.h));
                            i4 = unsignedShort - 7;
                            break;
                    }
                } else {
                    byte[] bArr = new byte[i4];
                    sw1Var.readFully(bArr);
                    if (c("UserComment") == null) {
                        mapArr[1].put("UserComment", uw1.b(new String(bArr, d0)));
                    }
                }
                if (i4 >= 0) {
                    c82.l("Invalid length");
                    return;
                } else {
                    sw1Var.e(i4);
                    i3 = i5 + i4;
                    b2 = -1;
                }
            } else {
                byte[] bArr2 = new byte[i4];
                sw1Var.readFully(bArr2);
                int i6 = i5 + i4;
                byte[] bArr3 = e0;
                if (vv.F(bArr2, bArr3)) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, i4);
                    this.p = i + i5 + bArr3.length;
                    z(bArrCopyOfRange, i2);
                    I(new sw1(bArrCopyOfRange));
                } else {
                    byte[] bArr4 = f0;
                    if (vv.F(bArr2, bArr4)) {
                        int length = i5 + bArr4.length;
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, i4);
                        this.t = new uw1(length, bArrCopyOfRange2, 1, bArrCopyOfRange2.length);
                        this.u = true;
                    }
                    i5 = i6;
                }
                i5 = i6;
            }
            i4 = 0;
            if (i4 >= 0) {
                c82.l("Invalid length");
                return;
            } else {
                sw1Var.e(i4);
                i3 = i5 + i4;
                b2 = -1;
            }
        }
    }

    public final double[] h() {
        String strC = c("GPSLatitude");
        String strC2 = c("GPSLatitudeRef");
        String strC3 = c("GPSLongitude");
        String strC4 = c("GPSLongitudeRef");
        if (strC == null || strC2 == null || strC3 == null || strC4 == null) {
            return null;
        }
        try {
            return new double[]{b(strC, strC2), b(strC3, strC4)};
        } catch (IllegalArgumentException unused) {
            StringBuilder sbO = dr0.o("latValue=", strC, ", latRef=", strC2, ", lngValue=");
            sbO.append(strC3);
            sbO.append(", lngRef=");
            sbO.append(strC4);
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(sbO.toString()));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01a5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.InputStream, sw1] */
    public final int i(BufferedInputStream bufferedInputStream) throws Throwable {
        Throwable th;
        Exception e;
        int i;
        int i2;
        Throwable th2;
        sw1 sw1Var;
        int i3;
        Throwable th3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = A;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    byte b = bArr[i6];
                    ?? sw1Var2 = bytes[i6];
                    if (b != sw1Var2) {
                        ?? r4 = 0;
                        sw1 sw1Var3 = null;
                        sw1 sw1Var4 = null;
                        sw1 sw1Var5 = null;
                        try {
                            try {
                                sw1Var2 = new sw1(bArr);
                                try {
                                    long j2 = sw1Var2.readInt();
                                    byte[] bArr3 = new byte[4];
                                    sw1Var2.readFully(bArr3);
                                    if (Arrays.equals(bArr3, B)) {
                                        if (j2 == 1) {
                                            j2 = sw1Var2.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                            sw1Var2.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            sw1Var2.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        sw1Var2.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, C)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, D)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, E) || Arrays.equals(bArr4, F)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    sw1Var2.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    sw1Var2.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                if (v) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (sw1Var2 != 0) {
                                                                    sw1Var2.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        sw1Var2.close();
                                                        i2 = i;
                                                    }
                                                } else {
                                                    i = 0;
                                                }
                                                sw1Var2.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        sw1Var2.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    i = 0;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r4 = sw1Var2;
                                if (r4 != 0) {
                                    r4.close();
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            i = 0;
                            sw1Var2 = 0;
                        } catch (Throwable th5) {
                            th = th5;
                            if (r4 != 0) {
                                r4.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            sw1Var = new sw1(bArr);
                            try {
                                ByteOrder byteOrderY = y(sw1Var);
                                this.h = byteOrderY;
                                sw1Var.z = byteOrderY;
                                short s = sw1Var.readShort();
                                i3 = (s == 20306 || s == 21330) ? 1 : i;
                                sw1Var.close();
                            } catch (Exception unused2) {
                                if (sw1Var != null) {
                                    sw1Var.close();
                                }
                                i3 = i;
                            } catch (Throwable th6) {
                                th2 = th6;
                                sw1Var5 = sw1Var;
                                if (sw1Var5 != null) {
                                    sw1Var5.close();
                                }
                                throw th2;
                            }
                        } catch (Exception unused3) {
                            sw1Var = null;
                        } catch (Throwable th7) {
                            th2 = th7;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            sw1 sw1Var6 = new sw1(bArr);
                            try {
                                ByteOrder byteOrderY2 = y(sw1Var6);
                                this.h = byteOrderY2;
                                sw1Var6.z = byteOrderY2;
                                i4 = sw1Var6.readShort() != 85 ? i : 1;
                                sw1Var6.close();
                            } catch (Exception unused4) {
                                sw1Var3 = sw1Var6;
                                if (sw1Var3 != null) {
                                    sw1Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th8) {
                                th3 = th8;
                                sw1Var4 = sw1Var6;
                                if (sw1Var4 != null) {
                                    sw1Var4.close();
                                }
                                throw th3;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th9) {
                            th3 = th9;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = I;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = K;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = L;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void j(xw1 xw1Var) throws Throwable {
        int i;
        int i2;
        m(xw1Var);
        HashMap[] mapArr = this.f;
        uw1 uw1Var = (uw1) mapArr[1].get("MakerNote");
        if (uw1Var != null) {
            xw1 xw1Var2 = new xw1(uw1Var.d);
            ((sw1) xw1Var2).z = this.h;
            byte[] bArr = G;
            byte[] bArr2 = new byte[bArr.length];
            xw1Var2.readFully(bArr2);
            xw1Var2.i(0L);
            byte[] bArr3 = H;
            byte[] bArr4 = new byte[bArr3.length];
            xw1Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                xw1Var2.i(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                xw1Var2.i(12L);
            }
            A(xw1Var2, 6);
            uw1 uw1Var2 = (uw1) mapArr[7].get("PreviewImageStart");
            uw1 uw1Var3 = (uw1) mapArr[7].get("PreviewImageLength");
            if (uw1Var2 != null && uw1Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", uw1Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", uw1Var3);
            }
            uw1 uw1Var4 = (uw1) mapArr[8].get("AspectFrame");
            if (uw1Var4 != null) {
                int[] iArr = (int[]) uw1Var4.k(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                uw1 uw1VarF = uw1.f(i5, this.h);
                uw1 uw1VarF2 = uw1.f(i6, this.h);
                mapArr[0].put("ImageWidth", uw1VarF);
                mapArr[0].put("ImageLength", uw1VarF2);
            }
        }
    }

    public final void k(sw1 sw1Var) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + sw1Var);
        }
        sw1Var.z = ByteOrder.BIG_ENDIAN;
        int i = sw1Var.y;
        sw1Var.e(I.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            try {
                if (z2 && z3) {
                    break;
                }
                int i2 = sw1Var.readInt();
                int i3 = sw1Var.readInt();
                int i4 = sw1Var.y;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    break;
                }
                if (i3 == 1700284774 && !z2) {
                    this.p = i6;
                    byte[] bArr = new byte[i2];
                    sw1Var.readFully(bArr);
                    int i7 = sw1Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    z(bArr, 0);
                    L();
                    I(new sw1(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = J;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        sw1Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = sw1Var.y - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            sw1Var.readFully(bArr4);
                            this.t = new uw1(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                sw1Var.e(i5 - sw1Var.y);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
        this.u = z3;
    }

    public final void l(sw1 sw1Var) throws Throwable {
        boolean z2 = v;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + sw1Var);
        }
        sw1Var.e(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        sw1Var.readFully(bArr);
        sw1Var.readFully(bArr2);
        sw1Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        sw1Var.e(i - sw1Var.y);
        sw1Var.readFully(bArr4);
        g(new sw1(bArr4), i, 5);
        sw1Var.e(i3 - sw1Var.y);
        sw1Var.z = ByteOrder.BIG_ENDIAN;
        int i4 = sw1Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = sw1Var.readUnsignedShort();
            int unsignedShort2 = sw1Var.readUnsignedShort();
            if (unsignedShort == W.a) {
                short s = sw1Var.readShort();
                short s2 = sw1Var.readShort();
                uw1 uw1VarF = uw1.f(s, this.h);
                uw1 uw1VarF2 = uw1.f(s2, this.h);
                HashMap[] mapArr = this.f;
                mapArr[0].put("ImageLength", uw1VarF);
                mapArr[0].put("ImageWidth", uw1VarF2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            sw1Var.e(unsignedShort2);
        }
    }

    public final void m(xw1 xw1Var) throws Throwable {
        w(xw1Var);
        A(xw1Var, 0);
        K(xw1Var, 0);
        K(xw1Var, 5);
        K(xw1Var, 4);
        L();
        if (this.d == 8) {
            HashMap[] mapArr = this.f;
            uw1 uw1Var = (uw1) mapArr[1].get("MakerNote");
            if (uw1Var != null) {
                xw1 xw1Var2 = new xw1(uw1Var.d);
                ((sw1) xw1Var2).z = this.h;
                xw1Var2.e(6);
                A(xw1Var2, 9);
                uw1 uw1Var2 = (uw1) mapArr[9].get("ColorSpace");
                if (uw1Var2 != null) {
                    mapArr[1].put("ColorSpace", uw1Var2);
                }
            }
        }
    }

    public final void n(xw1 xw1Var) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + xw1Var);
        }
        m(xw1Var);
        HashMap[] mapArr = this.f;
        uw1 uw1Var = (uw1) mapArr[0].get("JpgFromRaw");
        if (uw1Var != null) {
            g(new sw1(uw1Var.d), (int) uw1Var.c, 5);
        }
        uw1 uw1Var2 = (uw1) mapArr[0].get("ISO");
        uw1 uw1Var3 = (uw1) mapArr[1].get("PhotographicSensitivity");
        if (uw1Var2 == null || uw1Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", uw1Var2);
    }

    public final boolean o(xw1 xw1Var) throws IOException {
        byte[] bArr = e0;
        byte[] bArr2 = new byte[bArr.length];
        xw1Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i2 = ((sw1) xw1Var).x.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.p = bArr.length;
                z(bArrCopyOf2, 0);
                return true;
            }
            i += i2;
            ((sw1) xw1Var).y += i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0076 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final byte[] p() throws Throwable {
        Throwable th;
        FileDescriptor fileDescriptor;
        Exception e;
        byte[] bArr;
        ?? fileInputStream;
        ?? r4 = 0;
        r4 = 0;
        if (this.i) {
            ?? fileInputStream2 = this.n;
            try {
                if (fileInputStream2 != 0) {
                    return fileInputStream2;
                }
                try {
                    fileInputStream2 = this.c;
                    if (fileInputStream2 != 0) {
                        try {
                            if (!fileInputStream2.markSupported()) {
                                Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                                vv.h(fileInputStream2);
                                return null;
                            }
                            fileInputStream2.reset();
                            fileInputStream = fileInputStream2;
                            fileDescriptor = null;
                            fileInputStream2 = fileInputStream;
                            try {
                                sw1 sw1Var = new sw1(fileInputStream2);
                                sw1Var.e(this.l + this.p);
                                bArr = new byte[this.m];
                                sw1Var.readFully(bArr);
                                this.n = bArr;
                                vv.h(fileInputStream2);
                                if (fileDescriptor != null) {
                                    try {
                                        Os.close(fileDescriptor);
                                        return bArr;
                                    } catch (ErrnoException e2) {
                                        Log.e("ExifInterfaceUtils", "Error closing fd.", e2);
                                    }
                                }
                                return bArr;
                            } catch (Exception e3) {
                                e = e3;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileDescriptor = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileDescriptor = null;
                        }
                    } else {
                        if (this.a != null) {
                            fileInputStream = new FileInputStream(this.a);
                            fileDescriptor = null;
                            fileInputStream2 = fileInputStream;
                        } else {
                            FileDescriptor fileDescriptorDup = Os.dup(this.b);
                            try {
                                Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                                fileDescriptor = fileDescriptorDup;
                                fileInputStream2 = new FileInputStream(fileDescriptorDup);
                            } catch (Exception e5) {
                                e = e5;
                                fileDescriptor = fileDescriptorDup;
                                fileInputStream2 = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                fileDescriptor = fileDescriptorDup;
                            }
                        }
                        try {
                            sw1 sw1Var2 = new sw1(fileInputStream2);
                            sw1Var2.e(this.l + this.p);
                            bArr = new byte[this.m];
                            sw1Var2.readFully(bArr);
                            this.n = bArr;
                            vv.h(fileInputStream2);
                            if (fileDescriptor != null) {
                                try {
                                    Os.close(fileDescriptor);
                                    return bArr;
                                } catch (ErrnoException e6) {
                                    Log.e("ExifInterfaceUtils", "Error closing fd.", e6);
                                }
                            }
                            return bArr;
                        } catch (Exception e7) {
                            e = e7;
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    fileInputStream2 = 0;
                    fileDescriptor = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileDescriptor = null;
                }
                Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                vv.h(fileInputStream2);
                if (fileDescriptor != null) {
                    try {
                        Os.close(fileDescriptor);
                    } catch (ErrnoException e9) {
                        Log.e("ExifInterfaceUtils", "Error closing fd.", e9);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
            r4 = fileInputStream2;
            vv.h(r4);
            if (fileDescriptor != null) {
                try {
                    Os.close(fileDescriptor);
                } catch (ErrnoException e10) {
                    Log.e("ExifInterfaceUtils", "Error closing fd.", e10);
                }
            }
            throw th;
        }
        return null;
    }

    public final void q(sw1 sw1Var) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + sw1Var);
        }
        sw1Var.z = ByteOrder.LITTLE_ENDIAN;
        sw1Var.e(K.length);
        int i = sw1Var.readInt() + 8;
        byte[] bArr = L;
        sw1Var.e(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                sw1Var.readFully(bArr2);
                int i2 = sw1Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(M, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    sw1Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = e0;
                    if (vv.F(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.p = i3;
                    z(bArrCopyOfRange, 0);
                    I(new sw1(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                sw1Var.e(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void s(sw1 sw1Var, HashMap map) throws Throwable {
        uw1 uw1Var = (uw1) map.get("JPEGInterchangeFormat");
        uw1 uw1Var2 = (uw1) map.get("JPEGInterchangeFormatLength");
        if (uw1Var == null || uw1Var2 == null) {
            return;
        }
        int i = uw1Var.i(this.h);
        int i2 = uw1Var2.i(this.h);
        if (this.d == 7) {
            i += this.q;
        }
        if (i > 0 && i2 > 0) {
            this.i = true;
            if (this.a == null && this.c == null && this.b == null) {
                byte[] bArr = new byte[i2];
                sw1Var.e(i);
                sw1Var.readFully(bArr);
                this.n = bArr;
            }
            this.l = i;
            this.m = i2;
        }
        if (v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i + ", length: " + i2);
        }
    }

    public final void t(String str) throws Throwable {
        Throwable th;
        boolean z2;
        if (str == null) {
            of7.p("filename cannot be null");
            return;
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    z2 = true;
                } catch (Exception unused) {
                    if (v) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                    z2 = false;
                }
                if (z2) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                v(fileInputStream2);
                vv.h(fileInputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                vv.h(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean u(HashMap map) {
        uw1 uw1Var = (uw1) map.get("ImageLength");
        uw1 uw1Var2 = (uw1) map.get("ImageWidth");
        if (uw1Var == null || uw1Var2 == null) {
            return false;
        }
        return uw1Var.i(this.h) <= 512 && uw1Var2.i(this.h) <= 512;
    }

    public final void v(InputStream inputStream) {
        boolean z2 = v;
        for (int i = 0; i < X.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z2) {
                        x();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e) {
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (z2) {
                    x();
                    return;
                }
                return;
            }
        }
        boolean z3 = this.e;
        if (!z3) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = i(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.d;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            sw1 sw1Var = new sw1(inputStream);
            int i3 = this.d;
            if (i3 == 4) {
                g(sw1Var, 0, 0);
            } else if (i3 == 13) {
                k(sw1Var);
            } else if (i3 == 9) {
                l(sw1Var);
            } else if (i3 == 14) {
                q(sw1Var);
            }
        } else {
            xw1 xw1Var = new xw1(inputStream);
            if (!z3) {
                int i4 = this.d;
                if (i4 == 12 || i4 == 15) {
                    f(xw1Var, i4);
                } else if (i4 == 7) {
                    j(xw1Var);
                } else if (i4 == 10) {
                    n(xw1Var);
                } else {
                    m(xw1Var);
                }
            } else if (!o(xw1Var)) {
                a();
                if (z2) {
                    x();
                    return;
                }
                return;
            }
            xw1Var.i(this.p);
            I(xw1Var);
        }
        a();
        if (z2) {
            x();
        }
    }

    public final void w(xw1 xw1Var) {
        ByteOrder byteOrderY = y(xw1Var);
        this.h = byteOrderY;
        ((sw1) xw1Var).z = byteOrderY;
        int unsignedShort = xw1Var.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            a2.m(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = xw1Var.readInt();
        if (i2 < 8) {
            c82.l(pa3.g(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            xw1Var.e(i3);
        }
    }

    public final void x() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbL = d37.l("The size of tag group[", i, "]: ");
            sbL.append(mapArr[i].size());
            Log.d("ExifInterface", sbL.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                uw1 uw1Var = (uw1) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + uw1Var.toString() + ", tagValue: '" + uw1Var.j(this.h) + "'");
            }
            i++;
        }
    }

    public final void z(byte[] bArr, int i) throws IOException {
        xw1 xw1Var = new xw1(bArr);
        w(xw1Var);
        A(xw1Var, i);
    }

    public yw1(String str) throws Throwable {
        vw1[][] vw1VarArr = X;
        this.f = new HashMap[vw1VarArr.length];
        this.g = new HashSet(vw1VarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            t(str);
        } else {
            of7.p("filename cannot be null");
            throw null;
        }
    }

    public yw1(File file) throws Throwable {
        vw1[][] vw1VarArr = X;
        this.f = new HashMap[vw1VarArr.length];
        this.g = new HashSet(vw1VarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (file != null) {
            t(file.getAbsolutePath());
        } else {
            of7.p("file cannot be null");
            throw null;
        }
    }
}
