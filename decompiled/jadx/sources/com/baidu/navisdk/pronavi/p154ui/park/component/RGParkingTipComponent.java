package com.baidu.navisdk.pronavi.p154ui.park.component;

import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.model.datastruct.destrec.C4890f;
import com.baidu.navisdk.pronavi.data.C5443e;
import com.baidu.navisdk.pronavi.data.p138vm.C5606u;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import org.bouncycastle.i18n.ErrorBundle;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes2.dex */
public final class RGParkingTipComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: s */
    public static final C6340a f29254s = new C6340a(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGParkingTipComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    /* JADX INFO: renamed from: e */
    private final C5443e m30864e(boolean z10) {
        C4886b c4886b = new C4886b();
        C5443e c5443e = new C5443e();
        c4886b.m22247b(10);
        c4886b.m22251c(1);
        c4886b.m22254d(20);
        c4886b.m22258f(1);
        c4886b.m22256e(3);
        c5443e.m26272a(c4886b);
        c5443e.m26275a(z10);
        c5443e.m26278b(true);
        c5443e.m26280c(false);
        ArrayList<C4889e> arrayList = new ArrayList<>();
        new C4889e(13, "终点可停车", ErrorBundle.SUMMARY_ENTRY, null, 8, null);
        new C4889e(12, "空%s/900", "270", null, 8, null);
        new C4889e(14, "共360车位", "", null, 8, null);
        new C4889e(10, "排队90分", "", null, 8, null);
        new C4889e(9, "排队30分", "", null, 8, null);
        new C4889e(8, "路侧停车位", "", null, 8, null);
        new C4889e(18, "排队90分", "", null, 8, null);
        new C4889e(19, "排队90分", "", null, 8, null);
        new C4889e(17, "共", "3600", null, 8, null);
        new C4889e(20, "共%s", "360", null, 8, null);
        new C4889e(20, "空%s%", "25", null, 8, null);
        new C4889e(20, "空%s/30", "27", null, 8, null);
        new C4889e(20, "空%s/300", "270", null, 8, null);
        new C4889e(20, "%s/3000", "270", null, 8, null);
        new C4889e(20, "%s/3000", "2700", null, 8, null);
        new C4889e(21, "更多", "99+", null, 8, null);
        c5443e.m26277b(arrayList);
        ArrayList<C4887c> arrayList2 = new ArrayList<>();
        C4887c c4887c = new C4887c();
        c4887c.m22263a(1);
        c4887c.m22268c().add(new C4889e(13, "终点可停车", null, null, 12, null));
        c4887c.m22268c().add(new C4889e(22, "排队20分", "0", null, 8, null));
        c4887c.m22268c().add(new C4889e(21, "共2000车位", null, null, 12, null));
        arrayList2.add(c4887c);
        c5443e.m26274a(arrayList2);
        return c5443e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 10001) {
            C5606u c5606u = (C5606u) ((C5978b) m21129l()).mo25969c(C5606u.class);
            if (c5606u != null) {
                c5606u.m27315a(m30864e(true));
            }
            return null;
        }
        if (iM19143f != 10002) {
            return super.mo19154a(c4323a);
        }
        C5606u c5606u2 = (C5606u) ((C5978b) m21129l()).mo25969c(C5606u.class);
        if (c5606u2 != null) {
            c5606u2.m27318f();
        }
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.module.pronavi.InterfaceC5234b
    /* JADX INFO: renamed from: b */
    public boolean mo24812b(Message message) {
        message.getClass();
        super.mo24812b(message);
        return false;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGParkingTipComponent";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.component.RGParkingTipComponent$a */
    public static final class C6340a {
        public /* synthetic */ C6340a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ArrayList<C4887c> m30865a() {
            C4887c c4887c = new C4887c();
            c4887c.m22263a(1);
            c4887c.m22264a(new C4890f(3, "jump_dest_rec_list"));
            c4887c.m22268c().addAll(C20803r.m97728o(new C4889e(13, "下高速充电", "", null, 8, null), new C4889e(25, "排队90分", "", null, 8, null), new C4889e(26, "%s/1", "已满", null, 8, null), new C4889e(27, "下高速", "9999km", null, 8, null)));
            C20221e0 c20221e0 = C20221e0.f100007a;
            return C20803r.m97720g(c4887c);
        }

        private C6340a() {
        }
    }
}
