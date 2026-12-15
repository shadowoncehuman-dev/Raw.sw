package defpackage;

import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import expo.modules.notifications.service.NotificationsService;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gq0 {
    public final ConnectivityManager a;
    public final WifiManager b;
    public final TelephonyManager c;
    public final ReactApplicationContext d;
    public boolean e = false;
    public int f = 5;
    public int g = 0;
    public boolean h = false;
    public Boolean i;

    public gq0(ReactApplicationContext reactApplicationContext) {
        this.d = reactApplicationContext;
        this.a = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        this.b = (WifiManager) reactApplicationContext.getApplicationContext().getSystemService("wifi");
        this.c = (TelephonyManager) reactApplicationContext.getSystemService("phone");
    }

    public static String b(InetAddress inetAddress) {
        short networkPrefixLength;
        for (InterfaceAddress interfaceAddress : NetworkInterface.getByInetAddress(inetAddress).getInterfaceAddresses()) {
            if (interfaceAddress.getAddress().getAddress().length == 4) {
                networkPrefixLength = interfaceAddress.getNetworkPrefixLength();
                int i = (-1) << (32 - networkPrefixLength);
                Locale locale = Locale.US;
                StringBuilder sb = new StringBuilder();
                sb.append((i >> 24) & 255);
                sb.append(".");
                sb.append((i >> 16) & 255);
                sb.append(".");
                sb.append((i >> 8) & 255);
                return dr0.m(sb, ".", i & 255);
            }
        }
        networkPrefixLength = 0;
        int i2 = (-1) << (32 - networkPrefixLength);
        Locale locale2 = Locale.US;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((i2 >> 24) & 255);
        sb2.append(".");
        sb2.append((i2 >> 16) & 255);
        sb2.append(".");
        sb2.append((i2 >> 8) & 255);
        return dr0.m(sb2, ".", i2 & 255);
    }

    public final WritableMap a(String str) {
        String str2;
        WifiInfo connectionInfo;
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReactApplicationContext reactApplicationContext = this.d;
        int iN = lq7.n(reactApplicationContext, "android.permission.ACCESS_WIFI_STATE");
        WifiManager wifiManager = this.b;
        if (iN == 0) {
            writableMapCreateMap.putBoolean("isWifiEnabled", wifiManager != null ? wifiManager.isWifiEnabled() : false);
        }
        writableMapCreateMap.putString(NotificationsService.EVENT_TYPE_KEY, str != null ? str : bv0.b(this.f));
        boolean z = (bv0.a(this.f, 4) || bv0.a(this.f, 5)) ? false : true;
        writableMapCreateMap.putBoolean("isConnected", z);
        writableMapCreateMap.putBoolean("isInternetReachable", this.h && (str == null || str.equals(bv0.b(this.f))));
        if (str == null) {
            str = bv0.b(this.f);
        }
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        switch (str) {
            case "ethernet":
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (true) {
                            if (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                    writableMapCreateMap2.putString("ipAddress", inetAddressNextElement.getHostAddress());
                                    writableMapCreateMap2.putString("subnet", b(inetAddressNextElement));
                                    break;
                                }
                            }
                        }
                    }
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    break;
                }
                break;
            case "cellular":
                int i = this.g;
                if (i != 0) {
                    if (i == 1) {
                        str2 = "2g";
                    } else if (i == 2) {
                        str2 = "3g";
                    } else if (i == 3) {
                        str2 = "4g";
                    } else {
                        if (i != 4) {
                            throw null;
                        }
                        str2 = "5g";
                    }
                    writableMapCreateMap2.putString("cellularGeneration", str2);
                }
                String networkOperatorName = this.c.getNetworkOperatorName();
                if (networkOperatorName != null) {
                    writableMapCreateMap2.putString("carrier", networkOperatorName);
                    break;
                }
                break;
            case "wifi":
                if (lq7.n(reactApplicationContext, "android.permission.ACCESS_WIFI_STATE") == 0 && wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    try {
                        String ssid = connectionInfo.getSSID();
                        if (ssid != null && !ssid.contains("<unknown ssid>")) {
                            writableMapCreateMap2.putString("ssid", ssid.replace("\"", ""));
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        String bssid = connectionInfo.getBSSID();
                        if (bssid != null) {
                            writableMapCreateMap2.putString("bssid", bssid);
                        }
                        break;
                    } catch (Exception unused2) {
                    }
                    try {
                        writableMapCreateMap2.putInt("strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
                        break;
                    } catch (Exception unused3) {
                    }
                    try {
                        writableMapCreateMap2.putInt("frequency", connectionInfo.getFrequency());
                        break;
                    } catch (Exception unused4) {
                    }
                    try {
                        byte[] byteArray = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        xq7.O(byteArray);
                        writableMapCreateMap2.putString("ipAddress", InetAddress.getByAddress(byteArray).getHostAddress());
                        break;
                    } catch (Exception unused5) {
                    }
                    try {
                        byte[] byteArray2 = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        xq7.O(byteArray2);
                        writableMapCreateMap2.putString("subnet", b(InetAddress.getByAddress(byteArray2)));
                        break;
                    } catch (Exception unused6) {
                    }
                    try {
                        writableMapCreateMap2.putInt("linkSpeed", connectionInfo.getLinkSpeed());
                        break;
                    } catch (Exception unused7) {
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            writableMapCreateMap2.putInt("rxLinkSpeed", e20.c(connectionInfo));
                        }
                        break;
                    } catch (Exception unused8) {
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            writableMapCreateMap2.putInt("txLinkSpeed", e20.s(connectionInfo));
                        }
                    } catch (Exception unused9) {
                    }
                    break;
                }
                break;
        }
        if (z) {
            ConnectivityManager connectivityManager = this.a;
            writableMapCreateMap2.putBoolean("isConnectionExpensive", connectivityManager != null ? connectivityManager.isActiveNetworkMetered() : true);
        }
        writableMapCreateMap.putMap("details", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public final void c(int i, int i2, boolean z) {
        Boolean bool = this.i;
        if (bool != null) {
            z = bool.booleanValue();
        }
        boolean z2 = i != this.f;
        boolean z3 = i2 != this.g;
        boolean z4 = z != this.h;
        if (z2 || z3 || z4) {
            this.f = i;
            this.g = i2;
            this.h = z;
            if (this.e) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.d.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("netInfo.networkStatusDidChange", a(null));
            }
        }
    }
}
