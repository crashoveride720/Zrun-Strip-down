package p789zl;

import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import cm.C2252e0;
import cm.EnumC2289r;
import com.artillery.ctc.uitls.StringUtils;
import com.baidu.mapapi.http.HttpClient;
import com.drake.spannable.span.ColorSpan;
import com.zijun.zrun.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;
import p765yn.C20802q;
import p765yn.C20803r;
import sa.C18444a;

/* JADX INFO: renamed from: zl.s0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21316s0 {

    /* JADX INFO: renamed from: a */
    public static final C21316s0 f103242a = new C21316s0();

    /* JADX INFO: renamed from: zl.s0$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103243a;

        static {
            int[] iArr = new int[EnumC2289r.values().length];
            try {
                iArr[EnumC2289r.SLEEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2289r.HEART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2289r.BLOOD_OXYGEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2289r.BLOOD_PRESSURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2289r.BODY_TEMPERATURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2289r.URIC_ACID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC2289r.BLOOD_FAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC2289r.BLOOD_SUGAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f103243a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m99327a(TextView textView, Integer num) {
        String str;
        textView.getClass();
        if (num != null) {
            int iIntValue = num.intValue();
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
        } else {
            str = HttpClient.ENDFLAG;
        }
        textView.setText(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#3EC9C5"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null));
    }

    /* JADX INFO: renamed from: b */
    public static final void m99328b(TextView textView, Float f10) {
        String str;
        textView.getClass();
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        } else {
            str = HttpClient.ENDFLAG;
        }
        textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#6FE2B0"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "℃", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    /* JADX INFO: renamed from: c */
    public static final void m99329c(TextView textView, Float f10) {
        String str;
        textView.getClass();
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        } else {
            str = HttpClient.ENDFLAG;
        }
        textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#D291FE"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "MET", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    /* JADX INFO: renamed from: d */
    public static final void m99330d(TextView textView, Float f10) {
        String str;
        textView.getClass();
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        } else {
            str = "0.00";
        }
        textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#FC925E"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    /* JADX INFO: renamed from: e */
    public static final void m99331e(TextView textView, Float f10) {
        String str;
        textView.getClass();
        if (f10 != null) {
            float fFloatValue = f10.floatValue();
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        } else {
            str = "0.0";
        }
        textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#FFDA45"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    /* JADX INFO: renamed from: f */
    public static final void m99332f(TextView textView, C2252e0 c2252e0) {
        CharSequence charSequenceM89472b;
        textView.getClass();
        c2252e0.getClass();
        switch (a.f103243a[c2252e0.m9400e().ordinal()]) {
            case 1:
                int iM9401f = c2252e0.m9401f() / 60;
                int iM9401f2 = c2252e0.m9401f() % 60;
                CharSequence charSequenceM89480j = C18444a.m89480j(String.valueOf(iM9401f), new ColorSpan("#000000"), 0, 2, null);
                String string = StringUtils.getString(R.string.common_hour);
                string.getClass();
                CharSequence charSequenceM89472b2 = C18444a.m89472b(C18444a.m89472b(charSequenceM89480j, string, C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null), String.valueOf(iM9401f2), C20802q.m97718e(new ColorSpan("#000000")), 0, 4, null);
                String string2 = StringUtils.getString(R.string.common_minute);
                string2.getClass();
                charSequenceM89472b = C18444a.m89472b(charSequenceM89472b2, string2, C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
                break;
            case 2:
                CharSequence charSequenceM89480j2 = C18444a.m89480j(String.valueOf(c2252e0.m9401f()), new ColorSpan("#000000"), 0, 2, null);
                String string3 = StringUtils.getString(R.string.common_times_minute);
                string3.getClass();
                charSequenceM89472b = C18444a.m89472b(charSequenceM89480j2, string3, C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
                break;
            case 3:
                charSequenceM89472b = C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.valueOf(c2252e0.m9401f()), new ColorSpan("#000000"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "%", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
                break;
            case 4:
                charSequenceM89472b = C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(c2252e0.m9401f() + "-" + c2252e0.m9402g(), new ColorSpan("#000000"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmHg", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
                break;
            case 5:
                float fM9403h = c2252e0.m9403h();
                C15518n0 c15518n0 = C15518n0.f83341a;
                charSequenceM89472b = C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fM9403h)}, 1)), new ColorSpan("#000000"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "℃", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
                break;
            case 6:
                charSequenceM89472b = C18444a.m89480j(C18444a.m89480j(String.valueOf(c2252e0.m9401f()), new ColorSpan("#000000"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null);
                break;
            case 7:
            case 8:
                float fM9403h2 = c2252e0.m9403h();
                C15518n0 c15518n1 = C15518n0.f83341a;
                charSequenceM89472b = C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Float.valueOf(fM9403h2)}, 1)), new ColorSpan("#000000"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null);
                break;
            default:
                charSequenceM89472b = C18444a.m89480j(C18444a.m89480j(String.valueOf(c2252e0.m9401f()), new ColorSpan("#000000"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null);
                break;
        }
        textView.setText(charSequenceM89472b);
    }

    /* JADX INFO: renamed from: g */
    public static final void m99333g(TextView textView, Integer num) {
        String str;
        textView.getClass();
        if (num != null) {
            int iIntValue = num.intValue();
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
        } else {
            str = "00";
        }
        textView.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(str, new ColorSpan("#FFB777"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "umol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
    }

    /* JADX INFO: renamed from: h */
    public static final void m99334h(View view, boolean z10) {
        view.getClass();
        view.setVisibility(z10 ? 0 : 4);
    }
}
