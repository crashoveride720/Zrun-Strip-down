package p789zl;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import no.InterfaceC16556a;
import p409j8.C14784f;
import p508o6.C16666h;
import p739xn.C20221e0;

/* JADX INFO: renamed from: zl.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21306n0 {

    /* JADX INFO: renamed from: a */
    public static final C21306n0 f103217a = new C21306n0();

    /* JADX INFO: renamed from: zl.n0$a */
    public enum a {
        VIDEO,
        IMAGE,
        MULTI_IMAGE,
        GIF;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f103223f = C13782b.m73170a(m99307a());
    }

    /* JADX INFO: renamed from: zl.n0$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103224a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.MULTI_IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.GIF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f103224a = iArr;
        }
    }

    /* JADX INFO: renamed from: zl.n0$c */
    public static final class c extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f103225a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f103226b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f103227c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f103228d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2, int i10) {
            super(i10);
            this.f103225a = str;
            this.f103226b = str2;
            this.f103227c = interfaceC16556a;
            this.f103228d = interfaceC16556a2;
        }

        /* JADX INFO: renamed from: a */
        public static void m99308a(CustomDialog customDialog, InterfaceC16556a interfaceC16556a, View view) {
            customDialog.dismiss();
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m99309b(CustomDialog customDialog, InterfaceC16556a interfaceC16556a, View view) {
            customDialog.dismiss();
            interfaceC16556a.invoke();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ((TextView) view.findViewById(R.id.title_tv)).setText(this.f103225a);
            ((TextView) view.findViewById(R.id.content_tv)).setText(this.f103226b);
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            final InterfaceC16556a<C20221e0> interfaceC16556a = this.f103227c;
            textView.setOnClickListener(new View.OnClickListener() { // from class: zl.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C21306n0.c.m99308a(customDialog, interfaceC16556a, view2);
                }
            });
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            final InterfaceC16556a<C20221e0> interfaceC16556a2 = this.f103228d;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: zl.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C21306n0.c.m99309b(customDialog, interfaceC16556a2, view2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m99305b(C21306n0 c21306n0, Fragment fragment, a aVar, InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            interfaceC16556a2 = null;
        }
        c21306n0.m99306a(fragment, aVar, interfaceC16556a, interfaceC16556a2);
    }

    /* JADX INFO: renamed from: a */
    public final void m99306a(Fragment fragment, a aVar, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        String string;
        fragment.getClass();
        aVar.getClass();
        interfaceC16556a.getClass();
        if (!fragment.isAdded() || fragment.getContext() == null) {
            return;
        }
        Context contextRequireContext = fragment.requireContext();
        contextRequireContext.getClass();
        String string2 = contextRequireContext.getString(R.string.permission_explain_title);
        string2.getClass();
        int i10 = b.f103224a[aVar.ordinal()];
        if (i10 == 1) {
            string = contextRequireContext.getString(R.string.permission_video_explanation);
        } else if (i10 == 2) {
            string = contextRequireContext.getString(R.string.permission_image_explanation);
        } else if (i10 == 3) {
            string = contextRequireContext.getString(R.string.permission_images_explanation);
        } else {
            if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
            string = contextRequireContext.getString(R.string.permission_gif_explanation);
        }
        String str = string;
        str.getClass();
        CustomDialog.show(new c(string2, str, interfaceC16556a2, interfaceC16556a, R.layout.login_out_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }
}
