package com.baidu.navisdk.ugc.eventdetails.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.widget.BNCommonCornerView;
import com.baidu.navisdk.ugc.eventdetails.model.C6497g;
import com.baidu.navisdk.ugc.eventdetails.view.VideoWidget;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6478a extends RecyclerView.AbstractC1126h<RecyclerView.AbstractC1122d0> {

    /* JADX INFO: renamed from: a */
    private final Context f29936a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<C6497g> f29937b;

    /* JADX INFO: renamed from: c */
    private final Context f29938c;

    /* JADX INFO: renamed from: d */
    private final ArrayList<C6497g> f29939d;

    /* JADX INFO: renamed from: e */
    private d f29940e;

    /* JADX INFO: renamed from: f */
    private b f29941f;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo31646a(C6497g c6497g);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.a$c */
    public static final class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private final Context f29942a;

        /* JADX INFO: renamed from: b */
        private final ViewGroup f29943b;

        /* JADX INFO: renamed from: c */
        private final int f29944c;

        /* JADX INFO: renamed from: d */
        private BNCommonCornerView f29945d;

        /* JADX INFO: renamed from: e */
        private VideoWidget f29946e;

        /* JADX INFO: renamed from: f */
        private ImageView f29947f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, ViewGroup viewGroup, int i10) {
            super(viewGroup);
            context.getClass();
            viewGroup.getClass();
            this.f29942a = context;
            this.f29943b = viewGroup;
            this.f29944c = i10;
            View viewFindViewById = this.itemView.findViewById(C4662R.id.multimedia_container);
            viewFindViewById.getClass();
            this.f29945d = (BNCommonCornerView) viewFindViewById;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (i10 == 1) {
                ImageView imageView = new ImageView(context);
                this.f29947f = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.f29945d.addView(this.f29947f);
                ImageView imageView2 = this.f29947f;
                if (imageView2 == null) {
                    return;
                }
                imageView2.setLayoutParams(layoutParams);
                return;
            }
            if (i10 != 2) {
                return;
            }
            VideoWidget videoWidget = new VideoWidget(context);
            this.f29946e = videoWidget;
            this.f29945d.addView(videoWidget);
            VideoWidget videoWidget2 = this.f29946e;
            if (videoWidget2 == null) {
                return;
            }
            videoWidget2.setLayoutParams(layoutParams);
        }

        /* JADX INFO: renamed from: a */
        public final ImageView m31647a() {
            return this.f29947f;
        }

        /* JADX INFO: renamed from: b */
        public final int m31648b() {
            return this.f29944c;
        }

        /* JADX INFO: renamed from: c */
        public final VideoWidget m31649c() {
            return this.f29946e;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo31650a(String str, int i10);
    }

    static {
        new a(null);
    }

    public C6478a(Context context, ArrayList<C6497g> arrayList) {
        context.getClass();
        arrayList.getClass();
        this.f29936a = context;
        this.f29937b = arrayList;
        this.f29938c = context;
        this.f29939d = arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final void m31639a(c cVar, C6497g c6497g) {
        if (c6497g.m32011d() != 1) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcDetailImgAndVideoAdapter", "iamgeholder bind data fail,type is " + c6497g.m32011d());
                return;
            }
            return;
        }
        ImageView imageViewM31647a = cVar.m31647a();
        if (imageViewM31647a != null) {
            imageViewM31647a.setClickable(false);
        }
        ImageLoader.with(this.f29938c).load(c6497g.m32009b()).placeHolder(C4662R.drawable.nsdk_rc_img_default_bg).error(C4662R.drawable.nsdk_rc_img_default_bg).into(cVar.m31647a());
        ImageView imageViewM31647a2 = cVar.m31647a();
        if (imageViewM31647a2 == null) {
            return;
        }
        imageViewM31647a2.setClickable(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f29939d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        return this.f29939d.get(i10).m32011d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(RecyclerView.AbstractC1122d0 abstractC1122d0, final int i10) {
        abstractC1122d0.getClass();
        if (abstractC1122d0 instanceof c) {
            c cVar = (c) abstractC1122d0;
            int iM31648b = cVar.m31648b();
            if (iM31648b == 1) {
                C6497g c6497g = this.f29939d.get(i10);
                c6497g.getClass();
                m31639a(cVar, c6497g);
                ImageView imageViewM31647a = cVar.m31647a();
                if (imageViewM31647a != null) {
                    imageViewM31647a.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ugc.eventdetails.adapter.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C6478a.m31640a(this.f29995a, i10, view);
                        }
                    });
                    return;
                }
                return;
            }
            if (iM31648b != 2) {
                return;
            }
            VideoWidget videoWidgetM31649c = cVar.m31649c();
            if (videoWidgetM31649c != null) {
                videoWidgetM31649c.m32019a(this.f29939d.get(i10).m32009b(), this.f29939d.get(i10).m32008a(), 0);
            }
            VideoWidget videoWidgetM31649c2 = cVar.m31649c();
            if (videoWidgetM31649c2 != null) {
                videoWidgetM31649c2.setFrom(1);
            }
            VideoWidget videoWidgetM31649c3 = cVar.m31649c();
            if (videoWidgetM31649c3 != null) {
                videoWidgetM31649c3.setClickPlayVideoListener(new VideoWidget.InterfaceC6498a() { // from class: com.baidu.navisdk.ugc.eventdetails.adapter.c
                    @Override // com.baidu.navisdk.ugc.eventdetails.view.VideoWidget.InterfaceC6498a
                    /* JADX INFO: renamed from: a */
                    public final void mo31693a(String str, int i11) {
                        C6478a.m31641a(this.f29993a, i10, str, i11);
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public RecyclerView.AbstractC1122d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        View viewInflate = JarUtils.inflate(this.f29938c, C4662R.layout.nsdk_layout_ugc_detail_image_and_video_item, null, false);
        viewInflate.getClass();
        return new c(this.f29938c, (ViewGroup) viewInflate, i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31641a(C6478a c6478a, int i10, String str, int i11) {
        c6478a.getClass();
        d dVar = c6478a.f29940e;
        if (dVar == null) {
            C15526s.m79949m("mVideoClickCallback");
            dVar = null;
        }
        dVar.mo31650a(c6478a.f29939d.get(i10).m32008a(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m31640a(C6478a c6478a, int i10, View view) {
        c6478a.getClass();
        b bVar = c6478a.f29941f;
        if (bVar == null) {
            C15526s.m79949m("mImageClickCallBack");
            bVar = null;
        }
        C6497g c6497g = c6478a.f29939d.get(i10);
        c6497g.getClass();
        bVar.mo31646a(c6497g);
    }

    /* JADX INFO: renamed from: a */
    public final void m31645a(d dVar) {
        dVar.getClass();
        this.f29940e = dVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m31644a(b bVar) {
        bVar.getClass();
        this.f29941f = bVar;
    }
}
