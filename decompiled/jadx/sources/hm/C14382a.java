package hm;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.request.target.C8229b;
import com.bumptech.glide.request.target.Target;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.qix.library.utils.ALog;
import com.zijun.zrun.R;
import gl.C14035a;
import java.util.List;
import p302e9.C13318i;
import p302e9.InterfaceC13317h;
import p470m1.AbstractC15848c;
import p470m1.C15849d;
import p477m8.EnumC15919a;
import p510o8.C16718q;
import p638t9.AbstractC18746a;
import p638t9.C18747b;

/* JADX INFO: renamed from: hm.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14382a extends AbstractC18746a<C14035a, C18747b> {

    /* JADX INFO: renamed from: z */
    public InterfaceC14384c f79109z;

    /* JADX INFO: renamed from: hm.a$a */
    public class a extends C8229b {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C18747b f79110c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ImageView imageView, C18747b c18747b) {
            super(imageView);
            this.f79110c = c18747b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.request.target.C8229b, com.bumptech.glide.request.target.AbstractC8233f
        public void setResource(Bitmap bitmap) {
            AbstractC15848c abstractC15848cM81081a = C15849d.m81081a(C14382a.this.f95185w.getResources(), bitmap);
            abstractC15848cM81081a.m81078e(8.0f);
            ((d) this.f79110c).f79117H.setImageDrawable(abstractC15848cM81081a);
        }
    }

    /* JADX INFO: renamed from: hm.a$b */
    public class b implements InterfaceC13317h<Bitmap> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14035a f79112a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f79113b;

        public b(C14035a c14035a, String str) {
            this.f79112a = c14035a;
            this.f79113b = str;
        }

        @Override // p302e9.InterfaceC13317h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, EnumC15919a enumC15919a, boolean z10) {
            ALog.m63850d("BaseTurboAdapter", "Glide 加载成功 name=" + this.f79112a.m74025a() + ", path=" + this.f79113b);
            return false;
        }

        @Override // p302e9.InterfaceC13317h
        public boolean onLoadFailed(C16718q c16718q, Object obj, Target<Bitmap> target, boolean z10) {
            StringBuilder sb2 = new StringBuilder("Glide 加载失败 name=");
            sb2.append(this.f79112a.m74025a());
            sb2.append(", path=");
            sb2.append(this.f79113b);
            sb2.append(", error=");
            sb2.append(c16718q != null ? c16718q.getMessage() : NetworkUtil.NETWORK_CLASS_UNKNOWN);
            ALog.m63851e("BaseTurboAdapter", sb2.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: hm.a$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ FileStruct f79115a;

        public c(FileStruct fileStruct) {
            this.f79115a = fileStruct;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f79115a != null) {
                C14382a.this.f79109z.mo75190g(this.f79115a);
            } else {
                ALog.m63854w("BaseTurboAdapter", "convert: fileStruct 为空，无法删除");
            }
        }
    }

    /* JADX INFO: renamed from: hm.a$d */
    public class d extends C18747b {

        /* JADX INFO: renamed from: H */
        public ImageView f79117H;

        /* JADX INFO: renamed from: I */
        public TextView f79118I;

        /* JADX INFO: renamed from: J */
        public TextView f79119J;

        /* JADX INFO: renamed from: K */
        public ImageView f79120K;

        public d(View view) {
            super(view);
            this.f79117H = (ImageView) m90906c(R.id.img_album_item_icon);
            this.f79118I = (TextView) m90906c(R.id.tv_album_name);
            this.f79119J = (TextView) m90906c(R.id.tv_album_progress);
            this.f79120K = (ImageView) m90906c(R.id.img_album_item_delete);
        }
    }

    public C14382a(Context context, List<C14035a> list, InterfaceC14384c interfaceC14384c) {
        super(context, list);
        this.f79109z = interfaceC14384c;
    }

    @Override // p638t9.AbstractC18746a
    /* JADX INFO: renamed from: k */
    public int mo75177k(int i10) {
        return 1;
    }

    @Override // p638t9.AbstractC18746a
    /* JADX INFO: renamed from: s */
    public C18747b mo75178s(ViewGroup viewGroup, int i10) {
        return new d(m90898o(R.layout.item_album, viewGroup));
    }

    @Override // p638t9.AbstractC18746a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo75176g(C18747b c18747b, C14035a c14035a) {
        if (c18747b instanceof d) {
            d dVar = (d) c18747b;
            dVar.f79118I.setText(c14035a.m74025a());
            FileStruct fileStructM74027c = c14035a.m74027c();
            boolean z10 = fileStructM74027c == null || fileStructM74027c.isFile();
            dVar.f79117H.setLayoutParams(new LinearLayout.LayoutParams(180, 180));
            String strM74026b = c14035a.m74026b();
            if (strM74026b == null || strM74026b.isEmpty()) {
                ALog.m63854w("BaseTurboAdapter", "convert: filePath 为空，显示占位 name=" + c14035a.m74025a());
            }
            ComponentCallbacks2C8200b.m43549u(this.f95185w).m43633b().m43612K0(strM74026b).m71602Y(180, 180).m71607c().mo43621a(new C13318i().m71603Z(R.drawable.picture_image_placeholder)).m43608F0(new b(c14035a, strM74026b)).m43603A0(new a(dVar.f79117H, c18747b));
            ImageView imageView = dVar.f79120K;
            if (z10) {
                imageView.setVisibility(0);
                dVar.f79119J.setVisibility(8);
                dVar.f79120K.setOnClickListener(new c(fileStructM74027c));
            } else {
                imageView.setVisibility(4);
                dVar.f79119J.setVisibility(0);
                dVar.f79119J.setText("...");
            }
        }
    }
}
