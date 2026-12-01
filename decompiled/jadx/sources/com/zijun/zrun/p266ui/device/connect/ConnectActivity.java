package com.zijun.zrun.p266ui.device.connect;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1648a9;
import bm.AbstractC1832o0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.clj.fastble.data.BleDevice;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.TipDialog;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.connect.ConnectActivity;
import com.zijun.zrun.p266ui.qrcode.QRCodeScanActivity;
import com.zijun.zrun.p266ui.qrcode.QRCodeScanViewModel;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.EnumC1522c;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
import p419jj.InterfaceC14925f;
import p448l2.AbstractC15623a;
import p461lj.InterfaceC15746e;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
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
import pk.EnumC17470c;
import pk.EnumC17471d;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectActivity extends AbstractActivityC12349a<AbstractC1832o0> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70050h = new C1066y0(C15512k0.m79893b(C12435a.class), new C12433h(this), new C12432g(this), new C12434i(null, this));

    /* JADX INFO: renamed from: i */
    public final AbstractC13451b<Intent> f70051i = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: mm.a
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            ConnectActivity.m67441Q(this.f85411a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$a */
    public static final /* synthetic */ class C12426a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70052a;

        static {
            int[] iArr = new int[EnumC17471d.values().length];
            try {
                iArr[EnumC17471d.WATCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC17471d.BAJI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC17471d.ALARM_CLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC17471d.SPEAKER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70052a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectActivity$handleUiEvent$1", m71961f = "ConnectActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12427b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70053h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C12435a.d f70054i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12427b(C12435a.d dVar, InterfaceC2014e<? super C12427b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70054i = dVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12427b(this.f70054i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12427b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70053h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            TipDialog.show(((C12435a.d.C21599d) this.f70054i).m67502a(), WaitDialog.TYPE.SUCCESS);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectActivity$observeViewModel$1", m71961f = "ConnectActivity.kt", m71962l = {145}, m71963m = "invokeSuspend")
    public static final class C12428c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70055h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ConnectActivity f70057a;

            public a(ConnectActivity connectActivity) {
                this.f70057a = connectActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends BleDevice> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f70057a.getMBind().f8484A;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12428c(InterfaceC2014e<? super C12428c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ConnectActivity.this.new C12428c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12428c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70055h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<BleDevice>> interfaceC2041k0M67493w0 = ConnectActivity.this.m67447W().m67493w0();
                a aVar = new a(ConnectActivity.this);
                this.f70055h = 1;
                if (interfaceC2041k0M67493w0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectActivity$observeViewModel$2", m71961f = "ConnectActivity.kt", m71962l = {152}, m71963m = "invokeSuspend")
    public static final class C12429d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70058h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public static final a<T> f70060a = new a<>();

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12435a.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return C20221e0.f100007a;
            }
        }

        public C12429d(InterfaceC2014e<? super C12429d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ConnectActivity.this.new C12429d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12429d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70058h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12435a.c> interfaceC2041k0M67494x0 = ConnectActivity.this.m67447W().m67494x0();
                InterfaceC2028e<? super C12435a.c> interfaceC2028e = a.f70060a;
                this.f70058h = 1;
                if (interfaceC2041k0M67494x0.mo1397a(interfaceC2028e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.connect.ConnectActivity$observeViewModel$3", m71961f = "ConnectActivity.kt", m71962l = {160}, m71963m = "invokeSuspend")
    public static final class C12430e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70061h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ConnectActivity f70063a;

            public a(ConnectActivity connectActivity) {
                this.f70063a = connectActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12435a.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70063a.m67448X(dVar);
                return C20221e0.f100007a;
            }
        }

        public C12430e(InterfaceC2014e<? super C12430e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ConnectActivity.this.new C12430e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12430e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70061h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12435a.d> uiEvents = ConnectActivity.this.m67447W().getUiEvents();
                a aVar = new a(ConnectActivity.this);
                this.f70061h = 1;
                if (uiEvents.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$f */
    public static final class C12431f implements OnPermissionCallback {
        public C12431f() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            ConnectActivity.this.m67447W().m67478B0(ConnectActivity.this, ConnectActivity.this.m67447W().m67488r0(ConnectActivity.this));
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            ConnectActivity.this.m67447W().m67478B0(ConnectActivity.this, ConnectActivity.this.m67447W().m67488r0(ConnectActivity.this));
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$g */
    public static final class C12432g extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70065f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12432g(ActivityC12919j activityC12919j) {
            super(0);
            this.f70065f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70065f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$h */
    public static final class C12433h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70066f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12433h(ActivityC12919j activityC12919j) {
            super(0);
            this.f70066f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70066f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.connect.ConnectActivity$i */
    public static final class C12434i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70067f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70068g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12434i(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70067f = interfaceC16556a;
            this.f70068g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70067f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70068g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m67436K(BleDevice bleDevice, int i10) {
        bleDevice.getClass();
        return R.layout.item_device;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m67437M(ConnectActivity connectActivity, MessageDialog messageDialog, View view) {
        connectActivity.m67449Y();
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67438N(ConnectActivity connectActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        connectActivity.m67447W().m67489s0((BleDevice) aVar.m93082k());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static void m67439O(ConnectActivity connectActivity, InterfaceC14925f interfaceC14925f) {
        interfaceC14925f.getClass();
        connectActivity.m67447W().m67480D0(connectActivity);
        interfaceC14925f.mo63866c(1000);
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67440P(final ConnectActivity connectActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: mm.f
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ConnectActivity.m67436K((BleDevice) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(BleDevice.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(BleDevice.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(BleDevice.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: mm.g
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return ConnectActivity.m67442R(this.f85416a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.device_item, new InterfaceC16571p() { // from class: mm.h
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return ConnectActivity.m67438N(this.f85417a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static void m67441Q(ConnectActivity connectActivity, ActivityResult activityResult) {
        activityResult.getClass();
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            QRCodeScanViewModel.DeviceScanInfo deviceScanInfo = data != null ? (QRCodeScanViewModel.DeviceScanInfo) data.getParcelableExtra("device_scan_info") : null;
            if (deviceScanInfo != null) {
                C15836a.f84054a.m80962q(connectActivity.getTAG()).mo80953a("收到扫码结果: " + deviceScanInfo, new Object[0]);
                connectActivity.m67447W().m67490t0(deviceScanInfo);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m67442R(ConnectActivity connectActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        BleDevice bleDevice = (BleDevice) aVar.m93082k();
        AbstractC1648a9 abstractC1648a9 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1648a9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1648a9)) {
                    objInvoke = null;
                }
                AbstractC1648a9 abstractC1648a10 = (AbstractC1648a9) objInvoke;
                aVar.m93086o(abstractC1648a10);
                abstractC1648a9 = abstractC1648a10;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1648a9 = (AbstractC1648a9) (interfaceC18964aM93084m instanceof AbstractC1648a9 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1648a9 != null) {
            abstractC1648a9.f7466D.setText(bleDevice.getName());
            abstractC1648a9.f7465C.setText(bleDevice.getMac());
            C12435a.b bVarM67492v0 = connectActivity.m67447W().m67492v0(bleDevice);
            int i10 = bVarM67492v0.m67497a() == EnumC17470c.CIRCLE ? R.drawable.device_watch_default_circle_icon : R.drawable.device_watch_default_icon;
            ImageView imageView = abstractC1648a9.f7463A;
            imageView.getClass();
            Object objValueOf = bVarM67492v0.m67498b() != 0 ? Integer.valueOf(bVarM67492v0.m67498b()) : bVarM67492v0.m67499c();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(objValueOf), imageView);
            EnumC1522c enumC1522c = EnumC1522c.ENABLED;
            aVarM8114r.m8047i(enumC1522c);
            aVarM8114r.m8042d(enumC1522c);
            C1527h.m8089b(aVarM8114r, true);
            C1530k.m8113q(aVarM8114r, i10);
            C1530k.m8100d(aVarM8114r, i10);
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static void m67443S(ConnectActivity connectActivity, View view) {
        connectActivity.f70051i.m71989a(new Intent(connectActivity, (Class<?>) QRCodeScanActivity.class));
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12428c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12429d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12430e(null), 3, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m67446V() {
        if (m67447W().m67487q0(this)) {
            m67447W().m67478B0(this, true);
        } else {
            showPermissionDialog();
        }
    }

    /* JADX INFO: renamed from: W */
    public final C12435a m67447W() {
        return (C12435a) this.f70050h.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m67448X(C12435a.d dVar) {
        if (isFinishing() || isDestroyed()) {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("Activity正在finishing或已destroyed，跳过UI事件处理: " + dVar, new Object[0]);
            return;
        }
        if (dVar instanceof C12435a.d.h) {
            PopTip.show(((C12435a.d.h) dVar).m67504a());
            return;
        }
        if (dVar instanceof C12435a.d.f) {
            PopTip.show(((C12435a.d.f) dVar).m67503a()).iconError();
            return;
        }
        if (C15526s.m79938b(dVar, C12435a.d.g.f70105a)) {
            showPermissionDialog();
            return;
        }
        if (C15526s.m79938b(dVar, C12435a.d.c.f70101a)) {
            m67449Y();
            return;
        }
        if (C15526s.m79938b(dVar, C12435a.d.e.f70103a)) {
            WaitDialog.show(getString(R.string.device_connecting));
            return;
        }
        if (C15526s.m79938b(dVar, C12435a.d.a.f70099a)) {
            WaitDialog.dismiss();
            return;
        }
        if (dVar instanceof C12435a.d.C21599d) {
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12427b(dVar, null), 3, null);
            return;
        }
        if (!(dVar instanceof C12435a.d.b)) {
            C16666h.m83504a();
            return;
        }
        int i10 = C12426a.f70052a[((C12435a.d.b) dVar).m67501a().ordinal()];
        if (i10 == 1) {
            C19531e.m93722s(C17709h.m86336c("/app/MainActivity"), null, null, 3, null);
        } else if (i10 == 2) {
            C19531e.m93722s(C17709h.m86336c("/app/HomeBadgeActivity"), null, null, 3, null);
        } else if (i10 == 3) {
            C19531e.m93722s(C17709h.m86336c("/app/AudioActivity"), null, null, 3, null);
        } else if (i10 != 4) {
            C19531e.m93722s(C17709h.m86336c("/app/MainActivity"), null, null, 3, null);
        }
        finish();
    }

    /* JADX INFO: renamed from: Y */
    public final void m67449Y() {
        if (isFinishing() || isDestroyed()) {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("Activity正在finishing或已destroyed，跳过权限请求", new Object[0]);
        } else {
            XXPermissions.with(this).permission(Permission.BLUETOOTH_CONNECT, Permission.BLUETOOTH_SCAN, Permission.ACCESS_FINE_LOCATION, Permission.POST_NOTIFICATIONS).request(new C12431f());
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_connect;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        int intExtra = getIntent().getIntExtra("extra_filter_device_type", -1);
        m67447W().m67482F0(intExtra != -1 ? Integer.valueOf(intExtra) : null);
        String string = getString(R.string.device_add);
        string.getClass();
        Toolbar toolbar = getMBind().f8486C.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8486C.f8958A.setVisibility(0);
        getMBind().f8486C.f8958A.setImageResource(R.mipmap.scan_icon);
        getMBind().f8486C.f8958A.setOnClickListener(new View.OnClickListener() { // from class: mm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConnectActivity.m67443S(this.f85412a, view);
            }
        });
        setupUI();
        observeViewModel();
        m67446V();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m67447W().cleanup();
    }

    public final void setupUI() {
        getMBind().f8485B.m63882y(new InterfaceC15746e() { // from class: mm.c
            @Override // p461lj.InterfaceC15746e
            /* JADX INFO: renamed from: a */
            public final void mo1340a(InterfaceC14925f interfaceC14925f) {
                ConnectActivity.m67439O(this.f85413a, interfaceC14925f);
            }
        }).mo63864a();
        RecyclerView recyclerView = getMBind().f8484A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: mm.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return ConnectActivity.m67440P(this.f85414a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    public final void showPermissionDialog() {
        DialogX.implIMPLMode = DialogX.IMPL_MODE.DIALOG_FRAGMENT;
        if (XXPermissions.isGrantedPermissions(this, Permission.ACCESS_FINE_LOCATION)) {
            m67449Y();
            return;
        }
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.location_permission_explanation)).setMessage(getString(R.string.location_permission_explanation_detail));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setStyle(DialogX.globalStyle).setMaskColor(0).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: mm.e
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return ConnectActivity.m67437M(this.f85415a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }
}
