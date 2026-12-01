package com.zijun.zrun.p266ui.device.moreSetting;

import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import bm.AbstractC1725g2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.NotDisturbModel;
import com.zijun.zrun.p266ui.device.moreSetting.MoreSettingActivity;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.AbstractC17776y;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class MoreSettingActivity extends AbstractActivityC12349a<AbstractC1725g2> {

    /* JADX INFO: renamed from: h */
    public NotDisturbModel f70891h;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$observeBleEvents$1", m71961f = "MoreSettingActivity.kt", m71962l = {145}, m71963m = "invokeSuspend")
    public static final class C12574a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70892h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MoreSettingActivity f70894a;

            public a(MoreSettingActivity moreSettingActivity) {
                this.f70894a = moreSettingActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17776y.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70894a.m68139c0(bVar.m86986a());
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$a$b */
        public static final class b implements InterfaceC2026d<Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f70895a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$a$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f70896a;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$a$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$observeBleEvents$1$invokeSuspend$$inlined$filterIsInstance$1$2", m71961f = "MoreSettingActivity.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21627a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f70897h;

                    /* JADX INFO: renamed from: i */
                    public int f70898i;

                    /* JADX INFO: renamed from: j */
                    public Object f70899j;

                    /* JADX INFO: renamed from: k */
                    public Object f70900k;

                    /* JADX INFO: renamed from: m */
                    public Object f70902m;

                    /* JADX INFO: renamed from: n */
                    public Object f70903n;

                    /* JADX INFO: renamed from: o */
                    public int f70904o;

                    public C21627a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f70897h = obj;
                        this.f70898i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f70896a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21627a c21627a;
                    if (interfaceC2014e instanceof C21627a) {
                        c21627a = (C21627a) interfaceC2014e;
                        int i10 = c21627a.f70898i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21627a.f70898i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21627a = new C21627a(interfaceC2014e);
                        }
                    } else {
                        c21627a = new C21627a(interfaceC2014e);
                    }
                    Object obj2 = c21627a.f70897h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21627a.f70898i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f70896a;
                        if (obj instanceof AbstractC17776y.b) {
                            c21627a.f70899j = C13441l.m71974a(obj);
                            c21627a.f70900k = C13441l.m71974a(c21627a);
                            c21627a.f70902m = C13441l.m71974a(obj);
                            c21627a.f70903n = C13441l.m71974a(interfaceC2028e);
                            c21627a.f70904o = 0;
                            c21627a.f70898i = 1;
                            if (interfaceC2028e.emit(obj, c21627a) == objM10689f) {
                                return objM10689f;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
            }

            public b(InterfaceC2026d interfaceC2026d) {
                this.f70895a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Object> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f70895a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public C12574a(InterfaceC2014e<? super C12574a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MoreSettingActivity.this.new C12574a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12574a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70892h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86779E1());
                a aVar = new a(MoreSettingActivity.this);
                this.f70892h = 1;
                if (bVar.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$b */
    public static final class C12575b extends OnBindView<CustomDialog> {
        public C12575b(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68141a(TimeWheelLayout timeWheelLayout, MoreSettingActivity moreSettingActivity, CustomDialog customDialog, View view) {
            int selectedHour = timeWheelLayout.getSelectedHour();
            int selectedMinute = timeWheelLayout.getSelectedMinute();
            C15836a.f84054a.m80962q(moreSettingActivity.getTAG()).mo80953a("选择的时间：" + selectedHour + "  " + selectedMinute, new Object[0]);
            NotDisturbModel notDisturbModel = moreSettingActivity.f70891h;
            notDisturbModel.getClass();
            notDisturbModel.setEndHour(selectedHour);
            NotDisturbModel notDisturbModel2 = moreSettingActivity.f70891h;
            notDisturbModel2.getClass();
            notDisturbModel2.setEndMinute(selectedMinute);
            C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
            NotDisturbModel notDisturbModel3 = moreSettingActivity.f70891h;
            notDisturbModel3.getClass();
            c17762rM86958a.m86822R3(notDisturbModel3);
            C21275b0 c21275b0 = C21275b0.f103086a;
            NotDisturbModel notDisturbModel4 = moreSettingActivity.f70891h;
            notDisturbModel4.getClass();
            c21275b0.m99177r("not_disturb_model", notDisturbModel4);
            TextView textView = moreSettingActivity.getMBind().f7916E;
            C15518n0 c15518n0 = C15518n0.f83341a;
            textView.setText(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(selectedHour), Integer.valueOf(selectedMinute)}, 2)));
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68142b(CustomDialog customDialog, View view) {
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
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final MoreSettingActivity moreSettingActivity = MoreSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: rm.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12575b.m68141a(timeWheelLayout, moreSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: rm.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12575b.m68142b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$c */
    public static final class C12576c extends OnBindView<CustomDialog> {
        public C12576c(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68143a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68144b(TimeWheelLayout timeWheelLayout, MoreSettingActivity moreSettingActivity, CustomDialog customDialog, View view) {
            int selectedHour = timeWheelLayout.getSelectedHour();
            int selectedMinute = timeWheelLayout.getSelectedMinute();
            C15836a.f84054a.m80962q(moreSettingActivity.getTAG()).mo80953a("选择的时间：" + selectedHour + "  " + selectedMinute, new Object[0]);
            NotDisturbModel notDisturbModel = moreSettingActivity.f70891h;
            notDisturbModel.getClass();
            notDisturbModel.setStartHour(selectedHour);
            NotDisturbModel notDisturbModel2 = moreSettingActivity.f70891h;
            notDisturbModel2.getClass();
            notDisturbModel2.setStartMinute(selectedMinute);
            C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
            NotDisturbModel notDisturbModel3 = moreSettingActivity.f70891h;
            notDisturbModel3.getClass();
            c17762rM86958a.m86822R3(notDisturbModel3);
            C21275b0 c21275b0 = C21275b0.f103086a;
            NotDisturbModel notDisturbModel4 = moreSettingActivity.f70891h;
            notDisturbModel4.getClass();
            c21275b0.m99177r("not_disturb_model", notDisturbModel4);
            TextView textView = moreSettingActivity.getMBind().f7918G;
            C15518n0 c15518n0 = C15518n0.f83341a;
            textView.setText(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(selectedHour), Integer.valueOf(selectedMinute)}, 2)));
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
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final MoreSettingActivity moreSettingActivity = MoreSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: rm.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12576c.m68144b(timeWheelLayout, moreSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: rm.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12576c.m68143a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$d */
    public static final class C12577d extends OnBindView<CustomDialog> {
        public C12577d(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68145a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68146b(WheelView wheelView, MoreSettingActivity moreSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            boolean zM79938b = C15526s.m79938b(str, moreSettingActivity.getString(R.string.common_metric_units));
            C21275b0.f103086a.m99175p("length_unit", Integer.valueOf(!zM79938b ? 1 : 0));
            moreSettingActivity.getMBind().f7915D.setText(str);
            C17762r.f90892k1.m86958a().m86842W3(zM79938b);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C20803r.m97730q(MoreSettingActivity.this.getString(R.string.common_metric_units), MoreSettingActivity.this.getString(R.string.common_imperial_units)));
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
            final MoreSettingActivity moreSettingActivity = MoreSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: rm.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12577d.m68146b(wheelView, moreSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: rm.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12577d.m68145a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$e */
    public static final class C12578e extends OnBindView<CustomDialog> {
        public C12578e(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68147a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68148b(WheelView wheelView, MoreSettingActivity moreSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C21275b0.f103086a.m99175p("screen_time", Integer.valueOf(wheelView.getCurrentPosition() + 1));
            moreSettingActivity.getMBind().f7923L.setText(str);
            C17762r.f90892k1.m86958a().m86862b4(wheelView.getCurrentPosition() + 1);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C20796n.m97697m0(new String[]{"6s", "10s", "15s", "20s", "30s"}));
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
            final MoreSettingActivity moreSettingActivity = MoreSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: rm.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12578e.m68148b(wheelView, moreSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: rm.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12578e.m68147a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.moreSetting.MoreSettingActivity$f */
    public static final class C12579f extends OnBindView<CustomDialog> {
        public C12579f(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68149a(WheelView wheelView, MoreSettingActivity moreSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            int i10 = !C15526s.m79938b(str, moreSettingActivity.getString(R.string.common_12h)) ? 1 : 0;
            C21275b0.f103086a.m99175p("time_mode", Integer.valueOf(i10));
            moreSettingActivity.getMBind().f7926O.setText(str);
            C17762r.f90892k1.m86958a().m86882g4(i10 == 1);
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68150b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C20803r.m97730q(MoreSettingActivity.this.getString(R.string.common_12h), MoreSettingActivity.this.getString(R.string.common_24h)));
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
            final MoreSettingActivity moreSettingActivity = MoreSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: rm.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12579f.m68149a(wheelView, moreSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: rm.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MoreSettingActivity.C12579f.m68150b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68122K(MoreSettingActivity moreSettingActivity, View view) {
        moreSettingActivity.m68137a0();
    }

    /* JADX INFO: renamed from: M */
    public static void m68123M(MoreSettingActivity moreSettingActivity, View view) {
        if (C17762r.f90892k1.m86958a().m86784F2()) {
            C19531e.m93722s(C17709h.m86336c("/app/UpgradeActivity"), null, null, 3, null);
        } else {
            PopTip.show(moreSettingActivity.getString(R.string.device_not_connected)).iconError();
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m68124N(MoreSettingActivity moreSettingActivity, View view) {
        moreSettingActivity.m68136Z();
    }

    /* JADX INFO: renamed from: O */
    public static void m68125O(MoreSettingActivity moreSettingActivity, View view) {
        moreSettingActivity.m68134X();
    }

    /* JADX INFO: renamed from: P */
    public static void m68126P(MoreSettingActivity moreSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        C21275b0.f103086a.m99175p("raise_wrist_switch", Boolean.valueOf(z10));
        C15836a.f84054a.m80962q(moreSettingActivity.getTAG()).mo80953a("抬手亮屏开关：" + z10, new Object[0]);
        C17762r.f90892k1.m86958a().m86854Z3(z10);
    }

    /* JADX INFO: renamed from: Q */
    public static void m68127Q(MoreSettingActivity moreSettingActivity, View view) {
        moreSettingActivity.m68135Y();
    }

    /* JADX INFO: renamed from: R */
    public static void m68128R(MoreSettingActivity moreSettingActivity, View view) {
        moreSettingActivity.m68138b0();
    }

    /* JADX INFO: renamed from: S */
    public static void m68129S(MoreSettingActivity moreSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        NotDisturbModel notDisturbModel = moreSettingActivity.f70891h;
        notDisturbModel.getClass();
        notDisturbModel.setOpen(z10);
        C21275b0 c21275b0 = C21275b0.f103086a;
        NotDisturbModel notDisturbModel2 = moreSettingActivity.f70891h;
        notDisturbModel2.getClass();
        c21275b0.m99177r("not_disturb_model", notDisturbModel2);
        C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
        NotDisturbModel notDisturbModel3 = moreSettingActivity.f70891h;
        notDisturbModel3.getClass();
        c17762rM86958a.m86822R3(notDisturbModel3);
        C15836a.f84054a.m80962q(moreSettingActivity.getTAG()).mo80953a("勿扰模式开关：" + z10, new Object[0]);
    }

    /* JADX INFO: renamed from: V */
    private final void m68132V() {
        byte[] bArrM99161d = C21275b0.m99161d(C21275b0.f103086a, "function_bytes", null, 2, null);
        if (bArrM99161d.length >= 8) {
            C21328y0.a aVar = C21328y0.f103277a;
            getMBind().f7920I.setVisibility(aVar.m99412h(bArrM99161d, 30) == 1 ? 8 : 0);
            getMBind().f7925N.setVisibility(aVar.m99412h(bArrM99161d, 10) == 1 ? 0 : 8);
            getMBind().f7914C.setVisibility(aVar.m99412h(bArrM99161d, 9) == 1 ? 0 : 8);
            getMBind().f7922K.setVisibility(aVar.m99412h(bArrM99161d, 17) == 1 ? 0 : 8);
        }
        getMBind().f7912A.setOnClickListener(new View.OnClickListener() { // from class: rm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.m68123M(this.f93279a, view);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    public final void m68133W() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12574a(null), 3, null);
    }

    /* JADX INFO: renamed from: X */
    public final void m68134X() {
        CustomDialog.show(new C12575b(R.layout.h_m_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: Y */
    public final void m68135Y() {
        CustomDialog.show(new C12576c(R.layout.h_m_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: Z */
    public final void m68136Z() {
        CustomDialog.show(new C12577d(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m68137a0() {
        CustomDialog.show(new C12578e(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m68138b0() {
        CustomDialog.show(new C12579f(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m68139c0(NotDisturbModel notDisturbModel) {
        this.f70891h = notDisturbModel;
        getMBind().f7919H.setChecked(notDisturbModel.isOpen());
        TextView textView = getMBind().f7918G;
        C15518n0 c15518n0 = C15518n0.f83341a;
        textView.setText(String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(notDisturbModel.getStartHour()), Integer.valueOf(notDisturbModel.getStartMinute())}, 2)));
        getMBind().f7916E.setText(String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(notDisturbModel.getEndHour()), Integer.valueOf(notDisturbModel.getEndMinute())}, 2)));
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_more_setting;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String str;
        String string = getString(R.string.other_setting_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7927P.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m68133W();
        BTCommandManager.getInstance().command_a2d_getDisturb();
        C21275b0 c21275b0 = C21275b0.f103086a;
        NotDisturbModel notDisturbModel = (NotDisturbModel) c21275b0.m99172k().m63907f("not_disturb_model", NotDisturbModel.class);
        this.f70891h = notDisturbModel;
        if (notDisturbModel == null) {
            this.f70891h = new NotDisturbModel(false, 0, 0, 0, 0);
        }
        Switch r10 = getMBind().f7919H;
        NotDisturbModel notDisturbModel2 = this.f70891h;
        notDisturbModel2.getClass();
        r10.setChecked(notDisturbModel2.isOpen());
        getMBind().f7919H.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: rm.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                MoreSettingActivity.m68129S(this.f93272a, compoundButton, z10);
            }
        });
        NotDisturbModel notDisturbModel3 = this.f70891h;
        notDisturbModel3.getClass();
        int startHour = notDisturbModel3.getStartHour();
        NotDisturbModel notDisturbModel4 = this.f70891h;
        notDisturbModel4.getClass();
        int startMinute = notDisturbModel4.getStartMinute();
        TextView textView = getMBind().f7918G;
        C15518n0 c15518n0 = C15518n0.f83341a;
        textView.setText(String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(startHour), Integer.valueOf(startMinute)}, 2)));
        getMBind().f7918G.setOnClickListener(new View.OnClickListener() { // from class: rm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.m68127Q(this.f93273a, view);
            }
        });
        NotDisturbModel notDisturbModel5 = this.f70891h;
        notDisturbModel5.getClass();
        int endHour = notDisturbModel5.getEndHour();
        NotDisturbModel notDisturbModel6 = this.f70891h;
        notDisturbModel6.getClass();
        getMBind().f7916E.setText(String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(endHour), Integer.valueOf(notDisturbModel6.getEndMinute())}, 2)));
        getMBind().f7916E.setOnClickListener(new View.OnClickListener() { // from class: rm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.m68125O(this.f93274a, view);
            }
        });
        getMBind().f7921J.setChecked(c21275b0.m99167a("raise_wrist_switch", false));
        getMBind().f7921J.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: rm.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                MoreSettingActivity.m68126P(this.f93275a, compoundButton, z10);
            }
        });
        int iM99171i = c21275b0.m99171i("screen_time", 2);
        TextView textView2 = getMBind().f7923L;
        if (iM99171i != 1) {
            str = "10s";
            if (iM99171i != 2) {
                if (iM99171i == 3) {
                    str = "15s";
                } else if (iM99171i == 4) {
                    str = "20s";
                } else if (iM99171i == 5) {
                    str = "30s";
                }
            }
        } else {
            str = "6s";
        }
        textView2.setText(str);
        getMBind().f7923L.setOnClickListener(new View.OnClickListener() { // from class: rm.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.m68122K(this.f93276a, view);
            }
        });
        getMBind().f7926O.setText(c21275b0.m99167a("time_mode", true) ? getString(R.string.common_24h) : getString(R.string.common_12h));
        getMBind().f7926O.setOnClickListener(new View.OnClickListener() { // from class: rm.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.m68128R(this.f93277a, view);
            }
        });
        getMBind().f7915D.setText(getString(c21275b0.m99171i("length_unit", 0) == 0 ? R.string.common_metric_units : R.string.common_imperial_units));
        getMBind().f7915D.setOnClickListener(new View.OnClickListener() { // from class: rm.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreSettingActivity.m68124N(this.f93278a, view);
            }
        });
        m68132V();
    }
}
