package com.baidu.navisdk.ugc.eventdetails.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter;
import com.baidu.navisdk.ugc.eventdetails.control.C6482a;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.eventdetails.view.BNRCEventDetailLabelsView;
import com.baidu.navisdk.ugc.eventdetails.view.VideoWidget;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6479b extends PtrrvBaseAdapter<e> {

    /* JADX INFO: renamed from: a */
    private Context f29948a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C6495e.a> f29949b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C6495e.a> f29950c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C6495e.a> f29951d;

    /* JADX INFO: renamed from: e */
    private j f29952e;

    /* JADX INFO: renamed from: f */
    private i f29953f;

    /* JADX INFO: renamed from: g */
    private boolean f29954g;

    /* JADX INFO: renamed from: h */
    private View f29955h;

    /* JADX INFO: renamed from: i */
    private int f29956i;

    /* JADX INFO: renamed from: j */
    private h f29957j;

    /* JADX INFO: renamed from: k */
    private C6495e.a f29958k;

    /* JADX INFO: renamed from: l */
    private f f29959l;

    /* JADX INFO: renamed from: m */
    private VideoWidget.InterfaceC6498a f29960m;

    /* JADX INFO: renamed from: n */
    private boolean f29961n;

    /* JADX INFO: renamed from: o */
    private C6482a f29962o;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6479b.this.f29961n) {
                return;
            }
            boolean zM38033a = C7259d0.m38033a(C4665a.m20958c().m20959a());
            C6479b c6479b = C6479b.this;
            if (!zM38033a) {
                TipTool.onCreateToastDialog(c6479b.f29948a, JarUtils.getResources().getString(C4662R.string.ugc_network_unconnected));
            } else {
                if (c6479b.f29962o.m31767c()) {
                    return;
                }
                C6479b.this.f29961n = true;
                C6479b.this.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6495e.a f29964a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ h f29965b;

        public b(C6495e.a aVar, h hVar) {
            this.f29964a = aVar;
            this.f29965b = hVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6479b.this.m31656a(this.f29964a, this.f29965b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6495e.a f29967a;

        public c(C6495e.a aVar) {
            this.f29967a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = (String) view.getTag();
            if (C6479b.this.f29952e != null) {
                C6479b.this.f29952e.mo31688a(true, str, this.f29967a.f30179f);
            }
            C7411b.m39083r().m39087a("3.u.2.4", C6479b.this.f29962o.m31781m() + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$d */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29969a;

        static {
            int[] iArr = new int[i.values().length];
            f29969a = iArr;
            try {
                iArr[i.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29969a[i.LOADED_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29969a[i.LOADED_NO_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29969a[i.LOADED_HAS_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29969a[i.INVALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$e */
    public class e extends RecyclerView.AbstractC1122d0 {
        public e(C6479b c6479b, View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo31674a(C6495e.a aVar);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$g */
    public class g extends e {

        /* JADX INFO: renamed from: a */
        private TextView f29970a;

        public g(C6479b c6479b, View view) {
            super(c6479b, view);
            this.f29970a = (TextView) view.findViewById(C4662R.id.ugc_event_details_comment_num);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$h */
    public class h extends e {

        /* JADX INFO: renamed from: a */
        private TextView f29971a;

        /* JADX INFO: renamed from: b */
        private ImageView f29972b;

        /* JADX INFO: renamed from: c */
        private TextView f29973c;

        /* JADX INFO: renamed from: d */
        private TextView f29974d;

        /* JADX INFO: renamed from: e */
        private ImageView f29975e;

        /* JADX INFO: renamed from: f */
        private TextView f29976f;

        /* JADX INFO: renamed from: g */
        private View f29977g;

        /* JADX INFO: renamed from: h */
        private ImageView f29978h;

        /* JADX INFO: renamed from: i */
        private BNRCEventDetailLabelsView f29979i;

        /* JADX INFO: renamed from: j */
        private View f29980j;

        /* JADX INFO: renamed from: k */
        private TextView f29981k;

        /* JADX INFO: renamed from: l */
        private VideoWidget f29982l;

        public h(C6479b c6479b, View view) {
            super(c6479b, view);
            this.f29971a = (TextView) view.findViewById(C4662R.id.tv_reporter);
            this.f29972b = (ImageView) view.findViewById(C4662R.id.iv_ugc_detail_comment_user_level);
            this.f29973c = (TextView) view.findViewById(C4662R.id.tv_time_stamp);
            this.f29974d = (TextView) view.findViewById(C4662R.id.tv_ugc_detail_comment_label);
            this.f29975e = (ImageView) view.findViewById(C4662R.id.iv_ugc_comment_useful);
            this.f29976f = (TextView) view.findViewById(C4662R.id.tv_ugc_comment_useful_num);
            this.f29977g = view.findViewById(C4662R.id.ugc_comment_feedback_layout);
            this.f29978h = (ImageView) view.findViewById(C4662R.id.img_thumbnail);
            this.f29979i = (BNRCEventDetailLabelsView) view.findViewById(C4662R.id.ugc_detail_comment_labels_view);
            this.f29980j = view.findViewById(C4662R.id.label_divider);
            this.f29981k = (TextView) view.findViewById(C4662R.id.tv_event_description);
            VideoWidget videoWidget = (VideoWidget) view.findViewById(C4662R.id.ugc_event_comment_video_layout);
            this.f29982l = videoWidget;
            if (videoWidget != null) {
                videoWidget.setFrom(2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$i */
    public enum i {
        INVALID,
        LOADING,
        LOADED_NO_DATA,
        LOADED_HAS_DATA,
        LOADED_FAILED
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo31688a(boolean z10, String str, boolean z11);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$k */
    public class k extends e {

        /* JADX INFO: renamed from: a */
        private ViewGroup f29989a;

        /* JADX INFO: renamed from: b */
        private View f29990b;

        public k(C6479b c6479b, View view) {
            super(c6479b, view);
            this.f29989a = (ViewGroup) view.findViewById(C4662R.id.comments_loading_container);
            this.f29990b = view.findViewById(C4662R.id.no_comments_prompt);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.adapter.b$l */
    public class l extends e {

        /* JADX INFO: renamed from: a */
        private TextView f29991a;

        /* JADX INFO: renamed from: b */
        private LinearLayout f29992b;

        public l(C6479b c6479b, View view) {
            super(c6479b, view);
            this.f29991a = (TextView) view.findViewById(C4662R.id.tv_ugc_detail_new_comment_num);
            this.f29992b = (LinearLayout) view.findViewById(C4662R.id.layout_ugc_detail_new_comment_loading);
        }
    }

    public C6479b(Context context, C6482a c6482a) {
        super(context);
        this.f29953f = i.INVALID;
        this.f29954g = false;
        this.f29961n = false;
        this.f29948a = context;
        this.f29962o = c6482a;
    }

    /* JADX INFO: renamed from: a */
    private void m31652a(h hVar, int i10) {
        hVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        C6495e.a item = getItem(i10 - 4);
        if (item != null) {
            TextView textView = hVar.f29971a;
            String str = item.f30176c;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            int i11 = item.f30177d;
            if (i11 == 1) {
                hVar.f29972b.setVisibility(0);
                hVar.f29972b.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_ugc_detail_user_level_1));
            } else if (i11 != 2) {
                hVar.f29972b.setVisibility(8);
            } else {
                hVar.f29972b.setVisibility(0);
                hVar.f29972b.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_ugc_detail_user_level_2));
            }
            TextView textView2 = hVar.f29973c;
            String str3 = item.f30174a;
            if (str3 == null) {
                str3 = "";
            }
            textView2.setText(str3);
            int i12 = item.f30191r;
            if (i12 == 2) {
                hVar.f29974d.setVisibility(0);
                hVar.f29974d.setBackgroundResource(C4662R.drawable.nsdk_ugc_event_detailes_comment_label_bg_premium);
                hVar.f29974d.setText(C4662R.string.nsdk_string_ugc_premium_comment);
            } else if (i12 == 1) {
                hVar.f29974d.setVisibility(0);
                hVar.f29974d.setBackgroundResource(C4662R.drawable.nsdk_ugc_event_detailes_comment_label_bg_top);
                hVar.f29974d.setText(C4662R.string.nsdk_string_ugc_top_comment);
            } else {
                hVar.f29974d.setVisibility(8);
            }
            hVar.f29975e.setImageDrawable(item.f30188o ? C7080b.m37806f(C4662R.drawable.nsdk_ugc_comment_useful_selected) : C7080b.m37806f(C4662R.drawable.nsdk_ugc_useful_normal));
            if (item.f30185l > 0) {
                str2 = "" + item.f30185l;
            }
            hVar.f29976f.setText(str2);
            hVar.f29977g.setOnClickListener(new b(item, hVar));
            boolean zM32015a = hVar.f29979i.m32015a(item.f30181h);
            if (TextUtils.isEmpty(item.f30178e)) {
                hVar.f29978h.setVisibility(8);
            } else {
                hVar.f29978h.setVisibility(0);
                hVar.f29978h.setTag(item.f30178e);
                hVar.f29978h.setOnClickListener(new c(item));
                hVar.f29978h.setClickable(false);
                m31659b(item, hVar);
            }
            if (TextUtils.isEmpty(item.f30180g)) {
                hVar.f29980j.setVisibility(8);
                hVar.f29981k.setVisibility(8);
            } else {
                if (zM32015a) {
                    hVar.f29980j.setVisibility(0);
                } else {
                    hVar.f29980j.setVisibility(8);
                }
                hVar.f29981k.setVisibility(0);
                hVar.f29981k.setText(item.f30180g);
            }
            hVar.itemView.setTag(item);
            C6495e.b bVar = item.f30189p;
            if (bVar == null || !bVar.m31997d()) {
                hVar.f29982l.setClickPlayVideoListener(null);
                hVar.f29982l.m32018a();
            } else {
                hVar.f29982l.setClickPlayVideoListener(this.f29960m);
                VideoWidget videoWidget = hVar.f29982l;
                C6495e.b bVar2 = item.f30189p;
                videoWidget.m32019a(bVar2.f30193b, bVar2.f30192a, bVar2.f30194c);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m31658b(l lVar) {
        lVar.f29991a.setVisibility(8);
        lVar.f29992b.setVisibility(0);
        View viewM31763b = this.f29962o.m31763b(1);
        if (viewM31763b != null) {
            if (viewM31763b.getParent() != null && (viewM31763b.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewM31763b.getParent()).removeView(viewM31763b);
            }
            int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp);
            lVar.f29992b.addView(viewM31763b, 0, new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter
    public C6495e.a getItem(int i10) {
        ArrayList<C6495e.a> arrayList = this.f29950c;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList<C6495e.a> arrayList2 = this.f29951d;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "ugc details adapter getitem positon: " + i10 + ", topSize:" + size + ", goodSize:" + size2);
        }
        if (i10 < size2 && i10 >= 0) {
            return this.f29951d.get(i10);
        }
        int i11 = i10 - size2;
        if (i11 < size && i11 >= 0) {
            return this.f29950c.get(i11);
        }
        int i12 = i11 - size;
        ArrayList<C6495e.a> arrayList3 = this.f29949b;
        if (arrayList3 == null) {
            return null;
        }
        return arrayList3.get(i12);
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        ArrayList<C6495e.a> arrayList = this.f29949b;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList<C6495e.a> arrayList2 = this.f29950c;
        if (arrayList2 != null) {
            size += arrayList2.size();
        }
        ArrayList<C6495e.a> arrayList3 = this.f29951d;
        if (arrayList3 != null) {
            size += arrayList3.size();
        }
        return size + 5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 2;
        }
        if (i10 == 3) {
            return 3;
        }
        return i10 == getItemCount() - 1 ? 5 : 4;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public e onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            return new e(this, this.f29955h);
        }
        if (i10 == 1) {
            return new l(this, JarUtils.inflate(this.f29948a, C4662R.layout.nsdk_layout_ugc_detail_new_comment_num, null));
        }
        if (i10 == 2) {
            return new k(this, JarUtils.inflate(this.f29948a, C4662R.layout.nsdk_layout_ugc_detail_loading_container, null));
        }
        if (i10 == 3) {
            return new g(this, JarUtils.inflate(this.f29948a, C4662R.layout.nsdk_layout_ugc_detail_comments_header, null));
        }
        Context context = this.f29948a;
        return i10 != 5 ? new h(this, JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_detail_comment_item, null)) : new e(this, JarUtils.inflate(context, C4662R.layout.ugc_comments_ptr_footer_no_more_data, null));
    }

    /* JADX INFO: renamed from: b */
    public void m31673b(boolean z10) {
        this.f29954g = z10;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "setShowNoMoreCommentsFooter: showNoMoreCommentsFooter --> " + z10);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m31659b(C6495e.a aVar, h hVar) {
        ImageLoader.with(this.f29948a).load(aVar.f30178e).error(C4662R.drawable.nsdk_rc_img_default_bg).into(hVar.f29978h);
        if (hVar.f29978h != null) {
            hVar.f29978h.setClickable(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31671a(ArrayList<C6495e.a> arrayList, ArrayList<C6495e.a> arrayList2, ArrayList<C6495e.a> arrayList3) {
        if (arrayList != null) {
            this.f29949b = arrayList;
        }
        this.f29950c = arrayList2;
        this.f29951d = arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public void m31668a(i iVar) {
        this.f29953f = iVar;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "setCommentsLoadingState: commentsLoadingState --> " + iVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31669a(j jVar) {
        this.f29952e = jVar;
    }

    /* JADX INFO: renamed from: a */
    public void m31665a(View view) {
        this.f29955h = view;
    }

    /* JADX INFO: renamed from: a */
    public void m31664a(int i10) {
        this.f29956i = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m31667a(f fVar) {
        this.f29959l = fVar;
    }

    /* JADX INFO: renamed from: a */
    public void m31670a(VideoWidget.InterfaceC6498a interfaceC6498a) {
        this.f29960m = interfaceC6498a;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 1) {
            m31654a((l) eVar);
            return;
        }
        if (itemViewType == 2) {
            m31653a((k) eVar);
            return;
        }
        if (itemViewType == 3) {
            if (this.f29953f == i.LOADED_HAS_DATA) {
                g gVar = (g) eVar;
                gVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_ugc_details_comment_heard_title_height)));
                gVar.itemView.setVisibility(0);
                gVar.f29970a.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_user_comment_num, Integer.valueOf(this.f29962o.m31779k().m31929d())));
                return;
            }
            eVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, 1));
            eVar.itemView.setVisibility(8);
            return;
        }
        if (itemViewType == 4) {
            m31652a((h) eVar, i10);
            return;
        }
        if (itemViewType != 5) {
            return;
        }
        if (this.f29954g) {
            eVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            eVar.itemView.findViewById(C4662R.id.no_more_comments_container).setVisibility(0);
            eVar.itemView.findViewById(C4662R.id.no_more_comments).setVisibility(0);
        } else {
            eVar.itemView.findViewById(C4662R.id.no_more_comments_container).setVisibility(8);
            eVar.itemView.findViewById(C4662R.id.no_more_comments).setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31654a(l lVar) {
        lVar.itemView.setMinimumHeight(ScreenUtil.getInstance().dip2px(8));
        lVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        if (this.f29961n) {
            m31658b(lVar);
            return;
        }
        lVar.f29992b.setVisibility(8);
        int i10 = this.f29962o.m31779k().f30109R;
        if (i10 > 0) {
            lVar.f29991a.setVisibility(0);
            lVar.f29991a.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_detail_new_comment_num, Integer.valueOf(i10)));
            lVar.f29991a.setOnClickListener(new a());
            return;
        }
        lVar.f29991a.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public void m31663a() {
        this.f29961n = false;
    }

    /* JADX INFO: renamed from: a */
    private void m31653a(k kVar) {
        View viewM31763b;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_EventDetails", "handlerLoadState commentsLoadingState: " + this.f29953f);
        }
        int i10 = d.f29969a[this.f29953f.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                kVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                kVar.f29989a.setVisibility(8);
                kVar.f29990b.setVisibility(8);
                return;
            } else {
                int i11 = this.f29956i;
                kVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, i11 > 0 ? i11 : -2));
                kVar.f29989a.setVisibility(8);
                kVar.f29990b.setVisibility(0);
                return;
            }
        }
        int i12 = this.f29956i;
        kVar.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, i12 > 0 ? i12 : -2));
        kVar.f29989a.setVisibility(0);
        kVar.f29990b.setVisibility(8);
        kVar.f29989a.removeAllViews();
        i iVar = this.f29953f;
        i iVar2 = i.LOADED_FAILED;
        C6482a c6482a = this.f29962o;
        if (iVar == iVar2) {
            viewM31763b = c6482a.m31763b(3);
        } else {
            viewM31763b = c6482a.m31763b(1);
        }
        if (viewM31763b != null) {
            if (viewM31763b.getParent() != null && (viewM31763b.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewM31763b.getParent()).removeView(viewM31763b);
            }
            kVar.f29989a.addView(viewM31763b, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31656a(C6495e.a aVar, h hVar) {
        if (!C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            TipTool.onCreateToastDialog(this.f29948a, JarUtils.getResources().getString(C4662R.string.ugc_network_unconnected));
            return;
        }
        if (this.f29957j != null) {
            return;
        }
        if (aVar.f30188o) {
            TipTool.onCreateToastDialog(this.f29948a, JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_evaluated));
            return;
        }
        this.f29957j = hVar;
        this.f29958k = aVar;
        if (aVar.f30190q) {
            m31672a(true);
            return;
        }
        f fVar = this.f29959l;
        if (fVar != null) {
            fVar.mo31674a(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31672a(boolean z10) {
        Drawable drawableM37806f;
        if (z10) {
            C6495e.a aVar = this.f29958k;
            if (aVar != null) {
                aVar.f30188o = true;
                aVar.f30185l++;
            }
            h hVar = this.f29957j;
            if (hVar != null) {
                Object tag = hVar.itemView.getTag();
                if ((tag instanceof C6495e.a) && tag.equals(this.f29958k)) {
                    ImageView imageView = this.f29957j.f29975e;
                    if (this.f29958k.f30188o) {
                        drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_ugc_comment_useful_selected);
                    } else {
                        drawableM37806f = C7080b.m37806f(C4662R.drawable.nsdk_ugc_useful_normal);
                    }
                    imageView.setImageDrawable(drawableM37806f);
                    String str = "";
                    if (this.f29958k.f30185l > 0) {
                        str = "" + this.f29958k.f30185l;
                    }
                    this.f29957j.f29976f.setText(str);
                }
            }
        }
        this.f29957j = null;
        this.f29958k = null;
    }
}
