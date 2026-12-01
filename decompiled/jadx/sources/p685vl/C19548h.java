package p685vl;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import bo.InterfaceC2014e;
import co.C2524c;
import com.qix.library.bean.BindResponse;
import com.qix.library.orchestration.BindQueueCustomizer;
import com.qix.library.orchestration.InitCommand;
import com.qix.library.orchestration.QueueSink;
import com.qix.library.sdk.BTCommandManager;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16036c2;
import nl.C16513l;
import no.InterfaceC16571p;
import p288dl.C13150d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20847h;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: vl.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C19548h implements BindQueueCustomizer {

    /* JADX INFO: renamed from: a */
    public static final a f98056a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final int f98057b = 191;

    /* JADX INFO: renamed from: vl.h$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.sdkbridge.ZrQueueCustomizer$buildQueue$entity$1", m71961f = "ZrQueueCustomizer.kt", m71962l = {35}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C16513l>, Object> {

        /* JADX INFO: renamed from: h */
        public int f98058h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f98059i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f98059i = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f98059i, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C16513l> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f98058h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
            String str = this.f98059i;
            this.f98058h = 1;
            Object objMo81755a = interfaceC16036c2Mo66942p.mo81755a(str, this);
            return objMo81755a == objM10689f ? objM10689f : objMo81755a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m93781a(byte[] bArr, QueueSink queueSink) {
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.SET_TIME));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.SET_LANGUAGE));
        queueSink.offer(InitCommand.m63783of(InitCommand.Kind.REQUEST_DATA, f98057b));
        C21328y0.a aVar = C21328y0.f103277a;
        if (aVar.m99412h(bArr, 3) != 0) {
            if (bArr.length < 55 || aVar.m99412h(bArr, 55) != 1) {
                queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_NOTIFY_SWITCH));
            } else {
                queueSink.offer(InitCommand.m63782of(InitCommand.Kind.NOTIFY_EXPAND));
                queueSink.offer(InitCommand.m63782of(InitCommand.Kind.NOTIFY_SWITCH_STATE));
            }
        }
        if (bArr.length >= 16 && aVar.m99412h(bArr, 71) == 1) {
            BTCommandManager.getInstance().command_a2d_get_ai_config(0);
            BTCommandManager.getInstance().command_a2d_get_ai_config(1);
            C13150d.f73859s.m70631a().m70606A(aVar.m99414j());
            C17762r.f90892k1.m86958a().m86768B2();
        }
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_PICTURE_SIZE));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.REQ_BADGE_INFO));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.REQ_BADGE_CONFIG));
        C17762r.f90892k1.m86958a().m86815P2();
        C15836a.f84054a.m80962q("[ZrQueueCustomizer]").mo80953a("buildQueue: 吧唧队列（5 条+条件位）", new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m93782b(BindResponse bindResponse, byte[] bArr, QueueSink queueSink) {
        int i10;
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.SET_TIME));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.SET_LANGUAGE));
        C21328y0.a aVar = C21328y0.f103277a;
        if (aVar.m99412h(bArr, 16) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_PUSH_DIAL_CONFIG));
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_CUSTOM_THEME));
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_THEME_DATA));
            if (C17762r.f90892k1.m86958a().m86800K2()) {
                queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_MULTI_MASSIVE_DIAL_INFO));
            }
        }
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_SPORT_GOAL));
        if (bArr.length >= 16 && aVar.m99412h(bArr, 71) == 1) {
            BTCommandManager.getInstance().command_a2d_get_ai_config(0);
            BTCommandManager.getInstance().command_a2d_get_ai_config(1);
            C13150d.f73859s.m70631a().m70606A(aVar.m99414j());
        }
        String strM99174n = C21275b0.f103086a.m99174n("pact_version", "");
        if (TextUtils.isEmpty(strM99174n)) {
            i10 = 0;
        } else {
            try {
                strM99174n.getClass();
                i10 = Integer.parseInt(new C19626o("\\.").m93976h(strM99174n, ""));
            } catch (NumberFormatException unused) {
                i10 = 0;
            }
        }
        if (i10 >= 28) {
            C21328y0.a aVar2 = C21328y0.f103277a;
            queueSink.offer(InitCommand.m63783of(InitCommand.Kind.REQUEST_DATA_EX, (aVar2.m99412h(bArr, 65) << 4) | aVar2.m99412h(bArr, 43) | (aVar2.m99412h(bArr, 44) << 1) | (aVar2.m99412h(bArr, 45) << 2) | (aVar2.m99412h(bArr, 64) << 3)));
            queueSink.offer(InitCommand.m63783of(InitCommand.Kind.SET_SYNCH_REAL_DATA, 2047));
        } else {
            queueSink.offer(InitCommand.m63783of(InitCommand.Kind.REQUEST_DATA, f98057b));
            queueSink.offer(InitCommand.m63783of(InitCommand.Kind.SET_SYNCH_REAL_DATA, 255));
        }
        C21328y0.a aVar3 = C21328y0.f103277a;
        if (aVar3.m99412h(bArr, 9) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_METRIC_SYSTEM));
        }
        if (aVar3.m99412h(bArr, 10) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_HOUR_SYSTEM));
        }
        if (aVar3.m99412h(bArr, 17) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_DORMANT));
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_SPORT_MODE_SUPPORT_STEPS));
        }
        if (aVar3.m99412h(bArr, 13) == 1) {
            queueSink.offer(InitCommand.m63783of(InitCommand.Kind.REQUEST_SPORT_DATA, 15));
        }
        if (aVar3.m99412h(bArr, 28) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_BP_DETECT));
        }
        if (aVar3.m99412h(bArr, 19) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_TEMP_DETECT));
        }
        if (aVar3.m99412h(bArr, 54) == 1) {
            C17762r.f90892k1.m86958a().m86957z4();
        }
        if (aVar3.m99412h(bArr, 55) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.NOTIFY_EXPAND));
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.NOTIFY_SWITCH_STATE));
        } else {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_NOTIFY_SWITCH));
        }
        if (aVar3.m99412h(bArr, 60) == 1) {
            queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_BLOOD_OXYGEN));
        }
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_SEDENTARY));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_DRINK_ENABLE));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_HR_DETECT));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_DISTURB));
        queueSink.offer(InitCommand.m63782of(InitCommand.Kind.GET_RAISE_HAND));
        C15836a.f84054a.m80962q("[ZrQueueCustomizer]").mo80953a("buildQueue: 手表队列（syncData 20 条队列化）", new Object[0]);
        return true;
    }

    @Override // com.qix.library.orchestration.BindQueueCustomizer
    public boolean buildQueue(BindResponse bindResponse, QueueSink queueSink) {
        bindResponse.getClass();
        queueSink.getClass();
        byte[] functionBytes = bindResponse.getFunctionBytes();
        BluetoothDevice bluetoothDeviceM86796J1 = C17762r.f90892k1.m86958a().m86796J1();
        String address = bluetoothDeviceM86796J1 != null ? bluetoothDeviceM86796J1.getAddress() : null;
        C16513l c16513l = address != null ? (C16513l) C20847h.m97847b(null, new b(address, null), 1, null) : null;
        if (c16513l == null || c16513l.m83014a() != EnumC17471d.BAJI.m85422c()) {
            functionBytes.getClass();
            return m93782b(bindResponse, functionBytes, queueSink);
        }
        functionBytes.getClass();
        return m93781a(functionBytes, queueSink);
    }

    /* JADX INFO: renamed from: vl.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
