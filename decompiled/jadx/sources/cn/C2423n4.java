package cn;

import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1759i8;
import bm.AbstractC1863q5;
import bm.AbstractC1919u9;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.model.ResultKt;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.tts.client.SpeechSynthesizer;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundedVideoView;
import com.zijun.zrun.p266ui.view.ThemeButton;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16505e;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p016an.AbstractC0359d;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p300e7.C13290a;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13801c;
import p363h7.C14177a;
import p402j1.C14715a;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17774x;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19602a0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;
import p789zl.C21306n0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: cn.n4 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2423n4 extends AbstractC1636e<AbstractC1863q5> {

    /* JADX INFO: renamed from: m */
    public static final a f11102m = new a(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f11103i;

    /* JADX INFO: renamed from: j */
    public C2427o0 f11104j;

    /* JADX INFO: renamed from: k */
    public boolean f11105k;

    /* JADX INFO: renamed from: l */
    public final AbstractC13451b<String> f11106l;

    /* JADX INFO: renamed from: cn.n4$a0 */
    public static final class a0 extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11107f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11108g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11107f = fragment;
            this.f11108g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11108g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f11107f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: cn.n4$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: cn.n4$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11109a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11110b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f11111c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f11112d;

        static {
            int[] iArr = new int[C2503x4.c.values().length];
            try {
                iArr[C2503x4.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2503x4.c.CONVERTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2503x4.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2503x4.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11109a = iArr;
            int[] iArr2 = new int[C2427o0.g.values().length];
            try {
                iArr2[C2427o0.g.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C2427o0.g.PUSHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C2427o0.g.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C2427o0.g.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f11110b = iArr2;
            int[] iArr3 = new int[C2427o0.c.values().length];
            try {
                iArr3[C2427o0.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[C2427o0.c.FETCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[C2427o0.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[C2427o0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[C2427o0.c.TIMEOUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f11111c = iArr3;
            int[] iArr4 = new int[C2427o0.h.values().length];
            try {
                iArr4[C2427o0.h.ACTIVE_SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[C2427o0.h.INACTIVE_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[C2427o0.h.ACTIVE_ADD_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            f11112d = iArr4;
        }
    }

    /* JADX INFO: renamed from: cn.n4$d */
    public static final class d implements OnPermissionCallback {
        public d() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            Toast.makeText(C2423n4.this.requireContext(), C2423n4.this.getString(R.string.badge_error_storage_permission), 0).show();
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C2423n4.this.m10196w0();
            }
        }
    }

    /* JADX INFO: renamed from: cn.n4$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$handleSyncAction$1", m71961f = "MultiImageFragment.kt", m71962l = {1320}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11114h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11115i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f11116j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f11117k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2427o0 c2427o0, String str, String str2, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11115i = c2427o0;
            this.f11116j = str;
            this.f11117k = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f11115i, this.f11116j, this.f11117k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11114h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2427o0 c2427o0 = this.f11115i;
                String str = this.f11116j.length() > 0 ? this.f11116j : this.f11117k;
                this.f11114h = 1;
                if (c2427o0.m10240C0(str, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$1", m71961f = "MultiImageFragment.kt", m71962l = {102}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11118h;

        /* JADX INFO: renamed from: cn.n4$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public static final a<T> f11120a = new a<>();

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends Uri> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return C20221e0.f100007a;
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11118h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<Uri>> interfaceC2041k0M10612B0 = C2423n4.this.m10189f0().m10612B0();
                InterfaceC2028e<? super List<Uri>> interfaceC2028e = a.f11120a;
                this.f11118h = 1;
                if (interfaceC2041k0M10612B0.mo1397a(interfaceC2028e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$2", m71961f = "MultiImageFragment.kt", m71962l = {109}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11121h;

        /* JADX INFO: renamed from: cn.n4$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11123a;

            public a(C2423n4 c2423n4) {
                this.f11123a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public final Object m10199a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C2423n4 c2423n4 = this.f11123a;
                c2423n4.m10149T0(!c2423n4.m10189f0().m10613C0().getValue().booleanValue(), z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10199a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11121h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M10635z0 = C2423n4.this.m10189f0().m10635z0();
                a aVar = new a(C2423n4.this);
                this.f11121h = 1;
                if (interfaceC2041k0M10635z0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$3", m71961f = "MultiImageFragment.kt", m71962l = {116}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11124h;

        /* JADX INFO: renamed from: cn.n4$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11126a;

            public a(C2423n4 c2423n4) {
                this.f11126a = c2423n4;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2503x4.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f11126a.m10183N0(cVar);
                return C20221e0.f100007a;
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11124h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2503x4.c> interfaceC2041k0M10632w0 = C2423n4.this.m10189f0().m10632w0();
                a aVar = new a(C2423n4.this);
                this.f11124h = 1;
                if (interfaceC2041k0M10632w0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$4", m71961f = "MultiImageFragment.kt", m71962l = {123}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11127h;

        /* JADX INFO: renamed from: cn.n4$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11129a;

            public a(C2423n4 c2423n4) {
                this.f11129a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public final Object m10201a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f11129a.m10137J0(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10201a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11127h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M10631v0 = C2423n4.this.m10189f0().m10631v0();
                a aVar = new a(C2423n4.this);
                this.f11127h = 1;
                if (interfaceC2041k0M10631v0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$5", m71961f = "MultiImageFragment.kt", m71962l = {130}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11130h;

        /* JADX INFO: renamed from: cn.n4$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11132a;

            public a(C2423n4 c2423n4) {
                this.f11132a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public final Object m10202a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C2423n4 c2423n4 = this.f11132a;
                c2423n4.m10149T0(z10, c2423n4.m10189f0().m10635z0().getValue().booleanValue());
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10202a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11130h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M10613C0 = C2423n4.this.m10189f0().m10613C0();
                a aVar = new a(C2423n4.this);
                this.f11130h = 1;
                if (interfaceC2041k0M10613C0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$6", m71961f = "MultiImageFragment.kt", m71962l = {137}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11133h;

        /* JADX INFO: renamed from: cn.n4$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11135a;

            public a(C2423n4 c2423n4) {
                this.f11135a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public final Object m10203a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f11135a.m10184R0(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10203a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11133h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M10611A0 = C2423n4.this.m10189f0().m10611A0();
                a aVar = new a(C2423n4.this);
                this.f11133h = 1;
                if (interfaceC2041k0M10611A0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$7", m71961f = "MultiImageFragment.kt", m71962l = {144}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11136h;

        /* JADX INFO: renamed from: cn.n4$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11138a;

            public a(C2423n4 c2423n4) {
                this.f11138a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10204a(C2423n4 c2423n4, C2503x4.e eVar) {
                c2423n4.m10193m0(eVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2503x4.e eVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2423n4 c2423n4 = this.f11138a;
                c2423n4.m10174v0("handleUiEvent", new InterfaceC16556a() { // from class: cn.o4
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2423n4.l.a.m10204a(c2423n4, eVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11136h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2503x4.e> uiEvents = C2423n4.this.m10189f0().getUiEvents();
                a aVar = new a(C2423n4.this);
                this.f11136h = 1;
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

    /* JADX INFO: renamed from: cn.n4$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$observe$8", m71961f = "MultiImageFragment.kt", m71962l = {153}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11139h;

        /* JADX INFO: renamed from: cn.n4$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11141a;

            public a(C2423n4 c2423n4) {
                this.f11141a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10206a(C2423n4 c2423n4, String str) {
                c2423n4.m10144Q0(str);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2423n4 c2423n4 = this.f11141a;
                c2423n4.m10174v0("updateMp4VideoPreview", new InterfaceC16556a() { // from class: cn.p4
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2423n4.m.a.m10206a(c2423n4, str);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11139h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M10634y0 = C2423n4.this.m10189f0().m10634y0();
                a aVar = new a(C2423n4.this);
                this.f11139h = 1;
                if (interfaceC2041k0M10634y0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$onResume$1", m71961f = "MultiImageFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11142h;

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: j */
        public static void m10208j(C2423n4 c2423n4) {
            if (((AbstractC1863q5) c2423n4.m8331l()).f8632F.getVisibility() == 0) {
                ((AbstractC1863q5) c2423n4.m8331l()).f8632F.m69636i();
                C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("Fragment恢复时开始循环播放幻灯片", new Object[0]);
            }
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f11142h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            String value = C2423n4.this.m10189f0().m10634y0().getValue();
            if (value != null && value.length() != 0) {
                try {
                    File file = new File(value);
                    if (file.exists()) {
                        Uri uriFromFile = Uri.fromFile(file);
                        C15836a.f84054a.m80962q(C2423n4.this.m8332m()).mo80953a("Fragment恢复时准备播放幻灯片: " + uriFromFile, new Object[0]);
                        ((AbstractC1863q5) C2423n4.this.m8331l()).f8632F.setVideoURI(uriFromFile);
                        C2423n4.this.m10128D0();
                        RoundedVideoView roundedVideoView = ((AbstractC1863q5) C2423n4.this.m8331l()).f8632F;
                        final C2423n4 c2423n4 = C2423n4.this;
                        roundedVideoView.postDelayed(new Runnable() { // from class: cn.q4
                            @Override // java.lang.Runnable
                            public final void run() {
                                C2423n4.n.m10208j(c2423n4);
                            }
                        }, 100L);
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(C2423n4.this.m8332m()).mo80955c(e10, "Fragment恢复时播放幻灯片失败", new Object[0]);
                    C2423n4.this.m10126C0();
                }
            } else if (((AbstractC1863q5) C2423n4.this.m8331l()).f8632F.getVisibility() == 0 && !((AbstractC1863q5) C2423n4.this.m8331l()).f8632F.m69633e()) {
                try {
                    ((AbstractC1863q5) C2423n4.this.m8331l()).f8632F.m69636i();
                    C15836a.f84054a.m80962q(C2423n4.this.m8332m()).mo80953a("恢复暂停的幻灯片播放", new Object[0]);
                } catch (Exception e11) {
                    C15836a.f84054a.m80962q(C2423n4.this.m8332m()).mo80955c(e11, "恢复播放失败", new Object[0]);
                    C2423n4.this.m10126C0();
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.n4$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$performNormalSync$1", m71961f = "MultiImageFragment.kt", m71962l = {1137}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11144h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11145i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f11146j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C2427o0 c2427o0, String str, InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11145i = c2427o0;
            this.f11146j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new o(this.f11145i, this.f11146j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11144h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2427o0 c2427o0 = this.f11145i;
                String str = this.f11146j;
                this.f11144h = 1;
                if (c2427o0.m10240C0(str, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$setupBadgeObservers$1", m71961f = "MultiImageFragment.kt", m71962l = {239}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11147h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11148i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2423n4 f11149j;

        /* JADX INFO: renamed from: cn.n4$p$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11150a;

            public a(C2423n4 c2423n4) {
                this.f11150a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10209a(C2423n4 c2423n4, C2427o0.g gVar) {
                c2423n4.m10147S0(gVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.g gVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2423n4 c2423n4 = this.f11150a;
                c2423n4.m10174v0("updatePushStateFromBadge", new InterfaceC16556a() { // from class: cn.r4
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2423n4.p.a.m10209a(c2423n4, gVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C2427o0 c2427o0, C2423n4 c2423n4, InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11148i = c2427o0;
            this.f11149j = c2423n4;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new p(this.f11148i, this.f11149j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11147h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.g> interfaceC2041k0M10256p0 = this.f11148i.m10256p0();
                a aVar = new a(this.f11149j);
                this.f11147h = 1;
                if (interfaceC2041k0M10256p0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$setupBadgeObservers$2", m71961f = "MultiImageFragment.kt", m71962l = {C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11151h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11152i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2423n4 f11153j;

        /* JADX INFO: renamed from: cn.n4$q$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11154a;

            public a(C2423n4 c2423n4) {
                this.f11154a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10211a(C2423n4 c2423n4, AbstractC0359d abstractC0359d) {
                c2423n4.m10151U0(abstractC0359d);
                c2423n4.f11105k = abstractC0359d instanceof AbstractC0359d.a;
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2423n4 c2423n4 = this.f11154a;
                c2423n4.m10174v0("updateSyncButtonByDeviceState", new InterfaceC16556a() { // from class: cn.s4
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2423n4.q.a.m10211a(c2423n4, abstractC0359d);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C2427o0 c2427o0, C2423n4 c2423n4, InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11152i = c2427o0;
            this.f11153j = c2423n4;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new q(this.f11152i, this.f11153j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11151h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M10254n0 = this.f11152i.m10254n0();
                a aVar = new a(this.f11153j);
                this.f11151h = 1;
                if (interfaceC2041k0M10254n0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$setupBadgeObservers$3", m71961f = "MultiImageFragment.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11155h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11156i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2423n4 f11157j;

        /* JADX INFO: renamed from: cn.n4$r$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11158a;

            public a(C2423n4 c2423n4) {
                this.f11158a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10213a(C2423n4 c2423n4, C2427o0.c cVar) {
                c2423n4.m10153V0(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2423n4 c2423n4 = this.f11158a;
                c2423n4.m10174v0("updateSyncButtonForFetchState", new InterfaceC16556a() { // from class: cn.t4
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2423n4.r.a.m10213a(c2423n4, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C2427o0 c2427o0, C2423n4 c2423n4, InterfaceC2014e<? super r> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11156i = c2427o0;
            this.f11157j = c2423n4;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new r(this.f11156i, this.f11157j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11155h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0 = this.f11156i.m10251k0();
                a aVar = new a(this.f11157j);
                this.f11155h = 1;
                if (interfaceC2041k0M10251k0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$s */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$setupBadgeObservers$4", m71961f = "MultiImageFragment.kt", m71962l = {269}, m71963m = "invokeSuspend")
    public static final class s extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11159h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11160i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2423n4 f11161j;

        /* JADX INFO: renamed from: cn.n4$s$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11162a;

            public a(C2423n4 c2423n4) {
                this.f11162a = c2423n4;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10215a(C2423n4 c2423n4, C2427o0.h hVar) {
                c2423n4.m10185W0(hVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.h hVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2423n4 c2423n4 = this.f11162a;
                c2423n4.m10174v0("updateSyncButtonState", new InterfaceC16556a() { // from class: cn.u4
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2423n4.s.a.m10215a(c2423n4, hVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(C2427o0 c2427o0, C2423n4 c2423n4, InterfaceC2014e<? super s> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11160i = c2427o0;
            this.f11161j = c2423n4;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new s(this.f11160i, this.f11161j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11159h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.h> interfaceC2041k0M10258r0 = this.f11160i.m10258r0();
                a aVar = new a(this.f11161j);
                this.f11159h = 1;
                if (interfaceC2041k0M10258r0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$t */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$setupHistoryList$1$5$1", m71961f = "MultiImageFragment.kt", m71962l = {888}, m71963m = "invokeSuspend")
    public static final class t extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11163h;

        /* JADX INFO: renamed from: i */
        public int f11164i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11165j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C19275e.a f11166k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C2423n4 f11167l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(C19275e.a aVar, C2423n4 c2423n4, InterfaceC2014e<? super t> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11166k = aVar;
            this.f11167l = c2423n4;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            t tVar = new t(this.f11166k, this.f11167l, interfaceC2014e);
            tVar.f11165j = obj;
            return tVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f11165j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11164i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C16505e c16505e = (C16505e) this.f11166k.m93082k();
                    try {
                        C20233o.a aVar = C20233o.f100018b;
                        C20233o.m95611b(C13431b.m71954a(new File(c16505e.m82959d()).delete()));
                    } catch (Throwable th2) {
                        C20233o.a aVar2 = C20233o.f100018b;
                        C20233o.m95611b(C20234p.m95620a(th2));
                    }
                    try {
                        if (!C15526s.m79938b(c16505e.m82960e(), c16505e.m82959d())) {
                            new File(c16505e.m82960e()).delete();
                        }
                        C20233o.m95611b(C20221e0.f100007a);
                    } catch (Throwable th3) {
                        C20233o.a aVar3 = C20233o.f100018b;
                        C20233o.m95611b(C20234p.m95620a(th3));
                    }
                    C17774x c17774x = new C17774x();
                    int iM82956a = c16505e.m82956a();
                    this.f11165j = C13441l.m71974a(interfaceC20877n0);
                    this.f11163h = C13441l.m71974a(c16505e);
                    this.f11164i = 1;
                    if (c17774x.m86983a(iM82956a, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f11167l.m8332m()).mo80955c(e10, "删除历史失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.n4$u */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$setupHistoryList$2", m71961f = "MultiImageFragment.kt", m71962l = {903}, m71963m = "invokeSuspend")
    public static final class u extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11168h;

        /* JADX INFO: renamed from: cn.n4$u$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2423n4 f11170a;

            public a(C2423n4 c2423n4) {
                this.f11170a = c2423n4;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16505e> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = ((AbstractC1863q5) this.f11170a.m8331l()).f8628B;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, list);
                return C20221e0.f100007a;
            }
        }

        public u(InterfaceC2014e<? super u> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2423n4.this.new u(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11168h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16505e>> historyList = C2423n4.this.m10189f0().getHistoryList();
                a aVar = new a(C2423n4.this);
                this.f11168h = 1;
                if (historyList.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.n4$v */
    public static final class v extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: cn.n4$v$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.MultiImageFragment$showDurationSelectionDialog$1$onBind$1$1", m71961f = "MultiImageFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11172h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2423n4 f11173i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ float f11174j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2423n4 c2423n4, float f10, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11173i = c2423n4;
                this.f11174j = f10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11173i, this.f11174j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11172h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                try {
                    if (this.f11173i.m10189f0().m10632w0().getValue() == C2503x4.c.CONVERTING) {
                        C15836a.f84054a.m80962q(this.f11173i.m8332m()).mo80959n("转换已在进行中，忽略重复操作", new Object[0]);
                        return C20221e0.f100007a;
                    }
                    WaitDialog.show(this.f11173i.getString(R.string.badge_wait_converting));
                    C15836a.f84054a.m80962q(this.f11173i.m8332m()).mo80953a("开始视频转换，显示等待弹窗", new Object[0]);
                    this.f11173i.m10189f0().m10624N0(this.f11174j);
                    this.f11173i.m10189f0().m10626P0();
                    return C20221e0.f100007a;
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(this.f11173i.m8332m()).mo80955c(e10, "启动视频转换失败", new Object[0]);
                    WaitDialog.dismiss();
                    PopTip.show(this.f11173i.getString(R.string.badge_error_convert_failed)).iconError();
                }
            }
        }

        public v(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m10218a(Button button, WheelView wheelView, C2423n4 c2423n4, CustomDialog customDialog, View view) {
            button.setEnabled(false);
            String str = (String) wheelView.getCurrentItem();
            str.getClass();
            Float fM93799t = C19602a0.m93799t(str);
            float fFloatValue = fM93799t != null ? fM93799t.floatValue() : 3.0f;
            C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("用户选择时长: " + fFloatValue + "秒，开始处理转换", new Object[0]);
            customDialog.dismiss();
            C20852i.m97865d(C1049q.m5330a(c2423n4), null, null, new a(c2423n4, fFloatValue, null), 3, null);
        }

        /* JADX INFO: renamed from: b */
        public static void m10219b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C20803r.m97728o("1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "3", "4", "5", "6", "7", ResultKt.QUERY_DEVICE_TYPE, "9", "10"));
            wheelView.setTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            wheelView.setCyclicEnabled(false);
            final Button button = (Button) view.findViewById(R.id.ok_bt);
            final C2423n4 c2423n4 = C2423n4.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: cn.v4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2423n4.v.m10218a(button, wheelView, c2423n4, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: cn.w4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2423n4.v.m10219b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: cn.n4$w */
    public static final class w extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11175f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(Fragment fragment) {
            super(0);
            this.f11175f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f11175f;
        }
    }

    /* JADX INFO: renamed from: cn.n4$x */
    public static final class x extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11176f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f11176f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f11176f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.n4$y */
    public static final class y extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f11177f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11177f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f11177f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.n4$z */
    public static final class z extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11178f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11179g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11178f = interfaceC16556a;
            this.f11179g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f11178f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11179g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    public C2423n4() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new x(new w(this)));
        this.f11103i = C1004v0.m5166b(this, C15512k0.m79893b(C2503x4.class), new y(interfaceC20227iM95604b), new z(null, interfaceC20227iM95604b), new a0(this, interfaceC20227iM95604b));
        AbstractC13451b<String> abstractC13451bRegisterForActivityResult = registerForActivityResult(new C13801c(), new InterfaceC13450a() { // from class: cn.h4
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2423n4.m10138K(this.f10936a, (List) obj);
            }
        });
        abstractC13451bRegisterForActivityResult.getClass();
        this.f11106l = abstractC13451bRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: A */
    public static void m10122A(C2423n4 c2423n4, View view) {
        c2423n4.m10195s0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A0 */
    private final void m10123A0() {
        ((AbstractC1863q5) m8331l()).f8632F.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: cn.t3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C2423n4.m10176x(this.f11520a, mediaPlayer);
            }
        });
        ((AbstractC1863q5) m8331l()).f8632F.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: cn.e4
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return C2423n4.m10178y(this.f10731a, mediaPlayer, i10, i11);
            }
        });
        ((AbstractC1863q5) m8331l()).f8632F.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: cn.f4
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C2423n4.m10133G(this.f10740a, mediaPlayer);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public static C20221e0 m10124B(final C2423n4 c2423n4, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.v3
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2423n4.m10127D((C2423n4.b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: cn.w3
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2423n4.m10171u((C16505e) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16505e.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.x3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2423n4.m10134H((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.badge_item, new InterfaceC16571p() { // from class: cn.y3
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2423n4.m10173v(this.f11867a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.delete_iv, new InterfaceC16571p() { // from class: cn.z3
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2423n4.m10129E(this.f11874a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.videoSelectionArea, new InterfaceC16571p() { // from class: cn.a4
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2423n4.m10125C(this.f10389a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: C */
    public static C20221e0 m10125C(C2423n4 c2423n4, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2423n4.m10195s0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C0 */
    public final void m10126C0() {
        ((AbstractC1863q5) m8331l()).f8632F.setVisibility(8);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("切换到默认图片模式", new Object[0]);
    }

    /* JADX INFO: renamed from: D */
    public static int m10127D(b bVar, int i10) {
        bVar.getClass();
        return R.layout.item_head_badge;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D0 */
    public final void m10128D0() {
        ((AbstractC1863q5) m8331l()).f8632F.setVisibility(0);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("切换到视频播放模式", new Object[0]);
    }

    /* JADX INFO: renamed from: E */
    public static C20221e0 m10129E(C2423n4 c2423n4, C19275e.a aVar, int i10) {
        aVar.getClass();
        C20852i.m97865d(C1049q.m5330a(c2423n4), null, null, new t(aVar, c2423n4, null), 3, null);
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E0 */
    private final void m10130E0(final C2427o0.h hVar) {
        final int i10 = R.drawable.button_gradient_bg;
        ViewPropertyAnimator duration = ((AbstractC1863q5) m8331l()).f8631E.animate().alpha(0.3f).setDuration(150L);
        duration.getClass();
        duration.withEndAction(new Runnable() { // from class: cn.u3
            @Override // java.lang.Runnable
            public final void run() {
                C2423n4.m10136J(this.f11644a, hVar, i10);
            }
        });
        duration.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public static void m10131F(C2423n4 c2423n4) {
        try {
            if (((AbstractC1863q5) c2423n4.m8331l()).f8632F.getVisibility() == 0) {
                ((AbstractC1863q5) c2423n4.m8331l()).f8632F.m69636i();
                C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("开始循环播放幻灯片预览", new Object[0]);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80955c(e10, "延迟播放幻灯片失败", new Object[0]);
            c2423n4.m10126C0();
            PopTip.show(c2423n4.getString(R.string.badge_error_video_play)).iconError();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F0 */
    private final void m10132F0(final C2427o0.h hVar) {
        ((AbstractC1863q5) m8331l()).f8631E.setOnClickListener(new View.OnClickListener() { // from class: cn.m4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2423n4.m10168s(hVar, this, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    public static void m10133G(final C2423n4 c2423n4, final MediaPlayer mediaPlayer) {
        C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("幻灯片播放完成，准备重新循环播放", new Object[0]);
        ((AbstractC1863q5) c2423n4.m8331l()).f8632F.postDelayed(new Runnable() { // from class: cn.c4
            @Override // java.lang.Runnable
            public final void run() {
                C2423n4.m10180z(this.f10709a, mediaPlayer);
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: H */
    public static C20221e0 m10134H(C19275e.a aVar) throws IllegalAccessException {
        ImageView imageView;
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1759i8 abstractC1759i8 = null;
        AbstractC1919u9 abstractC1919u9 = null;
        if (itemViewType == R.layout.item_head_badge) {
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1919u9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1919u9)) {
                        objInvoke = null;
                    }
                    AbstractC1919u9 abstractC1919u10 = (AbstractC1919u9) objInvoke;
                    aVar.m93086o(abstractC1919u10);
                    abstractC1919u9 = abstractC1919u10;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1919u9 = (AbstractC1919u9) (interfaceC18964aM93084m instanceof AbstractC1919u9 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1919u9 != null && (imageView = abstractC1919u9.f8868A) != null) {
                C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(Integer.valueOf(R.drawable.ic_image_placeholder)), imageView).m8039a());
            }
        } else if (itemViewType == R.layout.item_badge_history) {
            C16505e c16505e = (C16505e) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1759i8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1759i8)) {
                        objInvoke2 = null;
                    }
                    AbstractC1759i8 abstractC1759i9 = (AbstractC1759i8) objInvoke2;
                    aVar.m93086o(abstractC1759i9);
                    abstractC1759i8 = abstractC1759i9;
                } catch (InvocationTargetException unused2) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                abstractC1759i8 = (AbstractC1759i8) (interfaceC18964aM93084m2 instanceof AbstractC1759i8 ? interfaceC18964aM93084m2 : null);
            }
            if (abstractC1759i8 != null) {
                ImageView imageView2 = abstractC1759i8.f8155C;
                imageView2.getClass();
                String strM82959d = c16505e.m82959d();
                InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView2.getContext());
                C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView2.getContext()).m8040b(strM82959d), imageView2);
                if (c16505e.m82958c() == 2) {
                    C14177a.m74607f(aVarM8114r, 1000L);
                }
                C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
                C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
                C1527h.m8096i(aVarM8114r, new C13290a());
                interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: I */
    public static void m10135I(C2423n4 c2423n4, View view) {
        c2423n4.m10195s0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public static void m10136J(C2423n4 c2423n4, C2427o0.h hVar, int i10) {
        if (!c2423n4.isAdded() || c2423n4.getContext() == null || c2423n4.f7346e == 0) {
            C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80959n("Fragment已销毁，跳过按钮外观更新", new Object[0]);
            return;
        }
        try {
            int i11 = c.f11112d[hVar.ordinal()];
            if (i11 == 1) {
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setBackgroundResource(i10);
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setTextColor(C14715a.m76421b(c2423n4.requireContext(), android.R.color.white));
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setEnabled(true);
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setText(c2423n4.m10190g0());
            } else if (i11 == 2) {
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setBackgroundResource(R.drawable.gray_button_bg);
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setTextColor(C14715a.m76421b(c2423n4.requireContext(), R.color.gray_text));
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setEnabled(false);
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setText(c2423n4.m10188e0());
            } else {
                if (i11 != 3) {
                    throw new C20230l();
                }
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setBackgroundResource(i10);
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setTextColor(C14715a.m76421b(c2423n4.requireContext(), android.R.color.white));
                ((AbstractC1863q5) c2423n4.m8331l()).f8631E.setEnabled(true);
                ThemeButton themeButton = ((AbstractC1863q5) c2423n4.m8331l()).f8631E;
                String strM10172u0 = c2423n4.m10172u0(R.string.device_add);
                if (strM10172u0 == null) {
                    strM10172u0 = "";
                }
                themeButton.setText(strM10172u0);
            }
            ((AbstractC1863q5) c2423n4.m8331l()).f8631E.animate().alpha(1.0f).setDuration(150L).start();
        } catch (IllegalStateException e10) {
            C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80955c(e10, "动画回调中更新按钮外观失败，Fragment可能已销毁", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public final void m10137J0(int i10) {
        if (i10 > 0) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("转换进度: " + i10 + "%", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m10138K(C2423n4 c2423n4, List list) {
        list.getClass();
        if (list.isEmpty()) {
            PopTip.show(c2423n4.getString(R.string.badge_error_min_two_images)).iconError();
            return;
        }
        if (list.size() < 2) {
            PopTip.show(c2423n4.getString(R.string.badge_error_min_two_images)).iconError();
        } else if (list.size() <= 15) {
            c2423n4.m10192j0(list);
        } else {
            PopTip.show(c2423n4.getString(R.string.badge_error_max_images)).iconWarning();
            c2423n4.m10192j0(C20771a0.m97557w0(list, 15));
        }
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m10139M(C2423n4 c2423n4) {
        c2423n4.m10187c0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q0 */
    public final void m10144Q0(String str) {
        if (str == null || str.length() == 0) {
            m10126C0();
            return;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8332m()).mo80953a("更新幻灯片预览显示: " + str, new Object[0]);
        try {
            File file = new File(str);
            if (!file.exists()) {
                aVar.m80962q(m8332m()).mo80959n("MP4文件不存在: " + str, new Object[0]);
                m10126C0();
                PopTip.show(getString(R.string.badge_error_video_not_exist)).iconError();
                return;
            }
            Uri uriFromFile = Uri.fromFile(file);
            aVar.m80962q(m8332m()).mo80953a("准备播放幻灯片预览: " + uriFromFile, new Object[0]);
            ((AbstractC1863q5) m8331l()).f8632F.setVideoURI(uriFromFile);
            m10128D0();
            ((AbstractC1863q5) m8331l()).f8632F.postDelayed(new Runnable() { // from class: cn.l4
                @Override // java.lang.Runnable
                public final void run() {
                    C2423n4.m10131F(this.f11087a);
                }
            }, 150L);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "播放幻灯片预览失败", new Object[0]);
            m10126C0();
            PopTip.show(getString(R.string.badge_error_video_play)).iconError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S0 */
    public final void m10147S0(C2427o0.g gVar) {
        InterfaceC2041k0<C2427o0.i> interfaceC2041k0M10257q0;
        C2427o0 c2427o0 = this.f11104j;
        boolean z10 = ((c2427o0 == null || (interfaceC2041k0M10257q0 = c2427o0.m10257q0()) == null) ? null : interfaceC2041k0M10257q0.getValue()) == C2427o0.i.MULTI;
        int i10 = c.f11110b[gVar.ordinal()];
        if (i10 == 1) {
            if (this.f11105k) {
                ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_sync));
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(m10189f0().m10635z0().getValue().booleanValue());
                return;
            } else {
                ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_sync));
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
                return;
            }
        }
        if (i10 == 2) {
            if (this.f11105k) {
                ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_syncing));
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(false);
                return;
            } else {
                ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.device_add));
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
                return;
            }
        }
        if (i10 == 3) {
            if (!this.f11105k) {
                ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.device_add));
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
                return;
            }
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_push_success));
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(m10189f0().m10635z0().getValue().booleanValue());
            if (z10) {
                PopTip.show(getString(R.string.badge_success_sync)).iconSuccess();
                return;
            }
            return;
        }
        if (i10 != 4) {
            C16666h.m83504a();
            return;
        }
        if (!this.f11105k) {
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.device_add));
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
            return;
        }
        ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_push_failed));
        ((AbstractC1863q5) m8331l()).f8631E.setEnabled(m10189f0().m10635z0().getValue().booleanValue());
        if (z10) {
            PopTip.show(getString(R.string.badge_error_sync_failed)).iconError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T0 */
    public final void m10149T0(boolean z10, boolean z11) {
        if (!this.f11105k) {
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.device_add));
            return;
        }
        ((AbstractC1863q5) m8331l()).f8631E.setEnabled(!z10 && z11);
        if (z10) {
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_syncing));
        } else if (z11) {
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_sync));
        } else {
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_select_min_images));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U0 */
    public final void m10151U0(AbstractC0359d abstractC0359d) {
        String value;
        InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0;
        C2427o0 c2427o0 = this.f11104j;
        if (((c2427o0 == null || (interfaceC2041k0M10251k0 = c2427o0.m10251k0()) == null) ? null : interfaceC2041k0M10251k0.getValue()) == C2427o0.c.FETCHING) {
            return;
        }
        if (!(abstractC0359d instanceof AbstractC0359d.a)) {
            if (!(abstractC0359d instanceof AbstractC0359d.b) && !(abstractC0359d instanceof AbstractC0359d.c)) {
                C16666h.m83504a();
                return;
            }
            String strM10172u0 = m10172u0(R.string.device_add);
            if (strM10172u0 != null) {
                ((AbstractC1863q5) m8331l()).f8631E.setText(strM10172u0);
            }
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("设备未连接，切换到添加设备模式", new Object[0]);
            return;
        }
        String value2 = m10189f0().m10634y0().getValue();
        if ((value2 == null || value2.length() == 0) && (value = m10189f0().m10633x0().getValue()) != null) {
            value.length();
        }
        String strM10172u1 = m10172u0(R.string.badge_sync);
        if (strM10172u1 != null) {
            ((AbstractC1863q5) m8331l()).f8631E.setText(strM10172u1);
        }
        ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("设备已连接，使用正常同步功能", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V0 */
    public final void m10153V0(C2427o0.c cVar) {
        int i10 = c.f11111c[cVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(false);
                C15836a.f84054a.m80962q(m8332m()).mo80953a("正在获取设备信息，按钮禁用", new Object[0]);
                return;
            }
            if (i10 == 3) {
                m10170t0();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("设备信息获取成功，按钮恢复", new Object[0]);
            } else if (i10 == 4) {
                m10170t0();
                C15836a.f84054a.m80962q(m8332m()).mo80959n("设备信息获取失败", new Object[0]);
            } else if (i10 != 5) {
                C16666h.m83504a();
            } else {
                m10170t0();
                C15836a.f84054a.m80962q(m8332m()).mo80959n("设备信息获取超时", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    private final String m10160d0(Uri uri) {
        String string;
        int columnIndex;
        try {
            Cursor cursorQuery = requireContext().getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return "unknown.jpg";
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (!cursor2.moveToFirst() || (columnIndex = cursor2.getColumnIndex("_display_name")) < 0 || (string = cursor2.getString(columnIndex)) == null) {
                    string = "unknown.jpg";
                }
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
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取文件名失败", new Object[0]);
            return "unknown.jpg";
        }
    }

    /* JADX INFO: renamed from: i0 */
    private final void m10161i0() {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        String strM10172u0 = m10172u0(R.string.badge_error_device_not_connected);
        if (strM10172u0 == null) {
            strM10172u0 = "";
        }
        PopTip.show(strM10172u0).iconWarning();
    }

    /* JADX INFO: renamed from: k0 */
    private final void m10162k0() {
        String value;
        C2427o0 c2427o0 = this.f11104j;
        if (c2427o0 == null) {
            return;
        }
        boolean zBooleanValue = m10189f0().m10635z0().getValue().booleanValue();
        String value2 = m10189f0().m10634y0().getValue();
        boolean z10 = ((value2 == null || value2.length() == 0) && ((value = m10189f0().m10633x0().getValue()) == null || value.length() == 0)) ? false : true;
        if (!zBooleanValue && !z10) {
            String strM10172u0 = m10172u0(R.string.badge_select_image);
            PopTip.show(strM10172u0 != null ? strM10172u0 : "").iconError();
            C15836a.f84054a.m80962q(m8332m()).mo80959n("多图同步失败：hasImages=" + zBooleanValue + ", hasConvertedFile=" + z10, new Object[0]);
            return;
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("开始多图同步：hasImages=" + zBooleanValue + ", hasConvertedFile=" + z10, new Object[0]);
        String value3 = m10189f0().m10634y0().getValue();
        if (value3 == null || value3.length() == 0) {
            m10182B0();
            return;
        }
        String value4 = m10189f0().m10633x0().getValue();
        String str = value4 != null ? value4 : "";
        c2427o0.m10241D0(2, value3, str.length() > 0 ? str : value3);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new e(c2427o0, str, value3, null), 3, null);
    }

    /* JADX INFO: renamed from: l0 */
    private final void m10163l0() {
        C2427o0 c2427o0 = this.f11104j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            m10167r0();
        } else if ((value instanceof AbstractC0359d.b) || (value instanceof AbstractC0359d.c)) {
            m10166q0();
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: n0 */
    private final void m10164n0() {
        try {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof C2434p) {
                this.f11104j = ((C2434p) parentFragment).m10432Q();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel获取成功", new Object[0]);
                return;
            }
            C15836a.f84054a.m80962q(m8332m()).mo80954b("parentFragment不是BadgeFragment类型: " + (parentFragment != null ? parentFragment.getClass().getSimpleName() : null), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取BadgeViewModel失败", new Object[0]);
            this.f11104j = null;
        }
    }

    /* JADX INFO: renamed from: o0 */
    private final boolean m10165o0(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            try {
                mediaPlayer.getCurrentPosition();
                return true;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(m8332m()).mo80960o(e10, "MediaPlayer状态检查失败", new Object[0]);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    private final void m10166q0() {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("跳转到设备连接页面", new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        String strM10172u0 = m10172u0(R.string.badge_error_device_not_connected);
        if (strM10172u0 == null) {
            strM10172u0 = "";
        }
        PopTip.show(strM10172u0).iconWarning();
    }

    /* JADX INFO: renamed from: r0 */
    private final void m10167r0() {
        C2427o0 c2427o0 = this.f11104j;
        if (c2427o0 == null) {
            return;
        }
        String value = m10189f0().m10633x0().getValue();
        int i10 = 0;
        if (value != null && value.length() != 0 && new File(value).exists()) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("发送AVI文件: " + value, new Object[0]);
            String value2 = m10189f0().m10634y0().getValue();
            c2427o0.m10241D0(2, value2 != null ? value2 : "", value);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new o(c2427o0, value, null), 3, null);
            return;
        }
        if (!m10189f0().m10635z0().getValue().booleanValue()) {
            String strM10172u0 = m10172u0(R.string.badge_select_min_images);
            PopTip.show(strM10172u0 != null ? strM10172u0 : "").iconError();
            return;
        }
        List<Uri> value3 = m10189f0().m10612B0().getValue();
        if (!(value3 instanceof Collection) || !value3.isEmpty()) {
            Iterator<T> it = value3.iterator();
            while (it.hasNext()) {
                if (((Uri) it.next()) != null && (i10 = i10 + 1) < 0) {
                    C20803r.m97733t();
                }
            }
        }
        if (i10 >= 2) {
            m10182B0();
            C20221e0 c20221e0 = C20221e0.f100007a;
        } else {
            String strM10172u1 = m10172u0(R.string.badge_select_min_images);
            PopTip.show(strM10172u1 != null ? strM10172u1 : "").iconError();
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m10168s(C2427o0.h hVar, C2423n4 c2423n4, View view) {
        int i10 = c.f11112d[hVar.ordinal()];
        if (i10 == 1) {
            c2423n4.m10162k0();
        } else if (i10 != 2) {
            if (i10 == 3) {
                c2423n4.m10161i0();
            } else {
                C16666h.m83504a();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m10169t(C2423n4 c2423n4, View view) {
        c2423n4.m10163l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t0 */
    private final void m10170t0() {
        C2427o0 c2427o0 = this.f11104j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
            ((AbstractC1863q5) m8331l()).f8631E.setText(m10191h0());
        } else {
            if (!(value instanceof AbstractC0359d.b) && !(value instanceof AbstractC0359d.c)) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
            String strM10172u0 = m10172u0(R.string.device_add);
            if (strM10172u0 != null) {
                ((AbstractC1863q5) m8331l()).f8631E.setText(strM10172u0);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m10171u(C16505e c16505e, int i10) {
        c16505e.getClass();
        return R.layout.item_badge_history;
    }

    /* JADX INFO: renamed from: u0 */
    private final String m10172u0(int i10) {
        if (!isAdded() || getContext() == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("Fragment未attached，无法获取字符串资源", new Object[0]);
            return null;
        }
        try {
            return getString(i10);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取字符串资源失败", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public static C20221e0 m10173v(C2423n4 c2423n4, C19275e.a aVar, int i10) {
        aVar.getClass();
        try {
            C16505e c16505e = (C16505e) aVar.m93082k();
            if (c16505e.m82959d().length() > 0) {
                File file = new File(c16505e.m82959d());
                if (file.exists()) {
                    ((AbstractC1863q5) c2423n4.m8331l()).f8632F.setVideoURI(Uri.fromFile(file));
                    c2423n4.m10128D0();
                    ((AbstractC1863q5) c2423n4.m8331l()).f8632F.m69636i();
                    C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("历史预览: " + c16505e.m82959d(), new Object[0]);
                } else {
                    String strM10172u0 = c2423n4.m10172u0(R.string.badge_error_file_not_exist);
                    if (strM10172u0 == null) {
                        strM10172u0 = "";
                    }
                    PopTip.show(strM10172u0).iconError();
                }
            }
            c2423n4.m10189f0().m10622L0(c16505e.m82959d(), c16505e.m82960e());
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80955c(e10, "选择历史失败", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final void m10174v0(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (!isAdded() || getContext() == null || this.f7346e == 0) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("Fragment状态不正确，跳过UI更新: " + str, new Object[0]);
            return;
        }
        try {
            interfaceC16556a.invoke();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "UI更新失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m10175w(C2423n4 c2423n4) {
        c2423n4.m10182B0();
    }

    /* JADX INFO: renamed from: x */
    public static void m10176x(C2423n4 c2423n4, MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(false);
        mediaPlayer.setVideoScalingMode(1);
        C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("幻灯片视频准备完成，使用手动循环播放模式", new Object[0]);
    }

    /* JADX INFO: renamed from: x0 */
    private final void m10177x0() {
        C2427o0 c2427o0 = this.f11104j;
        if (c2427o0 == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80954b("BadgeViewModel未初始化，跳过BadgeViewModel观察者设置", new Object[0]);
            return;
        }
        try {
            C20852i.m97865d(C1049q.m5330a(this), null, null, new p(c2427o0, this, null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new q(c2427o0, this, null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new r(c2427o0, this, null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new s(c2427o0, this, null), 3, null);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel观察者设置完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "设置BadgeViewModel观察者失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: y */
    public static boolean m10178y(C2423n4 c2423n4, MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80954b("VideoView播放错误: what=" + i10 + ", extra=" + i11, new Object[0]);
        c2423n4.m10126C0();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y0 */
    private final void m10179y0() {
        RecyclerView recyclerView = ((AbstractC1863q5) m8331l()).f8628B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.g4
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2423n4.m10124B(this.f10755a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView2 = ((AbstractC1863q5) m8331l()).f8628B;
        recyclerView2.getClass();
        C19275e.m93035o(C1571b.m8221f(recyclerView2), new b(), 0, false, 6, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new u(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static void m10180z(C2423n4 c2423n4, MediaPlayer mediaPlayer) {
        try {
            if (((AbstractC1863q5) c2423n4.m8331l()).f8632F.getVisibility() == 0) {
                if (!c2423n4.m10165o0(mediaPlayer)) {
                    C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80959n("MediaPlayer状态无效，无法重新播放", new Object[0]);
                    c2423n4.m10126C0();
                } else {
                    mediaPlayer.seekTo(0);
                    mediaPlayer.start();
                    C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80953a("幻灯片重新循环播放开始", new Object[0]);
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2423n4.m8332m()).mo80955c(e10, "重新播放幻灯片失败", new Object[0]);
            c2423n4.m10126C0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z0 */
    private final void m10181z0() {
        ((AbstractC1863q5) m8331l()).f8631E.setOnClickListener(new View.OnClickListener() { // from class: cn.i4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2423n4.m10169t(this.f10971a, view);
            }
        });
        ((AbstractC1863q5) m8331l()).f8632F.setOnClickListener(new View.OnClickListener() { // from class: cn.j4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2423n4.m10135I(this.f10982a, view);
            }
        });
        ((AbstractC1863q5) m8331l()).f8629C.setOnClickListener(new View.OnClickListener() { // from class: cn.k4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2423n4.m10122A(this.f11077a, view);
            }
        });
    }

    /* JADX INFO: renamed from: B0 */
    public final void m10182B0() {
        CustomDialog.show(new v(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N0 */
    public final void m10183N0(C2503x4.c cVar) {
        int i10 = c.f11109a[cVar.ordinal()];
        if (i10 == 1) {
            WaitDialog.dismiss();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("转换状态: 空闲", new Object[0]);
            return;
        }
        if (i10 == 2) {
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_converting));
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(false);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("转换状态: 进行中", new Object[0]);
        } else {
            if (i10 == 3) {
                ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_sync));
                ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
                C15836a.f84054a.m80962q(m8332m()).mo80953a("转换状态: 成功完成", new Object[0]);
                WaitDialog.dismiss();
                return;
            }
            if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1863q5) m8331l()).f8631E.setText(getString(R.string.badge_convert_failed));
            ((AbstractC1863q5) m8331l()).f8631E.setEnabled(true);
            C15836a.f84054a.m80962q(m8332m()).mo80954b("转换状态: 失败", new Object[0]);
            WaitDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m10184R0(int i10) {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("更新进度: " + i10 + "%", new Object[0]);
    }

    /* JADX INFO: renamed from: W0 */
    public void m10185W0(C2427o0.h hVar) {
        hVar.getClass();
        if (!isAdded() || this.f7346e == 0) {
            return;
        }
        m10130E0(hVar);
        m10132F0(hVar);
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m10186X0(Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = requireContext().getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return false;
            }
            try {
                C15836a.f84054a.m80962q(m8332m()).mo80953a("图片文件验证成功，可正常访问", new Object[0]);
                C15099c.m78093a(inputStreamOpenInputStream, null);
                return true;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(inputStreamOpenInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "图片文件验证失败", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m10187c0() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_IMAGES).request(new d());
    }

    /* JADX INFO: renamed from: e0 */
    public final String m10188e0() {
        C2427o0 c2427o0 = this.f11104j;
        if (c2427o0 == null) {
            String strM10172u0 = m10172u0(R.string.badge_sync);
            return strM10172u0 == null ? "" : strM10172u0;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            if (((AbstractC0359d.a) value).m1288d()) {
                String strM10172u1 = m10172u0(R.string.badge_connecting);
                return strM10172u1 == null ? "" : strM10172u1;
            }
            String strM10172u2 = m10172u0(R.string.badge_sync);
            return strM10172u2 == null ? "" : strM10172u2;
        }
        if (value instanceof AbstractC0359d.b) {
            String strM10172u3 = m10172u0(R.string.badge_sync);
            return strM10172u3 == null ? "" : strM10172u3;
        }
        String strM10172u4 = m10172u0(R.string.badge_sync);
        return strM10172u4 == null ? "" : strM10172u4;
    }

    /* JADX INFO: renamed from: f0 */
    public final C2503x4 m10189f0() {
        return (C2503x4) this.f11103i.getValue();
    }

    /* JADX INFO: renamed from: g0 */
    public final String m10190g0() {
        boolean zBooleanValue = m10189f0().m10635z0().getValue().booleanValue();
        String value = m10189f0().m10634y0().getValue();
        boolean z10 = value == null || value.length() == 0;
        if (zBooleanValue || !z10) {
            String strM10172u0 = m10172u0(R.string.badge_sync);
            return strM10172u0 == null ? "" : strM10172u0;
        }
        String strM10172u1 = m10172u0(R.string.badge_select_image);
        return strM10172u1 == null ? "" : strM10172u1;
    }

    /* JADX INFO: renamed from: h0 */
    public final String m10191h0() {
        String value;
        String value2 = m10189f0().m10634y0().getValue();
        if ((value2 == null || value2.length() == 0) && (value = m10189f0().m10633x0().getValue()) != null) {
            value.length();
        }
        String strM10172u0 = m10172u0(R.string.badge_sync);
        return strM10172u0 == null ? "" : strM10172u0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j0 */
    public final void m10192j0(List<? extends Uri> list) {
        try {
            m10189f0().m10628q0();
            ArrayList arrayList = new ArrayList();
            for (Uri uri : list) {
                if (m10186X0(uri)) {
                    String lowerCase = C19614g0.m93894Z0(m10160d0(uri), '.', "").toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (m10194p0(lowerCase)) {
                        arrayList.add(uri);
                    } else {
                        C15836a.f84054a.m80962q(m8332m()).mo80959n("不支持的图片格式: " + lowerCase, new Object[0]);
                        PopTip.show(getString(R.string.badge_error_image_format)).iconError();
                    }
                } else {
                    PopTip.show(getString(R.string.badge_error_image_access)).iconError();
                }
            }
            if (arrayList.isEmpty()) {
                PopTip.show(getString(R.string.badge_error_no_valid_images)).iconError();
                return;
            }
            if (arrayList.size() < 2) {
                PopTip.show(getString(R.string.badge_error_insufficient_images)).iconError();
                return;
            }
            C15836a.f84054a.m80962q(m8332m()).mo80953a("有效图片数量: " + arrayList.size() + "张，符合要求", new Object[0]);
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                m10189f0().m10623M0(i10, (Uri) obj);
                i10 = i11;
            }
            ((AbstractC1863q5) m8331l()).m4557s().postDelayed(new Runnable() { // from class: cn.d4
                @Override // java.lang.Runnable
                public final void run() {
                    C2423n4.m10175w(this.f10720a);
                }
            }, 300L);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("选中 " + arrayList.size() + " 张图片: " + arrayList, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "处理选中图片失败", new Object[0]);
            PopTip.show(getString(R.string.badge_error_selection_failed)).iconError();
        }
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_multi_image;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m10193m0(C2503x4.e eVar) {
        if (eVar instanceof C2503x4.e.g) {
            PopTip.show(((C2503x4.e.g) eVar).m10641a());
            return;
        }
        if (eVar instanceof C2503x4.e.f) {
            WaitDialog.dismiss();
            C2503x4.e.f fVar = (C2503x4.e.f) eVar;
            PopTip.show(fVar.m10640a()).iconError();
            C15836a.f84054a.m80962q(m8332m()).mo80954b("转换错误: " + fVar.m10640a(), new Object[0]);
            return;
        }
        if (C15526s.m79938b(eVar, C2503x4.e.c.f11727a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("多图选择成功", new Object[0]);
            return;
        }
        if (C15526s.m79938b(eVar, C2503x4.e.d.f11728a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("多图推送完成", new Object[0]);
            return;
        }
        if (C15526s.m79938b(eVar, C2503x4.e.C21493e.f11729a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("重置操作完成", new Object[0]);
            WaitDialog.dismiss();
        } else if (C15526s.m79938b(eVar, C2503x4.e.b.f11726a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("转换开始事件", new Object[0]);
        } else if (!C15526s.m79938b(eVar, C2503x4.e.a.f11725a)) {
            C16666h.m83504a();
        } else {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("转换完成事件", new Object[0]);
            WaitDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f7346e != 0) {
            ((AbstractC1863q5) m8331l()).f8631E.animate().cancel();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("已取消同步按钮的所有动画", new Object[0]);
        }
        try {
            if (((AbstractC1863q5) m8331l()).f8632F.m69633e()) {
                ((AbstractC1863q5) m8331l()).f8632F.m69634f();
            }
            ((AbstractC1863q5) m8331l()).f8632F.removeCallbacks(null);
            ((AbstractC1863q5) m8331l()).f8632F.m69637j();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("VideoView资源释放完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "释放VideoView资源时发生异常", new Object[0]);
        }
        try {
            WaitDialog.dismiss();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("清理WaitDialog完成", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e11, "清理WaitDialog时发生异常", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (((AbstractC1863q5) m8331l()).f8632F.getVisibility() == 0 && ((AbstractC1863q5) m8331l()).f8632F.m69633e()) {
            ((AbstractC1863q5) m8331l()).f8632F.m69634f();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment暂停时暂停幻灯片播放", new Object[0]);
        }
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new n(null), 3, null);
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        m10164n0();
        m10177x0();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m10181z0();
        m10123A0();
        m10179y0();
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m10194p0(String str) {
        return C20803r.m97728o("jpg", "jpeg", "png", "webp", "bmp").contains(str);
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new g(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new h(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new i(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new j(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new k(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new l(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new m(null), 3, null);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m10195s0() {
        if (C21295i.f103124a.m99219e()) {
            m10196w0();
        } else if (XXPermissions.isGrantedPermissions(requireContext(), Permission.READ_MEDIA_IMAGES)) {
            m10196w0();
        } else {
            C21306n0.m99305b(C21306n0.f103217a, this, C21306n0.a.MULTI_IMAGE, new InterfaceC16556a() { // from class: cn.b4
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2423n4.m10139M(this.f10579a);
                }
            }, null, 8, null);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m10196w0() {
        this.f11106l.m71989a("image/*");
    }

    /* JADX INFO: renamed from: cn.n4$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2423n4 m10197a() {
            return new C2423n4();
        }

        public a() {
        }
    }
}
