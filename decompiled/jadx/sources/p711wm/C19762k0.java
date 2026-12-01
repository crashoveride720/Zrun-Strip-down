package p711wm;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import bm.AbstractC1864q6;
import bo.InterfaceC2014e;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.Iterator;
import p314eo.C13431b;
import p409j8.C14784f;
import p585ql.C17762r;
import p739xn.C20221e0;
import p765yn.AbstractC20787i0;
import p765yn.C20804s;
import p789zl.C21275b0;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: wm.k0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C19762k0 extends AbstractC19767p<AbstractC1864q6> {

    /* JADX INFO: renamed from: i */
    public int f98490i;

    /* JADX INFO: renamed from: wm.k0$a */
    public static final class a extends OnBindView<CustomDialog> {
        public a(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m94281a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m94282b(WheelView wheelView, C19762k0 c19762k0, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            ((AbstractC1864q6) c19762k0.m8331l()).f8634A.setText(str);
            str.getClass();
            c19762k0.f98490i = Integer.parseInt(str);
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(1000, 99000), 1000);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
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
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final C19762k0 c19762k0 = C19762k0.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: wm.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19762k0.a.m94282b(wheelView, c19762k0, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: wm.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C19762k0.a.m94281a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m94278u(C19762k0 c19762k0, View view) {
        c19762k0.m94280w();
    }

    /* JADX INFO: renamed from: w */
    private final void m94280w() {
        CustomDialog.show(new a(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_target_step;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        int iM99171i = C21275b0.f103086a.m99171i("target_step", 10000);
        ((AbstractC1864q6) m8331l()).f8634A.setText(String.valueOf(iM99171i));
        this.f98490i = iM99171i;
        ((AbstractC1864q6) m8331l()).f8634A.setOnClickListener(new View.OnClickListener() { // from class: wm.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C19762k0.m94278u(this.f98459a, view);
            }
        });
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
    }

    @Override // p711wm.AbstractC19767p
    /* JADX INFO: renamed from: s */
    public Object mo94270s(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C21275b0.f103086a.m99175p("target_step", C13431b.m71958e(this.f98490i));
        C17762r.a aVar = C17762r.f90892k1;
        aVar.m86958a().m86870d4(this.f98490i);
        aVar.m86958a().m86937u4();
        return C20221e0.f100007a;
    }
}
