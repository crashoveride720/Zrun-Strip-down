package com.zijun.zrun.p266ui.main.audio;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1675c8;
import bm.AbstractC1788k9;
import bm.AbstractC1909u;
import bn.C2009w;
import bo.InterfaceC2014e;
import cm.C2243b0;
import cm.C2293t;
import cm.C2295u;
import cm.C2299w;
import cm.C2303y;
import cm.EnumC2246c0;
import cm.EnumC2305z;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.qix.library.bean.Theme;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.ThemeConfig;
import com.zijun.zrun.p266ui.main.audio.AudioActivity;
import com.zijun.zrun.p266ui.view.DialShapeImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p016an.AbstractC0359d;
import p016an.C0423t;
import p029b7.C1525f;
import p029b7.C1530k;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p269d.AbstractC12931v;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import pk.EnumC17471d;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioActivity extends AbstractActivityC12349a<AbstractC1909u> {

    /* JADX INFO: renamed from: h */
    public long f71950h;

    /* JADX INFO: renamed from: i */
    public final long f71951i = 2000;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20227i f71952j = new C1066y0(C15512k0.m79893b(C2009w.class), new C12751l(this), new C12750k(this), new C12752m(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$a */
    public static final /* synthetic */ class C12740a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f71953a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f71954b;

        static {
            int[] iArr = new int[EnumC2305z.values().length];
            try {
                iArr[EnumC2305z.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2305z.MASSIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2305z.MASSIVE_INSTANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2305z.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2305z.AI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2305z.VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f71953a = iArr;
            int[] iArr2 = new int[EnumC2246c0.values().length];
            try {
                iArr2[EnumC2246c0.ALARM_CLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC2246c0.SMART_TAKE_PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC2246c0.NOTIFICATION_PUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC2246c0.FIND_DEVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC2246c0.SYC_CONTACT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC2246c0.HEALTH_MONITORING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC2246c0.SMART_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC2246c0.MORE_SETTING.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[EnumC2246c0.ELECTRONIC_CARD.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[EnumC2246c0.MUSIC.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[EnumC2246c0.FEEDBACK.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[EnumC2246c0.ABOUT.ordinal()] = 12;
            } catch (NoSuchFieldError unused18) {
            }
            f71954b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$2", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12741b extends AbstractC13442m implements InterfaceC16571p<AbstractC0359d, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71955h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71956i;

        public C12741b(InterfaceC2014e<? super C12741b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12741b c12741b = AudioActivity.this.new C12741b(interfaceC2014e);
            c12741b.f71956i = obj;
            return c12741b;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AbstractC0359d abstractC0359d = (AbstractC0359d) this.f71956i;
            C2524c.m10689f();
            if (this.f71955h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (abstractC0359d instanceof AbstractC0359d.a) {
                AbstractC0359d.a aVar = (AbstractC0359d.a) abstractC0359d;
                AudioActivity.this.m68941h0(aVar);
                boolean zM1288d = aVar.m1288d();
                AudioActivity audioActivity = AudioActivity.this;
                if (zM1288d) {
                    audioActivity.getMBind().f8820J.setImageResource(R.mipmap.device_connect_icon);
                    AudioActivity.this.getMBind().f8811A.setText(AudioActivity.this.getString(R.string.common_connected));
                } else {
                    audioActivity.getMBind().f8820J.setImageResource(R.mipmap.device_disconnect_icon);
                    AudioActivity.this.getMBind().f8811A.setText(AudioActivity.this.getString(R.string.common_disconnected));
                }
            } else if (abstractC0359d instanceof AbstractC0359d.b) {
                AudioActivity.this.m68942i0();
                AudioActivity.this.getMBind().f8820J.setImageResource(R.mipmap.device_disconnect_icon);
                AudioActivity.this.getMBind().f8811A.setText(AudioActivity.this.getString(R.string.common_disconnected));
            } else if (!(abstractC0359d instanceof AbstractC0359d.c)) {
                C16666h.m83504a();
                return null;
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12741b) create(abstractC0359d, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$3", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12742c extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71958h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ int f71959i;

        public C12742c(InterfaceC2014e<? super C12742c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12742c c12742c = AudioActivity.this.new C12742c(interfaceC2014e);
            c12742c.f71959i = ((Number) obj).intValue();
            return c12742c;
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return m68947j(num.intValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f71959i;
            C2524c.m10689f();
            if (this.f71958h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AudioActivity.this.getMBind().f8814D.setText(i10 + "%");
            AudioActivity.this.m68938d0().m8584M0(i10);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: j */
        public final Object m68947j(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12742c) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$4", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12743d extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71961h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ int f71962i;

        public C12743d(InterfaceC2014e<? super C12743d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12743d c12743d = AudioActivity.this.new C12743d(interfaceC2014e);
            c12743d.f71962i = ((Number) obj).intValue();
            return c12743d;
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return m68948j(num.intValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f71962i;
            C2524c.m10689f();
            if (this.f71961h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AudioActivity.this.getMBind().f8813C.setImageResource(i10);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: j */
        public final Object m68948j(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12743d) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$5", m71961f = "AudioActivity.kt", m71962l = {118}, m71963m = "invokeSuspend")
    public static final class C12744e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71964h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$5$1", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<List<? extends C2293t>, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71966h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f71967i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AudioActivity f71968j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AudioActivity audioActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71968j = audioActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f71968j, interfaceC2014e);
                aVar.f71967i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                List list = (List) this.f71967i;
                C2524c.m10689f();
                if (this.f71966h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                RecyclerView recyclerView = this.f71968j.getMBind().f8822L;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, list);
                this.f71968j.getMBind().f8828R.setVisibility(!list.isEmpty() ? 0 : 8);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(List<C2293t> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(list, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public C12744e(InterfaceC2014e<? super C12744e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AudioActivity.this.new C12744e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12744e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71964h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C2293t>> interfaceC2041k0M8594x0 = AudioActivity.this.m68938d0().m8594x0();
                a aVar = new a(AudioActivity.this, null);
                this.f71964h = 1;
                if (C2030f.m8702h(interfaceC2041k0M8594x0, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$6", m71961f = "AudioActivity.kt", m71962l = {WebSocketProtocol.PAYLOAD_SHORT}, m71963m = "invokeSuspend")
    public static final class C12745f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71969h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$6$1", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<C2299w, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71971h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f71972i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AudioActivity f71973j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AudioActivity audioActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71973j = audioActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f71973j, interfaceC2014e);
                aVar.f71972i = obj;
                return aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2299w c2299w = (C2299w) this.f71972i;
                C2524c.m10689f();
                if (this.f71971h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                RecyclerView recyclerView = this.f71973j.getMBind().f8822L;
                recyclerView.getClass();
                List<Object> listM8222g = C1571b.m8222g(recyclerView);
                if (!(listM8222g instanceof List)) {
                    listM8222g = null;
                }
                this.f71973j.m68938d0().m8585N0(c2299w, listM8222g);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C2299w c2299w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(c2299w, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public C12745f(InterfaceC2014e<? super C12745f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AudioActivity.this.new C12745f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12745f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71969h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2299w> interfaceC2021a0M8574A0 = AudioActivity.this.m68938d0().m8574A0();
                a aVar = new a(AudioActivity.this, null);
                this.f71969h = 1;
                if (C2030f.m8702h(interfaceC2021a0M8574A0, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$7", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12746g extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71974h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ int f71975i;

        public C12746g(InterfaceC2014e<? super C12746g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12746g c12746g = AudioActivity.this.new C12746g(interfaceC2014e);
            c12746g.f71975i = ((Number) obj).intValue();
            return c12746g;
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return m68951j(num.intValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10 = this.f71975i;
            C2524c.m10689f();
            if (this.f71974h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AudioActivity.this.m68938d0().m8576D0(i10);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: j */
        public final Object m68951j(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12746g) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$8", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12747h extends AbstractC13442m implements InterfaceC16571p<Theme, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71977h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71978i;

        public C12747h(InterfaceC2014e<? super C12747h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12747h c12747h = AudioActivity.this.new C12747h(interfaceC2014e);
            c12747h.f71978i = obj;
            return c12747h;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Theme theme = (Theme) this.f71978i;
            C2524c.m10689f();
            if (this.f71977h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            AudioActivity.this.m68938d0().m8577E0(theme);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Theme theme, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12747h) create(theme, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$9", m71961f = "AudioActivity.kt", m71962l = {144}, m71963m = "invokeSuspend")
    public static final class C12748i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71980h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$i$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.audio.AudioActivity$init$9$1", m71961f = "AudioActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<List<? extends Object>, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71982h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f71983i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AudioActivity f71984j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AudioActivity audioActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71984j = audioActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f71984j, interfaceC2014e);
                aVar.f71983i = obj;
                return aVar;
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                List list = (List) this.f71983i;
                C2524c.m10689f();
                if (this.f71982h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                RecyclerView recyclerView = this.f71984j.getMBind().f8827Q;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, list);
                return C20221e0.f100007a;
            }

            @Override // no.InterfaceC16571p
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(List<? extends Object> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(list, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public C12748i(InterfaceC2014e<? super C12748i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AudioActivity.this.new C12748i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12748i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71980h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<Object>> interfaceC2041k0M8591t0 = AudioActivity.this.m68938d0().m8591t0();
                a aVar = new a(AudioActivity.this, null);
                this.f71980h = 1;
                if (C2030f.m8702h(interfaceC2041k0M8591t0, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$j */
    public static final class C12749j extends AbstractC12931v {
        public C12749j() {
            super(true);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            AudioActivity.this.m68935e0();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$k */
    public static final class C12750k extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71986f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12750k(ActivityC12919j activityC12919j) {
            super(0);
            this.f71986f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71986f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$l */
    public static final class C12751l extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71987f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12751l(ActivityC12919j activityC12919j) {
            super(0);
            this.f71987f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71987f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.audio.AudioActivity$m */
    public static final class C12752m extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71988f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71989g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12752m(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71988f = interfaceC16556a;
            this.f71989g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71988f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71989g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68917K(AudioActivity audioActivity, C19275e c19275e, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2293t c2293t = (C2293t) aVar.m93082k();
        switch (C12740a.f71953a[c2293t.m9588o().ordinal()]) {
            case 1:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("固定表盘", new Object[0]);
                break;
            case 2:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("海量表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/MassiveDialActivity"), null, null, 3, null);
                break;
            case 3:
                if (c2293t.m9583j()) {
                    C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("海量表盘实例(自定义背景):跳编辑页 slot=" + c2293t.m9580g(), new Object[0]);
                    C19531e.m93722s(C17709h.m86336c("/app/CustomDialActivity").m93735w("index", c2293t.m9580g()).m93733u("fromMassive", true), null, null, 3, null);
                } else if (!C17762r.f90892k1.m86958a().m86800K2()) {
                    C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("设备不支持多海量表盘(Bit75=0),仅切换当前表盘", new Object[0]);
                    audioActivity.m68938d0().m8580H0(aVar.m93083l());
                } else {
                    C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("设备端海量表盘实例", new Object[0]);
                    audioActivity.m68940g0(c2293t);
                }
                break;
            case 4:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("自定义表盘", new Object[0]);
                List<Object> listM93043E = c19275e.m93043E();
                listM93043E.getClass();
                C19531e.m93722s(C17709h.m86336c("/app/CustomDialActivity").m93735w("index", C2295u.m9593b(listM93043E, aVar.m93083l())), null, null, 3, null);
                break;
            case 5:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("AI表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/AiDialActivity"), null, null, 3, null);
                break;
            case 6:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("视频表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/VideoDialActivity"), null, null, 3, null);
                break;
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: M */
    public static C20221e0 m68918M(AudioActivity audioActivity, C15506h0 c15506h0, C19275e c19275e, C19275e.a aVar) throws IllegalAccessException {
        AbstractC1788k9 abstractC1788k9;
        aVar.getClass();
        C2293t c2293t = (C2293t) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1788k9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1788k9)) {
                    objInvoke = null;
                }
                abstractC1788k9 = (AbstractC1788k9) objInvoke;
                aVar.m93086o(abstractC1788k9);
            } catch (InvocationTargetException unused) {
                abstractC1788k9 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1788k9)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1788k9 = (AbstractC1788k9) interfaceC18964aM93084m;
        }
        if (abstractC1788k9 != null) {
            DialShapeImageView.EnumC12871b enumC12871bM9632a = C2303y.m9632a(c2293t.m9582i());
            abstractC1788k9.f8290C.setShape(enumC12871bM9632a);
            ThemeConfig themeConfigM8575C0 = audioActivity.m68938d0().m8575C0();
            if (themeConfigM8575C0 == null) {
                DialShapeImageView.EnumC12871b enumC12871b = DialShapeImageView.EnumC12871b.RECTANGLE;
                DialShapeImageView dialShapeImageView = abstractC1788k9.f8290C;
                if (enumC12871bM9632a == enumC12871b) {
                    dialShapeImageView.setDialWidthDp(80);
                    abstractC1788k9.f8290C.setDialHeightDp(100);
                } else {
                    dialShapeImageView.setDialWidthDp(80);
                    abstractC1788k9.f8290C.setDialHeightDp(80);
                }
            } else if (enumC12871bM9632a == DialShapeImageView.EnumC12871b.CIRCLE) {
                Math.max(themeConfigM8575C0.getWidth(), themeConfigM8575C0.getHeight());
                abstractC1788k9.f8290C.setDialWidthDp(90);
                abstractC1788k9.f8290C.setDialHeightDp(90);
            } else {
                abstractC1788k9.f8290C.setDialWidthPx((int) (((double) themeConfigM8575C0.getWidth()) * 1.2d));
                abstractC1788k9.f8290C.setDialHeightPx((int) (((double) themeConfigM8575C0.getHeight()) * 1.2d));
            }
            abstractC1788k9.f8290C.setDialSelected(c2293t.m9587n());
            if (c2293t.m9587n()) {
                c15506h0.f83332a = aVar.m93083l();
            }
            String strM9589p = c2293t.m9589p();
            int length = strM9589p.length();
            Object objValueOf = strM9589p;
            if (length == 0) {
                objValueOf = Integer.valueOf(c2293t.m9585l());
            }
            abstractC1788k9.f8290C.m69611a(objValueOf);
            switch (C12740a.f71953a[c2293t.m9588o().ordinal()]) {
                case 1:
                    List<Object> listM93043E = c19275e.m93043E();
                    listM93043E.getClass();
                    int iM9593b = C2295u.m9593b(listM93043E, aVar.m93083l()) + 1;
                    abstractC1788k9.f8289B.setText(audioActivity.getString(R.string.device_dial) + iM9593b);
                    abstractC1788k9.f8289B.setBackground(null);
                    abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_2));
                    if (!C17762r.f90892k1.m86958a().m86800K2()) {
                        int iM93083l = aVar.m93083l();
                        List<Object> listM93043E2 = c19275e.m93043E();
                        if (iM93083l == (listM93043E2 != null ? listM93043E2.size() - 1 : 0)) {
                            C21275b0 c21275b0 = C21275b0.f103086a;
                            String strM99174n = c21275b0.m99174n("massive_dial_image_path", "");
                            boolean zM99167a = c21275b0.m99167a("has_massive_dial_type", true);
                            if (strM99174n != null && strM99174n.length() != 0 && zM99167a) {
                                abstractC1788k9.f8290C.m69611a(strM99174n);
                            }
                        }
                    }
                    break;
                case 2:
                    abstractC1788k9.f8289B.setText(audioActivity.getString(R.string.device_dial_gallery));
                    abstractC1788k9.f8289B.setBackground(audioActivity.getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_1));
                    break;
                case 3:
                    boolean zM9583j = c2293t.m9583j();
                    TextView textView = abstractC1788k9.f8289B;
                    if (zM9583j) {
                        textView.setText(audioActivity.getString(R.string.device_dial_edit));
                        abstractC1788k9.f8289B.setBackground(audioActivity.getDrawable(R.drawable.button_gradient_bg));
                        abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_1));
                    } else {
                        textView.setText(audioActivity.getString(R.string.device_dial) + (c2293t.m9580g() + 1));
                        abstractC1788k9.f8289B.setBackground(null);
                        abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_2));
                    }
                    if (c2293t.m9579f().length() > 0) {
                        abstractC1788k9.f8290C.m69611a(c2293t.m9579f());
                    }
                    break;
                case 4:
                    abstractC1788k9.f8289B.setText(audioActivity.getString(R.string.device_dial_edit));
                    abstractC1788k9.f8289B.setBackground(audioActivity.getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_1));
                    if (!c2293t.m9583j()) {
                        if (!C17762r.f90892k1.m86958a().m86800K2()) {
                            int iM93083l2 = aVar.m93083l();
                            List<Object> listM93043E3 = c19275e.m93043E();
                            if (iM93083l2 == (listM93043E3 != null ? listM93043E3.size() - 1 : 0)) {
                                C21275b0 c21275b1 = C21275b0.f103086a;
                                String strM99174n2 = c21275b1.m99174n("massive_dial_image_path", "");
                                if (c21275b1.m99167a("has_massive_dial_type", false) && strM99174n2 != null && strM99174n2.length() != 0) {
                                    abstractC1788k9.f8290C.m69611a(strM99174n2);
                                }
                            }
                        }
                    } else if (c2293t.m9579f().length() > 0) {
                        abstractC1788k9.f8290C.m69611a(c2293t.m9579f());
                    }
                    break;
                case 5:
                    abstractC1788k9.f8289B.setText("AI表盘");
                    abstractC1788k9.f8289B.setBackground(audioActivity.getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_1));
                    break;
                case 6:
                    abstractC1788k9.f8289B.setText("视频表盘");
                    abstractC1788k9.f8289B.setBackground(audioActivity.getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(audioActivity.getColor(R.color.font_color_1));
                    break;
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68919N(C15506h0 c15506h0, AudioActivity audioActivity, C19275e c19275e, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2293t c2293t = (C2293t) aVar.m93082k();
        switch (C12740a.f71953a[c2293t.m9588o().ordinal()]) {
            case 1:
                if (c15506h0.f83332a != aVar.m93083l()) {
                    C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("设置当前表盘", new Object[0]);
                    audioActivity.m68938d0().m8580H0(aVar.m93083l());
                    c2293t.m9590q(true);
                    ((C2293t) c19275e.m93040B(c15506h0.f83332a)).m9590q(false);
                    RecyclerView recyclerView = audioActivity.getMBind().f8822L;
                    recyclerView.getClass();
                    C1571b.m8221f(recyclerView).notifyItemChanged(c15506h0.f83332a);
                    RecyclerView recyclerView2 = audioActivity.getMBind().f8822L;
                    recyclerView2.getClass();
                    C1571b.m8221f(recyclerView2).notifyItemChanged(aVar.m93083l());
                    c15506h0.f83332a = aVar.m93083l();
                }
                if (C17762r.f90892k1.m86958a().m86800K2()) {
                    List<Object> listM93043E = c19275e.m93043E();
                    listM93043E.getClass();
                    int iM9593b = C2295u.m9593b(listM93043E, aVar.m93083l());
                    C19531e.m93722s(C17709h.m86336c("/app/DialDetailActivity").m93738z("img", c2293t.m9589p()).m93738z("categoryName", audioActivity.getString(R.string.device_dial) + (iM9593b + 1)).m93733u("installed", true).m93733u("fromFixed", true).m93735w("slotIndex", iM9593b).m93733u("customBgApplied", c2293t.m9583j()), null, null, 3, null);
                }
                break;
            case 2:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("海量表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/MassiveDialActivity"), null, null, 3, null);
                break;
            case 3:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("设置当前表盘(海量表盘实例)", new Object[0]);
                if (c15506h0.f83332a != aVar.m93083l()) {
                    audioActivity.m68938d0().m8580H0(aVar.m93083l());
                    c2293t.m9590q(true);
                    ((C2293t) c19275e.m93040B(c15506h0.f83332a)).m9590q(false);
                    RecyclerView recyclerView3 = audioActivity.getMBind().f8822L;
                    recyclerView3.getClass();
                    C1571b.m8221f(recyclerView3).notifyItemChanged(c15506h0.f83332a);
                    RecyclerView recyclerView4 = audioActivity.getMBind().f8822L;
                    recyclerView4.getClass();
                    C1571b.m8221f(recyclerView4).notifyItemChanged(aVar.m93083l());
                    c15506h0.f83332a = aVar.m93083l();
                }
                if (C17762r.f90892k1.m86958a().m86800K2()) {
                    audioActivity.m68940g0(c2293t);
                }
                break;
            case 4:
                if (c15506h0.f83332a != aVar.m93083l()) {
                    C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("设置当前表盘", new Object[0]);
                    audioActivity.m68938d0().m8580H0(aVar.m93083l());
                    c2293t.m9590q(true);
                    ((C2293t) c19275e.m93040B(c15506h0.f83332a)).m9590q(false);
                    RecyclerView recyclerView5 = audioActivity.getMBind().f8822L;
                    recyclerView5.getClass();
                    C1571b.m8221f(recyclerView5).notifyItemChanged(c15506h0.f83332a);
                    RecyclerView recyclerView6 = audioActivity.getMBind().f8822L;
                    recyclerView6.getClass();
                    C1571b.m8221f(recyclerView6).notifyItemChanged(aVar.m93083l());
                    c15506h0.f83332a = aVar.m93083l();
                }
                break;
            case 5:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("AI表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/AiDialActivity"), null, null, 3, null);
                break;
            case 6:
                C15836a.f84054a.m80962q(audioActivity.getTAG()).mo80953a("视频表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/VideoDialActivity"), null, null, 3, null);
                break;
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m68920O(C2243b0 c2243b0, int i10) {
        c2243b0.getClass();
        return R.layout.item_audio_function;
    }

    /* JADX INFO: renamed from: P */
    public static void m68921P(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.ALARM_CLOCK.m85422c()), null, null, 3, null);
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m68922Q(final AudioActivity audioActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: bn.k
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AudioActivity.m68920O((C2243b0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2243b0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2243b0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2243b0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: bn.l
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AudioActivity.m68930Y((C0423t.a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C0423t.a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C0423t.a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C0423t.a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: bn.m
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AudioActivity.m68924S(this.f9190a, (C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item}, new InterfaceC16571p() { // from class: bn.n
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AudioActivity.m68923R(this.f9191a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m68923R(AudioActivity audioActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        if (!C17762r.f90892k1.m86958a().m86784F2() && aVar.getItemViewType() != R.layout.item_unbind_device) {
            PopTip.show(audioActivity.getString(R.string.device_not_connected)).iconError();
            return C20221e0.f100007a;
        }
        int itemViewType = aVar.getItemViewType();
        if (itemViewType == R.layout.item_audio_function) {
            audioActivity.m68939f0((C2243b0) aVar.m93082k());
        } else if (itemViewType == R.layout.item_unbind_device) {
            m68937n0(audioActivity, false, 1, null);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m68924S(AudioActivity audioActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        if (aVar.getItemViewType() == R.layout.item_audio_function) {
            C2243b0 c2243b0 = (C2243b0) aVar.m93082k();
            AbstractC1675c8 abstractC1675c8 = null;
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1675c8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1675c8)) {
                        objInvoke = null;
                    }
                    AbstractC1675c8 abstractC1675c9 = (AbstractC1675c8) objInvoke;
                    aVar.m93086o(abstractC1675c9);
                    abstractC1675c8 = abstractC1675c9;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1675c8 = (AbstractC1675c8) (interfaceC18964aM93084m instanceof AbstractC1675c8 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1675c8 != null) {
                abstractC1675c8.f7626A.setImageResource(c2243b0.m9367b());
                abstractC1675c8.f7627B.setText(audioActivity.getString(c2243b0.m9368c()));
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static void m68925T(AudioActivity audioActivity, View view) {
        AbstractC0359d value = audioActivity.m68938d0().m8593w0().getValue();
        if ((value instanceof AbstractC0359d.c) || (value instanceof AbstractC0359d.b)) {
            C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity").m93734v(268435456), null, null, 3, null);
        } else {
            audioActivity.m68945m0(true);
        }
    }

    /* JADX INFO: renamed from: U */
    public static boolean m68926U(AudioActivity audioActivity, boolean z10, MessageDialog messageDialog, View view) {
        audioActivity.m68938d0().m8583L0();
        if (!z10) {
            return false;
        }
        C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity").m93734v(268435456), null, null, 3, null);
        audioActivity.finish();
        return false;
    }

    /* JADX INFO: renamed from: V */
    public static int m68927V(C2293t c2293t, int i10) {
        c2293t.getClass();
        return R.layout.item_dial;
    }

    /* JADX INFO: renamed from: W */
    public static C20221e0 m68928W(final AudioActivity audioActivity, final C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        final C15506h0 c15506h0 = new C15506h0();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: bn.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AudioActivity.m68927V((C2293t) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2293t.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2293t.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2293t.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: bn.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AudioActivity.m68918M(this.f9177a, c15506h0, c19275e, (C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.bt_rl}, new InterfaceC16571p() { // from class: bn.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AudioActivity.m68917K(this.f9180a, c19275e, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.dial_iv, new InterfaceC16571p() { // from class: bn.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AudioActivity.m68919N(c15506h0, audioActivity, c19275e, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m68929X(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public static int m68930Y(C0423t.a aVar, int i10) {
        aVar.getClass();
        return R.layout.item_unbind_device;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final void m68935e0() {
        if (System.currentTimeMillis() - this.f71950h < this.f71951i) {
            moveTaskToBack(true);
            return;
        }
        Toast toastMakeText = Toast.makeText(this, R.string.common_exit_app_hint, 0);
        this.f71950h = System.currentTimeMillis();
        toastMakeText.show();
    }

    /* JADX INFO: renamed from: j0 */
    private final void m68936j0() {
        getOnBackPressedDispatcher().m69801i(new C12749j());
    }

    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ void m68937n0(AudioActivity audioActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        audioActivity.m68945m0(z10);
    }

    /* JADX INFO: renamed from: d0 */
    public final C2009w m68938d0() {
        return (C2009w) this.f71952j.getValue();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68939f0(C2243b0 c2243b0) {
        switch (C12740a.f71954b[c2243b0.m9369d().ordinal()]) {
            case 1:
                C19531e.m93722s(C17709h.m86336c("/app/AlarmClockActivity"), null, null, 3, null);
                break;
            case 2:
                C19531e.m93722s(C17709h.m86336c(C17762r.f90892k1.m86958a().m86871e1()), null, null, 3, null);
                break;
            case 3:
                C19531e.m93722s(C17709h.m86336c("/app/NotificationActivity"), null, null, 3, null);
                break;
            case 4:
                m68938d0().m8588p0();
                Toast.makeText(this, getString(R.string.device_finding), 1).show();
                break;
            case 5:
                C19531e.m93722s(C17709h.m86336c("/app/ContactsActivity"), null, null, 3, null);
                break;
            case 6:
                C19531e.m93722s(C17709h.m86336c("/app/HealthMonitorActivity"), null, null, 3, null);
                break;
            case 7:
                C19531e.m93722s(C17709h.m86336c("/app/SmartRemindActivity"), null, null, 3, null);
                break;
            case 8:
                C19531e.m93722s(C17709h.m86336c("/app/MoreSettingActivity"), null, null, 3, null);
                break;
            case 9:
                C19531e.m93722s(C17709h.m86336c("/app/CardListActivity"), null, null, 3, null);
                break;
            case 10:
                C19531e.m93722s(C17709h.m86336c("/app/LocalMusicActivity"), null, null, 3, null);
                break;
            case 11:
                C19531e.m93722s(C17709h.m86336c("/app/FeedbackActivity"), null, null, 3, null);
                break;
            case 12:
                C19531e.m93722s(C17709h.m86336c("/app/AboutActivity"), null, null, 3, null);
                break;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68940g0(C2293t c2293t) {
        C19531e.m93722s(C17709h.m86336c("/app/DialDetailActivity").m93738z("img", c2293t.m9589p()).m93738z("bin", c2293t.m9577d()).m93735w("binSize", c2293t.m9576c()).m93738z("dialId", c2293t.m9581h()).m93735w("platform", c2293t.m9586m()).m93738z("categoryName", c2293t.m9578e()).m93733u("installed", true).m93733u("customBgApplied", c2293t.m9584k()), null, null, 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_audio;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m68941h0(AbstractC0359d.a aVar) {
        getMBind().f8816F.setVisibility(8);
        getMBind().f8815E.setVisibility(0);
        RecyclerView recyclerView = getMBind().f8827Q;
        recyclerView.getClass();
        if (C1571b.m8222g(recyclerView) != null) {
            m68938d0().m8586m0();
        }
        TextView textView = getMBind().f8821K;
        C15518n0 c15518n0 = C15518n0.f83341a;
        String string = getString(R.string.device_firmware_version);
        string.getClass();
        textView.setText(String.format(string, Arrays.copyOf(new Object[]{aVar.m1287c()}, 1)));
        getMBind().f8819I.setText(aVar.m1286b());
        TextView textView2 = getMBind().f8818H;
        String string2 = getString(R.string.device_mac_address);
        string2.getClass();
        textView2.setText(String.format(string2, Arrays.copyOf(new Object[]{aVar.m1285a()}, 1)));
        ImageView imageView = getMBind().f8817G;
        imageView.getClass();
        C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(Integer.valueOf(R.mipmap.device_alarm_clock_img)), imageView).m8039a());
    }

    /* JADX INFO: renamed from: i0 */
    public final void m68942i0() {
        getMBind().f8816F.setVisibility(0);
        getMBind().f8815E.setVisibility(8);
        RecyclerView recyclerView = getMBind().f8827Q;
        recyclerView.getClass();
        if (C1571b.m8222g(recyclerView) != null) {
            m68938d0().m8578F0();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        m68936j0();
        m68943k0();
        m68944l0();
        getMBind().f8812B.setOnClickListener(new View.OnClickListener() { // from class: bn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioActivity.m68921P(view);
            }
        });
        C2030f.m8720z(C2030f.m8690D(m68938d0().m8593w0(), new C12741b(null)), C1049q.m5330a(this));
        C2030f.m8720z(C2030f.m8690D(m68938d0().m8590s0(), new C12742c(null)), C1049q.m5330a(this));
        C2030f.m8720z(C2030f.m8690D(m68938d0().m8589q0(), new C12743d(null)), C1049q.m5330a(this));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12744e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12745f(null), 3, null);
        C2030f.m8720z(C2030f.m8690D(m68938d0().m8592v0(), new C12746g(null)), C1049q.m5330a(this));
        C2030f.m8720z(C2030f.m8690D(m68938d0().m8595y0(), new C12747h(null)), C1049q.m5330a(this));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12748i(null), 3, null);
        getMBind().f8824N.setOnClickListener(new View.OnClickListener() { // from class: bn.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AudioActivity.m68925T(this.f9185a, view);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final void m68943k0() {
        RecyclerView recyclerView = getMBind().f8822L;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: bn.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AudioActivity.m68928W(this.f9188a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final void m68944l0() {
        RecyclerView recyclerView = getMBind().f8827Q;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: bn.j
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AudioActivity.m68922Q(this.f9189a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: m0 */
    public final void m68945m0(final boolean z10) {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.device_unbind)).setMessage(getString(R.string.device_unbind_confirm));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: bn.g
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return AudioActivity.m68926U(this.f9186a, z10, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: bn.h
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return AudioActivity.m68929X((MessageDialog) baseDialog, view);
            }
        }).show();
    }
}
