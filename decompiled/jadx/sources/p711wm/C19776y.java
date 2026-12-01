package p711wm;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.C1049q;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1841o9;
import bm.AbstractC1867q9;
import bm.AbstractC1967y5;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.platform.comapi.UIMsg;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.sdk.BTCommandManager;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import com.zijun.zrun.model.SedentaryModel;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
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
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: wm.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C19776y extends AbstractC19767p<AbstractC1967y5> {

    /* JADX INFO: renamed from: i */
    public final int f98516i = 1;

    /* JADX INFO: renamed from: j */
    public final int f98517j = 2;

    /* JADX INFO: renamed from: k */
    public final int f98518k = 3;

    /* JADX INFO: renamed from: l */
    public final int f98519l = 4;

    /* JADX INFO: renamed from: m */
    public C19769r f98520m = new C19769r(null, 1, null);

    /* JADX INFO: renamed from: wm.y$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f98522a;

        /* JADX INFO: renamed from: b */
        public int f98523b;

        public b(String str, int i10) {
            str.getClass();
            this.f98522a = str;
            this.f98523b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m94318a() {
            return this.f98523b;
        }

        /* JADX INFO: renamed from: b */
        public final String m94319b() {
            return this.f98522a;
        }

        /* JADX INFO: renamed from: c */
        public final void m94320c(int i10) {
            this.f98523b = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f98522a, bVar.f98522a) && this.f98523b == bVar.f98523b;
        }

        public int hashCode() {
            return (this.f98522a.hashCode() * 31) + Integer.hashCode(this.f98523b);
        }

        public String toString() {
            return "SedentarySetting(title=" + this.f98522a + ", content=" + this.f98523b + ")";
        }
    }

    /* JADX INFO: renamed from: wm.y$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.SedentaryRemindFragment$observe$1", m71961f = "SedentaryRemindFragment.kt", m71962l = {54}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f98524h;

        /* JADX INFO: renamed from: wm.y$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19776y f98526a;

            public a(C19776y c19776y) {
                this.f98526a = c19776y;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17776y.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f98526a.m94316H(dVar.m86988a());
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: wm.y$c$b */
        public static final class b implements InterfaceC2026d<Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f98527a;

            /* JADX INFO: renamed from: wm.y$c$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f98528a;

                /* JADX INFO: renamed from: wm.y$c$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.SedentaryRemindFragment$observe$1$invokeSuspend$$inlined$filterIsInstance$1$2", m71961f = "SedentaryRemindFragment.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21787a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f98529h;

                    /* JADX INFO: renamed from: i */
                    public int f98530i;

                    /* JADX INFO: renamed from: j */
                    public Object f98531j;

                    /* JADX INFO: renamed from: k */
                    public Object f98532k;

                    /* JADX INFO: renamed from: m */
                    public Object f98534m;

                    /* JADX INFO: renamed from: n */
                    public Object f98535n;

                    /* JADX INFO: renamed from: o */
                    public int f98536o;

                    public C21787a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f98529h = obj;
                        this.f98530i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f98528a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21787a c21787a;
                    if (interfaceC2014e instanceof C21787a) {
                        c21787a = (C21787a) interfaceC2014e;
                        int i10 = c21787a.f98530i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21787a.f98530i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21787a = new C21787a(interfaceC2014e);
                        }
                    } else {
                        c21787a = new C21787a(interfaceC2014e);
                    }
                    Object obj2 = c21787a.f98529h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21787a.f98530i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f98528a;
                        if (obj instanceof AbstractC17776y.d) {
                            c21787a.f98531j = C13441l.m71974a(obj);
                            c21787a.f98532k = C13441l.m71974a(c21787a);
                            c21787a.f98534m = C13441l.m71974a(obj);
                            c21787a.f98535n = C13441l.m71974a(interfaceC2028e);
                            c21787a.f98536o = 0;
                            c21787a.f98530i = 1;
                            if (interfaceC2028e.emit(obj, c21787a) == objM10689f) {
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
                this.f98527a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Object> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f98527a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C19776y.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f98524h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86779E1());
                a aVar = new a(C19776y.this);
                this.f98524h = 1;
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

    /* JADX INFO: renamed from: wm.y$d */
    public static final class d extends OnBindView<CustomDialog> {
        public d(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m94322a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m94323b(WheelView wheelView, C19776y c19776y, CustomDialog customDialog, View view) {
            Object currentItem = wheelView.getCurrentItem();
            currentItem.getClass();
            Integer.parseInt((String) currentItem);
            RecyclerView recyclerView = ((AbstractC1967y5) c19776y.m8331l()).f9101A;
            recyclerView.getClass();
            List<Object> listM8222g = C1571b.m8222g(recyclerView);
            if (listM8222g != null) {
                Object obj = listM8222g.get(1);
                obj.getClass();
                b bVar = (b) obj;
                Object currentItem2 = wheelView.getCurrentItem();
                currentItem2.getClass();
                bVar.m94320c(Integer.parseInt((String) currentItem2));
                RecyclerView recyclerView2 = ((AbstractC1967y5) c19776y.m8331l()).f9101A;
                recyclerView2.getClass();
                C1571b.m8221f(recyclerView2).notifyItemChanged(1);
                c19776y.f98520m.m94298e(bVar.m94318a());
            }
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(10, 240), 10);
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
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final C19776y c19776y = C19776y.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: wm.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19776y.d.m94323b(wheelView, c19776y, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: wm.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19776y.d.m94322a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: wm.y$e */
    public static final class e extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f98539b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, int i11) {
            super(i11);
            this.f98539b = i10;
        }

        /* JADX INFO: renamed from: a */
        public static void m94324a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m94325b(TimeWheelLayout timeWheelLayout, C19776y c19776y, int i10, CustomDialog customDialog, View view) {
            int selectedHour = timeWheelLayout.getSelectedHour();
            int selectedMinute = timeWheelLayout.getSelectedMinute();
            RecyclerView recyclerView = ((AbstractC1967y5) c19776y.m8331l()).f9101A;
            recyclerView.getClass();
            C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
            b bVar = null;
            if (c19275eM8221f.m93049K(i10)) {
                Object obj = c19275eM8221f.m93074z().get(i10);
                bVar = (b) (obj instanceof b ? obj : null);
            } else if (c19275eM8221f.m93048J(i10)) {
                Object obj2 = c19275eM8221f.m93072x().get((i10 - c19275eM8221f.m93073y()) - c19275eM8221f.m93041C());
                bVar = (b) (obj2 instanceof b ? obj2 : null);
            } else {
                List<Object> listM93043E = c19275eM8221f.m93043E();
                if (listM93043E != null) {
                    Object objM97535a0 = C20771a0.m97535a0(listM93043E, i10 - c19275eM8221f.m93073y());
                    bVar = (b) (objM97535a0 instanceof b ? objM97535a0 : null);
                }
            }
            if (bVar != null) {
                bVar.m94320c((selectedHour * 60) + selectedMinute);
                RecyclerView recyclerView2 = ((AbstractC1967y5) c19776y.m8331l()).f9101A;
                recyclerView2.getClass();
                C1571b.m8221f(recyclerView2).notifyItemChanged(i10);
                if (i10 == 2) {
                    c19776y.f98520m.m94301h(selectedHour, selectedMinute);
                } else {
                    c19776y.f98520m.m94297d(selectedHour, selectedMinute);
                }
            }
            C15836a.f84054a.m80962q(c19776y.m8332m()).mo80953a("选择的时间：" + selectedHour + "  " + selectedMinute, new Object[0]);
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
            final C19776y c19776y = C19776y.this;
            final int i10 = this.f98539b;
            button.setOnClickListener(new View.OnClickListener() { // from class: wm.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19776y.e.m94325b(timeWheelLayout, c19776y, i10, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: wm.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19776y.e.m94324a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: D */
    private final List<Object> m94305D() {
        a aVar = new a(false, 1, null);
        String string = getString(R.string.common_remind_interval);
        string.getClass();
        b bVar = new b(string, 60);
        String string2 = getString(R.string.common_start_time);
        string2.getClass();
        b bVar2 = new b(string2, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL);
        String string3 = getString(R.string.common_end_time);
        string3.getClass();
        b bVar3 = new b(string3, ScreenUtil.DEFAULT_WIDTH);
        String string4 = getString(R.string.alarm_clock_repeat);
        string4.getClass();
        return C20803r.m97730q(aVar, bVar, bVar2, bVar3, new b(string4, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    private final void m94306G() {
        RecyclerView recyclerView = ((AbstractC1967y5) m8331l()).f9101A;
        recyclerView.getClass();
        C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
        b bVar = null;
        if (c19275eM8221f.m93049K(4)) {
            Object obj = c19275eM8221f.m93074z().get(4);
            bVar = (b) (obj instanceof b ? obj : null);
        } else if (c19275eM8221f.m93048J(4)) {
            Object obj2 = c19275eM8221f.m93072x().get((4 - c19275eM8221f.m93073y()) - c19275eM8221f.m93041C());
            bVar = (b) (obj2 instanceof b ? obj2 : null);
        } else {
            List<Object> listM93043E = c19275eM8221f.m93043E();
            if (listM93043E != null) {
                Object objM97535a0 = C20771a0.m97535a0(listM93043E, 4 - c19275eM8221f.m93073y());
                bVar = (b) (objM97535a0 instanceof b ? objM97535a0 : null);
            }
        }
        if (bVar != null) {
            bVar.m94320c(this.f98520m.m94295b());
            RecyclerView recyclerView2 = ((AbstractC1967y5) m8331l()).f9101A;
            recyclerView2.getClass();
            C1571b.m8221f(recyclerView2).notifyItemChanged(4);
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m94307u(b bVar, int i10) {
        bVar.getClass();
        return R.layout.item_drink_setting;
    }

    /* JADX INFO: renamed from: v */
    public static C20221e0 m94308v(final C19776y c19776y, C19275e.a aVar) throws IllegalAccessException {
        AbstractC1841o9 abstractC1841o9;
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1867q9 abstractC1867q9 = null;
        if (itemViewType == R.layout.item_drink_head) {
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1841o9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1841o9)) {
                        objInvoke = null;
                    }
                    abstractC1841o9 = (AbstractC1841o9) objInvoke;
                    aVar.m93086o(abstractC1841o9);
                } catch (InvocationTargetException unused) {
                    abstractC1841o9 = null;
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                if (!(interfaceC18964aM93084m instanceof AbstractC1841o9)) {
                    interfaceC18964aM93084m = null;
                }
                abstractC1841o9 = (AbstractC1841o9) interfaceC18964aM93084m;
            }
            if (abstractC1841o9 != null) {
                abstractC1841o9.f8537B.setText(c19776y.getString(R.string.smart_remind_sedentary_remind));
                abstractC1841o9.f8536A.setOnCheckedChangeListener(null);
                abstractC1841o9.f8536A.setChecked(((a) aVar.m93082k()).m94317a());
                abstractC1841o9.f8536A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wm.x
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        C19776y.m94312z(this.f98515a, compoundButton, z10);
                    }
                });
            }
        } else if (itemViewType == R.layout.item_drink_setting) {
            b bVar = (b) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1867q9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1867q9)) {
                        objInvoke2 = null;
                    }
                    AbstractC1867q9 abstractC1867q10 = (AbstractC1867q9) objInvoke2;
                    aVar.m93086o(abstractC1867q10);
                    abstractC1867q9 = abstractC1867q10;
                } catch (InvocationTargetException unused2) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                abstractC1867q9 = (AbstractC1867q9) (interfaceC18964aM93084m2 instanceof AbstractC1867q9 ? interfaceC18964aM93084m2 : null);
            }
            if (abstractC1867q9 != null) {
                abstractC1867q9.f8646B.setText(bVar.m94319b());
                abstractC1867q9.f8645A.setText(String.valueOf(bVar.m94318a()));
                int iM93083l = aVar.m93083l();
                if (iM93083l == c19776y.f98516i) {
                    abstractC1867q9.f8645A.setText(bVar.m94318a() + "min");
                } else if (iM93083l == c19776y.f98517j || iM93083l == c19776y.f98518k) {
                    long jM94318a = ((long) bVar.m94318a()) / 60;
                    int iM94318a = bVar.m94318a() % 60;
                    TextView textView = abstractC1867q9.f8645A;
                    C15518n0 c15518n0 = C15518n0.f83341a;
                    textView.setText(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jM94318a), Integer.valueOf(iM94318a)}, 2)));
                } else if (iM93083l == c19776y.f98519l) {
                    TextView textView2 = abstractC1867q9.f8645A;
                    C21328y0.a aVar2 = C21328y0.f103277a;
                    Context contextRequireContext = c19776y.requireContext();
                    contextRequireContext.getClass();
                    textView2.setText(aVar2.m99417m(contextRequireContext, bVar.m94318a()));
                }
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: w */
    public static int m94309w(a aVar, int i10) {
        aVar.getClass();
        return R.layout.item_drink_head;
    }

    /* JADX INFO: renamed from: x */
    public static C20221e0 m94310x(final C19776y c19776y, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: wm.t
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C19776y.m94309w((C19776y.a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: wm.u
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C19776y.m94307u((C19776y.b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: wm.v
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19776y.m94308v(this.f98513a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.repeat_tv, new InterfaceC16571p() { // from class: wm.w
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19776y.m94311y(this.f98514a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m94311y(C19776y c19776y, C19275e.a aVar, int i10) {
        aVar.getClass();
        int iM93083l = aVar.m93083l();
        if (iM93083l == c19776y.f98516i) {
            c19776y.m94314E();
        } else if (iM93083l == c19776y.f98517j || iM93083l == c19776y.f98518k) {
            c19776y.m94315F(aVar.m93083l());
        } else if (iM93083l == c19776y.f98519l) {
            C19531e.m93723t(C17709h.m86336c("/app/WeekRepeatSelectActivity").m93735w("repeat", c19776y.f98520m.m94295b()), c19776y, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, null, 4, null);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public static void m94312z(C19776y c19776y, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        c19776y.f98520m.m94299f(z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public final void m94313C(SedentaryModel sedentaryModel) {
        RecyclerView recyclerView = ((AbstractC1967y5) m8331l()).f9101A;
        recyclerView.getClass();
        C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
        a aVar = new a(sedentaryModel.isOpen());
        String string = getString(R.string.common_remind_interval);
        string.getClass();
        b bVar = new b(string, sedentaryModel.getInterval());
        String string2 = getString(R.string.common_start_time);
        string2.getClass();
        b bVar2 = new b(string2, (sedentaryModel.getStartHour() * 60) + sedentaryModel.getStartMinute());
        String string3 = getString(R.string.common_end_time);
        string3.getClass();
        b bVar3 = new b(string3, (sedentaryModel.getEndHour() * 60) + sedentaryModel.getEndMinute());
        String string4 = getString(R.string.alarm_clock_repeat);
        string4.getClass();
        c19275eM8221f.m93064a0(C20803r.m97730q(aVar, bVar, bVar2, bVar3, new b(string4, sedentaryModel.getRepeat())));
    }

    /* JADX INFO: renamed from: E */
    public final void m94314E() {
        CustomDialog.show(new d(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: F */
    public final void m94315F(int i10) {
        CustomDialog.show(new e(i10, R.layout.h_m_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: H */
    public final void m94316H(SedentaryModel sedentaryModel) {
        if (this.f98520m.m94294a(sedentaryModel)) {
            m94313C(this.f98520m.m94296c());
            return;
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("已有本地久坐提醒编辑，忽略设备返回的旧配置：" + sedentaryModel, new Object[0]);
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_sedentary_remind;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        int intExtra;
        super.onActivityResult(i10, i11, intent);
        if (i10 != 122 || i11 != -1 || intent == null || (intExtra = intent.getIntExtra("repeat_value", -1)) < 0) {
            return;
        }
        this.f98520m.m94300g(intExtra);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("返回结果是：" + intExtra, new Object[0]);
        m94306G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        RecyclerView recyclerView = ((AbstractC1967y5) m8331l()).f9101A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: wm.s
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19776y.m94310x(this.f98512a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(m94305D());
        SedentaryModel sedentaryModelM94302a = (SedentaryModel) C21275b0.f103086a.m99172k().m63907f("sedentary_model", SedentaryModel.class);
        if (sedentaryModelM94302a == null) {
            sedentaryModelM94302a = C19769r.f98509c.m94302a();
        }
        C19769r c19769r = new C19769r(sedentaryModelM94302a);
        this.f98520m = c19769r;
        m94313C(c19769r.m94296c());
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: q */
    public void mo8336q() {
        BTCommandManager.getInstance().command_a2d_getSedentary();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new c(null), 3, null);
    }

    @Override // p711wm.AbstractC19767p
    /* JADX INFO: renamed from: s */
    public Object mo94270s(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        SedentaryModel sedentaryModelM94296c = this.f98520m.m94296c();
        C15836a.f84054a.m80962q(m8332m()).mo80953a("设置久坐提醒：" + sedentaryModelM94296c, new Object[0]);
        C17762r.f90892k1.m86958a().m86866c4(sedentaryModelM94296c);
        C21275b0.f103086a.m99177r("sedentary_model", sedentaryModelM94296c);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: wm.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f98521a;

        public /* synthetic */ a(boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? false : z10);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m94317a() {
            return this.f98521a;
        }

        public a(boolean z10) {
            this.f98521a = z10;
        }

        public a() {
            this(false, 1, null);
        }
    }
}
