package com.zijun.zrun.p266ui.permission;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1647a8;
import bm.AbstractC1883s;
import bo.InterfaceC2014e;
import cm.C2298v0;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.permission.AppPermissionActivity;
import hn.C14398f;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p583qj.C17709h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21286f;

/* JADX INFO: loaded from: classes5.dex */
public final class AppPermissionActivity extends AbstractActivityC12349a<AbstractC1883s> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72125h = new C1066y0(C15512k0.m79893b(C14398f.class), new C12782c(this), new C12781b(this), new C12783d(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AppPermissionActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.permission.AppPermissionActivity$observePermissions$1", m71961f = "AppPermissionActivity.kt", m71962l = {65}, m71963m = "invokeSuspend")
    public static final class C12780a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72126h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AppPermissionActivity$a$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.permission.AppPermissionActivity$observePermissions$1$1", m71961f = "AppPermissionActivity.kt", m71962l = {66}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72128h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppPermissionActivity f72129i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AppPermissionActivity$a$a$a, reason: collision with other inner class name */
            public static final class C21665a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AppPermissionActivity f72130a;

                public C21665a(AppPermissionActivity appPermissionActivity) {
                    this.f72130a = appPermissionActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<C2298v0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    RecyclerView recyclerView = this.f72130a.getMBind().f8701A;
                    recyclerView.getClass();
                    C1571b.m8230o(recyclerView, list);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppPermissionActivity appPermissionActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72129i = appPermissionActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72129i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72128h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<List<C2298v0>> interfaceC2041k0M75261R = this.f72129i.m69097R().m75261R();
                    C21665a c21665a = new C21665a(this.f72129i);
                    this.f72128h = 1;
                    if (interfaceC2041k0M75261R.mo1397a(c21665a, this) == objM10689f) {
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

        public C12780a(InterfaceC2014e<? super C12780a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AppPermissionActivity.this.new C12780a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12780a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72126h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AppPermissionActivity appPermissionActivity = AppPermissionActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(appPermissionActivity, null);
                this.f72126h = 1;
                if (C1030g0.m5278b(appPermissionActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AppPermissionActivity$b */
    public static final class C12781b extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72131f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12781b(ActivityC12919j activityC12919j) {
            super(0);
            this.f72131f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72131f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AppPermissionActivity$c */
    public static final class C12782c extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72132f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12782c(ActivityC12919j activityC12919j) {
            super(0);
            this.f72132f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72132f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AppPermissionActivity$d */
    public static final class C12783d extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72133f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72134g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12783d(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72133f = interfaceC16556a;
            this.f72134g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72133f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72134g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m69089K(C2298v0 c2298v0, int i10) {
        c2298v0.getClass();
        return R.layout.item_app_permission;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m69090M(AppPermissionActivity appPermissionActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C2298v0 c2298v0 = (C2298v0) aVar.m93082k();
        AbstractC1647a8 abstractC1647a8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1647a8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1647a8)) {
                    objInvoke = null;
                }
                AbstractC1647a8 abstractC1647a9 = (AbstractC1647a8) objInvoke;
                aVar.m93086o(abstractC1647a9);
                abstractC1647a8 = abstractC1647a9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1647a8 = (AbstractC1647a8) (interfaceC18964aM93084m instanceof AbstractC1647a8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1647a8 != null) {
            abstractC1647a8.f7462D.setText(c2298v0.m9606g());
            abstractC1647a8.f7460B.setText(c2298v0.m9602c());
            boolean zM9603d = c2298v0.m9603d();
            TextView textView = abstractC1647a8.f7461C;
            if (zM9603d) {
                textView.setText(R.string.permission_granted);
                abstractC1647a8.f7461C.setTextColor(appPermissionActivity.getColor(R.color.gray_text));
            } else {
                textView.setText(C15526s.m79938b(c2298v0.m9604e(), "auto_start") ? R.string.permission_go_settings : R.string.permission_not_granted);
                abstractC1647a8.f7461C.setTextColor(appPermissionActivity.getColor(R.color.theme_color));
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m69091N(AppPermissionActivity appPermissionActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        appPermissionActivity.m69100V((C2298v0) aVar.m93082k());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static void m69092O(AppPermissionActivity appPermissionActivity, C2298v0 c2298v0, List list, boolean z10) {
        list.getClass();
        if (z10) {
            C15836a.f84054a.m80962q(appPermissionActivity.getTAG()).mo80953a("权限组授权成功: " + c2298v0.m9604e(), new Object[0]);
            appPermissionActivity.m69097R().m75262S();
            return;
        }
        List<String> listM9605f = c2298v0.m9605f();
        if (!(listM9605f instanceof Collection) || !listM9605f.isEmpty()) {
            Iterator<T> it = listM9605f.iterator();
            while (it.hasNext()) {
                if (XXPermissions.isDoNotAskAgainPermissions(appPermissionActivity, (String) it.next())) {
                    C15836a.f84054a.m80962q(appPermissionActivity.getTAG()).mo80953a("权限组永久拒绝，跳应用设置页: " + c2298v0.m9604e(), new Object[0]);
                    appPermissionActivity.m69099T();
                    return;
                }
            }
        }
        appPermissionActivity.m69097R().m75262S();
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m69093P(final AppPermissionActivity appPermissionActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: hn.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AppPermissionActivity.m69089K((C2298v0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2298v0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2298v0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2298v0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: hn.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AppPermissionActivity.m69090M(this.f79189a, (C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item}, new InterfaceC16571p() { // from class: hn.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AppPermissionActivity.m69091N(this.f79190a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    private final void m69095U() {
        try {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivity(intent);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "打开悬浮窗授权页失败，退回应用详情页", new Object[0]);
            m69099T();
        }
    }

    /* JADX INFO: renamed from: W */
    private final void m69096W() {
        RecyclerView recyclerView = getMBind().f8701A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: hn.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AppPermissionActivity.m69093P(this.f79188a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: R */
    public final C14398f m69097R() {
        return (C14398f) this.f72125h.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final void m69098S() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12780a(null), 3, null);
    }

    /* JADX INFO: renamed from: T */
    public final void m69099T() {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivity(intent);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "打开应用详情设置页失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m69100V(final C2298v0 c2298v0) {
        if (c2298v0.m9603d()) {
            return;
        }
        if (C15526s.m79938b(c2298v0.m9604e(), "overlay")) {
            m69095U();
            return;
        }
        if (C15526s.m79938b(c2298v0.m9604e(), "auto_start")) {
            C19531e.m93722s(C17709h.m86336c("/app/AutoStartGuideActivity"), null, null, 3, null);
            return;
        }
        if (C15526s.m79938b(c2298v0.m9604e(), "battery_optimization")) {
            C21286f.f103108a.m99201b(this);
        } else {
            if (c2298v0.m9605f().isEmpty()) {
                return;
            }
            XXPermissions xXPermissionsWith = XXPermissions.with(this);
            String[] strArr = (String[]) c2298v0.m9605f().toArray(new String[0]);
            xXPermissionsWith.permission((String[]) Arrays.copyOf(strArr, strArr.length)).request(new OnPermissionCallback() { // from class: hn.e
                @Override // com.hjq.permissions.OnPermissionCallback
                public final void onGranted(List list, boolean z10) {
                    AppPermissionActivity.m69092O(this.f79191a, c2298v0, list, z10);
                }
            });
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_app_permission;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.permission_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8702B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m69096W();
        m69098S();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m69097R().m75262S();
    }
}
