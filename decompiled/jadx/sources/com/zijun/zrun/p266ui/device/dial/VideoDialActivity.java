package com.zijun.zrun.p266ui.device.dial;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1699e4;
import bm.AbstractC1843ob;
import bm.AbstractC1869qb;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.ThemeConfig;
import com.zijun.zrun.p266ui.device.dial.VideoDialActivity;
import com.zijun.zrun.p266ui.video.edit.VideoEditActivity;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16504d0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p300e7.C13291b;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
import p363h7.C14177a;
import p363h7.C14179c;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.C16411h;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21307o;
import to.C18910f;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoDialActivity extends AbstractActivityC12349a<AbstractC1699e4> {

    /* JADX INFO: renamed from: n */
    public static final C12516a f70463n = new C12516a(null);

    /* JADX INFO: renamed from: i */
    public CustomDialog f70465i;

    /* JADX INFO: renamed from: j */
    public Uri f70466j;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70464h = new C1066y0(C15512k0.m79893b(C12537b.class), new C12534s(this), new C12533r(this), new C12535t(null, this));

    /* JADX INFO: renamed from: k */
    public final AbstractC13451b<Intent> f70467k = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: om.z1
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            VideoDialActivity.m67791Y(this.f87553a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: l */
    public final String[] f70468l = {"video/mp4", "video/avi", "video/x-msvideo", "video/msvideo"};

    /* JADX INFO: renamed from: m */
    public final AbstractC13451b<Intent> f70469m = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: om.g2
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            VideoDialActivity.m67787U(this.f87359a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$b */
    public static final class C12517b {
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$c */
    public enum EnumC12518c {
        MP4,
        AVI;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC13781a f70473d = C13782b.m73170a(m67831a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$d */
    public static final /* synthetic */ class C12519d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70474a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f70475b;

        static {
            int[] iArr = new int[C12537b.d.values().length];
            try {
                iArr[C12537b.d.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C12537b.d.PUSHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C12537b.d.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C12537b.d.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70474a = iArr;
            int[] iArr2 = new int[C12537b.c.values().length];
            try {
                iArr2[C12537b.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C12537b.c.CONVERTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C12537b.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C12537b.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f70475b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$checkAndLoadExistingVideo$1", m71961f = "VideoDialActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12520e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70476h;

        public C12520e(InterfaceC2014e<? super C12520e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12520e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12520e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70476h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            Uri value = VideoDialActivity.this.m67822r0().m67958x0().getValue();
            if (value != null) {
                VideoDialActivity videoDialActivity = VideoDialActivity.this;
                C15836a.f84054a.m80962q(videoDialActivity.getTAG()).mo80953a("发现已选择的视频，自动加载: " + value, new Object[0]);
                videoDialActivity.m67817U0(value);
            }
            String value2 = VideoDialActivity.this.m67822r0().m67954t0().getValue();
            if (value2 != null) {
                VideoDialActivity videoDialActivity2 = VideoDialActivity.this;
                try {
                    File file = new File(value2);
                    if (file.exists()) {
                        Uri uriFromFile = Uri.fromFile(file);
                        C15836a.f84054a.m80962q(videoDialActivity2.getTAG()).mo80953a("发现转换后的视频文件，自动加载: " + uriFromFile, new Object[0]);
                        videoDialActivity2.m67817U0(uriFromFile);
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(videoDialActivity2.getTAG()).mo80955c(e10, "加载转换后视频失败", new Object[0]);
                }
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$1", m71961f = "VideoDialActivity.kt", m71962l = {235}, m71963m = "invokeSuspend")
    public static final class C12521f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70478h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public static final a<T> f70480a = new a<>();

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Uri uri, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return C20221e0.f100007a;
            }
        }

        public C12521f(InterfaceC2014e<? super C12521f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12521f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12521f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70478h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Uri> interfaceC2041k0M67958x0 = VideoDialActivity.this.m67822r0().m67958x0();
                InterfaceC2028e<? super Uri> interfaceC2028e = a.f70480a;
                this.f70478h = 1;
                if (interfaceC2041k0M67958x0.mo1397a(interfaceC2028e, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$2", m71961f = "VideoDialActivity.kt", m71962l = {Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE}, m71963m = "invokeSuspend")
    public static final class C12522g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70481h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70483a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70483a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12537b.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70483a.m67816T0(dVar);
                return C20221e0.f100007a;
            }
        }

        public C12522g(InterfaceC2014e<? super C12522g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12522g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12522g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70481h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12537b.d> interfaceC2041k0M67956v0 = VideoDialActivity.this.m67822r0().m67956v0();
                a aVar = new a(VideoDialActivity.this);
                this.f70481h = 1;
                if (interfaceC2041k0M67956v0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$3", m71961f = "VideoDialActivity.kt", m71962l = {251}, m71963m = "invokeSuspend")
    public static final class C12523h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70484h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70486a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70486a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12537b.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70486a.m67813Q0(cVar);
                return C20221e0.f100007a;
            }
        }

        public C12523h(InterfaceC2014e<? super C12523h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12523h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12523h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70484h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12537b.c> interfaceC2041k0M67951q0 = VideoDialActivity.this.m67822r0().m67951q0();
                a aVar = new a(VideoDialActivity.this);
                this.f70484h = 1;
                if (interfaceC2041k0M67951q0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$4", m71961f = "VideoDialActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED}, m71963m = "invokeSuspend")
    public static final class C12524i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70487h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70489a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70489a = videoDialActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67835a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70489a.m67812N0(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67835a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12524i(InterfaceC2014e<? super C12524i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12524i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12524i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70487h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M67950p0 = VideoDialActivity.this.m67822r0().m67950p0();
                a aVar = new a(VideoDialActivity.this);
                this.f70487h = 1;
                if (interfaceC2041k0M67950p0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$5", m71961f = "VideoDialActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_POI_BKG_LAYER}, m71963m = "invokeSuspend")
    public static final class C12525j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70490h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70492a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70492a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70492a.m67814R0(str);
                return C20221e0.f100007a;
            }
        }

        public C12525j(InterfaceC2014e<? super C12525j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12525j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12525j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70490h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M67954t0 = VideoDialActivity.this.m67822r0().m67954t0();
                a aVar = new a(VideoDialActivity.this);
                this.f70490h = 1;
                if (interfaceC2041k0M67954t0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$6", m71961f = "VideoDialActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD}, m71963m = "invokeSuspend")
    public static final class C12526k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70493h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70495a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70495a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70495a.m67815S0(str);
                return C20221e0.f100007a;
            }
        }

        public C12526k(InterfaceC2014e<? super C12526k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12526k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12526k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70493h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M67953s0 = VideoDialActivity.this.m67822r0().m67953s0();
                a aVar = new a(VideoDialActivity.this);
                this.f70493h = 1;
                if (interfaceC2041k0M67953s0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$7", m71961f = "VideoDialActivity.kt", m71962l = {279}, m71963m = "invokeSuspend")
    public static final class C12527l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70496h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70498a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70498a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70498a.m67811J0(str);
                return C20221e0.f100007a;
            }
        }

        public C12527l(InterfaceC2014e<? super C12527l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12527l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12527l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70496h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M67952r0 = VideoDialActivity.this.m67822r0().m67952r0();
                a aVar = new a(VideoDialActivity.this);
                this.f70496h = 1;
                if (interfaceC2041k0M67952r0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$observeViewModel$8", m71961f = "VideoDialActivity.kt", m71962l = {286}, m71963m = "invokeSuspend")
    public static final class C12528m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70499h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70501a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70501a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12537b.e eVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f70501a.getTAG()).mo80953a("收到UI事件: " + eVar, new Object[0]);
                this.f70501a.m67825u0(eVar);
                return C20221e0.f100007a;
            }
        }

        public C12528m(InterfaceC2014e<? super C12528m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12528m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12528m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70499h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12537b.e> uiEvents = VideoDialActivity.this.m67822r0().getUiEvents();
                a aVar = new a(VideoDialActivity.this);
                this.f70499h = 1;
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$n */
    public static final class C12529n implements OnPermissionCallback {
        public C12529n() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            Toast.makeText(VideoDialActivity.this, "需要存储权限才能选择视频", 0).show();
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                VideoDialActivity.this.m67806A0();
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$setupUI$6", m71961f = "VideoDialActivity.kt", m71962l = {220}, m71963m = "invokeSuspend")
    public static final class C12530o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70503h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$o$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ VideoDialActivity f70505a;

            public a(VideoDialActivity videoDialActivity) {
                this.f70505a = videoDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16504d0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                list.getClass();
                List listM79914c = C15520o0.m79914c(list);
                listM79914c.add(0, new C12517b());
                RecyclerView recyclerView = this.f70505a.getMBind().f7771D;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, listM79914c);
                return C20221e0.f100007a;
            }
        }

        public C12530o(InterfaceC2014e<? super C12530o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoDialActivity.this.new C12530o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12530o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70503h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<List<C16504d0>> interfaceC2026dM67949o0 = VideoDialActivity.this.m67822r0().m67949o0();
                a aVar = new a(VideoDialActivity.this);
                this.f70503h = 1;
                if (interfaceC2026dM67949o0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$p */
    public static final class C12531p extends OnBindView<CustomDialog> {
        public C12531p(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m67841a(VideoDialActivity videoDialActivity, CustomDialog customDialog, View view) {
            videoDialActivity.f70466j = null;
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m67842b(WheelView wheelView, CustomDialog customDialog, VideoDialActivity videoDialActivity, View view) {
            String str = (String) wheelView.getCurrentItem();
            str.getClass();
            Integer numM93802v = C19604b0.m93802v(str);
            int iIntValue = numM93802v != null ? numM93802v.intValue() : 4;
            customDialog.dismiss();
            videoDialActivity.m67827w0(iIntValue);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18910f c18910f = new C18910f(2, 4);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18910f, 10));
            Iterator<Integer> it = c18910f.iterator();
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
            wheelView.setDefaultValue(C20771a0.m97544j0(arrayList));
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final VideoDialActivity videoDialActivity = VideoDialActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: om.p2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoDialActivity.C12531p.m67842b(wheelView, customDialog, videoDialActivity, view2);
                }
            });
            ImageView imageView = (ImageView) view.findViewById(R.id.close_iv);
            final VideoDialActivity videoDialActivity2 = VideoDialActivity.this;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: om.q2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoDialActivity.C12531p.m67841a(videoDialActivity2, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$q */
    public static final class C12532q extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$q$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.VideoDialActivity$showProgress$1$onBind$1", m71961f = "VideoDialActivity.kt", m71962l = {781}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70508h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ VideoDialActivity f70509i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70510j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70511k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$q$a$a, reason: collision with other inner class name */
            public static final class C21615a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70512a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70513b;

                public C21615a(ProgressBar progressBar, TextView textView) {
                    this.f70512a = progressBar;
                    this.f70513b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67843a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70512a.setProgress(i10);
                    this.f70513b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67843a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VideoDialActivity videoDialActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70509i = videoDialActivity;
                this.f70510j = progressBar;
                this.f70511k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70509i, this.f70510j, this.f70511k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70508h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M67955u0 = this.f70509i.m67822r0().m67955u0();
                    C21615a c21615a = new C21615a(this.f70510j, this.f70511k);
                    this.f70508h = 1;
                    if (interfaceC2041k0M67955u0.mo1397a(c21615a, this) == objM10689f) {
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

        public C12532q(int i10) {
            super(i10);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            C20852i.m97865d(C1049q.m5330a(VideoDialActivity.this), null, null, new a(VideoDialActivity.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$r */
    public static final class C12533r extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70514f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12533r(ActivityC12919j activityC12919j) {
            super(0);
            this.f70514f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70514f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$s */
    public static final class C12534s extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70515f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12534s(ActivityC12919j activityC12919j) {
            super(0);
            this.f70515f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70515f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$t */
    public static final class C12535t extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70516f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70517g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12535t(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70516f = interfaceC16556a;
            this.f70517g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70516f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70517g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: E0 */
    private final void m67777E0() {
        this.f70465i = CustomDialog.show(new C12532q(R.layout.progress_layout)).setMaskColor(Color.parseColor("#4D000000")).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m67778K(VideoDialActivity videoDialActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        videoDialActivity.m67822r0().m67948n0((C16504d0) aVar.m93082k());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m67779M(VideoDialActivity videoDialActivity, MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q(videoDialActivity.getTAG()).mo80954b("VideoView播放错误: what=" + i10 + ", extra=" + i11, new Object[0]);
        videoDialActivity.m67809D0();
        return true;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67780N(final VideoDialActivity videoDialActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: om.a2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(VideoDialActivity.m67786T((VideoDialActivity.C12517b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C12517b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12517b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12517b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: om.b2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(VideoDialActivity.m67781O((C16504d0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16504d0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16504d0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16504d0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.c2
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return VideoDialActivity.m67788V((C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.delete_bt}, new InterfaceC16571p() { // from class: om.d2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return VideoDialActivity.m67778K(this.f87347a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.video_selection_card, new InterfaceC16571p() { // from class: om.e2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return VideoDialActivity.m67782P(this.f87351a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.video_selection_card_head, new InterfaceC16571p() { // from class: om.f2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return VideoDialActivity.m67784R(this.f87355a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m67781O(C16504d0 c16504d0, int i10) {
        c16504d0.getClass();
        return R.layout.item_video_dial;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67782P(VideoDialActivity videoDialActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C16504d0 c16504d0 = (C16504d0) aVar.m93082k();
        videoDialActivity.m67815S0(c16504d0.m82954d());
        videoDialActivity.m67822r0().m67939B0(c16504d0.m82951a());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static void m67783Q(VideoDialActivity videoDialActivity, View view) {
        videoDialActivity.m67828x0();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m67784R(VideoDialActivity videoDialActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        videoDialActivity.m67828x0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static void m67785S(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setVideoScalingMode(2);
    }

    /* JADX INFO: renamed from: T */
    public static int m67786T(C12517b c12517b, int i10) {
        c12517b.getClass();
        return R.layout.item_video_dial_head;
    }

    /* JADX INFO: renamed from: U */
    public static void m67787U(VideoDialActivity videoDialActivity, ActivityResult activityResult) {
        Intent data;
        Uri data2;
        activityResult.getClass();
        if (activityResult.getResultCode() != -1 || (data = activityResult.getData()) == null || (data2 = data.getData()) == null) {
            return;
        }
        videoDialActivity.m67824t0(data2);
    }

    /* JADX INFO: renamed from: V */
    public static C20221e0 m67788V(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1843ob abstractC1843ob = null;
        AbstractC1869qb abstractC1869qb = null;
        if (itemViewType == R.layout.item_video_dial_head) {
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1869qb.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1869qb)) {
                        objInvoke = null;
                    }
                    AbstractC1869qb abstractC1869qb2 = (AbstractC1869qb) objInvoke;
                    aVar.m93086o(abstractC1869qb2);
                    abstractC1869qb = abstractC1869qb2;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1869qb = (AbstractC1869qb) (interfaceC18964aM93084m instanceof AbstractC1869qb ? interfaceC18964aM93084m : null);
            }
            if (abstractC1869qb != null) {
                ThemeConfig themeConfig = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
                if (themeConfig != null) {
                    int width = themeConfig.getWidth();
                    int height = themeConfig.getHeight();
                    abstractC1869qb.f8650A.getLayoutParams().width = (int) C21307o.m99311b(width * 0.5f);
                    abstractC1869qb.f8650A.getLayoutParams().height = (int) C21307o.m99311b(height * 0.5f);
                }
                ImageView imageView = abstractC1869qb.f8650A;
                imageView.getClass();
                Integer numValueOf = Integer.valueOf(R.mipmap.device_dial_bg);
                InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
                C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(numValueOf), imageView);
                C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
                interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            }
        } else if (itemViewType == R.layout.item_video_dial) {
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1843ob.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1843ob)) {
                        objInvoke2 = null;
                    }
                    AbstractC1843ob abstractC1843ob2 = (AbstractC1843ob) objInvoke2;
                    aVar.m93086o(abstractC1843ob2);
                    abstractC1843ob = abstractC1843ob2;
                } catch (InvocationTargetException unused2) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                abstractC1843ob = (AbstractC1843ob) (interfaceC18964aM93084m2 instanceof AbstractC1843ob ? interfaceC18964aM93084m2 : null);
            }
            if (abstractC1843ob != null) {
                ThemeConfig themeConfig2 = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
                if (themeConfig2 != null) {
                    int width2 = themeConfig2.getWidth();
                    int height2 = themeConfig2.getHeight();
                    abstractC1843ob.f8543A.getLayoutParams().width = (int) C21307o.m99311b(width2 * 0.5f);
                    abstractC1843ob.f8543A.getLayoutParams().height = (int) C21307o.m99311b(height2 * 0.5f);
                }
                C16504d0 c16504d0 = (C16504d0) aVar.m93082k();
                ImageView imageView2 = abstractC1843ob.f8543A;
                imageView2.getClass();
                String strM82954d = c16504d0.m82954d();
                InterfaceC16424r interfaceC16424rM82562a2 = C16402c0.m82562a(imageView2.getContext());
                C1525f.a aVarM8114r2 = C1530k.m8114r(new C1525f.a(imageView2.getContext()).m8040b(strM82954d), imageView2);
                C14177a.m74607f(aVarM8114r2, 1000L);
                C1527h.m8096i(aVarM8114r2, new C13291b(C21307o.m99311b(24.0f)));
                interfaceC16424rM82562a2.mo82643d(aVarM8114r2.m8039a());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: W */
    public static void m67789W(MediaPlayer mediaPlayer) {
        if (mediaPlayer.isLooping()) {
            return;
        }
        mediaPlayer.start();
    }

    /* JADX INFO: renamed from: X */
    public static void m67790X(VideoDialActivity videoDialActivity, View view) {
        videoDialActivity.m67828x0();
    }

    /* JADX INFO: renamed from: Y */
    public static void m67791Y(VideoDialActivity videoDialActivity, ActivityResult activityResult) {
        String stringExtra;
        activityResult.getClass();
        if (activityResult.getResultCode() != -1) {
            C15836a.f84054a.m80962q(videoDialActivity.getTAG()).mo80953a("视频编辑已取消", new Object[0]);
            videoDialActivity.f70466j = null;
            return;
        }
        Intent data = activityResult.getData();
        if (data == null || (stringExtra = data.getStringExtra("output_video_path")) == null) {
            return;
        }
        videoDialActivity.m67823s0(stringExtra);
    }

    /* JADX INFO: renamed from: Z */
    public static void m67792Z(VideoDialActivity videoDialActivity, View view) {
        videoDialActivity.m67822r0().m67941D0();
    }

    /* JADX INFO: renamed from: a0 */
    public static void m67793a0(VideoDialActivity videoDialActivity, View view) {
        videoDialActivity.m67829y0();
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12521f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12522g(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12523h(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12524i(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12525j(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12526k(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12527l(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12528m(null), 3, null);
    }

    private final void setupUI() {
        ThemeConfig themeConfig = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
        if (themeConfig != null) {
            int width = themeConfig.getWidth();
            int height = themeConfig.getHeight();
            float f10 = width * 0.8f;
            getMBind().f7768A.getLayoutParams().width = (int) C21307o.m99311b(f10);
            float f11 = height * 0.8f;
            getMBind().f7768A.getLayoutParams().height = (int) C21307o.m99311b(f11);
            getMBind().f7776I.getLayoutParams().width = (int) C21307o.m99311b(f10);
            getMBind().f7776I.getLayoutParams().height = (int) C21307o.m99311b(f11);
        }
        ImageView imageView = getMBind().f7768A;
        imageView.getClass();
        Integer numValueOf = Integer.valueOf(R.mipmap.device_dial_bg);
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(numValueOf), imageView);
        C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        m67807B0();
        getMBind().f7769B.setOnClickListener(new View.OnClickListener() { // from class: om.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDialActivity.m67792Z(this.f87368a, view);
            }
        });
        getMBind().f7768A.setOnClickListener(new View.OnClickListener() { // from class: om.j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDialActivity.m67783Q(this.f87371a, view);
            }
        });
        getMBind().f7776I.setOnClickListener(new View.OnClickListener() { // from class: om.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDialActivity.m67790X(this.f87373a, view);
            }
        });
        RecyclerView recyclerView = getMBind().f7771D;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: om.l2
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return VideoDialActivity.m67780N(this.f87377a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(C20803r.m97730q(new C12517b()));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12530o(null), 3, null);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m67806A0() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("video/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", this.f70468l);
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
        Intent intentCreateChooser = Intent.createChooser(intent, getString(R.string.badge_select_video_mp4_avi));
        AbstractC13451b<Intent> abstractC13451b = this.f70469m;
        intentCreateChooser.getClass();
        abstractC13451b.m71989a(intentCreateChooser);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m67807B0() {
        getMBind().f7776I.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: om.m2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                VideoDialActivity.m67785S(mediaPlayer);
            }
        });
        getMBind().f7776I.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: om.n2
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return VideoDialActivity.m67779M(this.f87385a, mediaPlayer, i10, i11);
            }
        });
        getMBind().f7776I.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: om.o2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                VideoDialActivity.m67789W(mediaPlayer);
            }
        });
    }

    /* JADX INFO: renamed from: C0 */
    public final void m67808C0() {
        CustomDialog.show(new C12531p(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m67809D0() {
        getMBind().f7768A.setVisibility(0);
        getMBind().f7776I.setVisibility(8);
        getMBind().f7772E.setVisibility(0);
        getMBind().f7774G.setVisibility(0);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m67810F0() {
        getMBind().f7768A.setVisibility(8);
        getMBind().f7776I.setVisibility(0);
        getMBind().f7772E.setVisibility(0);
        getMBind().f7774G.setVisibility(8);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m67811J0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        C15836a.f84054a.m80962q(getTAG()).mo80953a("AVI推送文件已准备: " + str, new Object[0]);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m67812N0(int i10) {
        if (i10 > 0) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("转换进度: " + i10 + "%", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m67813Q0(C12537b.c cVar) {
        int i10 = C12519d.f70475b[cVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                getMBind().f7769B.setText("视频转换中...");
                getMBind().f7769B.setEnabled(false);
                C15836a.f84054a.m80962q(getTAG()).mo80953a("视频转换开始", new Object[0]);
            } else if (i10 == 3) {
                getMBind().f7769B.setText("开始推送");
                getMBind().f7769B.setEnabled(true);
                C15836a.f84054a.m80962q(getTAG()).mo80953a("视频转换成功", new Object[0]);
            } else {
                if (i10 != 4) {
                    C16666h.m83504a();
                    return;
                }
                getMBind().f7769B.setText("转换失败");
                getMBind().f7769B.setEnabled(false);
                C15836a.f84054a.m80962q(getTAG()).mo80954b("视频转换失败", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m67814R0(String str) {
        if (str != null) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("转换后视频路径: ".concat(str), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m67815S0(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(getTAG()).mo80953a("更新MP4预览显示: " + str, new Object[0]);
        try {
            File file = new File(str);
            if (!file.exists()) {
                aVar.m80962q(getTAG()).mo80959n("MP4文件不存在: " + str, new Object[0]);
                return;
            }
            Uri uriFromFile = Uri.fromFile(file);
            getMBind().f7776I.setVideoURI(uriFromFile);
            m67810F0();
            getMBind().f7776I.m69636i();
            aVar.m80962q(getTAG()).mo80953a("开始播放MP4预览: " + uriFromFile, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "播放MP4预览失败", new Object[0]);
            m67809D0();
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m67816T0(C12537b.d dVar) {
        int i10 = C12519d.f70474a[dVar.ordinal()];
        if (i10 == 1) {
            getMBind().f7769B.setText("开始推送");
            getMBind().f7769B.setEnabled(true);
            return;
        }
        if (i10 == 2) {
            getMBind().f7769B.setText("推送中...");
            getMBind().f7769B.setEnabled(false);
            m67777E0();
            return;
        }
        if (i10 == 3) {
            getMBind().f7769B.setText("推送成功");
            getMBind().f7769B.setEnabled(true);
            CustomDialog customDialog = this.f70465i;
            if (customDialog != null) {
                customDialog.dismiss();
                return;
            }
            return;
        }
        if (i10 != 4) {
            C16666h.m83504a();
            return;
        }
        getMBind().f7769B.setText("推送失败");
        getMBind().f7769B.setEnabled(true);
        CustomDialog customDialog2 = this.f70465i;
        if (customDialog2 != null) {
            customDialog2.dismiss();
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final void m67817U0(Uri uri) {
        if (uri == null) {
            m67809D0();
            getMBind().f7776I.m69637j();
            return;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(getTAG()).mo80953a("更新视频显示: " + uri, new Object[0]);
        try {
            getMBind().f7776I.setVideoURI(uri);
            m67810F0();
            getMBind().f7776I.m69636i();
            aVar.m80962q(getTAG()).mo80953a("开始播放视频: " + uri, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "设置视频播放失败", new Object[0]);
            m67809D0();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_video_dial;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f7773F.f8961D;
        toolbar.getClass();
        m66921J("视频表盘", toolbar);
        getMBind().f7773F.f8958A.setVisibility(0);
        getMBind().f7773F.f8958A.setImageResource(R.mipmap.reset_icon);
        getMBind().f7773F.f8958A.setOnClickListener(new View.OnClickListener() { // from class: om.h2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDialActivity.m67793a0(this.f87364a, view);
            }
        });
        m67826v0();
        setupUI();
        observeViewModel();
        C17762r.f90892k1.m86958a().m86931t2();
        m67818n0();
    }

    /* JADX INFO: renamed from: n0 */
    public final void m67818n0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12520e(null), 3, null);
    }

    /* JADX INFO: renamed from: o0 */
    public final String m67819o0(Uri uri) {
        String string;
        int columnIndex;
        try {
            Cursor cursorQuery = getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return "unknown.mp4";
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (!cursor2.moveToFirst() || (columnIndex = cursor2.getColumnIndex("_display_name")) < 0 || (string = cursor2.getString(columnIndex)) == null) {
                    string = "unknown.mp4";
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
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "获取文件名失败", new Object[0]);
            return "unknown.mp4";
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getMBind().f7776I.m69637j();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (getMBind().f7776I.getVisibility() == 0 && getMBind().f7776I.m69633e()) {
            getMBind().f7776I.m69634f();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (getMBind().f7776I.getVisibility() != 0 || getMBind().f7776I.m69633e()) {
            return;
        }
        getMBind().f7776I.m69635g();
    }

    /* JADX INFO: renamed from: p0 */
    public final long m67820p0(Uri uri) {
        Long lM93804x;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            long jLongValue = (strExtractMetadata == null || (lM93804x = C19604b0.m93804x(strExtractMetadata)) == null) ? 0L : lM93804x.longValue();
            mediaMetadataRetriever.release();
            return jLongValue;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "获取视频时长失败", new Object[0]);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final String m67821q0(Uri uri) {
        try {
            String string = uri.toString();
            string.getClass();
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return string;
            }
            try {
                C15836a.f84054a.m80962q(getTAG()).mo80953a("视频文件验证成功，可正常访问", new Object[0]);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(inputStreamOpenInputStream, null);
                return string;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(inputStreamOpenInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "获取视频路径失败", new Object[0]);
            String string2 = uri.toString();
            string2.getClass();
            return string2;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final C12537b m67822r0() {
        return (C12537b) this.f70464h.getValue();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m67823s0(String str) {
        try {
            if (new File(str).exists()) {
                C15836a.f84054a.m80962q(getTAG()).mo80953a("收到编辑后的视频: " + str, new Object[0]);
                m67822r0().m67959y0(this, str, m67822r0().m67957w0().getValue().intValue());
                return;
            }
            C15836a.f84054a.m80962q(getTAG()).mo80954b("编辑后的视频文件不存在: " + str, new Object[0]);
            PopTip.show(getString(R.string.badge_error_file_not_exist)).iconError();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "处理编辑后的视频失败", new Object[0]);
            PopTip.show(getString(R.string.badge_error_video_processing)).iconError();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m67824t0(Uri uri) {
        try {
            if (m67822r0().m67943F0(this, uri)) {
                String strM67819o0 = m67819o0(uri);
                EnumC12518c enumC12518cM67830z0 = m67830z0(uri, strM67819o0);
                if (enumC12518cM67830z0 == null) {
                    C15836a.f84054a.m80962q(getTAG()).mo80959n("拒绝非MP4/AVI格式文件: " + strM67819o0, new Object[0]);
                    PopTip.show(getString(R.string.badge_error_video_format_not_supported)).iconError();
                    return;
                }
                long jM67820p0 = m67820p0(uri);
                if (jM67820p0 < 2000) {
                    String string = getString(R.string.badge_error_video_duration_short, 2, Long.valueOf(jM67820p0 / ((long) 1000)));
                    string.getClass();
                    PopTip.show(string).iconError();
                    C15836a.f84054a.m80962q(getTAG()).mo80959n("视频时长不足: " + jM67820p0 + "ms", new Object[0]);
                    return;
                }
                this.f70466j = uri;
                m67808C0();
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(getTAG()).mo80953a("选中视频URI: " + uri, new Object[0]);
                aVar.m80962q(getTAG()).mo80953a("视频文件路径: " + m67821q0(uri), new Object[0]);
                aVar.m80962q(getTAG()).mo80953a("视频格式: " + enumC12518cM67830z0, new Object[0]);
                aVar.m80962q(getTAG()).mo80953a("视频时长: " + jM67820p0 + "ms", new Object[0]);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "处理选中视频失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m67825u0(C12537b.e eVar) {
        if (eVar instanceof C12537b.e.f) {
            return;
        }
        if (eVar instanceof C12537b.e.C21621e) {
            PopTip.show(((C12537b.e.C21621e) eVar).m67965a()).iconError();
            return;
        }
        if (C15526s.m79938b(eVar, C12537b.e.g.f70690a)) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("视频选择成功", new Object[0]);
            return;
        }
        if (C15526s.m79938b(eVar, C12537b.e.b.f70685a)) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("视频转换开始", new Object[0]);
            return;
        }
        if (!C15526s.m79938b(eVar, C12537b.e.a.f70684a)) {
            if (C15526s.m79938b(eVar, C12537b.e.c.f70686a)) {
                C15836a.f84054a.m80962q(getTAG()).mo80953a("表盘推送完成", new Object[0]);
                return;
            } else if (C15526s.m79938b(eVar, C12537b.e.d.f70687a)) {
                C15836a.f84054a.m80962q(getTAG()).mo80953a("重置操作完成", new Object[0]);
                return;
            } else {
                C16666h.m83504a();
                return;
            }
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(getTAG()).mo80956h("=== 收到ConvertComplete事件 ===", new Object[0]);
        String value = m67822r0().m67953s0().getValue();
        String value2 = m67822r0().m67952r0().getValue();
        if (value != null && value2 != null) {
            aVar.m80962q(getTAG()).mo80956h("双格式转换完成 - MP4: " + value + ", AVI: " + value2, new Object[0]);
            return;
        }
        if (value != null) {
            aVar.m80962q(getTAG()).mo80959n("仅MP4转换成功 - ".concat(value), new Object[0]);
        } else if (value2 != null) {
            aVar.m80962q(getTAG()).mo80959n("仅AVI转换成功 - ".concat(value2), new Object[0]);
        } else {
            aVar.m80962q(getTAG()).mo80954b("转换完成事件收到，但两个文件路径都为空", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m67826v0() {
        InterfaceC16424r.a aVar = new InterfaceC16424r.a(this);
        C16411h.a aVar2 = new C16411h.a();
        aVar2.m82590e(new C14179c.a());
        aVar.m82648d(aVar2.m82597l()).m82647c();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m67827w0(int i10) {
        Uri uri = this.f70466j;
        if (uri == null) {
            return;
        }
        this.f70466j = null;
        m67822r0().m67940C0(i10);
        Intent intent = new Intent(this, (Class<?>) VideoEditActivity.class);
        intent.putExtra("video_path", uri.toString());
        intent.putExtra("target_duration", ((long) i10) * 1000);
        this.f70467k.m71989a(intent);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m67828x0() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_VIDEO).request(new C12529n());
    }

    /* JADX INFO: renamed from: y0 */
    public final void m67829y0() {
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(getTAG()).mo80953a("开始重置UI到默认状态", new Object[0]);
            getMBind().f7776I.m69637j();
            m67809D0();
            m67816T0(C12537b.d.IDLE);
            m67813Q0(C12537b.c.IDLE);
            m67822r0().m67960z0();
            aVar.m80962q(getTAG()).mo80953a("UI重置完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "重置操作失败", new Object[0]);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r3.equals("video/msvideo") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (r3.equals("video/avi") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        if (r3.equals("video/x-msvideo") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        return com.zijun.zrun.p266ui.device.dial.VideoDialActivity.EnumC12518c.f70471b;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC12518c m67830z0(Uri uri, String str) {
        String lowerCase;
        String strM93894Z0 = C19614g0.m93894Z0(str, '.', "");
        Locale locale = Locale.ROOT;
        String lowerCase2 = strM93894Z0.toLowerCase(locale);
        lowerCase2.getClass();
        if (C15526s.m79938b(lowerCase2, "mp4")) {
            return EnumC12518c.MP4;
        }
        if (C15526s.m79938b(lowerCase2, "avi")) {
            return EnumC12518c.AVI;
        }
        String type = getContentResolver().getType(uri);
        if (type != null) {
            lowerCase = type.toLowerCase(locale);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1079884372:
                    break;
                case 1331836736:
                    break;
                case 1331848029:
                    if (lowerCase.equals("video/mp4")) {
                        return EnumC12518c.MP4;
                    }
                    break;
                case 1334396161:
                    break;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.VideoDialActivity$a */
    public static final class C12516a {
        public /* synthetic */ C12516a(C15509j c15509j) {
            this();
        }

        public C12516a() {
        }
    }
}
