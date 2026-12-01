package p685vl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.watchtool.WatchRecordManager;
import com.qix.library.bean.BindResponse;
import com.qix.library.orchestration.BindListener;
import com.umeng.analytics.pro.C11807bt;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p421jl.C14946d0;
import p467lq.C15836a;
import p585ql.C17719b;
import p585ql.C17762r;
import p765yn.C20796n;
import p789zl.C21275b0;
import p789zl.C21295i;
import p789zl.C21328y0;

/* JADX INFO: renamed from: vl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C19542b implements BindListener {

    /* JADX INFO: renamed from: a */
    public static final a f98051a = new a(null);

    /* JADX INFO: renamed from: a */
    public static CharSequence m93776a(byte b10) {
        return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }

    @Override // com.qix.library.orchestration.BindListener
    public void onBindConfirmed(BindResponse bindResponse) {
        if (bindResponse == null) {
            C15836a.f84054a.m80962q("[ZrBindListener]").mo80959n("onBindConfirmed: response null, 跳过收口", new Object[0]);
            return;
        }
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q("[ZrBindListener]").mo80953a("onBindConfirmed: 设备确认绑定（0x61 到达时点）", new Object[0]);
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("function_bytes", bindResponse.getFunctionBytes());
        c21275b0.m99175p("device_bind_state", Boolean.TRUE);
        C17762r.a aVar2 = C17762r.f90892k1;
        BluetoothDevice bluetoothDeviceM86796J1 = aVar2.m86958a().m86796J1();
        if (bluetoothDeviceM86796J1 != null) {
            c21275b0.m99175p(C11807bt.f66999J, bluetoothDeviceM86796J1.getName());
            c21275b0.m99175p("device_mac", bluetoothDeviceM86796J1.getAddress());
            c21275b0.m99175p("device_firmware_version", bindResponse.getFirmwaVersion());
            c21275b0.m99175p("device_serial_num", Integer.valueOf(bindResponse.getSerialNumber()));
            c21275b0.m99175p("pact_version", bindResponse.getPactVersion());
            c21275b0.m99175p("device_ui_version", bindResponse.getUiVersion());
        }
        if (bindResponse.getFunctionBytes().length >= 16) {
            C21328y0.a aVar3 = C21328y0.f103277a;
            byte[] functionBytes = bindResponse.getFunctionBytes();
            functionBytes.getClass();
            c21275b0.m99175p("kv_navigation_use_dial_transfer", Boolean.valueOf(aVar3.m99412h(functionBytes, 73) == 1));
        } else {
            c21275b0.m99175p("kv_navigation_use_dial_transfer", Boolean.FALSE);
        }
        aVar2.m86958a().m86865c3();
        if (C21295i.f103124a.m99215a() && bindResponse.getFunctionBytes().length >= 8) {
            C21328y0.a aVar4 = C21328y0.f103277a;
            byte[] functionBytes2 = bindResponse.getFunctionBytes();
            functionBytes2.getClass();
            if (aVar4.m99412h(functionBytes2, 63) == 1) {
                try {
                    WatchRecordManager.init$default(WatchRecordManager.Companion.getInstance(), aVar4.m99414j(), null, 2, null);
                    C17719b.f90458u.m86435a().m86397A();
                    C14946d0.m77414x().m77444i0();
                    aVar.m80962q("[ZrBindListener]").mo80953a("聊天助手类型协商已发起", new Object[0]);
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q("[ZrBindListener]").mo80954b("聊天助手 SDK 初始化异常: " + e10, new Object[0]);
                }
            }
        }
        byte[] functionBytes3 = bindResponse.getFunctionBytes();
        boolean zM99167a = C21275b0.f103086a.m99167a("device_is_hid", false);
        int iM99412h = functionBytes3.length >= 4 ? C21328y0.f103277a.m99412h(functionBytes3, 31) : -1;
        C15836a.a aVar5 = C15836a.f84054a;
        aVar5.m80962q("[ZrBindListener]").mo80956h("经典蓝牙门控取证: bit31=" + iM99412h + ", isHid=" + zM99167a + ", functionBytes=" + C20796n.m97684Z(functionBytes3, "", null, null, 0, null, new InterfaceC16567l() { // from class: vl.a
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19542b.m93776a(((Byte) obj).byteValue());
            }
        }, 30, null), new Object[0]);
        if ((functionBytes3.length >= 4 && C21328y0.f103277a.m99412h(functionBytes3, 31) == 1) || zM99167a) {
            C17762r.f90892k1.m86958a().m86920q3();
        }
        aVar5.m80962q("[ZrBindListener]").mo80956h("onBindConfirmed: serial=" + bindResponse.getSerialNumber() + "（KV 收口+状态回灌完成）", new Object[0]);
    }

    @Override // com.qix.library.orchestration.BindListener
    public void onBindProgress(int i10, int i11) {
        C17762r.f90892k1.m86958a().m86869d3(i10, i11);
        C15836a.f84054a.m80962q("[ZrBindListener]").mo80953a("onBindProgress: " + i10 + WatchConstant.FAT_FS_ROOT + i11, new Object[0]);
    }

    @Override // com.qix.library.orchestration.BindListener
    public void onBindSuccess(BindResponse bindResponse) {
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86883h1();
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[]{0, 0, 0, 0});
        C17762r c17762rM86958a = aVar.m86958a();
        bArrM99168c.getClass();
        c17762rM86958a.m86873e3(bArrM99168c);
    }

    @Override // com.qix.library.orchestration.BindListener
    public void onBindTimeout() {
        C17762r.f90892k1.m86958a().m86883h1();
        C15836a.f84054a.m80962q("[ZrBindListener]").mo80959n("onBindTimeout（30s 无 0x61，SDK 即将断连）", new Object[0]);
    }

    @Override // com.qix.library.orchestration.BindListener
    public void onUnbindRequested() {
        C15836a.f84054a.m80962q("[ZrBindListener]").mo80953a("onUnbindRequested: 设备取消绑定", new Object[0]);
        C17762r.f90892k1.m86958a().m86915p1(false);
        C19550j.m93785d();
    }

    /* JADX INFO: renamed from: vl.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
