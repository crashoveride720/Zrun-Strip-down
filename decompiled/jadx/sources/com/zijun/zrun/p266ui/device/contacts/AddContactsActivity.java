package com.zijun.zrun.p266ui.device.contacts;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1722g;
import bm.AbstractC1866q8;
import bm.AbstractC1918u8;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.drake.statelayout.StateLayout;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.contacts.AddContactsActivity;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jo.C15099c;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16124m1;
import nl.C16510i;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p499nm.C16544q;
import p499nm.C16545r;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.AbstractC20800p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21278c0;
import p789zl.C21307o;
import to.C18907c;

/* JADX INFO: loaded from: classes5.dex */
public final class AddContactsActivity extends AbstractActivityC12349a<AbstractC1722g> {

    /* JADX INFO: renamed from: h */
    public final List<Object> f70149h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final HashMap<String, List<C16510i>> f70150i = new HashMap<>();

    /* JADX INFO: renamed from: j */
    public final ArrayList<C16510i> f70151j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public List<C16510i> f70152k;

    /* JADX INFO: renamed from: l */
    public C12446a f70153l;

    /* JADX INFO: renamed from: m */
    public int f70154m;

    /* JADX INFO: renamed from: n */
    public int f70155n;

    /* JADX INFO: renamed from: o */
    public int f70156o;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.AddContactsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.AddContactsActivity$init$2$1", m71961f = "AddContactsActivity.kt", m71962l = {71}, m71963m = "invokeSuspend")
    public static final class C12436a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70157h;

