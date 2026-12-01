package p515od;

import ae.C0195o;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.common.internal.C8690k;
import java.util.List;
import p515od.AbstractC16744a;
import p680vd.C19350d3;

/* JADX INFO: renamed from: od.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16744a<T extends AbstractC16744a<T>> {

    /* JADX INFO: renamed from: a */
    public final C19350d3 f86984a;

    public AbstractC16744a() {
        C19350d3 c19350d3 = new C19350d3();
        this.f86984a = c19350d3;
        c19350d3.m93489i("B3EEABB8EE11C2BE770B684D95219ECB");
    }

    /* JADX INFO: renamed from: a */
    public T m83856a(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && str2.contains(SystemInfoUtil.COMMA)) {
            StringBuilder sb2 = new StringBuilder(str2.length() + 108);
            sb2.append("Value ");
            sb2.append(str2);
            sb2.append(" contains invalid character ',' (comma). The server will parse it as a list of comma-separated values.");
            C0195o.m907f(sb2.toString());
        }
        this.f86984a.m93496p(str, str2);
        return (T) mo83859d();
    }

    /* JADX INFO: renamed from: b */
    public T m83857b(String str) {
        this.f86984a.m93487g(str);
        return (T) mo83859d();
    }

    /* JADX INFO: renamed from: c */
    public T m83858c(Class<Object> cls, Bundle bundle) {
        C19350d3 c19350d3 = this.f86984a;
        c19350d3.m93488h(cls, bundle);
        if (cls.equals(AdMobAdapter.class) && bundle.getBoolean("_emulatorLiveAds")) {
            c19350d3.m93490j("B3EEABB8EE11C2BE770B684D95219ECB");
        }
        return (T) mo83859d();
    }

    /* JADX INFO: renamed from: d */
    public abstract T mo83859d();

    /* JADX INFO: renamed from: e */
    public T m83860e(String str) {
        C8690k.m45798j(str, "Content URL must be non-null.");
        C8690k.m45795g(str, "Content URL must be non-empty.");
        int length = str.length();
        C8690k.m45791c(length <= 512, "Content URL must not exceed %d in length.  Provided length was %d.", 512, Integer.valueOf(str.length()));
        this.f86984a.m93491k(str);
        return (T) mo83859d();
    }

    /* JADX INFO: renamed from: f */
    public T m83861f(List<String> list) {
        if (list == null) {
            C0195o.m907f("neighboring content URLs list should not be null");
            return (T) mo83859d();
        }
        this.f86984a.m93492l(list);
        return (T) mo83859d();
    }

    /* JADX INFO: renamed from: g */
    public T m83862g(String str) {
        this.f86984a.m93494n(str);
        return (T) mo83859d();
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public final AbstractC16744a m83863h(String str) {
        this.f86984a.m93489i(str);
        return mo83859d();
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public final AbstractC16744a m83864i(boolean z10) {
        this.f86984a.m93495o(z10);
        return mo83859d();
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public final AbstractC16744a m83865j(boolean z10) {
        this.f86984a.m93498r(z10);
        return mo83859d();
    }
}
