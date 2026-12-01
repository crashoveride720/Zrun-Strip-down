package kn;

import android.app.Activity;
import android.view.View;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.zijun.zrun.R;
import no.InterfaceC16556a;
import p583qj.C17709h;
import p683vj.C19531e;
import p739xn.C20221e0;
import p789zl.C21271a;
import p789zl.C21275b0;
import p789zl.C21286f;

/* JADX INFO: renamed from: kn.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C15485z {

    /* JADX INFO: renamed from: a */
    public static final C15485z f83298a = new C15485z();

    /* JADX INFO: renamed from: a */
    public static boolean m79848a(InterfaceC16556a interfaceC16556a, MessageDialog messageDialog, View view) {
        C21275b0.f103086a.m99175p("sport_keepalive_never", Boolean.TRUE);
        interfaceC16556a.invoke();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79849b(Activity activity, boolean z10, InterfaceC16556a interfaceC16556a, MessageDialog messageDialog, View view) {
        C21286f.f103108a.m99201b(activity);
        if (z10) {
            C19531e.m93722s(C17709h.m86336c("/app/AutoStartGuideActivity"), null, null, 3, null);
        }
        interfaceC16556a.invoke();
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79850c(InterfaceC16556a interfaceC16556a, MessageDialog messageDialog, View view) {
        interfaceC16556a.invoke();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m79851d(final Activity activity, final InterfaceC16556a<C20221e0> interfaceC16556a, final InterfaceC16556a<C20221e0> interfaceC16556a2) {
        activity.getClass();
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        if (C21275b0.m99160b(c21275b0, "sport_keepalive_never", false, 2, null) || C21275b0.m99160b(c21275b0, "sport_keepalive_shown", false, 2, null)) {
            interfaceC16556a2.invoke();
            return;
        }
        boolean zM99200a = C21286f.f103108a.m99200a(activity);
        final boolean zM99132b = C21271a.f103065a.m99132b();
        if (zM99200a && !zM99132b) {
            interfaceC16556a2.invoke();
        } else {
            c21275b0.m99175p("sport_keepalive_shown", Boolean.TRUE);
            MessageDialog.build().setTitle(R.string.sport_keepalive_title).setMessage(R.string.sport_keepalive_message).setOkButton(R.string.sport_keepalive_go, new OnDialogButtonClickListener() { // from class: kn.w
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C15485z.m79849b(activity, zM99132b, interfaceC16556a, (MessageDialog) baseDialog, view);
                }
            }).setOtherButton(R.string.sport_keepalive_never, new OnDialogButtonClickListener() { // from class: kn.x
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C15485z.m79848a(interfaceC16556a2, (MessageDialog) baseDialog, view);
                }
            }).setCancelButton(R.string.common_cancel, new OnDialogButtonClickListener() { // from class: kn.y
                @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
                public final boolean onClick(BaseDialog baseDialog, View view) {
                    return C15485z.m79850c(interfaceC16556a2, (MessageDialog) baseDialog, view);
                }
            }).show();
        }
    }
}
