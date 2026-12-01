package com.zijun.zrun.p266ui.device.music;

import android.app.Application;
import android.database.Cursor;
import android.net.Uri;
import android.os.FileObserver;
import androidx.lifecycle.C1013a;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.EnumC2240a0;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.baidu.platform.comapi.UIMsg;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.watchtool.util.WatchTestConstant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jo.C15098b;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16190u3;
import nl.C16520s;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p585ql.C17732f0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12588a extends C1013a {

    /* JADX INFO: renamed from: H */
    public static final b f70939H = new b(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2026d<List<C12589b>> f70940A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2058w<Integer> f70941B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2041k0<Integer> f70942C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2058w<Integer> f70943D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2041k0<Integer> f70944E;

    /* JADX INFO: renamed from: F */
    public final Map<String, FileStruct> f70945F;

    /* JADX INFO: renamed from: G */
    public String f70946G;

    /* JADX INFO: renamed from: r */
    public final File f70947r;

    /* JADX INFO: renamed from: s */
    public FileObserver f70948s;

    /* JADX INFO: renamed from: t */
    public C17732f0.b f70949t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<Boolean> f70950u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Boolean> f70951v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2057v<c> f70952w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2021a0<c> f70953x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2026d<List<C16520s>> f70954y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2058w<List<C16520s>> f70955z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$1", m71961f = "LocalMusicViewModel.kt", m71962l = {UMErrorCode.E_UM_BE_EMPTY_URL_PATH}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70956h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f70957i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$a$a, reason: collision with other inner class name */
        public static final class C21629a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12588a f70959a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC20877n0 f70960b;

            public C21629a(C12588a c12588a, InterfaceC20877n0 interfaceC20877n0) {
                this.f70959a = c12588a;
                this.f70960b = interfaceC20877n0;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68199a(byte b10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q("LocalMusicViewModel").mo80956h("📡 收到设备回复0xDC，开始上传文件", new Object[0]);
                String str = this.f70959a.f70946G;
                if (str != null) {
                    this.f70959a.m68193X(str);
                } else {
                    C12588a c12588a = this.f70959a;
                    aVar.m80962q("LocalMusicViewModel").mo80959n("⚠️ 待上传文件路径为空", new Object[0]);
                    Object objEmit = c12588a.f70952w.emit(new c.e("上传文件路径为空"), interfaceC2014e);
                    if (objEmit == C2524c.m10689f()) {
                        return objEmit;
                    }
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68199a(((Number) obj).byteValue(), interfaceC2014e);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$a$b */
        public static final class b implements InterfaceC2026d<Byte> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2026d f70961a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$a$b$a, reason: collision with other inner class name */
            public static final class C21630a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2028e f70962a;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$a$b$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$1$invokeSuspend$$inlined$filter$1$2", m71961f = "LocalMusicViewModel.kt", m71962l = {50}, m71963m = "emit")
                public static final class C21631a extends AbstractC13433d {

                    /* JADX INFO: renamed from: h */
                    public /* synthetic */ Object f70963h;

                    /* JADX INFO: renamed from: i */
                    public int f70964i;

                    /* JADX INFO: renamed from: j */
                    public Object f70965j;

                    /* JADX INFO: renamed from: k */
                    public Object f70966k;

                    /* JADX INFO: renamed from: m */
                    public Object f70968m;

                    /* JADX INFO: renamed from: n */
                    public Object f70969n;

                    /* JADX INFO: renamed from: o */
                    public int f70970o;

                    public C21631a(InterfaceC2014e interfaceC2014e) {
                        super(interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) {
                        this.f70963h = obj;
                        this.f70964i |= Integer.MIN_VALUE;
                        return C21630a.this.emit(null, this);
                    }
                }

                public C21630a(InterfaceC2028e interfaceC2028e) {
                    this.f70962a = interfaceC2028e;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p035bp.InterfaceC2028e
                public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                    C21631a c21631a;
                    if (interfaceC2014e instanceof C21631a) {
                        c21631a = (C21631a) interfaceC2014e;
                        int i10 = c21631a.f70964i;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c21631a.f70964i = i10 - Integer.MIN_VALUE;
                        } else {
                            c21631a = new C21631a(interfaceC2014e);
                        }
                    } else {
                        c21631a = new C21631a(interfaceC2014e);
                    }
                    Object obj2 = c21631a.f70963h;
                    Object objM10689f = C2524c.m10689f();
                    int i11 = c21631a.f70964i;
                    if (i11 == 0) {
                        C20234p.m95621b(obj2);
                        InterfaceC2028e interfaceC2028e = this.f70962a;
                        if (((Number) obj).byteValue() == -36) {
                            c21631a.f70965j = C13441l.m71974a(obj);
                            c21631a.f70966k = C13441l.m71974a(c21631a);
                            c21631a.f70968m = C13441l.m71974a(obj);
                            c21631a.f70969n = C13441l.m71974a(interfaceC2028e);
                            c21631a.f70970o = 0;
                            c21631a.f70964i = 1;
                            if (interfaceC2028e.emit(obj, c21631a) == objM10689f) {
                                return objM10689f;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj2);
                    }
                    return C20221e0.f100007a;
                }
            }

            public b(InterfaceC2026d interfaceC2026d) {
                this.f70961a = interfaceC2026d;
            }

            @Override // p035bp.InterfaceC2026d
            /* JADX INFO: renamed from: a */
            public Object mo1397a(InterfaceC2028e<? super Byte> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                Object objMo1397a = this.f70961a.mo1397a(new C21630a(interfaceC2028e), interfaceC2014e);
                return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = C12588a.this.new a(interfaceC2014e);
            aVar.f70957i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f70957i;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70956h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C17762r.f90892k1.m86958a().m86793I1());
                C21629a c21629a = new C21629a(C12588a.this, interfaceC20877n0);
                this.f70957i = C13441l.m71974a(interfaceC20877n0);
                this.f70956h = 1;
                if (bVar.mo1397a(c21629a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$copyMusicFile$1", m71961f = "LocalMusicViewModel.kt", m71962l = {802, 824, 825, 828}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70978h;

        /* JADX INFO: renamed from: i */
        public int f70979i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Uri f70981k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$copyMusicFile$1$1", m71961f = "LocalMusicViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70982h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12588a f70983i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f70984j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12588a c12588a, Uri uri, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70983i = c12588a;
                this.f70984j = uri;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70983i, this.f70984j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f70982h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                String strM68185P = this.f70983i.m68185P(this.f70984j);
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q("LocalMusicViewModel").mo80956h("开始复制音乐文件: " + strM68185P, new Object[0]);
                File file = new File(this.f70983i.f70947r, strM68185P);
                InputStream inputStreamOpenInputStream = this.f70983i.getApplication().getContentResolver().openInputStream(this.f70984j);
                if (inputStreamOpenInputStream != null) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            long jM78091b = C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                            C15099c.m78093a(fileOutputStream, null);
                            C13431b.m71959f(jM78091b);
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
                aVar.m80962q("LocalMusicViewModel").mo80956h("文件复制成功: " + file.getAbsolutePath(), new Object[0]);
                this.f70983i.m68194Y();
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Uri uri, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70981k = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12588a.this.new d(this.f70981k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
        
            if (r12.emit(r2, r11) == r1) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
        
            if (r2.emit(r4, r11) == r1) goto L34;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70979i;
            try {
                try {
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C12588a.this.f70950u.setValue(C13431b.m71954a(true));
                        AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                        a aVar = new a(C12588a.this, this.f70981k, null);
                        this.f70979i = 1;
                        if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) == objM10689f) {
                        }
                        return objM10689f;
                    }
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                    } else if (i10 == 2) {
                        C20234p.m95621b(obj);
                        InterfaceC2057v interfaceC2057v = C12588a.this.f70952w;
                        c.a aVar2 = c.a.f70971a;
                        this.f70979i = 3;
                    } else if (i10 == 3) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 4) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    C12588a.this.f70950u.setValue(C13431b.m71954a(false));
                    return C20221e0.f100007a;
                    InterfaceC2057v interfaceC2057v2 = C12588a.this.f70952w;
                    c.f fVar = new c.f("音乐添加成功");
                    this.f70979i = 2;
                    if (interfaceC2057v2.emit(fVar, this) != objM10689f) {
                        InterfaceC2057v interfaceC2057v3 = C12588a.this.f70952w;
                        c.a aVar3 = c.a.f70971a;
                        this.f70979i = 3;
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "复制音乐文件失败", new Object[0]);
                    InterfaceC2057v interfaceC2057v4 = C12588a.this.f70952w;
                    c.e eVar = new c.e("添加音乐失败: " + e10.getMessage());
                    this.f70978h = C13441l.m71974a(e10);
                    this.f70979i = 4;
                }
                return objM10689f;
            } catch (Throwable th2) {
                C12588a.this.f70950u.setValue(C13431b.m71954a(false));
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteDeviceFile$1", m71961f = "LocalMusicViewModel.kt", m71962l = {452, 502}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f70985h;

        /* JADX INFO: renamed from: i */
        public Object f70986i;

        /* JADX INFO: renamed from: j */
        public int f70987j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12589b f70988k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C12588a f70989l;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$e$a */
        public static final class a implements DeleteCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12588a f70990a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FileStruct f70991b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f70992c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C12589b f70993d;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$e$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteDeviceFile$1$1$onError$1", m71961f = "LocalMusicViewModel.kt", m71962l = {473}, m71963m = "invokeSuspend")
            public static final class C21633a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70994h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f70995i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FileStruct f70996j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C12588a f70997k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21633a(int i10, FileStruct fileStruct, C12588a c12588a, InterfaceC2014e<? super C21633a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70995i = i10;
                    this.f70996j = fileStruct;
                    this.f70997k = c12588a;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21633a(this.f70995i, this.f70996j, this.f70997k, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21633a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70994h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C15836a.b bVarM80962q = C15836a.f84054a.m80962q("LocalMusicViewModel");
                        int i11 = this.f70995i;
                        FileStruct fileStruct = this.f70996j;
                        bVarM80962q.mo80954b("❌ 文件删除失败: code=" + i11 + ", file=" + (fileStruct != null ? fileStruct.getName() : null), new Object[0]);
                        InterfaceC2057v interfaceC2057v = this.f70997k.f70952w;
                        c.e eVar = new c.e("删除失败: code=" + this.f70995i);
                        this.f70994h = 1;
                        if (interfaceC2057v.emit(eVar, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$e$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteDeviceFile$1$1$onFinish$1", m71961f = "LocalMusicViewModel.kt", m71962l = {492, 494}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public Object f70998h;

                /* JADX INFO: renamed from: i */
                public int f70999i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FileStruct f71000j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C12588a f71001k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ String f71002l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ C12589b f71003m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(FileStruct fileStruct, C12588a c12588a, String str, C12589b c12589b, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71000j = fileStruct;
                    this.f71001k = c12588a;
                    this.f71002l = str;
                    this.f71003m = c12589b;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f71000j, this.f71001k, this.f71002l, this.f71003m, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x00ab, code lost:
                
                    if (r8.emit(r1, r7) == r0) goto L23;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x00c5, code lost:
                
                    if (r8.emit(r1, r7) == r0) goto L23;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x00c7, code lost:
                
                    return r0;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70999i;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("✅ 删除操作完成: " + this.f71000j.getName(), new Object[0]);
                        Iterable iterable = (Iterable) this.f71001k.f70955z.getValue();
                        String str = this.f71002l;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : iterable) {
                            if (!C15526s.m79938b(((C16520s) obj2).m83061c(), str)) {
                                arrayList.add(obj2);
                            }
                        }
                        this.f71001k.f70955z.setValue(arrayList);
                        this.f71001k.f70945F.remove(this.f71002l);
                        boolean zM68211d = this.f71003m.m68211d();
                        C12588a c12588a = this.f71001k;
                        if (zM68211d) {
                            InterfaceC2057v interfaceC2057v = c12588a.f70952w;
                            c.f fVar = new c.f("设备文件已删除（本地保留）");
                            this.f70998h = C13441l.m71974a(arrayList);
                            this.f70999i = 1;
                        } else {
                            InterfaceC2057v interfaceC2057v2 = c12588a.f70952w;
                            c.f fVar2 = new c.f("删除成功");
                            this.f70998h = C13441l.m71974a(arrayList);
                            this.f70999i = 2;
                        }
                    } else {
                        if (i10 != 1 && i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(C12588a c12588a, FileStruct fileStruct, String str, C12589b c12589b) {
                this.f70990a = c12588a;
                this.f70991b = fileStruct;
                this.f70992c = str;
                this.f70993d = c12589b;
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onError(int i10, FileStruct fileStruct) {
                C20852i.m97865d(C1064x0.m5375a(this.f70990a), null, null, new C21633a(i10, fileStruct, this.f70990a, null), 3, null);
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onFinish() {
                C20852i.m97865d(C1064x0.m5375a(this.f70990a), null, null, new b(this.f70991b, this.f70990a, this.f70992c, this.f70993d, null), 3, null);
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onSuccess(FileStruct fileStruct) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("✅ 文件删除成功: " + (fileStruct != null ? fileStruct.getName() : null), new Object[0]);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C12589b c12589b, C12588a c12588a, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70988k = c12589b;
            this.f70989l = c12588a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f70988k, this.f70989l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0117, code lost:
        
            if (r0.emit(r1, r10) == r3) goto L30;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70987j;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String strM68213f = this.f70988k.m68213f();
                FileStruct fileStruct = (FileStruct) this.f70989l.f70945F.get(strM68213f);
                if (fileStruct == null) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 未找到设备文件信息: " + strM68213f, new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f70989l.f70952w;
                    c.e eVar = new c.e("未找到设备文件信息");
                    this.f70985h = C13441l.m71974a(strM68213f);
                    this.f70986i = C13441l.m71974a(fileStruct);
                    this.f70987j = 1;
                    if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                        return objM10689f;
                    }
                    return C20221e0.f100007a;
                }
                if (this.f70988k.m68211d()) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("🗑️ 开始删除设备文件（保留本地）: " + fileStruct.getName(), new Object[0]);
                } else {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("🗑️ 开始删除设备文件: " + fileStruct.getName(), new Object[0]);
                }
                C17732f0.m86447h().m86451f(C20802q.m97718e(fileStruct), new a(this.f70989l, fileStruct, strM68213f, this.f70988k));
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "❌ 删除设备文件异常", new Object[0]);
                InterfaceC2057v interfaceC2057v2 = this.f70989l.f70952w;
                c.e eVar2 = new c.e("删除失败: " + e10.getMessage());
                this.f70985h = C13441l.m71974a(e10);
                this.f70986i = null;
                this.f70987j = 2;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteLocalAndDevice$1", m71961f = "LocalMusicViewModel.kt", m71962l = {572, 580, 642, 648}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71004h;

        /* JADX INFO: renamed from: i */
        public Object f71005i;

        /* JADX INFO: renamed from: j */
        public Object f71006j;

        /* JADX INFO: renamed from: k */
        public int f71007k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C12589b f71008l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C12588a f71009m;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteLocalAndDevice$1$1", m71961f = "LocalMusicViewModel.kt", m71962l = {589, 599}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f71010h;

            /* JADX INFO: renamed from: i */
            public Object f71011i;

            /* JADX INFO: renamed from: j */
            public boolean f71012j;

            /* JADX INFO: renamed from: k */
            public int f71013k;

            /* JADX INFO: renamed from: l */
            public int f71014l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ C12588a f71015m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f71016n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C12589b f71017o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ C15504g0 f71018p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12588a c12588a, String str, C12589b c12589b, C15504g0 c15504g0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71015m = c12588a;
                this.f71016n = str;
                this.f71017o = c12589b;
                this.f71018p = c15504g0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71015m, this.f71016n, this.f71017o, this.f71018p, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
            
                if (r6.mo81705c(r2, r9) == r0) goto L26;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00f9, code lost:
            
                if (r3.mo81705c(r1, r9) == r0) goto L26;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71014l;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    File file = new File(this.f71015m.f70947r, this.f71016n + ".mp3");
                    if (file.exists()) {
                        boolean zDelete = file.delete();
                        if (zDelete) {
                            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("✅ 本地文件已删除: " + file.getName(), new Object[0]);
                            C16520s c16520sM68212e = this.f71017o.m68212e();
                            if (c16520sM68212e != null) {
                                InterfaceC16190u3 interfaceC16190u3Mo66948v = C17726d0.f90531a.m86442b().mo66948v();
                                this.f71010h = C13441l.m71974a(file);
                                this.f71011i = C13441l.m71974a(c16520sM68212e);
                                this.f71012j = zDelete;
                                this.f71013k = 0;
                                this.f71014l = 1;
                            }
                            this.f71018p.f83328a = true;
                        } else {
                            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 本地文件删除失败", new Object[0]);
                        }
                    } else {
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 本地文件不存在，尝试清理数据库", new Object[0]);
                        C16520s c16520sM68212e2 = this.f71017o.m68212e();
                        if (c16520sM68212e2 != null) {
                            InterfaceC16190u3 interfaceC16190u3Mo66948v2 = C17726d0.f90531a.m86442b().mo66948v();
                            this.f71010h = C13441l.m71974a(file);
                            this.f71011i = C13441l.m71974a(c16520sM68212e2);
                            this.f71013k = 0;
                            this.f71014l = 2;
                        }
                        this.f71018p.f83328a = true;
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("💾 数据库记录已删除", new Object[0]);
                    this.f71018p.f83328a = true;
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    this.f71018p.f83328a = true;
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$f$b */
        public static final class b implements DeleteCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12588a f71019a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C15504g0 f71020b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f71021c;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$f$b$a */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteLocalAndDevice$1$2$onError$1", m71961f = "LocalMusicViewModel.kt", m71962l = {619}, m71963m = "invokeSuspend")
            public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71022h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f71023i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C15504g0 f71024j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C12588a f71025k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(int i10, C15504g0 c15504g0, C12588a c12588a, InterfaceC2014e<? super a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71023i = i10;
                    this.f71024j = c15504g0;
                    this.f71025k = c12588a;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new a(this.f71023i, this.f71024j, this.f71025k, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f71022h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 设备文件删除失败: code=" + this.f71023i, new Object[0]);
                        if (this.f71024j.f83328a) {
                            InterfaceC2057v interfaceC2057v = this.f71025k.f70952w;
                            c.f fVar = new c.f("本地已删除，设备删除失败");
                            this.f71022h = 1;
                            if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                                return objM10689f;
                            }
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$f$b$b, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteLocalAndDevice$1$2$onFinish$1", m71961f = "LocalMusicViewModel.kt", m71962l = {635}, m71963m = "invokeSuspend")
            public static final class C21634b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public Object f71026h;

                /* JADX INFO: renamed from: i */
                public int f71027i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C12588a f71028j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f71029k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21634b(C12588a c12588a, String str, InterfaceC2014e<? super C21634b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71028j = c12588a;
                    this.f71029k = str;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21634b(this.f71028j, this.f71029k, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21634b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f71027i;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("✅ 删除操作完成", new Object[0]);
                        Iterable iterable = (Iterable) this.f71028j.f70955z.getValue();
                        String str = this.f71029k;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : iterable) {
                            if (!C15526s.m79938b(((C16520s) obj2).m83061c(), str)) {
                                arrayList.add(obj2);
                            }
                        }
                        this.f71028j.f70955z.setValue(arrayList);
                        this.f71028j.f70945F.remove(this.f71029k);
                        InterfaceC2057v interfaceC2057v = this.f71028j.f70952w;
                        c.f fVar = new c.f("全部删除成功");
                        this.f71026h = C13441l.m71974a(arrayList);
                        this.f71027i = 1;
                        if (interfaceC2057v.emit(fVar, this) == objM10689f) {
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

            public b(C12588a c12588a, C15504g0 c15504g0, String str) {
                this.f71019a = c12588a;
                this.f71020b = c15504g0;
                this.f71021c = str;
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onError(int i10, FileStruct fileStruct) {
                C20852i.m97865d(C1064x0.m5375a(this.f71019a), null, null, new a(i10, this.f71020b, this.f71019a, null), 3, null);
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onFinish() {
                C20852i.m97865d(C1064x0.m5375a(this.f71019a), null, null, new C21634b(this.f71019a, this.f71021c, null), 3, null);
            }

            @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
            public void onSuccess(FileStruct fileStruct) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("✅ 设备文件删除成功: " + (fileStruct != null ? fileStruct.getName() : null), new Object[0]);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C12589b c12589b, C12588a c12588a, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71008l = c12589b;
            this.f71009m = c12588a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new f(this.f71008l, this.f71009m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00ba A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:17:0x0049, B:32:0x00ac, B:34:0x00ba, B:35:0x00ce, B:37:0x00df, B:20:0x0051, B:43:0x013a, B:23:0x0059, B:25:0x0067, B:28:0x0071, B:40:0x0107), top: B:50:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00ce A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:17:0x0049, B:32:0x00ac, B:34:0x00ba, B:35:0x00ce, B:37:0x00df, B:20:0x0051, B:43:0x013a, B:23:0x0059, B:25:0x0067, B:28:0x0071, B:40:0x0107), top: B:50:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00df A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:12:0x0039, B:17:0x0049, B:32:0x00ac, B:34:0x00ba, B:35:0x00ce, B:37:0x00df, B:20:0x0051, B:43:0x013a, B:23:0x0059, B:25:0x0067, B:28:0x0071, B:40:0x0107), top: B:50:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0106  */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0178, code lost:
        
            if (r2.emit(r4, r17) == r3) goto L47;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            C15504g0 c15504g0;
            FileStruct fileStruct;
            InterfaceC2057v interfaceC2057v;
            c.f fVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71007k;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 2) {
                        c15504g0 = (C15504g0) this.f71005i;
                        str = (String) this.f71004h;
                        C20234p.m95621b(obj);
                        fileStruct = (FileStruct) this.f71009m.f70945F.get(str);
                        if (fileStruct != null) {
                            C17732f0.m86447h().m86451f(C20802q.m97718e(fileStruct), new b(this.f71009m, c15504g0, str));
                        } else {
                            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 未找到设备文件信息", new Object[0]);
                            if (c15504g0.f83328a) {
                                interfaceC2057v = this.f71009m.f70952w;
                                fVar = new c.f("本地已删除");
                                this.f71004h = C13441l.m71974a(str);
                                this.f71005i = C13441l.m71974a(c15504g0);
                                this.f71006j = C13441l.m71974a(fileStruct);
                                this.f71007k = 3;
                                if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                                    return objM10689f;
                                }
                            }
                        }
                    } else if (i10 == 3) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 4) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String strM68213f = this.f71008l.m68213f();
                if (!this.f71008l.m68211d() || !this.f71008l.m68210c()) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 本地或设备文件不存在: " + strM68213f, new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = this.f71009m.f70952w;
                    c.e eVar = new c.e("文件状态异常");
                    this.f71004h = C13441l.m71974a(strM68213f);
                    this.f71007k = 1;
                    if (interfaceC2057v2.emit(eVar, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("🗑️ 开始删除本地+设备文件: " + strM68213f, new Object[0]);
                C15504g0 c15504g1 = new C15504g0();
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f71009m, strM68213f, this.f71008l, c15504g1, null);
                this.f71004h = strM68213f;
                this.f71005i = c15504g1;
                this.f71007k = 2;
                if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) != objM10689f) {
                    str = strM68213f;
                    c15504g0 = c15504g1;
                    fileStruct = (FileStruct) this.f71009m.f70945F.get(str);
                    if (fileStruct != null) {
                        C17732f0.m86447h().m86451f(C20802q.m97718e(fileStruct), new b(this.f71009m, c15504g0, str));
                    } else {
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 未找到设备文件信息", new Object[0]);
                        if (c15504g0.f83328a) {
                            interfaceC2057v = this.f71009m.f70952w;
                            fVar = new c.f("本地已删除");
                            this.f71004h = C13441l.m71974a(str);
                            this.f71005i = C13441l.m71974a(c15504g0);
                            this.f71006j = C13441l.m71974a(fileStruct);
                            this.f71007k = 3;
                            if (interfaceC2057v.emit(fVar, this) == objM10689f) {
                            }
                        }
                    }
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "❌ 删除文件异常", new Object[0]);
                InterfaceC2057v interfaceC2057v3 = this.f71009m.f70952w;
                c.e eVar2 = new c.e("删除失败: " + e10.getMessage());
                this.f71004h = C13441l.m71974a(e10);
                this.f71005i = null;
                this.f71006j = null;
                this.f71007k = 4;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteLocalFile$1", m71961f = "LocalMusicViewModel.kt", m71962l = {519, UIMsg.MsgDefine.MSG_MSG_CENTER, UIMsg.MsgDefine.MSG_LOG_GESTURE, 555}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71030h;

        /* JADX INFO: renamed from: i */
        public int f71031i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12589b f71032j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12588a f71033k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$deleteLocalFile$1$1", m71961f = "LocalMusicViewModel.kt", m71962l = {535, 546}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f71034h;

            /* JADX INFO: renamed from: i */
            public Object f71035i;

            /* JADX INFO: renamed from: j */
            public boolean f71036j;

            /* JADX INFO: renamed from: k */
            public int f71037k;

            /* JADX INFO: renamed from: l */
            public int f71038l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ C12588a f71039m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f71040n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C12589b f71041o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12588a c12588a, String str, C12589b c12589b, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71039m = c12588a;
                this.f71040n = str;
                this.f71041o = c12589b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71039m, this.f71040n, this.f71041o, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x00a4, code lost:
            
                if (r6.mo81705c(r2, r10) == r0) goto L28;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0121, code lost:
            
                if (r3.mo81705c(r1, r10) == r0) goto L28;
             */
            @Override // p314eo.AbstractC13430a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Exception {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71038l;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("💾 数据库记录已删除", new Object[0]);
                        return C20221e0.f100007a;
                    }
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                File file = new File(this.f71039m.f70947r, this.f71040n + ".mp3");
                if (file.exists()) {
                    boolean zDelete = file.delete();
                    if (!zDelete) {
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 文件删除失败: " + file.getName(), new Object[0]);
                        throw new Exception("文件删除失败");
                    }
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("✅ 本地文件已删除: " + file.getName(), new Object[0]);
                    C16520s c16520sM68212e = this.f71041o.m68212e();
                    if (c16520sM68212e == null) {
                        return null;
                    }
                    InterfaceC16190u3 interfaceC16190u3Mo66948v = C17726d0.f90531a.m86442b().mo66948v();
                    this.f71034h = C13441l.m71974a(file);
                    this.f71035i = C13441l.m71974a(c16520sM68212e);
                    this.f71036j = zDelete;
                    this.f71037k = 0;
                    this.f71038l = 1;
                } else {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 文件不存在: " + file.getName(), new Object[0]);
                    C16520s c16520sM68212e2 = this.f71041o.m68212e();
                    if (c16520sM68212e2 == null) {
                        return null;
                    }
                    InterfaceC16190u3 interfaceC16190u3Mo66948v2 = C17726d0.f90531a.m86442b().mo66948v();
                    this.f71034h = C13441l.m71974a(file);
                    this.f71035i = C13441l.m71974a(c16520sM68212e2);
                    this.f71037k = 0;
                    this.f71038l = 2;
                }
                return objM10689f;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C12589b c12589b, C12588a c12588a, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71032j = c12589b;
            this.f71033k = c12588a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f71032j, this.f71033k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00de, code lost:
        
            if (r12.emit(r1, r11) == r2) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0117, code lost:
        
            if (r0.emit(r1, r11) == r2) goto L39;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71031i;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 2) {
                        str = (String) this.f71030h;
                        C20234p.m95621b(obj);
                        InterfaceC2057v interfaceC2057v = this.f71033k.f70952w;
                        c.f fVar = new c.f("删除成功");
                        this.f71030h = C13441l.m71974a(str);
                        this.f71031i = 3;
                    } else if (i10 == 3) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 4) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String strM68213f = this.f71032j.m68213f();
                if (!this.f71032j.m68211d()) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 本地不存在该文件: " + strM68213f, new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = this.f71033k.f70952w;
                    c.e eVar = new c.e("本地不存在该文件");
                    this.f71030h = C13441l.m71974a(strM68213f);
                    this.f71031i = 1;
                    if (interfaceC2057v2.emit(eVar, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("🗑️ 开始删除本地文件: " + strM68213f, new Object[0]);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f71033k, strM68213f, this.f71032j, null);
                this.f71030h = C13441l.m71974a(strM68213f);
                this.f71031i = 2;
                if (C20842g.m97842g(abstractC20858j0M97804b, aVar, this) != objM10689f) {
                    str = strM68213f;
                    InterfaceC2057v interfaceC2057v3 = this.f71033k.f70952w;
                    c.f fVar2 = new c.f("删除成功");
                    this.f71030h = C13441l.m71974a(str);
                    this.f71031i = 3;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "❌ 删除本地文件异常", new Object[0]);
                InterfaceC2057v interfaceC2057v4 = this.f71033k.f70952w;
                c.e eVar2 = new c.e("删除失败: " + e10.getMessage());
                this.f71030h = C13441l.m71974a(e10);
                this.f71031i = 4;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$musicDisplayList$1", m71961f = "LocalMusicViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16572q<List<? extends C16520s>, List<? extends C16520s>, InterfaceC2014e<? super List<? extends C12589b>>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71042h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71043i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f71044j;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(3, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            List list = (List) this.f71043i;
            List list2 = (List) this.f71044j;
            C2524c.m10689f();
            if (this.f71042h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            return C12589b.f71089g.m68215a(C20771a0.m97548n0(list, list2));
        }

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<C16520s> list, List<C16520s> list2, InterfaceC2014e<? super List<C12589b>> interfaceC2014e) {
            h hVar = new h(interfaceC2014e);
            hVar.f71043i = list;
            hVar.f71044j = list2;
            return hVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$processDeviceMusicFiles$2", m71961f = "LocalMusicViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71045h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<FileStruct> f71046i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12588a f71047j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<? extends FileStruct> list, C12588a c12588a, InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71046i = list;
            this.f71047j = c12588a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new i(this.f71046i, this.f71047j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<C16520s> listM97725l;
            C2524c.m10689f();
            if (this.f71045h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                List<FileStruct> list = this.f71046i;
                if (list != null) {
                    C12588a c12588a = this.f71047j;
                    listM97725l = new ArrayList();
                    for (FileStruct fileStruct : list) {
                        C16520s c16520s = null;
                        if (fileStruct != null) {
                            String name = fileStruct.getName();
                            name.getClass();
                            if (C19606c0.m93813F(name, ".mp3", true)) {
                                String strM93916k1 = C19614g0.m93916k1(name, ".", null, 2, null);
                                c12588a.f70945F.put(strM93916k1, fileStruct);
                                c16520s = new C16520s(0, strM93916k1, "device://" + name, System.currentTimeMillis(), false, 1, 1, null);
                            }
                        }
                        if (c16520s != null) {
                            listM97725l.add(c16520s);
                        }
                    }
                } else {
                    listM97725l = C20803r.m97725l();
                }
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("📱 设备mp3文件数量: " + listM97725l.size(), new Object[0]);
                this.f71047j.f70955z.setValue(listM97725l);
                for (C16520s c16520s2 : listM97725l) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("📱 设备音乐: " + c16520s2.m83061c(), new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "❌ 处理设备音乐文件失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$j */
    public static final class j implements C17732f0.b {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$j$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$readWatchMusicFiles$1$onFileReceiver$1", m71961f = "LocalMusicViewModel.kt", m71962l = {156}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71049h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12588a f71050i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<FileStruct> f71051j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C12588a c12588a, List<? extends FileStruct> list, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71050i = c12588a;
                this.f71051j = list;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71050i, this.f71051j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71049h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C12588a c12588a = this.f71050i;
                    List<FileStruct> list = this.f71051j;
                    this.f71049h = 1;
                    if (c12588a.m68189T(list, this) == objM10689f) {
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

        public j() {
        }

        @Override // p585ql.C17732f0.b
        public void OnFlayCallback(boolean z10) {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("播放回调: " + z10, new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadFailed(int i10) {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("文件读取失败: 错误码=" + i10, new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStart() {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("开始读取文件", new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStop(boolean z10) {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("文件读取停止: " + z10, new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReceiver(List<? extends FileStruct> list) {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("收到设备音乐文件: " + (list != null ? Integer.valueOf(list.size()) : null) + "个", new Object[0]);
            C20852i.m97865d(C1064x0.m5375a(C12588a.this), null, null, new a(C12588a.this, list, null), 3, null);
        }

        @Override // p585ql.C17732f0.b
        public void onFolderReceiver(List<? extends FileStruct> list) {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("onFolderReceiver: " + (list != null ? Integer.valueOf(list.size()) : null) + "个文件夹", new Object[0]);
            if (list != null) {
                for (FileStruct fileStruct : list) {
                    if (C15526s.m79938b(fileStruct != null ? fileStruct.getName() : null, "MUSIC")) {
                        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("找到MUSIC文件夹，浏览内容", new Object[0]);
                        C17732f0.m86447h().m86449d(fileStruct);
                    }
                }
            }
        }

        @Override // p585ql.C17732f0.b
        public void onSdCardStatusChange(List<? extends SDCardBean> list) {
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("SD卡状态变化: " + (list != null ? Integer.valueOf(list.size()) : null) + "个", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$sendUploadCmdToDevice$1", m71961f = "LocalMusicViewModel.kt", m71962l = {200, FAUEnum.PR_TRACK_NO_RESULT, 215, 229, 233}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71052h;

        /* JADX INFO: renamed from: i */
        public Object f71053i;

        /* JADX INFO: renamed from: j */
        public int f71054j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12589b f71055k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C12588a f71056l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C12589b c12589b, C12588a c12588a, InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71055k = c12589b;
            this.f71056l = c12588a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f71055k, this.f71056l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x01d5, code lost:
        
            if (r0.emit(r2, r16) == r7) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0212, code lost:
        
            if (r2.emit(r3, r16) == r7) goto L53;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71054j;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 2) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 3) {
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    }
                    if (i10 == 4) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 5) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String strM68213f = this.f71055k.m68213f();
                if (!this.f71055k.m68211d()) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 本地不存在该文件: " + strM68213f, new Object[0]);
                    InterfaceC2057v interfaceC2057v = this.f71056l.f70952w;
                    c.e eVar = new c.e("本地不存在该文件");
                    this.f71052h = C13441l.m71974a(strM68213f);
                    this.f71054j = 1;
                    if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                if (this.f71055k.m68210c()) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 设备已存在该文件: " + strM68213f, new Object[0]);
                    InterfaceC2057v interfaceC2057v2 = this.f71056l.f70952w;
                    c.e eVar2 = new c.e("设备已存在该文件");
                    this.f71052h = C13441l.m71974a(strM68213f);
                    this.f71054j = 2;
                    if (interfaceC2057v2.emit(eVar2, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                File file = new File(this.f71056l.f70947r, strM68213f + ".mp3");
                if (!file.exists()) {
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 本地文件不存在: " + file.getAbsolutePath(), new Object[0]);
                    InterfaceC2057v interfaceC2057v3 = this.f71056l.f70952w;
                    c.e eVar3 = new c.e("本地文件不存在");
                    this.f71052h = C13441l.m71974a(strM68213f);
                    this.f71053i = C13441l.m71974a(file);
                    this.f71054j = 3;
                    if (interfaceC2057v3.emit(eVar3, this) == objM10689f) {
                    }
                    return C20221e0.f100007a;
                }
                this.f71056l.f70946G = file.getAbsolutePath();
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q("LocalMusicViewModel").mo80956h("📤 准备上传文件: " + file.getName(), new Object[0]);
                aVar.m80962q("LocalMusicViewModel").mo80953a("   文件路径: " + file.getAbsolutePath(), new Object[0]);
                aVar.m80962q("LocalMusicViewModel").mo80953a("   文件大小: " + file.length() + " bytes", new Object[0]);
                C17762r.f90892k1.m86958a().m86838V3(EnumC2240a0.AUDIO);
                InterfaceC2057v interfaceC2057v4 = this.f71056l.f70952w;
                c.f fVar = new c.f("正在准备上传...");
                this.f71052h = C13441l.m71974a(strM68213f);
                this.f71053i = C13441l.m71974a(file);
                this.f71054j = 4;
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "❌ 发送上传指令异常", new Object[0]);
                InterfaceC2057v interfaceC2057v5 = this.f71056l.f70952w;
                c.e eVar4 = new c.e("发送指令失败: " + e10.getMessage());
                this.f71052h = C13441l.m71974a(e10);
                this.f71053i = null;
                this.f71054j = 5;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$l */
    public static final class l extends FileObserver {
        public l(String str) {
            super(str, 1984);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i10, String str) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("LocalMusicViewModel").mo80953a("文件夹变化事件: event=" + i10 + ", path=" + str, new Object[0]);
            if (i10 != 64) {
                if (i10 == 128 || i10 == 256) {
                    if (str != null) {
                        C12588a c12588a = C12588a.this;
                        if (C19606c0.m93813F(str, ".mp3", true)) {
                            aVar.m80962q("LocalMusicViewModel").mo80956h("检测到新音乐文件: ".concat(str), new Object[0]);
                            c12588a.m68194Y();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i10 != 512 && i10 != 1024) {
                    return;
                }
            }
            aVar.m80962q("LocalMusicViewModel").mo80956h("检测到文件删除: " + str, new Object[0]);
            C12588a.this.m68194Y();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$startUploadFile$1", m71961f = "LocalMusicViewModel.kt", m71962l = {248, 305, ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71058h;

        /* JADX INFO: renamed from: i */
        public int f71059i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f71060j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12588a f71061k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$m$a */
        public static final class a implements TaskListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12588a f71062a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$m$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$startUploadFile$1$1$onCancel$1", m71961f = "LocalMusicViewModel.kt", m71962l = {296, 297}, m71963m = "invokeSuspend")
            public static final class C21635a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71063h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f71064i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C12588a f71065j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21635a(int i10, C12588a c12588a, InterfaceC2014e<? super C21635a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71064i = i10;
                    this.f71065j = c12588a;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21635a(this.f71064i, this.f71065j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21635a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
                
                    if (r7.emit(r1, r6) == r0) goto L15;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f71063h;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            C20234p.m95621b(obj);
                        } else {
                            if (i10 != 2) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            C20234p.m95621b(obj);
                        }
                        return C20221e0.f100007a;
                    }
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80959n("⚠️ 上传取消: code=" + this.f71064i, new Object[0]);
                    this.f71065j.f70946G = null;
                    InterfaceC2057v interfaceC2057v = this.f71065j.f70952w;
                    c.d dVar = c.d.f70972a;
                    this.f71063h = 1;
                    if (interfaceC2057v.emit(dVar, this) != objM10689f) {
                    }
                    return objM10689f;
                    InterfaceC2057v interfaceC2057v2 = this.f71065j.f70952w;
                    c.f fVar = new c.f("上传已取消");
                    this.f71063h = 2;
                }
            }

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$m$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$startUploadFile$1$1$onError$1", m71961f = "LocalMusicViewModel.kt", m71962l = {284, 285}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71066h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f71067i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f71068j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C12588a f71069k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i10, String str, C12588a c12588a, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71067i = i10;
                    this.f71068j = str;
                    this.f71069k = c12588a;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f71067i, this.f71068j, this.f71069k, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0080, code lost:
                
                    if (r8.emit(r1, r7) == r0) goto L15;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f71066h;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            C20234p.m95621b(obj);
                        } else {
                            if (i10 != 2) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            C20234p.m95621b(obj);
                        }
                        return C20221e0.f100007a;
                    }
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80954b("❌ 上传失败: errorCode=" + this.f71067i + ", msg=" + this.f71068j, new Object[0]);
                    this.f71069k.f70946G = null;
                    InterfaceC2057v interfaceC2057v = this.f71069k.f70952w;
                    c.d dVar = c.d.f70972a;
                    this.f71066h = 1;
                    if (interfaceC2057v.emit(dVar, this) != objM10689f) {
                    }
                    return objM10689f;
                    InterfaceC2057v interfaceC2057v2 = this.f71069k.f70952w;
                    c.h hVar = new c.h("上传失败: " + this.f71068j);
                    this.f71066h = 2;
                }
            }

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$m$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$startUploadFile$1$1$onFinish$1", m71961f = "LocalMusicViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, 273}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71070h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C12588a f71071i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C12588a c12588a, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71071i = c12588a;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f71071i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
                
                    if (r6.emit(r1, r5) == r0) goto L15;
                 */
                @Override // p314eo.AbstractC13430a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f71070h;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            C20234p.m95621b(obj);
                        } else {
                            if (i10 != 2) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            C20234p.m95621b(obj);
                        }
                        return C20221e0.f100007a;
                    }
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("✅ 上传完成", new Object[0]);
                    this.f71071i.f70946G = null;
                    this.f71071i.m68190U();
                    InterfaceC2057v interfaceC2057v = this.f71071i.f70952w;
                    c.d dVar = c.d.f70972a;
                    this.f71070h = 1;
                    if (interfaceC2057v.emit(dVar, this) != objM10689f) {
                    }
                    return objM10689f;
                    InterfaceC2057v interfaceC2057v2 = this.f71071i.f70952w;
                    c.i iVar = new c.i("上传成功");
                    this.f71070h = 2;
                }
            }

            public a(C12588a c12588a) {
                this.f71062a = c12588a;
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onBegin() {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("📤 上传任务开始", new Object[0]);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i10) {
                C20852i.m97865d(C1064x0.m5375a(this.f71062a), null, null, new C21635a(i10, this.f71062a, null), 3, null);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i10, String str) {
                C20852i.m97865d(C1064x0.m5375a(this.f71062a), null, null, new b(i10, str, this.f71062a, null), 3, null);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() {
                C20852i.m97865d(C1064x0.m5375a(this.f71062a), null, null, new c(this.f71062a, null), 3, null);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onProgress(int i10) {
                this.f71062a.f70943D.setValue(Integer.valueOf(i10));
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80958m("📊 上传进度: " + i10 + "%", new Object[0]);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, C12588a c12588a, InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71060j = str;
            this.f71061k = c12588a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new m(this.f71060j, this.f71061k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00d0, code lost:
        
            if (r10.emit(r2, r9) == r1) goto L26;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Exception exc;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71059i;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                    } else if (i10 == 2) {
                        exc = (Exception) this.f71058h;
                        C20234p.m95621b(obj);
                        InterfaceC2057v interfaceC2057v = this.f71061k.f70952w;
                        c.e eVar = new c.e("上传失败: " + exc.getMessage());
                        this.f71058h = C13441l.m71974a(exc);
                        this.f71059i = 3;
                    } else {
                        if (i10 != 3) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("📤 开始上传文件: " + this.f71060j, new Object[0]);
                InterfaceC2057v interfaceC2057v2 = this.f71061k.f70952w;
                c.g gVar = c.g.f70975a;
                this.f71059i = 1;
                if (interfaceC2057v2.emit(gVar, this) == objM10689f) {
                    return objM10689f;
                }
                this.f71061k.f70943D.setValue(C13431b.m71958e(0));
                C17732f0.m86447h().m86461q(this.f71060j, new a(this.f71061k));
            } catch (Exception e10) {
                exc = e10;
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(exc, "❌ 上传文件异常", new Object[0]);
                this.f71061k.f70946G = null;
                InterfaceC2057v interfaceC2057v3 = this.f71061k.f70952w;
                c.d dVar = c.d.f70972a;
                this.f71058h = exc;
                this.f71059i = 2;
                if (interfaceC2057v3.emit(dVar, this) != objM10689f) {
                }
                return objM10689f;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$syncMusicFolder$1", m71961f = "LocalMusicViewModel.kt", m71962l = {732}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71072h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$n$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicViewModel$syncMusicFolder$1$1", m71961f = "LocalMusicViewModel.kt", m71962l = {740, 750, 761, 772, 776}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f71074h;

            /* JADX INFO: renamed from: i */
            public Object f71075i;

            /* JADX INFO: renamed from: j */
            public Object f71076j;

            /* JADX INFO: renamed from: k */
            public Object f71077k;

            /* JADX INFO: renamed from: l */
            public Object f71078l;

            /* JADX INFO: renamed from: m */
            public Object f71079m;

            /* JADX INFO: renamed from: n */
            public Object f71080n;

            /* JADX INFO: renamed from: o */
            public Object f71081o;

            /* JADX INFO: renamed from: p */
            public Object f71082p;

            /* JADX INFO: renamed from: q */
            public Object f71083q;

            /* JADX INFO: renamed from: r */
            public Object f71084r;

            /* JADX INFO: renamed from: s */
            public int f71085s;

            /* JADX INFO: renamed from: t */
            public int f71086t;

            /* JADX INFO: renamed from: u */
            public int f71087u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C12588a f71088v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12588a c12588a, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71088v = c12588a;
            }

            /* JADX INFO: renamed from: j */
            public static boolean m68207j(File file) {
                return file.isFile() && C19606c0.m93815H(C15110n.m78133x(file), "mp3", true);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71088v, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Code duplicated, block: B:52:0x0251  */
            /* JADX WARN: Code duplicated, block: B:54:0x0262  */
            /* JADX WARN: Code duplicated, block: B:57:0x02ab  */
            /* JADX WARN: Code duplicated, block: B:60:0x02b7  */
            /* JADX WARN: Code duplicated, block: B:63:0x0327  */
            /* JADX WARN: Code duplicated, block: B:73:0x03cd  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x01e0 -> B:47:0x023a). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0236 -> B:48:0x023b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0384 -> B:67:0x0387). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x03cd -> B:50:0x024b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x03f7 -> B:72:0x03c8). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p314eo.AbstractC13430a
            public final java.lang.Object invokeSuspend(java.lang.Object r29) {
                /*
                    Method dump skipped, instruction units count: 1020
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.device.music.C12588a.n.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12588a.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71072h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    a aVar = new a(C12588a.this, null);
                    this.f71072h = 1;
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
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("LocalMusicViewModel").mo80955c(e10, "同步音乐文件夹失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12588a(Application application) {
        super(application);
        application.getClass();
        File file = new File(application.getFilesDir(), WatchTestConstant.DIR_MUSIC);
        if (!file.exists()) {
            file.mkdirs();
            C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("创建音乐文件夹: " + file.getAbsolutePath(), new Object[0]);
        }
        this.f70947r = file;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a = C2045m0.m8759a(Boolean.FALSE);
        this.f70950u = interfaceC2058wM8759a;
        this.f70951v = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<c> interfaceC2057vM8676b = C2025c0.m8676b(0, 10, null, 4, null);
        this.f70952w = interfaceC2057vM8676b;
        this.f70953x = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2026d<List<C16520s>> interfaceC2026dMo81706d = C17726d0.f90531a.m86442b().mo66948v().mo81706d();
        this.f70954y = interfaceC2026dMo81706d;
        InterfaceC2058w<List<C16520s>> interfaceC2058wM8759a2 = C2045m0.m8759a(C20803r.m97725l());
        this.f70955z = interfaceC2058wM8759a2;
        this.f70940A = C2030f.m8704j(interfaceC2026dMo81706d, interfaceC2058wM8759a2, new h(null));
        InterfaceC2058w<Integer> interfaceC2058wM8759a3 = C2045m0.m8759a(0);
        this.f70941B = interfaceC2058wM8759a3;
        this.f70942C = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        this.f70943D = interfaceC2058wM8759a4;
        this.f70944E = C2030f.m8696b(interfaceC2058wM8759a4);
        this.f70945F = new LinkedHashMap();
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q("LocalMusicViewModel").mo80956h("🎵 LocalMusicViewModel 初始化", new Object[0]);
        aVar.m80962q("LocalMusicViewModel").mo80956h("音乐文件夹路径: " + file.getAbsolutePath(), new Object[0]);
        m68190U();
        m68192W();
        m68194Y();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC2041k0<Integer> m68184O() {
        return this.f70942C;
    }

    /* JADX INFO: renamed from: P */
    public final String m68185P(Uri uri) throws IllegalAccessException, IOException, InvocationTargetException {
        String string;
        String str = "music_" + System.currentTimeMillis() + ".mp3";
        Cursor cursorQuery = getApplication().getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_display_name");
                if (cursor2.moveToFirst() && columnIndex != -1 && (string = cursor2.getString(columnIndex)) != null && string.length() != 0) {
                    str = string;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(cursor, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(cursor, th2);
                    throw th3;
                }
            }
        }
        if (!C19606c0.m93813F(str, ".mp3", true)) {
            str = ((Object) str) + ".mp3";
        }
        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80953a("解析文件名: " + ((Object) str), new Object[0]);
        return str;
    }

    /* JADX INFO: renamed from: Q */
    public final InterfaceC2026d<List<C12589b>> m68186Q() {
        return this.f70940A;
    }

    /* JADX INFO: renamed from: R */
    public final InterfaceC2041k0<Integer> m68187R() {
        return this.f70944E;
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2041k0<Boolean> m68188S() {
        return this.f70951v;
    }

    /* JADX INFO: renamed from: T */
    public final Object m68189T(List<? extends FileStruct> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new i(list, this, null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public final void m68190U() {
        C17732f0 c17732f0M86447h = C17732f0.m86447h();
        c17732f0M86447h.m86450e();
        j jVar = new j();
        this.f70949t = jVar;
        c17732f0M86447h.m86448c(jVar);
        c17732f0M86447h.m86457m();
    }

    /* JADX INFO: renamed from: V */
    public final void m68191V(C12589b c12589b) {
        c12589b.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new k(c12589b, this, null), 3, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m68192W() {
        l lVar = new l(this.f70947r.getAbsolutePath());
        this.f70948s = lVar;
        lVar.startWatching();
        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("文件夹监听器已启动", new Object[0]);
    }

    /* JADX INFO: renamed from: X */
    public final void m68193X(String str) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new m(str, this, null), 3, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m68194Y() {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new n(null), 3, null);
    }

    public final InterfaceC2021a0<c> getUiEvents() {
        return this.f70953x;
    }

    /* JADX INFO: renamed from: n */
    public final void m68195n(Uri uri) {
        uri.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(uri, null), 3, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m68196o(C12589b c12589b) {
        c12589b.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(c12589b, this, null), 3, null);
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        FileObserver fileObserver = this.f70948s;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        if (this.f70949t != null) {
            C17732f0.m86447h().m86458n(this.f70949t);
        }
        C17732f0.m86447h().m86450e();
        C15836a.f84054a.m80962q("LocalMusicViewModel").mo80956h("停止文件夹监听器", new Object[0]);
    }

    /* JADX INFO: renamed from: p */
    public final void m68197p(C12589b c12589b) {
        c12589b.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new f(c12589b, this, null), 3, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m68198q(C12589b c12589b) {
        c12589b.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new g(c12589b, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$a */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            public static final a f70971a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$b */
        public static final class b extends c {
            /* JADX INFO: renamed from: a */
            public final String m68200a() {
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$c, reason: collision with other inner class name */
        public static final class C21632c extends c {
            /* JADX INFO: renamed from: a */
            public final String m68201a() {
                throw null;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$d */
        public static final class d extends c {

            /* JADX INFO: renamed from: a */
            public static final d f70972a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$e */
        public static final class e extends c {

            /* JADX INFO: renamed from: a */
            public final String f70973a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str) {
                super(null);
                str.getClass();
                this.f70973a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m68202a() {
                return this.f70973a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && C15526s.m79938b(this.f70973a, ((e) obj).f70973a);
            }

            public int hashCode() {
                return this.f70973a.hashCode();
            }

            public String toString() {
                return "ShowError(message=" + this.f70973a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$f */
        public static final class f extends c {

            /* JADX INFO: renamed from: a */
            public final String f70974a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str) {
                super(null);
                str.getClass();
                this.f70974a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m68203a() {
                return this.f70974a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && C15526s.m79938b(this.f70974a, ((f) obj).f70974a);
            }

            public int hashCode() {
                return this.f70974a.hashCode();
            }

            public String toString() {
                return "ShowToast(message=" + this.f70974a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$g */
        public static final class g extends c {

            /* JADX INFO: renamed from: a */
            public static final g f70975a = new g();

            public g() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$h */
        public static final class h extends c {

            /* JADX INFO: renamed from: a */
            public final String f70976a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(String str) {
                super(null);
                str.getClass();
                this.f70976a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m68204a() {
                return this.f70976a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof h) && C15526s.m79938b(this.f70976a, ((h) obj).f70976a);
            }

            public int hashCode() {
                return this.f70976a.hashCode();
            }

            public String toString() {
                return "UploadFailed(message=" + this.f70976a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.a$c$i */
        public static final class i extends c {

            /* JADX INFO: renamed from: a */
            public final String f70977a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(String str) {
                super(null);
                str.getClass();
                this.f70977a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m68205a() {
                return this.f70977a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && C15526s.m79938b(this.f70977a, ((i) obj).f70977a);
            }

            public int hashCode() {
                return this.f70977a.hashCode();
            }

            public String toString() {
                return "UploadSuccess(message=" + this.f70977a + ")";
            }
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }
    }
}
