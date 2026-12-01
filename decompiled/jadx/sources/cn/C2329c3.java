package cn;

import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1759i8;
import bm.AbstractC1784k5;
import bm.AbstractC1919u9;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.p259uc.crashsdk.export.ExitType;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.RoundedVideoView;
import com.zijun.zrun.p266ui.view.ThemeButton;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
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
import p340g.C13800b;
import p363h7.C14177a;
import p402j1.C14715a;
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
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;
import p789zl.C21306n0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: cn.c3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2329c3 extends AbstractC1636e<AbstractC1784k5> {

    /* JADX INFO: renamed from: m */
    public static final a f10642m = new a(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f10643i;

    /* JADX INFO: renamed from: j */
    public C2427o0 f10644j;

    /* JADX INFO: renamed from: k */
    public boolean f10645k;

    /* JADX INFO: renamed from: l */
    public final AbstractC13451b<String> f10646l;

    /* JADX INFO: renamed from: cn.c3$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: cn.c3$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10647a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10648b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f10649c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f10650d;

        static {
            int[] iArr = new int[C2398k3.b.values().length];
            try {
                iArr[C2398k3.b.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2398k3.b.CONVERTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2398k3.b.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2398k3.b.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10647a = iArr;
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
            f10648b = iArr2;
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
            f10649c = iArr3;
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
            f10650d = iArr4;
        }
    }

    /* JADX INFO: renamed from: cn.c3$d */
    public static final class d implements OnPermissionCallback {
        public d() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            Toast.makeText(C2329c3.this.requireContext(), C2329c3.this.getString(R.string.badge_error_storage_permission), 0).show();
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C2329c3.this.m9901p0();
            }
        }
    }

    /* JADX INFO: renamed from: cn.c3$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$handleSyncAction$1", m71961f = "GifFragment.kt", m71962l = {712}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10652h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10653i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10654j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2427o0 c2427o0, String str, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10653i = c2427o0;
            this.f10654j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f10653i, this.f10654j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10652h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2427o0 c2427o0 = this.f10653i;
                String str = this.f10654j;
                this.f10652h = 1;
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

    /* JADX INFO: renamed from: cn.c3$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$observe$1", m71961f = "GifFragment.kt", m71962l = {64}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10655h;

        /* JADX INFO: renamed from: cn.c3$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10657a;

            public a(C2329c3 c2329c3) {
                this.f10657a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9906a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C2329c3 c2329c3 = this.f10657a;
                c2329c3.m9889B0(!c2329c3.m9893b0().m10097r0().getValue().booleanValue(), z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9906a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10655h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M10096q0 = C2329c3.this.m9893b0().m10096q0();
                a aVar = new a(C2329c3.this);
                this.f10655h = 1;
                if (interfaceC2041k0M10096q0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.c3$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$observe$2", m71961f = "GifFragment.kt", m71962l = {70}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10658h;

        /* JADX INFO: renamed from: cn.c3$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10660a;

            public a(C2329c3 c2329c3) {
                this.f10660a = c2329c3;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2398k3.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10660a.m9903y0(bVar);
                return C20221e0.f100007a;
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10658h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2398k3.b> interfaceC2041k0M10093n0 = C2329c3.this.m9893b0().m10093n0();
                a aVar = new a(C2329c3.this);
                this.f10658h = 1;
                if (interfaceC2041k0M10093n0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.c3$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$observe$3", m71961f = "GifFragment.kt", m71962l = {PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10661h;

        /* JADX INFO: renamed from: cn.c3$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10663a;

            public a(C2329c3 c2329c3) {
                this.f10663a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9908a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (i10 > 0) {
                    C15836a.f84054a.m80962q(this.f10663a.m8332m()).mo80953a("GIF转换进度: " + i10 + "%", new Object[0]);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9908a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10661h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M10092m0 = C2329c3.this.m9893b0().m10092m0();
                a aVar = new a(C2329c3.this);
                this.f10661h = 1;
                if (interfaceC2041k0M10092m0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.c3$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$observe$4", m71961f = "GifFragment.kt", m71962l = {PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10664h;

        /* JADX INFO: renamed from: cn.c3$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10666a;

            public a(C2329c3 c2329c3) {
                this.f10666a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9909a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C2329c3 c2329c3 = this.f10666a;
                c2329c3.m9889B0(z10, c2329c3.m9893b0().m10096q0().getValue().booleanValue());
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9909a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10664h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M10097r0 = C2329c3.this.m9893b0().m10097r0();
                a aVar = new a(C2329c3.this);
                this.f10664h = 1;
                if (interfaceC2041k0M10097r0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.c3$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$observe$5", m71961f = "GifFragment.kt", m71962l = {90}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10667h;

        /* JADX INFO: renamed from: cn.c3$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10669a;

            public a(C2329c3 c2329c3) {
                this.f10669a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9910a(C2329c3 c2329c3, C2398k3.c cVar) {
                c2329c3.m9897g0(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2398k3.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2329c3 c2329c3 = this.f10669a;
                c2329c3.m9872o0("handleUiEvent", new InterfaceC16556a() { // from class: cn.d3
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2329c3.j.a.m9910a(c2329c3, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10667h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2398k3.c> uiEvents = C2329c3.this.m9893b0().getUiEvents();
                a aVar = new a(C2329c3.this);
                this.f10667h = 1;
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

    /* JADX INFO: renamed from: cn.c3$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$observe$6", m71961f = "GifFragment.kt", m71962l = {ExitType.UNEXP_BACKGROUND_CRASH}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10670h;

        /* JADX INFO: renamed from: cn.c3$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10672a;

            public a(C2329c3 c2329c3) {
                this.f10672a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9912a(C2329c3 c2329c3, String str) {
                c2329c3.m9904z0(str);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2329c3 c2329c3 = this.f10672a;
                c2329c3.m9872o0("updateMp4VideoPreview", new InterfaceC16556a() { // from class: cn.e3
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2329c3.k.a.m9912a(c2329c3, str);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10670h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M10095p0 = C2329c3.this.m9893b0().m10095p0();
                a aVar = new a(C2329c3.this);
                this.f10670h = 1;
                if (interfaceC2041k0M10095p0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.c3$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$onResume$1", m71961f = "GifFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10673h;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: j */
        public static void m9914j(C2329c3 c2329c3) {
            if (((AbstractC1784k5) c2329c3.m8331l()).f8272F.getVisibility() == 0) {
                ((AbstractC1784k5) c2329c3.m8331l()).f8272F.m69636i();
            }
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f10673h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            String value = C2329c3.this.m9893b0().m10095p0().getValue();
            if (value != null && value.length() != 0) {
                try {
                    File file = new File(value);
                    if (file.exists()) {
                        ((AbstractC1784k5) C2329c3.this.m8331l()).f8272F.setVideoURI(Uri.fromFile(file));
                        C2329c3.this.m9882v0();
                        RoundedVideoView roundedVideoView = ((AbstractC1784k5) C2329c3.this.m8331l()).f8272F;
                        final C2329c3 c2329c3 = C2329c3.this;
                        roundedVideoView.postDelayed(new Runnable() { // from class: cn.f3
                            @Override // java.lang.Runnable
                            public final void run() {
                                C2329c3.l.m9914j(c2329c3);
                            }
                        }, 100L);
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(C2329c3.this.m8332m()).mo80955c(e10, "恢复GIF预览失败", new Object[0]);
                    C2329c3.this.m9880u0();
                }
            } else if (((AbstractC1784k5) C2329c3.this.m8331l()).f8272F.getVisibility() == 0 && !((AbstractC1784k5) C2329c3.this.m8331l()).f8272F.m69633e()) {
                try {
                    ((AbstractC1784k5) C2329c3.this.m8331l()).f8272F.m69636i();
                } catch (Exception unused) {
                    C2329c3.this.m9880u0();
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.c3$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$performNormalSync$1", m71961f = "GifFragment.kt", m71962l = {622}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10675h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10676i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10677j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C2427o0 c2427o0, String str, InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10676i = c2427o0;
            this.f10677j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new m(this.f10676i, this.f10677j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10675h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2427o0 c2427o0 = this.f10676i;
                String str = this.f10677j;
                this.f10675h = 1;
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

    /* JADX INFO: renamed from: cn.c3$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$setupBadgeObservers$1", m71961f = "GifFragment.kt", m71962l = {153}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10678h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10679i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2329c3 f10680j;

        /* JADX INFO: renamed from: cn.c3$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10681a;

            public a(C2329c3 c2329c3) {
                this.f10681a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9915a(C2329c3 c2329c3, C2427o0.g gVar) {
                c2329c3.m9888A0(gVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.g gVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2329c3 c2329c3 = this.f10681a;
                c2329c3.m9872o0("updatePushStateFromBadge", new InterfaceC16556a() { // from class: cn.g3
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2329c3.n.a.m9915a(c2329c3, gVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C2427o0 c2427o0, C2329c3 c2329c3, InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10679i = c2427o0;
            this.f10680j = c2329c3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new n(this.f10679i, this.f10680j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10678h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.g> interfaceC2041k0M10256p0 = this.f10679i.m10256p0();
                a aVar = new a(this.f10680j);
                this.f10678h = 1;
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

    /* JADX INFO: renamed from: cn.c3$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$setupBadgeObservers$2", m71961f = "GifFragment.kt", m71962l = {161}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10682h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10683i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2329c3 f10684j;

        /* JADX INFO: renamed from: cn.c3$o$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10685a;

            public a(C2329c3 c2329c3) {
                this.f10685a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9917a(C2329c3 c2329c3, AbstractC0359d abstractC0359d) {
                c2329c3.m9843C0(abstractC0359d);
                c2329c3.f10645k = abstractC0359d instanceof AbstractC0359d.a;
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2329c3 c2329c3 = this.f10685a;
                c2329c3.m9872o0("updateSyncButtonByDeviceState", new InterfaceC16556a() { // from class: cn.h3
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2329c3.o.a.m9917a(c2329c3, abstractC0359d);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C2427o0 c2427o0, C2329c3 c2329c3, InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10683i = c2427o0;
            this.f10684j = c2329c3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new o(this.f10683i, this.f10684j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10682h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M10254n0 = this.f10683i.m10254n0();
                a aVar = new a(this.f10684j);
                this.f10682h = 1;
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

    /* JADX INFO: renamed from: cn.c3$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$setupBadgeObservers$3", m71961f = "GifFragment.kt", m71962l = {170}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10686h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10687i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2329c3 f10688j;

        /* JADX INFO: renamed from: cn.c3$p$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10689a;

            public a(C2329c3 c2329c3) {
                this.f10689a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9919a(C2329c3 c2329c3, C2427o0.c cVar) {
                c2329c3.m9845D0(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2329c3 c2329c3 = this.f10689a;
                c2329c3.m9872o0("updateSyncButtonForFetchState", new InterfaceC16556a() { // from class: cn.i3
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2329c3.p.a.m9919a(c2329c3, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C2427o0 c2427o0, C2329c3 c2329c3, InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10687i = c2427o0;
            this.f10688j = c2329c3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new p(this.f10687i, this.f10688j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10686h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0 = this.f10687i.m10251k0();
                a aVar = new a(this.f10688j);
                this.f10686h = 1;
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

    /* JADX INFO: renamed from: cn.c3$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$setupBadgeObservers$4", m71961f = "GifFragment.kt", m71962l = {176}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10690h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10691i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2329c3 f10692j;

        /* JADX INFO: renamed from: cn.c3$q$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10693a;

            public a(C2329c3 c2329c3) {
                this.f10693a = c2329c3;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9921a(C2329c3 c2329c3, C2427o0.h hVar) {
                c2329c3.m9890E0(hVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.h hVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2329c3 c2329c3 = this.f10693a;
                c2329c3.m9872o0("updateSyncButtonState", new InterfaceC16556a() { // from class: cn.j3
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2329c3.q.a.m9921a(c2329c3, hVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C2427o0 c2427o0, C2329c3 c2329c3, InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10691i = c2427o0;
            this.f10692j = c2329c3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new q(this.f10691i, this.f10692j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10690h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.h> interfaceC2041k0M10258r0 = this.f10691i.m10258r0();
                a aVar = new a(this.f10692j);
                this.f10690h = 1;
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

    /* JADX INFO: renamed from: cn.c3$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$setupHistoryList$1$5$1", m71961f = "GifFragment.kt", m71962l = {486}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f10694h;

        /* JADX INFO: renamed from: i */
        public int f10695i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f10696j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C19275e.a f10697k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C2329c3 f10698l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C19275e.a aVar, C2329c3 c2329c3, InterfaceC2014e<? super r> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10697k = aVar;
            this.f10698l = c2329c3;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            r rVar = new r(this.f10697k, this.f10698l, interfaceC2014e);
            rVar.f10696j = obj;
            return rVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f10696j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10695i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C16505e c16505e = (C16505e) this.f10697k.m93082k();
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
                    this.f10696j = C13441l.m71974a(interfaceC20877n0);
                    this.f10694h = C13441l.m71974a(c16505e);
                    this.f10695i = 1;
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
                C15836a.f84054a.m80962q(this.f10698l.m8332m()).mo80955c(e10, "删除历史失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.c3$s */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.GifFragment$setupHistoryList$2", m71961f = "GifFragment.kt", m71962l = {501}, m71963m = "invokeSuspend")
    public static final class s extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10699h;

        /* JADX INFO: renamed from: cn.c3$s$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2329c3 f10701a;

            public a(C2329c3 c2329c3) {
                this.f10701a = c2329c3;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16505e> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = ((AbstractC1784k5) this.f10701a.m8331l()).f8268B;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, list);
                return C20221e0.f100007a;
            }
        }

        public s(InterfaceC2014e<? super s> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2329c3.this.new s(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10699h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16505e>> historyList = C2329c3.this.m9893b0().getHistoryList();
                a aVar = new a(C2329c3.this);
                this.f10699h = 1;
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

    /* JADX INFO: renamed from: cn.c3$t */
    public static final class t extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f10702f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Fragment fragment) {
            super(0);
            this.f10702f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f10702f;
        }
    }

    /* JADX INFO: renamed from: cn.c3$u */
    public static final class u extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f10703f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f10703f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f10703f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.c3$v */
    public static final class v extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f10704f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f10704f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f10704f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.c3$w */
    public static final class w extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f10705f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f10706g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f10705f = interfaceC16556a;
            this.f10706g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f10705f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f10706g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: cn.c3$x */
    public static final class x extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f10707f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f10708g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f10707f = fragment;
            this.f10708g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f10708g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f10707f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C2329c3() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new u(new t(this)));
        this.f10643i = C1004v0.m5166b(this, C15512k0.m79893b(C2398k3.class), new v(interfaceC20227iM95604b), new w(null, interfaceC20227iM95604b), new x(this, interfaceC20227iM95604b));
        AbstractC13451b<String> abstractC13451bRegisterForActivityResult = registerForActivityResult(new C13800b(), new InterfaceC13450a() { // from class: cn.w2
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2329c3.m9881v(this.f11672a, (Uri) obj);
            }
        });
        abstractC13451bRegisterForActivityResult.getClass();
        this.f10646l = abstractC13451bRegisterForActivityResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public static void m9840A(C2329c3 c2329c3, MediaPlayer mediaPlayer) {
        try {
            if (((AbstractC1784k5) c2329c3.m8331l()).f8272F.getVisibility() == 0 && c2329c3.m9898i0(mediaPlayer)) {
                mediaPlayer.seekTo(0);
                mediaPlayer.start();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2329c3.m8332m()).mo80955c(e10, "重新播放GIF预览失败", new Object[0]);
            c2329c3.m9880u0();
        }
    }

    /* JADX INFO: renamed from: B */
    public static C20221e0 m9841B(C2329c3 c2329c3) {
        c2329c3.m9892Z();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: C */
    public static C20221e0 m9842C(C19275e.a aVar) throws IllegalAccessException {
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
                C14177a.m74607f(aVarM8114r, 1000L);
                C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
                C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
                C1527h.m8096i(aVarM8114r, new C13290a());
                interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C0 */
    public final void m9843C0(AbstractC0359d abstractC0359d) {
        InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0;
        C2427o0 c2427o0 = this.f10644j;
        if (((c2427o0 == null || (interfaceC2041k0M10251k0 = c2427o0.m10251k0()) == null) ? null : interfaceC2041k0M10251k0.getValue()) == C2427o0.c.FETCHING) {
            return;
        }
        if (abstractC0359d instanceof AbstractC0359d.a) {
            String strM9871n0 = m9871n0(R.string.badge_sync);
            if (strM9871n0 != null) {
                ((AbstractC1784k5) m8331l()).f8271E.setText(strM9871n0);
            }
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
            return;
        }
        if (!(abstractC0359d instanceof AbstractC0359d.b) && !(abstractC0359d instanceof AbstractC0359d.c)) {
            C16666h.m83504a();
            return;
        }
        String strM9871n1 = m9871n0(R.string.device_add);
        if (strM9871n1 != null) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(strM9871n1);
        }
        ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
    }

    /* JADX INFO: renamed from: D */
    public static void m9844D(C2329c3 c2329c3, View view) {
        c2329c3.m9900l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D0 */
    public final void m9845D0(C2427o0.c cVar) {
        int i10 = c.f10649c[cVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                ((AbstractC1784k5) m8331l()).f8271E.setEnabled(false);
                return;
            }
            if (i10 == 3) {
                m9870m0();
                return;
            }
            if (i10 == 4) {
                m9870m0();
                String strM9871n0 = m9871n0(R.string.badge_error_fetch_device_info);
                PopTip.show(strM9871n0 != null ? strM9871n0 : "").iconError();
            } else {
                if (i10 != 5) {
                    C16666h.m83504a();
                    return;
                }
                m9870m0();
                String strM9871n1 = m9871n0(R.string.badge_error_fetch_timeout);
                PopTip.show(strM9871n1 != null ? strM9871n1 : "").iconWarning();
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static boolean m9846E(C2329c3 c2329c3, MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q(c2329c3.m8332m()).mo80954b("VideoView播放错误: what=" + i10 + ", extra=" + i11, new Object[0]);
        c2329c3.m9880u0();
        return true;
    }

    /* JADX INFO: renamed from: F */
    public static int m9847F(C16505e c16505e, int i10) {
        c16505e.getClass();
        return R.layout.item_badge_history;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    public static void m9848G(final C2329c3 c2329c3, final MediaPlayer mediaPlayer) {
        ((AbstractC1784k5) c2329c3.m8331l()).f8272F.postDelayed(new Runnable() { // from class: cn.s2
            @Override // java.lang.Runnable
            public final void run() {
                C2329c3.m9840A(this.f11508a, mediaPlayer);
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: H */
    public static C20221e0 m9849H(final C2329c3 c2329c3, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.l2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2329c3.m9883w((C2329c3.b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: cn.m2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2329c3.m9847F((C16505e) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16505e.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.n2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2329c3.m9842C((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.badge_item, new InterfaceC16571p() { // from class: cn.o2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2329c3.m9887z(this.f11412a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.delete_iv, new InterfaceC16571p() { // from class: cn.p2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2329c3.m9875s(this.f11479a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.videoSelectionArea, new InterfaceC16571p() { // from class: cn.q2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2329c3.m9886y(this.f11489a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: I */
    public static void m9850I(C2329c3 c2329c3, View view) {
        c2329c3.m9900l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public static void m9851J(C2329c3 c2329c3) {
        try {
            if (((AbstractC1784k5) c2329c3.m8331l()).f8272F.getVisibility() == 0) {
                ((AbstractC1784k5) c2329c3.m8331l()).f8272F.m69636i();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2329c3.m8332m()).mo80955c(e10, "延迟播放GIF预览失败", new Object[0]);
            c2329c3.m9880u0();
            PopTip.show(c2329c3.getString(R.string.badge_error_video_play)).iconError();
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m9852K(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(false);
        mediaPlayer.setVideoScalingMode(1);
    }

    /* JADX INFO: renamed from: a0 */
    private final String m9866a0(Uri uri) {
        String string;
        int columnIndex;
        try {
            Cursor cursorQuery = requireContext().getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    if (!cursor2.moveToFirst() || (columnIndex = cursor2.getColumnIndex("_display_name")) < 0 || (string = cursor2.getString(columnIndex)) == null) {
                        string = "unknown.gif";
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
            }
        } catch (Exception unused) {
        }
        return "unknown.gif";
    }

    /* JADX INFO: renamed from: f0 */
    private final void m9867f0() {
        C2427o0 c2427o0 = this.f10644j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            m9899k0();
        } else if ((value instanceof AbstractC0359d.b) || (value instanceof AbstractC0359d.c)) {
            m9869j0();
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: h0 */
    private final void m9868h0() {
        try {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof C2434p) {
                this.f10644j = ((C2434p) parentFragment).m10432Q();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel获取成功", new Object[0]);
                return;
            }
            C15836a.f84054a.m80962q(m8332m()).mo80954b("parentFragment不是BadgeFragment类型: " + (parentFragment != null ? parentFragment.getClass().getSimpleName() : null), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取BadgeViewModel失败", new Object[0]);
            this.f10644j = null;
        }
    }

    /* JADX INFO: renamed from: j0 */
    private final void m9869j0() {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        String strM9871n0 = m9871n0(R.string.badge_error_device_not_connected);
        if (strM9871n0 == null) {
            strM9871n0 = "";
        }
        PopTip.show(strM9871n0).iconWarning();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m0 */
    private final void m9870m0() {
        C2427o0 c2427o0 = this.f10644j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
            ThemeButton themeButton = ((AbstractC1784k5) m8331l()).f8271E;
            String strM9871n0 = m9871n0(R.string.badge_sync);
            if (strM9871n0 == null) {
                strM9871n0 = "";
            }
            themeButton.setText(strM9871n0);
            return;
        }
        if (!(value instanceof AbstractC0359d.b) && !(value instanceof AbstractC0359d.c)) {
            C16666h.m83504a();
            return;
        }
        ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
        String strM9871n1 = m9871n0(R.string.device_add);
        if (strM9871n1 != null) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(strM9871n1);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private final String m9871n0(int i10) {
        if (!isAdded() || getContext() == null) {
            return null;
        }
        try {
            return getString(i10);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取字符串资源失败", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final void m9872o0(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (!isAdded() || getContext() == null || this.f7346e == 0) {
            return;
        }
        try {
            interfaceC16556a.invoke();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "UI更新失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: q0 */
    private final void m9873q0() {
        C2427o0 c2427o0 = this.f10644j;
        if (c2427o0 == null) {
            return;
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new n(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new o(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new p(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new q(c2427o0, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    private final void m9874r0() {
        RecyclerView recyclerView = ((AbstractC1784k5) m8331l()).f8268B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.j2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2329c3.m9849H(this.f10979a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView2 = ((AbstractC1784k5) m8331l()).f8268B;
        recyclerView2.getClass();
        C19275e.m93035o(C1571b.m8221f(recyclerView2), new b(), 0, false, 6, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new s(null), 3, null);
    }

    /* JADX INFO: renamed from: s */
    public static C20221e0 m9875s(C2329c3 c2329c3, C19275e.a aVar, int i10) {
        aVar.getClass();
        C20852i.m97865d(C1049q.m5330a(c2329c3), null, null, new r(aVar, c2329c3, null), 3, null);
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s0 */
    private final void m9876s0() {
        ((AbstractC1784k5) m8331l()).f8271E.setOnClickListener(new View.OnClickListener() { // from class: cn.x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2329c3.m9877t(this.f11680a, view);
            }
        });
        ((AbstractC1784k5) m8331l()).f8272F.setOnClickListener(new View.OnClickListener() { // from class: cn.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2329c3.m9850I(this.f11866a, view);
            }
        });
        ((AbstractC1784k5) m8331l()).f8269C.setOnClickListener(new View.OnClickListener() { // from class: cn.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2329c3.m9844D(this.f11873a, view);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m9877t(C2329c3 c2329c3, View view) {
        c2329c3.m9867f0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t0 */
    private final void m9878t0() {
        ((AbstractC1784k5) m8331l()).f8272F.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: cn.t2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C2329c3.m9852K(mediaPlayer);
            }
        });
        ((AbstractC1784k5) m8331l()).f8272F.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: cn.u2
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return C2329c3.m9846E(this.f11643a, mediaPlayer, i10, i11);
            }
        });
        ((AbstractC1784k5) m8331l()).f8272F.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: cn.v2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C2329c3.m9848G(this.f11658a, mediaPlayer);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static void m9879u(C2329c3 c2329c3, C2427o0.h hVar, int i10) {
        if (!c2329c3.isAdded() || c2329c3.getContext() == null || c2329c3.f7346e == 0) {
            return;
        }
        try {
            int i11 = c.f10650d[hVar.ordinal()];
            if (i11 == 1) {
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setBackgroundResource(i10);
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setTextColor(C14715a.m76421b(c2329c3.requireContext(), android.R.color.white));
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setEnabled(true);
                ThemeButton themeButton = ((AbstractC1784k5) c2329c3.m8331l()).f8271E;
                String strM9871n0 = c2329c3.m9871n0(R.string.badge_sync);
                themeButton.setText(strM9871n0 != null ? strM9871n0 : "");
            } else if (i11 == 2) {
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setBackgroundResource(R.drawable.gray_button_bg);
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setTextColor(C14715a.m76421b(c2329c3.requireContext(), R.color.gray_text));
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setEnabled(false);
                ThemeButton themeButton2 = ((AbstractC1784k5) c2329c3.m8331l()).f8271E;
                String strM9871n1 = c2329c3.m9871n0(R.string.badge_sync);
                themeButton2.setText(strM9871n1 != null ? strM9871n1 : "");
            } else {
                if (i11 != 3) {
                    throw new C20230l();
                }
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setBackgroundResource(i10);
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setTextColor(C14715a.m76421b(c2329c3.requireContext(), android.R.color.white));
                ((AbstractC1784k5) c2329c3.m8331l()).f8271E.setEnabled(true);
                ThemeButton themeButton3 = ((AbstractC1784k5) c2329c3.m8331l()).f8271E;
                String strM9871n2 = c2329c3.m9871n0(R.string.device_add);
                themeButton3.setText(strM9871n2 != null ? strM9871n2 : "");
            }
            ((AbstractC1784k5) c2329c3.m8331l()).f8271E.animate().alpha(1.0f).setDuration(150L).start();
        } catch (IllegalStateException e10) {
            C15836a.f84054a.m80962q(c2329c3.m8332m()).mo80955c(e10, "动画回调中更新按钮外观失败", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u0 */
    public final void m9880u0() {
        ((AbstractC1784k5) m8331l()).f8272F.setVisibility(8);
    }

    /* JADX INFO: renamed from: v */
    public static void m9881v(C2329c3 c2329c3, Uri uri) {
        if (uri != null) {
            c2329c3.m9895d0(uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v0 */
    public final void m9882v0() {
        ((AbstractC1784k5) m8331l()).f8272F.setVisibility(0);
    }

    /* JADX INFO: renamed from: w */
    public static int m9883w(b bVar, int i10) {
        bVar.getClass();
        return R.layout.item_head_badge;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w0 */
    private final void m9884w0(final C2427o0.h hVar) {
        final int i10 = R.drawable.button_gradient_bg;
        ViewPropertyAnimator duration = ((AbstractC1784k5) m8331l()).f8271E.animate().alpha(0.3f).setDuration(150L);
        duration.getClass();
        duration.withEndAction(new Runnable() { // from class: cn.b3
            @Override // java.lang.Runnable
            public final void run() {
                C2329c3.m9879u(this.f10576a, hVar, i10);
            }
        });
        duration.start();
    }

    /* JADX INFO: renamed from: x */
    public static void m9885x(C2427o0.h hVar, C2329c3 c2329c3, View view) {
        int i10 = c.f10650d[hVar.ordinal()];
        if (i10 == 1) {
            c2329c3.m9896e0();
        } else if (i10 != 2) {
            if (i10 == 3) {
                c2329c3.m9894c0();
            } else {
                C16666h.m83504a();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m9886y(C2329c3 c2329c3, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2329c3.m9900l0();
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static C20221e0 m9887z(C2329c3 c2329c3, C19275e.a aVar, int i10) {
        aVar.getClass();
        try {
            C16505e c16505e = (C16505e) aVar.m93082k();
            if (c16505e.m82959d().length() > 0) {
                File file = new File(c16505e.m82959d());
                if (file.exists()) {
                    ((AbstractC1784k5) c2329c3.m8331l()).f8272F.setVideoURI(Uri.fromFile(file));
                    c2329c3.m9882v0();
                    ((AbstractC1784k5) c2329c3.m8331l()).f8272F.m69636i();
                } else {
                    String strM9871n0 = c2329c3.m9871n0(R.string.badge_error_file_not_exist);
                    if (strM9871n0 == null) {
                        strM9871n0 = "";
                    }
                    PopTip.show(strM9871n0).iconError();
                }
            }
            c2329c3.m9893b0().m10099t0(c16505e.m82959d(), c16505e.m82960e());
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2329c3.m8332m()).mo80955c(e10, "选择历史失败", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A0 */
    public final void m9888A0(C2427o0.g gVar) {
        InterfaceC2041k0<C2427o0.i> interfaceC2041k0M10257q0;
        C2427o0 c2427o0 = this.f10644j;
        boolean z10 = ((c2427o0 == null || (interfaceC2041k0M10257q0 = c2427o0.m10257q0()) == null) ? null : interfaceC2041k0M10257q0.getValue()) == C2427o0.i.GIF;
        int i10 = c.f10648b[gVar.ordinal()];
        if (i10 == 1) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_sync));
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(m9893b0().m10096q0().getValue().booleanValue());
            return;
        }
        if (i10 == 2) {
            if (this.f10645k) {
                ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_syncing));
                ((AbstractC1784k5) m8331l()).f8271E.setEnabled(false);
                return;
            }
            return;
        }
        if (i10 == 3) {
            if (this.f10645k) {
                ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_push_success));
                ((AbstractC1784k5) m8331l()).f8271E.setEnabled(m9893b0().m10096q0().getValue().booleanValue());
                if (z10) {
                    PopTip.show(getString(R.string.badge_success_sync)).iconSuccess();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            C16666h.m83504a();
            return;
        }
        if (this.f10645k) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_push_failed));
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(m9893b0().m10096q0().getValue().booleanValue());
            if (z10) {
                PopTip.show(getString(R.string.badge_error_sync_failed)).iconError();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B0 */
    public final void m9889B0(boolean z10, boolean z11) {
        if (!this.f10645k) {
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.device_add));
            return;
        }
        ((AbstractC1784k5) m8331l()).f8271E.setEnabled(!z10 && z11);
        if (z10) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_syncing));
        } else if (z11) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_sync));
        } else {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_sync));
        }
    }

    /* JADX INFO: renamed from: E0 */
    public void m9890E0(C2427o0.h hVar) {
        hVar.getClass();
        if (!isAdded() || this.f7346e == 0) {
            return;
        }
        m9884w0(hVar);
        m9902x0(hVar);
    }

    /* JADX INFO: renamed from: F0 */
    public final boolean m9891F0(Uri uri) {
        try {
            InputStream inputStreamOpenInputStream = requireContext().getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return false;
            }
            C15099c.m78093a(inputStreamOpenInputStream, null);
            return true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "GIF文件验证失败", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m9892Z() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_IMAGES).request(new d());
    }

    /* JADX INFO: renamed from: b0 */
    public final C2398k3 m9893b0() {
        return (C2398k3) this.f10643i.getValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m9894c0() {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        String strM9871n0 = m9871n0(R.string.badge_error_device_not_connected);
        if (strM9871n0 == null) {
            strM9871n0 = "";
        }
        PopTip.show(strM9871n0).iconWarning();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m9895d0(Uri uri) {
        try {
            if (!m9891F0(uri)) {
                PopTip.show(getString(R.string.badge_error_image_access)).iconError();
                return;
            }
            String strM9866a0 = m9866a0(uri);
            String lowerCase = C19614g0.m93894Z0(strM9866a0, '.', "").toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!C15526s.m79938b(lowerCase, "gif")) {
                PopTip.show(getString(R.string.badge_error_gif_format)).iconError();
                return;
            }
            m9893b0().m10100u0(uri);
            WaitDialog.show(getString(R.string.badge_wait_converting));
            m9893b0().m10101v0(uri);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("选中GIF文件: " + uri + " (" + strM9866a0 + ")", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "处理选中GIF失败", new Object[0]);
            PopTip.show(getString(R.string.badge_error_selection_failed)).iconError();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m9896e0() {
        String value;
        C2427o0 c2427o0 = this.f10644j;
        if (c2427o0 == null) {
            return;
        }
        boolean zBooleanValue = m9893b0().m10096q0().getValue().booleanValue();
        String value2 = m9893b0().m10095p0().getValue();
        boolean z10 = ((value2 == null || value2.length() == 0) && ((value = m9893b0().m10094o0().getValue()) == null || value.length() == 0)) ? false : true;
        if (!zBooleanValue && !z10) {
            String strM9871n0 = m9871n0(R.string.badge_select_gif);
            PopTip.show(strM9871n0 != null ? strM9871n0 : "").iconError();
            return;
        }
        String value3 = m9893b0().m10094o0().getValue();
        String value4 = m9893b0().m10095p0().getValue();
        String str = value4 != null ? value4 : "";
        if (value3 == null || value3.length() == 0) {
            return;
        }
        c2427o0.m10241D0(3, str, value3);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new e(c2427o0, value3, null), 3, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m9897g0(C2398k3.c cVar) {
        if (cVar instanceof C2398k3.c.e) {
            C2398k3.c.e eVar = (C2398k3.c.e) cVar;
            if (eVar.m10104a().length() > 0) {
                PopTip.show(eVar.m10104a());
                return;
            }
            return;
        }
        if (cVar instanceof C2398k3.c.d) {
            WaitDialog.dismiss();
            PopTip.show(((C2398k3.c.d) cVar).m10103a()).iconError();
            return;
        }
        if (C15526s.m79938b(cVar, C2398k3.c.b.f11016a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("GIF转换开始", new Object[0]);
            return;
        }
        if (C15526s.m79938b(cVar, C2398k3.c.a.f11015a)) {
            WaitDialog.dismiss();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("GIF转换完成", new Object[0]);
        } else if (C15526s.m79938b(cVar, C2398k3.c.C21467c.f11017a)) {
            WaitDialog.dismiss();
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m9898i0(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            try {
                mediaPlayer.getCurrentPosition();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_gif;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m9899k0() {
        C2427o0 c2427o0 = this.f10644j;
        if (c2427o0 == null) {
            return;
        }
        String value = m9893b0().m10094o0().getValue();
        if (value == null || value.length() == 0 || !new File(value).exists()) {
            if (m9893b0().m10096q0().getValue().booleanValue()) {
                return;
            }
            String strM9871n0 = m9871n0(R.string.badge_select_gif);
            PopTip.show(strM9871n0 != null ? strM9871n0 : "").iconError();
            return;
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("发送GIF AVI文件: " + value, new Object[0]);
        String value2 = m9893b0().m10095p0().getValue();
        c2427o0.m10241D0(3, value2 != null ? value2 : "", value);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new m(c2427o0, value, null), 3, null);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m9900l0() {
        if (C21295i.f103124a.m99219e()) {
            m9901p0();
        } else if (XXPermissions.isGrantedPermissions(requireContext(), Permission.READ_MEDIA_IMAGES)) {
            m9901p0();
        } else {
            C21306n0.m99305b(C21306n0.f103217a, this, C21306n0.a.GIF, new InterfaceC16556a() { // from class: cn.a3
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2329c3.m9841B(this.f10388a);
                }
            }, null, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f7346e != 0) {
            ((AbstractC1784k5) m8331l()).f8271E.animate().cancel();
        }
        try {
            if (((AbstractC1784k5) m8331l()).f8272F.m69633e()) {
                ((AbstractC1784k5) m8331l()).f8272F.m69634f();
            }
            ((AbstractC1784k5) m8331l()).f8272F.removeCallbacks(null);
            ((AbstractC1784k5) m8331l()).f8272F.m69637j();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "释放VideoView资源异常", new Object[0]);
        }
        try {
            WaitDialog.dismiss();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (((AbstractC1784k5) m8331l()).f8272F.getVisibility() == 0 && ((AbstractC1784k5) m8331l()).f8272F.m69633e()) {
            ((AbstractC1784k5) m8331l()).f8272F.m69634f();
        }
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new l(null), 3, null);
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        m9868h0();
        m9873q0();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m9876s0();
        m9878t0();
        m9874r0();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m9901p0() {
        this.f10646l.m71989a("image/gif");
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    public final void m9902x0(final C2427o0.h hVar) {
        ((AbstractC1784k5) m8331l()).f8271E.setOnClickListener(new View.OnClickListener() { // from class: cn.r2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2329c3.m9885x(hVar, this, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y0 */
    public final void m9903y0(C2398k3.b bVar) {
        int i10 = c.f10647a[bVar.ordinal()];
        if (i10 == 1) {
            WaitDialog.dismiss();
            return;
        }
        if (i10 == 2) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_gif_converting));
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(false);
            return;
        }
        if (i10 == 3) {
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_sync));
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
            WaitDialog.dismiss();
        } else {
            if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1784k5) m8331l()).f8271E.setText(getString(R.string.badge_convert_failed));
            ((AbstractC1784k5) m8331l()).f8271E.setEnabled(true);
            WaitDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z0 */
    public final void m9904z0(String str) {
        if (str == null || str.length() == 0) {
            m9880u0();
            return;
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("更新GIF预览显示: " + str, new Object[0]);
        try {
            File file = new File(str);
            if (!file.exists()) {
                m9880u0();
                PopTip.show(getString(R.string.badge_error_video_not_exist)).iconError();
            } else {
                ((AbstractC1784k5) m8331l()).f8272F.setVideoURI(Uri.fromFile(file));
                m9882v0();
                ((AbstractC1784k5) m8331l()).f8272F.postDelayed(new Runnable() { // from class: cn.k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2329c3.m9851J(this.f10987a);
                    }
                }, 150L);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "播放GIF预览失败", new Object[0]);
            m9880u0();
            PopTip.show(getString(R.string.badge_error_video_play)).iconError();
        }
    }

    /* JADX INFO: renamed from: cn.c3$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2329c3 m9905a() {
            return new C2329c3();
        }

        public a() {
        }
    }
}
