package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.horcrux.svg.SvgPackage;
import com.razorpay.rn.RazorpayPackage;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.worklets.WorkletsPackage;
import com.testranker.android.MainApplication;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.interfaces.constants.ConstantsInterface;
import expo.modules.kotlin.ExpoBridgeModule;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.notifications.notifications.background.ExpoBackgroundNotificationTasksModule;
import expo.modules.notifications.service.ExpoFirebaseMessagingService;
import expo.modules.video.FullscreenPlayerActivity;
import expo.modules.video.player.VideoPlayer;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class jd implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ jd(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public final Object invoke() throws NoSuchAlgorithmException, SignatureException, PackageManager.NameNotFoundException, x12, IOException, InvalidKeyException, CertificateException, NoSuchProviderException {
        hh7 hh7VarA;
        ge3 ge3Var;
        PackageInfo packageInfo;
        gj gjVar;
        String languageTag;
        io7 io7Var;
        Object obj;
        Object z46Var;
        String string;
        xi2 xi2Var;
        mh mhVarU0;
        nt0 nt0Var;
        int i = this.x;
        String string2 = null;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                kd kdVar = (kd) obj2;
                ih7 ih7Var = kdVar.b;
                lh7 lh7Var = kdVar.a;
                return (ih7Var == null || (hh7VarA = ih7Var.a(lh7Var)) == null) ? kh7.a.a(lh7Var) : hh7VarA;
            case 1:
                wi wiVar = (wi) obj2;
                Object obj3 = ((LinkedHashMap) wiVar.getAppContext().j.z).get(ConstantsInterface.class);
                if (!(obj3 instanceof ConstantsInterface)) {
                    obj3 = null;
                }
                ConstantsInterface constantsInterface = (ConstantsInterface) obj3;
                ReactApplicationContext reactApplicationContextB = wiVar.b();
                Map constants = constantsInterface != null ? constantsInterface.getConstants() : null;
                if (constants != null && (obj = constants.get("manifest")) != null) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        Log.d("ExpoAppMetrics", "Manifest value is not a String");
                        ge3Var = null;
                    } else {
                        try {
                            rc3 rc3Var = sc3.d;
                            rc3Var.getClass();
                            md3 md3Var = (md3) rc3Var.b(qd3.a, str);
                            z46Var = md3Var instanceof ge3 ? (ge3) md3Var : null;
                        } catch (Throwable th) {
                            z46Var = new z46(th);
                        }
                        Throwable thA = a56.a(z46Var);
                        if (thA != null) {
                            Log.d("ExpoAppMetrics", "Failed to parse manifest", thA);
                        }
                        if (z46Var instanceof z46) {
                            z46Var = null;
                        }
                        ge3Var = (ge3) z46Var;
                    }
                    break;
                } else {
                    Log.d("ExpoAppMetrics", "Manifest is null in ConstantsInterface");
                    ge3Var = null;
                }
                if (ge3Var == null) {
                    return null;
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    packageInfo = o5.z(reactApplicationContextB.getPackageManager(), reactApplicationContextB.getPackageName(), o5.f());
                    packageInfo.getClass();
                } else {
                    packageInfo = reactApplicationContextB.getPackageManager().getPackageInfo(reactApplicationContextB.getPackageName(), 0);
                    packageInfo.getClass();
                }
                String string3 = reactApplicationContextB.getApplicationInfo().loadLabel(reactApplicationContextB.getPackageManager()).toString();
                String packageName = reactApplicationContextB.getPackageName();
                packageName.getClass();
                String str2 = packageInfo.versionName;
                String strValueOf = i2 >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
                WeakReference weakReference = yh7.d;
                if (weakReference == null || (io7Var = (io7) weakReference.get()) == null) {
                    gjVar = new gj(null, null, null);
                } else {
                    UUID uuidW = io7Var.w();
                    if (!t73.d(uuidW, io7Var.u()) && uuidW != null) {
                        string2 = uuidW.toString();
                    }
                    gjVar = new gj(string2, io7Var.getRequestHeaders(), io7Var.n());
                }
                gj gjVar2 = gjVar;
                Locale locale = Locale.getDefault();
                locale.getClass();
                if (i2 >= 26) {
                    languageTag = a.k(locale).toLanguageTag();
                    languageTag.getClass();
                } else {
                    languageTag = new Locale.Builder().setLanguage(locale.getLanguage()).setRegion(locale.getCountry()).setVariant(locale.getVariant()).setScript(locale.getScript()).build().toLanguageTag();
                    languageTag.getClass();
                }
                String str3 = languageTag;
                String str4 = Build.VERSION.RELEASE;
                String str5 = Build.MANUFACTURER;
                String strI = Build.MODEL;
                strI.getClass();
                str5.getClass();
                if (!u17.h0(strI, str5, false)) {
                    strI = bv0.i(str5, " ", strI);
                }
                return new fi(string3, packageName, str2, strValueOf, gjVar2, null, str3, "Android", str4, strI, Build.DEVICE, "58.0.13", "0.88.0", "58.0.13");
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return AppearanceModule.b((AppearanceModule) obj2);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ua1.p((Object[]) obj2);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ReactApplicationContext reactApplicationContextF = ((no) obj2).x.b.f();
                Object systemService = reactApplicationContextF != null ? reactApplicationContextF.getSystemService("audio") : null;
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    return audioManager;
                }
                throw new x12("Failed to get AudioFocusManager service", null);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                AudioPlayer audioPlayer = (AudioPlayer) obj2;
                String str6 = AudioPlayer.X;
                pj2 pj2Var = ((BaseAudioPlayer) audioPlayer).J;
                if (pj2Var != null) {
                    pj2Var.invoke();
                } else {
                    ((wx1) ((ExoPlayer) ((SharedRef) audioPlayer).z)).S(true);
                }
                return Unit.INSTANCE;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                AudioPlaylist audioPlaylist = (AudioPlaylist) obj2;
                pj2 pj2Var2 = ((BaseAudioPlayer) audioPlaylist).J;
                if (pj2Var2 != null) {
                    pj2Var2.invoke();
                } else {
                    ((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z)).S(true);
                }
                return Unit.INSTANCE;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                g30 g30Var = (g30) obj2;
                return new mv5(new f30(0, g30Var.y.B(), g30Var));
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                List<String> list = (List) ((d68) obj2).y;
                if (list.isEmpty()) {
                    throw new CertificateException("No code signing certificates provided");
                }
                ArrayList arrayList = new ArrayList(il0.j0(list, 10));
                for (String str7 : list) {
                    CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                    byte[] bytes = str7.getBytes(qf0.a);
                    bytes.getClass();
                    Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(new ByteArrayInputStream(bytes));
                    certificateGenerateCertificate.getClass();
                    X509Certificate x509Certificate = (X509Certificate) certificateGenerateCertificate;
                    x509Certificate.checkValidity();
                    arrayList.add(x509Certificate);
                }
                int size = arrayList.size() - 1;
                int i3 = 0;
                while (i3 < size) {
                    X509Certificate x509Certificate2 = (X509Certificate) arrayList.get(i3);
                    i3++;
                    X509Certificate x509Certificate3 = (X509Certificate) arrayList.get(i3);
                    if (!x509Certificate2.getIssuerX500Principal().equals(x509Certificate3.getSubjectX500Principal())) {
                        throw new CertificateException("Certificates do not chain");
                    }
                    x509Certificate2.verify(x509Certificate3.getPublicKey());
                }
                if (!((X509Certificate) gl0.J0(arrayList)).getIssuerX500Principal().equals(((X509Certificate) gl0.J0(arrayList)).getSubjectX500Principal())) {
                    throw new CertificateException("Root certificate not self-signed");
                }
                ((X509Certificate) gl0.J0(arrayList)).verify(((X509Certificate) gl0.J0(arrayList)).getPublicKey());
                if (arrayList.size() > 1) {
                    X509Certificate x509Certificate4 = (X509Certificate) gl0.J0(arrayList);
                    if (!zj4.v(x509Certificate4)) {
                        throw new CertificateException("Root certificate subject must be a Certificate Authority");
                    }
                    c02 c02VarR = zj4.r(x509Certificate4);
                    int basicConstraints = x509Certificate4.getBasicConstraints();
                    int size2 = arrayList.size() - 2;
                    while (size2 > 0) {
                        X509Certificate x509Certificate5 = (X509Certificate) arrayList.get(size2);
                        if (!zj4.v(x509Certificate5)) {
                            throw new CertificateException("Non-leaf certificate subject must be a Certificate Authority");
                        }
                        c02 c02VarR2 = zj4.r(x509Certificate5);
                        if (c02VarR != null && !c02VarR.equals(c02VarR2)) {
                            throw new CertificateException("Expo project information must be a subset or equal of that of parent certificates");
                        }
                        if (basicConstraints <= 0) {
                            throw new CertificateException("pathLenConstraint violated by intermediate certificate");
                        }
                        basicConstraints = Math.min(x509Certificate5.getBasicConstraints(), basicConstraints - 1);
                        size2--;
                        c02VarR = c02VarR2;
                    }
                    if (c02VarR != null && !c02VarR.equals(zj4.r((X509Certificate) gl0.B0(arrayList)))) {
                        throw new CertificateException("Expo project information must be a subset of or equal to that of parent certificates");
                    }
                }
                X509Certificate x509Certificate6 = (X509Certificate) arrayList.get(0);
                if (x509Certificate6.getKeyUsage() != null) {
                    boolean[] keyUsage = x509Certificate6.getKeyUsage();
                    keyUsage.getClass();
                    if (keyUsage.length != 0 && x509Certificate6.getKeyUsage()[0] && x509Certificate6.getExtendedKeyUsage() != null && x509Certificate6.getExtendedKeyUsage().contains("1.3.6.1.5.5.7.3.3")) {
                        return x509Certificate6;
                    }
                }
                throw new CertificateException("First certificate in chain is not a code signing certificate. Must have X509v3 Key Usage: Digital Signature and X509v3 Extended Key Usage: Code Signing");
            case 9:
                ((BufferedOutputStream) obj2).flush();
                return Unit.INSTANCE;
            case 10:
                File file = new File(((lj0) obj2).c().getCacheDir(), ".clipboard");
                file.mkdirs();
                return file;
            case 11:
                return ((Iterable) obj2).iterator();
            case 12:
                return ((be1) obj2).c(":memory:");
            case 13:
                return Long.valueOf(((k26) ((xv0) obj2).c).contentLength());
            case 14:
                Bundle bundle = new Bundle();
                SharedPreferences sharedPreferences = (SharedPreferences) ((n21) obj2).x;
                if (sharedPreferences.getLong("expire", 0L) > new Date().getTime() && (string = sharedPreferences.getString("bundle", null)) != null) {
                    byte[] bArrDecode = Base64.decode(string, 0);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
                    parcelObtain.setDataPosition(0);
                    Bundle bundle2 = parcelObtain.readBundle(n21.class.getClassLoader());
                    parcelObtain.recycle();
                    if (bundle2 != null) {
                        bundle = bundle2;
                    }
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.clear();
                editorEdit.commit();
                return bundle;
            case 15:
                SharedPreferences sharedPreferences2 = ((Context) ((ba5) obj2).x).getSharedPreferences("dev.expo.EASSharedPreferences", 0);
                String string4 = sharedPreferences2.getString("eas-client-id", null);
                if (string4 == null) {
                    string4 = UUID.randomUUID().toString();
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putString("eas-client-id", string4);
                    editorEdit2.apply();
                }
                return UUID.fromString(string4);
            case 16:
                lo3 lo3Var = ((nr1) obj2).r.K;
                lo3Var.getClass();
                return lo3Var;
            case 17:
                ExpoBackgroundNotificationTasksModule.a((ExpoBackgroundNotificationTasksModule) obj2);
                return null;
            case 18:
                return Boolean.valueOf(ExpoBridgeModule.a((ExpoBridgeModule) obj2));
            case 19:
                return ExpoFirebaseMessagingService.b((ExpoFirebaseMessagingService) obj2);
            case 20:
                x32 x32Var = (x32) obj2;
                return new mv5(new w32(0, x32Var.z.B(), x32Var));
            case 21:
                return Long.valueOf(((ol7) obj2).length());
            case 22:
                p30 p30Var = ((je2) obj2).i;
                wj3 wj3Var = je2.j[0];
                p30Var.getClass();
                wj3Var.getClass();
                me2 me2Var = (me2) ((bv4) p30Var).a;
                if (me2Var != null) {
                    ((EventDispatcher) ((kx) me2Var).c).e(new r20(t73.r((ReactContext) ((kx) me2Var).b), ((kx) me2Var).a, 6));
                }
                return Unit.INSTANCE;
            case 23:
                xf7 xf7Var = (xf7) obj2;
                re2 re2Var = (re2) xf7Var.g;
                if (re2Var != re2.y && re2Var != re2.x) {
                    ((jd) xf7Var.e).invoke();
                    xf7Var.a = false;
                    xf7Var.g();
                }
                return Unit.INSTANCE;
            case 24:
                yi2 yi2Var = (yi2) obj2;
                String str8 = yi2Var.y;
                if (str8 == null || !yi2Var.A) {
                    xi2Var = new xi2(yi2Var.x, yi2Var.y, new z98(), yi2Var.z, yi2Var.B);
                } else {
                    Context context = yi2Var.x;
                    context.getClass();
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    noBackupFilesDir.getClass();
                    xi2Var = new xi2(yi2Var.x, new File(noBackupFilesDir, str8).getAbsolutePath(), new z98(), yi2Var.z, yi2Var.B);
                }
                xi2Var.setWriteAheadLoggingEnabled(yi2Var.D);
                return xi2Var;
            case 25:
                jj2 jj2Var = (jj2) obj2;
                return new ij2(jj2Var, (FullscreenPlayerActivity) jj2Var.d);
            case 26:
                s73 s73Var = (s73) obj2;
                VideoPlayer videoPlayer = (VideoPlayer) s73Var.a.get();
                if (videoPlayer != null && (mhVarU0 = videoPlayer.u0()) != null && (nt0Var = mhVarU0.h) != null) {
                    qj8.q(nt0Var, null, null, new lo(videoPlayer, null, 14), 3);
                }
                s73Var.b();
                return Unit.INSTANCE;
            case 27:
                e66 e66Var = ((t83) obj2).a;
                return Boolean.valueOf(!e66Var.p() || e66Var.s());
            case 28:
                return new qz1(((qk3) obj2).getAppContext());
            default:
                int i4 = MainApplication.y;
                Context applicationContext = ((MainApplication) obj2).getApplicationContext();
                applicationContext.getClass();
                ArrayList arrayList2 = new ArrayList(Arrays.asList(new q04(), new tz3(6), new tz3(5), new rm(0), new rm(1), new tz3(2), new tz3(3), new tz3(4), new tz3(1), new rm(4), new vz1(), new tz3(0), new kp1(3), new kp1(0), new sj5(), new mo4(), new kp1(1), new RazorpayPackage(), new ReanimatedPackage(), new kp1(4), new kp1(2), new SvgPackage(), new rm(3), new rm(2), new WorkletsPackage()));
                if (ua1.e == null) {
                    List listL = a51.l();
                    ArrayList<tr5> arrayList3 = new ArrayList();
                    Iterator it = listL.iterator();
                    while (it.hasNext()) {
                        List listCreateReactNativeHostHandlers = ((nz4) it.next()).createReactNativeHostHandlers(applicationContext);
                        listCreateReactNativeHostHandlers.getClass();
                        ml0.n0(arrayList3, listCreateReactNativeHostHandlers);
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        ((tr5) it2.next()).getClass();
                    }
                    d02 d02Var = new d02(new WeakReference(applicationContext), arrayList2, ".expo/.virtual-metro-entry", "index.android.bundle", arrayList3, new HermesInstance(HermesInstance.initHybrid(false)));
                    ComponentFactory componentFactory = new ComponentFactory();
                    DefaultComponentsRegistry.register(componentFactory);
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        ((tr5) it3.next()).g();
                    }
                    ReactHostImpl reactHostImpl = new ReactHostImpl(applicationContext, d02Var, componentFactory);
                    for (tr5 tr5Var : arrayList3) {
                        tr5Var.f(applicationContext, reactHostImpl);
                        tr5Var.c(reactHostImpl.f);
                    }
                    reactHostImpl.r.add(new e02(arrayList3));
                    ua1.e = reactHostImpl;
                }
                ReactHostImpl reactHostImpl2 = ua1.e;
                reactHostImpl2.getClass();
                return reactHostImpl2;
        }
    }
}
