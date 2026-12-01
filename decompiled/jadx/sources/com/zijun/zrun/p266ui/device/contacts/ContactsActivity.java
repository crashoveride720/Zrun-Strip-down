package com.zijun.zrun.p266ui.device.contacts;

import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1858q0;
import bm.AbstractC1866q8;
import bm.AbstractC1892s8;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.drake.statelayout.StateLayout;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.contacts.ContactsActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16510i;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.AbstractC12931v;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p499nm.C16544q;
import p499nm.C16545r;
import p583qj.C17709h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p678v9.C19276f;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class ContactsActivity extends AbstractActivityC12349a<AbstractC1858q0> {

    /* JADX INFO: renamed from: h */
    public C12446a f70167h;

    /* JADX INFO: renamed from: i */
    public int f70168i;

    /* JADX INFO: renamed from: j */
    public List<C16510i> f70169j;

    /* JADX INFO: renamed from: k */
    public boolean f70170k;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsActivity$init$3", m71961f = "ContactsActivity.kt", m71962l = {110}, m71963m = "invokeSuspend")
    public static final class C12440a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70171h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ContactsActivity f70173a;

            public a(ContactsActivity contactsActivity) {
                this.f70173a = contactsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67563a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                try {
                    this.f70173a.f70168i = i10;
                    if (i10 > 0) {
                        ContactsActivity contactsActivity = this.f70173a;
                        C15518n0 c15518n0 = C15518n0.f83341a;
                        String string = contactsActivity.getString(R.string.contacts_max_count);
                        string.getClass();
                        contactsActivity.m67561i0(String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i10)}, 1)));
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f70173a.getTAG()).mo80955c(e10, "更新联系人数量提示失败", new Object[0]);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67563a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12440a(InterfaceC2014e<? super C12440a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ContactsActivity.this.new C12440a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12440a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70171h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12446a c12446a = ContactsActivity.this.f70167h;
                if (c12446a == null) {
                    C15526s.m79949m("viewModel");
                    c12446a = null;
                }
                InterfaceC2041k0<Integer> interfaceC2041k0M67574Y = c12446a.m67574Y();
                a aVar = new a(ContactsActivity.this);
                this.f70171h = 1;
                if (interfaceC2041k0M67574Y.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsActivity$initRv$3", m71961f = "ContactsActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER}, m71963m = "invokeSuspend")
    public static final class C12441b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70174h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ContactsActivity f70176a;

            public a(ContactsActivity contactsActivity) {
                this.f70176a = contactsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16510i> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                String string;
                this.f70176a.f70169j = list;
                RecyclerView recyclerView = this.f70176a.getMBind().f8604A;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                TextView textView = this.f70176a.getMBind().f8608E;
                boolean zIsEmpty = list.isEmpty();
                ContactsActivity contactsActivity = this.f70176a;
                if (zIsEmpty) {
                    contactsActivity.getMBind().f8609F.f8958A.setVisibility(8);
                    StateLayout.m43898q(this.f70176a.getMBind().f8605B, null, 1, null);
                    string = this.f70176a.getString(R.string.contacts_add);
                } else {
                    contactsActivity.getMBind().f8609F.f8958A.setVisibility(0);
                    StateLayout.m43897o(this.f70176a.getMBind().f8605B, null, 1, null);
                    string = this.f70176a.getString(R.string.device_sync_contacts);
                }
                textView.setText(string);
                return C20221e0.f100007a;
            }
        }

        public C12441b(InterfaceC2014e<? super C12441b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ContactsActivity.this.new C12441b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12441b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70174h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12446a c12446a = ContactsActivity.this.f70167h;
                if (c12446a == null) {
                    C15526s.m79949m("viewModel");
                    c12446a = null;
                }
                InterfaceC2026d<List<C16510i>> interfaceC2026dM67573X = c12446a.m67573X();
                a aVar = new a(ContactsActivity.this);
                this.f70174h = 1;
                if (interfaceC2026dM67573X.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsActivity$observeSyncProgress$1", m71961f = "ContactsActivity.kt", m71962l = {136}, m71963m = "invokeSuspend")
    public static final class C12442c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70177h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ContactsActivity f70179a;

            public a(ContactsActivity contactsActivity) {
                this.f70179a = contactsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12446a.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70179a.m67562j0(bVar);
                return C20221e0.f100007a;
            }
        }

        public C12442c(InterfaceC2014e<? super C12442c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ContactsActivity.this.new C12442c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12442c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70177h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12446a c12446a = ContactsActivity.this.f70167h;
                if (c12446a == null) {
                    C15526s.m79949m("viewModel");
                    c12446a = null;
                }
                InterfaceC2041k0<C12446a.b> interfaceC2041k0M67575Z = c12446a.m67575Z();
                a aVar = new a(ContactsActivity.this);
                this.f70177h = 1;
                if (interfaceC2041k0M67575Z.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.ContactsActivity$observeSyncState$1", m71961f = "ContactsActivity.kt", m71962l = {145}, m71963m = "invokeSuspend")
    public static final class C12443d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70180h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ContactsActivity f70182a;

            public a(ContactsActivity contactsActivity) {
                this.f70182a = contactsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67566a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70182a.f70170k = z10;
                this.f70182a.getMBind().f8609F.f8958A.setEnabled(!z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67566a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12443d(InterfaceC2014e<? super C12443d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ContactsActivity.this.new C12443d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12443d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70180h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12446a c12446a = ContactsActivity.this.f70167h;
                if (c12446a == null) {
                    C15526s.m79949m("viewModel");
                    c12446a = null;
                }
                InterfaceC2041k0<Boolean> interfaceC2041k0M67576a0 = c12446a.m67576a0();
                a aVar = new a(ContactsActivity.this);
                this.f70180h = 1;
                if (interfaceC2041k0M67576a0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$e */
    public static final class C12444e implements OnPermissionCallback {
        public C12444e() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            super.onDenied(list, z10);
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C15836a.f84054a.m80962q(ContactsActivity.this.getTAG()).mo80953a("onGranted: 权限申请成功", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/AddContactsActivity"), null, null, 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.ContactsActivity$f */
    public static final class C12445f extends AbstractC12931v {
        public C12445f() {
            super(true);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            if (ContactsActivity.this.f70170k) {
                PopTip.show(R.string.contacts_syncing_cannot_exit);
            } else {
                m69791j(false);
                ContactsActivity.this.getOnBackPressedDispatcher().m69804l();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67538K(ContactsActivity contactsActivity, View view) {
        if (contactsActivity.m67555b0()) {
            C19531e.m93722s(C17709h.m86336c("/app/AddContactsActivity"), null, null, 3, null);
        } else {
            contactsActivity.m67554f0();
        }
    }

    /* JADX INFO: renamed from: M */
    public static int m67539M(C16510i c16510i, int i10) {
        c16510i.getClass();
        return R.layout.item_contact;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67540N(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1892s8 abstractC1892s8 = null;
        AbstractC1866q8 abstractC1866q8 = null;
        if (itemViewType == R.layout.item_contact) {
            C16510i c16510i = (C16510i) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1866q8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1866q8)) {
                        objInvoke = null;
                    }
                    AbstractC1866q8 abstractC1866q9 = (AbstractC1866q8) objInvoke;
                    aVar.m93086o(abstractC1866q9);
                    abstractC1866q8 = abstractC1866q9;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1866q8 = (AbstractC1866q8) (interfaceC18964aM93084m instanceof AbstractC1866q8 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1866q8 != null) {
                abstractC1866q8.f8641B.setText(c16510i.m82993b());
                abstractC1866q8.f8642C.setText(c16510i.m82994c());
                abstractC1866q8.f8644E.setVisibility(8);
            }
        } else if (itemViewType == R.layout.item_contact_footer) {
            String str = (String) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1892s8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1892s8)) {
                        objInvoke2 = null;
                    }
                    AbstractC1892s8 abstractC1892s9 = (AbstractC1892s8) objInvoke2;
                    aVar.m93086o(abstractC1892s9);
                    abstractC1892s8 = abstractC1892s9;
                } catch (InvocationTargetException unused2) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                abstractC1892s8 = (AbstractC1892s8) (interfaceC18964aM93084m2 instanceof AbstractC1892s8 ? interfaceC18964aM93084m2 : null);
            }
            if (abstractC1892s8 != null) {
                abstractC1892s8.f8751A.setText(str);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static void m67541O(ContactsActivity contactsActivity) {
        contactsActivity.getMBind().f8606C.setEnabled(true);
        contactsActivity.getMBind().f8607D.setProgress(100);
        contactsActivity.getMBind().f8608E.setText(contactsActivity.getString(R.string.device_sync_contacts));
    }

    /* JADX INFO: renamed from: P */
    public static int m67542P(String str, int i10) {
        str.getClass();
        return R.layout.item_contact_footer;
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m67543Q(C19276f c19276f) {
        c19276f.getClass();
        C19276f.m93091p(c19276f, R.drawable.divider, false, 2, null);
        C19276f.m93092r(c19276f, 15, 15, true, false, false, 24, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m67544R(final ContactsActivity contactsActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: nm.m
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ContactsActivity.m67539M((C16510i) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16510i.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16510i.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16510i.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: nm.n
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ContactsActivity.m67542P((String) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(String.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: nm.o
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return ContactsActivity.m67540N((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.delete_tv, new InterfaceC16571p() { // from class: nm.p
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return ContactsActivity.m67546T(this.f86230a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static void m67545S(ContactsActivity contactsActivity, View view) {
        if (!contactsActivity.m67555b0()) {
            contactsActivity.m67554f0();
            return;
        }
        RecyclerView recyclerView = contactsActivity.getMBind().f8604A;
        recyclerView.getClass();
        List<Object> listM8222g = C1571b.m8222g(recyclerView);
        List<C16510i> list = null;
        C12446a c12446a = null;
        if (listM8222g != null && listM8222g.isEmpty()) {
            C19531e.m93722s(C17709h.m86336c("/app/AddContactsActivity"), null, null, 3, null);
            return;
        }
        C12446a c12446a2 = contactsActivity.f70167h;
        if (c12446a2 == null) {
            C15526s.m79949m("viewModel");
            c12446a2 = null;
        }
        List<C16510i> list2 = contactsActivity.f70169j;
        if (list2 == null) {
            C15526s.m79949m("data");
            list2 = null;
        }
        C12446a.a aVarM67579d0 = c12446a2.m67579d0(list2.size());
        if (aVarM67579d0 instanceof C12446a.a.C21600a) {
            C12446a.a.C21600a c21600a = (C12446a.a.C21600a) aVarM67579d0;
            PopTip.show(contactsActivity.getString(R.string.contacts_exceed_limit, Integer.valueOf(c21600a.m67580a()), Integer.valueOf(c21600a.m67581b())));
            return;
        }
        if (aVarM67579d0 instanceof C12446a.a.b) {
            PopTip.show(R.string.contacts_max_num_loading);
            C12446a c12446a3 = contactsActivity.f70167h;
            if (c12446a3 == null) {
                C15526s.m79949m("viewModel");
            } else {
                c12446a = c12446a3;
            }
            c12446a.m67578c0();
            return;
        }
        C12446a c12446a4 = contactsActivity.f70167h;
        if (c12446a4 == null) {
            C15526s.m79949m("viewModel");
            c12446a4 = null;
        }
        List<C16510i> list3 = contactsActivity.f70169j;
        if (list3 == null) {
            C15526s.m79949m("data");
            list3 = null;
        }
        c12446a4.m67577b0(list3);
        List<C16510i> list4 = contactsActivity.f70169j;
        if (list4 == null) {
            C15526s.m79949m("data");
            list4 = null;
        }
        if (list4.size() > 3) {
            contactsActivity.getMBind().f8607D.setProgress(0);
            TextView textView = contactsActivity.getMBind().f8608E;
            int i10 = R.string.contacts_syncing;
            List<C16510i> list5 = contactsActivity.f70169j;
            if (list5 == null) {
                C15526s.m79949m("data");
            } else {
                list = list5;
            }
            textView.setText(contactsActivity.getString(i10, 0, Integer.valueOf(list.size())));
        } else {
            contactsActivity.getMBind().f8607D.setProgress(100);
        }
        contactsActivity.getMBind().f8606C.setEnabled(false);
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m67546T(ContactsActivity contactsActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C16510i c16510i = (C16510i) aVar.m93082k();
        C12446a c12446a = contactsActivity.f70167h;
        if (c12446a == null) {
            C15526s.m79949m("viewModel");
            c12446a = null;
        }
        c12446a.m67572W(c16510i);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f0 */
    private final void m67554f0() {
        XXPermissions.with(this).permission(Permission.READ_CONTACTS).request(new C12444e());
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m67555b0() {
        return XXPermissions.isGrantedPermissions(this, Permission.READ_CONTACTS);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m67556c0() {
        RecyclerView recyclerView = getMBind().f8604A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8219d(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16567l() { // from class: nm.k
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return ContactsActivity.m67543Q((C19276f) obj);
            }
        }), new InterfaceC16571p() { // from class: nm.l
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return ContactsActivity.m67544R(this.f86229a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12441b(null), 3, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m67557d0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12442c(null), 3, null);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m67558e0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12443d(null), 3, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m67559g0() {
        String string = getString(R.string.device_sync_contacts);
        string.getClass();
        Toolbar toolbar = getMBind().f8609F.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8609F.f8958A.setImageResource(R.mipmap.add_icon);
        getMBind().f8609F.f8958A.setOnClickListener(new View.OnClickListener() { // from class: nm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactsActivity.m67538K(this.f86227a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_contacts;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m67560h0() {
        getOnBackPressedDispatcher().m69800h(this, new C12445f());
    }

    /* JADX INFO: renamed from: i0 */
    public final void m67561i0(String str) {
        RecyclerView recyclerView = getMBind().f8604A;
        recyclerView.getClass();
        C19275e c19275eM8221f = C1571b.m8221f(recyclerView);
        if (c19275eM8221f.m93072x().isEmpty()) {
            C19275e.m93034m(c19275eM8221f, str, 0, false, 6, null);
        } else {
            C19275e.m93037s(c19275eM8221f, false, 1, null);
            C19275e.m93034m(c19275eM8221f, str, 0, false, 6, null);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        C12446a c12446a = (C12446a) new C1068z0(this, new C16544q(new C16545r(this, C17726d0.f90531a.m86442b().mo66939m()))).m5379a(C12446a.class);
        this.f70167h = c12446a;
        if (c12446a == null) {
            C15526s.m79949m("viewModel");
            c12446a = null;
        }
        c12446a.m67578c0();
        m67559g0();
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        m67556c0();
        m67557d0();
        m67558e0();
        m67560h0();
        getMBind().f8605B.setEmptyLayout(R.layout.contacts_empty_layout);
        getMBind().f8606C.setOnClickListener(new View.OnClickListener() { // from class: nm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactsActivity.m67545S(this.f86226a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12440a(null), 3, null);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m67562j0(C12446a.b bVar) {
        try {
            if (this.f69615b == 0) {
                C15836a.f84054a.m80962q(getTAG()).mo80959n("View未初始化，无法更新进度", new Object[0]);
                return;
            }
            if (bVar.m67584c() > 3) {
                getMBind().f8607D.setProgress(bVar.m67583b());
                getMBind().f8608E.setText(getString(R.string.contacts_syncing, Integer.valueOf(bVar.m67582a()), Integer.valueOf(bVar.m67584c())));
            } else {
                getMBind().f8607D.setProgress(100);
                getMBind().f8608E.setText(bVar.m67585d() ? getString(R.string.contacts_sync_complete) : getString(R.string.device_sync_contacts));
            }
            if (bVar.m67585d()) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: nm.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        ContactsActivity.m67541O(this.f86228a);
                    }
                }, 1000L);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "更新同步进度失败", new Object[0]);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332 || !this.f70170k) {
            return super.onOptionsItemSelected(menuItem);
        }
        PopTip.show(R.string.contacts_syncing_cannot_exit);
        return true;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getMBind().f8606C.setEnabled(true);
    }
}
