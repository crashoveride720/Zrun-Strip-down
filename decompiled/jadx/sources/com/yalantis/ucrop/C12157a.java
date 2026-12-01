package com.yalantis.ucrop;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.yalantis.ucrop.model.CutInfo;
import java.io.File;
import java.util.List;
import p310ek.InterfaceC13393b;
import p353gk.C14033b;
import p398ik.C14634a;
import p398ik.C14640g;
import p398ik.C14644k;

/* JADX INFO: renamed from: com.yalantis.ucrop.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12157a extends RecyclerView.AbstractC1126h<d> {

    /* JADX INFO: renamed from: q */
    public final int f69259q = 200;

    /* JADX INFO: renamed from: r */
    public final int f69260r = 220;

    /* JADX INFO: renamed from: s */
    public Context f69261s;

    /* JADX INFO: renamed from: t */
    public List<CutInfo> f69262t;

    /* JADX INFO: renamed from: u */
    public LayoutInflater f69263u;

    /* JADX INFO: renamed from: v */
    public c f69264v;

    /* JADX INFO: renamed from: com.yalantis.ucrop.a$a */
    public class a implements InterfaceC13393b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f69265a;

        public a(d dVar) {
            this.f69265a = dVar;
        }

        @Override // p310ek.InterfaceC13393b
        /* JADX INFO: renamed from: a */
        public void mo66678a(Exception exc) {
            ImageView imageView = this.f69265a.f69269G;
            if (imageView != null) {
                imageView.setImageResource(R$color.ucrop_color_ba3);
            }
        }

        @Override // p310ek.InterfaceC13393b
        /* JADX INFO: renamed from: b */
        public void mo66679b(Bitmap bitmap, C14033b c14033b, String str, String str2) {
            ImageView imageView = this.f69265a.f69269G;
            if (imageView == null || bitmap == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.a$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f69267a;

        public b(d dVar) {
            this.f69267a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C12157a.this.f69264v != null) {
                C12157a.this.f69264v.mo66625a(this.f69267a.getAdapterPosition(), view);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo66625a(int i10, View view);
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.a$d */
    public static class d extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public ImageView f69269G;

        /* JADX INFO: renamed from: H */
        public ImageView f69270H;

        /* JADX INFO: renamed from: I */
        public ImageView f69271I;

        /* JADX INFO: renamed from: J */
        public TextView f69272J;

        public d(View view) {
            super(view);
            this.f69269G = (ImageView) view.findViewById(R$id.iv_photo);
            this.f69271I = (ImageView) view.findViewById(R$id.iv_video);
            this.f69270H = (ImageView) view.findViewById(R$id.iv_dot);
            this.f69272J = (TextView) view.findViewById(R$id.tv_gif);
        }
    }

    public C12157a(Context context, List<CutInfo> list) {
        this.f69263u = LayoutInflater.from(context);
        this.f69261s = context;
        this.f69262t = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i10) {
        CutInfo cutInfo = this.f69262t.get(i10);
        String path = cutInfo != null ? cutInfo.getPath() : "";
        if (cutInfo.isCut()) {
            dVar.f69270H.setVisibility(0);
            dVar.f69270H.setImageResource(R$drawable.ucrop_oval_true);
        } else {
            dVar.f69270H.setVisibility(4);
        }
        if (C14640g.m76228h(cutInfo.getMimeType())) {
            dVar.f69269G.setVisibility(8);
            dVar.f69271I.setVisibility(0);
            dVar.f69271I.setImageResource(R$drawable.ucrop_ic_default_video);
        } else {
            dVar.f69269G.setVisibility(0);
            dVar.f69271I.setVisibility(8);
            Uri uriFromFile = (C14644k.m76240a() || C14640g.m76229i(path)) ? Uri.parse(path) : Uri.fromFile(new File(path));
            dVar.f69272J.setVisibility(C14640g.m76225e(cutInfo.getMimeType()) ? 0 : 8);
            C14634a.m76184d(this.f69261s, uriFromFile, cutInfo.getHttpOutUri(), 200, 220, new a(dVar));
            dVar.itemView.setOnClickListener(new b(dVar));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new d(this.f69263u.inflate(R$layout.ucrop_picture_gf_adapter_edit_list, viewGroup, false));
    }

    /* JADX INFO: renamed from: f */
    public void m66677f(c cVar) {
        this.f69264v = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        List<CutInfo> list = this.f69262t;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
