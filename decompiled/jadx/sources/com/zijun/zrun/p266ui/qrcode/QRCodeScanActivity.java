package com.zijun.zrun.p266ui.qrcode;

import android.animation.ObjectAnimator;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Intent;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import androidx.activity.result.ActivityResult;
import androidx.camera.core.InterfaceC0667d;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1808m2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.qrcode.QRCodeScanActivity;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
import p402j1.C14715a;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p518og.InterfaceFutureC16850n;
import p580qg.C17668c;
import p580qg.C17676k;
import p580qg.C17678m;
import p580qg.C17679n;
import p580qg.C17683r;
import p614rp.C18248r0;
import p616s0.C18319g;
import p687vo.C19620j0;
import p732xg.C20173j;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p742y.C20318l0;
import p742y.C20332p1;
import p742y.C20345u;
import p742y.InterfaceC20317l;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class QRCodeScanActivity extends AbstractActivityC12349a<AbstractC1808m2> {

    /* JADX INFO: renamed from: n */
    public static final C12785a f72144n = new C12785a(null);

    /* JADX INFO: renamed from: i */
    public C18319g f72146i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20317l f72147j;

    /* JADX INFO: renamed from: k */
    public ExecutorService f72148k;

    /* JADX INFO: renamed from: l */
    public ObjectAnimator f72149l;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72145h = new C1066y0(C15512k0.m79893b(QRCodeScanViewModel.class), new C12792h(this), new C12791g(this), new C12793i(null, this));

    /* JADX INFO: renamed from: m */
    public final AbstractC13451b<Intent> f72150m = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: in.a
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            QRCodeScanActivity.m69111O(this.f80206a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$b */
    public static final class C12786b {

        /* JADX INFO: renamed from: a */
        public final byte[] f72151a;

        /* JADX INFO: renamed from: b */
        public final int f72152b;

        /* JADX INFO: renamed from: c */
        public final int f72153c;

        public C12786b(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            this.f72151a = bArr;
            this.f72152b = i10;
            this.f72153c = i11;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m69135a() {
            return this.f72151a;
        }

        /* JADX INFO: renamed from: b */
        public final int m69136b() {
            return this.f72153c;
        }

        /* JADX INFO: renamed from: c */
        public final int m69137c() {
            return this.f72152b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12786b)) {
                return false;
            }
            C12786b c12786b = (C12786b) obj;
            return C15526s.m79938b(this.f72151a, c12786b.f72151a) && this.f72152b == c12786b.f72152b && this.f72153c == c12786b.f72153c;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.f72151a) * 31) + Integer.hashCode(this.f72152b)) * 31) + Integer.hashCode(this.f72153c);
        }

        public String toString() {
            return "RotatedLuminance(data=" + Arrays.toString(this.f72151a) + ", width=" + this.f72152b + ", height=" + this.f72153c + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.qrcode.QRCodeScanActivity$observeViewModel$1", m71961f = "QRCodeScanActivity.kt", m71962l = {96}, m71963m = "invokeSuspend")
    public static final class C12787c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72154h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ QRCodeScanActivity f72156a;

            public a(QRCodeScanActivity qRCodeScanActivity) {
                this.f72156a = qRCodeScanActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(QRCodeScanViewModel.EnumC12796b enumC12796b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f72156a.getTAG()).mo80953a("扫描状态: " + enumC12796b, new Object[0]);
                return C20221e0.f100007a;
            }
        }

        public C12787c(InterfaceC2014e<? super C12787c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return QRCodeScanActivity.this.new C12787c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12787c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72154h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<QRCodeScanViewModel.EnumC12796b> interfaceC2041k0M69150a0 = QRCodeScanActivity.this.m69127d0().m69150a0();
                a aVar = new a(QRCodeScanActivity.this);
                this.f72154h = 1;
                if (interfaceC2041k0M69150a0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.qrcode.QRCodeScanActivity$observeViewModel$2", m71961f = "QRCodeScanActivity.kt", m71962l = {103}, m71963m = "invokeSuspend")
    public static final class C12788d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72157h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ QRCodeScanActivity f72159a;

            public a(QRCodeScanActivity qRCodeScanActivity) {
                this.f72159a = qRCodeScanActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m69139a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f72159a.m69134l0(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m69139a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12788d(InterfaceC2014e<? super C12788d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return QRCodeScanActivity.this.new C12788d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12788d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72157h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M69149Z = QRCodeScanActivity.this.m69127d0().m69149Z();
                a aVar = new a(QRCodeScanActivity.this);
                this.f72157h = 1;
                if (interfaceC2041k0M69149Z.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.qrcode.QRCodeScanActivity$observeViewModel$3", m71961f = "QRCodeScanActivity.kt", m71962l = {110}, m71963m = "invokeSuspend")
    public static final class C12789e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72160h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ QRCodeScanActivity f72162a;

            public a(QRCodeScanActivity qRCodeScanActivity) {
                this.f72162a = qRCodeScanActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(QRCodeScanViewModel.AbstractC12797c abstractC12797c, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f72162a.m69128e0(abstractC12797c);
                return C20221e0.f100007a;
            }
        }

        public C12789e(InterfaceC2014e<? super C12789e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return QRCodeScanActivity.this.new C12789e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12789e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72160h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<QRCodeScanViewModel.AbstractC12797c> uiEvents = QRCodeScanActivity.this.m69127d0().getUiEvents();
                a aVar = new a(QRCodeScanActivity.this);
                this.f72160h = 1;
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$f */
    public static final class C12790f implements OnPermissionCallback {
        public C12790f() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            C15836a.f84054a.m80962q(QRCodeScanActivity.this.getTAG()).mo80959n("权限被拒绝: " + list + ", doNotAskAgain: " + z10, new Object[0]);
            boolean zIsGrantedPermissions = XXPermissions.isGrantedPermissions(QRCodeScanActivity.this, Permission.CAMERA);
            QRCodeScanActivity qRCodeScanActivity = QRCodeScanActivity.this;
            if (zIsGrantedPermissions) {
                qRCodeScanActivity.m69125a0();
            } else {
                PopTip.show(qRCodeScanActivity.getString(R.string.qr_permission_required)).iconError();
                QRCodeScanActivity.this.finish();
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C15836a.f84054a.m80962q(QRCodeScanActivity.this.getTAG()).mo80953a("所有权限已授予", new Object[0]);
                QRCodeScanActivity.this.m69125a0();
                return;
            }
            C15836a.f84054a.m80962q(QRCodeScanActivity.this.getTAG()).mo80959n("部分权限未授予", new Object[0]);
            boolean zIsGrantedPermissions = XXPermissions.isGrantedPermissions(QRCodeScanActivity.this, Permission.CAMERA);
            QRCodeScanActivity qRCodeScanActivity = QRCodeScanActivity.this;
            if (zIsGrantedPermissions) {
                qRCodeScanActivity.m69125a0();
            } else {
                PopTip.show(qRCodeScanActivity.getString(R.string.qr_permission_required)).iconError();
                QRCodeScanActivity.this.finish();
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$g */
    public static final class C12791g extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72164f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12791g(ActivityC12919j activityC12919j) {
            super(0);
            this.f72164f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72164f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$h */
    public static final class C12792h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72165f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12792h(ActivityC12919j activityC12919j) {
            super(0);
            this.f72165f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72165f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$i */
    public static final class C12793i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72166f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72167g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12793i(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72166f = interfaceC16556a;
            this.f72167g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72166f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72167g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69108K(QRCodeScanActivity qRCodeScanActivity, QRCodeScanViewModel.AbstractC12797c abstractC12797c) {
        Intent intent = new Intent();
        intent.putExtra("device_scan_info", ((QRCodeScanViewModel.AbstractC12797c.b) abstractC12797c).m69159a());
        qRCodeScanActivity.setResult(-1, intent);
        qRCodeScanActivity.finish();
    }

    /* JADX INFO: renamed from: M */
    public static void m69109M(QRCodeScanActivity qRCodeScanActivity, View view) {
        qRCodeScanActivity.finish();
    }

    /* JADX INFO: renamed from: N */
    public static void m69110N(QRCodeScanActivity qRCodeScanActivity, View view) {
        qRCodeScanActivity.m69127d0().m69154e0();
    }

    /* JADX INFO: renamed from: O */
    public static void m69111O(QRCodeScanActivity qRCodeScanActivity, ActivityResult activityResult) {
        activityResult.getClass();
        if (qRCodeScanActivity.m69130g0()) {
            C15836a.f84054a.m80962q(qRCodeScanActivity.getTAG()).mo80953a("蓝牙已开启，启动相机", new Object[0]);
            qRCodeScanActivity.m69122k0();
        } else {
            C15836a.f84054a.m80962q(qRCodeScanActivity.getTAG()).mo80959n("用户未开启蓝牙，退出扫码页", new Object[0]);
            qRCodeScanActivity.finish();
        }
    }

    /* JADX INFO: renamed from: P */
    public static boolean m69112P(QRCodeScanActivity qRCodeScanActivity, MessageDialog messageDialog, View view) {
        qRCodeScanActivity.m69131h0();
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m69113Q(QRCodeScanActivity qRCodeScanActivity, MessageDialog messageDialog, View view) {
        qRCodeScanActivity.finish();
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static void m69114R(QRCodeScanActivity qRCodeScanActivity, InterfaceC0667d interfaceC0667d) {
        interfaceC0667d.getClass();
        if (qRCodeScanActivity.m69127d0().m69150a0().getValue() == QRCodeScanViewModel.EnumC12796b.SCANNING) {
            qRCodeScanActivity.m69123Y(interfaceC0667d);
        } else {
            interfaceC0667d.close();
        }
    }

    /* JADX INFO: renamed from: S */
    public static boolean m69115S(QRCodeScanActivity qRCodeScanActivity, MessageDialog messageDialog, View view) {
        qRCodeScanActivity.f72150m.m71989a(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public static void m69116T(QRCodeScanActivity qRCodeScanActivity, InterfaceFutureC16850n interfaceFutureC16850n) {
        try {
            qRCodeScanActivity.f72146i = (C18319g) interfaceFutureC16850n.get();
            qRCodeScanActivity.m69124Z();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(qRCodeScanActivity.getTAG()).mo80955c(e10, "启动相机失败", new Object[0]);
            PopTip.show(qRCodeScanActivity.getString(R.string.qr_scan_failed)).iconError();
        }
    }

    /* JADX INFO: renamed from: b0 */
    private final void m69121b0() {
        boolean zIsGrantedPermissions = XXPermissions.isGrantedPermissions(this, Permission.ACCESS_FINE_LOCATION);
        boolean zIsGrantedPermissions2 = XXPermissions.isGrantedPermissions(this, Permission.CAMERA);
        boolean z10 = XXPermissions.isGrantedPermissions(this, Permission.BLUETOOTH_CONNECT) && XXPermissions.isGrantedPermissions(this, Permission.BLUETOOTH_SCAN);
        if (zIsGrantedPermissions && zIsGrantedPermissions2 && z10) {
            m69125a0();
        } else {
            showPermissionDialog();
        }
    }

    /* JADX INFO: renamed from: k0 */
    private final void m69122k0() {
        final InterfaceFutureC16850n<C18319g> interfaceFutureC16850nM88943b = C18319g.f93537i.m88943b(this);
        interfaceFutureC16850nM88943b.mo245e(new Runnable() { // from class: in.g
            @Override // java.lang.Runnable
            public final void run() {
                QRCodeScanActivity.m69116T(this.f80213a, interfaceFutureC16850nM88943b);
            }
        }, C14715a.m76426g(this));
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12787c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12788d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12789e(null), 3, null);
    }

    private final void setupUI() {
        DialogX.onlyOnePopTip = true;
        getMBind().f8391A.setOnClickListener(new View.OnClickListener() { // from class: in.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QRCodeScanActivity.m69109M(this.f80211a, view);
            }
        });
        getMBind().f8392B.setOnClickListener(new View.OnClickListener() { // from class: in.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QRCodeScanActivity.m69110N(this.f80212a, view);
            }
        });
        m69129f0();
    }

    private final void showPermissionDialog() {
        DialogX.implIMPLMode = DialogX.IMPL_MODE.DIALOG_FRAGMENT;
        if (XXPermissions.isGrantedPermissions(this, Permission.ACCESS_FINE_LOCATION)) {
            m69131h0();
            return;
        }
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.location_permission_explanation)).setMessage(getString(R.string.location_permission_explanation_detail));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setStyle(DialogX.globalStyle).setMaskColor(0).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: in.h
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return QRCodeScanActivity.m69112P(this.f80215a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: Y */
    public final void m69123Y(InterfaceC0667d interfaceC0667d) {
        if (interfaceC0667d.getImage() == null) {
            interfaceC0667d.close();
            return;
        }
        try {
            C17683r c17683rMo1149a = new C17676k().mo1149a(new C17668c(new C20173j(m69126c0(interfaceC0667d))));
            QRCodeScanViewModel qRCodeScanViewModelM69127d0 = m69127d0();
            String strM86259f = c17683rMo1149a.m86259f();
            strM86259f.getClass();
            qRCodeScanViewModelM69127d0.m69151b0(strM86259f);
        } catch (C17678m unused) {
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "解析二维码失败", new Object[0]);
        } finally {
            interfaceC0667d.close();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: Z */
    public final void m69124Z() {
        C18319g c18319g = this.f72146i;
        if (c18319g == null) {
            return;
        }
        Display display = getMBind().f8393C.getDisplay();
        int rotation = display != null ? display.getRotation() : 0;
        C20332p1 c20332p1M95958c = new C20332p1.a().m95964j(1).m95967m(rotation).m95958c();
        c20332p1M95958c.m95954j0(getMBind().f8393C.getSurfaceProvider());
        C20318l0 c20318l0M95899c = new C20318l0.c().m95907l(1).m95910o(rotation).m95901f(0).m95899c();
        ExecutorService executorService = this.f72148k;
        if (executorService == null) {
            C15526s.m79949m("cameraExecutor");
            executorService = null;
        }
        c20318l0M95899c.m95895k0(executorService, new C20318l0.a() { // from class: in.i
            @Override // p742y.C20318l0.a
            /* JADX INFO: renamed from: b */
            public final void mo76314b(InterfaceC0667d interfaceC0667d) {
                QRCodeScanActivity.m69114R(this.f80216a, interfaceC0667d);
            }
        });
        C20345u c20345u = C20345u.f100323d;
        c20345u.getClass();
        try {
            c18319g.m88941x();
            this.f72147j = c18319g.m88931n(this, c20345u, c20332p1M95958c, c20318l0M95899c);
            ObjectAnimator objectAnimator = this.f72149l;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
            m69127d0().m69153d0();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "绑定相机用例失败", new Object[0]);
            PopTip.show(getString(R.string.qr_scan_failed)).iconError();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m69125a0() {
        if (m69130g0()) {
            m69122k0();
        } else {
            m69133j0();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final C17679n m69126c0(InterfaceC0667d interfaceC0667d) {
        byte[] bArr;
        InterfaceC0667d.a aVar = interfaceC0667d.mo162z0()[0];
        ByteBuffer byteBufferMo163q = aVar.mo163q();
        byteBufferMo163q.getClass();
        int width = interfaceC0667d.getWidth();
        int height = interfaceC0667d.getHeight();
        int iMo164r = aVar.mo164r();
        int iMo165s = aVar.mo165s();
        byteBufferMo163q.rewind();
        if (iMo164r == width && iMo165s == 1) {
            bArr = new byte[byteBufferMo163q.remaining()];
            byteBufferMo163q.get(bArr);
        } else {
            byte[] bArr2 = new byte[width * height];
            for (int i10 = 0; i10 < height; i10++) {
                int i11 = i10 * iMo164r;
                int i12 = i10 * width;
                for (int i13 = 0; i13 < width; i13++) {
                    bArr2[i12 + i13] = byteBufferMo163q.get((i13 * iMo165s) + i11);
                }
            }
            bArr = bArr2;
        }
        C12786b c12786bM69132i0 = m69132i0(bArr, width, height, interfaceC0667d.mo160e1().mo168c());
        return new C17679n(c12786bM69132i0.m69135a(), c12786bM69132i0.m69137c(), c12786bM69132i0.m69136b(), 0, 0, c12786bM69132i0.m69137c(), c12786bM69132i0.m69136b(), false);
    }

    /* JADX INFO: renamed from: d0 */
    public final QRCodeScanViewModel m69127d0() {
        return (QRCodeScanViewModel) this.f72145h.getValue();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m69128e0(final QRCodeScanViewModel.AbstractC12797c abstractC12797c) {
        if (abstractC12797c instanceof QRCodeScanViewModel.AbstractC12797c.d) {
            PopTip.show(((QRCodeScanViewModel.AbstractC12797c.d) abstractC12797c).m69161a());
            return;
        }
        if (abstractC12797c instanceof QRCodeScanViewModel.AbstractC12797c.c) {
            PopTip.show(((QRCodeScanViewModel.AbstractC12797c.c) abstractC12797c).m69160a()).iconError();
            return;
        }
        if (abstractC12797c instanceof QRCodeScanViewModel.AbstractC12797c.b) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            String string = getString(R.string.qr_scan_success);
            string.getClass();
            PopTip.show(String.format(string, Arrays.copyOf(new Object[0], 0))).iconSuccess();
            getMBind().m4557s().postDelayed(new Runnable() { // from class: in.b
                @Override // java.lang.Runnable
                public final void run() {
                    QRCodeScanActivity.m69108K(this.f80207a, abstractC12797c);
                }
            }, 1500L);
            return;
        }
        if (C15526s.m79938b(abstractC12797c, QRCodeScanViewModel.AbstractC12797c.f.f72189a)) {
            ObjectAnimator objectAnimator = this.f72149l;
            if (objectAnimator != null) {
                objectAnimator.start();
                return;
            }
            return;
        }
        if (C15526s.m79938b(abstractC12797c, QRCodeScanViewModel.AbstractC12797c.h.f72191a)) {
            ObjectAnimator objectAnimator2 = this.f72149l;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
                return;
            }
            return;
        }
        if (C15526s.m79938b(abstractC12797c, QRCodeScanViewModel.AbstractC12797c.a.f72185a)) {
            finish();
        } else {
            if (C15526s.m79938b(abstractC12797c, QRCodeScanViewModel.AbstractC12797c.e.f72188a) || C15526s.m79938b(abstractC12797c, QRCodeScanViewModel.AbstractC12797c.g.f72190a)) {
                return;
            }
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m69129f0() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMBind().f8395E, "translationY", LlmConfig.TEMPERATURE_MIN, getResources().getDisplayMetrics().density * 263.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f72149l = objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m69130g0() {
        BluetoothAdapter adapter;
        Object systemService = getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        return (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null || !adapter.isEnabled()) ? false : true;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_qrcode_scan;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m69131h0() {
        if (isFinishing() || isDestroyed()) {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("Activity正在finishing或已destroyed，跳过权限请求", new Object[0]);
        } else {
            XXPermissions.with(this).permission(Permission.CAMERA, Permission.BLUETOOTH_CONNECT, Permission.BLUETOOTH_SCAN, Permission.ACCESS_FINE_LOCATION, Permission.POST_NOTIFICATIONS).request(new C12790f());
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final C12786b m69132i0(byte[] bArr, int i10, int i11, int i12) {
        if (i12 == 0) {
            return new C12786b(bArr, i10, i11);
        }
        int i13 = 0;
        if (i12 == 90) {
            byte[] bArr2 = new byte[i10 * i11];
            int i14 = 0;
            while (i13 < i10) {
                int i15 = i11 - 1;
                while (-1 < i15) {
                    bArr2[i14] = bArr[(i15 * i10) + i13];
                    i15--;
                    i14++;
                }
                i13++;
            }
            return new C12786b(bArr2, i11, i10);
        }
        if (i12 == 180) {
            byte[] bArr3 = new byte[i10 * i11];
            int length = bArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i16 = length - 1;
                    int i17 = i13 + 1;
                    bArr3[i13] = bArr[length];
                    if (i16 < 0) {
                        break;
                    }
                    length = i16;
                    i13 = i17;
                }
            }
            return new C12786b(bArr3, i10, i11);
        }
        if (i12 != 270) {
            return new C12786b(bArr, i10, i11);
        }
        byte[] bArr4 = new byte[i10 * i11];
        int i18 = 0;
        for (int i19 = i10 - 1; -1 < i19; i19--) {
            int i20 = 0;
            while (i20 < i11) {
                bArr4[i18] = bArr[(i20 * i10) + i19];
                i20++;
                i18++;
            }
        }
        return new C12786b(bArr4, i11, i10);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Window window = getWindow();
        window.getClass();
        transparentSystemBar2(window);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.f72148k = executorServiceNewSingleThreadExecutor;
        setupUI();
        observeViewModel();
        m69121b0();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m69133j0() {
        DialogX.implIMPLMode = DialogX.IMPL_MODE.DIALOG_FRAGMENT;
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.device_bluetooth_off)).setMessage(getString(R.string.qr_bluetooth_enable_hint));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setStyle(DialogX.globalStyle).setMaskColor(0).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: in.c
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return QRCodeScanActivity.m69113Q(this.f80209a, (MessageDialog) baseDialog, view);
            }
        }).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: in.d
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return QRCodeScanActivity.m69115S(this.f80210a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m69134l0(boolean z10) {
        InterfaceC20317l interfaceC20317l = this.f72147j;
        if (interfaceC20317l != null) {
            if (interfaceC20317l.mo7292b().mo7284f()) {
                interfaceC20317l.mo7291a().mo7209f(z10);
            } else {
                PopTip.show(getString(R.string.qr_device_no_flashlight)).iconWarning();
            }
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ObjectAnimator objectAnimator = this.f72149l;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ExecutorService executorService = this.f72148k;
        if (executorService == null) {
            C15526s.m79949m("cameraExecutor");
            executorService = null;
        }
        executorService.shutdown();
        C18319g c18319g = this.f72146i;
        if (c18319g != null) {
            c18319g.m88941x();
        }
        m69127d0().m69152c0();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("onDestroy", new Object[0]);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.qrcode.QRCodeScanActivity$a */
    public static final class C12785a {
        public /* synthetic */ C12785a(C15509j c15509j) {
            this();
        }

        public C12785a() {
        }
    }
}
