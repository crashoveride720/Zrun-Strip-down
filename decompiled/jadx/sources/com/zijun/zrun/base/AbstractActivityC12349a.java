package com.zijun.zrun.base;

import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0506a;
import androidx.appcompat.app.AbstractC0512g;
import androidx.appcompat.app.ActivityC0509d;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0808n1;
import androidx.core.view.InterfaceC0795k0;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import bo.InterfaceC2014e;
import co.C2524c;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p700wa.C19685a;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.zrun.base.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractActivityC12349a<T extends AbstractC0901o> extends ActivityC0509d {

    /* JADX INFO: renamed from: g */
    public static final a f69613g = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f69614a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    public T f69615b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20820b2 f69616c;

    /* JADX INFO: renamed from: d */
    public boolean f69617d;

    /* JADX INFO: renamed from: e */
    public MessageDialog f69618e;

    /* JADX INFO: renamed from: f */
    public boolean f69619f;

    /* JADX INFO: renamed from: com.zijun.zrun.base.a$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.base.BaseActivity$observeBtBondState$1", m71961f = "BaseActivity.kt", m71962l = {129}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69620h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractActivityC12349a<T> f69621i;

        /* JADX INFO: renamed from: com.zijun.zrun.base.a$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.base.BaseActivity$observeBtBondState$1$1", m71961f = "BaseActivity.kt", m71962l = {130}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69622h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractActivityC12349a<T> f69623i;

            /* JADX INFO: renamed from: com.zijun.zrun.base.a$b$a$a, reason: collision with other inner class name */
            public static final class C21575a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AbstractActivityC12349a<T> f69624a;

                public C21575a(AbstractActivityC12349a<T> abstractActivityC12349a) {
                    this.f69624a = abstractActivityC12349a;
                }

                /* JADX INFO: renamed from: a */
                public final Object m66922a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (i10 != 11) {
                        AbstractActivityC12349a<T> abstractActivityC12349a = this.f69624a;
                        if (i10 != 12) {
                            InterfaceC20820b2 interfaceC20820b2 = abstractActivityC12349a.f69616c;
                            if (interfaceC20820b2 != null) {
                                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                            }
                        } else {
                            InterfaceC20820b2 interfaceC20820b3 = abstractActivityC12349a.f69616c;
                            if (interfaceC20820b3 != null) {
                                InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
                            }
                            this.f69624a.f69617d = false;
                            MessageDialog messageDialog = this.f69624a.f69618e;
                            if (messageDialog != null) {
                                messageDialog.dismiss();
                            }
                        }
                    } else {
                        this.f69624a.m66917F();
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m66922a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractActivityC12349a<T> abstractActivityC12349a, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69623i = abstractActivityC12349a;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69623i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69622h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M86783F1 = C17762r.f90892k1.m86958a().m86783F1();
                    C21575a c21575a = new C21575a(this.f69623i);
                    this.f69622h = 1;
                    if (interfaceC2041k0M86783F1.mo1397a(c21575a, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractActivityC12349a<T> abstractActivityC12349a, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f69621i = abstractActivityC12349a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f69621i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69620h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractActivityC12349a<T> abstractActivityC12349a = this.f69621i;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(abstractActivityC12349a, null);
                this.f69620h = 1;
                if (C1030g0.m5278b(abstractActivityC12349a, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: x */
    public static C0758b2 m66912x(int i10, View view, C0758b2 c0758b2) {
        view.getClass();
        c0758b2.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10 + c0758b2.m3866f(C0758b2.l.m3926e()).f83547d);
        return c0758b2;
    }

    /* JADX INFO: renamed from: y */
    public static C0758b2 m66913y(int i10, int i11, View view, C0758b2 c0758b2) {
        view.getClass();
        c0758b2.getClass();
        int i12 = c0758b2.m3866f(C0758b2.l.m3927f()).f83545b;
        view.setPadding(view.getPaddingLeft(), i10 + i12, view.getPaddingRight(), view.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && i11 > 0) {
            layoutParams.height = i11 + i12;
            view.setLayoutParams(layoutParams);
        }
        return c0758b2;
    }

    /* JADX INFO: renamed from: D */
    public final void m66915D(View view) {
        view.getClass();
        final int paddingBottom = view.getPaddingBottom();
        C0762c1.m3955B0(view, new InterfaceC0795k0() { // from class: bl.b
            @Override // androidx.core.view.InterfaceC0795k0
            public final C0758b2 onApplyWindowInsets(View view2, C0758b2 c0758b2) {
                return AbstractActivityC12349a.m66912x(paddingBottom, view2, c0758b2);
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public final void m66916E(Toolbar toolbar) {
        toolbar.getClass();
        final int paddingTop = toolbar.getPaddingTop();
        ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
        final int i10 = layoutParams != null ? layoutParams.height : 0;
        C0762c1.m3955B0(toolbar, new InterfaceC0795k0() { // from class: bl.a
            @Override // androidx.core.view.InterfaceC0795k0
            public final C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
                return AbstractActivityC12349a.m66913y(paddingTop, i10, view, c0758b2);
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public final void m66917F() {
    }

    /* JADX INFO: renamed from: G */
    public final void m66918G(View view) {
        view.getClass();
        C0762c1.m3955B0(view, null);
    }

    /* JADX INFO: renamed from: H */
    public boolean mo66919H() {
        return true;
    }

    /* JADX INFO: renamed from: I */
    public final void m66920I() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new b(this, null), 3, null);
    }

    /* JADX INFO: renamed from: J */
    public final void m66921J(String str, Toolbar toolbar) {
        str.getClass();
        toolbar.getClass();
        ((TextView) toolbar.findViewById(R.id.toolbar_title)).setText(str);
        C19685a.m94165d(this, toolbar, Boolean.TRUE);
        setSupportActionBar(toolbar);
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo1937t(false);
            supportActionBar.mo1935r(true);
        }
        m66916E(toolbar);
    }

    public abstract int getLayoutID();

    public final T getMBind() {
        T t10 = this.f69615b;
        if (t10 != null) {
            return t10;
        }
        C15526s.m79949m("mBind");
        return null;
    }

    public final String getTAG() {
        return this.f69614a;
    }

    public abstract void init();

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InvocationTargetException {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        AbstractC0512g.m1963N(1);
        C17709h.m86343k(this);
        C15836a.f84054a.m80962q(this.f69614a).mo80953a("onCreate: " + this, new Object[0]);
        AbstractC0901o abstractC0901oM4510j = C0892g.m4510j(this, getLayoutID());
        abstractC0901oM4510j.getClass();
        setMBind(abstractC0901oM4510j);
        C19685a.m94166e(this, 0, null, 3, null);
        C0808n1.m4222a(getWindow(), getWindow().getDecorView()).m3932b(true);
        if (mo66919H()) {
            View viewM4557s = getMBind().m4557s();
            viewM4557s.getClass();
            m66915D(viewM4557s);
        }
        init();
        m66920I();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C15836a.f84054a.m80962q(this.f69614a).mo80953a("onDestroy: ", new Object[0]);
        InterfaceC20820b2 interfaceC20820b2 = this.f69616c;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        MessageDialog messageDialog = this.f69618e;
        if (messageDialog != null) {
            messageDialog.dismiss();
        }
        if (this.f69615b != null) {
            getMBind().m4550K();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m63284t0();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69619f = true;
        InterfaceC20820b2 interfaceC20820b2 = this.f69616c;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        MessageDialog messageDialog = this.f69618e;
        if (messageDialog != null) {
            if (messageDialog != null) {
                messageDialog.dismiss();
            }
            this.f69618e = null;
            this.f69617d = false;
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onRestoreInstanceState(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C15836a.f84054a.m80962q(this.f69614a).mo80953a("onResume: ", new Object[0]);
        this.f69619f = false;
        if (C17762r.f90892k1.m86958a().m86783F1().getValue().intValue() != 11 || this.f69617d) {
            return;
        }
        m66917F();
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        C15836a.f84054a.m80962q(this.f69614a).mo80953a("onSaveInstanceState: ", new Object[0]);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void setMBind(T t10) {
        t10.getClass();
        this.f69615b = t10;
    }

    public final void transparentSystemBar2(Window window) {
        window.getClass();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            window.getDecorView().setSystemUiVisibility(1536);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.base.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
