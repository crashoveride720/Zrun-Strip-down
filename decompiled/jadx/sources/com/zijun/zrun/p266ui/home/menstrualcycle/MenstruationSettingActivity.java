package com.zijun.zrun.p266ui.home.menstrualcycle;

import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1749hc;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.menstrualcycle.MenstruationSettingActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p048cb.C2160a;
import p048cb.C2161b;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.AbstractC20787i0;
import p765yn.C20796n;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import to.C18910f;
import to.C18912h;
import zm.C21340e0;

/* JADX INFO: loaded from: classes5.dex */
public final class MenstruationSettingActivity extends AbstractActivityC12349a<AbstractC1749hc> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71854h = new C1066y0(C15512k0.m79893b(C12723a.class), new C12721g(this), new C12720f(this), new C12722h(null, this));

    /* JADX INFO: renamed from: i */
    public final String[] f71855i;

    /* JADX INFO: renamed from: j */
    public final String[] f71856j;

    /* JADX INFO: renamed from: k */
    public final String[] f71857k;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$observeViewModel$1", m71961f = "MenstruationSettingActivity.kt", m71962l = {RGLaneInfoModel.DEFAULT_ERROR_ID}, m71963m = "invokeSuspend")
    public static final class C12715a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71858h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MenstruationSettingActivity f71860a;

            public a(MenstruationSettingActivity menstruationSettingActivity) {
                this.f71860a = menstruationSettingActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C21340e0 c21340e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71860a.m68828d0(c21340e0);
                return C20221e0.f100007a;
            }
        }

        public C12715a(InterfaceC2014e<? super C12715a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MenstruationSettingActivity.this.new C12715a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12715a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71858h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C21340e0> interfaceC2041k0M68845W = MenstruationSettingActivity.this.m68827c0().m68845W();
                a aVar = new a(MenstruationSettingActivity.this);
                this.f71858h = 1;
                if (interfaceC2041k0M68845W.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$observeViewModel$2", m71961f = "MenstruationSettingActivity.kt", m71962l = {105}, m71963m = "invokeSuspend")
    public static final class C12716b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71861h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MenstruationSettingActivity f71863a;

            public a(MenstruationSettingActivity menstruationSettingActivity) {
                this.f71863a = menstruationSettingActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC12724b abstractC12724b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (C15526s.m79938b(abstractC12724b, AbstractC12724b.a.f71886a)) {
                    this.f71863a.finish();
                } else {
                    if (!(abstractC12724b instanceof AbstractC12724b.b)) {
                        C16666h.m83504a();
                        return null;
                    }
                    PopTip.show(((AbstractC12724b.b) abstractC12724b).m68859a()).iconError();
                }
                return C20221e0.f100007a;
            }
        }

        public C12716b(InterfaceC2014e<? super C12716b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MenstruationSettingActivity.this.new C12716b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12716b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71861h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<AbstractC12724b> uiEvents = MenstruationSettingActivity.this.m68827c0().getUiEvents();
                a aVar = new a(MenstruationSettingActivity.this);
                this.f71861h = 1;
                if (uiEvents.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$c */
    public static final class C12717c extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21340e0 f71864a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f71865b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MenstruationSettingActivity f71866c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12717c(C21340e0 c21340e0, String str, MenstruationSettingActivity menstruationSettingActivity, int i10) {
            super(i10);
            this.f71864a = c21340e0;
            this.f71865b = str;
            this.f71866c = menstruationSettingActivity;
        }

        /* JADX INFO: renamed from: a */
        public static void m68834a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68835b(MenstruationSettingActivity menstruationSettingActivity, DateWheelLayout dateWheelLayout, CustomDialog customDialog, View view) {
            menstruationSettingActivity.m68827c0().m68851c0(dateWheelLayout.getSelectedYear(), dateWheelLayout.getSelectedMonth(), dateWheelLayout.getSelectedDay());
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final DateWheelLayout dateWheelLayout = (DateWheelLayout) view.findViewById(R.id.wheel_view);
            Calendar calendar = Calendar.getInstance();
            int i10 = calendar.get(1);
            int i11 = calendar.get(2) + 1;
            int i12 = calendar.get(5);
            dateWheelLayout.setDateMode(0);
            dateWheelLayout.m44952q(C2160a.m9180g(1970, 1, 1), C2160a.m9180g(i10, i11, i12));
            dateWheelLayout.setDefaultValue(C2160a.m9180g(this.f71864a.m99453f(), this.f71864a.m99452e(), this.f71864a.m99451d()));
            dateWheelLayout.setTextColor(C14784f.m76622a(R.color.theme_color));
            dateWheelLayout.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            dateWheelLayout.setCurvedEnabled(true);
            dateWheelLayout.setCurtainEnabled(true);
            dateWheelLayout.setSelectedTextBold(true);
            dateWheelLayout.setTextSize(60.0f);
            dateWheelLayout.setSelectedTextSize(60.0f);
            dateWheelLayout.setCurtainRadius(40.0f);
            dateWheelLayout.setCyclicEnabled(false);
            dateWheelLayout.getYearWheelView().setCurtainCorner(4);
            dateWheelLayout.getDayWheelView().setCurtainCorner(5);
            TextView textView = (TextView) view.findViewById(R.id.text_title);
            if (textView != null) {
                textView.setText(this.f71865b);
            }
            Button button = (Button) view.findViewById(R.id.ok_bt);
            if (button != null) {
                final MenstruationSettingActivity menstruationSettingActivity = this.f71866c;
                button.setOnClickListener(new View.OnClickListener() { // from class: zm.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MenstruationSettingActivity.C12717c.m68835b(menstruationSettingActivity, dateWheelLayout, customDialog, view2);
                    }
                });
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.close_iv);
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: zm.z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MenstruationSettingActivity.C12717c.m68834a(customDialog, view2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$d */
    public static final class C12718d extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String[] f71867a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f71868b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l<Integer, C20221e0> f71869c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12718d(String[] strArr, String str, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l, int i10) {
            super(i10);
            this.f71867a = strArr;
            this.f71868b = str;
            this.f71869c = interfaceC16567l;
        }

        /* JADX INFO: renamed from: a */
        public static void m68836a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68837b(WheelView wheelView, InterfaceC16567l interfaceC16567l, CustomDialog customDialog, View view) {
            Object currentItem = wheelView.getCurrentItem();
            currentItem.getClass();
            Integer numM93802v = C19604b0.m93802v((String) currentItem);
            if (numM93802v != null) {
                interfaceC16567l.invoke(numM93802v);
            }
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C20796n.m97695k0(this.f71867a));
            wheelView.setTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            TextView textView = (TextView) view.findViewById(R.id.text_title);
            if (textView != null) {
                textView.setText(this.f71868b);
            }
            Button button = (Button) view.findViewById(R.id.ok_bt);
            if (button != null) {
                final InterfaceC16567l<Integer, C20221e0> interfaceC16567l = this.f71869c;
                button.setOnClickListener(new View.OnClickListener() { // from class: zm.a0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MenstruationSettingActivity.C12718d.m68837b(wheelView, interfaceC16567l, customDialog, view2);
                    }
                });
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.close_iv);
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: zm.b0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MenstruationSettingActivity.C12718d.m68836a(customDialog, view2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$e */
    public static final class C12719e extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21340e0 f71870a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f71871b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MenstruationSettingActivity f71872c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12719e(C21340e0 c21340e0, String str, MenstruationSettingActivity menstruationSettingActivity, int i10) {
            super(i10);
            this.f71870a = c21340e0;
            this.f71871b = str;
            this.f71872c = menstruationSettingActivity;
        }

        /* JADX INFO: renamed from: a */
        public static void m68838a(MenstruationSettingActivity menstruationSettingActivity, TimeWheelLayout timeWheelLayout, CustomDialog customDialog, View view) {
            menstruationSettingActivity.m68827c0().m68856h0(timeWheelLayout.getSelectedHour(), timeWheelLayout.getSelectedMinute());
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68839b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final TimeWheelLayout timeWheelLayout = (TimeWheelLayout) view.findViewById(R.id.wheel_view);
            timeWheelLayout.setTextColor(C14784f.m76622a(R.color.theme_color));
            timeWheelLayout.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            timeWheelLayout.setCurvedEnabled(true);
            timeWheelLayout.setCurtainEnabled(true);
            timeWheelLayout.setSelectedTextBold(true);
            timeWheelLayout.setTextSize(60.0f);
            timeWheelLayout.setSelectedTextSize(60.0f);
            timeWheelLayout.getHourWheelView().setCurtainCorner(4);
            timeWheelLayout.getHourWheelView().setCurtainRadius(40.0f);
            timeWheelLayout.getMinuteWheelView().setCurtainCorner(5);
            timeWheelLayout.getMinuteWheelView().setCurtainRadius(40.0f);
            timeWheelLayout.setDefaultValue(C2161b.m9192h(C18912h.m91900l(this.f71870a.m99458k(), 0, 23), C18912h.m91900l(this.f71870a.m99459l(), 0, 59), 0));
            TextView textView = (TextView) view.findViewById(R.id.text_title);
            if (textView != null) {
                textView.setText(this.f71871b);
            }
            Button button = (Button) view.findViewById(R.id.ok_bt);
            if (button != null) {
                final MenstruationSettingActivity menstruationSettingActivity = this.f71872c;
                button.setOnClickListener(new View.OnClickListener() { // from class: zm.c0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MenstruationSettingActivity.C12719e.m68838a(menstruationSettingActivity, timeWheelLayout, customDialog, view2);
                    }
                });
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.close_iv);
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: zm.d0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MenstruationSettingActivity.C12719e.m68839b(customDialog, view2);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$f */
    public static final class C12720f extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71873f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12720f(ActivityC12919j activityC12919j) {
            super(0);
            this.f71873f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71873f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$g */
    public static final class C12721g extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71874f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12721g(ActivityC12919j activityC12919j) {
            super(0);
            this.f71874f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71874f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationSettingActivity$h */
    public static final class C12722h extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71875f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71876g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12722h(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71875f = interfaceC16556a;
            this.f71876g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71875f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71876g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    public MenstruationSettingActivity() {
        C18910f c18910f = new C18910f(2, 10);
        ArrayList arrayList = new ArrayList(C20804s.m97735v(c18910f, 10));
        Iterator<Integer> it = c18910f.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
        }
        this.f71855i = (String[]) arrayList.toArray(new String[0]);
        C18910f c18910f2 = new C18910f(20, 35);
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(c18910f2, 10));
        Iterator<Integer> it2 = c18910f2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(String.valueOf(((AbstractC20787i0) it2).nextInt()));
        }
        this.f71856j = (String[]) arrayList2.toArray(new String[0]);
        C18910f c18910f3 = new C18910f(1, 3);
        ArrayList arrayList3 = new ArrayList(C20804s.m97735v(c18910f3, 10));
        Iterator<Integer> it3 = c18910f3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(String.valueOf(((AbstractC20787i0) it3).nextInt()));
        }
        this.f71857k = (String[]) arrayList3.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68809K(MenstruationSettingActivity menstruationSettingActivity, int i10) {
        menstruationSettingActivity.m68827c0().m68853e0(i10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static void m68810M(MenstruationSettingActivity menstruationSettingActivity, View view) {
        menstruationSettingActivity.m68827c0().m68848Z();
    }

    /* JADX INFO: renamed from: N */
    public static void m68811N(MenstruationSettingActivity menstruationSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        menstruationSettingActivity.m68827c0().m68857i0(z10);
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m68812O(MenstruationSettingActivity menstruationSettingActivity, int i10) {
        menstruationSettingActivity.m68827c0().m68852d0(i10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m68813P(final MenstruationSettingActivity menstruationSettingActivity, View view) {
        String string = menstruationSettingActivity.getString(R.string.menstrual_period_cycle_length);
        string.getClass();
        menstruationSettingActivity.m68830g0(string, menstruationSettingActivity.f71856j, menstruationSettingActivity.m68827c0().m68845W().getValue().m99450c(), new InterfaceC16567l() { // from class: zm.o
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MenstruationSettingActivity.m68821X(this.f103342a, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    public static void m68814Q(final MenstruationSettingActivity menstruationSettingActivity, View view) {
        String string = menstruationSettingActivity.getString(R.string.menstrual_period_menstruation_length);
        string.getClass();
        menstruationSettingActivity.m68830g0(string, menstruationSettingActivity.f71855i, menstruationSettingActivity.m68827c0().m68845W().getValue().m99455h(), new InterfaceC16567l() { // from class: zm.m
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MenstruationSettingActivity.m68809K(this.f103340a, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: R */
    public static void m68815R(MenstruationSettingActivity menstruationSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        menstruationSettingActivity.m68827c0().m68855g0(z10);
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m68816S(MenstruationSettingActivity menstruationSettingActivity, int i10) {
        menstruationSettingActivity.m68827c0().m68854f0(i10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static void m68817T(MenstruationSettingActivity menstruationSettingActivity, View view) {
        String string = menstruationSettingActivity.getString(R.string.menstrual_period_last_menstrual_period);
        string.getClass();
        menstruationSettingActivity.m68829f0(string);
    }

    /* JADX INFO: renamed from: U */
    public static void m68818U(final MenstruationSettingActivity menstruationSettingActivity, View view) {
        String string = menstruationSettingActivity.getString(R.string.menstrual_period_menstruation_remind);
        string.getClass();
        menstruationSettingActivity.m68830g0(string, menstruationSettingActivity.f71857k, menstruationSettingActivity.m68827c0().m68845W().getValue().m99456i(), new InterfaceC16567l() { // from class: zm.x
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MenstruationSettingActivity.m68816S(this.f103351a, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: V */
    public static void m68819V(MenstruationSettingActivity menstruationSettingActivity, View view) {
        String string = menstruationSettingActivity.getString(R.string.menstrual_periodn_remind_time);
        string.getClass();
        menstruationSettingActivity.m68831h0(string);
    }

    /* JADX INFO: renamed from: W */
    public static void m68820W(final MenstruationSettingActivity menstruationSettingActivity, View view) {
        String string = menstruationSettingActivity.getString(R.string.menstrual_period_ovulation_remind);
        string.getClass();
        menstruationSettingActivity.m68830g0(string, menstruationSettingActivity.f71857k, menstruationSettingActivity.m68827c0().m68845W().getValue().m99454g(), new InterfaceC16567l() { // from class: zm.n
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MenstruationSettingActivity.m68812O(this.f103341a, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public static C20221e0 m68821X(MenstruationSettingActivity menstruationSettingActivity, int i10) {
        menstruationSettingActivity.m68827c0().m68850b0(i10);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e0 */
    private final void m68824e0() {
        AbstractC1749hc mBind = getMBind();
        mBind.f8064K.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: zm.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                MenstruationSettingActivity.m68815R(this.f103343a, compoundButton, z10);
            }
        });
        mBind.f8065L.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: zm.q
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                MenstruationSettingActivity.m68811N(this.f103344a, compoundButton, z10);
            }
        });
        mBind.f8060G.setOnClickListener(new View.OnClickListener() { // from class: zm.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68814Q(this.f103345a, view);
            }
        });
        mBind.f8056C.setOnClickListener(new View.OnClickListener() { // from class: zm.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68813P(this.f103346a, view);
            }
        });
        mBind.f8057D.setOnClickListener(new View.OnClickListener() { // from class: zm.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68817T(this.f103347a, view);
            }
        });
        mBind.f8058E.setOnClickListener(new View.OnClickListener() { // from class: zm.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68818U(this.f103348a, view);
            }
        });
        mBind.f8059F.setOnClickListener(new View.OnClickListener() { // from class: zm.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68820W(this.f103349a, view);
            }
        });
        mBind.f8061H.setOnClickListener(new View.OnClickListener() { // from class: zm.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68819V(this.f103350a, view);
            }
        });
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12715a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12716b(null), 3, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final String m68825a0(int i10, int i11, int i12) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%04d/%02d/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)}, 3));
    }

    /* JADX INFO: renamed from: b0 */
    public final String m68826b0(int i10, int i11) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, 2));
    }

    /* JADX INFO: renamed from: c0 */
    public final C12723a m68827c0() {
        return (C12723a) this.f71854h.getValue();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m68828d0(C21340e0 c21340e0) {
        AbstractC1749hc mBind = getMBind();
        if (mBind.f8064K.isChecked() != c21340e0.m99457j()) {
            mBind.f8064K.setChecked(c21340e0.m99457j());
        }
        if (mBind.f8065L.isChecked() != c21340e0.m99460m()) {
            mBind.f8065L.setChecked(c21340e0.m99460m());
        }
        LinearLayout linearLayout = mBind.f8062I;
        linearLayout.getClass();
        linearLayout.setVisibility(c21340e0.m99457j() ? 0 : 8);
        LinearLayout linearLayout2 = mBind.f8055B;
        linearLayout2.getClass();
        linearLayout2.setVisibility(c21340e0.m99457j() ? 0 : 8);
        LinearLayout linearLayout3 = mBind.f8063J;
        linearLayout3.getClass();
        linearLayout3.setVisibility(c21340e0.m99460m() ? 0 : 8);
        mBind.f8070Q.setText(String.valueOf(c21340e0.m99455h()));
        mBind.f8066M.setText(String.valueOf(c21340e0.m99450c()));
        mBind.f8067N.setText(m68825a0(c21340e0.m99453f(), c21340e0.m99452e(), c21340e0.m99451d()));
        mBind.f8068O.setText(String.valueOf(c21340e0.m99456i()));
        mBind.f8069P.setText(String.valueOf(c21340e0.m99454g()));
        mBind.f8071R.setText(m68826b0(c21340e0.m99458k(), c21340e0.m99459l()));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68829f0(String str) {
        CustomDialog.show(new C12717c(m68827c0().m68845W().getValue(), str, this, R.layout.date_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68830g0(String str, String[] strArr, int i10, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l) {
        CustomDialog.show(new C12718d(strArr, str, interfaceC16567l, R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.uf_menstsetting_activity1;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m68831h0(String str) {
        CustomDialog.show(new C12719e(m68827c0().m68845W().getValue(), str, this, R.layout.h_m_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.badge_settings_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8072S.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        TextView textView = getMBind().f8072S.f8959B;
        textView.setText(getString(R.string.common_save));
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: zm.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationSettingActivity.m68810M(this.f103339a, view);
            }
        });
        m68824e0();
        observeViewModel();
    }
}
