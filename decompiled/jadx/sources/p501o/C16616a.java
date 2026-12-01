package p501o;

import android.os.Bundle;

/* JADX INFO: renamed from: o.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16616a {

    /* JADX INFO: renamed from: a */
    public final Integer f86362a;

    /* JADX INFO: renamed from: b */
    public final Integer f86363b;

    /* JADX INFO: renamed from: c */
    public final Integer f86364c;

    /* JADX INFO: renamed from: d */
    public final Integer f86365d;

    /* JADX INFO: renamed from: o.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Integer f86366a;

        /* JADX INFO: renamed from: b */
        public Integer f86367b;

        /* JADX INFO: renamed from: c */
        public Integer f86368c;

        /* JADX INFO: renamed from: d */
        public Integer f86369d;

        /* JADX INFO: renamed from: a */
        public C16616a m83270a() {
            return new C16616a(this.f86366a, this.f86367b, this.f86368c, this.f86369d);
        }
    }

    public C16616a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f86362a = num;
        this.f86363b = num2;
        this.f86364c = num3;
        this.f86365d = num4;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m83269a() {
        Bundle bundle = new Bundle();
        Integer num = this.f86362a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f86363b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f86364c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f86365d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
