package com.zijun.zrun.p266ui.main;

import android.content.Intent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1760i9;
import bm.AbstractC1962y0;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.main.DeviceListActivity;
import com.zijun.zrun.p266ui.main.badge.HomeBadgeActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p029b7.C1525f;
import p029b7.C1530k;
import p269d.ActivityC12919j;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p583qj.C17709h;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p700wa.C19685a;
import p739xn.C20221e0;
import p739xn.InterfaceC20227i;
import p789zl.C21275b0;
import pk.EnumC17471d;

/* JADX INFO: loaded from: classes5.dex */
public final class DeviceListActivity extends AbstractActivityC12349a<AbstractC1962y0> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71888h = new C1066y0(C15512k0.m79893b(C12739a.class), new C12728d(this), new C12727c(this), new C12729e(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.DeviceListActivity$b */
    public static final /* synthetic */ class C12726b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f71896a;

        static {
            int[] iArr = new int[EnumC17471d.values().length];
            try {
                iArr[EnumC17471d.WATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC17471d.SPEAKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC17471d.ALARM_CLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC17471d.BAJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71896a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.DeviceListActivity$c */
    public static final class C12727c extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71897f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12727c(ActivityC12919j activityC12919j) {
            super(0);
            this.f71897f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71897f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.DeviceListActivity$d */
    public static final class C12728d extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71898f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12728d(ActivityC12919j activityC12919j) {
            super(0);
            this.f71898f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71898f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.DeviceListActivity$e */
    public static final class C12729e extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71899f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71900g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12729e(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71899f = interfaceC16556a;
            this.f71900g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71899f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71900g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68860K(final DeviceListActivity deviceListActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: an.w
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(DeviceListActivity.m68863O((DeviceListActivity.C12725a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C12725a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12725a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12725a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: an.x
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return DeviceListActivity.m68862N(this.f1645a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.device_item, new InterfaceC16571p() { // from class: an.y
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return DeviceListActivity.m68861M(this.f1647a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68861M(DeviceListActivity deviceListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        int i11 = C12726b.f71896a[((C12725a) aVar.m93082k()).m68867b().ordinal()];
        if (i11 == 1) {
            C21275b0.f103086a.m99175p("device_type", Integer.valueOf(EnumC17471d.WATCH.m85422c()));
            C19531e.m93722s(C17709h.m86336c("/app/MainActivity").m93734v(603979776), null, null, 3, null);
            C15836a.f84054a.m80962q(deviceListActivity.getTAG()).mo80953a("导航页面WATCH", new Object[0]);
        } else if (i11 == 2) {
            C15836a.f84054a.m80962q(deviceListActivity.getTAG()).mo80953a("导航页面SPEAKER", new Object[0]);
        } else if (i11 == 3) {
            C21275b0.f103086a.m99175p("device_type", Integer.valueOf(EnumC17471d.ALARM_CLOCK.m85422c()));
            C19531e.m93722s(C17709h.m86336c("/app/AudioActivity").m93734v(603979776), null, null, 3, null);
        } else if (i11 != 4) {
            C15836a.f84054a.m80962q(deviceListActivity.getTAG()).mo80954b("未识别到设备类型，无法导航页面！", new Object[0]);
        } else {
            C21275b0.f103086a.m99175p("device_type", Integer.valueOf(EnumC17471d.BAJI.m85422c()));
            deviceListActivity.m68865Q();
            C15836a.f84054a.m80962q(deviceListActivity.getTAG()).mo80953a("导航页面BAJI", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68862N(DeviceListActivity deviceListActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1760i9 abstractC1760i9 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1760i9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1760i9)) {
                    objInvoke = null;
                }
                AbstractC1760i9 abstractC1760i10 = (AbstractC1760i9) objInvoke;
                aVar.m93086o(abstractC1760i10);
                abstractC1760i9 = abstractC1760i10;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1760i9 = (AbstractC1760i9) (interfaceC18964aM93084m instanceof AbstractC1760i9 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1760i9 != null) {
            C12725a c12725a = (C12725a) aVar.m93082k();
            abstractC1760i9.f8159D.setText(c12725a.m68872g() != 0 ? deviceListActivity.getString(c12725a.m68872g()) : c12725a.m68871f());
            abstractC1760i9.f8158C.setText(c12725a.m68870e() != 0 ? deviceListActivity.getString(c12725a.m68870e()) : c12725a.m68869d());
            if (c12725a.m68868c() != -1) {
                ImageView imageView = abstractC1760i9.f8156A;
                imageView.getClass();
                C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(Integer.valueOf(c12725a.m68868c())), imageView).m8039a());
            } else {
                int length = c12725a.m68866a().length();
                ImageView imageView2 = abstractC1760i9.f8156A;
                if (length > 0) {
                    imageView2.getClass();
                    C16402c0.m82562a(imageView2.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView2.getContext()).m8040b(c12725a.m68866a()), imageView2).m8039a());
                } else {
                    imageView2.getClass();
                    C16402c0.m82562a(imageView2.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView2.getContext()).m8040b(Integer.valueOf(R.mipmap.device_watch_default_icon)), imageView2).m8039a());
                }
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m68863O(C12725a c12725a, int i10) {
        c12725a.getClass();
        return R.layout.item_device_type;
    }

    /* JADX INFO: renamed from: P */
    public final C12739a m68864P() {
        return (C12739a) this.f71888h.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final void m68865Q() {
        try {
            try {
                C19531e.m93722s(C17709h.m86336c("/app/HomeBadgeActivity").m93734v(603979776), null, null, 3, null);
            } catch (Exception unused) {
                Toast.makeText(this, "无法打开BADGE页面", 0).show();
            }
        } catch (Exception unused2) {
            Intent intent = new Intent(this, (Class<?>) HomeBadgeActivity.class);
            intent.setFlags(603979776);
            startActivity(intent);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_device_list;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Window window = getWindow();
        window.getClass();
        transparentSystemBar2(window);
        C19685a.m94162a(this, false);
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        RecyclerView recyclerView = getMBind().f9077C;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: an.v
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return DeviceListActivity.m68860K(this.f1636a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(m68864P().m68916R());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.DeviceListActivity$a */
    public static final class C12725a {

        /* JADX INFO: renamed from: a */
        public final EnumC17471d f71889a;

        /* JADX INFO: renamed from: b */
        public final int f71890b;

        /* JADX INFO: renamed from: c */
        public final int f71891c;

        /* JADX INFO: renamed from: d */
        public final String f71892d;

        /* JADX INFO: renamed from: e */
        public final String f71893e;

        /* JADX INFO: renamed from: f */
        public final int f71894f;

        /* JADX INFO: renamed from: g */
        public final String f71895g;

        public /* synthetic */ C12725a(EnumC17471d enumC17471d, int i10, int i11, String str, String str2, int i12, String str3, int i13, C15509j c15509j) {
            this(enumC17471d, (i13 & 2) != 0 ? 0 : i10, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? "" : str, (i13 & 16) != 0 ? "" : str2, (i13 & 32) != 0 ? -1 : i12, (i13 & 64) != 0 ? "" : str3);
        }

        /* JADX INFO: renamed from: a */
        public final String m68866a() {
            return this.f71895g;
        }

        /* JADX INFO: renamed from: b */
        public final EnumC17471d m68867b() {
            return this.f71889a;
        }

        /* JADX INFO: renamed from: c */
        public final int m68868c() {
            return this.f71894f;
        }

        /* JADX INFO: renamed from: d */
        public final String m68869d() {
            return this.f71893e;
        }

        /* JADX INFO: renamed from: e */
        public final int m68870e() {
            return this.f71891c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12725a)) {
                return false;
            }
            C12725a c12725a = (C12725a) obj;
            return this.f71889a == c12725a.f71889a && this.f71890b == c12725a.f71890b && this.f71891c == c12725a.f71891c && C15526s.m79938b(this.f71892d, c12725a.f71892d) && C15526s.m79938b(this.f71893e, c12725a.f71893e) && this.f71894f == c12725a.f71894f && C15526s.m79938b(this.f71895g, c12725a.f71895g);
        }

        /* JADX INFO: renamed from: f */
        public final String m68871f() {
            return this.f71892d;
        }

        /* JADX INFO: renamed from: g */
        public final int m68872g() {
            return this.f71890b;
        }

        public int hashCode() {
            return (((((((((((this.f71889a.hashCode() * 31) + Integer.hashCode(this.f71890b)) * 31) + Integer.hashCode(this.f71891c)) * 31) + this.f71892d.hashCode()) * 31) + this.f71893e.hashCode()) * 31) + Integer.hashCode(this.f71894f)) * 31) + this.f71895g.hashCode();
        }

        public String toString() {
            return "DeviceModel(deviceType=" + this.f71889a + ", titleRes=" + this.f71890b + ", subTitleRes=" + this.f71891c + ", title=" + this.f71892d + ", subTitle=" + this.f71893e + ", resImage=" + this.f71894f + ", deviceImage=" + this.f71895g + ")";
        }

        public C12725a(EnumC17471d enumC17471d, int i10, int i11, String str, String str2, int i12, String str3) {
            enumC17471d.getClass();
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.f71889a = enumC17471d;
            this.f71890b = i10;
            this.f71891c = i11;
            this.f71892d = str;
            this.f71893e = str2;
            this.f71894f = i12;
            this.f71895g = str3;
        }
    }
}
