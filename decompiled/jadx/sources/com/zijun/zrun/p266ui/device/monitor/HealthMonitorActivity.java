package com.zijun.zrun.p266ui.device.monitor;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1696e1;
import bm.AbstractC1944w8;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.monitor.HealthMonitorActivity;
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
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class HealthMonitorActivity extends AbstractActivityC12349a<AbstractC1696e1> {

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.monitor.HealthMonitorActivity$a */
    public static final class C12570a {

        /* JADX INFO: renamed from: a */
        public final EnumC12571b f70877a;

        /* JADX INFO: renamed from: b */
        public final String f70878b;

        /* JADX INFO: renamed from: c */
        public final int f70879c;

        public C12570a(EnumC12571b enumC12571b, String str, int i10) {
            enumC12571b.getClass();
            str.getClass();
            this.f70877a = enumC12571b;
            this.f70878b = str;
            this.f70879c = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m68108a() {
            return this.f70879c;
        }

        /* JADX INFO: renamed from: b */
        public final String m68109b() {
            return this.f70878b;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC12571b m68110c() {
            return this.f70877a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12570a)) {
                return false;
            }
            C12570a c12570a = (C12570a) obj;
            return this.f70877a == c12570a.f70877a && C15526s.m79938b(this.f70878b, c12570a.f70878b) && this.f70879c == c12570a.f70879c;
        }

        public int hashCode() {
            return (((this.f70877a.hashCode() * 31) + this.f70878b.hashCode()) * 31) + Integer.hashCode(this.f70879c);
        }

        public String toString() {
            return "Item(type=" + this.f70877a + ", name=" + this.f70878b + ", iconRes=" + this.f70879c + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.monitor.HealthMonitorActivity$b */
    public enum EnumC12571b {
        HEART,
        TEMPERATURE,
        BLOOD_PRESSURE,
        BLOOD_OXYGEN;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f70885f = C13782b.m73170a(m68111a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.monitor.HealthMonitorActivity$c */
    public static final /* synthetic */ class C12572c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70886a;

        static {
            int[] iArr = new int[EnumC12571b.values().length];
            try {
                iArr[EnumC12571b.HEART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12571b.TEMPERATURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12571b.BLOOD_PRESSURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12571b.BLOOD_OXYGEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70886a = iArr;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68103K(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C12570a c12570a = (C12570a) aVar.m93082k();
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
            abstractC1944w8.f8997A.setImageResource(c12570a.m68108a());
            abstractC1944w8.f8999C.setText(c12570a.m68109b());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68104M(HealthMonitorActivity healthMonitorActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        int i11 = C12572c.f70886a[((C12570a) aVar.m93082k()).m68110c().ordinal()];
        if (i11 == 1) {
            C15836a.f84054a.m80962q(healthMonitorActivity.getTAG()).mo80953a("点击心率监测", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/MonitorSettingActivity").m93735w("itemType", EnumC12571b.HEART.ordinal()), null, null, 3, null);
        } else if (i11 == 2) {
            C15836a.f84054a.m80962q(healthMonitorActivity.getTAG()).mo80953a("点击温度监测", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/MonitorSettingActivity").m93735w("itemType", EnumC12571b.TEMPERATURE.ordinal()), null, null, 3, null);
        } else if (i11 == 3) {
            C15836a.f84054a.m80962q(healthMonitorActivity.getTAG()).mo80953a("点击血压监测", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/MonitorSettingActivity").m93735w("itemType", EnumC12571b.BLOOD_PRESSURE.ordinal()), null, null, 3, null);
        } else {
            if (i11 != 4) {
                C16666h.m83504a();
                return null;
            }
            C15836a.f84054a.m80962q(healthMonitorActivity.getTAG()).mo80953a("点击血氧监测", new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/MonitorSettingActivity").m93735w("itemType", EnumC12571b.BLOOD_OXYGEN.ordinal()), null, null, 3, null);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static int m68105N(C12570a c12570a, int i10) {
        c12570a.getClass();
        return R.layout.item_controll;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m68106O(final HealthMonitorActivity healthMonitorActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: qm.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(HealthMonitorActivity.m68105N((HealthMonitorActivity.C12570a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C12570a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12570a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12570a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: qm.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return HealthMonitorActivity.m68103K((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.item_cl, new InterfaceC16571p() { // from class: qm.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return HealthMonitorActivity.m68104M(this.f91552a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    private final List<C12570a> m68107P() {
        ArrayList arrayList = new ArrayList();
        EnumC12571b enumC12571b = EnumC12571b.HEART;
        String string = getString(R.string.health_monitor_heart_rate);
        string.getClass();
        arrayList.add(new C12570a(enumC12571b, string, R.mipmap.heart_rate_monitor_icon));
        byte[] bArrM99161d = C21275b0.m99161d(C21275b0.f103086a, "function_bytes", null, 2, null);
        if (bArrM99161d.length >= 8) {
            C21328y0.a aVar = C21328y0.f103277a;
            if (aVar.m99412h(bArrM99161d, 19) == 1) {
                EnumC12571b enumC12571b2 = EnumC12571b.TEMPERATURE;
                String string2 = getString(R.string.health_monitor_body_temperature);
                string2.getClass();
                arrayList.add(new C12570a(enumC12571b2, string2, R.mipmap.temperature_monitor_icon));
            }
            int iM99412h = aVar.m99412h(bArrM99161d, 1);
            int iM99412h2 = aVar.m99412h(bArrM99161d, 28);
            if (iM99412h == 1 && iM99412h2 == 1) {
                EnumC12571b enumC12571b3 = EnumC12571b.BLOOD_PRESSURE;
                String string3 = getString(R.string.health_monitor_blood_pressure);
                string3.getClass();
                arrayList.add(new C12570a(enumC12571b3, string3, R.mipmap.blood_pressure_monitor_icon));
            }
            if (aVar.m99412h(bArrM99161d, 60) == 1) {
                EnumC12571b enumC12571b4 = EnumC12571b.BLOOD_OXYGEN;
                String string4 = getString(R.string.health_monitor_blood_oxygen);
                string4.getClass();
                arrayList.add(new C12570a(enumC12571b4, string4, R.mipmap.blood_oxygen_monitor_icon));
            }
        }
        return arrayList;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_health_monitor;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.device_health_monitoring);
        string.getClass();
        Toolbar toolbar = getMBind().f7724B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f7723A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: qm.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return HealthMonitorActivity.m68106O(this.f91551a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(m68107P());
    }
}
