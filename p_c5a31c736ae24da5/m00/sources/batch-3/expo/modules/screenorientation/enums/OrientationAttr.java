package expo.modules.screenorientation.enums;

import expo.modules.kotlin.types.Enumerable;
import expo.modules.notifications.service.NotificationsService;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006 "}, d2 = {"Lexpo/modules/screenorientation/enums/OrientationAttr;", "Lexpo/modules/kotlin/types/Enumerable;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "Lexpo/modules/screenorientation/enums/OrientationLock;", "toOrientationLock$expo_screen_orientation_release", "()Lexpo/modules/screenorientation/enums/OrientationLock;", "toOrientationLock", "I", "getValue", "()I", "Companion", "ly4", "Behind", "Landscape", "Portrait", "FullSensor", "Unspecified", "Locked", "FullUser", "NoSensor", "ReverseLandscape", "ReversePortrait", "Sensor", "SensorPortrait", "SensorLandscape", "User", "UserPortrait", "UserLandscape", "expo-screen-orientation_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public enum OrientationAttr implements Enumerable {
    Behind(3),
    Landscape(0),
    Portrait(1),
    FullSensor(10),
    Unspecified(-1),
    Locked(14),
    FullUser(13),
    NoSensor(5),
    ReverseLandscape(8),
    ReversePortrait(9),
    Sensor(4),
    SensorPortrait(7),
    SensorLandscape(6),
    User(2),
    UserPortrait(12),
    UserLandscape(11);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    public static final ly4 Companion = new ly4();

    OrientationAttr(int i) {
        this.value = i;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public final OrientationLock toOrientationLock$expo_screen_orientation_release() {
        try {
            for (OrientationLock orientationLock : OrientationLock.values()) {
                if (t73.d(orientationLock.name(), name())) {
                    return orientationLock;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (NoSuchElementException unused) {
            return OrientationLock.Other;
        }
    }
}
