package com.zijun.zrun.p266ui.device.record;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1677ca;
import bm.AbstractC1889s5;
import bo.InterfaceC2014e;
import cm.C2270k0;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.kongzue.dialogx.dialogs.BottomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.device.record.C12625a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14800v;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12625a extends AbstractC1636e<AbstractC1889s5> {

    /* JADX INFO: renamed from: i */
    public ObjectAnimator f71199i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20227i f71200j = C1004v0.m5166b(this, C15512k0.m79893b(C12626b.class), new d(this), new e(null, this), new f(this));

    /* JADX INFO: renamed from: k */
    public final InterfaceC20227i f71201k = C1004v0.m5166b(this, C15512k0.m79893b(C12629e.class), new g(this), new h(null, this), new i(this));

    /* JADX INFO: renamed from: l */
    public final List<a> f71202l = C20803r.m97728o(new a("cn", R.string.local_zh_title), new a("en", R.string.local_en_title), new a("ja", R.string.local_ja_title), new a("ko", R.string.local_ko_title), new a("ru", R.string.local_ru_title), new a("fr", R.string.local_fr_title), new a("es", R.string.local_es_title), new a("vi", R.string.local_vi_title), new a("ar", R.string.local_ar_title), new a("de", R.string.local_de_title), new a("it", R.string.local_it_title));

    /* JADX INFO: renamed from: m */
    public String f71203m = "cn";

    /* JADX INFO: renamed from: n */
    public String f71204n = "";

    /* JADX INFO: renamed from: o */
    public String f71205o = "";

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f71206a;

        /* JADX INFO: renamed from: b */
        public final int f71207b;

        public a(String str, int i10) {
            str.getClass();
            this.f71206a = str;
            this.f71207b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final String m68362a() {
            return this.f71206a;
        }

        /* JADX INFO: renamed from: b */
        public final String m68363b() {
            String strM76699b = C14800v.m76699b(this.f71207b);
            strM76699b.getClass();
            return strM76699b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f71206a, aVar.f71206a) && this.f71207b == aVar.f71207b;
        }

        public int hashCode() {
            return (this.f71206a.hashCode() * 31) + Integer.hashCode(this.f71207b);
        }

        public String toString() {
            return "LanguageItem(code=" + this.f71206a + ", displayNameResId=" + this.f71207b + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertFragment$observe$1", m71961f = "RecordConvertFragment.kt", m71962l = {PoiResult.Contents.ADS_DATA_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71208h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12625a f71210a;

            public a(C12625a c12625a) {
                this.f71210a = c12625a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12626b.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (aVar instanceof C12626b.a.b) {
                    C15836a.f84054a.m80962q(this.f71210a.m8332m()).mo80953a("状态: 空闲", new Object[0]);
                } else if (aVar instanceof C12626b.a.d) {
                    C15836a.f84054a.m80962q(this.f71210a.m8332m()).mo80953a("状态: 正在提交任务", new Object[0]);
                } else if (aVar instanceof C12626b.a.c) {
                    C15836a.f84054a.m80962q(this.f71210a.m8332m()).mo80953a("状态: 正在轮询", new Object[0]);
                } else if (aVar instanceof C12626b.a.f) {
                    C15836a.f84054a.m80962q(this.f71210a.m8332m()).mo80953a("状态: 正在生成总结", new Object[0]);
                    this.f71210a.m68361R();
                } else if (aVar instanceof C12626b.a.e) {
                    C15836a.f84054a.m80962q(this.f71210a.m8332m()).mo80953a("状态: 全部成功", new Object[0]);
                    this.f71210a.m68360Q();
                    this.f71210a.m68356J();
                } else {
                    if (!(aVar instanceof C12626b.a.C21637a)) {
                        C16666h.m83504a();
                        return null;
                    }
                    C12626b.a.C21637a c21637a = (C12626b.a.C21637a) aVar;
                    C15836a.f84054a.m80962q(this.f71210a.m8332m()).mo80954b("状态: 失败 - " + c21637a.m68389a(), new Object[0]);
                    this.f71210a.m68360Q();
                    this.f71210a.m68357M(c21637a.m68389a());
                }
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12625a.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71208h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12626b.a> interfaceC2041k0M68378b0 = C12625a.this.m68355I().m68378b0();
                a aVar = new a(C12625a.this);
                this.f71208h = 1;
                if (interfaceC2041k0M68378b0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$c */
    public static final class c extends OnBindView<BottomDialog> {
        public c(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68365a(BottomDialog bottomDialog, View view) {
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m68366b(C12625a c12625a, BottomDialog bottomDialog, View view) {
            c12625a.f71203m = c12625a.f71204n;
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
            c12625a.m68345O();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBind(final BottomDialog bottomDialog, View view) {
            view.getClass();
            if (bottomDialog != null) {
                bottomDialog.setCancelable(false);
            }
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.confirm_btn);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.language_rv);
            List<a> list = C12625a.this.f71202l;
            C12625a c12625a = C12625a.this;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
            for (a aVar : list) {
                arrayList.add(new C2270k0(aVar.m68363b(), C15526s.m79938b(aVar.m68362a(), c12625a.f71203m), false, null, aVar.m68362a()));
            }
            C12625a c12625a2 = C12625a.this;
            recyclerView.getClass();
            c12625a2.m68344K(recyclerView, arrayList);
            textView.setOnClickListener(new View.OnClickListener() { // from class: vm.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C12625a.c.m68365a(bottomDialog, view2);
                }
            });
            final C12625a c12625a3 = C12625a.this;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: vm.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C12625a.c.m68366b(c12625a3, bottomDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f71212f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.f71212f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71212f.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71213f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f71214g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC16556a interfaceC16556a, Fragment fragment) {
            super(0);
            this.f71213f = interfaceC16556a;
            this.f71214g = fragment;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71213f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71214g.requireActivity().getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f71215f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment) {
            super(0);
            this.f71215f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71215f.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f71216f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment) {
            super(0);
            this.f71216f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71216f.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71217f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f71218g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC16556a interfaceC16556a, Fragment fragment) {
            super(0);
            this.f71217f = interfaceC16556a;
            this.f71218g = fragment;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71217f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71218g.requireActivity().getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.a$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f71219f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Fragment fragment) {
            super(0);
            this.f71219f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71219f.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m68344K(RecyclerView recyclerView, final List<C2270k0> list) {
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: vm.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12625a.m68349v(list, this, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final void m68345O() {
        m68359P();
        m68354H().m68559K0(this.f71203m);
        m68355I().m68388l0(this.f71205o, this.f71203m);
    }

    /* JADX INFO: renamed from: s */
    public static int m68346s(C2270k0 c2270k0, int i10) {
        c2270k0.getClass();
        return R.layout.item_interpretation_language;
    }

    /* JADX INFO: renamed from: t */
    public static void m68347t(C12625a c12625a, View view) {
        c12625a.m68358N();
    }

    /* JADX INFO: renamed from: u */
    public static C20221e0 m68348u(C19275e.a aVar) throws IllegalAccessException, InvocationTargetException {
        AbstractC1677ca abstractC1677ca;
        aVar.getClass();
        C2270k0 c2270k0 = (C2270k0) aVar.m93082k();
        if (aVar.m93084m() == null) {
            Object objInvoke = AbstractC1677ca.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
            if (objInvoke == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemInterpretationLanguageBinding");
                return null;
            }
            abstractC1677ca = (AbstractC1677ca) objInvoke;
            aVar.m93086o(abstractC1677ca);
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (interfaceC18964aM93084m == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemInterpretationLanguageBinding");
                return null;
            }
            abstractC1677ca = (AbstractC1677ca) interfaceC18964aM93084m;
        }
        abstractC1677ca.f7635D.setText(c2270k0.m9484c());
        boolean zM9485d = c2270k0.m9485d();
        TextView textView = abstractC1677ca.f7635D;
        if (zM9485d) {
            textView.setAlpha(0.5f);
            abstractC1677ca.f7632A.setAlpha(0.5f);
            abstractC1677ca.f7633B.setVisibility(0);
            abstractC1677ca.f7633B.setText(c2270k0.m9482a());
            abstractC1677ca.m4557s().setClickable(false);
        } else {
            textView.setAlpha(1.0f);
            abstractC1677ca.f7632A.setAlpha(1.0f);
            abstractC1677ca.f7633B.setVisibility(8);
            abstractC1677ca.m4557s().setClickable(true);
        }
        abstractC1677ca.f7632A.setImageResource(c2270k0.m9486e() ? R.mipmap.check_box_checked_img : R.mipmap.check_box_img);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: v */
    public static C20221e0 m68349v(final List list, final C12625a c12625a, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: vm.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C12625a.m68346s((C2270k0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2270k0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2270k0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2270k0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: vm.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12625a.m68348u((C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item}, new InterfaceC16571p() { // from class: vm.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12625a.m68350w(list, c12625a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: w */
    public static C20221e0 m68350w(List list, C12625a c12625a, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2270k0 c2270k0 = (C2270k0) aVar.m93082k();
        if (c2270k0.m9485d()) {
            return C20221e0.f100007a;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C2270k0) it.next()).m9487f(false);
        }
        c2270k0.m9487f(true);
        String strM9483b = c2270k0.m9483b();
        if (strM9483b == null) {
            strM9483b = c2270k0.m9484c();
        }
        c12625a.f71204n = strM9483b;
        aVar.m93081j().notifyDataSetChanged();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: H */
    public final C12629e m68354H() {
        return (C12629e) this.f71201k.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final C12626b m68355I() {
        return (C12626b) this.f71200j.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final void m68356J() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        RecordSummaryActivity recordSummaryActivity = fragmentActivityRequireActivity instanceof RecordSummaryActivity ? (RecordSummaryActivity) fragmentActivityRequireActivity : null;
        if (recordSummaryActivity != null) {
            recordSummaryActivity.m68328k0();
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m68357M(String str) {
        PopTip.show(getString(R.string.record_convert_failed)).iconError();
        C15836a.f84054a.m80962q(m8332m()).mo80954b("转写失败: " + str, new Object[0]);
    }

    /* JADX INFO: renamed from: N */
    public final void m68358N() {
        this.f71204n = this.f71203m;
        BottomDialog.show(new c(R.layout.layout_bottom_dialog_language_selector)).setBackgroundColor(requireContext().getColor(R.color.white));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final void m68359P() {
        ((AbstractC1889s5) m8331l()).f8728B.setImageResource(R.mipmap.loading_img);
        ((AbstractC1889s5) m8331l()).f8727A.setVisibility(8);
        ((AbstractC1889s5) m8331l()).f8729C.setText(getString(R.string.record_summary_loading_title));
        ((AbstractC1889s5) m8331l()).f8730D.setText(getString(R.string.record_summary_waiting_title));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((AbstractC1889s5) m8331l()).f8728B, MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, LlmConfig.TEMPERATURE_MIN, 360.0f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f71199i = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final void m68360Q() {
        ObjectAnimator objectAnimator = this.f71199i;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        this.f71199i = null;
        ((AbstractC1889s5) m8331l()).f8728B.setRotation(LlmConfig.TEMPERATURE_MIN);
        ((AbstractC1889s5) m8331l()).f8728B.setImageResource(R.mipmap.record_summary_img);
        ((AbstractC1889s5) m8331l()).f8727A.setVisibility(0);
        ((AbstractC1889s5) m8331l()).f8729C.setText(getString(R.string.record_summary_title));
        ((AbstractC1889s5) m8331l()).f8730D.setText(getString(R.string.record_summary_description));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final void m68361R() {
        ((AbstractC1889s5) m8331l()).f8729C.setText(getString(R.string.record_summary_loading_title));
        ((AbstractC1889s5) m8331l()).f8730D.setText(getString(R.string.record_summary_generating_title));
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_record_convert;
    }

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m68360Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        RecordSummaryActivity recordSummaryActivity = (RecordSummaryActivity) fragmentActivityRequireActivity;
        this.f71205o = recordSummaryActivity.m68314U();
        String strM68315V = recordSummaryActivity.m68315V();
        String strM68316W = recordSummaryActivity.m68316W();
        String strM68313T = recordSummaryActivity.m68313T();
        C15836a.f84054a.m80962q(m8332m()).mo80953a("从Activity获取参数: id=" + strM68315V + ", filePath=" + this.f71205o + ", title=" + strM68316W + ", duration=" + strM68313T, new Object[0]);
        m68355I().m68386j0(strM68315V);
        ((AbstractC1889s5) m8331l()).f8727A.setOnClickListener(new View.OnClickListener() { // from class: vm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12625a.m68347t(this.f98064a, view);
            }
        });
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new b(null), 3, null);
    }
}
