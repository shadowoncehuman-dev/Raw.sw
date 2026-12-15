package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zw implements bk0 {
    public static final HashSet z = new HashSet(Arrays.asList("encoded_size", "encoded_width", "encoded_height", "uri_source", "image_format", "bitmap_config", "is_rounded", "non_fatal_decode_error", "smart_original_url", "smart_fetch_strategy", "image_color_space", "smart_variation", "smart_query", "smart_aiq", "last_scan_num"));
    public final HashMap x = new HashMap();
    public xz2 y;

    @Override // defpackage.bk0
    public q33 a0() {
        return q33.d;
    }

    public final void e(Map map) {
        if (map == null) {
            return;
        }
        for (String str : z) {
            Object obj = map.get(str);
            if (obj != null) {
                this.x.put(str, obj);
            }
        }
    }

    @Override // defpackage.wz2
    public final Map getExtras() {
        return this.x;
    }

    @Override // defpackage.bk0
    public boolean m() {
        return false;
    }
}
