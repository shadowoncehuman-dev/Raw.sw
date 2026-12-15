package defpackage;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.crypto.aes.enums.KeySize;
import expo.modules.crypto.aes.objects.EncryptionKey;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import expo.modules.screenorientation.enums.OrientationLock;
import expo.modules.video.VideoView;
import expo.modules.video.records.ButtonOptions;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ru7 implements Function2 {
    public final /* synthetic */ int x;
    public static final ru7 y = new ru7(0);
    public static final ru7 z = new ru7(1);
    public static final ru7 A = new ru7(2);

    public /* synthetic */ ru7(int i) {
        this.x = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v19, types: [dr1] */
    public final Object invoke(Object obj, Object obj2) {
        t30 t30VarL;
        ?? arrayList;
        int i = this.x;
        u46 u46Var = u46.B;
        switch (i) {
            case 0:
                VideoView videoView = (VideoView) obj;
                ButtonOptions buttonOptions = (ButtonOptions) obj2;
                videoView.getClass();
                if (buttonOptions == null) {
                    buttonOptions = new ButtonOptions(false, false, false, false, null, false, false, false, 255, null);
                }
                videoView.setButtonOptions(buttonOptions);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                VideoView videoView2 = (VideoView) obj;
                videoView2.getClass();
                videoView2.setUseExoShutter((Boolean) obj2);
                break;
            case 2:
                VideoView videoView3 = (VideoView) obj;
                Boolean bool = (Boolean) obj2;
                videoView3.getClass();
                videoView3.setControllerAutoShow(bool != null ? bool.booleanValue() : true);
                break;
            case 3:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                ((EncryptionKey) obj3).A.getEncoded().getClass();
                break;
            case 4:
                Object obj4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                new EncryptionKey((KeySize) obj4);
                break;
            case 5:
                View view = (View) obj;
                view.getClass();
                qx4.L(view, (Integer) obj2);
                break;
            case 6:
                View view2 = (View) obj;
                String str = (String) obj2;
                view2.getClass();
                if (str != null) {
                    t30.x.getClass();
                    t30VarL = pr2.l(str);
                } else {
                    t30VarL = null;
                }
                qx4.O(view2, t30VarL);
                break;
            case 7:
                View view3 = (View) obj;
                ReadableArray readableArray = (ReadableArray) obj2;
                view3.getClass();
                if (readableArray == null) {
                    arrayList = dr1.x;
                } else {
                    arrayList = new ArrayList();
                    int size = readableArray.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ReadableMap map = readableArray.getMap(i2);
                        Context context = view3.getContext();
                        context.getClass();
                        d50 d50VarE0 = q58.E0(context, map);
                        if (d50VarE0 != null) {
                            arrayList.add(d50VarE0);
                        }
                    }
                }
                qx4.Q(view3, arrayList);
                break;
            case 8:
                Object obj5 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj5.getClass();
                ((NativeResponse) obj5).H0();
                break;
            case 9:
                Object[] objArr = (Object[]) obj;
                cd5 cd5Var = (cd5) obj2;
                objArr.getClass();
                cd5Var.getClass();
                NativeResponse nativeResponse = (NativeResponse) objArr[0];
                nativeResponse.I0(hl0.S(u46Var), new ry1(nativeResponse, cd5Var, 0));
                break;
            case 10:
                Object[] objArr2 = (Object[]) obj;
                cd5 cd5Var2 = (cd5) obj2;
                objArr2.getClass();
                cd5Var2.getClass();
                NativeResponse nativeResponse2 = (NativeResponse) objArr2[0];
                nativeResponse2.I0(hl0.S(u46Var), new ry1(nativeResponse2, cd5Var2, 1));
                break;
            case 11:
                Object obj6 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj6.getClass();
                ((NativeRequest) obj6).D0();
                break;
            case 12:
                Object obj7 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj7.getClass();
                int iIntValue = ((Integer) obj7).intValue();
                OrientationLock.Companion.getClass();
                py4.b(iIntValue);
                break;
            case 13:
                Object obj8 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj8.getClass();
                break;
            default:
                Object obj9 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj9.getClass();
                long jLongValue = ((Long) obj9).longValue();
                gu7 gu7Var = gu7.a;
                gu7.c().p(jLongValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
