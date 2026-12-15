package defpackage;

import android.graphics.Bitmap;
import androidx.media3.ui.PlayerView;
import com.swmansion.reanimated.pseudoSelectors.ExtraWindowObserverBridge;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class x02 implements InvocationHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x02(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ExtraWindowObserverBridge.a((ExtraWindowObserverBridge) obj2, obj, method, objArr);
            default:
                PlayerView playerView = (PlayerView) obj2;
                int i2 = PlayerView.h0;
                if (!method.getName().equals("onImageAvailable")) {
                    return null;
                }
                playerView.L.post(new j03(playerView, 22, (Bitmap) objArr[1]));
                return null;
        }
    }
}
