package cn;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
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
import bm.AbstractC1890s6;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.tts.client.SpeechSynthesizer;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.video.edit.VideoEditActivity;
import com.zijun.zrun.p266ui.view.ThemeButton;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jo.C15098b;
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
import p009a8.C0154h;
import p009a8.C0162p;
import p016an.AbstractC0359d;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.EnumC1522c;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p300e7.C13290a;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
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
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.C18172i;
import p611rl.InterfaceC18164a;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.AbstractC20787i0;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;
import p789zl.C21306n0;
import pk.EnumC17471d;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: cn.a7 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2315a7 extends AbstractC1636e<AbstractC1890s6> {

    /* JADX INFO: renamed from: p */
    public static final a f10392p = new a(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f10393i;

    /* JADX INFO: renamed from: j */
    public C2427o0 f10394j;

    /* JADX INFO: renamed from: k */
    public boolean f10395k;

    /* JADX INFO: renamed from: l */
    public boolean f10396l;

    /* JADX INFO: renamed from: m */
    public final String[] f10397m;

    /* JADX INFO: renamed from: n */
    public final AbstractC13451b<Intent> f10398n;

    /* JADX INFO: renamed from: o */
    public final AbstractC13451b<Intent> f10399o;

    /* JADX INFO: renamed from: cn.a7$a0 */
    public static final class a0 extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f10400f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f10400f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f10400f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.a7$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: cn.a7$b0 */
    public static final class b0 extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f10401f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f10401f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f10401f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.a7$c */
    public enum c {
        MP4("mp4"),
        AVI("avi");


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f10405e = C13782b.m73170a(m9746a());

        /* JADX INFO: renamed from: a */
        public final String f10406a;

        c(String str) {
            this.f10406a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m9747b() {
            return this.f10406a;
        }
    }

    /* JADX INFO: renamed from: cn.a7$c0 */
    public static final class c0 extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f10407f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f10408g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f10407f = interfaceC16556a;
            this.f10408g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f10407f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f10408g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: cn.a7$d */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10409a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f10410b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f10411c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f10412d;

        static {
            int[] iArr = new int[C2369g7.c.values().length];
            try {
                iArr[C2369g7.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2369g7.c.CONVERTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2369g7.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2369g7.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10409a = iArr;
            int[] iArr2 = new int[C2369g7.d.values().length];
            try {
                iArr2[C2369g7.d.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C2369g7.d.PUSHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C2369g7.d.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C2369g7.d.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f10410b = iArr2;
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
            f10411c = iArr3;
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
            f10412d = iArr4;
        }
    }

    /* JADX INFO: renamed from: cn.a7$d0 */
    public static final class d0 extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f10413f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f10414g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f10413f = fragment;
            this.f10414g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f10414g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f10413f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: cn.a7$e */
    public static final class e implements OnPermissionCallback {
        public e() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            Toast.makeText(C2315a7.this.requireContext(), C2315a7.this.m9679Z0(R.string.badge_error_storage_permission), 0).show();
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C2315a7.this.m9685c1();
            }
        }
    }

    /* JADX INFO: renamed from: cn.a7$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$handleFragmentVisible$1", m71961f = "VideoFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10416h;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f10416h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            String value = C2315a7.this.m9738u0().m10019y0().getValue();
            if (value != null && value.length() != 0) {
                try {
                    File file = new File(value);
                    if (file.exists()) {
                        C2315a7.this.m9729F0();
                        Uri uriFromFile = Uri.fromFile(file);
                        ((AbstractC1890s6) C2315a7.this.m8331l()).f8743M.setVideoURI(uriFromFile);
                        C2315a7.this.m9697i1();
                        ((AbstractC1890s6) C2315a7.this.m8331l()).f8743M.m69636i();
                        C15836a.f84054a.m80962q(C2315a7.this.m8332m()).mo80953a("Fragment可见时播放视频: " + uriFromFile, new Object[0]);
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(C2315a7.this.m8332m()).mo80955c(e10, "Fragment可见时播放视频失败", new Object[0]);
                }
            } else if (C2315a7.this.f10395k && ((AbstractC1890s6) C2315a7.this.m8331l()).f8743M.getVisibility() == 0 && !((AbstractC1890s6) C2315a7.this.m8331l()).f8743M.m69633e()) {
                ((AbstractC1890s6) C2315a7.this.m8331l()).f8743M.m69635g();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.a7$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$handleSelectedVideo$1", m71961f = "VideoFragment.kt", m71962l = {852}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f10418h;

        /* JADX INFO: renamed from: i */
        public Object f10419i;

        /* JADX INFO: renamed from: j */
        public Object f10420j;

        /* JADX INFO: renamed from: k */
        public Object f10421k;

        /* JADX INFO: renamed from: l */
        public int f10422l;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Uri f10424n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Uri uri, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10424n = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new g(this.f10424n, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c8  */
        /* JADX WARN: Instruction removed from duplicated block: B:27:0x00c8, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strM9736p0;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10422l;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM9709q0 = C2315a7.this.m9709q0(this.f10424n);
                c cVarM9733W0 = C2315a7.this.m9733W0(this.f10424n, strM9709q0);
                C2315a7 c2315a7 = C2315a7.this;
                if (cVarM9733W0 == null) {
                    PopTip.show(c2315a7.m9679Z0(R.string.badge_error_video_format_not_supported)).iconError();
                    return C20221e0.f100007a;
                }
                strM9736p0 = c2315a7.m9736p0(this.f10424n, cVarM9733W0.m9747b());
                if (cVarM9733W0 == c.AVI) {
                    String strM9679Z0 = C2315a7.this.m9679Z0(R.string.badge_processing);
                    WaitDialog.show(strM9679Z0);
                    C2315a7 c2315a8 = C2315a7.this;
                    this.f10418h = C13441l.m71974a(strM9709q0);
                    this.f10419i = C13441l.m71974a(cVarM9733W0);
                    this.f10420j = C13441l.m71974a(strM9736p0);
                    this.f10421k = C13441l.m71974a(strM9679Z0);
                    this.f10422l = 1;
                    obj = c2315a8.m9730N0(strM9736p0, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                }
                if (!C2315a7.this.m9742x1(strM9736p0)) {
                    C15836a.f84054a.m80962q(C2315a7.this.m8332m()).mo80959n("视频时长不足，无法进入编辑页面", new Object[0]);
                    return C20221e0.f100007a;
                }
                C15836a.f84054a.m80962q(C2315a7.this.m8332m()).mo80953a("跳转到视频编辑页面: " + strM9736p0 + ", 目标时长: " + C2315a7.this.m9738u0().m10000C0() + "ms", new Object[0]);
                Intent intent = new Intent(C2315a7.this.requireContext(), (Class<?>) VideoEditActivity.class);
                intent.putExtra("video_path", strM9736p0);
                intent.putExtra("target_duration", C2315a7.this.m9738u0().m10000C0());
                C2315a7.this.f10399o.m71989a(intent);
                return C20221e0.f100007a;
            }
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            strM9736p0 = (String) obj;
            WaitDialog.dismiss();
            if (strM9736p0 == null || strM9736p0.length() == 0) {
                PopTip.show(C2315a7.this.m9679Z0(R.string.badge_error_video_processing)).iconError();
                return C20221e0.f100007a;
            }
            if (!C2315a7.this.m9742x1(strM9736p0)) {
                C15836a.f84054a.m80962q(C2315a7.this.m8332m()).mo80959n("视频时长不足，无法进入编辑页面", new Object[0]);
                return C20221e0.f100007a;
            }
            C15836a.f84054a.m80962q(C2315a7.this.m8332m()).mo80953a("跳转到视频编辑页面: " + strM9736p0 + ", 目标时长: " + C2315a7.this.m9738u0().m10000C0() + "ms", new Object[0]);
            Intent intent2 = new Intent(C2315a7.this.requireContext(), (Class<?>) VideoEditActivity.class);
            intent2.putExtra("video_path", strM9736p0);
            intent2.putExtra("target_duration", C2315a7.this.m9738u0().m10000C0());
            C2315a7.this.f10399o.m71989a(intent2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.a7$h */
    public static final class h implements InterfaceC16567l<Throwable, C20221e0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18172i f10425a;

        public h(C18172i c18172i) {
            this.f10425a = c18172i;
        }

        /* JADX INFO: renamed from: b */
        public final void m9748b(Throwable th2) {
            this.f10425a.m88490b();
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m9748b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.a7$i */
    public static final class i implements InterfaceC18164a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l<String> f10426a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f10427b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2315a7 f10428c;

        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC20867l<? super String> interfaceC20867l, String str, C2315a7 c2315a7) {
            this.f10426a = interfaceC20867l;
            this.f10427b = str;
            this.f10428c = c2315a7;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            String str2 = this.f10427b;
            try {
                C20233o.a aVar = C20233o.f100018b;
                C20233o.m95611b(Boolean.valueOf(new File(str2).delete()));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
            if (this.f10426a.mo75280g()) {
                return;
            }
            this.f10426a.resumeWith(C20233o.m95611b(null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C15836a.b bVarM80962q = C15836a.f84054a.m80962q(this.f10428c.m8332m());
            if (str == null) {
                str = th2 != null ? th2.getMessage() : null;
            }
            bVarM80962q.mo80954b("AVI标准化为MP4失败: " + str, new Object[0]);
            String str2 = this.f10427b;
            try {
                C20233o.a aVar = C20233o.f100018b;
                C20233o.m95611b(Boolean.valueOf(new File(str2).delete()));
            } catch (Throwable th3) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
            }
            if (this.f10426a.mo75280g()) {
                return;
            }
            this.f10426a.resumeWith(C20233o.m95611b(null));
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            if (this.f10426a.mo75280g()) {
                return;
            }
            InterfaceC20867l<String> interfaceC20867l = this.f10426a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(this.f10427b));
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            super.onStatistics(c0162p);
        }
    }

    /* JADX INFO: renamed from: cn.a7$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeDeviceStates$1", m71961f = "VideoFragment.kt", m71962l = {177}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10429h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10430i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2315a7 f10431j;

        /* JADX INFO: renamed from: cn.a7$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10432a;

            public a(C2315a7 c2315a7) {
                this.f10432a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9749a(C2315a7 c2315a7, AbstractC0359d abstractC0359d) {
                c2315a7.m9717t1(abstractC0359d);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2315a7 c2315a7 = this.f10432a;
                c2315a7.m9681a1("updateSyncButtonByDeviceState", new InterfaceC16556a() { // from class: cn.b7
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2315a7.j.a.m9749a(c2315a7, abstractC0359d);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C2427o0 c2427o0, C2315a7 c2315a7, InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10430i = c2427o0;
            this.f10431j = c2315a7;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new j(this.f10430i, this.f10431j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10429h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M10254n0 = this.f10430i.m10254n0();
                a aVar = new a(this.f10431j);
                this.f10429h = 1;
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

    /* JADX INFO: renamed from: cn.a7$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeDeviceStates$2", m71961f = "VideoFragment.kt", m71962l = {185}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10433h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10434i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2315a7 f10435j;

        /* JADX INFO: renamed from: cn.a7$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10436a;

            public a(C2315a7 c2315a7) {
                this.f10436a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9751a(C2315a7 c2315a7, C2427o0.c cVar) {
                c2315a7.m9719u1(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2315a7 c2315a7 = this.f10436a;
                c2315a7.m9681a1("updateSyncButtonForFetchState", new InterfaceC16556a() { // from class: cn.c7
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2315a7.k.a.m9751a(c2315a7, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C2427o0 c2427o0, C2315a7 c2315a7, InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10434i = c2427o0;
            this.f10435j = c2315a7;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f10434i, this.f10435j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10433h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0 = this.f10434i.m10251k0();
                a aVar = new a(this.f10435j);
                this.f10433h = 1;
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

    /* JADX INFO: renamed from: cn.a7$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeDeviceStates$3", m71961f = "VideoFragment.kt", m71962l = {Command.CMD_ADV_GET_INFO}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10437h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10438i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2315a7 f10439j;

        /* JADX INFO: renamed from: cn.a7$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10440a;

            public a(C2315a7 c2315a7) {
                this.f10440a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m9753a(C2315a7 c2315a7, C2427o0.h hVar) {
                c2315a7.m9739v1(hVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.h hVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2315a7 c2315a7 = this.f10440a;
                c2315a7.m9681a1("updateSyncButtonState", new InterfaceC16556a() { // from class: cn.d7
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2315a7.l.a.m9753a(c2315a7, hVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C2427o0 c2427o0, C2315a7 c2315a7, InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10438i = c2427o0;
            this.f10439j = c2315a7;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new l(this.f10438i, this.f10439j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10437h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.h> interfaceC2041k0M10258r0 = this.f10438i.m10258r0();
                a aVar = new a(this.f10439j);
                this.f10437h = 1;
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

    /* JADX INFO: renamed from: cn.a7$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeHistoryList$1", m71961f = "VideoFragment.kt", m71962l = {232}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10441h;

        /* JADX INFO: renamed from: cn.a7$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10443a;

            public a(C2315a7 c2315a7) {
                this.f10443a = c2315a7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16505e> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10443a.m9651E0();
                this.f10443a.m9707o1(list);
                return C20221e0.f100007a;
            }
        }

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10441h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16505e>> historyList = C2315a7.this.m9738u0().getHistoryList();
                a aVar = new a(C2315a7.this);
                this.f10441h = 1;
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

    /* JADX INFO: renamed from: cn.a7$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeUiEventsAndProgress$1", m71961f = "VideoFragment.kt", m71962l = {FAUEnum.PR_TRACK_NO_RESULT}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10444h;

        /* JADX INFO: renamed from: cn.a7$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10446a;

            public a(C2315a7 c2315a7) {
                this.f10446a = c2315a7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2369g7.e eVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10446a.m9728C0(eVar);
                return C20221e0.f100007a;
            }
        }

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10444h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2369g7.e> uiEvents = C2315a7.this.m9738u0().getUiEvents();
                a aVar = new a(C2315a7.this);
                this.f10444h = 1;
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

    /* JADX INFO: renamed from: cn.a7$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeUiEventsAndProgress$2", m71961f = "VideoFragment.kt", m71962l = {Command.CMD_GET_EXTERNAL_FLASH_MSG}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10447h;

        /* JADX INFO: renamed from: cn.a7$o$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10449a;

            public a(C2315a7 c2315a7) {
                this.f10449a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9757a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10449a.m9710q1(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9757a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10447h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M9998A0 = C2315a7.this.m9738u0().m9998A0();
                a aVar = new a(C2315a7.this);
                this.f10447h = 1;
                if (interfaceC2041k0M9998A0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeUiEventsAndProgress$3", m71961f = "VideoFragment.kt", m71962l = {221}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10450h;

        /* JADX INFO: renamed from: cn.a7$p$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10452a;

            public a(C2315a7 c2315a7) {
                this.f10452a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9758a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10452a.m9705m1(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9758a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public p(InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new p(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10450h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M10016v0 = C2315a7.this.m9738u0().m10016v0();
                a aVar = new a(C2315a7.this);
                this.f10450h = 1;
                if (interfaceC2041k0M10016v0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$q */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeVideoStates$1", m71961f = "VideoFragment.kt", m71962l = {134}, m71963m = "invokeSuspend")
    public static final class q extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10453h;

        /* JADX INFO: renamed from: cn.a7$q$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10455a;

            public a(C2315a7 c2315a7) {
                this.f10455a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9759a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10455a.m9740w1(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9759a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public q(InterfaceC2014e<? super q> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new q(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((q) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10453h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M10020z0 = C2315a7.this.m9738u0().m10020z0();
                a aVar = new a(C2315a7.this);
                this.f10453h = 1;
                if (interfaceC2041k0M10020z0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeVideoStates$2", m71961f = "VideoFragment.kt", m71962l = {140}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10456h;

        /* JADX INFO: renamed from: cn.a7$r$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10458a;

            public a(C2315a7 c2315a7) {
                this.f10458a = c2315a7;
            }

            /* JADX INFO: renamed from: a */
            public final Object m9760a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10458a.m9714s1(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m9760a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public r(InterfaceC2014e<? super r> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new r(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10456h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M10004G0 = C2315a7.this.m9738u0().m10004G0();
                a aVar = new a(C2315a7.this);
                this.f10456h = 1;
                if (interfaceC2041k0M10004G0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$s */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeVideoStates$3", m71961f = "VideoFragment.kt", m71962l = {146}, m71963m = "invokeSuspend")
    public static final class s extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10459h;

        /* JADX INFO: renamed from: cn.a7$s$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10461a;

            public a(C2315a7 c2315a7) {
                this.f10461a = c2315a7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2369g7.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10461a.m9735n1(cVar);
                return C20221e0.f100007a;
            }
        }

        public s(InterfaceC2014e<? super s> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new s(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10459h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2369g7.c> interfaceC2041k0M10017w0 = C2315a7.this.m9738u0().m10017w0();
                a aVar = new a(C2315a7.this);
                this.f10459h = 1;
                if (interfaceC2041k0M10017w0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$t */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeVideoStates$4", m71961f = "VideoFragment.kt", m71962l = {152}, m71963m = "invokeSuspend")
    public static final class t extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10462h;

        /* JADX INFO: renamed from: cn.a7$t$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10464a;

            public a(C2315a7 c2315a7) {
                this.f10464a = c2315a7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2369g7.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10464a.m9737r1(dVar);
                return C20221e0.f100007a;
            }
        }

        public t(InterfaceC2014e<? super t> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new t(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10462h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2369g7.d> interfaceC2041k0M9999B0 = C2315a7.this.m9738u0().m9999B0();
                a aVar = new a(C2315a7.this);
                this.f10462h = 1;
                if (interfaceC2041k0M9999B0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$u */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeVideoStates$5", m71961f = "VideoFragment.kt", m71962l = {158}, m71963m = "invokeSuspend")
    public static final class u extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10465h;

        /* JADX INFO: renamed from: cn.a7$u$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10467a;

            public a(C2315a7 c2315a7) {
                this.f10467a = c2315a7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10467a.m9708p1(str);
                return C20221e0.f100007a;
            }
        }

        public u(InterfaceC2014e<? super u> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new u(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10465h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M10019y0 = C2315a7.this.m9738u0().m10019y0();
                a aVar = new a(C2315a7.this);
                this.f10465h = 1;
                if (interfaceC2041k0M10019y0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$v */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$observeVideoStates$6", m71961f = "VideoFragment.kt", m71962l = {Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
    public static final class v extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10468h;

        /* JADX INFO: renamed from: cn.a7$v$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2315a7 f10470a;

            public a(C2315a7 c2315a7) {
                this.f10470a = c2315a7;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10470a.m9699j1(str);
                return C20221e0.f100007a;
            }
        }

        public v(InterfaceC2014e<? super v> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2315a7.this.new v(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((v) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10468h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M10018x0 = C2315a7.this.m9738u0().m10018x0();
                a aVar = new a(C2315a7.this);
                this.f10468h = 1;
                if (interfaceC2041k0M10018x0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.a7$w */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$performNormalSync$1", m71961f = "VideoFragment.kt", m71962l = {1296}, m71963m = "invokeSuspend")
    public static final class w extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10471h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f10472i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f10473j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(C2427o0 c2427o0, String str, InterfaceC2014e<? super w> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10472i = c2427o0;
            this.f10473j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new w(this.f10472i, this.f10473j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((w) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10471h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2427o0 c2427o0 = this.f10472i;
                String str = this.f10473j;
                this.f10471h = 1;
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

    /* JADX INFO: renamed from: cn.a7$x */
    public static final class x extends OnBindView<CustomDialog> {
        public x(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m9765a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m9766b(WheelView wheelView, C2315a7 c2315a7, CustomDialog customDialog, View view) {
            String value;
            String str = (String) wheelView.getCurrentItem();
            str.getClass();
            int i10 = Integer.parseInt(str);
            int iIntValue = c2315a7.m9738u0().m10001D0().getValue().intValue();
            if (i10 != iIntValue && (c2315a7.m9738u0().m10020z0().getValue().booleanValue() || ((value = c2315a7.m9738u0().m10019y0().getValue()) != null && value.length() != 0))) {
                C15836a.f84054a.m80962q(c2315a7.m8332m()).mo80953a("时长改变：" + iIntValue + "秒 -> " + i10 + "秒，清空当前预览", new Object[0]);
                c2315a7.m9706o0();
            }
            String strM9679Z0 = c2315a7.m9679Z0(R.string.badge_unit_seconds);
            ((AbstractC1890s6) c2315a7.m8331l()).f8736F.setText(str + strM9679Z0);
            c2315a7.m9738u0().m10007J0(i10);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(3, 15), 1);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
            }
            wheelView.setData(arrayList);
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
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final C2315a7 c2315a7 = C2315a7.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: cn.e7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2315a7.x.m9766b(wheelView, c2315a7, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: cn.f7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2315a7.x.m9765a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: cn.a7$y */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.VideoFragment$setupHistoryList$1$5$1", m71961f = "VideoFragment.kt", m71962l = {438}, m71963m = "invokeSuspend")
    public static final class y extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f10475h;

        /* JADX INFO: renamed from: i */
        public int f10476i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f10477j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C19275e.a f10478k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C2315a7 f10479l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(C19275e.a aVar, C2315a7 c2315a7, InterfaceC2014e<? super y> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10478k = aVar;
            this.f10479l = c2315a7;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            y yVar = new y(this.f10478k, this.f10479l, interfaceC2014e);
            yVar.f10477j = obj;
            return yVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((y) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f10477j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10476i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C16505e c16505e = (C16505e) this.f10478k.m93082k();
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
                    this.f10477j = C13441l.m71974a(interfaceC20877n0);
                    this.f10475h = C13441l.m71974a(c16505e);
                    this.f10476i = 1;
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
                C15836a.f84054a.m80962q(this.f10479l.m8332m()).mo80955c(e10, "删除历史失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.a7$z */
    public static final class z extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f10480f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(Fragment fragment) {
            super(0);
            this.f10480f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f10480f;
        }
    }

    public C2315a7() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new a0(new z(this)));
        this.f10393i = C1004v0.m5166b(this, C15512k0.m79893b(C2369g7.class), new b0(interfaceC20227iM95604b), new c0(null, interfaceC20227iM95604b), new d0(this, interfaceC20227iM95604b));
        this.f10397m = new String[]{"video/mp4", "video/avi", "video/x-msvideo", "video/msvideo"};
        AbstractC13451b<Intent> abstractC13451bRegisterForActivityResult = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: cn.u6
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2315a7.m9650E(this.f11651a, (ActivityResult) obj);
            }
        });
        abstractC13451bRegisterForActivityResult.getClass();
        this.f10398n = abstractC13451bRegisterForActivityResult;
        AbstractC13451b<Intent> abstractC13451bRegisterForActivityResult2 = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: cn.v6
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2315a7.m9718u(this.f11665a, (ActivityResult) obj);
            }
        });
        abstractC13451bRegisterForActivityResult2.getClass();
        this.f10399o = abstractC13451bRegisterForActivityResult2;
    }

    /* JADX INFO: renamed from: A */
    public static C20221e0 m9643A(C2315a7 c2315a7) {
        c2315a7.m9734n0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A0 */
    private final void m9644A0() {
        String value;
        boolean zBooleanValue = m9738u0().m10020z0().getValue().booleanValue();
        String value2 = m9738u0().m10018x0().getValue();
        boolean z10 = ((value2 == null || value2.length() == 0) && ((value = m9738u0().m10019y0().getValue()) == null || value.length() == 0)) ? false : true;
        if (zBooleanValue || z10) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("开始同步：hasVideo=" + zBooleanValue + ", hasConvertedFile=" + z10, new Object[0]);
            m9670U0();
            return;
        }
        PopTip.show(m9679Z0(R.string.badge_error_no_video_selected)).iconError();
        C15836a.f84054a.m80962q(m8332m()).mo80959n("同步失败：hasVideo=" + zBooleanValue + ", hasConvertedFile=" + z10, new Object[0]);
    }

    /* JADX INFO: renamed from: B */
    public static int m9645B(C16505e c16505e, int i10) {
        c16505e.getClass();
        return R.layout.item_badge_history;
    }

    /* JADX INFO: renamed from: B0 */
    private final void m9646B0() {
        C2427o0 c2427o0 = this.f10394j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            m9670U0();
        } else if ((value instanceof AbstractC0359d.b) || (value instanceof AbstractC0359d.c)) {
            m9657J0();
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m9647C(C2315a7 c2315a7, MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q(c2315a7.m8332m()).mo80954b("VideoView播放错误: what=" + i10 + ", extra=" + i11, new Object[0]);
        c2315a7.m9695h1();
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static void m9648D(C2427o0.h hVar, C2315a7 c2315a7, View view) {
        int i10 = d.f10412d[hVar.ordinal()];
        if (i10 == 1) {
            c2315a7.m9644A0();
        } else if (i10 != 2) {
            if (i10 == 3) {
                c2315a7.m9721v0();
            } else {
                C16666h.m83504a();
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    private final void m9649D0() {
        try {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof C2434p) {
                this.f10394j = ((C2434p) parentFragment).m10432Q();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel获取成功", new Object[0]);
                return;
            }
            C15836a.f84054a.m80962q(m8332m()).mo80954b("parentFragment不是BadgeFragment类型: " + (parentFragment != null ? parentFragment.getClass().getSimpleName() : null), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取BadgeViewModel失败", new Object[0]);
            this.f10394j = null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m9650E(C2315a7 c2315a7, ActivityResult activityResult) {
        Intent data;
        Uri data2;
        activityResult.getClass();
        if (activityResult.getResultCode() != -1 || (data = activityResult.getData()) == null || (data2 = data.getData()) == null) {
            return;
        }
        c2315a7.m9727z0(data2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public final void m9651E0() {
        if (this.f10396l) {
            return;
        }
        m9689e1();
        this.f10396l = true;
        C15836a.f84054a.m80962q(m8332m()).mo80953a("RecyclerView历史列表延迟初始化完成", new Object[0]);
    }

    /* JADX INFO: renamed from: F */
    public static C20221e0 m9652F(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        if (itemViewType != R.layout.item_head_badge && itemViewType == R.layout.item_badge_history) {
            C16505e c16505e = (C16505e) aVar.m93082k();
            AbstractC1759i8 abstractC1759i8 = null;
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1759i8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1759i8)) {
                        objInvoke = null;
                    }
                    AbstractC1759i8 abstractC1759i9 = (AbstractC1759i8) objInvoke;
                    aVar.m93086o(abstractC1759i9);
                    abstractC1759i8 = abstractC1759i9;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1759i8 = (AbstractC1759i8) (interfaceC18964aM93084m instanceof AbstractC1759i8 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1759i8 != null) {
                ImageView imageView = abstractC1759i8.f8155C;
                imageView.getClass();
                String strM82959d = c16505e.m82959d();
                InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
                C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM82959d), imageView);
                if (c16505e.m82958c() == 1) {
                    C14177a.m74607f(aVarM8114r, 1000L);
                }
                C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
                C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
                C1527h.m8096i(aVarM8114r, new C13290a());
                EnumC1522c enumC1522c = EnumC1522c.ENABLED;
                aVarM8114r.m8047i(enumC1522c);
                aVarM8114r.m8042d(enumC1522c);
                C1530k.m8099c(aVarM8114r, BNExpandConstraintLayout.MIN_DISTANCE);
                interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: G */
    public static C20221e0 m9653G(final C2315a7 c2315a7, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.x6
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2315a7.m9715t((C2315a7.b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: cn.y6
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2315a7.m9645B((C16505e) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16505e.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.z6
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2315a7.m9652F((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.badge_item, new InterfaceC16571p() { // from class: cn.i6
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2315a7.m9655I(this.f10973a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.delete_iv, new InterfaceC16571p() { // from class: cn.j6
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2315a7.m9720v(this.f10983a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.videoSelectionArea, new InterfaceC16571p() { // from class: cn.k6
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2315a7.m9658K(this.f11079a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: H */
    public static void m9654H(C2315a7 c2315a7, View view) {
        c2315a7.m9729F0();
        c2315a7.m9672V0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public static C20221e0 m9655I(C2315a7 c2315a7, C19275e.a aVar, int i10) {
        aVar.getClass();
        C16505e c16505e = (C16505e) aVar.m93082k();
        if (c16505e.m82959d().length() > 0) {
            File file = new File(c16505e.m82959d());
            if (file.exists()) {
                c2315a7.m9729F0();
                ((AbstractC1890s6) c2315a7.m8331l()).f8743M.setVideoURI(Uri.fromFile(file));
                c2315a7.m9697i1();
                ((AbstractC1890s6) c2315a7.m8331l()).f8743M.m69636i();
                C15836a.f84054a.m80962q(c2315a7.m8332m()).mo80953a("历史预览: " + c16505e.m82959d(), new Object[0]);
            } else {
                PopTip.show(c2315a7.m9679Z0(R.string.badge_error_file_not_exist)).iconError();
            }
        }
        c2315a7.m9738u0().m10005H0(c16505e.m82959d(), c16505e.m82960e());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: J */
    public static void m9656J(MediaPlayer mediaPlayer) {
        if (mediaPlayer.isLooping()) {
            return;
        }
        mediaPlayer.start();
    }

    /* JADX INFO: renamed from: J0 */
    private final void m9657J0() {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("跳转到设备连接页面", new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        PopTip.show(m9679Z0(R.string.badge_error_device_not_connected)).iconWarning();
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m9658K(C2315a7 c2315a7, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2315a7.m9672V0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R0 */
    private final void m9665R0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new m(null), 3, null);
    }

    /* JADX INFO: renamed from: T0 */
    private final void m9668T0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new q(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new r(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new s(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new t(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new u(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new v(null), 3, null);
    }

    /* JADX INFO: renamed from: U0 */
    private final void m9670U0() {
        C2427o0 c2427o0 = this.f10394j;
        if (c2427o0 == null) {
            return;
        }
        String value = m9738u0().m10018x0().getValue();
        if (value == null || value.length() == 0) {
            m9738u0().m10009L0();
            return;
        }
        String value2 = m9738u0().m10019y0().getValue();
        if (value2 == null) {
            value2 = "";
        }
        c2427o0.m10241D0(1, value2, value);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new w(c2427o0, value, null), 3, null);
    }

    /* JADX INFO: renamed from: V0 */
    private final void m9672V0() {
        if (C21295i.f103124a.m99219e()) {
            m9685c1();
        } else if (XXPermissions.isGrantedPermissions(requireContext(), Permission.READ_MEDIA_VIDEO)) {
            m9685c1();
        } else {
            C21306n0.m99305b(C21306n0.f103217a, this, C21306n0.a.VIDEO, new InterfaceC16556a() { // from class: cn.l6
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2315a7.m9643A(this.f11090a);
                }
            }, null, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    private final void m9675X0() {
        C2427o0 c2427o0 = this.f10394j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9716t0());
        } else {
            if (!(value instanceof AbstractC0359d.b) && !(value instanceof AbstractC0359d.c)) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_add_device));
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private final String m9677Y0(int i10) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public final String m9679Z0(int i10) {
        String strM9677Y0 = m9677Y0(i10);
        return strM9677Y0 == null ? "" : strM9677Y0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public final void m9681a1(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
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

    /* JADX INFO: renamed from: b1 */
    private final void m9683b1() {
        CustomDialog.show(new x(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public final void m9685c1() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", this.f10397m);
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
        this.f10398n.m71989a(Intent.createChooser(intent, m9679Z0(R.string.badge_select_video_mp4_avi)));
    }

    /* JADX INFO: renamed from: d1 */
    private final void m9687d1() {
        if (this.f10394j == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80954b("BadgeViewModel未初始化，跳过BadgeViewModel观察者设置", new Object[0]);
            return;
        }
        try {
            m9731Q0();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel观察者设置完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "设置BadgeViewModel观察者失败", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e1 */
    private final void m9689e1() {
        RecyclerView recyclerView = ((AbstractC1890s6) m8331l()).f8740J;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.w6
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2315a7.m9653G(this.f11676a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView2 = ((AbstractC1890s6) m8331l()).f8740J;
        recyclerView2.getClass();
        C19275e.m93035o(C1571b.m8221f(recyclerView2), new b(), 0, false, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f1 */
    private final void m9691f1() {
        ((AbstractC1890s6) m8331l()).f8731A.setOnClickListener(new View.OnClickListener() { // from class: cn.h6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2315a7.m9712s(this.f10938a, view);
            }
        });
        ((AbstractC1890s6) m8331l()).f8743M.setOnClickListener(new View.OnClickListener() { // from class: cn.r6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2315a7.m9654H(this.f11501a, view);
            }
        });
        ((AbstractC1890s6) m8331l()).f8742L.setOnClickListener(new View.OnClickListener() { // from class: cn.s6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2315a7.m9722w(this.f11515a, view);
            }
        });
        ((AbstractC1890s6) m8331l()).f8736F.setOnClickListener(new View.OnClickListener() { // from class: cn.t6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2315a7.m9724x(this.f11621a, view);
            }
        });
        String strM9679Z0 = m9679Z0(R.string.badge_unit_seconds);
        ((AbstractC1890s6) m8331l()).f8736F.setText("5" + strM9679Z0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g1 */
    private final void m9693g1() {
        ((AbstractC1890s6) m8331l()).f8743M.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: cn.o6
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                C2315a7.m9725y(mediaPlayer);
            }
        });
        ((AbstractC1890s6) m8331l()).f8743M.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: cn.p6
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return C2315a7.m9647C(this.f11484a, mediaPlayer, i10, i11);
            }
        });
        ((AbstractC1890s6) m8331l()).f8743M.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: cn.q6
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                C2315a7.m9656J(mediaPlayer);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h1 */
    private final void m9695h1() {
        ((AbstractC1890s6) m8331l()).f8731A.setVisibility(0);
        ((AbstractC1890s6) m8331l()).f8743M.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i1 */
    public final void m9697i1() {
        ((AbstractC1890s6) m8331l()).f8731A.setVisibility(8);
        ((AbstractC1890s6) m8331l()).f8743M.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public final void m9699j1(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("AVI推送文件已准备: " + str, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k1 */
    private final void m9701k1(final C2427o0.h hVar) {
        final int i10 = R.drawable.button_gradient_bg;
        ViewPropertyAnimator duration = ((AbstractC1890s6) m8331l()).f8742L.animate().alpha(0.3f).setDuration(150L);
        duration.getClass();
        duration.withEndAction(new Runnable() { // from class: cn.m6
            @Override // java.lang.Runnable
            public final void run() {
                C2315a7.m9726z(this.f11097a, hVar, i10);
            }
        });
        duration.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l1 */
    private final void m9703l1(final C2427o0.h hVar) {
        ((AbstractC1890s6) m8331l()).f8742L.setOnClickListener(new View.OnClickListener() { // from class: cn.n6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2315a7.m9648D(hVar, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public final void m9705m1(int i10) {
        if (i10 <= 0 || m9738u0().m10017w0().getValue() != C2369g7.c.CONVERTING) {
            return;
        }
        WaitDialog.show(m9679Z0(R.string.badge_wait_converting) + " " + i10 + "%").setCancelable(false);
        C15836a.b bVarM80962q = C15836a.f84054a.m80962q(m8332m());
        StringBuilder sb2 = new StringBuilder("转换进度: ");
        sb2.append(i10);
        sb2.append("%");
        bVarM80962q.mo80953a(sb2.toString(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o0 */
    public final void m9706o0() {
        if (this.f10395k) {
            if (((AbstractC1890s6) m8331l()).f8743M.m69633e()) {
                ((AbstractC1890s6) m8331l()).f8743M.m69637j();
            }
            m9695h1();
        }
        m9738u0().m10012p0();
        C15836a.f84054a.m80962q(m8332m()).mo80953a("已清空当前预览视频", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o1 */
    public final void m9707o1(List<C16505e> list) {
        if (this.f10396l) {
            RecyclerView recyclerView = ((AbstractC1890s6) m8331l()).f8740J;
            recyclerView.getClass();
            C1571b.m8230o(recyclerView, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p1 */
    public final void m9708p1(String str) {
        if (str == null || str.length() == 0) {
            m9695h1();
            return;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8332m()).mo80953a("更新MP4预览显示: " + str, new Object[0]);
        try {
            File file = new File(str);
            if (!file.exists()) {
                aVar.m80962q(m8332m()).mo80959n("MP4文件不存在: " + str, new Object[0]);
                m9695h1();
                return;
            }
            m9729F0();
            Uri uriFromFile = Uri.fromFile(file);
            ((AbstractC1890s6) m8331l()).f8743M.setVideoURI(uriFromFile);
            m9697i1();
            ((AbstractC1890s6) m8331l()).f8743M.m69636i();
            aVar.m80962q(m8332m()).mo80953a("开始播放MP4预览: " + uriFromFile, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "播放MP4预览失败", new Object[0]);
            m9695h1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final String m9709q0(Uri uri) {
        String string;
        int columnIndex;
        try {
            Cursor cursorQuery = requireContext().getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return "unknown.video";
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (!cursor2.moveToFirst() || (columnIndex = cursor2.getColumnIndex("_display_name")) < 0 || (string = cursor2.getString(columnIndex)) == null) {
                    string = "unknown.video";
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
            return "unknown.video";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public final void m9710q1(int i10) {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("更新进度: " + i10 + "%", new Object[0]);
    }

    /* JADX INFO: renamed from: r0 */
    private final String m9711r0() {
        C2427o0 c2427o0 = this.f10394j;
        if (c2427o0 == null) {
            return m9679Z0(R.string.badge_sync);
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            return ((AbstractC0359d.a) value).m1288d() ? m9679Z0(R.string.badge_connecting) : m9679Z0(R.string.badge_sync);
        }
        return value instanceof AbstractC0359d.b ? m9679Z0(R.string.badge_sync) : m9679Z0(R.string.badge_sync);
    }

    /* JADX INFO: renamed from: s */
    public static void m9712s(C2315a7 c2315a7, View view) {
        c2315a7.m9729F0();
        c2315a7.m9672V0();
    }

    /* JADX INFO: renamed from: s0 */
    private final String m9713s0() {
        boolean zBooleanValue = m9738u0().m10020z0().getValue().booleanValue();
        String value = m9738u0().m10018x0().getValue();
        boolean z10 = value == null || value.length() == 0;
        if (m9738u0().m10017w0().getValue() == C2369g7.c.CONVERTING) {
            return m9679Z0(R.string.badge_converting);
        }
        return (zBooleanValue || !z10) ? m9679Z0(R.string.badge_sync) : m9679Z0(R.string.badge_select_video);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s1 */
    public final void m9714s1(boolean z10) {
        ((AbstractC1890s6) m8331l()).f8742L.setEnabled(!z10);
        String strM9679Z0 = m9679Z0(R.string.badge_syncing);
        String strM9679Z1 = m9679Z0(R.string.badge_sync);
        ThemeButton themeButton = ((AbstractC1890s6) m8331l()).f8742L;
        if (!z10) {
            strM9679Z0 = strM9679Z1;
        }
        themeButton.setText(strM9679Z0);
    }

    /* JADX INFO: renamed from: t */
    public static int m9715t(b bVar, int i10) {
        bVar.getClass();
        return R.layout.item_head_badge;
    }

    /* JADX INFO: renamed from: t0 */
    private final String m9716t0() {
        String value = m9738u0().m10018x0().getValue();
        if (value != null) {
            value.length();
        }
        return m9679Z0(R.string.badge_sync);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t1 */
    public final void m9717t1(AbstractC0359d abstractC0359d) {
        InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0;
        C2427o0 c2427o0 = this.f10394j;
        if (((c2427o0 == null || (interfaceC2041k0M10251k0 = c2427o0.m10251k0()) == null) ? null : interfaceC2041k0M10251k0.getValue()) == C2427o0.c.FETCHING) {
            return;
        }
        if (abstractC0359d instanceof AbstractC0359d.a) {
            String value = m9738u0().m10018x0().getValue();
            if (value != null) {
                value.length();
            }
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_sync));
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("设备已连接，使用正常同步功能", new Object[0]);
            return;
        }
        if (!(abstractC0359d instanceof AbstractC0359d.b) && !(abstractC0359d instanceof AbstractC0359d.c)) {
            C16666h.m83504a();
            return;
        }
        ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_add_device));
        ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("设备未连接，切换到添加设备模式", new Object[0]);
    }

    /* JADX INFO: renamed from: u */
    public static void m9718u(C2315a7 c2315a7, ActivityResult activityResult) {
        String stringExtra;
        activityResult.getClass();
        if (activityResult.getResultCode() != -1) {
            C15836a.f84054a.m80962q(c2315a7.m8332m()).mo80953a("视频编辑已取消", new Object[0]);
            return;
        }
        Intent data = activityResult.getData();
        if (data == null || (stringExtra = data.getStringExtra("output_video_path")) == null) {
            return;
        }
        c2315a7.m9723w0(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u1 */
    public final void m9719u1(C2427o0.c cVar) {
        int i10 = d.f10411c[cVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                ((AbstractC1890s6) m8331l()).f8742L.setEnabled(false);
                ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_fetching_device_info));
                C15836a.f84054a.m80962q(m8332m()).mo80953a("正在获取设备信息，按钮禁用", new Object[0]);
                return;
            }
            if (i10 == 3) {
                m9675X0();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("设备信息获取成功，按钮恢复", new Object[0]);
            } else if (i10 == 4) {
                m9675X0();
                C15836a.f84054a.m80962q(m8332m()).mo80959n("设备信息获取失败", new Object[0]);
            } else if (i10 != 5) {
                C16666h.m83504a();
            } else {
                m9675X0();
                C15836a.f84054a.m80962q(m8332m()).mo80959n("设备信息获取超时", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static C20221e0 m9720v(C2315a7 c2315a7, C19275e.a aVar, int i10) {
        aVar.getClass();
        C20852i.m97865d(C1049q.m5330a(c2315a7), null, null, new y(aVar, c2315a7, null), 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: v0 */
    private final void m9721v0() {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        PopTip.show(m9679Z0(R.string.badge_error_device_not_connected)).iconWarning();
    }

    /* JADX INFO: renamed from: w */
    public static void m9722w(C2315a7 c2315a7, View view) {
        c2315a7.m9646B0();
    }

    /* JADX INFO: renamed from: w0 */
    private final void m9723w0(String str) {
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8332m()).mo80953a("收到编辑后的视频: " + str, new Object[0]);
            File file = new File(str);
            if (!file.exists()) {
                aVar.m80962q(m8332m()).mo80954b("编辑后的视频文件不存在: " + str, new Object[0]);
                PopTip.show(m9679Z0(R.string.badge_error_file_not_exist)).iconError();
                return;
            }
            WaitDialog.show(m9679Z0(R.string.badge_wait_converting));
            Uri uriFromFile = Uri.fromFile(file);
            C2369g7 c2369g7M9738u0 = m9738u0();
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            uriFromFile.getClass();
            c2369g7M9738u0.m10006I0(contextRequireContext, uriFromFile, str);
            aVar.m80962q(m8332m()).mo80956h("开始处理编辑后的视频", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "处理编辑后的视频失败", new Object[0]);
            WaitDialog.dismiss();
            PopTip.show(m9679Z0(R.string.badge_error_video_processing)).iconError();
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m9724x(C2315a7 c2315a7, View view) {
        c2315a7.m9683b1();
    }

    /* JADX INFO: renamed from: y */
    public static void m9725y(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setVideoScalingMode(2);
        mediaPlayer.setVolume(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static void m9726z(C2315a7 c2315a7, C2427o0.h hVar, int i10) {
        if (!c2315a7.isAdded() || c2315a7.getContext() == null || c2315a7.f7346e == 0) {
            C15836a.f84054a.m80962q(c2315a7.m8332m()).mo80959n("Fragment已销毁，跳过按钮外观更新", new Object[0]);
            return;
        }
        try {
            int i11 = d.f10412d[hVar.ordinal()];
            if (i11 == 1) {
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setBackgroundResource(i10);
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setTextColor(C14715a.m76421b(c2315a7.requireContext(), android.R.color.white));
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setEnabled(true);
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setText(c2315a7.m9713s0());
            } else if (i11 == 2) {
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setBackgroundResource(R.drawable.gray_button_bg);
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setTextColor(C14715a.m76421b(c2315a7.requireContext(), R.color.gray_text));
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setEnabled(false);
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setText(c2315a7.m9711r0());
            } else {
                if (i11 != 3) {
                    throw new C20230l();
                }
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setBackgroundResource(i10);
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setTextColor(C14715a.m76421b(c2315a7.requireContext(), android.R.color.white));
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setEnabled(true);
                ((AbstractC1890s6) c2315a7.m8331l()).f8742L.setText(c2315a7.m9679Z0(R.string.badge_add_device));
            }
            ((AbstractC1890s6) c2315a7.m8331l()).f8742L.animate().alpha(1.0f).setDuration(150L).start();
        } catch (IllegalStateException e10) {
            C15836a.f84054a.m80962q(c2315a7.m8332m()).mo80955c(e10, "动画回调中更新按钮外观失败，Fragment可能已销毁", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: z0 */
    private final void m9727z0(Uri uri) {
        try {
            C2369g7 c2369g7M9738u0 = m9738u0();
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            if (c2369g7M9738u0.m10011N0(contextRequireContext, uri)) {
                C20852i.m97865d(C1049q.m5330a(this), null, null, new g(uri, null), 3, null);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "处理选中视频失败", new Object[0]);
            WaitDialog.dismiss();
            PopTip.show(m9679Z0(R.string.badge_error_video_processing)).iconError();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C0 */
    public final void m9728C0(C2369g7.e eVar) {
        if (eVar instanceof C2369g7.e.f) {
            PopTip.show(((C2369g7.e.f) eVar).m10026a());
            return;
        }
        if (eVar instanceof C2369g7.e.C21466e) {
            WaitDialog.dismiss();
            PopTip.show(((C2369g7.e.C21466e) eVar).m10025a()).iconError();
            return;
        }
        if (C15526s.m79938b(eVar, C2369g7.e.g.f10828a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("视频选择成功", new Object[0]);
            return;
        }
        if (C15526s.m79938b(eVar, C2369g7.e.b.f10823a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("视频转换开始", new Object[0]);
            return;
        }
        if (C15526s.m79938b(eVar, C2369g7.e.a.f10822a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80956h("视频转换完成", new Object[0]);
            WaitDialog.dismiss();
        } else {
            if (C15526s.m79938b(eVar, C2369g7.e.c.f10824a)) {
                C15836a.f84054a.m80962q(m8332m()).mo80953a("视频推送完成", new Object[0]);
                return;
            }
            if (!C15526s.m79938b(eVar, C2369g7.e.d.f10825a)) {
                C16666h.m83504a();
                return;
            }
            C15836a.f84054a.m80962q(m8332m()).mo80953a("重置操作完成", new Object[0]);
            m9695h1();
            ((AbstractC1890s6) m8331l()).f8743M.m69637j();
            WaitDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m9729F0() {
        if (this.f10395k) {
            return;
        }
        m9693g1();
        this.f10395k = true;
        C15836a.f84054a.m80962q(m8332m()).mo80953a("VideoView延迟初始化完成", new Object[0]);
    }

    /* JADX INFO: renamed from: N0 */
    public final Object m9730N0(String str, InterfaceC2014e<? super String> interfaceC2014e) {
        File file = new File(requireContext().getCacheDir(), "temp_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = new File(file, "normalized_" + System.currentTimeMillis() + ".mp4").getAbsolutePath();
        C18166c c18166cM88481b = new C18166c().m88481b("-i", str).m88481b("-c:v", "mpeg4").m88481b("-q:v", SpeechSynthesizer.REQUEST_HTTP_DNS_ON).m88481b("-pix_fmt", "yuv420p").m88481b("-c:a", "aac").m88481b("-b:a", "128k").m88481b("-movflags", "+faststart");
        absolutePath.getClass();
        C18166c c18166cM88481b2 = c18166cM88481b.m88481b("-y", absolutePath);
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        c20876n.mo75287q(new h(C18170g.f93269a.m88487d(c18166cM88481b2, new i(c20876n, absolutePath, this))));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m9731Q0() {
        C2427o0 c2427o0 = this.f10394j;
        if (c2427o0 == null) {
            return;
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new j(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new k(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new l(c2427o0, this, null), 3, null);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m9732S0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new n(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new o(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new p(null), 3, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: W0 */
    public final c m9733W0(Uri uri, String str) {
        String lowerCase;
        String strM93894Z0 = C19614g0.m93894Z0(str, '.', "");
        Locale locale = Locale.ROOT;
        String lowerCase2 = strM93894Z0.toLowerCase(locale);
        lowerCase2.getClass();
        c cVar = c.MP4;
        if (!C15526s.m79938b(lowerCase2, cVar.m9747b())) {
            c cVar2 = c.AVI;
            if (!C15526s.m79938b(lowerCase2, cVar2.m9747b())) {
                String type = requireContext().getContentResolver().getType(uri);
                if (type != null) {
                    lowerCase = type.toLowerCase(locale);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    switch (lowerCase.hashCode()) {
                        case -1079884372:
                            if (!lowerCase.equals("video/x-msvideo")) {
                            }
                            break;
                        case 1331836736:
                            if (!lowerCase.equals("video/avi")) {
                            }
                            break;
                        case 1331848029:
                            if (lowerCase.equals("video/mp4")) {
                            }
                            break;
                        case 1334396161:
                            if (!lowerCase.equals("video/msvideo")) {
                            }
                            break;
                    }
                }
                return null;
            }
            return cVar2;
        }
        return cVar;
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_video;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m9734n0() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_VIDEO).request(new e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n1 */
    public final void m9735n1(C2369g7.c cVar) {
        int i10 = d.f10409a[cVar.ordinal()];
        if (i10 == 1) {
            WaitDialog.dismiss();
            return;
        }
        if (i10 == 2) {
            WaitDialog.show(m9679Z0(R.string.badge_wait_converting)).setCancelable(false);
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(false);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("视频转换开始", new Object[0]);
            return;
        }
        if (i10 == 3) {
            WaitDialog.dismiss();
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_sync));
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("视频转换成功", new Object[0]);
            return;
        }
        if (i10 != 4) {
            C16666h.m83504a();
            return;
        }
        WaitDialog.dismiss();
        ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_convert_failed));
        ((AbstractC1890s6) m8331l()).f8742L.setEnabled(false);
        C15836a.f84054a.m80962q(m8332m()).mo80954b("视频转换失败", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f7346e != 0) {
            ((AbstractC1890s6) m8331l()).f8742L.animate().cancel();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("已取消同步按钮的所有动画", new Object[0]);
        }
        if (this.f10395k) {
            ((AbstractC1890s6) m8331l()).f8743M.m69637j();
        }
        WaitDialog.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment可见性变化: hidden=" + z10, new Object[0]);
        if (z10) {
            m9741x0();
        } else {
            m9743y0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.f10395k && ((AbstractC1890s6) m8331l()).f8743M.getVisibility() == 0 && ((AbstractC1890s6) m8331l()).f8743M.m69633e()) {
            ((AbstractC1890s6) m8331l()).f8743M.m69634f();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment暂停时暂停视频播放", new Object[0]);
        }
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        m9743y0();
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        m9649D0();
        m9687d1();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m9691f1();
    }

    /* JADX INFO: renamed from: p0 */
    public final String m9736p0(Uri uri, String str) throws IllegalAccessException, IOException, InvocationTargetException {
        String lowerCase;
        File file = new File(requireContext().getCacheDir(), "temp_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (C19614g0.m93923o0(str)) {
            lowerCase = "mp4";
        } else {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        File file2 = new File(file, "selected_" + System.currentTimeMillis() + "." + lowerCase);
        InputStream inputStreamOpenInputStream = requireContext().getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                    C15099c.m78093a(fileOutputStream, null);
                    C15099c.m78093a(inputStreamOpenInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C15099c.m78093a(inputStreamOpenInputStream, th4);
                    throw th5;
                }
            }
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("视频已复制到临时文件: " + file2.getAbsolutePath(), new Object[0]);
        String absolutePath = file2.getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        m9668T0();
        m9732S0();
        m9665R0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r1 */
    public final void m9737r1(C2369g7.d dVar) {
        int i10 = d.f10410b[dVar.ordinal()];
        if (i10 == 1) {
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_sync));
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
            return;
        }
        if (i10 == 2) {
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_pushing));
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(false);
        } else if (i10 == 3) {
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_push_success));
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
        } else {
            if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1890s6) m8331l()).f8742L.setText(m9679Z0(R.string.badge_push_failed));
            ((AbstractC1890s6) m8331l()).f8742L.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final C2369g7 m9738u0() {
        return (C2369g7) this.f10393i.getValue();
    }

    /* JADX INFO: renamed from: v1 */
    public void m9739v1(C2427o0.h hVar) {
        hVar.getClass();
        if (!isAdded() || this.f7346e == 0) {
            return;
        }
        m9701k1(hVar);
        m9703l1(hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w1 */
    public final void m9740w1(boolean z10) {
        ((AbstractC1890s6) m8331l()).f8742L.setEnabled(z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    public final void m9741x0() {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8332m()).mo80953a("Fragment变为隐藏，暂停耗时操作", new Object[0]);
        if (this.f10395k && ((AbstractC1890s6) m8331l()).f8743M.getVisibility() == 0 && ((AbstractC1890s6) m8331l()).f8743M.m69633e()) {
            ((AbstractC1890s6) m8331l()).f8743M.m69634f();
            aVar.m80962q(m8332m()).mo80953a("Fragment隐藏时暂停视频播放", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final boolean m9742x1(String str) {
        Long lM93804x;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            long jLongValue = (strExtractMetadata == null || (lM93804x = C19604b0.m93804x(strExtractMetadata)) == null) ? 0L : lM93804x.longValue();
            long jM10000C0 = m9738u0().m10000C0();
            mediaMetadataRetriever.release();
            C15836a.f84054a.m80962q(m8332m()).mo80953a("视频时长校验: 实际=" + jLongValue + "ms, 需要=" + jM10000C0 + "ms", new Object[0]);
            if (jLongValue >= jM10000C0) {
                return true;
            }
            long j10 = 1000;
            String string = getString(R.string.badge_error_video_duration_short, Long.valueOf(jM10000C0 / j10), Long.valueOf(jLongValue / j10));
            string.getClass();
            PopTip.show(string).iconError();
            return false;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "校验视频时长失败", new Object[0]);
            PopTip.show(getString(R.string.badge_error_video_info_read)).iconError();
            return false;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m9743y0() {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment变为可见，开始初始化资源", new Object[0]);
        m9651E0();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new f(null), 3, null);
    }

    /* JADX INFO: renamed from: cn.a7$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2315a7 m9744a() {
            return new C2315a7();
        }

        public a() {
        }
    }
}
