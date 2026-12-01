package p370he;

import com.google.android.gms.internal.ads.EnumC9620wz;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: he.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C14305v {

    /* JADX INFO: renamed from: a */
    public final String f78940a;

    /* JADX INFO: renamed from: a */
    public final Set m75064a() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.f78940a.toLowerCase(Locale.ROOT));
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public final String m75065b() {
        return this.f78940a.toLowerCase(Locale.ROOT);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    public final EnumC9620wz m75066c() {
        String str = this.f78940a;
        switch (str.hashCode()) {
            case -1999289321:
                if (str.equals("NATIVE")) {
                    return EnumC9620wz.AD_LOADER;
                }
                break;
            case -1372958932:
                if (str.equals("INTERSTITIAL")) {
                    return EnumC9620wz.INTERSTITIAL;
                }
                break;
            case 543046670:
                if (str.equals("REWARDED")) {
                    return EnumC9620wz.REWARD_BASED_VIDEO_AD;
                }
                break;
            case 1951953708:
                if (str.equals("BANNER")) {
                    return EnumC9620wz.BANNER;
                }
                break;
        }
        return EnumC9620wz.AD_INITIATER_UNSPECIFIED;
    }
}
