package com.zijun.zrun.p266ui.device.smartRemind;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1670c3;
import bm.AbstractC1944w8;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.smartRemind.SmartRemindActivity;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class SmartRemindActivity extends AbstractActivityC12349a<AbstractC1670c3> {

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.smartRemind.SmartRemindActivity$a */
    public static final class C12632a {

        /* JADX INFO: renamed from: a */
        public final EnumC12633b f71588a;

        /* JADX INFO: renamed from: b */
        public final String f71589b;

        /* JADX INFO: renamed from: c */
        public final int f71590c;

        public C12632a(EnumC12633b enumC12633b, String str, int i10) {
            enumC12633b.getClass();
            str.getClass();
            this.f71588a = enumC12633b;
            this.f71589b = str;
            this.f71590c = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m68603a() {
            return this.f71590c;
        }

        /* JADX INFO: renamed from: b */
        public final String m68604b() {
            return this.f71589b;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC12633b m68605c() {
            return this.f71588a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12632a)) {
                return false;
            }
            C12632a c12632a = (C12632a) obj;
            return this.f71588a == c12632a.f71588a && C15526s.m79938b(this.f71589b, c12632a.f71589b) && this.f71590c == c12632a.f71590c;
        }

        public int hashCode() {
            return (((this.f71588a.hashCode() * 31) + this.f71589b.hashCode()) * 31) + Integer.hashCode(this.f71590c);
        }

        public String toString() {
            return "Item(type=" + this.f71588a + ", name=" + this.f71589b + ", iconRes=" + this.f71590c + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.smartRemind.SmartRemindActivity$b */
    public enum EnumC12633b {
        TARGET,
        DRINK,
        SEDENTARY;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f71595e = C13782b.m73170a(m68606a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.smartRemind.SmartRemindActivity$c */
    public static final /* synthetic */ class C12634c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f71596a;

        static {
            int[] iArr = new int[EnumC12633b.values().length];
            try {
                iArr[EnumC12633b.TARGET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12633b.DRINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12633b.SEDENTARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f71596a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.smartRemind.SmartRemindActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.SmartRemindActivity$observeHeartRateSupport$1", m71961f = "SmartRemindActivity.kt", m71962l = {PoiResult.Contents.CARD_TYPE_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12635d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71597h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.smartRemind.SmartRemindActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SmartRemindActivity f71599a;

            public a(SmartRemindActivity smartRemindActivity) {
                this.f71599a = smartRemindActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68607a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71599a.getMBind().f7570A;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, this.f71599a.m68601Q(z10));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68607a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12635d(InterfaceC2014e<? super C12635d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SmartRemindActivity.this.new C12635d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12635d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71597h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M86820R1 = C17762r.f90892k1.m86958a().m86820R1();
                a aVar = new a(SmartRemindActivity.this);
                this.f71597h = 1;
                if (interfaceC2041k0M86820R1.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68596K(SmartRemindActivity smartRemindActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        int i11 = C12634c.f71596a[((C12632a) aVar.m93082k()).m68605c().ordinal()];
        if (i11 == 1) {
            C15836a.f84054a.m80962q(smartRemindActivity.getTAG()).mo80953a("点击目标设置", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/RemindSettingActivity").m93735w("type", EnumC12633b.TARGET.ordinal()), null, null, 3, null);
        } else if (i11 == 2) {
            C15836a.f84054a.m80962q(smartRemindActivity.getTAG()).mo80953a("点击饮水提醒", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/RemindSettingActivity").m93735w("type", EnumC12633b.DRINK.ordinal()), null, null, 3, null);
        } else {
            if (i11 != 3) {
                C16666h.m83504a();
                return null;
            }
            C15836a.f84054a.m80962q(smartRemindActivity.getTAG()).mo80953a("点击久坐提醒", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/RemindSettingActivity").m93735w("type", EnumC12633b.SEDENTARY.ordinal()), null, null, 3, null);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68597M(final SmartRemindActivity smartRemindActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: wm.e0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SmartRemindActivity.m68599O((SmartRemindActivity.C12632a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C12632a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12632a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12632a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: wm.f0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SmartRemindActivity.m68598N((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.item_cl, new InterfaceC16571p() { // from class: wm.g0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SmartRemindActivity.m68596K(this.f98457a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68598N(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C12632a c12632a = (C12632a) aVar.m93082k();
        AbstractC1944w8 abstractC1944w8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1944w8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1944w8)) {
                    objInvoke = null;
                }
                AbstractC1944w8 abstractC1944w9 = (AbstractC1944w8) objInvoke;
                aVar.m93086o(abstractC1944w9);
                abstractC1944w8 = abstractC1944w9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1944w8 = (AbstractC1944w8) (interfaceC18964aM93084m instanceof AbstractC1944w8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1944w8 != null) {
            abstractC1944w8.f8997A.setImageResource(c12632a.m68603a());
            abstractC1944w8.f8999C.setText(c12632a.m68604b());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m68599O(C12632a c12632a, int i10) {
        c12632a.getClass();
        return R.layout.item_controll;
    }

    /* JADX INFO: renamed from: Q */
    public final List<C12632a> m68601Q(boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (z10) {
            EnumC12633b enumC12633b = EnumC12633b.TARGET;
            String string = getString(R.string.smart_remind_target_remind);
            string.getClass();
            arrayList.add(new C12632a(enumC12633b, string, R.mipmap.target_icon));
        }
        byte[] bArrM99161d = C21275b0.m99161d(C21275b0.f103086a, "function_bytes", null, 2, null);
        if (bArrM99161d.length >= 8 && C21328y0.f103277a.m99412h(bArrM99161d, 7) == 1) {
            EnumC12633b enumC12633b2 = EnumC12633b.DRINK;
            String string2 = getString(R.string.smart_remind_drink_remind);
            string2.getClass();
            arrayList.add(new C12632a(enumC12633b2, string2, R.mipmap.drink_icon));
        }
        EnumC12633b enumC12633b3 = EnumC12633b.SEDENTARY;
        String string3 = getString(R.string.smart_remind_sedentary_remind);
        string3.getClass();
        arrayList.add(new C12632a(enumC12633b3, string3, R.mipmap.sedentary_icon));
        return arrayList;
    }

    /* JADX INFO: renamed from: R */
    public final void m68602R() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12635d(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_smart_remind;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.device_smart_reminder);
        string.getClass();
        Toolbar toolbar = getMBind().f7571B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f7570A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: wm.d0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SmartRemindActivity.m68597M(this.f98453a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        m68602R();
    }
}
