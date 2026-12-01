package p301e8;

import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.voicelib.asr.AsrConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: e8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13297d {

    /* JADX INFO: renamed from: a */
    public final String f74927a;

    /* JADX INFO: renamed from: b */
    public final String f74928b;

    /* JADX INFO: renamed from: c */
    public final String f74929c;

    /* JADX INFO: renamed from: d */
    public final Integer f74930d;

    /* JADX INFO: renamed from: e */
    public final Long f74931e;

    /* JADX INFO: renamed from: f */
    public final Long f74932f;

    /* JADX INFO: renamed from: g */
    public final Integer f74933g;

    public /* synthetic */ C13297d(String str, String str2, String str3, Integer num, Long l10, Long l11, Integer num2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? AsrConfig.ACCENT_MANDARIN : str, (i10 & 2) != 0 ? "ist_ed_open" : str2, (i10 & 4) != 0 ? AsrConfig.LANGUAGE_CHINESE : str3, (i10 & 8) != 0 ? 1 : num, (i10 & 16) != 0 ? Long.valueOf(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS) : l10, (i10 & 32) != 0 ? 60000L : l11, (i10 & 64) != 0 ? 0 : num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13297d)) {
            return false;
        }
        C13297d c13297d = (C13297d) obj;
        return C15526s.m79938b(this.f74927a, c13297d.f74927a) && C15526s.m79938b(this.f74928b, c13297d.f74928b) && C15526s.m79938b(this.f74929c, c13297d.f74929c) && C15526s.m79938b(this.f74930d, c13297d.f74930d) && C15526s.m79938b(this.f74931e, c13297d.f74931e) && C15526s.m79938b(this.f74932f, c13297d.f74932f) && C15526s.m79938b(this.f74933g, c13297d.f74933g);
    }

    public int hashCode() {
        String str = this.f74927a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f74928b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f74929c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f74930d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.f74931e;
        int iHashCode5 = (iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f74932f;
        int iHashCode6 = (iHashCode5 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num2 = this.f74933g;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "SimultaneousInterpretationIST(accent=" + this.f74927a + ", domain=" + this.f74928b + ", language=" + this.f74929c + ", language_type=" + this.f74930d + ", vto=" + this.f74931e + ", eos=" + this.f74932f + ", nunum=" + this.f74933g + ')';
    }

    public C13297d(String str, String str2, String str3, Integer num, Long l10, Long l11, Integer num2) {
        this.f74927a = str;
        this.f74928b = str2;
        this.f74929c = str3;
        this.f74930d = num;
        this.f74931e = l10;
        this.f74932f = l11;
        this.f74933g = num2;
    }
}
