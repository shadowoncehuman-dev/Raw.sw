package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uq5 implements Runnable {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ String C;
    public final /* synthetic */ ReactApplicationContext x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    public uq5(ReactApplicationContext reactApplicationContext, String str, String str2, int i, int i2, String str3) {
        this.x = reactApplicationContext;
        this.y = str;
        this.z = str2;
        this.A = i;
        this.B = i2;
        this.C = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        er5 er5Var = new er5(this.x);
        String str = this.z;
        String str2 = this.C;
        ReactApplicationContext reactApplicationContext = yq5.b;
        String str3 = this.y;
        String strB = fr5.b(str3);
        if (strB != null) {
            str3 = strB;
        }
        try {
            int i = str.equalsIgnoreCase("base64") ? 4095 : 4096;
            int i2 = this.A;
            if (i2 > 0) {
                i = i2;
            }
            InputStream inputStreamOpenInputStream = (strB == null || !str3.startsWith("bundle-assets://")) ? strB == null ? yq5.b.getContentResolver().openInputStream(Uri.parse(str3)) : new FileInputStream(new File(str3)) : yq5.b.getAssets().open(str3.replace("bundle-assets://", ""));
            boolean zEqualsIgnoreCase = str.equalsIgnoreCase("utf8");
            int i3 = this.B;
            if (zEqualsIgnoreCase) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Charset.forName("UTF-8"));
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader, i);
                char[] cArr = new char[i];
                while (true) {
                    int i4 = bufferedReader.read(cArr, 0, i);
                    if (i4 == -1) {
                        break;
                    }
                    er5Var.b(str2, "data", new String(cArr, 0, i4));
                    if (i3 > 0) {
                        SystemClock.sleep(i3);
                    }
                }
                bufferedReader.close();
                inputStreamReader.close();
            } else {
                if (!str.equalsIgnoreCase("ascii")) {
                    if (str.equalsIgnoreCase("base64")) {
                        byte[] bArr = new byte[i];
                        while (true) {
                            int i5 = inputStreamOpenInputStream.read(bArr);
                            if (i5 == -1) {
                                break;
                            }
                            if (i5 < i) {
                                byte[] bArr2 = new byte[i5];
                                System.arraycopy(bArr, 0, bArr2, 0, i5);
                                er5Var.b(str2, "data", Base64.encodeToString(bArr2, 2));
                            } else {
                                er5Var.b(str2, "data", Base64.encodeToString(bArr, 2));
                            }
                            if (i3 > 0) {
                                SystemClock.sleep(i3);
                            }
                        }
                    } else {
                        er5Var.c(str2, "EINVAL", "Unrecognized encoding `" + str + "`, should be one of `base64`, `utf8`, `ascii`");
                    }
                    inputStreamOpenInputStream.close();
                }
                byte[] bArr3 = new byte[i];
                while (true) {
                    int i6 = inputStreamOpenInputStream.read(bArr3);
                    if (i6 == -1) {
                        break;
                    }
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i7 = 0; i7 < i6; i7++) {
                        writableArrayCreateArray.pushInt(bArr3[i7]);
                    }
                    er5Var.a(str2, writableArrayCreateArray);
                    if (i3 > 0) {
                        SystemClock.sleep(i3);
                    }
                }
            }
            er5Var.b(str2, "end", "");
            inputStreamOpenInputStream.close();
        } catch (FileNotFoundException unused) {
            er5Var.c(str2, "ENOENT", dr0.j("No such file '", str3, "'"));
        } catch (Exception e) {
            er5Var.c(str2, "EUNSPECIFIED", dr0.j("Failed to convert data to ", str, " encoded string. This might be because this encoding cannot be used for this data."));
            e.printStackTrace();
        }
    }
}
