package com.zijun.zrun.p266ui.device.record;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.C2300w0;
import co.C2523b;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.jieli.jl_audio_decode.callback.OnStateCallback;
import com.jieli.jl_audio_decode.opus.OpusManager;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.DeleteCallback;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.command.CommandCode;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.device.record.C12627c;
import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16029b4;
import nl.C16521t;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p009a8.C0154h;
import p009a8.C0162p;
import p034bl.C1637f;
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
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p409j8.C14800v;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17726d0;
import p585ql.C17732f0;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.InterfaceC18164a;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19606c0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.C20917x0;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;
import p789zl.C21305n;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12627c extends C1637f {

    /* JADX INFO: renamed from: A */
    public final InterfaceC2057v<String> f71268A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2021a0<String> f71269B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Long> f71270C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Long> f71271D;

    /* JADX INFO: renamed from: E */
    public final String f71272E;

    /* JADX INFO: renamed from: F */
    public final List<String> f71273F;

    /* JADX INFO: renamed from: G */
    public final long f71274G;

    /* JADX INFO: renamed from: H */
    public final long f71275H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<List<c>> f71276I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<List<c>> f71277J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2057v<b> f71278K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2021a0<b> f71279L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC2058w<a> f71280M;

    /* JADX INFO: renamed from: N */
    public final InterfaceC2041k0<a> f71281N;

    /* JADX INFO: renamed from: O */
    public final LinkedHashMap<String, FileStruct> f71282O;

    /* JADX INFO: renamed from: P */
    public C17732f0.b f71283P;

    /* JADX INFO: renamed from: Q */
    public volatile boolean f71284Q;

    /* JADX INFO: renamed from: R */
    public volatile long f71285R;

    /* JADX INFO: renamed from: S */
    public OpusManager f71286S;

    /* JADX INFO: renamed from: s */
    public C21305n f71287s;

    /* JADX INFO: renamed from: t */
    public String f71288t;

    /* JADX INFO: renamed from: u */
    public List<C16521t> f71289u = C20803r.m97725l();

    /* JADX INFO: renamed from: v */
    public final Map<String, C2300w0> f71290v = new LinkedHashMap();

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<List<C2300w0>> f71291w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<List<C2300w0>> f71292x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<AbstractC12630f> f71293y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<AbstractC12630f> f71294z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel", m71961f = "RecordListViewModel.kt", m71962l = {789, 793, 799}, m71963m = "convertDeviceAudioToMp3")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f71308h;

        /* JADX INFO: renamed from: i */
        public Object f71309i;

        /* JADX INFO: renamed from: j */
        public Object f71310j;

        /* JADX INFO: renamed from: k */
        public boolean f71311k;

        /* JADX INFO: renamed from: l */
        public boolean f71312l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f71313m;

        /* JADX INFO: renamed from: o */
        public int f71315o;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f71313m = obj;
            this.f71315o |= Integer.MIN_VALUE;
            return C12627c.this.m68461x0(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$e */
    public static final class e implements OnStateCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ File f71317b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ File f71318c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC20867l<Boolean> f71319d;

        /* JADX WARN: Multi-variable type inference failed */
        public e(File file, File file2, InterfaceC20867l<? super Boolean> interfaceC20867l) {
            this.f71317b = file;
            this.f71318c = file2;
            this.f71319d = interfaceC20867l;
        }

        @Override // com.jieli.jl_audio_decode.callback.OnStateCallback
        public void onComplete(String str) {
            str.getClass();
            boolean z10 = this.f71318c.exists() && this.f71318c.length() > C12627c.this.f71274G;
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80956h("离线录音: opus 解码完成 " + this.f71317b.getName() + " ok=" + z10 + " pcmSize=" + this.f71318c.length(), new Object[0]);
            if (this.f71319d.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71319d;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.valueOf(z10)));
            }
        }

        @Override // com.jieli.jl_audio_decode.callback.OnStateCallback
        public void onError(int i10, String str) {
            str.getClass();
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80954b("离线录音: opus 解码失败 " + this.f71317b.getName() + " code=" + i10 + " msg=" + str, new Object[0]);
            if (this.f71319d.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71319d;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // com.jieli.jl_audio_decode.callback.OnStateCallback
        public void onStart() {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80953a("离线录音: opus 解码开始 " + this.f71317b.getName(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$deleteAllRecords$1", m71961f = "RecordListViewModel.kt", m71962l = {280, 284, 288}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71320h;

        /* JADX INFO: renamed from: i */
        public int f71321i;

        /* JADX INFO: renamed from: j */
        public int f71322j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f71323k;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f71325m;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$deleteAllRecords$1$1", m71961f = "RecordListViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71326h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<String> f71327i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C12627c f71328j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, C12627c c12627c, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71327i = list;
                this.f71328j = c12627c;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71327i, this.f71328j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                int i10;
                Exception e10;
                C2524c.m10689f();
                if (this.f71326h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                List<String> list = this.f71327i;
                C12627c c12627c = this.f71328j;
                int i11 = 0;
                int i12 = 0;
                for (String str : list) {
                    try {
                        File file = new File(str);
                        if (file.exists() && file.delete()) {
                            i10 = i11 + 1;
                            try {
                                C13431b.m71958e(i11);
                            } catch (Exception e11) {
                                e10 = e11;
                                i12++;
                                C15836a.f84054a.m80962q(c12627c.m8338O()).mo80955c(e10, "删除文件异常: " + str, new Object[0]);
                            }
                            i11 = i10;
                        } else {
                            i12++;
                            C15836a.f84054a.m80962q(c12627c.m8338O()).mo80959n("文件删除失败或不存在: " + str, new Object[0]);
                        }
                    } catch (Exception e12) {
                        i10 = i11;
                        e10 = e12;
                    }
                }
                C15836a.f84054a.m80962q(this.f71328j.m8338O()).mo80953a("文件删除完成: 成功" + i11 + ", 失败" + i12, new Object[0]);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71325m = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            f fVar = C12627c.this.new f(this.f71325m, interfaceC2014e);
            fVar.f71323k = obj;
            return fVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00e1  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<C21305n.b> interfaceC2041k0M99282H;
            int i10;
            int i11;
            List list;
            InterfaceC16029b4 interfaceC16029b4Mo66949w;
            int i12;
            List list2;
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f71323k;
            Object objM10689f = C2524c.m10689f();
            int i13 = this.f71322j;
            try {
                if (i13 == 0) {
                    C20234p.m95621b(obj);
                    C21305n c21305n = C12627c.this.f71287s;
                    ?? r10 = ((c21305n == null || (interfaceC2041k0M99282H = c21305n.m99282H()) == null) ? null : interfaceC2041k0M99282H.getValue()) instanceof C21305n.b.e;
                    i10 = r10;
                    if (r10 != 0) {
                        C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80956h("检测到正在播放，先停止播放再删除", new Object[0]);
                        C12627c.this.m68452Z0();
                        this.f71323k = interfaceC20877n0;
                        this.f71321i = r10;
                        this.f71322j = 1;
                        i10 = r10;
                        if (C20917x0.m98062a(300L, this) == objM10689f) {
                        }
                    }
                    return objM10689f;
                }
                if (i13 == 1) {
                    int i14 = this.f71321i;
                    C20234p.m95621b(obj);
                    i10 = i14;
                } else {
                    if (i13 == 2) {
                        int i15 = this.f71321i;
                        C20234p.m95621b(obj);
                        i11 = i15;
                        list = (List) obj;
                        C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80953a("准备删除 " + list.size() + " 个录音文件: type=" + this.f71325m, new Object[0]);
                        interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                        i12 = this.f71325m;
                        this.f71323k = interfaceC20877n0;
                        this.f71320h = list;
                        this.f71321i = i11;
                        this.f71322j = 3;
                        if (interfaceC16029b4Mo66949w.mo81747i(i12, this) != objM10689f) {
                            list2 = list;
                        }
                        return objM10689f;
                    }
                    if (i13 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list2 = (List) this.f71320h;
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80953a("数据库记录已清空: type=" + this.f71325m, new Object[0]);
                C20852i.m97865d(interfaceC20877n0, C20834e1.m97804b(), null, new a(list2, C12627c.this, null), 2, null);
                return C20221e0.f100007a;
                InterfaceC16029b4 interfaceC16029b4Mo66949w2 = C17726d0.f90531a.m86442b().mo66949w();
                int i16 = this.f71325m;
                this.f71323k = interfaceC20877n0;
                this.f71321i = i10;
                this.f71322j = 2;
                obj = interfaceC16029b4Mo66949w2.mo81744f(i16, this);
                i11 = i10;
                if (obj != objM10689f) {
                    list = (List) obj;
                    C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80953a("准备删除 " + list.size() + " 个录音文件: type=" + this.f71325m, new Object[0]);
                    interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                    i12 = this.f71325m;
                    this.f71323k = interfaceC20877n0;
                    this.f71320h = list;
                    this.f71321i = i11;
                    this.f71322j = 3;
                    if (interfaceC16029b4Mo66949w.mo81747i(i12, this) != objM10689f) {
                        list2 = list;
                        C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80953a("数据库记录已清空: type=" + this.f71325m, new Object[0]);
                        C20852i.m97865d(interfaceC20877n0, C20834e1.m97804b(), null, new a(list2, C12627c.this, null), 2, null);
                        return C20221e0.f100007a;
                    }
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80955c(e10, "删除所有录音失败: type=" + this.f71325m, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$g */
    public static final class g implements DeleteCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<Boolean> f71330b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC20867l<? super Boolean> interfaceC20867l) {
            this.f71330b = interfaceC20867l;
        }

        @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
        public void onError(int i10, FileStruct fileStruct) {
            fileStruct.getClass();
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 设备删除失败 code=" + i10 + " " + fileStruct.getName(), new Object[0]);
        }

        @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
        public void onFinish() {
            if (this.f71330b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71330b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.TRUE));
            }
        }

        @Override // com.jieli.jl_filebrowse.interfaces.DeleteCallback
        public void onSuccess(FileStruct fileStruct) {
            fileStruct.getClass();
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80956h("离线录音: 设备删除成功 " + fileStruct.getName(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$deleteRecord$1", m71961f = "RecordListViewModel.kt", m71962l = {254}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71331h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f71332i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12627c f71333j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j10, C12627c c12627c, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71332i = j10;
            this.f71333j = c12627c;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new h(this.f71332i, this.f71333j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71331h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                    long j10 = this.f71332i;
                    this.f71331h = 1;
                    if (interfaceC16029b4Mo66949w.mo81739a(j10, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(this.f71333j.m8338O()).mo80953a("删除录音成功: id=" + this.f71332i, new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f71333j.m8338O()).mo80955c(e10, "删除录音失败: id=" + this.f71332i, new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$i */
    public static final class i implements TaskListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FileStruct f71335b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16567l<Integer, C20221e0> f71336c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ File f71337d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC20867l<Boolean> f71338e;

        /* JADX WARN: Multi-variable type inference failed */
        public i(FileStruct fileStruct, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l, File file, InterfaceC20867l<? super Boolean> interfaceC20867l) {
            this.f71335b = fileStruct;
            this.f71336c = interfaceC16567l;
            this.f71337d = file;
            this.f71338e = interfaceC20867l;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80953a("离线录音下载开始: " + this.f71335b.getName(), new Object[0]);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音下载取消: " + this.f71335b.getName() + " code=" + i10, new Object[0]);
            if (this.f71338e.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71338e;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80954b("离线录音下载失败: " + this.f71335b.getName() + " code=" + i10 + " msg=" + str, new Object[0]);
            if (this.f71338e.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71338e;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            boolean z10 = this.f71337d.exists() && this.f71337d.length() > 0;
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80956h("离线录音下载完成: " + this.f71335b.getName() + " ok=" + z10 + " size=" + this.f71337d.length(), new Object[0]);
            if (this.f71338e.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71338e;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.valueOf(z10)));
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80958m("离线录音下载进度: " + this.f71335b.getName() + " " + i10 + "%", new Object[0]);
            this.f71336c.invoke(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$j */
    public static final class j implements InterfaceC18164a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ File f71339a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12627c f71340b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC20867l<Boolean> f71341c;

        /* JADX WARN: Multi-variable type inference failed */
        public j(File file, C12627c c12627c, InterfaceC20867l<? super Boolean> interfaceC20867l) {
            this.f71339a = file;
            this.f71340b = c12627c;
            this.f71341c = interfaceC20867l;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q(this.f71340b.m8338O()).mo80959n("离线录音: ffmpeg 转码取消 code=" + i10, new Object[0]);
            if (this.f71341c.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71341c;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C15836a.f84054a.m80962q(this.f71340b.m8338O()).mo80954b("离线录音: ffmpeg 转码失败 code=" + num + " out=" + str, new Object[0]);
            if (this.f71341c.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71341c;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            boolean z10 = this.f71339a.exists() && this.f71339a.length() > this.f71340b.f71275H;
            C15836a.f84054a.m80962q(this.f71340b.m8338O()).mo80956h("离线录音: ffmpeg 转码完成 ok=" + z10 + " size=" + this.f71339a.length(), new Object[0]);
            if (this.f71341c.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f71341c;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.valueOf(z10)));
            }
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$finishBrowse$2", m71961f = "RecordListViewModel.kt", m71962l = {614}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71342h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<c> f71344j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<c> list, InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f71344j = list;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new k(this.f71344j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71342h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12627c.this.f71278K;
                b eVar = this.f71344j.isEmpty() ? b.C21638b.f71301a : new b.e(this.f71344j);
                this.f71342h = 1;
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$initAudioPlayer$1", m71961f = "RecordListViewModel.kt", m71962l = {PoiResult.Contents.FAV_NUM_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71345h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12627c f71347a;

            public a(C12627c c12627c) {
                this.f71347a = c12627c;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C21305n.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (bVar instanceof C21305n.b.e) {
                    C21305n.b.e eVar = (C21305n.b.e) bVar;
                    this.f71347a.f71288t = eVar.m99303b();
                    this.f71347a.m68457e1(eVar.m99303b(), true, true);
                } else if (bVar instanceof C21305n.b.d) {
                    String str = this.f71347a.f71288t;
                    if (str != null) {
                        this.f71347a.m68457e1(str, false, true);
                    }
                } else if ((bVar instanceof C21305n.b.a) || (bVar instanceof C21305n.b.c)) {
                    String str2 = this.f71347a.f71288t;
                    if (str2 != null) {
                        C12627c c12627c = this.f71347a;
                        c12627c.m68457e1(str2, false, false);
                        c12627c.m68448V0(str2);
                    }
                    this.f71347a.f71288t = null;
                } else {
                    if (!(bVar instanceof C21305n.b.C21799b)) {
                        C16666h.m83504a();
                        return null;
                    }
                    String str3 = this.f71347a.f71288t;
                    if (str3 != null) {
                        this.f71347a.m68457e1(str3, false, false);
                    }
                    this.f71347a.f71288t = null;
                }
                return C20221e0.f100007a;
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<C21305n.b> interfaceC2041k0M99282H;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71345h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C12627c.this.f71287s;
                if (c21305n == null || (interfaceC2041k0M99282H = c21305n.m99282H()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C12627c.this);
                this.f71345h = 1;
                if (interfaceC2041k0M99282H.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$initAudioPlayer$2", m71961f = "RecordListViewModel.kt", m71962l = {113}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71348h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12627c f71350a;

            public a(C12627c c12627c) {
                this.f71350a = c12627c;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68479a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                String str = this.f71350a.f71288t;
                if (str != null) {
                    this.f71350a.m68458f1(str, i10);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68479a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public m(InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<Integer> interfaceC2041k0M99281G;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71348h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C12627c.this.f71287s;
                if (c21305n == null || (interfaceC2041k0M99281G = c21305n.m99281G()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C12627c.this);
                this.f71348h = 1;
                if (interfaceC2041k0M99281G.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$initAudioPlayer$3", m71961f = "RecordListViewModel.kt", m71962l = {UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71351h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12627c f71353a;

            public a(C12627c c12627c) {
                this.f71353a = c12627c;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68480a(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                String str = this.f71353a.f71288t;
                if (str != null) {
                    this.f71353a.m68456d1(str, j10);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68480a(((Number) obj).longValue(), interfaceC2014e);
            }
        }

        public n(InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new n(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<Long> interfaceC2041k0M99280F;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71351h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C12627c.this.f71287s;
                if (c21305n == null || (interfaceC2041k0M99280F = c21305n.m99280F()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C12627c.this);
                this.f71351h = 1;
                if (interfaceC2041k0M99280F.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$insertOfflineRecord$2", m71961f = "RecordListViewModel.kt", m71962l = {922, 947}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public long f71354h;

        /* JADX INFO: renamed from: i */
        public long f71355i;

        /* JADX INFO: renamed from: j */
        public Object f71356j;

        /* JADX INFO: renamed from: k */
        public Object f71357k;

        /* JADX INFO: renamed from: l */
        public Object f71358l;

        /* JADX INFO: renamed from: m */
        public int f71359m;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ File f71361o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ int f71362p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(File file, int i10, InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71361o = file;
            this.f71362p = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new o(this.f71361o, this.f71362p, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            long j10;
            Object objMo81741c;
            String str;
            String absolutePath;
            String str2;
            long j11;
            String str3 = "离线录音入库: ";
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71359m;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        j10 = this.f71354h;
                        C20234p.m95621b(obj);
                        objMo81741c = obj;
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j11 = this.f71354h;
                        str2 = (String) this.f71357k;
                        str = (String) this.f71356j;
                        C20234p.m95621b(obj);
                        str3 = "离线录音入库: ";
                    }
                    C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80956h(str3 + str + " duration=" + j11 + "ms type=" + this.f71362p + " path=" + str2, new Object[0]);
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                long jM68449W0 = C12627c.this.m68449W0(this.f71361o);
                InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String absolutePath2 = this.f71361o.getAbsolutePath();
                absolutePath2.getClass();
                C16521t c16521t = new C16521t(0L, "", jCurrentTimeMillis, jM68449W0, absolutePath2, this.f71362p, null, null, Command.CMD_ADV_GET_INFO, null);
                j10 = jM68449W0;
                this.f71354h = j10;
                this.f71359m = 1;
                objMo81741c = interfaceC16029b4Mo66949w.mo81741c(c16521t, this);
                if (objMo81741c == objM10689f) {
                    return objM10689f;
                }
                long jLongValue = ((Number) objMo81741c).longValue();
                str = C14800v.m76699b(R.string.record_name) + jLongValue;
                String absolutePath3 = this.f71361o.getAbsolutePath();
                File file = new File(this.f71361o.getParentFile(), str + "." + C15110n.m78133x(this.f71361o));
                if (file.exists()) {
                    file = new File(this.f71361o.getParentFile(), str + JNISearchConst.LAYER_ID_DIVIDER + System.currentTimeMillis() + "." + C15110n.m78133x(this.f71361o));
                    C15836a.b bVarM80962q = C15836a.f84054a.m80962q(C12627c.this.m8338O());
                    String name = file.getName();
                    StringBuilder sb2 = new StringBuilder("离线录音: 目标文件已存在，改名兜底 ");
                    sb2.append(name);
                    bVarM80962q.mo80959n(sb2.toString(), new Object[0]);
                }
                if (this.f71361o.renameTo(file)) {
                    absolutePath = file.getAbsolutePath();
                } else {
                    C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 本地重命名失败，保留时间戳名 " + this.f71361o.getName(), new Object[0]);
                    absolutePath = absolutePath3;
                }
                InterfaceC16029b4 interfaceC16029b4Mo66949w2 = C17726d0.f90531a.m86442b().mo66949w();
                absolutePath.getClass();
                this.f71356j = str;
                this.f71357k = absolutePath;
                this.f71358l = C13441l.m71974a(file);
                this.f71354h = j10;
                this.f71355i = jLongValue;
                this.f71359m = 2;
                if (interfaceC16029b4Mo66949w2.mo81742d(jLongValue, str, absolutePath, this) == objM10689f) {
                    return objM10689f;
                }
                str2 = absolutePath;
                j11 = j10;
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80956h(str3 + str + " duration=" + j11 + "ms type=" + this.f71362p + " path=" + str2, new Object[0]);
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80955c(e10, "离线录音入库失败: " + this.f71361o.getName(), new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$loadOfflineRecordList$1", m71961f = "RecordListViewModel.kt", m71962l = {498, 504}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public boolean f71363h;

        /* JADX INFO: renamed from: i */
        public int f71364i;

        public p(InterfaceC2014e<? super p> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new p(interfaceC2014e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
        
            if (r1.emit(r3, r5) == r0) goto L18;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71364i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12627c c12627c = C12627c.this;
                this.f71364i = 1;
                obj = c12627c.m68460h1(this);
                if (obj != objM10689f) {
                }
                return objM10689f;
            }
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
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: FileBrowse 等待后就绪，重新枚举", new Object[0]);
                C12627c.this.m68443Q0();
            } else {
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: FileBrowse 等待 10 秒仍未就绪，判失败", new Object[0]);
                InterfaceC2057v interfaceC2057v = C12627c.this.f71278K;
                b.c cVar = b.c.f71302a;
                this.f71363h = zBooleanValue;
                this.f71364i = 2;
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$q */
    public static final class q implements C17732f0.b {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$q$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$loadOfflineRecordList$2$onFileReceiver$3", m71961f = "RecordListViewModel.kt", m71962l = {545}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71367h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C12627c f71368i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C12627c c12627c, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71368i = c12627c;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71368i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71367h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    this.f71367h = 1;
                    if (C20917x0.m98062a(300L, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                if (this.f71368i.f71284Q) {
                    C17732f0.m86447h().m86455k();
                }
                return C20221e0.f100007a;
            }
        }

        public q() {
        }

        /* JADX INFO: renamed from: a */
        public static CharSequence m68482a(FileStruct fileStruct) {
            fileStruct.getClass();
            String name = fileStruct.getName();
            name.getClass();
            return name;
        }

        /* JADX INFO: renamed from: b */
        public static CharSequence m68483b(FileStruct fileStruct) {
            fileStruct.getClass();
            String name = fileStruct.getName();
            name.getClass();
            return name;
        }

        @Override // p585ql.C17732f0.b
        public void OnFlayCallback(boolean z10) {
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadFailed(int i10) {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80954b("离线录音: 目录读取失败 code=" + i10, new Object[0]);
            if (C12627c.this.f71284Q) {
                C12627c.this.m68431E0();
            }
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStart() {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 目录读取开始", new Object[0]);
        }

        @Override // p585ql.C17732f0.b
        public void onFileReadStop(boolean z10) {
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 本批读取流结束 result=" + z10, new Object[0]);
            C12627c.this.f71285R = System.currentTimeMillis();
        }

        @Override // p585ql.C17732f0.b
        public void onFileReceiver(List<? extends FileStruct> list) {
            list.getClass();
            List<? extends FileStruct> list2 = list;
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 收到文件列表 " + list.size() + " 个: " + C20771a0.m97542h0(list2, null, null, null, 0, null, new InterfaceC16567l() { // from class: vm.e0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C12627c.q.m68482a((FileStruct) obj);
                }
            }, 31, null), new Object[0]);
            C12627c.this.f71285R = System.currentTimeMillis();
            C12627c c12627c = C12627c.this;
            for (FileStruct fileStruct : list2) {
                if (fileStruct.isFile()) {
                    String name = fileStruct.getName();
                    name.getClass();
                    if (c12627c.m68442P0(name)) {
                        c12627c.f71282O.put(fileStruct.getName(), fileStruct);
                    }
                }
            }
            if (C12627c.this.f71284Q) {
                C20852i.m97865d(C1064x0.m5375a(C12627c.this), null, null, new a(C12627c.this, null), 3, null);
            }
        }

        @Override // p585ql.C17732f0.b
        public void onFolderReceiver(List<? extends FileStruct> list) {
            Object next;
            list.getClass();
            List<? extends FileStruct> list2 = list;
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 收到文件夹列表 " + list.size() + " 个: " + C20771a0.m97542h0(list2, null, null, null, 0, null, new InterfaceC16567l() { // from class: vm.f0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C12627c.q.m68483b((FileStruct) obj);
                }
            }, 31, null), new Object[0]);
            C12627c.this.f71285R = System.currentTimeMillis();
            C12627c c12627c = C12627c.this;
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                FileStruct fileStruct = (FileStruct) next;
                if (!fileStruct.isFile() && C19606c0.m93815H(fileStruct.getName(), c12627c.f71272E, true)) {
                    break;
                }
            }
            FileStruct fileStruct2 = (FileStruct) next;
            if (fileStruct2 != null) {
                C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 找到 " + C12627c.this.f71272E + " 目录，进入枚举", new Object[0]);
                C17732f0.m86447h().m86449d(fileStruct2);
                return;
            }
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: 本页无 " + C12627c.this.f71272E + "，拉下一页（看门狗兜底）", new Object[0]);
            C17732f0.m86447h().m86455k();
        }

        @Override // p585ql.C17732f0.b
        public void onSdCardStatusChange(List<? extends SDCardBean> list) {
            list.getClass();
            C15836a.f84054a.m80962q(C12627c.this.m8338O()).mo80959n("离线录音: SD 卡状态变化 " + list.size(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$r */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$loadOfflineRecordList$3", m71961f = "RecordListViewModel.kt", m71962l = {588}, m71963m = "invokeSuspend")
    public static final class r extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public long f71369h;

        /* JADX INFO: renamed from: i */
        public int f71370i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C17732f0 f71371j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12627c f71372k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C17732f0 c17732f0, C12627c c12627c, InterfaceC2014e<? super r> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f71371j = c17732f0;
            this.f71372k = c12627c;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new r(this.f71371j, this.f71372k, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002f  */
        /* JADX WARN: Code duplicated, block: B:15:0x0041 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x005d  */
        /* JADX WARN: Code duplicated, block: B:19:0x0060  */
        /* JADX WARN: Code duplicated, block: B:9:0x0027 A[PHI: r3
          0x0027: PHI (r3v2 long) = (r3v0 long), (r3v4 long) binds: [B:8:0x0018, B:21:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003f -> B:16:0x0042). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r9.f71370i
                r2 = 1
                if (r1 == 0) goto L18
                if (r1 != r2) goto L11
                long r3 = r9.f71369h
                p739xn.C20234p.m95621b(r10)
                goto L42
            L11:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r10)
                r10 = 0
                return r10
            L18:
                p739xn.C20234p.m95621b(r10)
                ql.f0 r10 = r9.f71371j
                r10.m86450e()
                ql.f0 r10 = r9.f71371j
                r10.m86457m()
                r3 = 0
            L27:
                com.zijun.zrun.ui.device.record.c r10 = r9.f71372k
                boolean r10 = com.zijun.zrun.p266ui.device.record.C12627c.m68413j0(r10)
                if (r10 == 0) goto L66
                r5 = 15000(0x3a98, double:7.411E-320)
                int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r10 >= 0) goto L66
                r9.f71369h = r3
                r9.f71370i = r2
                r5 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r10 = p766yo.C20917x0.m98062a(r5, r9)
                if (r10 != r0) goto L42
                return r0
            L42:
                r10 = 500(0x1f4, float:7.0E-43)
                long r5 = (long) r10
                long r3 = r3 + r5
                long r5 = java.lang.System.currentTimeMillis()
                com.zijun.zrun.ui.device.record.c r10 = r9.f71372k
                long r7 = com.zijun.zrun.p266ui.device.record.C12627c.m68402Y(r10)
                long r5 = r5 - r7
                com.zijun.zrun.ui.device.record.c r10 = r9.f71372k
                java.util.LinkedHashMap r10 = com.zijun.zrun.p266ui.device.record.C12627c.m68401X(r10)
                boolean r10 = r10.isEmpty()
                if (r10 == 0) goto L60
                r7 = 2000(0x7d0, double:9.88E-321)
                goto L62
            L60:
                r7 = 3000(0xbb8, double:1.482E-320)
            L62:
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L27
            L66:
                com.zijun.zrun.ui.device.record.c r10 = r9.f71372k
                boolean r10 = com.zijun.zrun.p266ui.device.record.C12627c.m68413j0(r10)
                if (r10 == 0) goto Laa
                lq.a$a r10 = p467lq.C15836a.f84054a
                com.zijun.zrun.ui.device.record.c r0 = r9.f71372k
                java.lang.String r0 = r0.m8338O()
                lq.a$b r10 = r10.m80962q(r0)
                com.zijun.zrun.ui.device.record.c r0 = r9.f71372k
                java.util.LinkedHashMap r0 = com.zijun.zrun.p266ui.device.record.C12627c.m68401X(r0)
                int r0 = r0.size()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "离线录音: 看门狗收尾（elapsed="
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r2 = " 收到文件="
                r1.append(r2)
                r1.append(r0)
                java.lang.String r0 = "）"
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                r1 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r10.mo80959n(r0, r1)
                com.zijun.zrun.ui.device.record.c r10 = r9.f71372k
                com.zijun.zrun.p266ui.device.record.C12627c.m68398U(r10)
            Laa:
                xn.e0 r10 = p739xn.C20221e0.f100007a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.device.record.C12627c.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((r) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$s */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$loadRecordList$1", m71961f = "RecordListViewModel.kt", m71962l = {228}, m71963m = "invokeSuspend")
    public static final class s extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71373h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f71374i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12627c f71375j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$s$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12627c f71376a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f71377b;

            public a(C12627c c12627c, int i10) {
                this.f71376a = c12627c;
                this.f71377b = i10;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16521t> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71376a.f71289u = list;
                this.f71376a.f71290v.clear();
                List<C16521t> list2 = list;
                C12627c c12627c = this.f71376a;
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    C2300w0 c2300w0M68453a1 = c12627c.m68453a1((C16521t) it.next());
                    c12627c.f71290v.put(c2300w0M68453a1.m9618g(), c2300w0M68453a1);
                    arrayList.add(c2300w0M68453a1);
                }
                this.f71376a.f71291w.setValue(arrayList);
                C15836a.f84054a.m80962q(this.f71376a.m8338O()).mo80953a("加载录音列表成功: type=" + this.f71377b + ", 共" + list.size() + "条记录", new Object[0]);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i10, C12627c c12627c, InterfaceC2014e<? super s> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71374i = i10;
            this.f71375j = c12627c;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new s(this.f71374i, this.f71375j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((s) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71373h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<List<C16521t>> interfaceC2026dMo81743e = C17726d0.f90531a.m86442b().mo66949w().mo81743e(this.f71374i);
                    a aVar = new a(this.f71375j, this.f71374i);
                    this.f71373h = 1;
                    if (interfaceC2026dMo81743e.mo1397a(aVar, this) == objM10689f) {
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
                C15836a.f84054a.m80962q(this.f71375j.m8338O()).mo80955c(e10, "加载录音列表失败: type=" + this.f71374i, new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$t */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$startOfflineDownload$1", m71961f = "RecordListViewModel.kt", m71962l = {664}, m71963m = "invokeSuspend")
    public static final class t extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71378h;

        public t(InterfaceC2014e<? super t> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12627c.this.new t(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71378h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C12627c.this.f71278K;
                b.d dVar = b.d.f71303a;
                this.f71378h = 1;
                if (interfaceC2057v.emit(dVar, this) == objM10689f) {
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((t) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$u */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$startOfflineDownload$2", m71961f = "RecordListViewModel.kt", m71962l = {688, 696, 708, 712, 724}, m71963m = "invokeSuspend")
    public static final class u extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: A */
        public int f71380A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ List<c> f71381B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ Context f71382C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ C12627c f71383D;

        /* JADX INFO: renamed from: E */
        public final /* synthetic */ int f71384E;

        /* JADX INFO: renamed from: h */
        public Object f71385h;

        /* JADX INFO: renamed from: i */
        public Object f71386i;

        /* JADX INFO: renamed from: j */
        public Object f71387j;

        /* JADX INFO: renamed from: k */
        public Object f71388k;

        /* JADX INFO: renamed from: l */
        public Object f71389l;

        /* JADX INFO: renamed from: m */
        public Object f71390m;

        /* JADX INFO: renamed from: n */
        public Object f71391n;

        /* JADX INFO: renamed from: o */
        public Object f71392o;

        /* JADX INFO: renamed from: p */
        public Object f71393p;

        /* JADX INFO: renamed from: q */
        public Object f71394q;

        /* JADX INFO: renamed from: r */
        public Object f71395r;

        /* JADX INFO: renamed from: s */
        public int f71396s;

        /* JADX INFO: renamed from: t */
        public int f71397t;

        /* JADX INFO: renamed from: u */
        public int f71398u;

        /* JADX INFO: renamed from: v */
        public int f71399v;

        /* JADX INFO: renamed from: w */
        public int f71400w;

        /* JADX INFO: renamed from: x */
        public int f71401x;

        /* JADX INFO: renamed from: y */
        public boolean f71402y;

        /* JADX INFO: renamed from: z */
        public boolean f71403z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(List<c> list, Context context, C12627c c12627c, int i10, InterfaceC2014e<? super u> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71381B = list;
            this.f71382C = context;
            this.f71383D = c12627c;
            this.f71384E = i10;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m68487j(C12627c c12627c, int i10) {
            c12627c.f71280M.setValue(a.m68464b((a) c12627c.f71280M.getValue(), 0, 0, i10, null, false, 27, null));
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new u(this.f71381B, this.f71382C, this.f71383D, this.f71384E, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((u) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:24:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:27:0x022f  */
        /* JADX WARN: Code duplicated, block: B:28:0x0266  */
        /* JADX WARN: Code duplicated, block: B:30:0x02cc  */
        /* JADX WARN: Code duplicated, block: B:31:0x02cf  */
        /* JADX WARN: Code duplicated, block: B:34:0x02ea  */
        /* JADX WARN: Code duplicated, block: B:36:0x02f9  */
        /* JADX WARN: Code duplicated, block: B:39:0x0357  */
        /* JADX WARN: Code duplicated, block: B:42:0x036c  */
        /* JADX WARN: Code duplicated, block: B:43:0x038c  */
        /* JADX WARN: Code duplicated, block: B:44:0x03dc  */
        /* JADX WARN: Code duplicated, block: B:45:0x03e6  */
        /* JADX WARN: Code duplicated, block: B:48:0x03ff  */
        /* JADX WARN: Code duplicated, block: B:51:0x0445  */
        /* JADX WARN: Code duplicated, block: B:54:0x046a  */
        /* JADX WARN: Code duplicated, block: B:55:0x0496  */
        /* JADX WARN: Code duplicated, block: B:59:0x04e7  */
        /* JADX WARN: Code duplicated, block: B:61:0x04fb  */
        /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x022f -> B:63:0x0540). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x04e7 -> B:60:0x04ea). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x04fb -> B:62:0x0539). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:34:0x02ea
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 1484
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.device.record.C12627c.u.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$v */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel$updateRecordTitle$1", m71961f = "RecordListViewModel.kt", m71962l = {328}, m71963m = "invokeSuspend")
    public static final class v extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71404h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f71405i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f71406j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C12627c f71407k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(long j10, String str, C12627c c12627c, InterfaceC2014e<? super v> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71405i = j10;
            this.f71406j = str;
            this.f71407k = c12627c;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new v(this.f71405i, this.f71406j, this.f71407k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((v) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71404h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                    long j10 = this.f71405i;
                    String str = this.f71406j;
                    this.f71404h = 1;
                    if (interfaceC16029b4Mo66949w.mo81740b(j10, str, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(this.f71407k.m8338O()).mo80953a("更新录音标题成功: id=" + this.f71405i + ", title=" + this.f71406j, new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f71407k.m8338O()).mo80955c(e10, "更新录音标题失败: id=" + this.f71405i, new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$w */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordListViewModel", m71961f = "RecordListViewModel.kt", m71962l = {639}, m71963m = "waitFileBrowseReady")
    public static final class w extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f71408h;

        /* JADX INFO: renamed from: i */
        public long f71409i;

        /* JADX INFO: renamed from: j */
        public int f71410j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f71411k;

        /* JADX INFO: renamed from: m */
        public int f71413m;

        public w(InterfaceC2014e<? super w> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f71411k = obj;
            this.f71413m |= Integer.MIN_VALUE;
            return C12627c.this.m68460h1(this);
        }
    }

    public C12627c() {
        InterfaceC2058w<List<C2300w0>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f71291w = interfaceC2058wM8759a;
        this.f71292x = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<AbstractC12630f> interfaceC2058wM8759a2 = C2045m0.m8759a(AbstractC12630f.b.f71583a);
        this.f71293y = interfaceC2058wM8759a2;
        this.f71294z = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2057v<String> interfaceC2057vM8676b = C2025c0.m8676b(0, 8, null, 5, null);
        this.f71268A = interfaceC2057vM8676b;
        this.f71269B = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2058w<Long> interfaceC2058wM8759a3 = C2045m0.m8759a(0L);
        this.f71270C = interfaceC2058wM8759a3;
        this.f71271D = C2030f.m8696b(interfaceC2058wM8759a3);
        this.f71272E = "JL_REC";
        this.f71273F = C20803r.m97728o(".opu", ".ogg", ".opus", ".wav", ".mp3", ".sbc", ".amr", ".aac");
        this.f71274G = 512L;
        this.f71275H = 3000L;
        InterfaceC2058w<List<c>> interfaceC2058wM8759a4 = C2045m0.m8759a(C20803r.m97725l());
        this.f71276I = interfaceC2058wM8759a4;
        this.f71277J = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2057v<b> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 16, null, 5, null);
        this.f71278K = interfaceC2057vM8676b2;
        this.f71279L = C2030f.m8695a(interfaceC2057vM8676b2);
        InterfaceC2058w<a> interfaceC2058wM8759a5 = C2045m0.m8759a(new a(0, 0, 0, null, false, 31, null));
        this.f71280M = interfaceC2058wM8759a5;
        this.f71281N = C2030f.m8696b(interfaceC2058wM8759a5);
        this.f71282O = new LinkedHashMap<>();
    }

    /* JADX INFO: renamed from: A0 */
    public final Object m68427A0(FileStruct fileStruct, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        C17732f0.m86447h().m86451f(C20802q.m97718e(fileStruct), new g(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m68428B0(long j10) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new h(j10, this, null), 3, null);
    }

    /* JADX INFO: renamed from: C0 */
    public final Object m68429C0(File file, FileStruct fileStruct, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        C17732f0.m86447h().m86459o(file.getAbsolutePath(), fileStruct, new i(fileStruct, interfaceC16567l, file, c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: D0 */
    public final Object m68430D0(List<String> list, File file, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        ArrayList arrayList = new ArrayList();
        arrayList.add("-y");
        arrayList.addAll(list);
        arrayList.addAll(C20803r.m97728o("-codec:a", "libmp3lame", "-q:a", "4", file.getAbsolutePath()));
        C18166c c18166c = new C18166c();
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        C18166c c18166cM88481b = c18166c.m88481b((String[]) Arrays.copyOf(strArr, strArr.length));
        C15836a.f84054a.m80962q(m8338O()).mo80956h("离线录音: ffmpeg 转码开始 cmd=" + c18166cM88481b.m88483d(), new Object[0]);
        C18170g.f93269a.m88487d(c18166cM88481b, new j(file, this, c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m68431E0() {
        if (this.f71284Q) {
            this.f71284Q = false;
            LinkedHashMap<String, FileStruct> linkedHashMap = this.f71282O;
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry<String, FileStruct> entry : linkedHashMap.entrySet()) {
                arrayList.add(new c(entry.getKey(), entry.getValue().getCluster(), false, 4, null));
            }
            this.f71276I.setValue(arrayList);
            C15836a.b bVarM80962q = C15836a.f84054a.m80962q(m8338O());
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((c) it.next()).m68475c());
            }
            bVarM80962q.mo80959n("离线录音: 枚举完成，共 " + size + " 个音频文件: " + arrayList2, new Object[0]);
            m8339P(new k(arrayList, null));
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final String m68432F0(long j10) {
        long j11 = j10 / ((long) 1000);
        long j12 = 60;
        long j13 = j11 % j12;
        long j14 = j11 / j12;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j14), Long.valueOf(j13)}, 2));
    }

    /* JADX INFO: renamed from: G0 */
    public final InterfaceC2041k0<a> m68433G0() {
        return this.f71281N;
    }

    /* JADX INFO: renamed from: H0 */
    public final InterfaceC2021a0<b> m68434H0() {
        return this.f71279L;
    }

    /* JADX INFO: renamed from: I0 */
    public final InterfaceC2041k0<List<c>> m68435I0() {
        return this.f71277J;
    }

    /* JADX INFO: renamed from: J0 */
    public final InterfaceC2021a0<String> m68436J0() {
        return this.f71269B;
    }

    /* JADX INFO: renamed from: K0 */
    public final InterfaceC2041k0<Long> m68437K0() {
        return this.f71271D;
    }

    /* JADX INFO: renamed from: L0 */
    public final InterfaceC2041k0<List<C2300w0>> m68438L0() {
        return this.f71292x;
    }

    /* JADX INFO: renamed from: M0 */
    public final InterfaceC2041k0<AbstractC12630f> m68439M0() {
        return this.f71294z;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m68440N0(Context context) {
        context.getClass();
        if (this.f71287s == null) {
            this.f71287s = C21305n.f103169t.m99298a(context);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new l(null), 3, null);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new m(null), 3, null);
            C20852i.m97865d(C1064x0.m5375a(this), null, null, new n(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final Object m68441O0(File file, int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new o(file, i10, null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m68442P0(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        List<String> list = this.f71273F;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (C19606c0.m93814G(lowerCase, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m68443Q0() {
        if (this.f71284Q) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("离线录音列表枚举进行中，忽略重复触发", new Object[0]);
            return;
        }
        C17732f0 c17732f0M86447h = C17732f0.m86447h();
        if (!c17732f0M86447h.m86454j()) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("离线录音: FileBrowse 未就绪，进入等待重试（init=" + FileBrowseManager.getInstance().isInit() + " 在线设备=" + FileBrowseManager.getInstance().getOnlineDev().size() + "）", new Object[0]);
            m8339P(new p(null));
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80959n("离线录音: 开始枚举设备录音目录 " + this.f71272E, new Object[0]);
        this.f71284Q = true;
        this.f71282O.clear();
        this.f71276I.setValue(C20803r.m97725l());
        this.f71285R = System.currentTimeMillis();
        if (this.f71283P == null) {
            q qVar = new q();
            this.f71283P = qVar;
            c17732f0M86447h.m86448c(qVar);
        }
        m8339P(new r(c17732f0M86447h, this, null));
    }

    /* JADX INFO: renamed from: R0 */
    public final void m68444R0(int i10) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new s(i10, this, null), 3, null);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m68445S0(String str) {
        this.f71282O.remove(str);
        InterfaceC2058w<List<c>> interfaceC2058w = this.f71276I;
        List<c> value = interfaceC2058w.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!C15526s.m79938b(((c) obj).m68475c(), str)) {
                arrayList.add(obj);
            }
        }
        interfaceC2058w.setValue(arrayList);
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m68446T0(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return C19606c0.m93814G(lowerCase, ".opu", false, 2, null) || C19606c0.m93814G(lowerCase, ".ogg", false, 2, null);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m68447U0() {
        this.f71284Q = false;
        C17732f0.b bVar = this.f71283P;
        if (bVar != null) {
            C17732f0.m86447h().m86458n(bVar);
        }
        this.f71283P = null;
    }

    /* JADX INFO: renamed from: V0 */
    public final void m68448V0(String str) {
        C2300w0 c2300w0 = this.f71290v.get(str);
        if (c2300w0 != null) {
            c2300w0.m9625n(0);
            c2300w0.m9623l("00:00");
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final long m68449W0(File file) {
        Long lM93804x;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            long jLongValue = (strExtractMetadata == null || (lM93804x = C19604b0.m93804x(strExtractMetadata)) == null) ? 0L : lM93804x.longValue();
            mediaMetadataRetriever.release();
            return jLongValue;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80960o(e10, "取音频时长失败: " + file.getName(), new Object[0]);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m68450X0(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4];
                boolean z10 = fileInputStream.read(bArr) == 4 && Arrays.equals(bArr, new byte[]{79, 103, 103, CommandCode.COMMAND_SHAVE_SWITCH});
                C15099c.m78093a(fileInputStream, null);
                return z10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80960o(e10, "离线录音: 魔数嗅探失败 " + file.getName(), new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m68451Y0(Context context, int i10) {
        context.getClass();
        List<c> value = this.f71276I.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((c) obj).m68476d()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            m8339P(new t(null));
        } else {
            C20852i.m97865d(C1064x0.m5375a(this), C20834e1.m97804b(), null, new u(arrayList, context, this, i10, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m68452Z0() {
        C21305n c21305n = this.f71287s;
        if (c21305n != null) {
            c21305n.m99293S();
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final C2300w0 m68453a1(C16521t c16521t) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault());
        String strValueOf = String.valueOf(c16521t.m83069e());
        String strM83072h = c16521t.m83072h();
        String str = simpleDateFormat.format(Long.valueOf(c16521t.m83066b()));
        str.getClass();
        return new C2300w0(strValueOf, strM83072h, str, m68432F0(c16521t.m83067c()), c16521t.m83068d(), null, false, 0, false, 480, null);
    }

    /* JADX INFO: renamed from: b1 */
    public final void m68454b1(c cVar) {
        cVar.getClass();
        InterfaceC2058w<List<c>> interfaceC2058w = this.f71276I;
        List<c> value = interfaceC2058w.getValue();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(value, 10));
        for (c cVarM68473b : value) {
            if (C15526s.m79938b(cVarM68473b.m68475c(), cVar.m68475c())) {
                cVarM68473b = c.m68473b(cVarM68473b, null, 0, !cVarM68473b.m68476d(), 3, null);
            }
            arrayList.add(cVarM68473b);
        }
        interfaceC2058w.setValue(arrayList);
    }

    /* JADX INFO: renamed from: c1 */
    public final void m68455c1(String str, String str2) {
        str.getClass();
        str2.getClass();
        C21305n c21305n = this.f71287s;
        if (c21305n == null) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("AudioPlayer未初始化", new Object[0]);
        } else if (c21305n.m99284J(str2)) {
            c21305n.m99286L();
        } else {
            c21305n.m99287M(str2, str);
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m68456d1(String str, long j10) {
        C2300w0 c2300w0 = this.f71290v.get(str);
        if (c2300w0 != null) {
            c2300w0.m9623l(m68432F0(j10));
        }
    }

    /* JADX INFO: renamed from: e1 */
    public final void m68457e1(String str, boolean z10, boolean z11) {
        C2300w0 c2300w0 = this.f71290v.get(str);
        if (c2300w0 != null) {
            boolean z12 = c2300w0.m9622k() != z10;
            c2300w0.m9624m(z10);
            c2300w0.m9626o(z11);
            if (z12) {
                this.f71268A.mo8667b(str);
            }
            C15836a.f84054a.m80962q(m8338O()).mo80953a("更新播放状态: id=" + str + ", isPlaying=" + z10 + ", showProgress=" + z11, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m68458f1(String str, int i10) {
        C2300w0 c2300w0 = this.f71290v.get(str);
        if (c2300w0 != null) {
            c2300w0.m9625n(i10);
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m68459g1(long j10, String str) {
        str.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new v(j10, str, this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0094 -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h1 */
    public final java.lang.Object m68460h1(bo.InterfaceC2014e<? super java.lang.Boolean> r11) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.zijun.zrun.p266ui.device.record.C12627c.w
            if (r0 == 0) goto L13
            r0 = r11
            com.zijun.zrun.ui.device.record.c$w r0 = (com.zijun.zrun.p266ui.device.record.C12627c.w) r0
            int r1 = r0.f71413m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f71413m = r1
            goto L18
        L13:
            com.zijun.zrun.ui.device.record.c$w r0 = new com.zijun.zrun.ui.device.record.c$w
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f71411k
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f71413m
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L33
            int r2 = r0.f71410j
            long r5 = r0.f71409i
            java.lang.Object r7 = r0.f71408h
            ql.f0 r7 = (p585ql.C17732f0) r7
            p739xn.C20234p.m95621b(r11)
        L31:
            r11 = r2
            goto L97
        L33:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r11)
            r11 = 0
            return r11
        L3a:
            p739xn.C20234p.m95621b(r11)
            ql.f0 r11 = p585ql.C17732f0.m86447h()
            r5 = 0
            r7 = r11
            r11 = r3
        L45:
            r8 = 10000(0x2710, double:4.9407E-320)
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 >= 0) goto L9c
            boolean r2 = r7.m86454j()
            if (r2 == 0) goto L56
            java.lang.Boolean r11 = p314eo.C13431b.m71954a(r4)
            return r11
        L56:
            r8 = 2000(0x7d0, double:9.88E-321)
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 < 0) goto L85
            if (r11 != 0) goto L85
            com.jieli.watchtool.JLBluetoothHelper r11 = com.jieli.watchtool.JLBluetoothHelper.getInstance()
            android.bluetooth.BluetoothDevice r11 = r11.getConnectDevice()
            if (r11 == 0) goto L69
            goto L83
        L69:
            lq.a$a r11 = p467lq.C15836a.f84054a
            java.lang.String r2 = r10.m8338O()
            lq.a$b r11 = r11.m80962q(r2)
            java.lang.String r2 = "离线录音: JL 链路未连接，主动 restartJlBluetoothConnection 唤起"
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r11.mo80959n(r2, r8)
            ql.r$a r11 = p585ql.C17762r.f90892k1
            ql.r r11 = r11.m86958a()
            r11.m86936u3()
        L83:
            r2 = r4
            goto L86
        L85:
            r2 = r11
        L86:
            r0.f71408h = r7
            r0.f71409i = r5
            r0.f71410j = r2
            r0.f71413m = r4
            r8 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r11 = p766yo.C20917x0.m98062a(r8, r0)
            if (r11 != r1) goto L31
            return r1
        L97:
            r2 = 500(0x1f4, float:7.0E-43)
            long r8 = (long) r2
            long r5 = r5 + r8
            goto L45
        L9c:
            boolean r11 = r7.m86454j()
            java.lang.Boolean r11 = p314eo.C13431b.m71954a(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.device.record.C12627c.m68460h1(bo.e):java.lang.Object");
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C21305n c21305n = this.f71287s;
        if (c21305n != null) {
            c21305n.m99289O();
        }
        this.f71287s = null;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("RecordListViewModel cleared", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: x0 */
    public final Object m68461x0(File file, File file2, InterfaceC2014e<? super Boolean> interfaceC2014e) throws Throwable {
        d dVar;
        boolean zM68450X0;
        File file3;
        File file4;
        Object objM68462y0;
        File file5;
        File file6 = file2;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f71315o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f71315o = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object objM68430D0 = dVar.f71313m;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f71315o;
        if (i11 != 0) {
            if (i11 == 1) {
                C20234p.m95621b(objM68430D0);
                return objM68430D0;
            }
            if (i11 == 2) {
                boolean z10 = dVar.f71311k;
                file3 = (File) dVar.f71310j;
                File file7 = (File) dVar.f71309i;
                File file8 = (File) dVar.f71308h;
                C20234p.m95621b(objM68430D0);
                zM68450X0 = z10;
                file6 = file7;
                file4 = file8;
                objM68462y0 = objM68430D0;
            } else {
                if (i11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file5 = (File) dVar.f71310j;
                C20234p.m95621b(objM68430D0);
            }
            boolean zBooleanValue = ((Boolean) objM68430D0).booleanValue();
            file5.delete();
            return C13431b.m71954a(zBooleanValue);
        }
        C20234p.m95621b(objM68430D0);
        zM68450X0 = m68450X0(file);
        C15836a.f84054a.m80962q(m8338O()).mo80956h("离线录音: 转码分流 " + file.getName() + " isOggContainer=" + zM68450X0, new Object[0]);
        if (zM68450X0) {
            List<String> listM97728o = C20803r.m97728o("-i", file.getAbsolutePath());
            dVar.f71308h = C13441l.m71974a(file);
            dVar.f71309i = C13441l.m71974a(file6);
            dVar.f71311k = zM68450X0;
            dVar.f71315o = 1;
            Object objM68430D1 = m68430D0(listM97728o, file6, dVar);
            if (objM68430D1 != objM10689f) {
                return objM68430D1;
            }
        } else {
            file3 = new File(file.getParentFile(), C15110n.m78134y(file) + ".pcm");
            dVar.f71308h = C13441l.m71974a(file);
            dVar.f71309i = file6;
            dVar.f71310j = file3;
            dVar.f71311k = zM68450X0;
            dVar.f71315o = 2;
            file4 = file;
            objM68462y0 = m68462y0(file4, file3, dVar);
            if (objM68462y0 != objM10689f) {
            }
        }
        return objM10689f;
        boolean zBooleanValue2 = ((Boolean) objM68462y0).booleanValue();
        if (!zBooleanValue2) {
            file3.delete();
            return C13431b.m71954a(false);
        }
        List<String> listM97728o2 = C20803r.m97728o("-f", "s16le", "-ar", "16000", "-ac", "1", "-i", file3.getAbsolutePath());
        dVar.f71308h = C13441l.m71974a(file4);
        dVar.f71309i = C13441l.m71974a(file6);
        dVar.f71310j = file3;
        dVar.f71311k = zM68450X0;
        dVar.f71312l = zBooleanValue2;
        dVar.f71315o = 3;
        objM68430D0 = m68430D0(listM97728o2, file6, dVar);
        if (objM68430D0 != objM10689f) {
            file5 = file3;
            boolean zBooleanValue3 = ((Boolean) objM68430D0).booleanValue();
            file5.delete();
            return C13431b.m71954a(zBooleanValue3);
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: y0 */
    public final Object m68462y0(File file, File file2, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        try {
            if (this.f71286S == null) {
                this.f71286S = new OpusManager();
            }
            OpusManager opusManager = this.f71286S;
            if (opusManager != null) {
                opusManager.decodeFile(file.getAbsolutePath(), file2.getAbsolutePath(), new e(file, file2, c20876n));
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "离线录音: opus 解码器初始化/调用失败 " + file.getName(), new Object[0]);
            if (c20876n.isActive()) {
                C20233o.a aVar = C20233o.f100018b;
                c20876n.resumeWith(C20233o.m95611b(C13431b.m71954a(false)));
            }
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m68463z0(int i10) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new f(i10, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$b */
    public static abstract class b {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final int f71300a;

            public a(int i10) {
                super(null);
                this.f71300a = i10;
            }

            /* JADX INFO: renamed from: a */
            public final int m68471a() {
                return this.f71300a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && this.f71300a == ((a) obj).f71300a;
            }

            public int hashCode() {
                return Integer.hashCode(this.f71300a);
            }

            public String toString() {
                return "Completed(failCount=" + this.f71300a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$b$b, reason: collision with other inner class name */
        public static final class C21638b extends b {

            /* JADX INFO: renamed from: a */
            public static final C21638b f71301a = new C21638b();

            public C21638b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$b$c */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f71302a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$b$d */
        public static final class d extends b {

            /* JADX INFO: renamed from: a */
            public static final d f71303a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$b$e */
        public static final class e extends b {

            /* JADX INFO: renamed from: a */
            public final List<c> f71304a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(List<c> list) {
                super(null);
                list.getClass();
                this.f71304a = list;
            }

            /* JADX INFO: renamed from: a */
            public final List<c> m68472a() {
                return this.f71304a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && C15526s.m79938b(this.f71304a, ((e) obj).f71304a);
            }

            public int hashCode() {
                return this.f71304a.hashCode();
            }

            public String toString() {
                return "ShowList(items=" + this.f71304a + ")";
            }
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f71305a;

        /* JADX INFO: renamed from: b */
        public final int f71306b;

        /* JADX INFO: renamed from: c */
        public final boolean f71307c;

        public c(String str, int i10, boolean z10) {
            str.getClass();
            this.f71305a = str;
            this.f71306b = i10;
            this.f71307c = z10;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ c m68473b(c cVar, String str, int i10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = cVar.f71305a;
            }
            if ((i11 & 2) != 0) {
                i10 = cVar.f71306b;
            }
            if ((i11 & 4) != 0) {
                z10 = cVar.f71307c;
            }
            return cVar.m68474a(str, i10, z10);
        }

        /* JADX INFO: renamed from: a */
        public final c m68474a(String str, int i10, boolean z10) {
            str.getClass();
            return new c(str, i10, z10);
        }

        /* JADX INFO: renamed from: c */
        public final String m68475c() {
            return this.f71305a;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m68476d() {
            return this.f71307c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C15526s.m79938b(this.f71305a, cVar.f71305a) && this.f71306b == cVar.f71306b && this.f71307c == cVar.f71307c;
        }

        public int hashCode() {
            return (((this.f71305a.hashCode() * 31) + Integer.hashCode(this.f71306b)) * 31) + Boolean.hashCode(this.f71307c);
        }

        public String toString() {
            return "OfflineRecordItem(name=" + this.f71305a + ", cluster=" + this.f71306b + ", isSelected=" + this.f71307c + ")";
        }

        public /* synthetic */ c(String str, int i10, boolean z10, int i11, C15509j c15509j) {
            this(str, i10, (i11 & 4) != 0 ? false : z10);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f71295a;

        /* JADX INFO: renamed from: b */
        public final int f71296b;

        /* JADX INFO: renamed from: c */
        public final int f71297c;

        /* JADX INFO: renamed from: d */
        public final String f71298d;

        /* JADX INFO: renamed from: e */
        public final boolean f71299e;

        public /* synthetic */ a(int i10, int i11, int i12, String str, boolean z10, int i13, C15509j c15509j) {
            this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? "" : str, (i13 & 16) != 0 ? false : z10);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ a m68464b(a aVar, int i10, int i11, int i12, String str, boolean z10, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i10 = aVar.f71295a;
            }
            if ((i13 & 2) != 0) {
                i11 = aVar.f71296b;
            }
            if ((i13 & 4) != 0) {
                i12 = aVar.f71297c;
            }
            if ((i13 & 8) != 0) {
                str = aVar.f71298d;
            }
            if ((i13 & 16) != 0) {
                z10 = aVar.f71299e;
            }
            boolean z11 = z10;
            int i14 = i12;
            return aVar.m68465a(i10, i11, i14, str, z11);
        }

        /* JADX INFO: renamed from: a */
        public final a m68465a(int i10, int i11, int i12, String str, boolean z10) {
            str.getClass();
            return new a(i10, i11, i12, str, z10);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m68466c() {
            return this.f71299e;
        }

        /* JADX INFO: renamed from: d */
        public final int m68467d() {
            return this.f71295a;
        }

        /* JADX INFO: renamed from: e */
        public final String m68468e() {
            return this.f71298d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f71295a == aVar.f71295a && this.f71296b == aVar.f71296b && this.f71297c == aVar.f71297c && C15526s.m79938b(this.f71298d, aVar.f71298d) && this.f71299e == aVar.f71299e;
        }

        /* JADX INFO: renamed from: f */
        public final int m68469f() {
            return this.f71297c;
        }

        /* JADX INFO: renamed from: g */
        public final int m68470g() {
            return this.f71296b;
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.f71295a) * 31) + Integer.hashCode(this.f71296b)) * 31) + Integer.hashCode(this.f71297c)) * 31) + this.f71298d.hashCode()) * 31) + Boolean.hashCode(this.f71299e);
        }

        public String toString() {
            return "DownloadQueueState(current=" + this.f71295a + ", total=" + this.f71296b + ", percent=" + this.f71297c + ", fileName=" + this.f71298d + ", active=" + this.f71299e + ")";
        }

        public a(int i10, int i11, int i12, String str, boolean z10) {
            str.getClass();
            this.f71295a = i10;
            this.f71296b = i11;
            this.f71297c = i12;
            this.f71298d = str;
            this.f71299e = z10;
        }

        public a() {
            this(0, 0, 0, null, false, 31, null);
        }
    }
}
