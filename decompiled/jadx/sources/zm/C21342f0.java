package zm;

import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.C15518n0;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p409j8.C14800v;
import p508o6.C16666h;
import p765yn.C20803r;

/* JADX INFO: renamed from: zm.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21342f0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final Calendar f103324s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<String> f103325t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<String> f103326u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2058w<List<C21337d>> f103327v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<List<C21337d>> f103328w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2058w<C21344g0> f103329x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2041k0<C21344g0> f103330y;

    /* JADX INFO: renamed from: zm.f0$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103331a;

        static {
            int[] iArr = new int[C21337d.a.values().length];
            try {
                iArr[C21337d.a.MENSTRUAL_PERIOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C21337d.a.OVULATION_PERIOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C21337d.a.OVULATION_DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C21337d.a.SAFE_PERIOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C21337d.a.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C21337d.a.HEADER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f103331a = iArr;
        }
    }

    public C21342f0() {
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(1);
        this.f103324s = calendar;
        InterfaceC2058w<String> interfaceC2058wM8759a = C2045m0.m8759a("");
        this.f103325t = interfaceC2058wM8759a;
        this.f103326u = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<List<C21337d>> interfaceC2058wM8759a2 = C2045m0.m8759a(C20803r.m97725l());
        this.f103327v = interfaceC2058wM8759a2;
        this.f103328w = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<C21344g0> interfaceC2058wM8759a3 = C2045m0.m8759a(new C21344g0(R.string.menstrual_period_menstruation, R.color.menstrual_period));
        this.f103329x = interfaceC2058wM8759a3;
        this.f103330y = C2030f.m8696b(interfaceC2058wM8759a3);
        m99468Y();
        m99469Z();
    }

    /* JADX INFO: renamed from: R */
    public final List<C21337d> m99461R() {
        ArrayList arrayList = new ArrayList();
        C21339e.b bVarM99446d = C21339e.m99446d();
        for (String str : C20803r.m97728o(C14800v.m76699b(R.string.sun), C14800v.m76699b(R.string.mon), C14800v.m76699b(R.string.tue), C14800v.m76699b(R.string.wed), C14800v.m76699b(R.string.thu), C14800v.m76699b(R.string.fri), C14800v.m76699b(R.string.sat))) {
            C21337d c21337d = new C21337d();
            c21337d.m99438j(str);
            c21337d.m99440l(C21337d.a.HEADER);
            arrayList.add(c21337d);
        }
        this.f103324s.set(5, 1);
        int i10 = this.f103324s.get(7);
        int actualMaximum = this.f103324s.getActualMaximum(5);
        Object objClone = this.f103324s.clone();
        objClone.getClass();
        Calendar calendar = (Calendar) objClone;
        calendar.add(2, -1);
        int actualMaximum2 = calendar.getActualMaximum(5);
        for (int i11 = 1; i11 < i10; i11++) {
            C21337d c21337d2 = new C21337d();
            c21337d2.m99437i((actualMaximum2 - i10) + i11 + 1);
            c21337d2.m99439k(calendar.get(2));
            c21337d2.m99441m(calendar.get(1));
            c21337d2.m99440l(C21339e.m99445c(c21337d2.m99433e(), c21337d2.m99431c(), c21337d2.m99429a(), bVarM99446d));
            c21337d2.m99436h(false);
            arrayList.add(c21337d2);
        }
        if (1 <= actualMaximum) {
            int i12 = 1;
            while (true) {
                C21337d c21337d3 = new C21337d();
                c21337d3.m99437i(i12);
                c21337d3.m99439k(this.f103324s.get(2));
                c21337d3.m99441m(this.f103324s.get(1));
                c21337d3.m99440l(C21339e.m99445c(c21337d3.m99433e(), c21337d3.m99431c(), i12, bVarM99446d));
                c21337d3.m99436h(true);
                arrayList.add(c21337d3);
                if (i12 == actualMaximum) {
                    break;
                }
                i12++;
            }
        }
        int size = arrayList.size() - 7;
        Object objClone2 = this.f103324s.clone();
        objClone2.getClass();
        Calendar calendar2 = (Calendar) objClone2;
        calendar2.add(2, 1);
        int i13 = 42 - size;
        if (i13 >= 7) {
            i13 = 35 - size;
        }
        if (1 <= i13) {
            int i14 = 1;
            while (true) {
                C21337d c21337d4 = new C21337d();
                c21337d4.m99437i(i14);
                c21337d4.m99439k(calendar2.get(2));
                c21337d4.m99441m(calendar2.get(1));
                c21337d4.m99440l(C21339e.m99445c(c21337d4.m99433e(), c21337d4.m99431c(), i14, bVarM99446d));
                c21337d4.m99436h(false);
                arrayList.add(c21337d4);
                if (i14 == i13) {
                    break;
                }
                i14++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2041k0<String> m99462S() {
        return this.f103326u;
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<List<C21337d>> m99463T() {
        return this.f103328w;
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<C21344g0> m99464U() {
        return this.f103330y;
    }

    /* JADX INFO: renamed from: V */
    public final void m99465V() {
        this.f103324s.add(2, 1);
        m99468Y();
    }

    /* JADX INFO: renamed from: W */
    public final void m99466W() {
        this.f103324s.add(2, -1);
        m99468Y();
    }

    /* JADX INFO: renamed from: X */
    public final void m99467X(C21337d c21337d) {
        c21337d.getClass();
        m99470a0(c21337d.m99432d());
    }

    /* JADX INFO: renamed from: Y */
    public final void m99468Y() {
        this.f103327v.setValue(m99461R());
        m99471b0();
    }

    /* JADX INFO: renamed from: Z */
    public final void m99469Z() {
        Calendar calendar = Calendar.getInstance();
        m99470a0(C21339e.m99444b(calendar.get(1), calendar.get(2), calendar.get(5)));
    }

    /* JADX INFO: renamed from: a0 */
    public final void m99470a0(C21337d.a aVar) {
        C21344g0 c21344g0;
        switch (aVar == null ? -1 : a.f103331a[aVar.ordinal()]) {
            case -1:
            case 5:
            case 6:
                c21344g0 = new C21344g0(R.string.menstrual_period_safe_period, R.color.black);
                break;
            case 0:
            default:
                C16666h.m83504a();
                return;
            case 1:
                c21344g0 = new C21344g0(R.string.menstrual_period_menstruation, R.color.menstrual_period);
                break;
            case 2:
            case 3:
                c21344g0 = new C21344g0(R.string.menstrual_period_ovulation_period, R.color.ovulation_period);
                break;
            case 4:
                c21344g0 = new C21344g0(R.string.menstrual_period_safe_period, R.color.safe_period);
                break;
        }
        this.f103329x.setValue(c21344g0);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m99471b0() {
        int i10 = this.f103324s.get(1);
        int i11 = this.f103324s.get(2) + 1;
        InterfaceC2058w<String> interfaceC2058w = this.f103325t;
        C15518n0 c15518n0 = C15518n0.f83341a;
        interfaceC2058w.setValue(String.format("%04d/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, 2)));
    }
}
