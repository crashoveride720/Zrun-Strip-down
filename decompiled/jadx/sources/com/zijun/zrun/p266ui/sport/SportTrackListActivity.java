package com.zijun.zrun.p266ui.sport;

import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1790kb;
import bm.AbstractC1835o3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.sport.SportTrackListActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import jo.C15099c;
import kn.C15477v;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import ml.InterfaceC16197v2;
import nl.C16516o;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13802d;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p763yl.C20695a;
import p763yl.C20696b;
import p763yl.C20697c;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;

/* JADX INFO: loaded from: classes5.dex */
public final class SportTrackListActivity extends AbstractActivityC12349a<AbstractC1835o3> {

    /* JADX INFO: renamed from: j */
    public static final C12837a f72366j = new C12837a(null);

    /* JADX INFO: renamed from: h */
    public final SimpleDateFormat f72367h = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: i */
    public final AbstractC13451b<String[]> f72368i = registerForActivityResult(new C13802d(), new InterfaceC13450a() { // from class: kn.p0
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            SportTrackListActivity.m69315M(this.f83277a, (Uri) obj);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackListActivity$deleteTrack$1", m71961f = "SportTrackListActivity.kt", m71962l = {190}, m71963m = "invokeSuspend")
    public static final class C12838b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72369h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f72371j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackListActivity$deleteTrack$1$1", m71961f = "SportTrackListActivity.kt", m71962l = {190}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72372h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f72373i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72373i = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72373i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72372h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16197v2 interfaceC16197v2Mo66945s = C17726d0.f90531a.m86442b().mo66945s();
                    int i11 = this.f72373i;
                    this.f72372h = 1;
                    if (interfaceC16197v2Mo66945s.mo81692a(i11, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12838b(int i10, InterfaceC2014e<? super C12838b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72371j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportTrackListActivity.this.new C12838b(this.f72371j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12838b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72369h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f72371j, null);
                this.f72369h = 1;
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
            SportTrackListActivity.this.m69329a0();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m69314K(C16516o c16516o) {
        C19531e.m93722s(C17709h.m86336c("/app/SportActivity").m93735w("extra_sport_type", EnumC12842b.RUN.m69391g()).m93735w("extra_sport_track_id", c16516o.m83035a()), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static void m69315M(SportTrackListActivity sportTrackListActivity, Uri uri) {
        if (uri != null) {
            sportTrackListActivity.m69328Z(uri);
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m69316N(SportTrackListActivity sportTrackListActivity, C16516o c16516o, MessageDialog messageDialog, View view) {
        sportTrackListActivity.m69327Y(c16516o.m83035a());
        return false;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m69317O(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static int m69318P(C16516o c16516o, int i10) {
        c16516o.getClass();
        return R.layout.item_sport_track;
    }

    /* JADX INFO: renamed from: Q */
    public static void m69319Q(SportTrackListActivity sportTrackListActivity, View view) {
        sportTrackListActivity.f72368i.m71989a(new String[]{"*/*"});
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m69320R(SportTrackListActivity sportTrackListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        sportTrackListActivity.m69326X((C16516o) aVar.m93082k());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m69321S(SportTrackListActivity sportTrackListActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C16516o c16516o = (C16516o) aVar.m93082k();
        AbstractC1790kb abstractC1790kb = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1790kb.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1790kb)) {
                    objInvoke = null;
                }
                AbstractC1790kb abstractC1790kb2 = (AbstractC1790kb) objInvoke;
                aVar.m93086o(abstractC1790kb2);
                abstractC1790kb = abstractC1790kb2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1790kb = (AbstractC1790kb) (interfaceC18964aM93084m instanceof AbstractC1790kb ? interfaceC18964aM93084m : null);
        }
        if (abstractC1790kb != null) {
            abstractC1790kb.f8300E.setText(c16516o.m83037c());
            TextView textView = abstractC1790kb.f8299D;
            int i10 = R.string.sport_track_meta_format;
            String upperCase = c16516o.m83040f().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            textView.setText(sportTrackListActivity.getString(i10, upperCase, Integer.valueOf(c16516o.m83038d())));
            abstractC1790kb.f8301F.setText(sportTrackListActivity.f72367h.format(new Date(c16516o.m83036b())));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m69322T(final SportTrackListActivity sportTrackListActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: kn.s0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(SportTrackListActivity.m69318P((C16516o) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16516o.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16516o.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16516o.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: kn.t0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return SportTrackListActivity.m69321S(this.f83286a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.delete_tv, new InterfaceC16571p() { // from class: kn.u0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportTrackListActivity.m69320R(this.f83287a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.card_track, new InterfaceC16571p() { // from class: kn.v0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportTrackListActivity.m69323U(this.f83289a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static C20221e0 m69323U(SportTrackListActivity sportTrackListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        final C16516o c16516o = (C16516o) aVar.m93082k();
        C15477v.m79846f(C15477v.f83288a, sportTrackListActivity, false, new InterfaceC16556a() { // from class: kn.w0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return SportTrackListActivity.m69314K(c16516o);
            }
        }, 2, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    public final void m69326X(final C16516o c16516o) {
        MessageDialog.build().setTitle(getString(R.string.common_delete)).setMessage(getString(R.string.sport_track_delete_confirm, c16516o.m83037c())).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: kn.x0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return SportTrackListActivity.m69316N(this.f83295a, c16516o, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: kn.y0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return SportTrackListActivity.m69317O((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: Y */
    public final void m69327Y(int i10) {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12838b(i10, null), 3, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m69328Z(Uri uri) {
        WaitDialog.show(R.string.sport_track_importing);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12839c(uri, null), 3, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m69329a0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12840d(null), 3, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final String m69330b0(Uri uri) {
        try {
            Cursor cursorQuery = getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_display_name");
                String string = (columnIndex < 0 || !cursor2.moveToFirst()) ? null : cursor2.getString(columnIndex);
                C15099c.m78093a(cursor, null);
                return string;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(cursor, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80960o(e10, "查询文件名失败", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m69331c0() {
        RecyclerView recyclerView = getMBind().f8502A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: kn.r0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return SportTrackListActivity.m69322T(this.f83283a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sport_track_list;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99216b()) {
            finish();
            return;
        }
        String string = getString(R.string.sport_track_follow_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8503B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        TextView textView = getMBind().f8503B.f8959B;
        textView.setText(getString(R.string.sport_track_import));
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: kn.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportTrackListActivity.m69319Q(this.f83280a, view);
            }
        });
        m69331c0();
        m69329a0();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$a */
    public static final class C12837a {
        public /* synthetic */ C12837a(C15509j c15509j) {
            this();
        }

        public C12837a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackListActivity$importFile$1", m71961f = "SportTrackListActivity.kt", m71962l = {133}, m71963m = "invokeSuspend")
    public static final class C12839c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72374h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f72376j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12839c(Uri uri, InterfaceC2014e<? super C12839c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72376j = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportTrackListActivity.this.new C12839c(this.f72376j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12839c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72374h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(SportTrackListActivity.this, this.f72376j, null);
                this.f72374h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
            Object objM95619j = ((C20233o) obj).m95619j();
            WaitDialog.dismiss();
            if (C20233o.m95617h(objM95619j)) {
                PopTip.show(R.string.sport_track_import_success).iconSuccess();
                SportTrackListActivity.this.m69329a0();
            } else {
                PopTip.show(R.string.sport_track_import_fail).iconError();
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackListActivity$importFile$1$result$1", m71961f = "SportTrackListActivity.kt", m71962l = {138}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20233o<? extends C20221e0>>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f72377h;

            /* JADX INFO: renamed from: i */
            public Object f72378i;

            /* JADX INFO: renamed from: j */
            public int f72379j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ SportTrackListActivity f72380k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Uri f72381l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SportTrackListActivity sportTrackListActivity, Uri uri, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72380k = sportTrackListActivity;
                this.f72381l = uri;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72380k, this.f72381l, interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20233o<C20221e0>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM95611b;
                Object objMo81694c;
                C20695a c20695a;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72379j;
                try {
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        String strM69330b0 = this.f72380k.m69330b0(this.f72381l);
                        if (strM69330b0 == null) {
                            strM69330b0 = this.f72380k.getString(R.string.sport_track_default_name);
                            strM69330b0.getClass();
                        }
                        C20695a c20695aM97304b = C20696b.f101609a.m97304b(this.f72380k, this.f72381l, strM69330b0);
                        InterfaceC16197v2 interfaceC16197v2Mo66945s = C17726d0.f90531a.m86442b().mo66945s();
                        C16516o c16516o = new C16516o(0, c20695aM97304b.m97300a(), c20695aM97304b.m97302c(), c20695aM97304b.m97301b().size(), C20697c.f101610a.m97312b(c20695aM97304b.m97301b()), 0L, 33, null);
                        this.f72377h = C13441l.m71974a(strM69330b0);
                        this.f72378i = c20695aM97304b;
                        this.f72379j = 1;
                        objMo81694c = interfaceC16197v2Mo66945s.mo81694c(c16516o, this);
                        if (objMo81694c == objM10689f) {
                            return objM10689f;
                        }
                        c20695a = c20695aM97304b;
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c20695a = (C20695a) this.f72378i;
                        C20234p.m95621b(obj);
                        objMo81694c = obj;
                    }
                    long jLongValue = ((Number) objMo81694c).longValue();
                    C15836a.f84054a.m80962q(this.f72380k.getTAG()).mo80953a("导入成功：" + c20695a.m97300a() + "（" + c20695a.m97302c() + "，" + c20695a.m97301b().size() + " 点）→ id=" + jLongValue, new Object[0]);
                    C20233o.a aVar = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20221e0.f100007a);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f72380k.getTAG()).mo80955c(e10, "导入轨迹失败", new Object[0]);
                    C20233o.a aVar2 = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20234p.m95620a(e10));
                }
                return C20233o.m95610a(objM95611b);
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20233o<? extends C20221e0>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20233o<C20221e0>>) interfaceC2014e);
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackListActivity$loadTracks$1", m71961f = "SportTrackListActivity.kt", m71962l = {179}, m71963m = "invokeSuspend")
    public static final class C12840d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72382h;

        public C12840d(InterfaceC2014e<? super C12840d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportTrackListActivity.this.new C12840d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12840d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72382h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(null);
                this.f72382h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
            SportTrackListActivity.this.getMBind().f8504C.setVisibility(list.isEmpty() ? 0 : 8);
            RecyclerView recyclerView = SportTrackListActivity.this.getMBind().f8502A;
            recyclerView.getClass();
            C1571b.m8230o(recyclerView, list);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportTrackListActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportTrackListActivity$loadTracks$1$tracks$1", m71961f = "SportTrackListActivity.kt", m71962l = {180}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super List<? extends C16516o>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72384h;

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<C16516o>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72384h;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return obj;
                    }
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC16197v2 interfaceC16197v2Mo66945s = C17726d0.f90531a.m86442b().mo66945s();
                this.f72384h = 1;
                Object objMo81693b = interfaceC16197v2Mo66945s.mo81693b(this);
                return objMo81693b == objM10689f ? objM10689f : objMo81693b;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<? extends C16516o>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super List<C16516o>>) interfaceC2014e);
            }
        }
    }
}
