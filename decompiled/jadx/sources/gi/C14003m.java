package gi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import bj.C1608b;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;
import p520oi.C16867a;
import p608ri.InterfaceC18148b;

/* JADX INFO: renamed from: gi.m */
/* JADX INFO: loaded from: classes2.dex */
public class C14003m extends RecyclerView.AbstractC1126h<b> {

    /* JADX INFO: renamed from: q */
    public List<LocalMedia> f77504q;

    /* JADX INFO: renamed from: r */
    public PictureSelectionConfig f77505r;

    /* JADX INFO: renamed from: s */
    public a f77506s;

    /* JADX INFO: renamed from: gi.m$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo73062a(int i10, LocalMedia localMedia, View view);
    }

    /* JADX INFO: renamed from: gi.m$b */
    public static class b extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public ImageView f77507G;

        /* JADX INFO: renamed from: H */
        public ImageView f77508H;

        /* JADX INFO: renamed from: I */
        public View f77509I;

        public b(View view) {
            super(view);
            this.f77507G = (ImageView) view.findViewById(R$id.ivImage);
            this.f77508H = (ImageView) view.findViewById(R$id.ivPlay);
            this.f77509I = view.findViewById(R$id.viewBorder);
            C1608b c1608b = PictureSelectionConfig.uiStyle;
        }
    }

    public C14003m(PictureSelectionConfig pictureSelectionConfig) {
        this.f77505r = pictureSelectionConfig;
    }

    /* JADX INFO: renamed from: c */
    public void m73913c(LocalMedia localMedia) {
        List<LocalMedia> list = this.f77504q;
        if (list != null) {
            list.clear();
            this.f77504q.add(localMedia);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: f */
    public LocalMedia m73914f(int i10) {
        List<LocalMedia> list = this.f77504q;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f77504q.get(i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m73915g() {
        List<LocalMedia> list = this.f77504q;
        return list == null || list.size() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        List<LocalMedia> list = this.f77504q;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m73916h(b bVar, int i10, View view) {
        if (this.f77506s == null || bVar.getAdapterPosition() < 0) {
            return;
        }
        this.f77506s.mo73062a(bVar.getAdapterPosition(), m73914f(i10), view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final b bVar, final int i10) {
        InterfaceC18148b interfaceC18148b;
        LocalMedia localMediaM73914f = m73914f(i10);
        if (localMediaM73914f != null) {
            bVar.f77509I.setVisibility(localMediaM73914f.isChecked() ? 0 : 8);
            if (this.f77505r != null && (interfaceC18148b = PictureSelectionConfig.imageEngine) != null) {
                interfaceC18148b.mo1261c(bVar.itemView.getContext(), localMediaM73914f.getPath(), bVar.f77507G);
            }
            bVar.f77508H.setVisibility(C16867a.m84266j(localMediaM73914f.getMimeType()) ? 0 : 8);
            bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: gi.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77501a.m73916h(bVar, i10, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.picture_wechat_preview_gallery, viewGroup, false));
    }

    /* JADX INFO: renamed from: k */
    public void m73919k(LocalMedia localMedia) {
        List<LocalMedia> list = this.f77504q;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f77504q.remove(localMedia);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: l */
    public void m73920l(a aVar) {
        this.f77506s = aVar;
    }

    /* JADX INFO: renamed from: m */
    public void m73921m(List<LocalMedia> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f77504q = list;
        notifyDataSetChanged();
    }
}
