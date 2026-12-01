package p789zl;

import android.content.Context;
import android.media.AudioManager;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.component.audio.AudioConfig;
import java.io.File;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p567q2.C17550b;
import p567q2.C17557e0;
import p567q2.C17590w;
import p567q2.InterfaceC17561g0;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p687vo.C19633v;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p745y2.InterfaceC20477q0;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import sk.C18510e;
import sk.EnumC18512g;
import to.C18912h;

/* JADX INFO: renamed from: zl.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C21305n {

    /* JADX INFO: renamed from: t */
    public static final a f103169t = new a(null);

    /* JADX INFO: renamed from: u */
    public static volatile C21305n f103170u;

    /* JADX INFO: renamed from: a */
    public final Context f103171a;

    /* JADX INFO: renamed from: b */
    public final String f103172b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20877n0 f103173c;

    /* JADX INFO: renamed from: d */
    public InterfaceC20477q0 f103174d;

    /* JADX INFO: renamed from: e */
    public InterfaceC20820b2 f103175e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20227i f103176f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC20227i f103177g;

    /* JADX INFO: renamed from: h */
    public final AudioManager.OnAudioFocusChangeListener f103178h;

    /* JADX INFO: renamed from: i */
    public boolean f103179i;

    /* JADX INFO: renamed from: j */
    public String f103180j;

    /* JADX INFO: renamed from: k */
    public String f103181k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC2058w<b> f103182l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2041k0<b> f103183m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC2058w<Integer> f103184n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC2041k0<Integer> f103185o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC2058w<Long> f103186p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC2041k0<Long> f103187q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC2058w<Long> f103188r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2041k0<Long> f103189s;

    /* JADX INFO: renamed from: zl.n$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103196a;

        static {
            int[] iArr = new int[EnumC18512g.values().length];
            try {
                iArr[EnumC18512g.BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18512g.BLUETOOTH_SCO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18512g.WIRED_HEADSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC18512g.SPEAKER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC18512g.EARPIECE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f103196a = iArr;
        }
    }

    /* JADX INFO: renamed from: zl.n$d */
    public static final class d implements InterfaceC17561g0.d {
        public d() {
        }

        @Override // p567q2.InterfaceC17561g0.d
        /* JADX INFO: renamed from: B */
        public void mo85691B(C17557e0 c17557e0) {
            c17557e0.getClass();
            C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80955c(c17557e0, "播放器错误", new Object[0]);
            InterfaceC2058w interfaceC2058w = C21305n.this.f103182l;
            String message = c17557e0.getMessage();
            if (message == null) {
                message = "播放错误";
            }
            interfaceC2058w.setValue(new b.C21799b(message));
            C21305n.this.m99276B();
        }

        @Override // p567q2.InterfaceC17561g0.d
        public void onIsPlayingChanged(boolean z10) {
            C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("onIsPlayingChanged: " + z10, new Object[0]);
            C21305n c21305n = C21305n.this;
            if (z10) {
                c21305n.m99292R();
            } else {
                c21305n.m99294T();
            }
        }

        @Override // p567q2.InterfaceC17561g0.d
        public void onPlaybackStateChanged(int i10) {
            if (i10 == 1) {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("Player STATE_IDLE", new Object[0]);
                return;
            }
            if (i10 == 2) {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("Player STATE_BUFFERING", new Object[0]);
                return;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("Player STATE_ENDED", new Object[0]);
                C21305n.this.m99285K();
                return;
            }
            C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("Player STATE_READY", new Object[0]);
            InterfaceC20477q0 interfaceC20477q0 = C21305n.this.f103174d;
            long duration = interfaceC20477q0 != null ? interfaceC20477q0.getDuration() : 0L;
            if (duration > 0) {
                C21305n.this.f103188r.setValue(Long.valueOf(duration));
            }
        }
    }

    /* JADX INFO: renamed from: zl.n$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$onPlaybackCompleted$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {602}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103198h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103198h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("播放完成", new Object[0]);
                C21305n.this.m99294T();
                C21305n.this.f103184n.setValue(C13431b.m71958e(100));
                C21305n.this.f103186p.setValue(C21305n.this.f103188r.getValue());
                InterfaceC2058w interfaceC2058w = C21305n.this.f103182l;
                String str = C21305n.this.f103180j;
                if (str == null) {
                    str = "";
                }
                interfaceC2058w.setValue(new b.a(str));
                this.f103198h = 1;
                if (C20917x0.m98062a(500L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (C21305n.this.f103182l.getValue() instanceof b.a) {
                C21305n.this.m99293S();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: zl.n$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$pause$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103200h;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f103200h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                InterfaceC20477q0 interfaceC20477q0 = C21305n.this.f103174d;
                if (interfaceC20477q0 != null && interfaceC20477q0.isPlaying()) {
                    InterfaceC20477q0 interfaceC20477q1 = C21305n.this.f103174d;
                    if (interfaceC20477q1 != null) {
                        interfaceC20477q1.pause();
                    }
                    InterfaceC2058w interfaceC2058w = C21305n.this.f103182l;
                    String str = C21305n.this.f103180j;
                    if (str == null) {
                        str = "";
                    }
                    interfaceC2058w.setValue(new b.d(str));
                    C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("暂停播放", new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80955c(e10, "暂停失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: zl.n$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$play$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {StatusLine.HTTP_MISDIRECTED_REQUEST}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103202h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f103204j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f103205k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f103204j = str;
            this.f103205k = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new g(this.f103204j, this.f103205k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20477q0 interfaceC20477q0;
            InterfaceC20477q0 interfaceC20477q1;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103202h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    if (C15526s.m79938b(C21305n.this.f103180j, this.f103204j) && (interfaceC20477q1 = C21305n.this.f103174d) != null && interfaceC20477q1.isPlaying()) {
                        C21305n.this.m99286L();
                        return C20221e0.f100007a;
                    }
                    if (C15526s.m79938b(C21305n.this.f103180j, this.f103204j) && (C21305n.this.f103182l.getValue() instanceof b.d)) {
                        C21305n.this.m99291Q();
                        return C20221e0.f100007a;
                    }
                    if (!C15526s.m79938b(C21305n.this.f103180j, this.f103204j) && (interfaceC20477q0 = C21305n.this.f103174d) != null && interfaceC20477q0.isPlaying()) {
                        C21305n.this.m99293S();
                        this.f103202h = 1;
                        if (C20917x0.m98062a(100L, this) == objM10689f) {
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
                if (!new File(this.f103204j).exists()) {
                    C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80954b("音频文件不存在: " + this.f103204j, new Object[0]);
                    C21305n.this.f103182l.setValue(new b.C21799b("文件不存在"));
                    return C20221e0.f100007a;
                }
                if (!C21305n.this.m99290P()) {
                    C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80959n("⚠️ 无法获得音频焦点，仍尝试播放", new Object[0]);
                }
                C21305n.this.m99277C();
                C21305n.this.m99279E().m89803C();
                EnumC18512g enumC18512gM89820t = C21305n.this.m99279E().m89820t();
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C21305n.this.f103172b).mo80956h("📱 当前音频输出模式: " + enumC18512gM89820t, new Object[0]);
                C21305n.this.m99275A(enumC18512gM89820t);
                C21305n.this.f103181k = this.f103205k;
                if (C15526s.m79938b(C21305n.this.f103180j, this.f103204j) && C21305n.this.f103174d != null && ((Number) C21305n.this.f103188r.getValue()).longValue() > 0) {
                    aVar.m80962q(C21305n.this.f103172b).mo80953a("✅ 文件已预加载，直接开始播放: " + this.f103204j, new Object[0]);
                    InterfaceC20477q0 interfaceC20477q2 = C21305n.this.f103174d;
                    if (interfaceC20477q2 != null) {
                        interfaceC20477q2.mo85673h(true);
                    }
                    InterfaceC20477q0 interfaceC20477q3 = C21305n.this.f103174d;
                    if (interfaceC20477q3 != null) {
                        interfaceC20477q3.play();
                    }
                    C21305n.this.f103182l.setValue(new b.e(this.f103205k, this.f103204j));
                    return C20221e0.f100007a;
                }
                C21305n.this.f103180j = this.f103204j;
                aVar.m80962q(C21305n.this.f103172b).mo80953a("🎵 开始播放: " + this.f103204j, new Object[0]);
                C21305n.this.m99277C();
                C17590w c17590wM85841b = C17590w.m85841b("file://" + this.f103204j);
                c17590wM85841b.getClass();
                InterfaceC20477q0 interfaceC20477q4 = C21305n.this.f103174d;
                if (interfaceC20477q4 != null) {
                    interfaceC20477q4.mo85663z(c17590wM85841b);
                    interfaceC20477q4.mo85668a();
                    interfaceC20477q4.play();
                }
                C21305n.this.f103182l.setValue(new b.e(this.f103205k, this.f103204j));
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80955c(e10, "播放失败", new Object[0]);
                InterfaceC2058w interfaceC2058w = C21305n.this.f103182l;
                String message = e10.getMessage();
                interfaceC2058w.setValue(new b.C21799b(message != null ? message : "播放失败"));
                C21305n.this.m99276B();
            }
        }
    }

    /* JADX INFO: renamed from: zl.n$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$release$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103206h;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f103206h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C21305n.this.m99293S();
            InterfaceC20477q0 interfaceC20477q0 = C21305n.this.f103174d;
            if (interfaceC20477q0 != null) {
                interfaceC20477q0.release();
            }
            C21305n.this.f103174d = null;
            C21305n.this.m99276B();
            C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("ExoPlayer 已释放", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: zl.n$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$resume$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103208h;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f103208h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                if (C21305n.this.f103182l.getValue() instanceof b.d) {
                    InterfaceC20477q0 interfaceC20477q0 = C21305n.this.f103174d;
                    if (interfaceC20477q0 != null) {
                        interfaceC20477q0.mo85673h(true);
                    }
                    InterfaceC20477q0 interfaceC20477q1 = C21305n.this.f103174d;
                    if (interfaceC20477q1 != null) {
                        interfaceC20477q1.play();
                    }
                    InterfaceC2058w interfaceC2058w = C21305n.this.f103182l;
                    String str = C21305n.this.f103181k;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String str3 = C21305n.this.f103180j;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    interfaceC2058w.setValue(new b.e(str, str2));
                    C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("恢复播放", new Object[0]);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80955c(e10, "恢复播放失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: zl.n$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$startProgressUpdate$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {576}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103210h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103210h;
            if (i10 != 0 && i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            do {
                InterfaceC20477q0 interfaceC20477q0 = C21305n.this.f103174d;
                if (interfaceC20477q0 == null || !interfaceC20477q0.isPlaying()) {
                    return C20221e0.f100007a;
                }
                try {
                    InterfaceC20477q0 interfaceC20477q1 = C21305n.this.f103174d;
                    long currentPosition = interfaceC20477q1 != null ? interfaceC20477q1.getCurrentPosition() : 0L;
                    InterfaceC20477q0 interfaceC20477q2 = C21305n.this.f103174d;
                    long duration = interfaceC20477q2 != null ? interfaceC20477q2.getDuration() : 0L;
                    C21305n.this.f103186p.setValue(C13431b.m71959f(currentPosition));
                    if (duration > 0) {
                        C21305n.this.f103188r.setValue(C13431b.m71959f(duration));
                        C21305n.this.f103184n.setValue(C13431b.m71958e(C18912h.m91900l((int) ((currentPosition / duration) * 100), 0, 100)));
                    }
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80955c(e10, "更新进度失败", new Object[0]);
                }
                this.f103210h = 1;
            } while (C20917x0.m98062a(100L, this) != objM10689f);
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: zl.n$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$stop$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103212h;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f103212h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80953a("停止播放", new Object[0]);
                C21305n.this.m99294T();
                InterfaceC20477q0 interfaceC20477q0 = C21305n.this.f103174d;
                if (interfaceC20477q0 != null) {
                    interfaceC20477q0.stop();
                    interfaceC20477q0.mo85662x();
                }
                C21305n.this.m99297d();
                C21305n.this.f103182l.setValue(b.c.f103192a);
                C21305n.this.f103184n.setValue(C13431b.m71958e(0));
                C21305n.this.f103186p.setValue(C13431b.m71959f(0L));
                C21305n.this.f103188r.setValue(C13431b.m71959f(0L));
                C21305n.this.f103180j = null;
                C21305n.this.f103181k = null;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C21305n.this.f103172b).mo80955c(e10, "停止失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: zl.n$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.ExoAudioPlayerManager$subscribeToAudioOutputChanges$1", m71961f = "ExoAudioPlayerManager.kt", m71962l = {WebSocketProtocol.PAYLOAD_SHORT}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103214h;

        /* JADX INFO: renamed from: zl.n$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C21305n f103216a;

            public a(C21305n c21305n) {
                this.f103216a = c21305n;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(EnumC18512g enumC18512g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f103216a.f103172b).mo80956h("🔄 音频输出模式变化: " + enumC18512g, new Object[0]);
                InterfaceC20477q0 interfaceC20477q0 = this.f103216a.f103174d;
                if (interfaceC20477q0 != null && interfaceC20477q0.isPlaying()) {
                    this.f103216a.m99275A(enumC18512g);
                }
                return C20221e0.f100007a;
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21305n.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103214h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<EnumC18512g> interfaceC2041k0M89819s = C21305n.this.m99279E().m89819s();
                a aVar = new a(C21305n.this);
                this.f103214h = 1;
                if (interfaceC2041k0M89819s.mo1397a(aVar, this) == objM10689f) {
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

    public C21305n(Context context) {
        this.f103171a = context;
        this.f103172b = "ExoAudioPlayerManager";
        this.f103173c = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97805c()));
        this.f103176f = C20228j.m95603a(new InterfaceC16556a() { // from class: zl.k
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C21305n.m99252c(this.f103162a);
            }
        });
        this.f103177g = C20228j.m95603a(new InterfaceC16556a() { // from class: zl.l
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C21305n.m99250a(this.f103163a);
            }
        });
        this.f103178h = new AudioManager.OnAudioFocusChangeListener() { // from class: zl.m
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i10) {
                C21305n.m99251b(this.f103167a, i10);
            }
        };
        InterfaceC2058w<b> interfaceC2058wM8759a = C2045m0.m8759a(b.c.f103192a);
        this.f103182l = interfaceC2058wM8759a;
        this.f103183m = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(0);
        this.f103184n = interfaceC2058wM8759a2;
        this.f103185o = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Long> interfaceC2058wM8759a3 = C2045m0.m8759a(0L);
        this.f103186p = interfaceC2058wM8759a3;
        this.f103187q = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Long> interfaceC2058wM8759a4 = C2045m0.m8759a(0L);
        this.f103188r = interfaceC2058wM8759a4;
        this.f103189s = C2030f.m8696b(interfaceC2058wM8759a4);
        m99295U();
    }

    /* JADX INFO: renamed from: a */
    public static AudioManager m99250a(C21305n c21305n) {
        Object systemService = c21305n.f103171a.getSystemService(AudioConfig.DIR_AUDIO);
        systemService.getClass();
        return (AudioManager) systemService;
    }

    /* JADX INFO: renamed from: b */
    public static void m99251b(C21305n c21305n, int i10) {
        if (i10 == -3) {
            C15836a.f84054a.m80962q(c21305n.f103172b).mo80953a("音频焦点临时丢失（可降低音量）", new Object[0]);
            InterfaceC20477q0 interfaceC20477q0 = c21305n.f103174d;
            if (interfaceC20477q0 != null) {
                interfaceC20477q0.mo85672f(0.3f);
                return;
            }
            return;
        }
        if (i10 == -2) {
            C15836a.f84054a.m80962q(c21305n.f103172b).mo80953a("音频焦点临时丢失，暂停播放", new Object[0]);
            c21305n.m99286L();
            return;
        }
        if (i10 == -1) {
            C15836a.f84054a.m80962q(c21305n.f103172b).mo80959n("音频焦点永久丢失，暂停播放", new Object[0]);
            c21305n.m99286L();
        } else {
            if (i10 != 1) {
                return;
            }
            C15836a.f84054a.m80962q(c21305n.f103172b).mo80953a("重新获得音频焦点", new Object[0]);
            InterfaceC20477q0 interfaceC20477q1 = c21305n.f103174d;
            if (interfaceC20477q1 != null) {
                interfaceC20477q1.mo85672f(1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C18510e m99252c(C21305n c21305n) {
        return C18510e.f94227t.m89828a(c21305n.f103171a);
    }

    /* JADX INFO: renamed from: A */
    public final void m99275A(EnumC18512g enumC18512g) {
        try {
            int i10 = c.f103196a[enumC18512g.ordinal()];
            if (i10 == 1 || i10 == 2) {
                C15836a.f84054a.m80962q(this.f103172b).mo80953a("✅ 强制音频路由到蓝牙设备", new Object[0]);
                C18510e.m89790L(m99279E(), null, 1, null);
                m99279E().m89808H(false);
                m99296V(enumC18512g);
                return;
            }
            if (i10 == 3) {
                C15836a.f84054a.m80962q(this.f103172b).mo80953a("✅ 强制音频路由到有线耳机", new Object[0]);
                C18510e.m89790L(m99279E(), null, 1, null);
                m99279E().m89808H(false);
                m99296V(enumC18512g);
                return;
            }
            if (i10 == 4) {
                C15836a.f84054a.m80962q(this.f103172b).mo80953a("✅ 强制音频路由到扬声器", new Object[0]);
                C18510e.m89790L(m99279E(), null, 1, null);
                m99279E().m89808H(true);
                m99296V(enumC18512g);
                return;
            }
            if (i10 != 5) {
                throw new C20230l();
            }
            C15836a.f84054a.m80962q(this.f103172b).mo80953a("✅ 强制音频路由到听筒", new Object[0]);
            C18510e.m89789J(m99279E(), null, 1, null);
            m99279E().m89808H(false);
            m99296V(enumC18512g);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f103172b).mo80955c(e10, "应用音频路由失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m99276B() {
        m99294T();
        m99297d();
        this.f103180j = null;
        this.f103181k = null;
    }

    /* JADX INFO: renamed from: C */
    public final void m99277C() {
        if (this.f103174d == null) {
            C17550b c17550bM85634a = new C17550b.e().m85635b(2).m85636c(1).m85634a();
            c17550bM85634a.getClass();
            InterfaceC20477q0 interfaceC20477q0M96560j = new InterfaceC20477q0.b(this.f103171a).m96560j();
            interfaceC20477q0M96560j.mo85667D(c17550bM85634a, true);
            interfaceC20477q0M96560j.mo85666C(new d());
            this.f103174d = interfaceC20477q0M96560j;
            C15836a.f84054a.m80962q(this.f103172b).mo80953a("✅ ExoPlayer 创建成功（已设置音频属性）", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: D */
    public final AudioManager m99278D() {
        return (AudioManager) this.f103177g.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final C18510e m99279E() {
        return (C18510e) this.f103176f.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Long> m99280F() {
        return this.f103187q;
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceC2041k0<Integer> m99281G() {
        return this.f103185o;
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<b> m99282H() {
        return this.f103183m;
    }

    /* JADX INFO: renamed from: I */
    public final InterfaceC2041k0<Long> m99283I() {
        return this.f103189s;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m99284J(String str) {
        InterfaceC20477q0 interfaceC20477q0;
        str.getClass();
        return C15526s.m79938b(this.f103180j, str) && (interfaceC20477q0 = this.f103174d) != null && interfaceC20477q0.isPlaying();
    }

    /* JADX INFO: renamed from: K */
    public final void m99285K() {
        C20852i.m97865d(this.f103173c, null, null, new e(null), 3, null);
    }

    /* JADX INFO: renamed from: L */
    public final void m99286L() {
        C20852i.m97865d(this.f103173c, null, null, new f(null), 3, null);
    }

    /* JADX INFO: renamed from: M */
    public final void m99287M(String str, String str2) {
        str.getClass();
        str2.getClass();
        C20852i.m97865d(this.f103173c, null, null, new g(str, str2, null), 3, null);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m99288N(String str) {
        str.getClass();
        try {
            if (!new File(str).exists()) {
                C15836a.f84054a.m80962q(this.f103172b).mo80954b("预加载失败：音频文件不存在: " + str, new Object[0]);
                return false;
            }
            if (C15526s.m79938b(this.f103180j, str) && this.f103188r.getValue().longValue() > 0) {
                C15836a.f84054a.m80962q(this.f103172b).mo80953a("音频文件已加载，跳过预加载: " + str, new Object[0]);
                return true;
            }
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(this.f103172b).mo80953a("🔄 预加载音频文件: " + str, new Object[0]);
            m99277C();
            InterfaceC20477q0 interfaceC20477q0 = this.f103174d;
            if (interfaceC20477q0 != null) {
                interfaceC20477q0.mo85673h(false);
            }
            C17590w c17590wM85841b = C17590w.m85841b("file://" + str);
            c17590wM85841b.getClass();
            InterfaceC20477q0 interfaceC20477q1 = this.f103174d;
            if (interfaceC20477q1 != null) {
                interfaceC20477q1.mo85663z(c17590wM85841b);
                interfaceC20477q1.mo85668a();
            }
            this.f103180j = str;
            aVar.m80962q(this.f103172b).mo80953a("✅ 音频文件预加载完成（未播放），等待获取时长", new Object[0]);
            return true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f103172b).mo80955c(e10, "预加载音频文件失败", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m99289O() {
        C20852i.m97865d(this.f103173c, null, null, new h(null), 3, null);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m99290P() {
        if (this.f103179i) {
            return true;
        }
        boolean z10 = m99278D().requestAudioFocus(this.f103178h, 3, 1) == 1;
        this.f103179i = z10;
        if (z10) {
            C15836a.f84054a.m80962q(this.f103172b).mo80953a("✅ 成功获得音频焦点", new Object[0]);
        } else {
            C15836a.f84054a.m80962q(this.f103172b).mo80959n("⚠️ 获取音频焦点失败", new Object[0]);
        }
        return this.f103179i;
    }

    /* JADX INFO: renamed from: Q */
    public final void m99291Q() {
        C20852i.m97865d(this.f103173c, null, null, new i(null), 3, null);
    }

    /* JADX INFO: renamed from: R */
    public final void m99292R() {
        m99294T();
        this.f103175e = C20852i.m97865d(this.f103173c, null, null, new j(null), 3, null);
    }

    /* JADX INFO: renamed from: S */
    public final void m99293S() {
        C20852i.m97865d(this.f103173c, null, null, new k(null), 3, null);
    }

    /* JADX INFO: renamed from: T */
    public final void m99294T() {
        InterfaceC20820b2 interfaceC20820b2 = this.f103175e;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f103175e = null;
    }

    /* JADX INFO: renamed from: U */
    public final void m99295U() {
        C20852i.m97865d(this.f103173c, null, null, new l(null), 3, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m99296V(EnumC18512g enumC18512g) {
        try {
            boolean zIsBluetoothA2dpOn = m99278D().isBluetoothA2dpOn();
            boolean zIsBluetoothScoOn = m99278D().isBluetoothScoOn();
            boolean zIsSpeakerphoneOn = m99278D().isSpeakerphoneOn();
            int i10 = c.f103196a[enumC18512g.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (zIsBluetoothA2dpOn || zIsBluetoothScoOn) {
                    C15836a.f84054a.m80962q(this.f103172b).mo80956h("✅ 验证通过：音频正在通过蓝牙输出", new Object[0]);
                } else {
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(this.f103172b).mo80959n("⚠️ 警告：期望蓝牙输出，但系统可能未路由到蓝牙", new Object[0]);
                    aVar.m80962q(this.f103172b).mo80959n("   蓝牙 A2DP: " + zIsBluetoothA2dpOn + ", 蓝牙 SCO: " + zIsBluetoothScoOn, new Object[0]);
                    if (!zIsBluetoothScoOn && m99279E().m89826z()) {
                        aVar.m80962q(this.f103172b).mo80956h("尝试强制启用蓝牙 SCO...", new Object[0]);
                        m99279E().m89816p();
                    }
                }
            } else if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        throw new C20230l();
                    }
                    if (!zIsSpeakerphoneOn && !zIsBluetoothA2dpOn) {
                        C15836a.f84054a.m80962q(this.f103172b).mo80956h("✅ 验证通过：音频应该通过听筒输出", new Object[0]);
                    }
                } else if (zIsSpeakerphoneOn) {
                    C15836a.f84054a.m80962q(this.f103172b).mo80956h("✅ 验证通过：音频正在通过扬声器输出", new Object[0]);
                } else {
                    C15836a.f84054a.m80962q(this.f103172b).mo80959n("⚠️ 警告：期望扬声器输出，但扬声器未开启", new Object[0]);
                }
            } else if (zIsSpeakerphoneOn || zIsBluetoothA2dpOn) {
                C15836a.f84054a.m80962q(this.f103172b).mo80959n("⚠️ 警告：期望有线耳机输出，但系统状态异常", new Object[0]);
            } else {
                C15836a.f84054a.m80962q(this.f103172b).mo80956h("✅ 验证通过：音频应该通过有线耳机输出", new Object[0]);
            }
            C15836a.f84054a.m80962q(this.f103172b).mo80958m(C19633v.m94005n("\n                音频路由状态:\n                - 期望输出: " + enumC18512g + "\n                - 蓝牙 A2DP: " + zIsBluetoothA2dpOn + "\n                - 蓝牙 SCO: " + zIsBluetoothScoOn + "\n                - 扬声器: " + zIsSpeakerphoneOn + "\n                - 音频模式: " + m99278D().getMode() + "\n            "), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(this.f103172b).mo80955c(e10, "验证音频路由失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m99297d() {
        if (this.f103179i) {
            m99278D().abandonAudioFocus(this.f103178h);
            this.f103179i = false;
            C15836a.f84054a.m80962q(this.f103172b).mo80953a("已放弃音频焦点", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: zl.n$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C21305n m99298a(Context context) {
            C21305n c21305n;
            context.getClass();
            C21305n c21305n2 = C21305n.f103170u;
            if (c21305n2 != null) {
                return c21305n2;
            }
            synchronized (this) {
                c21305n = C21305n.f103170u;
                if (c21305n == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    c21305n = new C21305n(applicationContext, null);
                    C21305n.f103170u = c21305n;
                }
            }
            return c21305n;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: zl.n$b */
    public static abstract class b {

        /* JADX INFO: renamed from: zl.n$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final String f103190a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(null);
                str.getClass();
                this.f103190a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m99299a() {
                return this.f103190a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && C15526s.m79938b(this.f103190a, ((a) obj).f103190a);
            }

            public int hashCode() {
                return this.f103190a.hashCode();
            }

            public String toString() {
                return "Completed(filePath=" + this.f103190a + ")";
            }
        }

        /* JADX INFO: renamed from: zl.n$b$b, reason: collision with other inner class name */
        public static final class C21799b extends b {

            /* JADX INFO: renamed from: a */
            public final String f103191a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21799b(String str) {
                super(null);
                str.getClass();
                this.f103191a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m99300a() {
                return this.f103191a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21799b) && C15526s.m79938b(this.f103191a, ((C21799b) obj).f103191a);
            }

            public int hashCode() {
                return this.f103191a.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.f103191a + ")";
            }
        }

        /* JADX INFO: renamed from: zl.n$b$c */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f103192a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: zl.n$b$d */
        public static final class d extends b {

            /* JADX INFO: renamed from: a */
            public final String f103193a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str) {
                super(null);
                str.getClass();
                this.f103193a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m99301a() {
                return this.f103193a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && C15526s.m79938b(this.f103193a, ((d) obj).f103193a);
            }

            public int hashCode() {
                return this.f103193a.hashCode();
            }

            public String toString() {
                return "Paused(filePath=" + this.f103193a + ")";
            }
        }

        /* JADX INFO: renamed from: zl.n$b$e */
        public static final class e extends b {

            /* JADX INFO: renamed from: a */
            public final String f103194a;

            /* JADX INFO: renamed from: b */
            public final String f103195b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(String str, String str2) {
                super(null);
                str.getClass();
                str2.getClass();
                this.f103194a = str;
                this.f103195b = str2;
            }

            /* JADX INFO: renamed from: a */
            public final String m99302a() {
                return this.f103195b;
            }

            /* JADX INFO: renamed from: b */
            public final String m99303b() {
                return this.f103194a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return C15526s.m79938b(this.f103194a, eVar.f103194a) && C15526s.m79938b(this.f103195b, eVar.f103195b);
            }

            public int hashCode() {
                return (this.f103194a.hashCode() * 31) + this.f103195b.hashCode();
            }

            public String toString() {
                return "Playing(recordId=" + this.f103194a + ", filePath=" + this.f103195b + ")";
            }
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    public /* synthetic */ C21305n(Context context, C15509j c15509j) {
        this(context);
    }
}