        public C12436a(InterfaceC2014e<? super C12436a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AddContactsActivity.this.new C12436a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12436a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70157h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (AddContactsActivity.this.f70151j.size() > AddContactsActivity.this.f70155n) {
                    Toast.makeText(AddContactsActivity.this, "已达到最大添加数量", 0).show();
                    return C20221e0.f100007a;
                }
                InterfaceC16124m1 interfaceC16124m1Mo66939m = C17726d0.f90531a.m86442b().mo66939m();
                ArrayList arrayList = AddContactsActivity.this.f70151j;
                this.f70157h = 1;
                if (interfaceC16124m1Mo66939m.mo81935a(arrayList, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            AddContactsActivity.this.finish();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.AddContactsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.AddContactsActivity$init$4", m71961f = "AddContactsActivity.kt", m71962l = {91}, m71963m = "invokeSuspend")
    public static final class C12437b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70159h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.AddContactsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AddContactsActivity f70161a;

            public a(AddContactsActivity addContactsActivity) {
                this.f70161a = addContactsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67537a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                try {
                    this.f70161a.f70154m = i10;
                    this.f70161a.m67536g0();
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f70161a.getTAG()).mo80955c(e10, "更新联系人数量提示失败", new Object[0]);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67537a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12437b(InterfaceC2014e<? super C12437b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AddContactsActivity.this.new C12437b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12437b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70159h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12446a c12446a = AddContactsActivity.this.f70153l;
                if (c12446a == null) {
                    C15526s.m79949m("viewModel");
                    c12446a = null;
                }
                InterfaceC2041k0<Integer> interfaceC2041k0M67574Y = c12446a.m67574Y();
                a aVar = new a(AddContactsActivity.this);
                this.f70159h = 1;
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.AddContactsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.AddContactsActivity$init$6", m71961f = "AddContactsActivity.kt", m71962l = {BDLocation.TypeServerError}, m71963m = "invokeSuspend")
    public static final class C12438c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70162h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.AddContactsActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.contacts.AddContactsActivity$init$6$1", m71961f = "AddContactsActivity.kt", m71962l = {168}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70164h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AddContactsActivity f70165i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AddContactsActivity addContactsActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70165i = addContactsActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70165i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                String upperCase;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70164h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16124m1 interfaceC16124m1Mo66939m = C17726d0.f90531a.m86442b().mo66939m();
                    this.f70164h = 1;
                    obj = interfaceC16124m1Mo66939m.mo81938d(this);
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
                this.f70165i.f70156o = list.size();
                AddContactsActivity addContactsActivity = this.f70165i;
                addContactsActivity.f70152k = addContactsActivity.m67534e0();
                List<C16510i> list2 = list;
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
                for (C16510i c16510i : list2) {
                    arrayList.add(C20238t.m95628a(c16510i.m82993b(), c16510i.m82994c()));
                }
                HashSet hashSetM97513B0 = C20771a0.m97513B0(arrayList);
                List list3 = this.f70165i.f70152k;
                if (list3 != null && !list3.isEmpty()) {
                    List list4 = this.f70165i.f70152k;
                    if (list4 != null) {
                        ArrayList<C16510i> arrayList2 = new ArrayList();
                        for (Object obj2 : list4) {
                            C16510i c16510i2 = (C16510i) obj2;
                            if (!hashSetM97513B0.contains(C20238t.m95628a(c16510i2.m82993b(), c16510i2.m82994c()))) {
                                arrayList2.add(obj2);
                            }
                        }
                        AddContactsActivity addContactsActivity2 = this.f70165i;
                        for (C16510i c16510i3 : arrayList2) {
                            if (C21307o.m99310a(c16510i3.m82993b())) {
                                upperCase = "#";
                            } else {
                                upperCase = C21278c0.f103090a.m99182b(c16510i3.m82993b()).toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                            }
                            HashMap map = addContactsActivity2.f70150i;
                            Object arrayList3 = map.get(upperCase);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                map.put(upperCase, arrayList3);
                            }
                            ((List) arrayList3).add(c16510i3);
                        }
                    }
                    C18907c c18907c = new C18907c('A', Matrix.MATRIX_TYPE_ZERO);
                    ArrayList<String> arrayList4 = new ArrayList(C20804s.m97735v(c18907c, 10));
                    Iterator<Character> it = c18907c.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(String.valueOf(((AbstractC20800p) it).mo91878a()));
                    }
                    AddContactsActivity addContactsActivity3 = this.f70165i;
                    ArrayList arrayList5 = new ArrayList(C20804s.m97735v(arrayList4, 10));
                    for (String str : arrayList4) {
                        List listM97725l = (List) addContactsActivity3.f70150i.get(str);
                        if (listM97725l == null) {
                            listM97725l = C20803r.m97725l();
                        }
                        List list5 = listM97725l;
                        if (!list5.isEmpty()) {
                            addContactsActivity3.f70149h.add(str);
                            addContactsActivity3.f70149h.addAll(list5);
                        }
                        arrayList5.add(C20221e0.f100007a);
                    }
                    List list6 = (List) this.f70165i.f70150i.get("#");
                    if (list6 != null) {
                        if (list6.isEmpty()) {
                            list6 = null;
                        }
                        if (list6 != null) {
                            AddContactsActivity addContactsActivity4 = this.f70165i;
                            addContactsActivity4.f70149h.add("#");
                            C13431b.m71954a(addContactsActivity4.f70149h.addAll(list6));
                        }
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public C12438c(InterfaceC2014e<? super C12438c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AddContactsActivity.this.new C12438c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12438c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70162h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    StateLayout.m43899s(AddContactsActivity.this.getMBind().f7893C, null, false, false, 7, null);
                    if (!XXPermissions.isGrantedPermissions(AddContactsActivity.this, Permission.READ_CONTACTS)) {
                        StateLayout.m43897o(AddContactsActivity.this.getMBind().f7893C, null, 1, null);
                        Toast.makeText(AddContactsActivity.this, "未授权读取联系人", 0).show();
                        AddContactsActivity.this.finish();
                        return C20221e0.f100007a;
                    }
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    a aVar = new a(AddContactsActivity.this, null);
                    this.f70162h = 1;
                    if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                StateLayout.m43897o(AddContactsActivity.this.getMBind().f7893C, null, 1, null);
                RecyclerView recyclerView = AddContactsActivity.this.getMBind().f7892B;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, AddContactsActivity.this.f70149h);
                AddContactsActivity.this.m67536g0();
                C15836a.b bVarM80962q = C15836a.f84054a.m80962q(AddContactsActivity.this.getTAG());
                List list = AddContactsActivity.this.f70152k;
                bVarM80962q.mo80953a("读取联系人数量: " + (list != null ? C13431b.m71958e(list.size()) : null), new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(AddContactsActivity.this.getTAG()).mo80955c(e10, "读取联系人失败", new Object[0]);
                StateLayout.m43897o(AddContactsActivity.this.getMBind().f7893C, null, 1, null);
                Toast.makeText(AddContactsActivity.this, "读取联系人失败", 0).show();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.contacts.AddContactsActivity$d */
    public static final class C12439d implements TextWatcher {
        public C12439d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable != null) {
                C15836a.f84054a.m80962q(AddContactsActivity.this.getTAG()).mo80953a("afterTextChanged: " + ((Object) editable), new Object[0]);
                int length = editable.length();
                AddContactsActivity addContactsActivity = AddContactsActivity.this;
                if (length <= 0) {
                    RecyclerView recyclerView = addContactsActivity.getMBind().f7892B;
                    recyclerView.getClass();
                    C1571b.m8230o(recyclerView, AddContactsActivity.this.f70149h);
                    return;
                }
                List unused = addContactsActivity.f70149h;
                AddContactsActivity addContactsActivity2 = AddContactsActivity.this;
                List list = addContactsActivity2.f70149h;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof C16510i) {
                        C16510i c16510i = (C16510i) obj;
                        if (C19614g0.m93891Y(c16510i.m82993b(), editable, true) || C19614g0.m93895a0(c16510i.m82994c(), editable, false, 2, null)) {
                            arrayList.add(obj);
                        }
                    }
                }
                RecyclerView recyclerView2 = addContactsActivity2.getMBind().f7892B;
                recyclerView2.getClass();
                C1571b.m8230o(recyclerView2, arrayList);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67515K(AddContactsActivity addContactsActivity, View view) {
        C20852i.m97865d(C1049q.m5330a(addContactsActivity), null, null, addContactsActivity.new C12436a(null), 3, null);
    }

    /* JADX INFO: renamed from: M */
    public static void m67516M(AddContactsActivity addContactsActivity, View view) {
        if (addContactsActivity.f70155n <= 0) {
            Toast.makeText(addContactsActivity, "已达到最大添加数量", 0).show();
        } else {
            addContactsActivity.m67535f0();
        }
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67517N(final AddContactsActivity addContactsActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: nm.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AddContactsActivity.m67520Q((String) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(String.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(String.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: nm.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AddContactsActivity.m67521R((C16510i) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16510i.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16510i.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16510i.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: nm.f
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AddContactsActivity.m67519P(this.f86224a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.cl_layout, new InterfaceC16571p() { // from class: nm.g
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AddContactsActivity.m67518O(this.f86225a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67518O(AddContactsActivity addContactsActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C16510i c16510i = (C16510i) aVar.m93082k();
        boolean zContains = addContactsActivity.f70151j.contains(c16510i);
        ArrayList<C16510i> arrayList = addContactsActivity.f70151j;
        if (zContains) {
            arrayList.remove(c16510i);
            aVar.m93080f(R.id.selected_iv).setVisibility(8);
        } else if (arrayList.size() >= addContactsActivity.f70155n) {
            Toast.makeText(addContactsActivity, "已达到最大添加数量", 0).show();
        } else {
            addContactsActivity.f70151j.add(c16510i);
            aVar.m93080f(R.id.selected_iv).setVisibility(0);
        }
        List<Object> listM67533d0 = addContactsActivity.m67533d0();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM67533d0) {
            if (obj instanceof C16510i) {
                arrayList2.add(obj);
            }
        }
        addContactsActivity.getMBind().f7894D.f8960C.setSelected(addContactsActivity.f70151j.size() == Math.min(addContactsActivity.f70155n, arrayList2.size()));
        C15836a.f84054a.m80962q(addContactsActivity.getTAG()).mo80953a("onClick: " + c16510i, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67519P(AddContactsActivity addContactsActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1866q8 abstractC1866q8 = null;
        AbstractC1918u8 abstractC1918u8 = null;
        if (itemViewType == R.layout.item_contact_letter) {
            String str = (String) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1918u8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1918u8)) {
                        objInvoke = null;
                    }
                    AbstractC1918u8 abstractC1918u9 = (AbstractC1918u8) objInvoke;
                    aVar.m93086o(abstractC1918u9);
                    abstractC1918u8 = abstractC1918u9;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1918u8 = (AbstractC1918u8) (interfaceC18964aM93084m instanceof AbstractC1918u8 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1918u8 != null) {
                abstractC1918u8.f8867A.setText(str);
            }
        } else if (itemViewType == R.layout.item_contact) {
            C16510i c16510i = (C16510i) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1866q8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1866q8)) {
                        objInvoke2 = null;
                    }
                    AbstractC1866q8 abstractC1866q9 = (AbstractC1866q8) objInvoke2;
                    aVar.m93086o(abstractC1866q9);
                    abstractC1866q8 = abstractC1866q9;
                } catch (InvocationTargetException unused2) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                abstractC1866q8 = (AbstractC1866q8) (interfaceC18964aM93084m2 instanceof AbstractC1866q8 ? interfaceC18964aM93084m2 : null);
            }
            if (abstractC1866q8 != null) {
                abstractC1866q8.f8643D.setVisibility(8);
                abstractC1866q8.f8640A.setBackgroundColor(addContactsActivity.getColor(R.color.white));
                abstractC1866q8.f8641B.setText(c16510i.m82993b());
                abstractC1866q8.f8642C.setText(c16510i.m82994c());
                boolean zContains = addContactsActivity.f70151j.contains(c16510i);
                ImageView imageView = abstractC1866q8.f8644E;
                if (zContains) {
                    imageView.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static int m67520Q(String str, int i10) {
        str.getClass();
        return R.layout.item_contact_letter;
    }

    /* JADX INFO: renamed from: R */
    public static int m67521R(C16510i c16510i, int i10) {
        c16510i.getClass();
        return R.layout.item_contact;
    }

    /* JADX INFO: renamed from: d0 */
    public final List<Object> m67533d0() {
        RecyclerView recyclerView = getMBind().f7892B;
        recyclerView.getClass();
        List<Object> listM8222g = C1571b.m8222g(recyclerView);
        if (listM8222g == null) {
            listM8222g = C20803r.m97725l();
        }
        return C20771a0.m97529U(listM8222g);
    }

    @SuppressLint({JNISearchConst.JNI_RANGE})
    /* JADX INFO: renamed from: e0 */
    public final List<C16510i> m67534e0() throws IllegalAccessException, IOException, InvocationTargetException {
        Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
        String[] strArr = {"contact_id", C11807bt.f67111s, "data1"};
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = getContentResolver().query(uri, strArr, null, null, "contact_id");
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            int columnIndex = cursor2.getColumnIndex("contact_id");
            int columnIndex2 = cursor2.getColumnIndex(C11807bt.f67111s);
            int columnIndex3 = cursor2.getColumnIndex("data1");
            if (columnIndex >= 0 && columnIndex3 >= 0) {
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(columnIndex);
                    if (string != null && hashSet.add(string)) {
                        String string2 = cursor2.getString(columnIndex3);
                        String strM93976h = string2 != null ? new C19626o("\\s+").m93976h(string2, "") : null;
                        if (strM93976h != null && strM93976h.length() != 0) {
                            String string3 = columnIndex2 >= 0 ? cursor2.getString(columnIndex2) : null;
                            arrayList.add(new C16510i(0, (string3 == null || string3.length() == 0) ? strM93976h : string3, strM93976h, 1, null));
                        }
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(cursor, null);
                return arrayList;
            }
            List<C16510i> listM97725l = C20803r.m97725l();
            C15099c.m78093a(cursor, null);
            return listM97725l;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(cursor, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m67535f0() {
        List<Object> listM67533d0 = m67533d0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM67533d0) {
            if (obj instanceof C16510i) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int iMin = Math.min(this.f70155n, size);
        if (iMin <= 0) {
            Toast.makeText(this, "已达到最大添加数量", 0).show();
            return;
        }
        this.f70151j.clear();
        this.f70151j.addAll(C20771a0.m97557w0(arrayList, iMin));
        RecyclerView recyclerView = getMBind().f7892B;
        recyclerView.getClass();
        C1571b.m8221f(recyclerView).notifyDataSetChanged();
        getMBind().f7894D.f8960C.setSelected(this.f70151j.size() == Math.min(this.f70155n, size));
        if (iMin < size) {
            Toast.makeText(this, "已达到最大添加数量", 0).show();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m67536g0() {
        try {
            if (this.f69615b == 0) {
                C15836a.f84054a.m80962q(getTAG()).mo80959n("View未初始化，无法更新提示", new Object[0]);
                return;
            }
            C12446a c12446a = this.f70153l;
            if (c12446a == null) {
                C15526s.m79949m("viewModel");
                c12446a = null;
            }
            this.f70155n = c12446a.m67571V(this.f70154m, this.f70156o);
            getMBind().f7894D.f8960C.setText("全选");
            List<Object> listM67533d0 = m67533d0();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM67533d0) {
                if (obj instanceof C16510i) {
                    arrayList.add(obj);
                }
            }
            getMBind().f7894D.f8960C.setSelected(this.f70151j.size() == Math.min(this.f70155n, arrayList.size()));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "更新剩余数量提示失败", new Object[0]);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_add_contacts;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.contacts_select);
        string.getClass();
        Toolbar toolbar = getMBind().f7894D.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        getMBind().f7893C.setLoadingLayout(R.layout.contacts_loading_layout);
        getMBind().f7894D.f8959B.setVisibility(0);
        getMBind().f7894D.f8959B.setOnClickListener(new View.OnClickListener() { // from class: nm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddContactsActivity.m67515K(this.f86221a, view);
            }
        });
        getMBind().f7894D.f8960C.setVisibility(0);
        getMBind().f7894D.f8960C.setOnClickListener(new View.OnClickListener() { // from class: nm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddContactsActivity.m67516M(this.f86222a, view);
            }
        });
        this.f70153l = (C12446a) new C1068z0(this, new C16544q(new C16545r(this, C17726d0.f90531a.m86442b().mo66939m()))).m5379a(C12446a.class);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12437b(null), 3, null);
        RecyclerView recyclerView = getMBind().f7892B;
        recyclerView.getClass();
        C1571b.m8231p(recyclerView, new InterfaceC16571p() { // from class: nm.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AddContactsActivity.m67517N(this.f86223a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12438c(null), 3, null);
        getMBind().f7891A.addTextChangedListener(new C12439d());
    }
}
