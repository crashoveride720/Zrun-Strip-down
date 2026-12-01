package com.zijun.zrun.p266ui.device.record;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1834o2;
import bm.AbstractC1920ua;
import bm.AbstractC1946wa;
import bo.InterfaceC2014e;
import cm.C2300w0;
import cm.C2302x0;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.blankj.utilcode.util.ToastUtils;
import com.drake.statelayout.StateLayout;
import com.kongzue.dialogx.dialogs.BottomDialog;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.bean.AIFunctionReturn;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.core.services.AppService;
import com.zijun.zrun.p266ui.device.record.C12627c;
import com.zijun.zrun.p266ui.device.record.RecordListActivity;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p409j8.C14800v;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.AbstractC17724c1;
import p585ql.C17719b;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordListActivity extends AbstractActivityC12349a<AbstractC1834o2> {

    /* JADX INFO: renamed from: y */
    public static volatile boolean f71099y;

    /* JADX INFO: renamed from: j */
    public CustomDialog f71103j;

    /* JADX INFO: renamed from: k */
    public TextView f71104k;

    /* JADX INFO: renamed from: l */
    public C19275e f71105l;

    /* JADX INFO: renamed from: m */
    public AppService.BinderC12352b f71106m;

    /* JADX INFO: renamed from: n */
    public boolean f71107n;

    /* JADX INFO: renamed from: o */
    public boolean f71108o;

    /* JADX INFO: renamed from: q */
    public BottomDialog f71110q;

    /* JADX INFO: renamed from: r */
    public RecyclerView f71111r;

    /* JADX INFO: renamed from: s */
    public CustomDialog f71112s;

    /* JADX INFO: renamed from: t */
    public TextView f71113t;

    /* JADX INFO: renamed from: u */
    public ProgressBar f71114u;

    /* JADX INFO: renamed from: v */
    public TextView f71115v;

    /* JADX INFO: renamed from: w */
    public InterfaceC20820b2 f71116w;

    /* JADX INFO: renamed from: x */
    public static final C12590a f71098x = new C12590a(null);

    /* JADX INFO: renamed from: z */
    public static final int f71100z = 1;

    /* JADX INFO: renamed from: A */
    public static final int f71097A = 2;

    /* JADX INFO: renamed from: h */
    public int f71101h = 1;

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f71102i = new C1066y0(C15512k0.m79893b(C12627c.class), new C12608s(this), new C12607r(this), new C12609t(null, this));

    /* JADX INFO: renamed from: p */
    public final ServiceConnectionC12603n f71109p = new ServiceConnectionC12603n();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$b */
    public static final class C12591b extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f71118b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f71119c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12591b(String str, long j10, int i10) {
            super(i10);
            this.f71118b = str;
            this.f71119c = j10;
        }

        /* JADX INFO: renamed from: a */
        public static void m68279a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68280b(RecordListActivity recordListActivity, long j10, CustomDialog customDialog, View view) {
            recordListActivity.m68275x0().m68428B0(j10);
            C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("删除录音: id=" + j10, new Object[0]);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            ((TextView) view.findViewById(R.id.title_tv)).setText(C14800v.m76699b(R.string.common_tip));
            ((TextView) view.findViewById(R.id.content_tv)).setText(RecordListActivity.this.getString(R.string.record_delete_confirm, this.f71118b));
            textView.setOnClickListener(new View.OnClickListener() { // from class: vm.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12591b.m68279a(customDialog, view2);
                }
            });
            final RecordListActivity recordListActivity = RecordListActivity.this;
            final long j10 = this.f71119c;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: vm.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12591b.m68280b(recordListActivity, j10, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$observeCloseEvent$1", m71961f = "RecordListActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12592c extends AbstractC13442m implements InterfaceC16571p<C20221e0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71120h;

        public C12592c(InterfaceC2014e<? super C12592c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12592c(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f71120h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(RecordListActivity.this.getTAG()).mo80953a("收到关闭事件，关闭RecordListActivity", new Object[0]);
            RecordListActivity.this.finish();
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12592c) create(c20221e0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$observePlayIconUpdates$1", m71961f = "RecordListActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12593d extends AbstractC13442m implements InterfaceC16571p<String, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71122h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71123i;

        public C12593d(InterfaceC2014e<? super C12593d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12593d c12593d = RecordListActivity.this.new C12593d(interfaceC2014e);
            c12593d.f71123i = obj;
            return c12593d;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str = (String) this.f71123i;
            C2524c.m10689f();
            if (this.f71122h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C19275e c19275e = RecordListActivity.this.f71105l;
            if (c19275e == null) {
                return C20221e0.f100007a;
            }
            List<Object> listM93043E = c19275e.m93043E();
            int i10 = -1;
            if (listM93043E != null) {
                int i11 = 0;
                for (Object obj2 : listM93043E) {
                    C2300w0 c2300w0 = obj2 instanceof C2300w0 ? (C2300w0) obj2 : null;
                    if (C15526s.m79938b(c2300w0 != null ? c2300w0.m9618g() : null, str)) {
                        i10 = i11;
                        break;
                    }
                    i11++;
                }
            }
            if (i10 >= 0) {
                c19275e.notifyItemChanged(i10);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12593d) create(str, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$observeRecordDialogEvent$1", m71961f = "RecordListActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12594e extends AbstractC13442m implements InterfaceC16571p<AbstractC17724c1, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71125h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71126i;

        public C12594e(InterfaceC2014e<? super C12594e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12594e c12594e = RecordListActivity.this.new C12594e(interfaceC2014e);
            c12594e.f71126i = obj;
            return c12594e;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractC17724c1 abstractC17724c1 = (AbstractC17724c1) this.f71126i;
            C2524c.m10689f();
            if (this.f71125h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (abstractC17724c1 instanceof AbstractC17724c1.b) {
                C15836a.f84054a.m80962q(RecordListActivity.this.getTAG()).mo80953a("收到录音弹窗打开事件", new Object[0]);
                RecordListActivity.this.m68270V0();
            } else {
                if (!(abstractC17724c1 instanceof AbstractC17724c1.a)) {
                    C16666h.m83504a();
                    return null;
                }
                C15836a.f84054a.m80962q(RecordListActivity.this.getTAG()).mo80953a("收到录音弹窗关闭事件", new Object[0]);
                RecordListActivity.this.m68271W0();
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC17724c1 abstractC17724c1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12594e) create(abstractC17724c1, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$observeRecordDuration$1", m71961f = "RecordListActivity.kt", m71962l = {494}, m71963m = "invokeSuspend")
    public static final class C12595f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71128h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordListActivity f71130a;

            public a(RecordListActivity recordListActivity) {
                this.f71130a = recordListActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68284a(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                TextView textView = this.f71130a.f71104k;
                if (textView != null) {
                    textView.setText(this.f71130a.m68275x0().m68432F0(j10));
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68284a(((Number) obj).longValue(), interfaceC2014e);
            }
        }

        public C12595f(InterfaceC2014e<? super C12595f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12595f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12595f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71128h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Long> interfaceC2041k0M68437K0 = RecordListActivity.this.m68275x0().m68437K0();
                a aVar = new a(RecordListActivity.this);
                this.f71128h = 1;
                if (interfaceC2041k0M68437K0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$observeRecordList$1", m71961f = "RecordListActivity.kt", m71962l = {446}, m71963m = "invokeSuspend")
    public static final class C12596g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71131h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordListActivity f71133a;

            public a(RecordListActivity recordListActivity) {
                this.f71133a = recordListActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C2300w0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                boolean zIsEmpty = list.isEmpty();
                RecordListActivity recordListActivity = this.f71133a;
                if (zIsEmpty) {
                    StateLayout.m43898q(recordListActivity.getMBind().f8500D, null, 1, null);
                } else {
                    StateLayout.m43897o(recordListActivity.getMBind().f8500D, null, 1, null);
                }
                C19275e c19275e = this.f71133a.f71105l;
                if (c19275e != null) {
                    c19275e.m93064a0(list);
                }
                C15836a.f84054a.m80962q(this.f71133a.getTAG()).mo80953a("录音列表更新：共" + list.size() + "条", new Object[0]);
                return C20221e0.f100007a;
            }
        }

        public C12596g(InterfaceC2014e<? super C12596g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12596g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12596g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71131h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C2300w0>> interfaceC2041k0M68438L0 = RecordListActivity.this.m68275x0().m68438L0();
                a aVar = new a(RecordListActivity.this);
                this.f71131h = 1;
                if (interfaceC2041k0M68438L0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$observeRecordingState$1", m71961f = "RecordListActivity.kt", m71962l = {463}, m71963m = "invokeSuspend")
    public static final class C12597h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71134h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordListActivity f71136a;

            public a(RecordListActivity recordListActivity) {
                this.f71136a = recordListActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC12630f abstractC12630f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (abstractC12630f instanceof AbstractC12630f.b) {
                    C15836a.f84054a.m80962q(this.f71136a.getTAG()).mo80953a("录音状态：空闲", new Object[0]);
                    this.f71136a.m68271W0();
                } else {
                    if (!(abstractC12630f instanceof AbstractC12630f.a)) {
                        C16666h.m83504a();
                        return null;
                    }
                    AbstractC12630f.a aVar = (AbstractC12630f.a) abstractC12630f;
                    C15836a.f84054a.m80962q(this.f71136a.getTAG()).mo80954b("录音错误：" + aVar.m68593a(), new Object[0]);
                    ToastUtils.m43338r(this.f71136a.getString(R.string.record_error_tip, aVar.m68593a()), new Object[0]);
                    this.f71136a.m68271W0();
                }
                return C20221e0.f100007a;
            }
        }

        public C12597h(InterfaceC2014e<? super C12597h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12597h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12597h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71134h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AbstractC12630f> interfaceC2041k0M68439M0 = RecordListActivity.this.m68275x0().m68439M0();
                a aVar = new a(RecordListActivity.this);
                this.f71134h = 1;
                if (interfaceC2041k0M68439M0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$onOfflineDownloadClick$1", m71961f = "RecordListActivity.kt", m71962l = {269}, m71963m = "invokeSuspend")
    public static final class C12598i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71137h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordListActivity f71139a;

            public a(RecordListActivity recordListActivity) {
                this.f71139a = recordListActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12627c.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                try {
                    this.f71139a.m68276y0(bVar);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f71139a.getTAG()).mo80960o(e10, "离线下载事件处理异常: " + bVar, new Object[0]);
                    WaitDialog.dismiss();
                }
                return C20221e0.f100007a;
            }
        }

        public C12598i(InterfaceC2014e<? super C12598i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12598i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12598i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71137h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12627c.b> interfaceC2021a0M68434H0 = RecordListActivity.this.m68275x0().m68434H0();
                a aVar = new a(RecordListActivity.this);
                this.f71137h = 1;
                if (interfaceC2021a0M68434H0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$onOfflineDownloadClick$2", m71961f = "RecordListActivity.kt", m71962l = {282}, m71963m = "invokeSuspend")
    public static final class C12599j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71140h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordListActivity f71142a;

            public a(RecordListActivity recordListActivity) {
                this.f71142a = recordListActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C12627c.c> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView;
                BottomDialog bottomDialog = this.f71142a.f71110q;
                if (bottomDialog != null && bottomDialog.isShow() && (recyclerView = this.f71142a.f71111r) != null) {
                    C1571b.m8230o(recyclerView, list);
                }
                return C20221e0.f100007a;
            }
        }

        public C12599j(InterfaceC2014e<? super C12599j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12599j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12599j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71140h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C12627c.c>> interfaceC2041k0M68435I0 = RecordListActivity.this.m68275x0().m68435I0();
                a aVar = new a(RecordListActivity.this);
                this.f71140h = 1;
                if (interfaceC2041k0M68435I0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$onOfflineDownloadClick$3", m71961f = "RecordListActivity.kt", m71962l = {290}, m71963m = "invokeSuspend")
    public static final class C12600k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71143h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordListActivity f71145a;

            public a(RecordListActivity recordListActivity) {
                this.f71145a = recordListActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12627c.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                boolean zM68466c = aVar.m68466c();
                RecordListActivity recordListActivity = this.f71145a;
                if (zM68466c) {
                    recordListActivity.m68269U0(aVar);
                } else {
                    CustomDialog customDialog = recordListActivity.f71112s;
                    if (customDialog != null) {
                        customDialog.dismiss();
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public C12600k(InterfaceC2014e<? super C12600k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12600k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12600k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71143h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12627c.a> interfaceC2041k0M68433G0 = RecordListActivity.this.m68275x0().m68433G0();
                a aVar = new a(RecordListActivity.this);
                this.f71143h = 1;
                if (interfaceC2041k0M68433G0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListActivity$onOfflineDownloadClick$4", m71961f = "RecordListActivity.kt", m71962l = {303}, m71963m = "invokeSuspend")
    public static final class C12601l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71146h;

        public C12601l(InterfaceC2014e<? super C12601l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordListActivity.this.new C12601l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12601l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71146h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f71146h = 1;
                if (C20917x0.m98062a(12000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            BottomDialog bottomDialog = RecordListActivity.this.f71110q;
            if (bottomDialog == null || !bottomDialog.isShow()) {
                WaitDialog.dismiss();
                C15836a.f84054a.m80962q(RecordListActivity.this.getTAG()).mo80959n("离线录音获取看门狗超时，强制关闭等待弹窗", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$m */
    public static final class C12602m extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f71148a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecordListActivity f71149b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f71150c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12602m(String str, RecordListActivity recordListActivity, long j10, int i10) {
            super(i10);
            this.f71148a = str;
            this.f71149b = recordListActivity;
            this.f71150c = j10;
        }

        /* JADX INFO: renamed from: a */
        public static void m68290a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68291b(EditText editText, RecordListActivity recordListActivity, long j10, CustomDialog customDialog, View view) {
            String string = C19614g0.m93920m1(editText.getText().toString()).toString();
            if (string.length() > 0) {
                recordListActivity.m68275x0().m68459g1(j10, string);
                C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("更新录音标题: id=" + j10 + ", title=" + string, new Object[0]);
            }
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            final EditText editText = (EditText) view.findViewById(R.id.input_et);
            editText.setInputType(1);
            editText.setText(this.f71148a);
            textView.setOnClickListener(new View.OnClickListener() { // from class: vm.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12602m.m68290a(customDialog, view2);
                }
            });
            final RecordListActivity recordListActivity = this.f71149b;
            final long j10 = this.f71150c;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: vm.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12602m.m68291b(editText, recordListActivity, j10, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$n */
    public static final class ServiceConnectionC12603n implements ServiceConnection {
        public ServiceConnectionC12603n() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            RecordListActivity.this.f71106m = iBinder instanceof AppService.BinderC12352b ? (AppService.BinderC12352b) iBinder : null;
            if (RecordListActivity.this.f71106m != null) {
                RecordListActivity recordListActivity = RecordListActivity.this;
                recordListActivity.f71107n = true;
                C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("Service绑定成功", new Object[0]);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            RecordListActivity.this.f71106m = null;
            RecordListActivity.this.f71107n = false;
            C15836a.f84054a.m80962q(RecordListActivity.this.getTAG()).mo80953a("Service断开连接", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$o */
    public static final class C12604o extends OnBindView<CustomDialog> {
        public C12604o(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68292a(RecordListActivity recordListActivity, CustomDialog customDialog, View view) {
            recordListActivity.m68275x0().m68463z0(C2302x0.f10368a.m9631a(recordListActivity.m68274w0()));
            PopTip.show(recordListActivity.getString(R.string.clear_success_tip)).iconSuccess();
            C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("用户确认删除所有录音", new Object[0]);
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68293b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            ((TextView) view.findViewById(R.id.title_tv)).setText(C14800v.m76699b(R.string.common_tip));
            ((TextView) view.findViewById(R.id.content_tv)).setText(C14800v.m76699b(R.string.delete_all_record_tip));
            textView.setOnClickListener(new View.OnClickListener() { // from class: vm.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12604o.m68293b(customDialog, view2);
                }
            });
            final RecordListActivity recordListActivity = RecordListActivity.this;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: vm.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12604o.m68292a(recordListActivity, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$p */
    public static final class C12605p extends OnBindView<BottomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<C12627c.c> f71154b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12605p(List<C12627c.c> list, int i10) {
            super(i10);
            this.f71154b = list;
        }

        /* JADX INFO: renamed from: a */
        public static C20221e0 m68294a(final RecordListActivity recordListActivity, C19275e c19275e, RecyclerView recyclerView) {
            c19275e.getClass();
            recyclerView.getClass();
            InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: vm.a0
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(RecordListActivity.C12605p.m68296c((C12627c.c) obj, ((Integer) obj2).intValue()));
                }
            };
            if (Modifier.isInterface(C12627c.c.class.getModifiers())) {
                c19275e.m93039A().put(C15512k0.m79901j(C12627c.c.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
            } else {
                c19275e.m93047I().put(C15512k0.m79901j(C12627c.c.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
            }
            c19275e.m93052N(new InterfaceC16567l() { // from class: vm.b0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return RecordListActivity.C12605p.m68297d(recordListActivity, (C19275e.a) obj);
                }
            });
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: b */
        public static void m68295b(BottomDialog bottomDialog, View view) {
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
        }

        /* JADX INFO: renamed from: c */
        public static int m68296c(C12627c.c cVar, int i10) {
            cVar.getClass();
            return R.layout.item_offline_record;
        }

        /* JADX INFO: renamed from: d */
        public static C20221e0 m68297d(final RecordListActivity recordListActivity, final C19275e.a aVar) throws IllegalAccessException {
            aVar.getClass();
            C12627c.c cVar = (C12627c.c) aVar.m93082k();
            AbstractC1920ua abstractC1920ua = null;
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1920ua.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1920ua)) {
                        objInvoke = null;
                    }
                    AbstractC1920ua abstractC1920ua2 = (AbstractC1920ua) objInvoke;
                    aVar.m93086o(abstractC1920ua2);
                    abstractC1920ua = abstractC1920ua2;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1920ua = (AbstractC1920ua) (interfaceC18964aM93084m instanceof AbstractC1920ua ? interfaceC18964aM93084m : null);
            }
            if (abstractC1920ua != null) {
                abstractC1920ua.f8873D.setText(cVar.m68475c());
                abstractC1920ua.f8872C.setText(recordListActivity.m68264N0(cVar.m68475c()));
                abstractC1920ua.f8871B.setImageResource(cVar.m68476d() ? R.mipmap.ai_offline_voice_selected : R.mipmap.ai_offline_voice_not_selected);
                abstractC1920ua.m4557s().setOnClickListener(new View.OnClickListener() { // from class: vm.c0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecordListActivity.C12605p.m68299f(recordListActivity, aVar, view);
                    }
                });
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: e */
        public static void m68298e(BottomDialog bottomDialog, RecordListActivity recordListActivity, View view) {
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
            C12627c c12627cM68275x0 = recordListActivity.m68275x0();
            Context applicationContext = recordListActivity.getApplicationContext();
            applicationContext.getClass();
            c12627cM68275x0.m68451Y0(applicationContext, C2302x0.f10368a.m9631a(recordListActivity.m68274w0()));
        }

        /* JADX INFO: renamed from: f */
        public static void m68299f(RecordListActivity recordListActivity, C19275e.a aVar, View view) {
            recordListActivity.m68275x0().m68454b1((C12627c.c) aVar.m93082k());
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onBind(final BottomDialog bottomDialog, View view) {
            view.getClass();
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.offline_rv);
            RecordListActivity.this.f71111r = recyclerView;
            recyclerView.getClass();
            RecyclerView recyclerViewM8227l = C1571b.m8227l(recyclerView, 0, false, false, false, 15, null);
            final RecordListActivity recordListActivity = RecordListActivity.this;
            C1571b.m8231p(recyclerViewM8227l, new InterfaceC16571p() { // from class: vm.x
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return RecordListActivity.C12605p.m68294a(recordListActivity, (C19275e) obj, (RecyclerView) obj2);
                }
            }).m93064a0(this.f71154b);
            view.findViewById(R.id.offline_close_btn).setOnClickListener(new View.OnClickListener() { // from class: vm.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12605p.m68295b(bottomDialog, view2);
                }
            });
            View viewFindViewById = view.findViewById(R.id.offline_confirm_btn);
            final RecordListActivity recordListActivity2 = RecordListActivity.this;
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: vm.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12605p.m68298e(bottomDialog, recordListActivity2, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$q */
    public static final class C12606q extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12627c.a f71156b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12606q(C12627c.a aVar, int i10) {
            super(i10);
            this.f71156b = aVar;
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            view.getClass();
            if (customDialog != null) {
                customDialog.setCancelable(false);
            }
            RecordListActivity.this.f71113t = (TextView) view.findViewById(R.id.dlg_progress_text);
            RecordListActivity.this.f71114u = (ProgressBar) view.findViewById(R.id.dlg_progress_bar);
            RecordListActivity.this.f71115v = (TextView) view.findViewById(R.id.dlg_progress_file);
            TextView textView = RecordListActivity.this.f71113t;
            if (textView != null) {
                textView.setText(C14800v.m76700c(R.string.offline_record_download_progress, Integer.valueOf(this.f71156b.m68467d()), Integer.valueOf(this.f71156b.m68470g())));
            }
            ProgressBar progressBar = RecordListActivity.this.f71114u;
            if (progressBar != null) {
                progressBar.setProgress(this.f71156b.m68469f());
            }
            TextView textView2 = RecordListActivity.this.f71115v;
            if (textView2 != null) {
                textView2.setText(this.f71156b.m68468e());
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$r */
    public static final class C12607r extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71157f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12607r(ActivityC12919j activityC12919j) {
            super(0);
            this.f71157f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71157f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$s */
    public static final class C12608s extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71158f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12608s(ActivityC12919j activityC12919j) {
            super(0);
            this.f71158f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71158f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$t */
    public static final class C12609t extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71159f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71160g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12609t(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71159f = interfaceC16556a;
            this.f71160g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71159f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71160g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$u */
    public static final class C12610u extends OnBindView<CustomDialog> {
        public C12610u(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68301a(RecordListActivity recordListActivity, CustomDialog customDialog, View view) {
            BTCommandManager.getInstance().command_a2d_switch_record(false, recordListActivity.f71108o);
            customDialog.dismiss();
            C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("用户点击停止录音，发送指令", new Object[0]);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.stop_record_btn);
            RecordListActivity.this.f71104k = (TextView) view.findViewById(R.id.record_duration_tv);
            final RecordListActivity recordListActivity = RecordListActivity.this;
            textView.setOnClickListener(new View.OnClickListener() { // from class: vm.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecordListActivity.C12610u.m68301a(recordListActivity, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68221K(RecordListActivity recordListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2300w0 c2300w0 = (C2300w0) aVar.m93082k();
        recordListActivity.m68275x0().m68455c1(c2300w0.m9618g(), c2300w0.m9617f());
        C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("点击播放按钮: id=" + c2300w0.m9618g() + ", filePath=" + c2300w0.m9617f(), new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68222M(RecordListActivity recordListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2300w0 c2300w0 = (C2300w0) aVar.m93082k();
        Long lM93804x = C19604b0.m93804x(c2300w0.m9618g());
        recordListActivity.m68263J0(lM93804x != null ? lM93804x.longValue() : 0L, c2300w0.m9621j());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68223N(RecordListActivity recordListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2300w0 c2300w0 = (C2300w0) aVar.m93082k();
        C19531e.m93722s(C17709h.m86336c("app/RecordSummaryActivity").m93738z("recordId", c2300w0.m9618g()).m93738z("recordTitle", c2300w0.m9621j()).m93738z("recordDuration", c2300w0.m9616e()).m93738z("recordFilePath", c2300w0.m9617f()).m93735w("functionType", recordListActivity.f71101h), null, null, 3, null);
        C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("跳转到总结页面: id=" + c2300w0.m9618g() + ", filePath=" + c2300w0.m9617f() + "，functionType=" + recordListActivity.f71101h, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m68224O(RecordListActivity recordListActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2300w0 c2300w0 = (C2300w0) aVar.m93082k();
        Long lM93804x = C19604b0.m93804x(c2300w0.m9618g());
        recordListActivity.m68273v0(lM93804x != null ? lM93804x.longValue() : 0L, c2300w0.m9621j());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m68225P(RecordListActivity recordListActivity, View view) {
        recordListActivity.m68262F0();
    }

    /* JADX INFO: renamed from: Q */
    public static void m68226Q(RecordListActivity recordListActivity, View view) {
        recordListActivity.m68267S0();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m68227R(final RecordListActivity recordListActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: vm.l
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(RecordListActivity.m68229T((C2300w0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2300w0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2300w0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2300w0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: vm.m
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return RecordListActivity.m68230U(this.f98087a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.btn_edit, new InterfaceC16571p() { // from class: vm.n
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return RecordListActivity.m68222M(this.f98089a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.btn_play, new InterfaceC16571p() { // from class: vm.o
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return RecordListActivity.m68221K(this.f98091a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.btn_delete, new InterfaceC16571p() { // from class: vm.p
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return RecordListActivity.m68224O(this.f98092a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.itemRecord, new InterfaceC16571p() { // from class: vm.q
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return RecordListActivity.m68223N(this.f98093a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static void m68228S(RecordListActivity recordListActivity, View view) {
        recordListActivity.m68270V0();
        BTCommandManager.getInstance().command_a2d_switch_record(true, recordListActivity.f71108o);
        C15836a.f84054a.m80962q(recordListActivity.getTAG()).mo80953a("用户点击开始录音，发送指令", new Object[0]);
    }

    /* JADX INFO: renamed from: T */
    public static int m68229T(C2300w0 c2300w0, int i10) {
        c2300w0.getClass();
        return R.layout.item_record;
    }

    /* JADX INFO: renamed from: U */
    public static C20221e0 m68230U(RecordListActivity recordListActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1946wa abstractC1946wa = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1946wa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1946wa)) {
                    objInvoke = null;
                }
                AbstractC1946wa abstractC1946wa2 = (AbstractC1946wa) objInvoke;
                aVar.m93086o(abstractC1946wa2);
                abstractC1946wa = abstractC1946wa2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1946wa = (AbstractC1946wa) (interfaceC18964aM93084m instanceof AbstractC1946wa ? interfaceC18964aM93084m : null);
        }
        if (abstractC1946wa != null) {
            C2300w0 c2300w0 = (C2300w0) aVar.m93082k();
            abstractC1946wa.mo8530Q(c2300w0);
            abstractC1946wa.f9003C.setImageResource(recordListActivity.m68265Q0(c2300w0.m9622k()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z0 */
    private final void m68256z0() {
        C2030f.m8720z(C2030f.m8690D(C17762r.f90892k1.m86958a().m86884h2(), new C12592c(null)), C1049q.m5330a(this));
    }

    /* JADX INFO: renamed from: A0 */
    public final void m68257A0() {
        C2030f.m8720z(C2030f.m8690D(m68275x0().m68436J0(), new C12593d(null)), C1049q.m5330a(this));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m68258B0() {
        C2030f.m8720z(C2030f.m8690D(C17762r.f90892k1.m86958a().m86880g2(), new C12594e(null)), C1049q.m5330a(this));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m68259C0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12595f(null), 3, null);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m68260D0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12596g(null), 3, null);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m68261E0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12597h(null), 3, null);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m68262F0() {
        WaitDialog.show(C14800v.m76699b(R.string.offline_record_loading));
        m68275x0().m68443Q0();
        InterfaceC20820b2 interfaceC20820b2 = this.f71116w;
        if (interfaceC20820b2 == null || !interfaceC20820b2.isActive()) {
            this.f71116w = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12598i(null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12599j(null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12600k(null), 3, null);
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12601l(null), 3, null);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m68263J0(long j10, String str) {
        CustomDialog.show(new C12602m(str, this, j10, R.layout.input_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: N0 */
    public final String m68264N0(String str) throws IOException {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        String str3 = "";
        try {
            if (string.length() >= 14) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault());
                Date date = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).parse(C19618i0.m93942u1(string, 14));
                date.getClass();
                str2 = simpleDateFormat.format(date);
                str2.getClass();
            } else {
                if (string.length() < 8) {
                    return "";
                }
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
                Date date2 = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).parse(C19618i0.m93942u1(string, 8));
                date2.getClass();
                str2 = simpleDateFormat2.format(date2);
                str2.getClass();
            }
            str3 = str2;
            return str3;
        } catch (Exception unused) {
            return str3;
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final int m68265Q0(boolean z10) {
        return z10 ? R.mipmap.stop_play_icon : R.mipmap.start_play_icon;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m68266R0(int i10) {
        this.f71101h = i10;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m68267S0() {
        CustomDialog.show(new C12604o(R.layout.login_out_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: T0 */
    public final void m68268T0(List<C12627c.c> list) {
        this.f71110q = BottomDialog.show(new C12605p(list, R.layout.layout_bottom_dialog_offline_record)).setBackgroundColor(getColor(R.color.white));
    }

    /* JADX INFO: renamed from: U0 */
    public final void m68269U0(C12627c.a aVar) {
        CustomDialog customDialog = this.f71112s;
        if (customDialog == null || !customDialog.isShow()) {
            this.f71112s = CustomDialog.show(new C12606q(aVar, R.layout.layout_dialog_offline_progress));
            return;
        }
        TextView textView = this.f71113t;
        if (textView != null) {
            textView.setText(C14800v.m76700c(R.string.offline_record_download_progress, Integer.valueOf(aVar.m68467d()), Integer.valueOf(aVar.m68470g())));
        }
        ProgressBar progressBar = this.f71114u;
        if (progressBar != null) {
            progressBar.setProgress(aVar.m68469f());
        }
        TextView textView2 = this.f71115v;
        if (textView2 != null) {
            textView2.setText(aVar.m68468e());
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final void m68270V0() {
        this.f71103j = CustomDialog.show(new C12610u(R.layout.record_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: W0 */
    public final void m68271W0() {
        CustomDialog customDialog = this.f71103j;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f71103j = null;
        this.f71104k = null;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_record_list;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string;
        AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
        this.f71108o = aIFunctionReturn != null && aIFunctionReturn.isSupportNewAIRecord() && this.f71101h == f71097A;
        if (this.f71101h == f71100z) {
            string = getString((aIFunctionReturn == null || !aIFunctionReturn.isSupportNewAIRecord()) ? R.string.record_list_title : R.string.record_list_title1);
        } else {
            string = getString(R.string.record_list_title);
        }
        string.getClass();
        Toolbar toolbar = getMBind().f8501E.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8501E.f8958A.setVisibility(0);
        getMBind().f8501E.f8958A.setImageResource(R.mipmap.clear_icon);
        getMBind().f8501E.f8958A.setOnClickListener(new View.OnClickListener() { // from class: vm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordListActivity.m68226Q(this.f98078a, view);
            }
        });
        int iM9631a = C2302x0.f10368a.m9631a(this.f71101h);
        C17719b.a aVar = C17719b.f90458u;
        aVar.m86435a().m86414R(EnumC17729e0.AI_RECORD);
        aVar.m86435a().m86418W(iM9631a);
        BTCommandManager.getInstance().command_a2d_into_record(true, this.f71108o);
        getMBind().f8500D.setEmptyLayout(R.layout.record_empty_layout);
        m68275x0().m68440N0(this);
        m68272u0();
        m68275x0().m68444R0(iM9631a);
        m68260D0();
        m68261E0();
        m68259C0();
        m68257A0();
        RecyclerView recyclerView = getMBind().f8498B;
        recyclerView.getClass();
        this.f71105l = C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: vm.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return RecordListActivity.m68227R(this.f98080a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        getMBind().f8499C.setOnClickListener(new View.OnClickListener() { // from class: vm.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordListActivity.m68228S(this.f98081a, view);
            }
        });
        m68256z0();
        m68258B0();
        if (!C17762r.f90892k1.m86958a().m86776D2()) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("设备不支持 AI 离线录音（Bit78=0），下载入口隐藏", new Object[0]);
            return;
        }
        getMBind().f8497A.setVisibility(0);
        getMBind().f8497A.setOnClickListener(new View.OnClickListener() { // from class: vm.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordListActivity.m68225P(this.f98084a, view);
            }
        });
        C15836a.f84054a.m80962q(getTAG()).mo80953a("设备支持 AI 离线录音，下载入口已显示", new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m68271W0();
        m68275x0().m68452Z0();
        m68275x0().m68447U0();
        if (this.f71107n) {
            try {
                unbindService(this.f71109p);
                this.f71107n = false;
                C15836a.f84054a.m80962q(getTAG()).mo80953a("Service解绑成功", new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "Service解绑失败", new Object[0]);
            }
        }
        BTCommandManager.getInstance().command_a2d_into_record(false, this.f71108o);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        f71099y = false;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        f71099y = true;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m68272u0() {
        bindService(new Intent(this, (Class<?>) AppService.class), this.f71109p, 1);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m68273v0(long j10, String str) {
        CustomDialog.show(new C12591b(str, j10, R.layout.login_out_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: w0 */
    public final int m68274w0() {
        return this.f71101h;
    }

    /* JADX INFO: renamed from: x0 */
    public final C12627c m68275x0() {
        return (C12627c) this.f71102i.getValue();
    }

    /* JADX INFO: renamed from: y0 */
    public final void m68276y0(C12627c.b bVar) {
        BottomDialog bottomDialog;
        C15836a.f84054a.m80962q(getTAG()).mo80959n("离线下载事件: " + bVar, new Object[0]);
        if (bVar instanceof C12627c.b.e) {
            WaitDialog.dismiss();
            m68268T0(((C12627c.b.e) bVar).m68472a());
            C20221e0 c20221e0 = C20221e0.f100007a;
            return;
        }
        if (bVar instanceof C12627c.b.C21638b) {
            WaitDialog.dismiss();
            PopTip.show(C14800v.m76699b(R.string.offline_record_none_on_device));
            return;
        }
        if (bVar instanceof C12627c.b.c) {
            WaitDialog.dismiss();
            PopTip.show(C14800v.m76699b(R.string.offline_record_list_fail));
            return;
        }
        if (bVar instanceof C12627c.b.d) {
            PopTip.show(C14800v.m76699b(R.string.offline_record_none_selected));
            return;
        }
        if (!(bVar instanceof C12627c.b.a)) {
            C16666h.m83504a();
            return;
        }
        WaitDialog.dismiss();
        if (((C12627c.b.a) bVar).m68471a() == 0) {
            PopTip.show(C14800v.m76699b(R.string.offline_record_done)).iconSuccess();
        } else {
            PopTip.show(C14800v.m76699b(R.string.offline_record_partial_fail));
        }
        BottomDialog bottomDialog2 = this.f71110q;
        if (bottomDialog2 != null && bottomDialog2.isShow() && (bottomDialog = this.f71110q) != null) {
            bottomDialog.dismiss();
        }
        C20221e0 c20221e1 = C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordListActivity$a */
    public static final class C12590a {
        public /* synthetic */ C12590a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m68277a() {
            return RecordListActivity.f71100z;
        }

        /* JADX INFO: renamed from: b */
        public final int m68278b() {
            return RecordListActivity.f71097A;
        }

        public C12590a() {
        }
    }
}
