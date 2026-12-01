package com.baidu.navisdk.ugc.pictures.previews;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.widget.dialog.BNDialog;
import com.baidu.navisdk.ugc.dialog.DialogC6471e;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.utils.C6618i;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.widget.photoview.PhotoView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.c */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6531c implements View.OnClickListener {

    /* JADX INFO: renamed from: l */
    private static WeakReference<ViewOnClickListenerC6531c> f30675l;

    /* JADX INFO: renamed from: a */
    private PhotoView f30676a;

    /* JADX INFO: renamed from: b */
    private TextView f30677b;

    /* JADX INFO: renamed from: c */
    private ImageView f30678c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f30679d;

    /* JADX INFO: renamed from: e */
    private Activity f30680e;

    /* JADX INFO: renamed from: f */
    private BNDialog f30681f;

    /* JADX INFO: renamed from: g */
    private InterfaceC6527c f30682g;

    /* JADX INFO: renamed from: h */
    private e f30683h;

    /* JADX INFO: renamed from: i */
    private String f30684i;

    /* JADX INFO: renamed from: j */
    private DialogC6471e f30685j;

    /* JADX INFO: renamed from: k */
    private boolean f30686k = true;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.c$a */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (ViewOnClickListenerC6531c.this.f30686k) {
                C4338e.m19198E().m19240c(true);
            }
            ViewOnClickListenerC6531c.this.f30685j = null;
            ViewOnClickListenerC6531c.this.m32551a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.c$b */
    public class b implements DialogInterface.OnShowListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            C4338e.m19198E().m19241d();
            ViewOnClickListenerC6531c.this.f30686k = C4338e.m19198E().m19258s();
            C4338e.m19198E().m19240c(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.c$c */
    public class c implements BNDialog.OnNaviClickListener {
        public c() {
        }

        @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
        public void onClick() {
            ViewOnClickListenerC6531c.this.m32551a();
            if (ViewOnClickListenerC6531c.this.f30683h != null) {
                try {
                    C7294v.m38312a(ViewOnClickListenerC6531c.this.f30684i);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                ViewOnClickListenerC6531c.this.f30684i = null;
                ViewOnClickListenerC6531c.this.f30683h.mo30874b(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.c$d */
    public class d implements DialogInterface.OnDismissListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            ViewOnClickListenerC6531c.this.f30681f = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.c$e */
    public interface e {
        /* JADX INFO: renamed from: b */
        void mo30874b(String str);
    }

    public ViewOnClickListenerC6531c(e eVar) {
        this.f30683h = eVar;
    }

    /* JADX INFO: renamed from: b */
    private void m32547b(int i10) {
        ImageView imageView = this.f30678c;
        if (imageView == null) {
            return;
        }
        if (i10 == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            this.f30678c.setImageResource(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m32549d() {
        Activity activity = this.f30680e;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        BNDialog bNDialog = new BNDialog(this.f30680e);
        this.f30681f = bNDialog;
        bNDialog.setTitle("提示");
        this.f30681f.setContentMessage("确认要删除吗？");
        this.f30681f.setFirstBtnText("取消");
        this.f30681f.setSecondBtnText("确认");
        this.f30681f.setOnSecondBtnClickListener(new c());
        this.f30681f.setOnDismissListener(new d());
        BNDialog bNDialog2 = this.f30681f;
        if (bNDialog2 == null || bNDialog2.isShowing()) {
            return;
        }
        this.f30681f.show();
    }

    /* JADX INFO: renamed from: e */
    public static ViewOnClickListenerC6531c m32550e() {
        WeakReference<ViewOnClickListenerC6531c> weakReference = f30675l;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m32552a(Activity activity, String str, int i10) {
        if (activity == null || TextUtils.isEmpty(str)) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_PicDialog", "UgcSinglePreviewPicController showPic activity == null || parent == null || TextUtils.isEmpty(localPath)");
                return;
            }
            return;
        }
        if (this.f30685j != null) {
            return;
        }
        f30675l = new WeakReference<>(this);
        InterfaceC6527c interfaceC6527c = this.f30682g;
        if (interfaceC6527c != null) {
            interfaceC6527c.mo32105a(true);
        }
        this.f30684i = str;
        if (this.f30679d == null) {
            this.f30679d = (LinearLayout) JarUtils.inflate(activity, C4662R.layout.nsdk_layout_ugc_preview_pic, null);
        }
        LinearLayout linearLayout = this.f30679d;
        if (linearLayout != null) {
            linearLayout.findViewById(C4662R.id.back_preview_pic).setOnClickListener(this);
            this.f30679d.findViewById(C4662R.id.delete_preview_pic).setOnClickListener(this);
            this.f30679d.setOnClickListener(this);
            if (this.f30677b == null) {
                this.f30677b = (TextView) this.f30679d.findViewById(C4662R.id.textView2);
            }
            if (this.f30678c == null) {
                this.f30678c = (ImageView) this.f30679d.findViewById(C4662R.id.delete_preview_pic);
            }
            if (this.f30676a == null) {
                this.f30676a = (PhotoView) this.f30679d.findViewById(C4662R.id.iv_preview_pic);
            }
            m32542a(i10, str);
            m32541a(i10);
            DialogC6471e dialogC6471e = new DialogC6471e(activity, this.f30679d, i10);
            this.f30685j = dialogC6471e;
            dialogC6471e.setOnDismissListener(new a());
            this.f30685j.setOnShowListener(new b());
            this.f30685j.show();
            this.f30680e = activity;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m32556c() {
        BNDialog bNDialog = this.f30681f;
        if (bNDialog != null && bNDialog.isShowing()) {
            this.f30681f.dismiss();
            this.f30681f = null;
        }
        m32551a();
        this.f30676a = null;
        this.f30679d = null;
        this.f30682g = null;
        this.f30683h = null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.back_preview_pic) {
            m32551a();
        } else if (id2 == C4662R.id.delete_preview_pic) {
            m32549d();
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m32555b() {
        DialogC6471e dialogC6471e = this.f30685j;
        return dialogC6471e != null && dialogC6471e.isShowing();
    }

    /* JADX INFO: renamed from: a */
    public void m32553a(InterfaceC6527c interfaceC6527c) {
        this.f30682g = interfaceC6527c;
    }

    /* JADX INFO: renamed from: a */
    public void m32554a(e eVar, InterfaceC6527c interfaceC6527c) {
        this.f30683h = eVar;
        this.f30682g = interfaceC6527c;
    }

    /* JADX INFO: renamed from: a */
    private void m32542a(int i10, String str) {
        PhotoView photoView = this.f30676a;
        if (photoView == null) {
            return;
        }
        if (i10 != 4) {
            photoView.setZoomable(false);
            C6618i.f31303a.m33278a(str, (ImageView) this.f30676a, true);
        } else {
            photoView.setZoomable(true);
            ImageLoader.with(this.f30676a.getContext()).load(str).into(this.f30676a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32541a(int i10) {
        if (i10 != 4) {
            m32543a("预览");
            m32547b(C4662R.drawable.bnav_ugc_preview_delete_icon);
        } else {
            m32543a("图片");
            m32547b(0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32543a(String str) {
        if (this.f30677b == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.f30677b;
        if (!zIsEmpty) {
            textView.setText(str);
            this.f30677b.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32551a() {
        this.f30680e = null;
        PhotoView photoView = this.f30676a;
        if (photoView != null) {
            photoView.setImageDrawable(null);
        }
        DialogC6471e dialogC6471e = this.f30685j;
        if (dialogC6471e != null) {
            dialogC6471e.dismiss();
            this.f30685j = null;
        }
        InterfaceC6527c interfaceC6527c = this.f30682g;
        if (interfaceC6527c != null) {
            interfaceC6527c.mo32105a(false);
        }
        f30675l = null;
    }
}
