package com.zijun.zrun.p266ui.home;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1706eb;
import bm.AbstractC1726g3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.SportDetailsActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import nl.C16524w;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p029b7.C1525f;
import p029b7.C1530k;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p048cb.C2160a;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p490n6.C16402c0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p678v9.C19276f;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.C20238t;
import p739xn.InterfaceC20227i;
import p764ym.C20769z0;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class SportDetailsActivity extends AbstractActivityC12349a<AbstractC1726g3> {

    /* JADX INFO: renamed from: j */
    public int f71759j;

    /* JADX INFO: renamed from: k */
    public int f71760k;

    /* JADX INFO: renamed from: n */
    public Map<String, Integer> f71763n;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71757h = new C1066y0(C15512k0.m79893b(C20769z0.class), new C12687g(this), new C12686f(this), new C12688h(null, this));

    /* JADX INFO: renamed from: i */
    public boolean f71758i = true;

    /* JADX INFO: renamed from: l */
    public final List<Integer> f71761l = C20803r.m97728o(Integer.valueOf(R.mipmap.sport_type_1), Integer.valueOf(R.mipmap.sport_type_2), Integer.valueOf(R.mipmap.sport_type_3), Integer.valueOf(R.mipmap.sport_type_4), Integer.valueOf(R.mipmap.sport_type_5), Integer.valueOf(R.mipmap.sport_type_6), Integer.valueOf(R.mipmap.sport_type_7), Integer.valueOf(R.mipmap.sport_type_8), Integer.valueOf(R.mipmap.sport_type_9), Integer.valueOf(R.mipmap.sport_type_10), Integer.valueOf(R.mipmap.sport_type_11), Integer.valueOf(R.mipmap.sport_type_12), Integer.valueOf(R.mipmap.sport_type_13), Integer.valueOf(R.mipmap.sport_type_14), Integer.valueOf(R.mipmap.sport_type_15), Integer.valueOf(R.mipmap.sport_type_16), Integer.valueOf(R.mipmap.sport_type_17), Integer.valueOf(R.mipmap.sport_type_18), Integer.valueOf(R.mipmap.sport_type_19), Integer.valueOf(R.mipmap.sport_type_20), Integer.valueOf(R.mipmap.sport_type_21), Integer.valueOf(R.mipmap.sport_type_22), Integer.valueOf(R.mipmap.sport_type_23), Integer.valueOf(R.mipmap.sport_type_24), Integer.valueOf(R.mipmap.sport_type_25), Integer.valueOf(R.mipmap.sport_type_26), Integer.valueOf(R.mipmap.sport_type_27), Integer.valueOf(R.mipmap.sport_type_28), Integer.valueOf(R.mipmap.sport_type_29), Integer.valueOf(R.mipmap.sport_type_30), Integer.valueOf(R.mipmap.sport_type_31), Integer.valueOf(R.mipmap.sport_type_32), Integer.valueOf(R.mipmap.sport_type_33), Integer.valueOf(R.mipmap.sport_type_34), Integer.valueOf(R.mipmap.sport_type_35), Integer.valueOf(R.mipmap.sport_type_36), Integer.valueOf(R.mipmap.sport_type_37), Integer.valueOf(R.mipmap.sport_type_38), Integer.valueOf(R.mipmap.sport_type_39), Integer.valueOf(R.mipmap.sport_type_40), Integer.valueOf(R.mipmap.sport_type_41), Integer.valueOf(R.mipmap.sport_type_42), Integer.valueOf(R.mipmap.sport_type_43));

    /* JADX INFO: renamed from: m */
    public final List<Integer> f71762m = C20803r.m97728o(Integer.valueOf(R.string.sport_type_0), Integer.valueOf(R.string.sport_type_1), Integer.valueOf(R.string.sport_type_2), Integer.valueOf(R.string.sport_type_3), Integer.valueOf(R.string.sport_type_4), Integer.valueOf(R.string.sport_type_5), Integer.valueOf(R.string.sport_type_6), Integer.valueOf(R.string.sport_type_7), Integer.valueOf(R.string.sport_type_8), Integer.valueOf(R.string.sport_type_9), Integer.valueOf(R.string.sport_type_10), Integer.valueOf(R.string.sport_type_11), Integer.valueOf(R.string.sport_type_12), Integer.valueOf(R.string.sport_type_13), Integer.valueOf(R.string.sport_type_14), Integer.valueOf(R.string.sport_type_15), Integer.valueOf(R.string.sport_type_16), Integer.valueOf(R.string.sport_type_17), Integer.valueOf(R.string.sport_type_18), Integer.valueOf(R.string.sport_type_19), Integer.valueOf(R.string.sport_type_20), Integer.valueOf(R.string.sport_type_21), Integer.valueOf(R.string.sport_type_22), Integer.valueOf(R.string.sport_type_23), Integer.valueOf(R.string.sport_type_24), Integer.valueOf(R.string.sport_type_25), Integer.valueOf(R.string.sport_type_26), Integer.valueOf(R.string.sport_type_27), Integer.valueOf(R.string.sport_type_28), Integer.valueOf(R.string.sport_type_29), Integer.valueOf(R.string.sport_type_30), Integer.valueOf(R.string.sport_type_31), Integer.valueOf(R.string.sport_type_32), Integer.valueOf(R.string.sport_type_33), Integer.valueOf(R.string.sport_type_34), Integer.valueOf(R.string.sport_type_35), Integer.valueOf(R.string.sport_type_36), Integer.valueOf(R.string.sport_type_37), Integer.valueOf(R.string.sport_type_38), Integer.valueOf(R.string.sport_type_39), Integer.valueOf(R.string.sport_type_40), Integer.valueOf(R.string.sport_type_41), Integer.valueOf(R.string.sport_type_42), Integer.valueOf(R.string.sport_type_43));

    /* JADX INFO: renamed from: o */
    public final List<Integer> f71764o = new ArrayList();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.SportDetailsActivity$init$6", m71961f = "SportDetailsActivity.kt", m71962l = {215}, m71963m = "invokeSuspend")
    public static final class C12681a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71765h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SportDetailsActivity f71767a;

            public a(SportDetailsActivity sportDetailsActivity) {
                this.f71767a = sportDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16524w> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71767a.getMBind().f7932E;
                recyclerView.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                C1571b.m8230o(recyclerView, arrayList);
                this.f71767a.m68740b0(list);
                return C20221e0.f100007a;
            }
        }

        public C12681a(InterfaceC2014e<? super C12681a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportDetailsActivity.this.new C12681a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12681a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71765h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16524w>> interfaceC2041k0M97507T = SportDetailsActivity.this.m68737Y().m97507T();
                a aVar = new a(SportDetailsActivity.this);
                this.f71765h = 1;
                if (interfaceC2041k0M97507T.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$b */
    public static final class C12682b extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f71768f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12682b(int i10) {
            super(2);
            this.f71768f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m68742b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f71768f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m68742b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$c */
    public static final class C12683c extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f71769f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12683c(int i10) {
            super(2);
            this.f71769f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m68743b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f71769f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m68743b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$d */
    public static final class C12684d extends OnBindView<CustomDialog> {
        public C12684d(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68744a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68745b(DateWheelLayout dateWheelLayout, SportDetailsActivity sportDetailsActivity, CustomDialog customDialog, View view) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            String str = String.format(Locale.getDefault(), "%s/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(dateWheelLayout.getSelectedYear()), Integer.valueOf(dateWheelLayout.getSelectedMonth())}, 2));
            sportDetailsActivity.f71758i = true;
            sportDetailsActivity.m68737Y().m97508U(dateWheelLayout.getSelectedYear(), dateWheelLayout.getSelectedMonth());
            sportDetailsActivity.getMBind().f7936I.setText(str);
            sportDetailsActivity.getMBind().f7939L.setText(String.format(Locale.getDefault(), "%s/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(dateWheelLayout.getSelectedYear()), Integer.valueOf(dateWheelLayout.getSelectedMonth())}, 2)));
            sportDetailsActivity.getMBind().f7937J.setText(sportDetailsActivity.getString(((Number) sportDetailsActivity.f71762m.get(0)).intValue()));
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final DateWheelLayout dateWheelLayout = (DateWheelLayout) view.findViewById(R.id.wheel_view);
            dateWheelLayout.setDateMode(0);
            dateWheelLayout.m44952q(C2160a.m9180g(1970, 1, 1), C2160a.m9182j());
            dateWheelLayout.setTextColor(C14784f.m76622a(R.color.theme_color));
            dateWheelLayout.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            dateWheelLayout.setCurvedEnabled(true);
            dateWheelLayout.setCurtainEnabled(true);
            dateWheelLayout.setSelectedTextBold(true);
            dateWheelLayout.setTextSize(60.0f);
            dateWheelLayout.setSelectedTextSize(60.0f);
            dateWheelLayout.setCurtainRadius(40.0f);
            dateWheelLayout.setCyclicEnabled(false);
            dateWheelLayout.setDefaultValue(C2160a.m9182j());
            dateWheelLayout.setDateMode(1);
            dateWheelLayout.getYearWheelView().setCurtainCorner(4);
            dateWheelLayout.getMonthWheelView().setCurtainCorner(5);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final SportDetailsActivity sportDetailsActivity = SportDetailsActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: ym.v0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportDetailsActivity.C12684d.m68745b(dateWheelLayout, sportDetailsActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: ym.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportDetailsActivity.C12684d.m68744a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$e */
    public static final class C12685e extends OnBindView<CustomDialog> {
        public C12685e(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68746a(SportDetailsActivity sportDetailsActivity, WheelView wheelView, CustomDialog customDialog, View view) {
            sportDetailsActivity.getMBind().f7937J.setText(String.valueOf(wheelView.getData().get(wheelView.getCurrentPosition())));
            if (wheelView.getCurrentPosition() == 0) {
                sportDetailsActivity.m68737Y().m97508U(sportDetailsActivity.f71759j, sportDetailsActivity.f71760k);
            } else {
                sportDetailsActivity.f71758i = false;
                String strValueOf = String.valueOf(wheelView.getData().get(wheelView.getCurrentPosition()));
                Map map = sportDetailsActivity.f71763n;
                if (map == null) {
                    C15526s.m79949m("map");
                    map = null;
                }
                Integer num = (Integer) map.get(strValueOf);
                if (num != null) {
                    sportDetailsActivity.m68737Y().m97509V(sportDetailsActivity.f71759j, sportDetailsActivity.f71760k, num.intValue());
                }
            }
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68747b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            List list = SportDetailsActivity.this.f71764o;
            SportDetailsActivity sportDetailsActivity = SportDetailsActivity.this;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(sportDetailsActivity.getString(((Number) sportDetailsActivity.f71762m.get(((Number) it.next()).intValue())).intValue()));
            }
            wheelView.setData(arrayList);
            wheelView.setTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            wheelView.setCyclicEnabled(false);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final SportDetailsActivity sportDetailsActivity2 = SportDetailsActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: ym.x0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportDetailsActivity.C12685e.m68746a(sportDetailsActivity2, wheelView, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: ym.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportDetailsActivity.C12685e.m68747b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$f */
    public static final class C12686f extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71772f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12686f(ActivityC12919j activityC12919j) {
            super(0);
            this.f71772f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71772f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$g */
    public static final class C12687g extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71773f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12687g(ActivityC12919j activityC12919j) {
            super(0);
            this.f71773f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71773f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.SportDetailsActivity$h */
    public static final class C12688h extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71774f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71775g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12688h(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71774f = interfaceC16556a;
            this.f71775g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71774f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71775g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68724K(SportDetailsActivity sportDetailsActivity, View view) {
        sportDetailsActivity.m68738Z();
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68725M(final SportDetailsActivity sportDetailsActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_sport;
        if (Modifier.isInterface(C16524w.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16524w.class), new C12682b(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16524w.class), new C12683c(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: ym.u0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SportDetailsActivity.m68726N(this.f101961a, (C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68726N(SportDetailsActivity sportDetailsActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        if (aVar.getItemViewType() == R.layout.item_sport) {
            C16524w c16524w = (C16524w) aVar.m93082k();
            AbstractC1706eb abstractC1706eb = null;
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1706eb.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1706eb)) {
                        objInvoke = null;
                    }
                    AbstractC1706eb abstractC1706eb2 = (AbstractC1706eb) objInvoke;
                    aVar.m93086o(abstractC1706eb2);
                    abstractC1706eb = abstractC1706eb2;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1706eb = (AbstractC1706eb) (interfaceC18964aM93084m instanceof AbstractC1706eb ? interfaceC18964aM93084m : null);
            }
            if (abstractC1706eb != null) {
                ImageView imageView = abstractC1706eb.f7828D;
                imageView.getClass();
                C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(sportDetailsActivity.f71761l.get(c16524w.m83095m() - 1)), imageView).m8039a());
                abstractC1706eb.f7829E.setText(sportDetailsActivity.getString(sportDetailsActivity.f71762m.get(c16524w.m83095m()).intValue()));
                C15518n0 c15518n0 = C15518n0.f83341a;
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c16524w.m83089g() / 1000.0f)}, 1));
                abstractC1706eb.f7826B.setText(str + sportDetailsActivity.getString(R.string.common_kilometer));
                C21318t0 c21318t0 = C21318t0.f103244a;
                abstractC1706eb.f7827C.setText(c21318t0.m99337c(c16524w.m83090h()));
                abstractC1706eb.f7830F.setText(c21318t0.m99339e(c16524w.m83091i()));
                if (c16524w.m83086d() > 0) {
                    String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c16524w.m83086d() / 100.0f)}, 1));
                    abstractC1706eb.f7825A.setText(str2 + sportDetailsActivity.getString(R.string.common_kilometer) + WatchConstant.FAT_FS_ROOT + sportDetailsActivity.getString(R.string.common_hour));
                    abstractC1706eb.f7825A.setVisibility(0);
                } else {
                    abstractC1706eb.f7825A.setVisibility(8);
                }
                int iM99411g = C21328y0.f103277a.m99411g(C21275b0.f103086a.m99171i("sport_support_steps", 0), c16524w.m83095m() - 1);
                TextView textView = abstractC1706eb.f7826B;
                if (iM99411g != 1) {
                    textView.setText(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c16524w.m83088f() / 1000.0f)}, 1)).concat("kcal"));
                } else {
                    textView.setText(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c16524w.m83089g() / 1000.0f)}, 1)) + sportDetailsActivity.getString(R.string.common_kilometer));
                }
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m68727O(SportDetailsActivity sportDetailsActivity, C19276f c19276f) {
        c19276f.getClass();
        c19276f.m93104n(sportDetailsActivity.getColor(R.color.dividing_line));
        c19276f.m93093c(R.layout.item_sport);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m68728P(SportDetailsActivity sportDetailsActivity, View view) {
        sportDetailsActivity.m68739a0();
    }

    /* JADX INFO: renamed from: Y */
    public final C20769z0 m68737Y() {
        return (C20769z0) this.f71757h.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public final void m68738Z() {
        CustomDialog.show(new C12684d(R.layout.date_picker_layout)).setMaskColor(Color.parseColor("#4D000000")).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m68739a0() {
        CustomDialog.show(new C12685e(R.layout.single_picker_layout)).setMaskColor(Color.parseColor("#4D000000")).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m68740b0(List<C16524w> list) {
        List<C16524w> list2 = list;
        Iterator<T> it = list2.iterator();
        int iM83089g = 0;
        while (it.hasNext()) {
            iM83089g += ((C16524w) it.next()).m83089g();
        }
        Iterator<T> it2 = list2.iterator();
        int iM83088f = 0;
        while (it2.hasNext()) {
            iM83088f += ((C16524w) it2.next()).m83088f();
        }
        Iterator<T> it3 = list2.iterator();
        int iM83090h = 0;
        while (it3.hasNext()) {
            iM83090h += ((C16524w) it3.next()).m83090h();
        }
        int size = list.size();
        TextView textView = getMBind().f7928A;
        C15518n0 c15518n0 = C15518n0.f83341a;
        textView.setText(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(iM83089g / 1000.0f)}, 1)) + getString(R.string.common_kilometer));
        getMBind().f7929B.setText(C21318t0.f103244a.m99337c(iM83090h));
        String string = getString(R.string.sport_times, String.valueOf(size));
        string.getClass();
        getMBind().f7930C.setText(string);
        getMBind().f7931D.setText(getString(R.string.sport_total_cal, String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(iM83088f / 1000.0f)}, 1))));
        List<C16524w> list3 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list3, 10));
        Iterator<T> it4 = list3.iterator();
        while (it4.hasNext()) {
            arrayList.add(Integer.valueOf(((C16524w) it4.next()).m83095m()));
        }
        List listM97526R = C20771a0.m97526R(arrayList);
        if (this.f71758i) {
            this.f71764o.clear();
            this.f71764o.add(0, 0);
            this.f71764o.addAll(listM97526R);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sport_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    @SuppressLint({"DefaultLocale", "SetTextI18n"})
    public void init() {
        String string = getString(R.string.home_sport);
        string.getClass();
        Toolbar toolbar = getMBind().f7940M.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        String string2 = getString(R.string.sport_type_1);
        string2.getClass();
        C20232n c20232nM95628a = C20238t.m95628a(string2, 1);
        String string3 = getString(R.string.sport_type_2);
        string3.getClass();
        C20232n c20232nM95628a2 = C20238t.m95628a(string3, 2);
        String string4 = getString(R.string.sport_type_3);
        string4.getClass();
        C20232n c20232nM95628a3 = C20238t.m95628a(string4, 3);
        String string5 = getString(R.string.sport_type_4);
        string5.getClass();
        C20232n c20232nM95628a4 = C20238t.m95628a(string5, 4);
        String string6 = getString(R.string.sport_type_5);
        string6.getClass();
        C20232n c20232nM95628a5 = C20238t.m95628a(string6, 5);
        String string7 = getString(R.string.sport_type_6);
        string7.getClass();
        C20232n c20232nM95628a6 = C20238t.m95628a(string7, 6);
        String string8 = getString(R.string.sport_type_7);
        string8.getClass();
        C20232n c20232nM95628a7 = C20238t.m95628a(string8, 7);
        String string9 = getString(R.string.sport_type_8);
        string9.getClass();
        C20232n c20232nM95628a8 = C20238t.m95628a(string9, 8);
        String string10 = getString(R.string.sport_type_9);
        string10.getClass();
        C20232n c20232nM95628a9 = C20238t.m95628a(string10, 9);
        String string11 = getString(R.string.sport_type_10);
        string11.getClass();
        C20232n c20232nM95628a10 = C20238t.m95628a(string11, 10);
        String string12 = getString(R.string.sport_type_11);
        string12.getClass();
        C20232n c20232nM95628a11 = C20238t.m95628a(string12, 11);
        String string13 = getString(R.string.sport_type_12);
        string13.getClass();
        C20232n c20232nM95628a12 = C20238t.m95628a(string13, 12);
        String string14 = getString(R.string.sport_type_13);
        string14.getClass();
        C20232n c20232nM95628a13 = C20238t.m95628a(string14, 13);
        String string15 = getString(R.string.sport_type_14);
        string15.getClass();
        C20232n c20232nM95628a14 = C20238t.m95628a(string15, 14);
        String string16 = getString(R.string.sport_type_15);
        string16.getClass();
        C20232n c20232nM95628a15 = C20238t.m95628a(string16, 15);
        String string17 = getString(R.string.sport_type_16);
        string17.getClass();
        C20232n c20232nM95628a16 = C20238t.m95628a(string17, 16);
        String string18 = getString(R.string.sport_type_17);
        string18.getClass();
        C20232n c20232nM95628a17 = C20238t.m95628a(string18, 17);
        String string19 = getString(R.string.sport_type_18);
        string19.getClass();
        C20232n c20232nM95628a18 = C20238t.m95628a(string19, 18);
        String string20 = getString(R.string.sport_type_19);
        string20.getClass();
        C20232n c20232nM95628a19 = C20238t.m95628a(string20, 19);
        String string21 = getString(R.string.sport_type_20);
        string21.getClass();
        C20232n c20232nM95628a20 = C20238t.m95628a(string21, 20);
        String string22 = getString(R.string.sport_type_21);
        string22.getClass();
        C20232n c20232nM95628a21 = C20238t.m95628a(string22, 21);
        String string23 = getString(R.string.sport_type_22);
        string23.getClass();
        C20232n c20232nM95628a22 = C20238t.m95628a(string23, 22);
        String string24 = getString(R.string.sport_type_23);
        string24.getClass();
        C20232n c20232nM95628a23 = C20238t.m95628a(string24, 23);
        String string25 = getString(R.string.sport_type_24);
        string25.getClass();
        C20232n c20232nM95628a24 = C20238t.m95628a(string25, 24);
        String string26 = getString(R.string.sport_type_25);
        string26.getClass();
        C20232n c20232nM95628a25 = C20238t.m95628a(string26, 25);
        String string27 = getString(R.string.sport_type_26);
        string27.getClass();
        C20232n c20232nM95628a26 = C20238t.m95628a(string27, 26);
        String string28 = getString(R.string.sport_type_27);
        string28.getClass();
        C20232n c20232nM95628a27 = C20238t.m95628a(string28, 27);
        String string29 = getString(R.string.sport_type_28);
        string29.getClass();
        C20232n c20232nM95628a28 = C20238t.m95628a(string29, 28);
        String string30 = getString(R.string.sport_type_29);
        string30.getClass();
        C20232n c20232nM95628a29 = C20238t.m95628a(string30, 29);
        String string31 = getString(R.string.sport_type_30);
        string31.getClass();
        C20232n c20232nM95628a30 = C20238t.m95628a(string31, 30);
        String string32 = getString(R.string.sport_type_31);
        string32.getClass();
        C20232n c20232nM95628a31 = C20238t.m95628a(string32, 31);
        String string33 = getString(R.string.sport_type_32);
        string33.getClass();
        C20232n c20232nM95628a32 = C20238t.m95628a(string33, 32);
        String string34 = getString(R.string.sport_type_33);
        string34.getClass();
        C20232n c20232nM95628a33 = C20238t.m95628a(string34, 33);
        String string35 = getString(R.string.sport_type_34);
        string35.getClass();
        C20232n c20232nM95628a34 = C20238t.m95628a(string35, 34);
        String string36 = getString(R.string.sport_type_35);
        string36.getClass();
        C20232n c20232nM95628a35 = C20238t.m95628a(string36, 35);
        String string37 = getString(R.string.sport_type_36);
        string37.getClass();
        C20232n c20232nM95628a36 = C20238t.m95628a(string37, 36);
        String string38 = getString(R.string.sport_type_37);
        string38.getClass();
        C20232n c20232nM95628a37 = C20238t.m95628a(string38, 37);
        String string39 = getString(R.string.sport_type_38);
        string39.getClass();
        C20232n c20232nM95628a38 = C20238t.m95628a(string39, 38);
        String string40 = getString(R.string.sport_type_39);
        string40.getClass();
        C20232n c20232nM95628a39 = C20238t.m95628a(string40, 39);
        String string41 = getString(R.string.sport_type_40);
        string41.getClass();
        C20232n c20232nM95628a40 = C20238t.m95628a(string41, 40);
        String string42 = getString(R.string.sport_type_41);
        string42.getClass();
        C20232n c20232nM95628a41 = C20238t.m95628a(string42, 41);
        String string43 = getString(R.string.sport_type_42);
        string43.getClass();
        C20232n c20232nM95628a42 = C20238t.m95628a(string43, 42);
        String string44 = getString(R.string.sport_type_43);
        string44.getClass();
        this.f71763n = C20795m0.m97645k(c20232nM95628a, c20232nM95628a2, c20232nM95628a3, c20232nM95628a4, c20232nM95628a5, c20232nM95628a6, c20232nM95628a7, c20232nM95628a8, c20232nM95628a9, c20232nM95628a10, c20232nM95628a11, c20232nM95628a12, c20232nM95628a13, c20232nM95628a14, c20232nM95628a15, c20232nM95628a16, c20232nM95628a17, c20232nM95628a18, c20232nM95628a19, c20232nM95628a20, c20232nM95628a21, c20232nM95628a22, c20232nM95628a23, c20232nM95628a24, c20232nM95628a25, c20232nM95628a26, c20232nM95628a27, c20232nM95628a28, c20232nM95628a29, c20232nM95628a30, c20232nM95628a31, c20232nM95628a32, c20232nM95628a33, c20232nM95628a34, c20232nM95628a35, c20232nM95628a36, c20232nM95628a37, c20232nM95628a38, c20232nM95628a39, c20232nM95628a40, c20232nM95628a41, c20232nM95628a42, C20238t.m95628a(string44, 43));
        Calendar calendar = Calendar.getInstance();
        this.f71759j = calendar.get(1);
        this.f71760k = calendar.get(2) + 1;
        C15518n0 c15518n0 = C15518n0.f83341a;
        String str = String.format(Locale.getDefault(), "%s/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f71759j), Integer.valueOf(this.f71760k)}, 2));
        getMBind().f7936I.setText(str);
        getMBind().f7939L.setText(str);
        RecyclerView recyclerView = getMBind().f7932E;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8219d(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16567l() { // from class: ym.q0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SportDetailsActivity.m68727O(this.f101919a, (C19276f) obj);
            }
        }), new InterfaceC16571p() { // from class: ym.r0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportDetailsActivity.m68725M(this.f101939a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        getMBind().f7934G.setOnClickListener(new View.OnClickListener() { // from class: ym.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportDetailsActivity.m68728P(this.f101940a, view);
            }
        });
        getMBind().f7935H.setOnClickListener(new View.OnClickListener() { // from class: ym.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportDetailsActivity.m68724K(this.f101960a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12681a(null), 3, null);
    }
}
