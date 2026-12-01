package com.zijun.zrun.p266ui.sport;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bb.InterfaceC1573b;
import bm.AbstractC1762ib;
import bm.AbstractC1782k3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.sport.SportRecordsActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import ml.InterfaceC16093i5;
import nl.C16525x;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p012ab.DialogC0173a;
import p048cb.C2160a;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p583qj.C17709h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;

/* JADX INFO: loaded from: classes5.dex */
public final class SportRecordsActivity extends AbstractActivityC12349a<AbstractC1782k3> {

    /* JADX INFO: renamed from: h */
    public final SimpleDateFormat f72351h = new SimpleDateFormat("MM/dd HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: i */
    public int f72352i;

    /* JADX INFO: renamed from: j */
    public int f72353j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordsActivity$deleteRecord$1", m71961f = "SportRecordsActivity.kt", m71962l = {128}, m71963m = "invokeSuspend")
    public static final class C12835a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72354h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16525x f72356j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordsActivity$a$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordsActivity$deleteRecord$1$1", m71961f = "SportRecordsActivity.kt", m71962l = {129}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72357h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C16525x f72358i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C16525x c16525x, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72358i = c16525x;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72358i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72357h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16093i5 interfaceC16093i5Mo66923A = C17726d0.f90531a.m86442b().mo66923A();
                    int iM83104d = this.f72358i.m83104d();
                    this.f72357h = 1;
                    if (interfaceC16093i5Mo66923A.mo81878a(iM83104d, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12835a(C16525x c16525x, InterfaceC2014e<? super C12835a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72356j = c16525x;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportRecordsActivity.this.new C12835a(this.f72356j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12835a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72354h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f72356j, null);
                this.f72354h = 1;
                if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            PopTip.show(R.string.sport_deleted);
            SportRecordsActivity.this.m69311U();
            return C20221e0.f100007a;
        }
    }

    public SportRecordsActivity() {
        Calendar calendar = Calendar.getInstance();
        this.f72352i = calendar.get(1);
        this.f72353j = calendar.get(2) + 1;
    }

    /* JADX INFO: renamed from: K */
    public static int m69302K(C16525x c16525x, int i10) {
        c16525x.getClass();
        return R.layout.item_sport_record;
    }

    /* JADX INFO: renamed from: M */
    public static void m69303M(SportRecordsActivity sportRecordsActivity, int i10, int i11, int i12) {
        sportRecordsActivity.f72352i = i10;
        sportRecordsActivity.f72353j = i11;
        sportRecordsActivity.m69311U();
    }

    /* JADX INFO: renamed from: N */
    public static void m69304N(SportRecordsActivity sportRecordsActivity, View view) {
        sportRecordsActivity.m69312V();
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m69305O(SportRecordsActivity sportRecordsActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        sportRecordsActivity.m69310T((C16525x) aVar.m93082k());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m69306P(final SportRecordsActivity sportRecordsActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: kn.i0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SportRecordsActivity.m69302K((C16525x) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16525x.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16525x.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16525x.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: kn.j0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SportRecordsActivity.m69308R(this.f83267a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.card_record, new InterfaceC16571p() { // from class: kn.k0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportRecordsActivity.m69307Q((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.tv_delete, new InterfaceC16571p() { // from class: kn.l0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportRecordsActivity.m69305O(this.f83270a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m69307Q(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/SportRecordDetailsActivity").m93735w("extra_sport_record_id", ((C16525x) aVar.m93082k()).m83104d()), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m69308R(SportRecordsActivity sportRecordsActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C16525x c16525x = (C16525x) aVar.m93082k();
        AbstractC1762ib abstractC1762ib = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1762ib.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1762ib)) {
                    objInvoke = null;
                }
                AbstractC1762ib abstractC1762ib2 = (AbstractC1762ib) objInvoke;
                aVar.m93086o(abstractC1762ib2);
                abstractC1762ib = abstractC1762ib2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1762ib = (AbstractC1762ib) (interfaceC18964aM93084m instanceof AbstractC1762ib ? interfaceC18964aM93084m : null);
        }
        if (abstractC1762ib != null) {
            EnumC12842b enumC12842bM69392a = EnumC12842b.f72442f.m69392a(c16525x.m83106f());
            abstractC1762ib.f8166B.setImageResource(enumC12842bM69392a.m69388d());
            abstractC1762ib.f8172H.setText(sportRecordsActivity.getString(R.string.sport_outdoor_type, sportRecordsActivity.getString(c16525x.m83105e() ? R.string.sport_indoor : R.string.sport_outdoor), sportRecordsActivity.getString(enumC12842bM69392a.m69390f())));
            abstractC1762ib.f8171G.setText(sportRecordsActivity.f72351h.format(new Date(c16525x.m83107g())));
            TextView textView = abstractC1762ib.f8168D;
            C15518n0 c15518n0 = C15518n0.f83341a;
            Locale locale = Locale.US;
            textView.setText(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(((double) c16525x.m83102b()) / 1000.0d)}, 1)));
            abstractC1762ib.f8169E.setText(SportActivity.f72265w.m69268a(c16525x.m83103c()));
            abstractC1762ib.f8170F.setText(String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c16525x.m83103c() > 0 ? (((double) c16525x.m83102b()) / 1000.0d) / (((double) c16525x.m83103c()) / 3600.0d) : 0.0d)}, 1)));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public final void m69310T(C16525x c16525x) {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12835a(c16525x, null), 3, null);
    }

    /* JADX INFO: renamed from: U */
    public final void m69311U() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.f72352i, this.f72353j - 1, 1, 0, 0, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(this.f72352i, this.f72353j - 1, 1, 0, 0, 0);
        calendar2.set(14, 0);
        calendar2.add(2, 1);
        long timeInMillis2 = calendar2.getTimeInMillis() - 1;
        getMBind().f8263J.setText(getString(R.string.sport_month_year_format, Integer.valueOf(this.f72352i), Integer.valueOf(this.f72353j)));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12836b(timeInMillis, timeInMillis2, null), 3, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m69312V() {
        Calendar calendar = Calendar.getInstance();
        DialogC0173a dialogC0173a = new DialogC0173a(this);
        dialogC0173a.setTitle(getString(R.string.sport_pick_year_month));
        dialogC0173a.m799C().setDateMode(1);
        dialogC0173a.m799C().m44953r(C2160a.m9180g(2020, 1, 1), C2160a.m9180g(calendar.get(1), calendar.get(2) + 1, 1), C2160a.m9180g(this.f72352i, this.f72353j, 1));
        dialogC0173a.m800D(new InterfaceC1573b() { // from class: kn.m0
            @Override // bb.InterfaceC1573b
            /* JADX INFO: renamed from: a */
            public final void mo8236a(int i10, int i11, int i12) {
                SportRecordsActivity.m69303M(this.f83272a, i10, i11, i12);
            }
        });
        dialogC0173a.show();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sport_records;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99216b()) {
            finish();
            return;
        }
        String string = getString(R.string.sport_records_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8257D.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f8256C;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: kn.g0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportRecordsActivity.m69306P(this.f83262a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        getMBind().f8255B.setOnClickListener(new View.OnClickListener() { // from class: kn.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRecordsActivity.m69304N(this.f83264a, view);
            }
        });
        m69311U();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordsActivity$loadMonth$1", m71961f = "SportRecordsActivity.kt", m71962l = {149}, m71963m = "invokeSuspend")
    public static final class C12836b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72359h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f72361j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f72362k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12836b(long j10, long j11, InterfaceC2014e<? super C12836b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72361j = j10;
            this.f72362k = j11;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportRecordsActivity.this.new C12836b(this.f72361j, this.f72362k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12836b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72359h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f72361j, this.f72362k, null);
                this.f72359h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            List list = (List) obj;
            SportRecordsActivity.this.getMBind().f8259F.setText(SportRecordsActivity.this.getString(R.string.sport_month_count, C13431b.m71958e(list.size())));
            List list2 = list;
            Iterator it = list2.iterator();
            int iM83102b = 0;
            while (it.hasNext()) {
                iM83102b += ((C16525x) it.next()).m83102b();
            }
            Iterator it2 = list2.iterator();
            int iM83103c = 0;
            while (it2.hasNext()) {
                iM83103c += ((C16525x) it2.next()).m83103c();
            }
            Iterator it3 = list2.iterator();
            int iM83101a = 0;
            while (it3.hasNext()) {
                iM83101a += ((C16525x) it3.next()).m83101a();
            }
            TextView textView = SportRecordsActivity.this.getMBind().f8261H;
            C15518n0 c15518n0 = C15518n0.f83341a;
            textView.setText(String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{C13431b.m71956c(((double) iM83102b) / 1000.0d)}, 1)));
            SportRecordsActivity.this.getMBind().f8262I.setText(SportRecordsActivity.this.getString(R.string.sport_duration_hm, C13431b.m71958e(iM83103c / 3600), C13431b.m71958e((iM83103c % 3600) / 60)));
            SportRecordsActivity.this.getMBind().f8260G.setText(String.valueOf(iM83101a));
            SportRecordsActivity.this.getMBind().f8258E.setVisibility(list.isEmpty() ? 0 : 8);
            RecyclerView recyclerView = SportRecordsActivity.this.getMBind().f8256C;
            recyclerView.getClass();
            C1571b.m8230o(recyclerView, list);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportRecordsActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportRecordsActivity$loadMonth$1$records$1", m71961f = "SportRecordsActivity.kt", m71962l = {BNExpandConstraintLayout.MIN_DISTANCE}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super List<? extends C16525x>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72363h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f72364i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ long f72365j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j10, long j11, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72364i = j10;
                this.f72365j = j11;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72364i, this.f72365j, interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<C16525x>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72363h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16093i5 interfaceC16093i5Mo66923A = C17726d0.f90531a.m86442b().mo66923A();
                long j10 = this.f72364i;
                long j11 = this.f72365j;
                this.f72363h = 1;
                Object objMo81882e = interfaceC16093i5Mo66923A.mo81882e(j10, j11, this);
                return objMo81882e == objM10689f ? objM10689f : objMo81882e;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<? extends C16525x>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super List<C16525x>>) interfaceC2014e);
            }
        }
    }
}
