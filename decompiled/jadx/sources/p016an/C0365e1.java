package p016an;

import android.content.Context;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1674c7;
import bm.AbstractC1702e7;
import bm.AbstractC1730g7;
import bm.AbstractC1758i7;
import bm.AbstractC1786k7;
import bm.AbstractC1813m7;
import bm.AbstractC1839o7;
import bm.AbstractC1865q7;
import bm.AbstractC1942w6;
import bm.AbstractC1968y6;
import cm.C2249d0;
import cm.C2255f0;
import cm.C2258g0;
import cm.C2261h0;
import cm.C2264i0;
import cm.EnumC2289r;
import com.baidu.android.common.util.DeviceId;
import com.drake.spannable.span.ColorSpan;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.zrun.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p409j8.C14784f;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p765yn.C20802q;
import p765yn.C20803r;
import p778z9.InterfaceC21114b;
import p789zl.C21275b0;
import p789zl.C21318t0;
import p789zl.C21328y0;
import sa.C18444a;

/* JADX INFO: renamed from: an.e1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0365e1 {

    /* JADX INFO: renamed from: a */
    public static final List<Integer> f1184a = C20803r.m97728o(Integer.valueOf(R.mipmap.sport_type_1), Integer.valueOf(R.mipmap.sport_type_2), Integer.valueOf(R.mipmap.sport_type_3), Integer.valueOf(R.mipmap.sport_type_4), Integer.valueOf(R.mipmap.sport_type_5), Integer.valueOf(R.mipmap.sport_type_6), Integer.valueOf(R.mipmap.sport_type_7), Integer.valueOf(R.mipmap.sport_type_8), Integer.valueOf(R.mipmap.sport_type_9), Integer.valueOf(R.mipmap.sport_type_10), Integer.valueOf(R.mipmap.sport_type_11), Integer.valueOf(R.mipmap.sport_type_12), Integer.valueOf(R.mipmap.sport_type_13), Integer.valueOf(R.mipmap.sport_type_14), Integer.valueOf(R.mipmap.sport_type_15), Integer.valueOf(R.mipmap.sport_type_16), Integer.valueOf(R.mipmap.sport_type_17), Integer.valueOf(R.mipmap.sport_type_18), Integer.valueOf(R.mipmap.sport_type_19), Integer.valueOf(R.mipmap.sport_type_20), Integer.valueOf(R.mipmap.sport_type_21), Integer.valueOf(R.mipmap.sport_type_22), Integer.valueOf(R.mipmap.sport_type_23), Integer.valueOf(R.mipmap.sport_type_24), Integer.valueOf(R.mipmap.sport_type_25), Integer.valueOf(R.mipmap.sport_type_26), Integer.valueOf(R.mipmap.sport_type_27), Integer.valueOf(R.mipmap.sport_type_28), Integer.valueOf(R.mipmap.sport_type_29), Integer.valueOf(R.mipmap.sport_type_30), Integer.valueOf(R.mipmap.sport_type_31), Integer.valueOf(R.mipmap.sport_type_32), Integer.valueOf(R.mipmap.sport_type_33), Integer.valueOf(R.mipmap.sport_type_34), Integer.valueOf(R.mipmap.sport_type_35), Integer.valueOf(R.mipmap.sport_type_36), Integer.valueOf(R.mipmap.sport_type_37), Integer.valueOf(R.mipmap.sport_type_38), Integer.valueOf(R.mipmap.sport_type_39), Integer.valueOf(R.mipmap.sport_type_40), Integer.valueOf(R.mipmap.sport_type_41), Integer.valueOf(R.mipmap.sport_type_42), Integer.valueOf(R.mipmap.sport_type_43));

    /* JADX INFO: renamed from: b */
    public static final List<Integer> f1185b = C20803r.m97728o(Integer.valueOf(R.string.sport_type_1), Integer.valueOf(R.string.sport_type_2), Integer.valueOf(R.string.sport_type_3), Integer.valueOf(R.string.sport_type_4), Integer.valueOf(R.string.sport_type_5), Integer.valueOf(R.string.sport_type_6), Integer.valueOf(R.string.sport_type_7), Integer.valueOf(R.string.sport_type_8), Integer.valueOf(R.string.sport_type_9), Integer.valueOf(R.string.sport_type_10), Integer.valueOf(R.string.sport_type_11), Integer.valueOf(R.string.sport_type_12), Integer.valueOf(R.string.sport_type_13), Integer.valueOf(R.string.sport_type_14), Integer.valueOf(R.string.sport_type_15), Integer.valueOf(R.string.sport_type_16), Integer.valueOf(R.string.sport_type_17), Integer.valueOf(R.string.sport_type_18), Integer.valueOf(R.string.sport_type_19), Integer.valueOf(R.string.sport_type_20), Integer.valueOf(R.string.sport_type_21), Integer.valueOf(R.string.sport_type_22), Integer.valueOf(R.string.sport_type_23), Integer.valueOf(R.string.sport_type_24), Integer.valueOf(R.string.sport_type_25), Integer.valueOf(R.string.sport_type_26), Integer.valueOf(R.string.sport_type_27), Integer.valueOf(R.string.sport_type_28), Integer.valueOf(R.string.sport_type_29), Integer.valueOf(R.string.sport_type_30), Integer.valueOf(R.string.sport_type_31), Integer.valueOf(R.string.sport_type_32), Integer.valueOf(R.string.sport_type_33), Integer.valueOf(R.string.sport_type_34), Integer.valueOf(R.string.sport_type_35), Integer.valueOf(R.string.sport_type_36), Integer.valueOf(R.string.sport_type_37), Integer.valueOf(R.string.sport_type_38), Integer.valueOf(R.string.sport_type_39), Integer.valueOf(R.string.sport_type_40), Integer.valueOf(R.string.sport_type_41), Integer.valueOf(R.string.sport_type_42), Integer.valueOf(R.string.sport_type_43));

    /* JADX INFO: renamed from: an.e1$a */
    public static final class a implements InterfaceC21114b {
        @Override // p778z9.InterfaceC21114b
        /* JADX INFO: renamed from: a */
        public Object mo1329a(Object obj, Object obj2) {
            return InterfaceC21114b.b.m98633c(this, obj, obj2);
        }

        @Override // p778z9.InterfaceC21114b
        /* JADX INFO: renamed from: b */
        public boolean mo1330b(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            return obj.getClass() == obj2.getClass();
        }

        @Override // p778z9.InterfaceC21114b
        /* JADX INFO: renamed from: c */
        public boolean mo1331c(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            return C15526s.m79938b(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: an.e1$b */
    public static final class b extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1186f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(2);
            this.f1186f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1332b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1186f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1332b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$c */
    public static final class c extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1187f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10) {
            super(2);
            this.f1187f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1333b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1187f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1333b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$d */
    public static final class d extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1188f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10) {
            super(2);
            this.f1188f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1334b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1188f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1334b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$e */
    public static final class e extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1189f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10) {
            super(2);
            this.f1189f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1335b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1189f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1335b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$f */
    public static final class f extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1190f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(2);
            this.f1190f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1336b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1190f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1336b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$g */
    public static final class g extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1191f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10) {
            super(2);
            this.f1191f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1337b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1191f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1337b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$h */
    public static final class h extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1192f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10) {
            super(2);
            this.f1192f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1338b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1192f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1338b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: an.e1$i */
    public static final class i extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f1193f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i10) {
            super(2);
            this.f1193f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m1339b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f1193f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m1339b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: A */
    public static final void m1296A(C19275e.a aVar, C0358c2 c0358c2) throws IllegalAccessException {
        AbstractC1968y6 abstractC1968y6;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1968y6.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1968y6)) {
                    objInvoke = null;
                }
                abstractC1968y6 = (AbstractC1968y6) objInvoke;
                aVar.m93086o(abstractC1968y6);
            } catch (InvocationTargetException unused) {
                abstractC1968y6 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1968y6)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1968y6 = (AbstractC1968y6) interfaceC18964aM93084m;
        }
        if (abstractC1968y6 != null) {
            Context context = aVar.itemView.getContext();
            abstractC1968y6.f9108G.setText(context.getString(R.string.home_sleep));
            abstractC1968y6.f9106E.setImageResource(R.mipmap.home_sleep_icon);
            abstractC1968y6.f9102A.setImageResource(R.mipmap.home_sleep_chart);
            abstractC1968y6.f9109H.setText(context.getString(R.string.home_heart_rate));
            abstractC1968y6.f9107F.setImageResource(R.mipmap.home_heart_icon);
            abstractC1968y6.f9103B.setImageResource(R.mipmap.home_heart_chart);
            int iM1284b = c0358c2.m1284b() / 60;
            int iM1284b2 = c0358c2.m1284b() % 60;
            TextView textView = abstractC1968y6.f9104C;
            CharSequence charSequenceM89480j = C18444a.m89480j(String.valueOf(iM1284b), new ColorSpan("#9C89FF"), 0, 2, null);
            String string = context.getString(R.string.common_hour);
            string.getClass();
            CharSequence charSequenceM89472b = C18444a.m89472b(C18444a.m89472b(charSequenceM89480j, string, C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null), String.valueOf(iM1284b2), C20802q.m97718e(new ColorSpan("#9C89FF")), 0, 4, null);
            String string2 = context.getString(R.string.common_minute);
            string2.getClass();
            textView.setText(C18444a.m89472b(charSequenceM89472b, string2, C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            TextView textView2 = abstractC1968y6.f9105D;
            CharSequence charSequenceM89480j2 = C18444a.m89480j(String.valueOf(c0358c2.m1283a()), new ColorSpan("#FD797F"), 0, 2, null);
            String string3 = context.getString(R.string.common_times_minute);
            string3.getClass();
            textView2.setText(C18444a.m89472b(charSequenceM89480j2, string3, C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
        }
    }

    /* JADX INFO: renamed from: B */
    public static final void m1297B(C19275e.a aVar, C0362d2 c0362d2) throws IllegalAccessException {
        if (c0362d2.m1292c() == -1) {
            return;
        }
        AbstractC1758i7 abstractC1758i7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1758i7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1758i7)) {
                    objInvoke = null;
                }
                AbstractC1758i7 abstractC1758i8 = (AbstractC1758i7) objInvoke;
                aVar.m93086o(abstractC1758i8);
                abstractC1758i7 = abstractC1758i8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1758i7 = (AbstractC1758i7) (interfaceC18964aM93084m instanceof AbstractC1758i7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1758i7 != null) {
            Context context = aVar.itemView.getContext();
            int iM1292c = c0362d2.m1292c() - 1;
            if (iM1292c >= 0) {
                List<Integer> list = f1184a;
                if (iM1292c < list.size()) {
                    abstractC1758i7.f8143A.setImageResource(list.get(iM1292c).intValue());
                    abstractC1758i7.f8152J.setText(context.getString(f1185b.get(iM1292c).intValue()));
                }
            }
            TextView textView = abstractC1758i7.f8151I;
            C21318t0 c21318t0 = C21318t0.f103244a;
            textView.setText(c21318t0.m99339e(c0362d2.m1295f()));
            abstractC1758i7.f8148F.setText(c21318t0.m99337c(c0362d2.m1294e()));
            if (c0362d2.m1293d() > 0) {
                C15518n0 c15518n0 = C15518n0.f83341a;
                String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c0362d2.m1293d() / 100.0f)}, 1));
                abstractC1758i7.f8150H.setText(str + context.getString(R.string.common_kilometer) + WatchConstant.FAT_FS_ROOT + context.getString(R.string.common_hour));
                abstractC1758i7.f8150H.setVisibility(0);
            } else {
                abstractC1758i7.f8150H.setVisibility(8);
            }
            int iM99411g = C21328y0.f103277a.m99411g(C21275b0.f103086a.m99171i("sport_support_steps", 0), iM1292c);
            TextView textView2 = abstractC1758i7.f8147E;
            if (iM99411g != 1) {
                C15518n0 c15518n1 = C15518n0.f83341a;
                textView2.setText(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c0362d2.m1290a() / 1000.0f)}, 1)));
                abstractC1758i7.f8145C.setText("kcal");
            } else {
                C15518n0 c15518n2 = C15518n0.f83341a;
                textView2.setText(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c0362d2.m1291b() / 1000.0f)}, 1)));
                abstractC1758i7.f8145C.setText(context.getString(R.string.common_kilometer));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0146  */
    /* JADX INFO: renamed from: C */
    public static final void m1298C(C19275e.a aVar, C0434v2 c0434v2) throws IllegalAccessException {
        int i10;
        C15836a.f84054a.m80962q("HomeCardSetup").mo80953a("bindStepCard调用: step=" + c0434v2.m1623f() + ", dist=" + c0434v2.m1622e() + ", cal=" + c0434v2.m1620c(), new Object[0]);
        AbstractC1839o7 abstractC1839o7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1839o7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1839o7)) {
                    objInvoke = null;
                }
                AbstractC1839o7 abstractC1839o8 = (AbstractC1839o7) objInvoke;
                aVar.m93086o(abstractC1839o8);
                abstractC1839o7 = abstractC1839o8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1839o7 = (AbstractC1839o7) (interfaceC18964aM93084m instanceof AbstractC1839o7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1839o7 != null) {
            Context context = aVar.itemView.getContext();
            TextView textView = abstractC1839o7.f8528J;
            C15518n0 c15518n0 = C15518n0.f83341a;
            String string = context.getString(R.string.home_target_step);
            string.getClass();
            textView.setText(String.format(string, Arrays.copyOf(new Object[]{String.valueOf(c0434v2.m1624g())}, 1)));
            abstractC1839o7.f8526H.setText(String.valueOf(c0434v2.m1623f()));
            if (c0434v2.m1624g() > 0) {
                abstractC1839o7.f8524F.setProgress((c0434v2.m1623f() / c0434v2.m1624g()) * 100);
            }
            TextView textView2 = abstractC1839o7.f8520B;
            String string2 = context.getString(R.string.home_calories);
            string2.getClass();
            textView2.setText(String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(c0434v2.m1620c() / 1000)}, 1)));
            String strM99409e = C21328y0.f103277a.m99409e(c0434v2.m1622e() / 1000.0f);
            TextView textView3 = abstractC1839o7.f8522D;
            String string3 = context.getString(R.string.home_distance);
            string3.getClass();
            textView3.setText(String.format(string3, Arrays.copyOf(new Object[]{strM99409e.toString()}, 1)));
            if (c0434v2.m1625h() != -1) {
                int iM1625h = c0434v2.m1625h();
                if (iM1625h == 16 || iM1625h == 55) {
                    i10 = R.mipmap.weather_rain;
                } else if (iM1625h == 23) {
                    i10 = R.mipmap.weather_foggy;
                } else if (iM1625h != 24) {
                    switch (iM1625h) {
                        case 0:
                        case 6:
                            i10 = R.mipmap.weather_sun;
                            break;
                        case 1:
                            i10 = R.mipmap.weather_sun_cloudy;
                            break;
                        case 2:
                            i10 = R.mipmap.weather_cloudy;
                            break;
                        case 3:
                        case 4:
                        case 5:
                            i10 = R.mipmap.weather_partly_cloudy;
                            break;
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i10 = R.mipmap.weather_rain;
                            break;
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                            i10 = R.mipmap.weather_snow;
                            break;
                        default:
                            i10 = R.mipmap.weather_unkonwn;
                            break;
                    }
                } else {
                    i10 = R.mipmap.weather_rain;
                }
                abstractC1839o7.f8529K.setImageResource(i10);
                abstractC1839o7.f8530L.setText(c0434v2.m1621d() + "℃");
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static final void m1299D(C19275e.a aVar, C0438w2 c0438w2) throws IllegalAccessException {
        AbstractC1786k7 abstractC1786k7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1786k7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1786k7)) {
                    objInvoke = null;
                }
                AbstractC1786k7 abstractC1786k8 = (AbstractC1786k7) objInvoke;
                aVar.m93086o(abstractC1786k8);
                abstractC1786k7 = abstractC1786k8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1786k7 = (AbstractC1786k7) (interfaceC18964aM93084m instanceof AbstractC1786k7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1786k7 != null) {
            abstractC1786k7.mo8424Q(new C2258g0(EnumC2289r.STRESS, c0438w2.m1626a()));
        }
    }

    /* JADX INFO: renamed from: E */
    public static final void m1300E(C19275e.a aVar, C0442x2 c0442x2) throws IllegalAccessException {
        AbstractC1813m7 abstractC1813m7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1813m7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1813m7)) {
                    objInvoke = null;
                }
                AbstractC1813m7 abstractC1813m8 = (AbstractC1813m7) objInvoke;
                aVar.m93086o(abstractC1813m8);
                abstractC1813m7 = abstractC1813m8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1813m7 = (AbstractC1813m7) (interfaceC18964aM93084m instanceof AbstractC1813m7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1813m7 != null) {
            abstractC1813m7.mo8443Q(new C2261h0(EnumC2289r.BODY_TEMPERATURE, c0442x2.m1627a()));
        }
    }

    /* JADX INFO: renamed from: F */
    public static final void m1301F(C19275e.a aVar, C0446y2 c0446y2) throws IllegalAccessException {
        AbstractC1865q7 abstractC1865q7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1865q7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1865q7)) {
                    objInvoke = null;
                }
                AbstractC1865q7 abstractC1865q8 = (AbstractC1865q7) objInvoke;
                aVar.m93086o(abstractC1865q8);
                abstractC1865q7 = abstractC1865q8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1865q7 = (AbstractC1865q7) (interfaceC18964aM93084m instanceof AbstractC1865q7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1865q7 != null) {
            abstractC1865q7.mo8479Q(new C2264i0(EnumC2289r.URIC_ACID, c0446y2.m1628a()));
        }
    }

    /* JADX INFO: renamed from: G */
    public static final void m1302G(RecyclerView recyclerView) {
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: an.j0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1315m((C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m1303a(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/BloodSugarDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m1304b(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/SleepDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static int m1305c(C0434v2 c0434v2, int i10) {
        c0434v2.getClass();
        return R.layout.home_top_step_card;
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m1306d(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/UricAcidDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e */
    public static int m1307e(C0442x2 c0442x2, int i10) {
        c0442x2.getClass();
        return R.layout.home_temp_card;
    }

    /* JADX INFO: renamed from: f */
    public static C20221e0 m1308f(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/SportDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m1309g(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/HeartRateDetailActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m1310h(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/BloodFatDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: i */
    public static C20221e0 m1311i(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/StressDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j */
    public static C20221e0 m1312j(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/StepDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m1313k(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/MetDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m1314l(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/MenstruationActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m1315m(C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: an.u0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1305c((C0434v2) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0434v2.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0434v2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0434v2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: an.m0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1321s((C0362d2) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0362d2.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0362d2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0362d2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        InterfaceC16571p interfaceC16571p3 = new InterfaceC16571p() { // from class: an.n0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1320r((C0358c2) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0358c2.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0358c2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p3, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0358c2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p3, 2));
        }
        InterfaceC16571p interfaceC16571p4 = new InterfaceC16571p() { // from class: an.o0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1322t((C0351b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0351b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0351b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p4, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0351b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p4, 2));
        }
        InterfaceC16571p interfaceC16571p5 = new InterfaceC16571p() { // from class: an.p0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1323u((C0355c) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0355c.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0355c.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p5, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0355c.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p5, 2));
        }
        InterfaceC16571p interfaceC16571p6 = new InterfaceC16571p() { // from class: an.q0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1307e((C0442x2) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0442x2.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0442x2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p6, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0442x2.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p6, 2));
        }
        int i10 = R.layout.home_blood_card_layout;
        if (Modifier.isInterface(C0347a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0347a.class), new b(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0347a.class), new c(i10));
        }
        int i11 = R.layout.home_uric_acid_card;
        if (Modifier.isInterface(C0446y2.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0446y2.class), new d(i11));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0446y2.class), new e(i11));
        }
        int i12 = R.layout.home_met_card;
        if (Modifier.isInterface(C0425t1.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0425t1.class), new f(i12));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0425t1.class), new g(i12));
        }
        int i13 = R.layout.home_stress_card;
        if (Modifier.isInterface(C0438w2.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0438w2.class), new h(i13));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0438w2.class), new i(i13));
        }
        InterfaceC16571p interfaceC16571p7 = new InterfaceC16571p() { // from class: an.r0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0365e1.m1317o((C0421s1) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0421s1.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0421s1.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p7, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0421s1.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p7, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: an.s0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C0365e1.m1316n((C19275e.a) obj);
            }
        });
        c19275e.m93063Z(new a());
        c19275e.m93055Q(R.id.step_card, new InterfaceC16571p() { // from class: an.t0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1312j((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.rectangle_card, new InterfaceC16571p() { // from class: an.v0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1318p((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.heart_card, new InterfaceC16571p() { // from class: an.w0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1309g((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.sleep_card, new InterfaceC16571p() { // from class: an.x0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1304b((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.sport_card, new InterfaceC16571p() { // from class: an.y0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1308f((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.temp_card, new InterfaceC16571p() { // from class: an.z0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1319q((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.blood_sugar_card, new InterfaceC16571p() { // from class: an.a1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1303a((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.uric_acid_card, new InterfaceC16571p() { // from class: an.b1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1306d((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.blood_fat_card, new InterfaceC16571p() { // from class: an.c1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1310h((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.met_card, new InterfaceC16571p() { // from class: an.d1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1313k((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.stress_card, new InterfaceC16571p() { // from class: an.k0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1311i((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.menstrual_period_card, new InterfaceC16571p() { // from class: an.l0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0365e1.m1314l((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static C20221e0 m1316n(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        InterfaceC0380i0 interfaceC0380i0 = (InterfaceC0380i0) aVar.m93082k();
        if (interfaceC0380i0 instanceof C0434v2) {
            m1298C(aVar, (C0434v2) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0362d2) {
            m1297B(aVar, (C0362d2) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0358c2) {
            m1296A(aVar, (C0358c2) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0351b) {
            m1325w(aVar, (C0351b) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0355c) {
            m1326x(aVar, (C0355c) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0442x2) {
            m1300E(aVar, (C0442x2) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0347a) {
            m1324v(aVar, (C0347a) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0446y2) {
            m1301F(aVar, (C0446y2) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0425t1) {
            m1328z(aVar, (C0425t1) interfaceC0380i0);
        } else if (interfaceC0380i0 instanceof C0438w2) {
            m1299D(aVar, (C0438w2) interfaceC0380i0);
        } else {
            if (!(interfaceC0380i0 instanceof C0421s1)) {
                C16666h.m83504a();
                return null;
            }
            m1327y(aVar, (C0421s1) interfaceC0380i0);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: o */
    public static int m1317o(C0421s1 c0421s1, int i10) {
        c0421s1.getClass();
        return R.layout.home_menstrual_period_card;
    }

    /* JADX INFO: renamed from: p */
    public static C20221e0 m1318p(C19275e.a aVar, int i10) {
        aVar.getClass();
        InterfaceC0380i0 interfaceC0380i0 = (InterfaceC0380i0) aVar.m93082k();
        if (interfaceC0380i0 instanceof C0351b) {
            C19531e.m93722s(C17709h.m86336c("/app/BODetailsActivity"), null, null, 3, null);
        } else if (interfaceC0380i0 instanceof C0355c) {
            C19531e.m93722s(C17709h.m86336c("/app/BPDetailActivity"), null, null, 3, null);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: q */
    public static C20221e0 m1319q(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/TempDetailsActivity"), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: r */
    public static int m1320r(C0358c2 c0358c2, int i10) {
        c0358c2.getClass();
        return R.layout.home_double_card_layout;
    }

    /* JADX INFO: renamed from: s */
    public static int m1321s(C0362d2 c0362d2, int i10) {
        c0362d2.getClass();
        return R.layout.home_sport_card;
    }

    /* JADX INFO: renamed from: t */
    public static int m1322t(C0351b c0351b, int i10) {
        c0351b.getClass();
        return R.layout.home_rectangle_card;
    }

    /* JADX INFO: renamed from: u */
    public static int m1323u(C0355c c0355c, int i10) {
        c0355c.getClass();
        return R.layout.home_rectangle_card;
    }

    /* JADX INFO: renamed from: v */
    public static final void m1324v(C19275e.a aVar, C0347a c0347a) throws IllegalAccessException {
        AbstractC1942w6 abstractC1942w6 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1942w6.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1942w6)) {
                    objInvoke = null;
                }
                AbstractC1942w6 abstractC1942w7 = (AbstractC1942w6) objInvoke;
                aVar.m93086o(abstractC1942w7);
                abstractC1942w6 = abstractC1942w7;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1942w6 = (AbstractC1942w6) (interfaceC18964aM93084m instanceof AbstractC1942w6 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1942w6 != null) {
            abstractC1942w6.mo8523Q(new C2249d0(c0347a.m1265a(), c0347a.m1266b(), c0347a.m1267c(), c0347a.m1268d()));
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m1325w(C19275e.a aVar, C0351b c0351b) throws IllegalAccessException {
        AbstractC1730g7 abstractC1730g7;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1730g7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1730g7)) {
                    objInvoke = null;
                }
                abstractC1730g7 = (AbstractC1730g7) objInvoke;
                aVar.m93086o(abstractC1730g7);
            } catch (InvocationTargetException unused) {
                abstractC1730g7 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1730g7)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1730g7 = (AbstractC1730g7) interfaceC18964aM93084m;
        }
        if (abstractC1730g7 != null) {
            abstractC1730g7.f7980C.setImageResource(R.mipmap.blood_oxygen_icon);
            abstractC1730g7.f7978A.setText(aVar.itemView.getContext().getString(R.string.home_blood_oxygen));
            abstractC1730g7.f7979B.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.valueOf(c0351b.m1269a()), new ColorSpan("#6FE2B0"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "%", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1730g7.f7981D.m69630h(80, c0351b.m1269a());
            abstractC1730g7.f7981D.m69629g(100, 80);
            abstractC1730g7.f7981D.setTextInterval(5);
            abstractC1730g7.f7981D.setColor(C14784f.m76622a(R.color.light_green));
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m1326x(C19275e.a aVar, C0355c c0355c) throws IllegalAccessException {
        AbstractC1730g7 abstractC1730g7;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1730g7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1730g7)) {
                    objInvoke = null;
                }
                abstractC1730g7 = (AbstractC1730g7) objInvoke;
                aVar.m93086o(abstractC1730g7);
            } catch (InvocationTargetException unused) {
                abstractC1730g7 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1730g7)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1730g7 = (AbstractC1730g7) interfaceC18964aM93084m;
        }
        if (abstractC1730g7 != null) {
            abstractC1730g7.f7980C.setImageResource(R.mipmap.blood_pressure_icon);
            abstractC1730g7.f7978A.setText(aVar.itemView.getContext().getString(R.string.home_blood_pressure));
            abstractC1730g7.f7979B.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(c0355c.m1282b() + "-" + c0355c.m1281a(), new ColorSpan("#FF8145"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmHg", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1730g7.f7981D.m69630h(c0355c.m1282b(), c0355c.m1281a());
            abstractC1730g7.f7981D.m69629g(200, 0);
            abstractC1730g7.f7981D.setColor(C14784f.m76622a(R.color.theme_color));
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m1327y(C19275e.a aVar, C0421s1 c0421s1) throws IllegalAccessException {
        AbstractC1674c7 abstractC1674c7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1674c7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1674c7)) {
                    objInvoke = null;
                }
                AbstractC1674c7 abstractC1674c8 = (AbstractC1674c7) objInvoke;
                aVar.m93086o(abstractC1674c8);
                abstractC1674c7 = abstractC1674c8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1674c7 = (AbstractC1674c7) (interfaceC18964aM93084m instanceof AbstractC1674c7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1674c7 != null) {
            abstractC1674c7.f7622A.setText(c0421s1.m1532a());
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m1328z(C19275e.a aVar, C0425t1 c0425t1) throws IllegalAccessException {
        AbstractC1702e7 abstractC1702e7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1702e7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1702e7)) {
                    objInvoke = null;
                }
                AbstractC1702e7 abstractC1702e8 = (AbstractC1702e7) objInvoke;
                aVar.m93086o(abstractC1702e8);
                abstractC1702e7 = abstractC1702e8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1702e7 = (AbstractC1702e7) (interfaceC18964aM93084m instanceof AbstractC1702e7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1702e7 != null) {
            abstractC1702e7.mo8377Q(new C2255f0(EnumC2289r.MET, c0425t1.m1569a()));
        }
    }
}
