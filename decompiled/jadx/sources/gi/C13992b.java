package gi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bj.C1608b;
import com.luck.picture.lib.R$attr;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.yalantis.ucrop.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13117c;
import java.util.ArrayList;
import java.util.List;
import p520oi.C16867a;
import p608ri.InterfaceC18148b;
import vi.InterfaceC19516a;

/* JADX INFO: renamed from: gi.b */
/* JADX INFO: loaded from: classes2.dex */
public class C13992b extends RecyclerView.AbstractC1126h<a> {

    /* JADX INFO: renamed from: q */
    public List<LocalMediaFolder> f77460q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public int f77461r;

    /* JADX INFO: renamed from: s */
    public InterfaceC19516a f77462s;

    /* JADX INFO: renamed from: gi.b$a */
    public static class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public ImageView f77463G;

        /* JADX INFO: renamed from: H */
        public TextView f77464H;

        /* JADX INFO: renamed from: I */
        public TextView f77465I;

        public a(View view) {
            super(view);
            this.f77463G = (ImageView) view.findViewById(R$id.first_image);
            this.f77464H = (TextView) view.findViewById(R$id.tv_folder_name);
            this.f77465I = (TextView) view.findViewById(R$id.tv_sign);
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            this.f77465I.setBackground(C13117c.m70493d(view.getContext(), R$attr.picture_folder_checked_dot, R$drawable.picture_orange_oval));
            int iM70491b = C13117c.m70491b(view.getContext(), R$attr.picture_folder_textColor);
            if (iM70491b != 0) {
                this.f77464H.setTextColor(iM70491b);
            }
            float fM70494e = C13117c.m70494e(view.getContext(), R$attr.picture_folder_textSize);
            if (fM70494e > LlmConfig.TEMPERATURE_MIN) {
                this.f77464H.setTextSize(0, fM70494e);
            }
        }
    }

    public C13992b(PictureSelectionConfig pictureSelectionConfig) {
        this.f77461r = pictureSelectionConfig.chooseMode;
    }

    /* JADX INFO: renamed from: c */
    public void m73863c(List<LocalMediaFolder> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f77460q = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: f */
    public List<LocalMediaFolder> m73864f() {
        List<LocalMediaFolder> list = this.f77460q;
        return list == null ? new ArrayList() : list;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m73865g(LocalMediaFolder localMediaFolder, int i10, View view) {
        if (this.f77462s != null) {
            int size = this.f77460q.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f77460q.get(i11).setChecked(false);
            }
            localMediaFolder.setChecked(true);
            notifyDataSetChanged();
            this.f77462s.mo63429k(i10, localMediaFolder.isCameraFolder(), localMediaFolder.getBucketId(), localMediaFolder.getName(), localMediaFolder.getData());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f77460q.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, final int i10) {
        final LocalMediaFolder localMediaFolder = this.f77460q.get(i10);
        String name = localMediaFolder.getName();
        int imageNum = localMediaFolder.getImageNum();
        String firstImagePath = localMediaFolder.getFirstImagePath();
        boolean zIsChecked = localMediaFolder.isChecked();
        aVar.f77465I.setVisibility(localMediaFolder.getCheckedNum() > 0 ? 0 : 4);
        aVar.itemView.setSelected(zIsChecked);
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        if (this.f77461r == C16867a.m84271o()) {
            aVar.f77463G.setImageResource(R$drawable.picture_audio_placeholder);
        } else {
            InterfaceC18148b interfaceC18148b = PictureSelectionConfig.imageEngine;
            if (interfaceC18148b != null) {
                interfaceC18148b.mo1260b(aVar.itemView.getContext(), firstImagePath, aVar.f77463G);
            }
        }
        Context context = aVar.itemView.getContext();
        if (localMediaFolder.getOfAllType() != -1) {
            name = localMediaFolder.getOfAllType() == C16867a.m84271o() ? context.getString(R$string.picture_all_audio) : context.getString(R$string.picture_camera_roll);
        }
        aVar.f77464H.setText(context.getString(R$string.picture_camera_roll_num, name, Integer.valueOf(imageNum)));
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: gi.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77457a.m73865g(localMediaFolder, i10, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.picture_album_folder_item, viewGroup, false));
    }

    /* JADX INFO: renamed from: j */
    public void m73868j(int i10) {
        this.f77461r = i10;
    }

    /* JADX INFO: renamed from: k */
    public void m73869k(InterfaceC19516a interfaceC19516a) {
        this.f77462s = interfaceC19516a;
    }
}
