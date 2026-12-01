package com.zijun.zrun.p266ui.mine.info;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1780k1;
import bm.AbstractC1971y9;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.p055ar.auth.FeatureCodes;
import com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.mine.info.InfoSettingActivity;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16502c0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p048cb.C2160a;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p337fn.C13780o;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class InfoSettingActivity extends AbstractActivityC12349a<AbstractC1780k1> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72082h = new C1066y0(C15512k0.m79893b(C13780o.class), new C12774k(this), new C12773j(this), new C12775l(null, this));

    /* JADX INFO: renamed from: i */
    public C16502c0 f72083i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$a */
    public static final class C12764a {

        /* JADX INFO: renamed from: a */
        public final EnumC12765b f72084a;

        /* JADX INFO: renamed from: b */
        public final String f72085b;

        /* JADX INFO: renamed from: c */
        public String f72086c;

        public C12764a(EnumC12765b enumC12765b, String str, String str2) {
            enumC12765b.getClass();
            str.getClass();
            str2.getClass();
            this.f72084a = enumC12765b;
            this.f72085b = str;
            this.f72086c = str2;
        }

        /* JADX INFO: renamed from: a */
        public final String m69049a() {
            return this.f72085b;
        }

        /* JADX INFO: renamed from: b */
        public final EnumC12765b m69050b() {
            return this.f72084a;
        }

        /* JADX INFO: renamed from: c */
        public final String m69051c() {
            return this.f72086c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12764a)) {
                return false;
            }
            C12764a c12764a = (C12764a) obj;
            return this.f72084a == c12764a.f72084a && C15526s.m79938b(this.f72085b, c12764a.f72085b) && C15526s.m79938b(this.f72086c, c12764a.f72086c);
        }

        public int hashCode() {
            return (((this.f72084a.hashCode() * 31) + this.f72085b.hashCode()) * 31) + this.f72086c.hashCode();
        }

        public String toString() {
            return "InfoItem(type=" + this.f72084a + ", title=" + this.f72085b + ", value=" + this.f72086c + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$b */
    public enum EnumC12765b {
        SEX,
        AGE,
        HEIGHT,
        WEIGHT,
        BIRTHDAY;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f72093g = C13782b.m73170a(m69052a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$c */
    public static final /* synthetic */ class C12766c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72094a;

        static {
            int[] iArr = new int[EnumC12765b.values().length];
            try {
                iArr[EnumC12765b.SEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12765b.AGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12765b.HEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12765b.WEIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12765b.BIRTHDAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f72094a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.info.InfoSettingActivity$initData$1", m71961f = "InfoSettingActivity.kt", m71962l = {92, 92}, m71963m = "invokeSuspend")
    public static final class C12767d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72095h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InfoSettingActivity f72097a;

            public a(InfoSettingActivity infoSettingActivity) {
                this.f72097a = infoSettingActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16502c0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C16502c0 c16502c0M73166S = !list.isEmpty() ? (C16502c0) C20771a0.m97544j0(list) : this.f72097a.m69041S().m73166S();
                this.f72097a.m69048a0(c16502c0M73166S);
                this.f72097a.m69042U(c16502c0M73166S);
                return C20221e0.f100007a;
            }
        }

        public C12767d(InterfaceC2014e<? super C12767d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InfoSettingActivity.this.new C12767d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12767d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (((p035bp.InterfaceC2026d) r5).mo1397a(r1, r4) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72095h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13780o c13780oM69041S = InfoSettingActivity.this.m69041S();
                this.f72095h = 1;
                obj = c13780oM69041S.m73167T(this);
                if (obj != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            a aVar = new a(InfoSettingActivity.this);
            this.f72095h = 2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$e */
    public static final class C12768e extends OnBindView<CustomDialog> {
        public C12768e(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69054a(WheelView wheelView, InfoSettingActivity infoSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C16502c0 c16502c0M69040R = infoSettingActivity.m69040R();
            if (c16502c0M69040R != null) {
                str.getClass();
                c16502c0M69040R.m82940g(Integer.parseInt(str));
            }
            C13780o c13780oM69041S = infoSettingActivity.m69041S();
            C16502c0 c16502c0M69040R2 = infoSettingActivity.m69040R();
            c16502c0M69040R2.getClass();
            c13780oM69041S.m73168U(c16502c0M69040R2);
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m69055b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(3, UMErrorCode.E_UM_BE_NOT_MAINPROCESS), 1);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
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
            final InfoSettingActivity infoSettingActivity = InfoSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: fn.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12768e.m69054a(wheelView, infoSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: fn.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12768e.m69055b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$f */
    public static final class C12769f extends OnBindView<CustomDialog> {
        public C12769f(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69056a(DateWheelLayout dateWheelLayout, InfoSettingActivity infoSettingActivity, CustomDialog customDialog, View view) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            String str = String.format(Locale.getDefault(), "%s-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(dateWheelLayout.getSelectedYear()), Integer.valueOf(dateWheelLayout.getSelectedMonth()), Integer.valueOf(dateWheelLayout.getSelectedDay())}, 3));
            C16502c0 c16502c0M69040R = infoSettingActivity.m69040R();
            if (c16502c0M69040R != null) {
                c16502c0M69040R.m82941h(str);
            }
            C13780o c13780oM69041S = infoSettingActivity.m69041S();
            C16502c0 c16502c0M69040R2 = infoSettingActivity.m69040R();
            c16502c0M69040R2.getClass();
            c13780oM69041S.m73168U(c16502c0M69040R2);
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m69057b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final DateWheelLayout dateWheelLayout = (DateWheelLayout) view.findViewById(R.id.wheel_view);
            dateWheelLayout.setDateMode(0);
            dateWheelLayout.m44952q(C2160a.m9180g(FeatureCodes.SKY_SEG, 1, 1), C2160a.m9182j());
            dateWheelLayout.setTextColor(C14784f.m76622a(R.color.theme_color));
            dateWheelLayout.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            dateWheelLayout.setCurvedEnabled(true);
            dateWheelLayout.setCurtainEnabled(true);
            dateWheelLayout.setSelectedTextBold(true);
            dateWheelLayout.setDefaultValue(C2160a.m9180g(2000, 1, 1));
            dateWheelLayout.setTextSize(60.0f);
            dateWheelLayout.setSelectedTextSize(60.0f);
            dateWheelLayout.setCurtainRadius(40.0f);
            dateWheelLayout.setCyclicEnabled(false);
            dateWheelLayout.getYearWheelView().setCurtainCorner(4);
            dateWheelLayout.getDayWheelView().setCurtainCorner(5);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final InfoSettingActivity infoSettingActivity = InfoSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: fn.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12769f.m69056a(dateWheelLayout, infoSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: fn.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12769f.m69057b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$g */
    public static final class C12770g extends OnBindView<CustomDialog> {
        public C12770g(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69058a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m69059b(WheelView wheelView, InfoSettingActivity infoSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C16502c0 c16502c0M69040R = infoSettingActivity.m69040R();
            if (c16502c0M69040R != null) {
                str.getClass();
                c16502c0M69040R.m82942i(Integer.parseInt(str));
            }
            C13780o c13780oM69041S = infoSettingActivity.m69041S();
            C16502c0 c16502c0M69040R2 = infoSettingActivity.m69040R();
            c16502c0M69040R2.getClass();
            c13780oM69041S.m73168U(c16502c0M69040R2);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(50, 220), 1);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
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
            final InfoSettingActivity infoSettingActivity = InfoSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: fn.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12770g.m69059b(wheelView, infoSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: fn.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12770g.m69058a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$h */
    public static final class C12771h extends OnBindView<CustomDialog> {
        public C12771h(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69060a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m69061b(WheelView wheelView, InfoSettingActivity infoSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C16502c0 c16502c0M69040R = infoSettingActivity.m69040R();
            if (c16502c0M69040R != null) {
                c16502c0M69040R.m82943j(C15526s.m79938b(str, infoSettingActivity.getString(R.string.mine_male)) ? 1 : 0);
            }
            C13780o c13780oM69041S = infoSettingActivity.m69041S();
            C16502c0 c16502c0M69040R2 = infoSettingActivity.m69040R();
            c16502c0M69040R2.getClass();
            c13780oM69041S.m73168U(c16502c0M69040R2);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C20803r.m97730q(InfoSettingActivity.this.getString(R.string.mine_male), InfoSettingActivity.this.getString(R.string.mine_female)));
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
            final InfoSettingActivity infoSettingActivity = InfoSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: fn.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12771h.m69061b(wheelView, infoSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: fn.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12771h.m69060a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$i */
    public static final class C12772i extends OnBindView<CustomDialog> {
        public C12772i(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69062a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m69063b(WheelView wheelView, InfoSettingActivity infoSettingActivity, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C16502c0 c16502c0M69040R = infoSettingActivity.m69040R();
            if (c16502c0M69040R != null) {
                str.getClass();
                c16502c0M69040R.m82944k(Integer.parseInt(str));
            }
            C13780o c13780oM69041S = infoSettingActivity.m69041S();
            C16502c0 c16502c0M69040R2 = infoSettingActivity.m69040R();
            c16502c0M69040R2.getClass();
            c13780oM69041S.m73168U(c16502c0M69040R2);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(10, 200), 1);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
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
            final InfoSettingActivity infoSettingActivity = InfoSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: fn.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12772i.m69063b(wheelView, infoSettingActivity, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: fn.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InfoSettingActivity.C12772i.m69062a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$j */
    public static final class C12773j extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72103f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12773j(ActivityC12919j activityC12919j) {
            super(0);
            this.f72103f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72103f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$k */
    public static final class C12774k extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72104f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12774k(ActivityC12919j activityC12919j) {
            super(0);
            this.f72104f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72104f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.info.InfoSettingActivity$l */
    public static final class C12775l extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72105f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72106g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12775l(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72105f = interfaceC16556a;
            this.f72106g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72105f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72106g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m69033K(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C12764a c12764a = (C12764a) aVar.m93082k();
        AbstractC1971y9 abstractC1971y9 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1971y9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1971y9)) {
                    objInvoke = null;
                }
                AbstractC1971y9 abstractC1971y10 = (AbstractC1971y9) objInvoke;
                aVar.m93086o(abstractC1971y10);
                abstractC1971y9 = abstractC1971y10;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1971y9 = (AbstractC1971y9) (interfaceC18964aM93084m instanceof AbstractC1971y9 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1971y9 != null) {
            abstractC1971y9.f9119B.setText(c12764a.m69049a());
            abstractC1971y9.f9120C.setText(c12764a.m69051c());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m69034M(final InfoSettingActivity infoSettingActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: fn.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(InfoSettingActivity.m69036O((InfoSettingActivity.C12764a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C12764a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12764a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12764a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: fn.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return InfoSettingActivity.m69033K((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.info_item, new InterfaceC16571p() { // from class: fn.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InfoSettingActivity.m69035N(this.f76669a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m69035N(InfoSettingActivity infoSettingActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        int i11 = C12766c.f72094a[((C12764a) aVar.m93082k()).m69050b().ordinal()];
        if (i11 == 1) {
            infoSettingActivity.m69046Y();
        } else if (i11 == 2) {
            infoSettingActivity.m69043V();
        } else if (i11 == 3) {
            infoSettingActivity.m69045X();
        } else if (i11 == 4) {
            infoSettingActivity.m69047Z();
        } else {
            if (i11 != 5) {
                C16666h.m83504a();
                return null;
            }
            infoSettingActivity.m69044W();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m69036O(C12764a c12764a, int i10) {
        c12764a.getClass();
        return R.layout.item_info_setting;
    }

    /* JADX INFO: renamed from: T */
    private final void m69039T() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12767d(null), 3, null);
    }

    /* JADX INFO: renamed from: R */
    public final C16502c0 m69040R() {
        return this.f72083i;
    }

    /* JADX INFO: renamed from: S */
    public final C13780o m69041S() {
        return (C13780o) this.f72082h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m69042U(C16502c0 c16502c0) {
        String string;
        int iM82938e = c16502c0.m82938e();
        String str = HttpClient.ENDFLAG;
        if (iM82938e != 0) {
            string = iM82938e != 1 ? HttpClient.ENDFLAG : getString(R.string.mine_male);
        } else {
            string = getString(R.string.mine_female);
        }
        string.getClass();
        EnumC12765b enumC12765b = EnumC12765b.SEX;
        String string2 = getString(R.string.mine_sex);
        string2.getClass();
        C12764a c12764a = new C12764a(enumC12765b, string2, string);
        EnumC12765b enumC12765b2 = EnumC12765b.AGE;
        String string3 = getString(R.string.mine_age);
        string3.getClass();
        C12764a c12764a2 = new C12764a(enumC12765b2, string3, c16502c0.m82934a() <= 0 ? HttpClient.ENDFLAG : String.valueOf(c16502c0.m82934a()));
        EnumC12765b enumC12765b3 = EnumC12765b.HEIGHT;
        String string4 = getString(R.string.mine_height);
        string4.getClass();
        C12764a c12764a3 = new C12764a(enumC12765b3, string4, c16502c0.m82936c() <= 0 ? HttpClient.ENDFLAG : String.valueOf(c16502c0.m82936c()));
        EnumC12765b enumC12765b4 = EnumC12765b.WEIGHT;
        String string5 = getString(R.string.mine_weight);
        string5.getClass();
        C12764a c12764a4 = new C12764a(enumC12765b4, string5, c16502c0.m82939f() <= 0 ? HttpClient.ENDFLAG : String.valueOf(c16502c0.m82939f()));
        EnumC12765b enumC12765b5 = EnumC12765b.BIRTHDAY;
        String string6 = getString(R.string.mine_birthday);
        string6.getClass();
        String strM82935b = c16502c0.m82935b();
        if (strM82935b.length() != 0) {
            str = strM82935b;
        }
        List listM97730q = C20803r.m97730q(c12764a, c12764a2, c12764a3, c12764a4, new C12764a(enumC12765b5, string6, str));
        RecyclerView recyclerView = getMBind().f8245A;
        recyclerView.getClass();
        C1571b.m8230o(recyclerView, listM97730q);
    }

    /* JADX INFO: renamed from: V */
    public final void m69043V() {
        CustomDialog.show(new C12768e(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: W */
    public final void m69044W() {
        CustomDialog.show(new C12769f(R.layout.date_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: X */
    public final void m69045X() {
        CustomDialog.show(new C12770g(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: Y */
    public final void m69046Y() {
        CustomDialog.show(new C12771h(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: Z */
    public final void m69047Z() {
        CustomDialog.show(new C12772i(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m69048a0(C16502c0 c16502c0) {
        this.f72083i = c16502c0;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_info_setting;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.mine_info_setting);
        string.getClass();
        Toolbar toolbar = getMBind().f8246B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f8245A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: fn.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InfoSettingActivity.m69034M(this.f76668a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        m69039T();
    }
}
