package com.baidu.navisdk.ugc.pictures.previews;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.dialog.BNDialog;
import com.baidu.navisdk.ugc.dialog.DialogC6471e;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.b */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC6530b implements View.OnClickListener, ViewPager.InterfaceC1254j {

    /* JADX INFO: renamed from: l */
    private static WeakReference<ViewOnClickListenerC6530b> f30659l;

    /* JADX INFO: renamed from: a */
    private ViewGroup f30660a;

    /* JADX INFO: renamed from: b */
    private Activity f30661b;

    /* JADX INFO: renamed from: c */
    private BNDialog f30662c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6527c f30663d;

    /* JADX INFO: renamed from: e */
    private e f30664e;

    /* JADX INFO: renamed from: f */
    private DialogC6471e f30665f;

    /* JADX INFO: renamed from: g */
    private ArrayList<String> f30666g;

    /* JADX INFO: renamed from: h */
    private int f30667h = -1;

    /* JADX INFO: renamed from: i */
    private C6529a f30668i;

    /* JADX INFO: renamed from: j */
    private ViewPager f30669j;

    /* JADX INFO: renamed from: k */
    private ViewPageIndicatorLayout f30670k;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.b$a */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            ViewOnClickListenerC6530b.this.f30665f = null;
            ViewOnClickListenerC6530b.this.m32536b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.b$b */
    public class b implements DialogInterface.OnShowListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (ViewOnClickListenerC6530b.this.f30667h == 0 || ViewOnClickListenerC6530b.this.f30669j == null) {
                return;
            }
            ViewOnClickListenerC6530b.this.f30669j.setCurrentItem(ViewOnClickListenerC6530b.this.f30667h, false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.b$c */
    public class c implements BNDialog.OnNaviClickListener {
        public c() {
        }

        @Override // com.baidu.navisdk.ui.widget.dialog.BNDialog.OnNaviClickListener
        public void onClick() {
            ViewOnClickListenerC6530b.this.m32529c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.b$d */
    public class d implements DialogInterface.OnDismissListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            ViewOnClickListenerC6530b.this.f30662c = null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.pictures.previews.b$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo32537a(String str, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m32529c() {
        int size = this.f30666g.size();
        if (size == 1) {
            e eVar = this.f30664e;
            if (eVar != null) {
                eVar.mo32537a(this.f30666g.get(this.f30667h), this.f30667h);
            }
            m32536b();
            return;
        }
        int i10 = this.f30667h;
        String strRemove = this.f30666g.remove(i10);
        C6529a c6529a = this.f30668i;
        if (c6529a != null) {
            c6529a.notifyDataSetChanged();
        }
        if (i10 < size - 1) {
            this.f30667h = i10;
        } else {
            this.f30667h = i10 - 1;
        }
        ViewPageIndicatorLayout viewPageIndicatorLayout = this.f30670k;
        if (viewPageIndicatorLayout != null) {
            viewPageIndicatorLayout.m32524b(i10);
            this.f30670k.m32522a(this.f30667h);
        }
        e eVar2 = this.f30664e;
        if (eVar2 != null) {
            eVar2.mo32537a(strRemove, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static ViewOnClickListenerC6530b m32531d() {
        WeakReference<ViewOnClickListenerC6530b> weakReference = f30659l;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private void m32532e() {
        Activity activity = this.f30661b;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        BNDialog bNDialog = new BNDialog(this.f30661b);
        this.f30662c = bNDialog;
        bNDialog.setTitle("提示");
        this.f30662c.setContentMessage("确认要删除吗？");
        this.f30662c.setFirstBtnText("取消");
        this.f30662c.setSecondBtnText("确认");
        this.f30662c.setOnSecondBtnClickListener(new c());
        this.f30662c.setOnDismissListener(new d());
        BNDialog bNDialog2 = this.f30662c;
        if (bNDialog2 == null || bNDialog2.isShowing()) {
            return;
        }
        this.f30662c.show();
    }

    /* JADX INFO: renamed from: a */
    public void m32533a(Activity activity, ArrayList<String> arrayList, int i10, int i11, boolean z10) {
        if (activity == null || arrayList == null || arrayList.isEmpty()) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_PicDialogmutil", " showPic activity == null|| arrayList == null || arrayList.isEmpty()");
                return;
            }
            return;
        }
        if (this.f30665f != null) {
            return;
        }
        if (this.f30660a == null) {
            this.f30660a = (ViewGroup) JarUtils.inflate(activity, C4662R.layout.nsdk_layout_ugc_mutil_preview_pic, null);
        }
        ViewGroup viewGroup = this.f30660a;
        if (viewGroup != null) {
            viewGroup.findViewById(C4662R.id.back_preview_pic).setOnClickListener(this);
            View viewFindViewById = this.f30660a.findViewById(C4662R.id.delete_preview_pic);
            if (viewFindViewById != null) {
                if (z10) {
                    viewFindViewById.setOnClickListener(this);
                } else {
                    viewFindViewById.setVisibility(8);
                }
            }
            this.f30660a.setOnClickListener(this);
            f30659l = new WeakReference<>(this);
            InterfaceC6527c interfaceC6527c = this.f30663d;
            if (interfaceC6527c != null) {
                interfaceC6527c.mo32105a(true);
            }
            this.f30666g = arrayList;
            this.f30667h = i11;
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38123e()) {
                enumC7268i2.m38128g("UgcModule_PicDialogmutil", "showPic currentIndex: " + i11 + ", " + Arrays.toString(arrayList.toArray()));
            }
            this.f30669j = (ViewPager) this.f30660a.findViewById(C4662R.id.ugc_preview_pic_view_page);
            this.f30670k = (ViewPageIndicatorLayout) this.f30660a.findViewById(C4662R.id.ugc_preview_pic_indicator_layout);
            if (this.f30668i == null) {
                this.f30668i = new C6529a(activity, this.f30666g, i11);
            }
            this.f30669j.addOnPageChangeListener(this);
            this.f30669j.setPageMargin(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_8dp));
            this.f30669j.setAdapter(this.f30668i);
            this.f30670k.m32523a(this.f30666g.size(), i11);
            DialogC6471e dialogC6471e = new DialogC6471e(activity, this.f30660a, i10);
            this.f30665f = dialogC6471e;
            dialogC6471e.setOnDismissListener(new a());
            this.f30665f.setOnShowListener(new b());
            this.f30665f.show();
            this.f30661b = activity;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32536b() {
        this.f30661b = null;
        BNDialog bNDialog = this.f30662c;
        if (bNDialog != null && bNDialog.isShowing()) {
            this.f30662c.dismiss();
            this.f30662c = null;
        }
        DialogC6471e dialogC6471e = this.f30665f;
        if (dialogC6471e != null) {
            dialogC6471e.dismiss();
            this.f30665f = null;
        }
        InterfaceC6527c interfaceC6527c = this.f30663d;
        if (interfaceC6527c != null) {
            interfaceC6527c.mo32105a(false);
        }
        ArrayList<String> arrayList = this.f30666g;
        if (arrayList != null) {
            arrayList.clear();
            this.f30666g = null;
        }
        ViewPageIndicatorLayout viewPageIndicatorLayout = this.f30670k;
        if (viewPageIndicatorLayout != null) {
            viewPageIndicatorLayout.m32521a();
            this.f30670k = null;
        }
        f30659l = null;
        this.f30669j = null;
        this.f30660a = null;
        this.f30663d = null;
        this.f30664e = null;
        this.f30668i = null;
        this.f30667h = -1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.back_preview_pic) {
            m32536b();
        } else if (id2 == C4662R.id.delete_preview_pic) {
            m32532e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
    public void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
    public void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
    public void onPageSelected(int i10) {
        this.f30667h = i10;
        ViewPageIndicatorLayout viewPageIndicatorLayout = this.f30670k;
        if (viewPageIndicatorLayout != null) {
            viewPageIndicatorLayout.m32522a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32534a(e eVar, InterfaceC6527c interfaceC6527c) {
        this.f30664e = eVar;
        this.f30663d = interfaceC6527c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32535a() {
        DialogC6471e dialogC6471e = this.f30665f;
        return dialogC6471e != null && dialogC6471e.isShowing();
    }
}
