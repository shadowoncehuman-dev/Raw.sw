package defpackage;

import android.graphics.Bitmap;
import com.facebook.react.bridge.ReactContext;
import com.horcrux.svg.FilterRegion;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class o82 extends tc1 {
    public String x;
    public final FilterRegion y;

    public o82(ReactContext reactContext) {
        super(reactContext);
        this.y = new FilterRegion();
    }

    public static Bitmap j(HashMap map, Bitmap bitmap, String str) {
        Bitmap bitmap2 = str != null ? (Bitmap) map.get(str) : null;
        return bitmap2 != null ? bitmap2 : bitmap;
    }

    public abstract Bitmap i(HashMap map, Bitmap bitmap);

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
    }
}
