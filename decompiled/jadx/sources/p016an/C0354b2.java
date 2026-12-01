package p016an;

import android.view.View;
import bm.AbstractC1837o5;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.zrun.R;
import p034bl.AbstractC1636e;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17762r;
import p683vj.C19531e;

/* JADX INFO: renamed from: an.b2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0354b2 extends AbstractC1636e<AbstractC1837o5> {
    /* JADX INFO: renamed from: s */
    public static void m1270s(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/AboutActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: t */
    public static void m1271t(C0354b2 c0354b2, View view) {
        C15836a.f84054a.m80962q(c0354b2.m8332m()).mo80953a("手表恢复出厂设置", new Object[0]);
        if (C17762r.f90892k1.m86958a().m86784F2()) {
            c0354b2.m1280z();
        } else {
            PopTip.show(c0354b2.getString(R.string.device_not_connected)).iconError();
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m1272u(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/VideoConverterActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: v */
    public static void m1273v(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/InfoSettingActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: w */
    public static void m1274w(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/FeedbackActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m1275x(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m1276y(MessageDialog messageDialog, View view) {
        C17762r.f90892k1.m86958a().m86858a4();
        return false;
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_mine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        ((AbstractC1837o5) m8331l()).f8510D.setOnClickListener(new View.OnClickListener() { // from class: an.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0354b2.m1273v(view);
            }
        });
        ((AbstractC1837o5) m8331l()).f8511E.setOnClickListener(new View.OnClickListener() { // from class: an.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0354b2.m1271t(this.f1637a, view);
            }
        });
        ((AbstractC1837o5) m8331l()).f8512F.setOnClickListener(new View.OnClickListener() { // from class: an.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0354b2.m1272u(view);
            }
        });
        ((AbstractC1837o5) m8331l()).f8508B.setOnClickListener(new View.OnClickListener() { // from class: an.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0354b2.m1274w(view);
            }
        });
        ((AbstractC1837o5) m8331l()).f8507A.setOnClickListener(new View.OnClickListener() { // from class: an.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0354b2.m1270s(view);
            }
        });
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
    }

    /* JADX INFO: renamed from: z */
    public final void m1280z() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.common_warning)).setMessage(getString(R.string.mine_factory_reset_tip));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(requireContext().getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: an.z1
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0354b2.m1276y((MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: an.a2
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0354b2.m1275x((MessageDialog) baseDialog, view);
            }
        }).show();
    }
}
