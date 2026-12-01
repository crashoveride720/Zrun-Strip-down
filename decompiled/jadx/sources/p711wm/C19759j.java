package p711wm;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1756i5;
import bm.AbstractC1815m9;
import bm.AbstractC1841o9;
import bm.AbstractC1867q9;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16514m;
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
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: wm.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C19759j extends AbstractC19767p<AbstractC1756i5> {

    /* JADX INFO: renamed from: i */
    public C19765n f98464i;

    /* JADX INFO: renamed from: j */
    public int f98465j;

    /* JADX INFO: renamed from: wm.j$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.DrinkRemindFragment$initData$1", m71961f = "DrinkRemindFragment.kt", m71962l = {197}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f98468h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C19759j.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f98468h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C19765n c19765nM94264H = C19759j.this.m94264H();
                this.f98468h = 1;
                obj = c19765nM94264H.m94287S(this);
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
            List<Object> listM94289U = C19759j.this.m94264H().m94289U();
            listM94289U.getClass();
            List listM79914c = C15520o0.m79914c(listM94289U);
            if (list.isEmpty()) {
                listM79914c.addAll(C19759j.this.m94264H().m94288T());
            } else {
                listM79914c.addAll(list);
            }
            Object objM97544j0 = C20771a0.m97544j0(listM79914c);
            if (objM97544j0 instanceof C16514m) {
                C19759j.this.m94266K(((C16514m) objM97544j0).m83024f());
            }
            Object obj2 = listM79914c.get(1);
            if (obj2 instanceof b) {
                ((b) obj2).m94274b(C19759j.this.m94262F());
                C19759j.this.m94269O();
            }
            RecyclerView recyclerView = ((AbstractC1756i5) C19759j.this.m8331l()).f8124A;
            recyclerView.getClass();
            C1571b.m8230o(recyclerView, listM79914c);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: wm.j$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.DrinkRemindFragment$observe$1", m71961f = "DrinkRemindFragment.kt", m71962l = {52}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f98470h;

        /* JADX INFO: renamed from: wm.j$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19759j f98472a;

            public a(C19759j c19759j) {
                this.f98472a = c19759j;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17776y.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f98472a.m94268N(cVar.m86987a());
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: wm.j$d$b */
        public static final class b implements InterfaceC2026d<Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f98473a;

            /* JADX INFO: renamed from: wm.j$d$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f98474a;

                /* JADX INFO: renamed from: wm.j$d$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.DrinkRemindFragment$observe$1$invokeSuspend$$inlined$filterIsInstance$1$2", m71961f = "DrinkRemindFragment.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21786a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f98475h;

                    /* JADX INFO: renamed from: i */
                    public int f98476i;

                    /* JADX INFO: renamed from: j */
                    public Object f98477j;

                    /* JADX INFO: renamed from: k */
                    public Object f98478k;

                    /* JADX INFO: renamed from: m */
                    public Object f98480m;

                    /* JADX INFO: renamed from: n */
                    public Object f98481n;

                    /* JADX INFO: renamed from: o */
                    public int f98482o;

                    public C21786a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f98475h = obj;
                        this.f98476i |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC2028e interfaceC2028e) {
                    this.f98474a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21786a c21786a;
                    if (interfaceC2014e instanceof C21786a) {
                        c21786a = (C21786a) interfaceC2014e;
                        int i10 = c21786a.f98476i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21786a.f98476i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21786a = new C21786a(interfaceC2014e);
                        }
                    } else {
                        c21786a = new C21786a(interfaceC2014e);
                    }
                    Object obj2 = c21786a.f98475h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21786a.f98476i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f98474a;
                        if (obj instanceof AbstractC17776y.c) {
                            c21786a.f98477j = C13441l.m71974a(obj);
                            c21786a.f98478k = C13441l.m71974a(c21786a);
                            c21786a.f98480m = C13441l.m71974a(obj);
                            c21786a.f98481n = C13441l.m71974a(interfaceC2028e);
                            c21786a.f98482o = 0;
                            c21786a.f98476i = 1;
                            if (interfaceC2028e.emit(obj, c21786a) == objM10689f) {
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
                this.f98473a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Object> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f98473a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C19759j.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f98470h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86779E1());
                a aVar = new a(C19759j.this);
                this.f98470h = 1;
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

    /* JADX INFO: renamed from: wm.j$e */
    public static final class e extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f98484b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, int i11) {
            super(i11);
            this.f98484b = i10;
        }

        /* JADX INFO: renamed from: a */
        public static void m94276a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m94277b(TimeWheelLayout timeWheelLayout, C19759j c19759j, int i10, CustomDialog customDialog, View view) {
            int selectedHour = timeWheelLayout.getSelectedHour();
            int selectedMinute = timeWheelLayout.getSelectedMinute();
            RecyclerView recyclerView = ((AbstractC1756i5) c19759j.m8331l()).f8124A;
            recyclerView.getClass();
            C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
            C16514m c16514m = null;
            if (c19275eM8221f.m93049K(i10)) {
                Object obj = c19275eM8221f.m93074z().get(i10);
                c16514m = (C16514m) (obj instanceof C16514m ? obj : null);
            } else if (c19275eM8221f.m93048J(i10)) {
                Object obj2 = c19275eM8221f.m93072x().get((i10 - c19275eM8221f.m93073y()) - c19275eM8221f.m93041C());
                c16514m = (C16514m) (obj2 instanceof C16514m ? obj2 : null);
            } else {
                List<Object> listM93043E = c19275eM8221f.m93043E();
                if (listM93043E != null) {
                    Object objM97535a0 = C20771a0.m97535a0(listM93043E, i10 - c19275eM8221f.m93073y());
                    c16514m = (C16514m) (objM97535a0 instanceof C16514m ? objM97535a0 : null);
                }
            }
            if (c16514m != null) {
                c16514m.m83026h(selectedHour);
                c16514m.m83027i(selectedMinute);
                RecyclerView recyclerView2 = ((AbstractC1756i5) c19759j.m8331l()).f8124A;
                recyclerView2.getClass();
                C1571b.m8221f(recyclerView2).notifyItemChanged(i10);
            }
            C15836a.f84054a.m80962q(c19759j.m8332m()).mo80953a("选择的时间：" + selectedHour + "  " + selectedMinute, new Object[0]);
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
            final C19759j c19759j = C19759j.this;
            final int i10 = this.f98484b;
            button.setOnClickListener(new View.OnClickListener() { // from class: wm.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19759j.e.m94277b(timeWheelLayout, c19759j, i10, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: wm.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19759j.e.m94276a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: A */
    public static C20221e0 m94250A(C19759j c19759j, C19275e.a aVar) throws IllegalAccessException {
        AbstractC1815m9 abstractC1815m9;
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1867q9 abstractC1867q9 = null;
        AbstractC1841o9 abstractC1841o9 = null;
        if (itemViewType == R.layout.item_drink_head) {
            final a aVar2 = (a) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1841o9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1841o9)) {
                        objInvoke = null;
                    }
                    AbstractC1841o9 abstractC1841o10 = (AbstractC1841o9) objInvoke;
                    aVar.m93086o(abstractC1841o10);
                    abstractC1841o9 = abstractC1841o10;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1841o9 = (AbstractC1841o9) (interfaceC18964aM93084m instanceof AbstractC1841o9 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1841o9 != null) {
                abstractC1841o9.f8536A.setChecked(aVar2.m94271a());
                abstractC1841o9.f8536A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wm.h
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        C19759j.m94259x(aVar2, compoundButton, z10);
                    }
                });
                abstractC1841o9.f8537B.setText(c19759j.getString(R.string.smart_remind_drink_remind));
            }
        } else if (itemViewType == R.layout.item_drink) {
            final C16514m c16514m = (C16514m) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1815m9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1815m9)) {
                        objInvoke2 = null;
                    }
                    abstractC1815m9 = (AbstractC1815m9) objInvoke2;
                    aVar.m93086o(abstractC1815m9);
                } catch (InvocationTargetException unused2) {
                    abstractC1815m9 = null;
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                if (!(interfaceC18964aM93084m2 instanceof AbstractC1815m9)) {
                    interfaceC18964aM93084m2 = null;
                }
                abstractC1815m9 = (AbstractC1815m9) interfaceC18964aM93084m2;
            }
            if (abstractC1815m9 != null) {
                abstractC1815m9.f8421A.setText(c19759j.getString(c16514m.m83023e()));
                TextView textView = abstractC1815m9.f8422B;
                C15518n0 c15518n0 = C15518n0.f83341a;
                textView.setText(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(c16514m.m83019a()), Integer.valueOf(c16514m.m83021c())}, 2)));
                abstractC1815m9.f8423C.setOnCheckedChangeListener(null);
                abstractC1815m9.f8423C.setChecked(c16514m.m83025g());
                abstractC1815m9.f8423C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wm.i
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                        C19759j.m94258w(c16514m, compoundButton, z10);
                    }
                });
            }
        } else if (itemViewType == R.layout.item_drink_setting) {
            b bVar = (b) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke3 = AbstractC1867q9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke3 instanceof AbstractC1867q9)) {
                        objInvoke3 = null;
                    }
                    AbstractC1867q9 abstractC1867q10 = (AbstractC1867q9) objInvoke3;
                    aVar.m93086o(abstractC1867q10);
                    abstractC1867q9 = abstractC1867q10;
                } catch (InvocationTargetException unused3) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m3 = aVar.m93084m();
                abstractC1867q9 = (AbstractC1867q9) (interfaceC18964aM93084m3 instanceof AbstractC1867q9 ? interfaceC18964aM93084m3 : null);
            }
            if (abstractC1867q9 != null) {
                abstractC1867q9.f8645A.setText(c19759j.m94263G(bVar.m94273a()));
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: B */
    public static C20221e0 m94251B(C19759j c19759j, C19275e.a aVar, int i10) {
        aVar.getClass();
        c19759j.m94265J(aVar.m93083l());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: C */
    public static C20221e0 m94252C(final C19759j c19759j, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: wm.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C19759j.m94260y((C19759j.a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: wm.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C19759j.m94256u((C19759j.b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        InterfaceC16571p interfaceC16571p3 = new InterfaceC16571p() { // from class: wm.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C19759j.m94261z((C16514m) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16514m.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16514m.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p3, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16514m.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p3, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: wm.e
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19759j.m94250A(this.f98454a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.select_time_tv, new InterfaceC16571p() { // from class: wm.f
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19759j.m94251B(this.f98455a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.repeat_tv, new InterfaceC16571p() { // from class: wm.g
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19759j.m94257v(this.f98456a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: I */
    private final void m94255I() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: u */
    public static int m94256u(b bVar, int i10) {
        bVar.getClass();
        return R.layout.item_drink_setting;
    }

    /* JADX INFO: renamed from: v */
    public static C20221e0 m94257v(C19759j c19759j, C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93723t(C17709h.m86336c("/app/WeekRepeatSelectActivity").m93735w("repeat", c19759j.f98465j), c19759j, 123, null, 4, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: w */
    public static void m94258w(C16514m c16514m, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        c16514m.m83028j(z10);
    }

    /* JADX INFO: renamed from: x */
    public static void m94259x(a aVar, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        aVar.m94272b(z10);
    }

    /* JADX INFO: renamed from: y */
    public static int m94260y(a aVar, int i10) {
        aVar.getClass();
        return R.layout.item_drink_head;
    }

    /* JADX INFO: renamed from: z */
    public static int m94261z(C16514m c16514m, int i10) {
        c16514m.getClass();
        return R.layout.item_drink;
    }

    /* JADX INFO: renamed from: F */
    public final int m94262F() {
        return this.f98465j;
    }

    /* JADX INFO: renamed from: G */
    public final String m94263G(int i10) {
        if (i10 == 0) {
            String string = getString(R.string.common_never);
            string.getClass();
            return string;
        }
        if (i10 == 127) {
            String string2 = getString(R.string.common_everyday);
            string2.getClass();
            return string2;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = {getString(R.string.mon), getString(R.string.tue), getString(R.string.wed), getString(R.string.thu), getString(R.string.fri), getString(R.string.sat), getString(R.string.sun)};
        for (int i11 = 0; i11 < 7; i11++) {
            if (C21328y0.f103277a.m99411g(i10, i11) == 1) {
                arrayList.add(strArr[i11]);
            }
        }
        return C20771a0.m97542h0(arrayList, " 、", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: H */
    public final C19765n m94264H() {
        C19765n c19765n = this.f98464i;
        if (c19765n != null) {
            return c19765n;
        }
        C15526s.m79949m("viewModel");
        return null;
    }

    /* JADX INFO: renamed from: J */
    public final void m94265J(int i10) {
        CustomDialog.show(new e(i10, R.layout.h_m_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: K */
    public final void m94266K(int i10) {
        this.f98465j = i10;
    }

    /* JADX INFO: renamed from: M */
    public final void m94267M(C19765n c19765n) {
        c19765n.getClass();
        this.f98464i = c19765n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m94268N(boolean z10) {
        RecyclerView recyclerView = ((AbstractC1756i5) m8331l()).f8124A;
        recyclerView.getClass();
        C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
        a aVar = null;
        if (c19275eM8221f.m93049K(0)) {
            Object obj = c19275eM8221f.m93074z().get(0);
            aVar = (a) (obj instanceof a ? obj : null);
        } else if (c19275eM8221f.m93048J(0)) {
            Object obj2 = c19275eM8221f.m93072x().get((0 - c19275eM8221f.m93073y()) - c19275eM8221f.m93041C());
            aVar = (a) (obj2 instanceof a ? obj2 : null);
        } else {
            List<Object> listM93043E = c19275eM8221f.m93043E();
            if (listM93043E != null) {
                Object objM97535a0 = C20771a0.m97535a0(listM93043E, 0 - c19275eM8221f.m93073y());
                aVar = (a) (objM97535a0 instanceof a ? objM97535a0 : null);
            }
        }
        if (aVar != null) {
            aVar.m94272b(z10);
            RecyclerView recyclerView2 = ((AbstractC1756i5) m8331l()).f8124A;
            recyclerView2.getClass();
            C1571b.m8221f(recyclerView2).notifyItemChanged(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public final void m94269O() {
        RecyclerView recyclerView = ((AbstractC1756i5) m8331l()).f8124A;
        recyclerView.getClass();
        C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
        b bVar = null;
        if (c19275eM8221f.m93049K(1)) {
            Object obj = c19275eM8221f.m93074z().get(1);
            bVar = (b) (obj instanceof b ? obj : null);
        } else if (c19275eM8221f.m93048J(1)) {
            Object obj2 = c19275eM8221f.m93072x().get((1 - c19275eM8221f.m93073y()) - c19275eM8221f.m93041C());
            bVar = (b) (obj2 instanceof b ? obj2 : null);
        } else {
            List<Object> listM93043E = c19275eM8221f.m93043E();
            if (listM93043E != null) {
                Object objM97535a0 = C20771a0.m97535a0(listM93043E, 1 - c19275eM8221f.m93073y());
                bVar = (b) (objM97535a0 instanceof b ? objM97535a0 : null);
            }
        }
        if (bVar != null) {
            bVar.m94274b(this.f98465j);
            RecyclerView recyclerView2 = ((AbstractC1756i5) m8331l()).f8124A;
            recyclerView2.getClass();
            C1571b.m8221f(recyclerView2).notifyItemChanged(1);
        }
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_drink_remind;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 123 && i11 == -1 && intent != null) {
            this.f98465j = intent.getIntExtra("repeat_value", -1);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("返回结果是：" + this.f98465j, new Object[0]);
            m94269O();
        }
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        BTCommandManager.getInstance().command_a2d_getDrinkEnable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m94267M((C19765n) new C1068z0(this, new C19766o(new C19764m(C17726d0.f90531a.m86442b().mo66943q()))).m5379a(C19765n.class));
        RecyclerView recyclerView = ((AbstractC1756i5) m8331l()).f8124A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: wm.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19759j.m94252C(this.f98446a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        m94255I();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new d(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p711wm.AbstractC19767p
    /* JADX INFO: renamed from: s */
    public Object mo94270s(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM94290V;
        RecyclerView recyclerView = ((AbstractC1756i5) m8331l()).f8124A;
        recyclerView.getClass();
        List<? extends Object> listM8222g = C1571b.m8222g(recyclerView);
        return (listM8222g == null || (objM94290V = m94264H().m94290V(listM8222g, this.f98465j, interfaceC2014e)) != C2524c.m10689f()) ? C20221e0.f100007a : objM94290V;
    }

    /* JADX INFO: renamed from: wm.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f98466a;

        public /* synthetic */ a(boolean z10, int i10, C15509j c15509j) {
            this((i10 & 1) != 0 ? false : z10);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m94271a() {
            return this.f98466a;
        }

        /* JADX INFO: renamed from: b */
        public final void m94272b(boolean z10) {
            this.f98466a = z10;
        }

        public a(boolean z10) {
            this.f98466a = z10;
        }

        public a() {
            this(false, 1, null);
        }
    }

    /* JADX INFO: renamed from: wm.j$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f98467a;

        public /* synthetic */ b(int i10, int i11, C15509j c15509j) {
            this((i11 & 1) != 0 ? 0 : i10);
        }

        /* JADX INFO: renamed from: a */
        public final int m94273a() {
            return this.f98467a;
        }

        /* JADX INFO: renamed from: b */
        public final void m94274b(int i10) {
            this.f98467a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f98467a == ((b) obj).f98467a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f98467a);
        }

        public String toString() {
            return "DrinkSetting(repeat=" + this.f98467a + ")";
        }

        public b(int i10) {
            this.f98467a = i10;
        }

        public b() {
            this(0, 1, null);
        }
    }
}
