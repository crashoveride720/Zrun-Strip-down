package hm;

import am.C0346b;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.luck.picture.lib.entity.LocalMedia;
import com.qix.library.bean.PictureSize;
import com.qix.library.utils.ALog;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import fi.C13719w;
import gl.C14035a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p409j8.C14787i;
import p574q9.C17647a;
import p574q9.C17648b;
import p613rn.DialogC18191a;
import p638t9.AbstractC18748c;
import p789zl.C21321v;

/* JADX INFO: renamed from: hm.f */
/* JADX INFO: loaded from: classes5.dex */
public class C14387f extends Fragment implements InterfaceC14384c {

    /* JADX INFO: renamed from: n */
    public static final String f79125n = "f";

    /* JADX INFO: renamed from: d */
    public String f79126d;

    /* JADX INFO: renamed from: e */
    public InterfaceC14383b f79127e;

    /* JADX INFO: renamed from: f */
    public C17647a f79128f;

    /* JADX INFO: renamed from: g */
    public RelativeLayout f79129g;

    /* JADX INFO: renamed from: h */
    public TextView f79130h;

    /* JADX INFO: renamed from: i */
    public RecyclerView f79131i;

    /* JADX INFO: renamed from: j */
    public RecyclerView f79132j;

    /* JADX INFO: renamed from: k */
    public ImageView f79133k;

    /* JADX INFO: renamed from: l */
    public ArrayList<C14035a> f79134l;

    /* JADX INFO: renamed from: m */
    public C14382a f79135m;

    /* JADX INFO: renamed from: hm.f$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C14387f.this.m75205r();
        }
    }

    /* JADX INFO: renamed from: hm.f$b */
    public class b extends AbstractC18748c {
        public b() {
        }

        @Override // p638t9.AbstractC18748c
        /* JADX INFO: renamed from: a */
        public void mo75214a(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
            String strM74025a = ((C14035a) C14387f.this.f79134l.get(i10)).m74025a();
            if (C21321v.m99377g(C21321v.m99374d(C14387f.this.getContext()).getAbsolutePath() + File.separator + strM74025a)) {
                return;
            }
            C14387f.this.f79127e.mo75185g(C14387f.this.getContext(), i10);
        }
    }

    /* JADX INFO: renamed from: hm.f$c */
    public class c implements OnPermissionCallback {
        public c() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            if (C14387f.this.getActivity() == null || C14387f.this.getActivity().isFinishing()) {
                return;
            }
            C17648b.m86177b(C14387f.this.getContext(), C14387f.this.getString(R.string.badge_error_storage_permission));
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            if (z10) {
                C14387f.this.m75202D();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public static C14387f m75193A(String str) {
        C14387f c14387f = new C14387f();
        Bundle bundle = new Bundle();
        bundle.putString("param1", str);
        c14387f.setArguments(bundle);
        return c14387f;
    }

    /* JADX INFO: renamed from: B */
    public final String m75200B(List<File> list) {
        if (list == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < Math.min(list.size(), 20); i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(list.get(i10).getName());
        }
        if (list.size() > 20) {
            sb2.append("...");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: C */
    public final void m75201C() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_IMAGES, Permission.READ_MEDIA_VISUAL_USER_SELECTED).request(new c());
    }

    /* JADX INFO: renamed from: D */
    public final void m75202D() {
        PictureSize pictureSizeMo75182c = this.f79127e.mo75182c();
        if (pictureSizeMo75182c != null) {
            C0346b.m1264a(this, pictureSizeMo75182c.getAlbumWide(), pictureSizeMo75182c.getAlbumHigh());
        } else {
            ALog.m63850d(f79125n, "selectPhoto: 设备尺寸为空 ");
        }
    }

    @Override // p525ol.InterfaceC16900c
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void setPresenter(InterfaceC14383b interfaceC14383b) {
        this.f79127e = interfaceC14383b;
    }

    @Override // hm.InterfaceC14384c
    /* JADX INFO: renamed from: a */
    public void mo75186a() {
        if (getActivity().isFinishing()) {
            return;
        }
        if (this.f79128f.m86169e()) {
            this.f79128f.m86167c();
        }
        m75204q(1.0f);
    }

    @Override // hm.InterfaceC14384c
    /* JADX INFO: renamed from: b */
    public void mo75187b(int i10, String str) {
        this.f79128f.m86171g(i10, str);
        if (this.f79128f.m86169e()) {
            m75204q(0.6f);
        }
    }

    @Override // hm.InterfaceC14384c
    /* JADX INFO: renamed from: c */
    public void mo75188c(List<FileStruct> list) {
        if (getActivity().isFinishing()) {
            return;
        }
        String str = f79125n;
        ALog.m63850d(str, "callbackFileDir: size=" + list.size() + ", names=" + m75213z(list));
        mo75186a();
        boolean zIsEmpty = list.isEmpty();
        ImageView imageView = this.f79133k;
        if (zIsEmpty) {
            imageView.setVisibility(0);
            this.f79131i.setVisibility(8);
        } else {
            imageView.setVisibility(8);
            this.f79131i.setVisibility(0);
        }
        this.f79134l.clear();
        String absolutePath = C21321v.m99374d(getContext()).getAbsolutePath();
        List<File> listM76646j = C14787i.m76646j(absolutePath);
        StringBuilder sb2 = new StringBuilder("callbackFileDir: 本地相片目录=");
        sb2.append(absolutePath);
        sb2.append(", 本地文件数=");
        sb2.append(listM76646j != null ? listM76646j.size() : 0);
        sb2.append(", 本地文件=");
        sb2.append(m75200B(listM76646j));
        ALog.m63850d(str, sb2.toString());
        for (FileStruct fileStruct : list) {
            String name = fileStruct.getName();
            String str2 = f79125n;
            ALog.m63850d(str2, "callbackFileDir: 处理设备文件 name=" + name + ", isFile=" + fileStruct.isFile());
            C14035a c14035a = new C14035a();
            c14035a.m74030f(fileStruct);
            c14035a.m74028d(name);
            if (fileStruct.isFile()) {
                String strM75207t = m75207t(listM76646j, name);
                if (strM75207t != null) {
                    ALog.m63850d(str2, "callbackFileDir: 找到本地匹配 path=".concat(strM75207t));
                    c14035a.m74029e(strM75207t);
                } else {
                    ALog.m63854w(str2, "callbackFileDir: 未找到本地匹配 name=" + name);
                }
            }
            this.f79134l.add(c14035a);
        }
        this.f79135m.m90905w(this.f79134l);
    }

    @Override // hm.InterfaceC14384c
    /* JADX INFO: renamed from: e */
    public void mo75189e(String str) {
        if (getActivity().isFinishing()) {
            return;
        }
        C17648b.m86177b(getContext(), str);
    }

    @Override // hm.InterfaceC14384c
    /* JADX INFO: renamed from: g */
    public void mo75190g(final FileStruct fileStruct) {
        DialogC18191a dialogC18191a = new DialogC18191a(getContext());
        dialogC18191a.m88494d("删除图片");
        dialogC18191a.m88493c(fileStruct.getName());
        MyApp.C12341a c12341a = MyApp.f69527f;
        dialogC18191a.m88491a(c12341a.m66896a().getString(R.string.common_confirm), c12341a.m66896a().getString(R.string.common_cancel), new DialogC18191a.a() { // from class: hm.d
            @Override // p613rn.DialogC18191a.a
            /* JADX INFO: renamed from: a */
            public final void mo75192a(boolean z10) {
                this.f79122a.m75212y(fileStruct, z10);
            }
        });
        dialogC18191a.m88492b(false);
        dialogC18191a.show();
    }

    @Override // hm.InterfaceC14384c
    /* JADX INFO: renamed from: h */
    public void mo75191h(int i10) {
        String str = f79125n;
        ALog.m63850d(str, "updateListFile: position = " + i10);
        C14035a c14035a = this.f79134l.get(i10);
        String strM74025a = c14035a.m74025a();
        String str2 = C21321v.m99374d(getContext()).getAbsolutePath() + File.separator + strM74025a;
        boolean zM99377g = C21321v.m99377g(str2);
        ALog.m63850d(str, "updateListFile: jlFileBean = " + c14035a);
        ALog.m63850d(str, "updateListFile: filePath = ".concat(str2));
        ALog.m63850d(str, "updateListFile: fileExist = " + zM99377g);
        if (zM99377g) {
            c14035a.m74029e(str2);
            this.f79135m.notifyItemChanged(i10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 188) {
            List<LocalMedia> listM73095d = C13719w.m73095d(intent);
            if (listM73095d.isEmpty()) {
                return;
            }
            LocalMedia localMedia = listM73095d.get(0);
            ALog.m63850d(f79125n, "onActivityResult: localMedia = " + localMedia.getCutPath());
            this.f79127e.mo75183d(getContext(), localMedia.getCutPath());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_album, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f79127e.mo75184f();
        this.f79127e = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f79127e.mo75256e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m75208u(bundle);
        m75210w(view);
        m75209v();
    }

    /* JADX INFO: renamed from: q */
    public void m75204q(float f10) {
        WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
        attributes.alpha = f10;
        getActivity().getWindow().setAttributes(attributes);
    }

    /* JADX INFO: renamed from: r */
    public final void m75205r() {
        if (XXPermissions.isGrantedPermissions(requireContext(), Permission.READ_MEDIA_IMAGES)) {
            m75202D();
            return;
        }
        DialogC18191a dialogC18191a = new DialogC18191a(getContext());
        dialogC18191a.m88494d(getString(R.string.permission_explain_title));
        dialogC18191a.m88493c(getString(R.string.permission_album_explanation));
        MyApp.C12341a c12341a = MyApp.f69527f;
        dialogC18191a.m88491a(c12341a.m66896a().getString(R.string.common_confirm), c12341a.m66896a().getString(R.string.common_cancel), new DialogC18191a.a() { // from class: hm.e
            @Override // p613rn.DialogC18191a.a
            /* JADX INFO: renamed from: a */
            public final void mo75192a(boolean z10) {
                this.f79124a.m75211x(z10);
            }
        });
        dialogC18191a.m88492b(false);
        dialogC18191a.show();
    }

    /* JADX INFO: renamed from: s */
    public final String m75206s(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        while (true) {
            int i12 = i10 + 14;
            if (i12 > string.length()) {
                return null;
            }
            String strSubstring = string.substring(i10, i12);
            if (strSubstring.startsWith("20")) {
                int i13 = Integer.parseInt(strSubstring.substring(4, 6));
                int i14 = Integer.parseInt(strSubstring.substring(6, 8));
                if (i13 >= 1 && i13 <= 12 && i14 >= 1 && i14 <= 31) {
                    return strSubstring;
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: t */
    public final String m75207t(List<File> list, String str) {
        if (list != null && !list.isEmpty() && str != null) {
            String lowerCase = str.toLowerCase();
            String strSubstring = lowerCase.startsWith("origin_") ? lowerCase.substring(7) : "origin_".concat(lowerCase);
            for (File file : list) {
                String lowerCase2 = file.getName().toLowerCase();
                if (lowerCase2.equals(lowerCase) || lowerCase2.equals(strSubstring)) {
                    return file.getAbsolutePath();
                }
            }
            String strM75206s = m75206s(lowerCase);
            if (strM75206s != null) {
                for (File file2 : list) {
                    if (file2.getName().toLowerCase().contains(strM75206s)) {
                        ALog.m63850d(f79125n, "findPhoneFilePath: 时间戳兜底匹配 device=" + str + " -> local=" + file2.getName());
                        return file2.getAbsolutePath();
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public void m75208u(Bundle bundle) {
        if (getArguments() != null) {
            this.f79126d = getArguments().getString("param1");
        }
    }

    /* JADX INFO: renamed from: v */
    public void m75209v() {
        mo75187b(0, getString(R.string.album_loading));
        this.f79127e.mo75255a();
    }

    /* JADX INFO: renamed from: w */
    public void m75210w(View view) {
        this.f79129g = (RelativeLayout) view.findViewById(R.id.rl_album_add);
        this.f79130h = (TextView) view.findViewById(R.id.bt_album_add);
        this.f79131i = (RecyclerView) view.findViewById(R.id.rv_album);
        this.f79132j = (RecyclerView) view.findViewById(R.id.rv_album_send);
        this.f79133k = (ImageView) view.findViewById(R.id.img_album_not);
        this.f79130h.setOnClickListener(new a());
        C17647a.c cVar = new C17647a.c(getContext());
        cVar.m86173b(getContext().getColor(R.color.colorProgress));
        cVar.m86172a(getContext().getColor(R.color.dialogBg));
        cVar.m86175d(getContext().getColor(R.color.color_585858));
        this.f79128f = new C17647a(getContext(), cVar);
        this.f79131i.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f79134l = new ArrayList<>();
        C14382a c14382a = new C14382a(getContext(), this.f79134l, this);
        this.f79135m = c14382a;
        this.f79131i.setAdapter(c14382a);
        this.f79135m.m90891f(new b());
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ void m75211x(boolean z10) {
        if (z10) {
            m75201C();
        }
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ void m75212y(FileStruct fileStruct, boolean z10) {
        if (z10) {
            this.f79127e.mo75181b(fileStruct);
        }
    }

    /* JADX INFO: renamed from: z */
    public final String m75213z(List<FileStruct> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(list.get(i10).getName());
        }
        return sb2.toString();
    }
}
