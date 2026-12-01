package gi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bj.C1608b;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$attr;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.yalantis.ucrop.R$string;
import dj.C13116b;
import dj.C13117c;
import dj.C13119e;
import dj.C13122h;
import dj.C13127m;
import dj.C13128n;
import dj.C13130p;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p402j1.C14715a;
import p520oi.C16867a;
import p582qi.DialogC17700b;
import p608ri.InterfaceC18148b;
import vi.InterfaceC19522g;

/* JADX INFO: renamed from: gi.g */
/* JADX INFO: loaded from: classes2.dex */
public class C13997g extends RecyclerView.AbstractC1126h<RecyclerView.AbstractC1122d0> {

    /* JADX INFO: renamed from: q */
    public Context f77477q;

    /* JADX INFO: renamed from: r */
    public boolean f77478r;

    /* JADX INFO: renamed from: s */
    public InterfaceC19522g f77479s;

    /* JADX INFO: renamed from: t */
    public List<LocalMedia> f77480t = new ArrayList();

    /* JADX INFO: renamed from: u */
    public List<LocalMedia> f77481u = new ArrayList();

    /* JADX INFO: renamed from: v */
    public PictureSelectionConfig f77482v;

    /* JADX INFO: renamed from: gi.g$a */
    public class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public TextView f77483G;

        public a(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R$id.tvCamera);
            this.f77483G = textView;
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            textView.setText(C13997g.this.f77482v.chooseMode == C16867a.m84271o() ? C13997g.this.f77477q.getString(R$string.picture_tape) : C13997g.this.f77477q.getString(R$string.picture_take_picture));
        }
    }

    /* JADX INFO: renamed from: gi.g$b */
    public static class b extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public ImageView f77485G;

        /* JADX INFO: renamed from: H */
        public TextView f77486H;

        /* JADX INFO: renamed from: I */
        public TextView f77487I;

        /* JADX INFO: renamed from: J */
        public TextView f77488J;

        /* JADX INFO: renamed from: K */
        public TextView f77489K;

        /* JADX INFO: renamed from: L */
        public View f77490L;

        /* JADX INFO: renamed from: M */
        public View f77491M;

        public b(View view) {
            super(view);
            this.f77490L = view;
            this.f77485G = (ImageView) view.findViewById(R$id.ivPicture);
            this.f77486H = (TextView) view.findViewById(R$id.tvCheck);
            this.f77491M = view.findViewById(R$id.btnCheck);
            this.f77487I = (TextView) view.findViewById(R$id.tv_duration);
            this.f77488J = (TextView) view.findViewById(R$id.tv_isGif);
            this.f77489K = (TextView) view.findViewById(R$id.tv_long_chart);
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            this.f77486H.setBackground(C13117c.m70493d(view.getContext(), R$attr.picture_checked_style, R$drawable.picture_checkbox_selector));
        }
    }

    public C13997g(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.f77477q = context;
        this.f77482v = pictureSelectionConfig;
        this.f77478r = pictureSelectionConfig.isCamera;
    }

    /* JADX INFO: renamed from: A */
    public void m73876A(InterfaceC19522g interfaceC19522g) {
        this.f77479s = interfaceC19522g;
    }

    /* JADX INFO: renamed from: B */
    public void m73877B(boolean z10) {
        this.f77478r = z10;
    }

    /* JADX INFO: renamed from: C */
    public final void m73878C(String str) {
        final DialogC17700b dialogC17700b = new DialogC17700b(this.f77477q, R$layout.picture_prompt_dialog);
        TextView textView = (TextView) dialogC17700b.findViewById(R$id.btnOk);
        ((TextView) dialogC17700b.findViewById(R$id.tv_content)).setText(str);
        textView.setOnClickListener(new View.OnClickListener() { // from class: gi.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogC17700b.dismiss();
            }
        });
        dialogC17700b.show();
    }

    /* JADX INFO: renamed from: D */
    public final void m73879D() {
        List<LocalMedia> list = this.f77481u;
        if (list == null || list.size() <= 0) {
            return;
        }
        notifyItemChanged(this.f77481u.get(0).position);
        this.f77481u.clear();
    }

    /* JADX INFO: renamed from: E */
    public final void m73880E() {
        if (this.f77482v.checkNumMode) {
            int size = this.f77481u.size();
            int i10 = 0;
            while (i10 < size) {
                LocalMedia localMedia = this.f77481u.get(i10);
                i10++;
                localMedia.setNum(i10);
                notifyItemChanged(localMedia.position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        boolean z10 = this.f77478r;
        List<LocalMedia> list = this.f77480t;
        return z10 ? list.size() + 1 : list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        return (this.f77478r && i10 == 0) ? 1 : 2;
    }

    /* JADX INFO: renamed from: i */
    public void m73881i(List<LocalMedia> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f77480t = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: j */
    public void m73882j(List<LocalMedia> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(list.get(i10));
        }
        this.f77481u = arrayList;
        if (this.f77482v.isSingleDirectReturn) {
            return;
        }
        m73880E();
        InterfaceC19522g interfaceC19522g = this.f77479s;
        if (interfaceC19522g != null) {
            interfaceC19522g.mo63422f(this.f77481u);
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0332  */
    @SuppressLint({"StringFormatMatches"})
    /* JADX INFO: renamed from: k */
    public final void m73883k(b bVar, LocalMedia localMedia) throws Throwable {
        PictureSelectionConfig pictureSelectionConfig;
        int i10;
        boolean zIsSelected = bVar.f77486H.isSelected();
        int size = this.f77481u.size();
        boolean z10 = false;
        String mimeType = size > 0 ? this.f77481u.get(0).getMimeType() : "";
        if (this.f77482v.isWithVideoImage) {
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                if (C16867a.m84266j(this.f77481u.get(i12).getMimeType())) {
                    i11++;
                }
            }
            boolean zM84266j = C16867a.m84266j(localMedia.getMimeType());
            PictureSelectionConfig pictureSelectionConfig2 = this.f77482v;
            if (zM84266j) {
                int i13 = pictureSelectionConfig2.maxVideoSelectNum;
                if (i13 <= 0) {
                    m73878C(this.f77477q.getString(R$string.picture_rule));
                    return;
                }
                int i14 = pictureSelectionConfig2.maxSelectNum;
                if (size >= i14 && !zIsSelected) {
                    m73878C(this.f77477q.getString(R$string.picture_message_max_num, Integer.valueOf(i14)));
                    return;
                }
                if (i11 >= i13 && !zIsSelected) {
                    m73878C(C13127m.m70569b(this.f77477q, localMedia.getMimeType(), this.f77482v.maxVideoSelectNum));
                    return;
                }
                if (!zIsSelected && pictureSelectionConfig2.videoMinSecond > 0) {
                    long duration = localMedia.getDuration();
                    int i15 = this.f77482v.videoMinSecond;
                    if (duration < i15) {
                        m73878C(this.f77477q.getString(R$string.picture_choose_min_seconds, Integer.valueOf(i15 / 1000)));
                        return;
                    }
                }
                if (!zIsSelected && this.f77482v.videoMaxSecond > 0) {
                    long duration2 = localMedia.getDuration();
                    int i16 = this.f77482v.videoMaxSecond;
                    if (duration2 > i16) {
                        m73878C(this.f77477q.getString(R$string.picture_choose_max_seconds, Integer.valueOf(i16 / 1000)));
                        return;
                    }
                }
            } else {
                int i17 = pictureSelectionConfig2.maxSelectNum;
                if (size >= i17 && !zIsSelected) {
                    m73878C(this.f77477q.getString(R$string.picture_message_max_num, Integer.valueOf(i17)));
                    return;
                }
            }
        } else {
            if (!TextUtils.isEmpty(mimeType) && !C16867a.m84268l(mimeType, localMedia.getMimeType())) {
                m73878C(this.f77477q.getString(R$string.picture_rule));
                return;
            }
            if (!C16867a.m84266j(mimeType) || (i10 = (pictureSelectionConfig = this.f77482v).maxVideoSelectNum) <= 0) {
                int i18 = this.f77482v.maxSelectNum;
                if (size >= i18 && !zIsSelected) {
                    m73878C(C13127m.m70569b(this.f77477q, mimeType, i18));
                    return;
                }
                if (C16867a.m84266j(localMedia.getMimeType())) {
                    if (!zIsSelected && this.f77482v.videoMinSecond > 0) {
                        long duration3 = localMedia.getDuration();
                        int i19 = this.f77482v.videoMinSecond;
                        if (duration3 < i19) {
                            m73878C(this.f77477q.getString(R$string.picture_choose_min_seconds, Integer.valueOf(i19 / 1000)));
                            return;
                        }
                    }
                    if (!zIsSelected && this.f77482v.videoMaxSecond > 0) {
                        long duration4 = localMedia.getDuration();
                        int i20 = this.f77482v.videoMaxSecond;
                        if (duration4 > i20) {
                            m73878C(this.f77477q.getString(R$string.picture_choose_max_seconds, Integer.valueOf(i20 / 1000)));
                            return;
                        }
                    }
                }
            } else {
                if (size >= i10 && !zIsSelected) {
                    m73878C(C13127m.m70569b(this.f77477q, mimeType, i10));
                    return;
                }
                if (!zIsSelected && pictureSelectionConfig.videoMinSecond > 0) {
                    long duration5 = localMedia.getDuration();
                    int i21 = this.f77482v.videoMinSecond;
                    if (duration5 < i21) {
                        m73878C(this.f77477q.getString(R$string.picture_choose_min_seconds, Integer.valueOf(i21 / 1000)));
                        return;
                    }
                }
                if (!zIsSelected && this.f77482v.videoMaxSecond > 0) {
                    long duration6 = localMedia.getDuration();
                    int i22 = this.f77482v.videoMaxSecond;
                    if (duration6 > i22) {
                        m73878C(this.f77477q.getString(R$string.picture_choose_max_seconds, Integer.valueOf(i22 / 1000)));
                        return;
                    }
                }
            }
        }
        if (zIsSelected) {
            for (int i23 = 0; i23 < size; i23++) {
                LocalMedia localMedia2 = this.f77481u.get(i23);
                if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath()) && (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId())) {
                    this.f77481u.remove(localMedia2);
                    m73880E();
                    C13116b.m70487a(bVar.f77485G, this.f77482v.zoomAnim);
                    break;
                }
            }
        } else {
            if (this.f77482v.selectionMode == 1) {
                m73879D();
            }
            if (localMedia.getWidth() == 0 || localMedia.getHeight() == 0) {
                localMedia.setOrientation(-1);
                if (C16867a.m84261e(localMedia.getPath())) {
                    if (C16867a.m84266j(localMedia.getMimeType())) {
                        C13122h.m70521p(this.f77477q, Uri.parse(localMedia.getPath()), localMedia);
                    } else if (C16867a.m84265i(localMedia.getMimeType())) {
                        int[] iArrM70514i = C13122h.m70514i(this.f77477q, Uri.parse(localMedia.getPath()));
                        localMedia.setWidth(iArrM70514i[0]);
                        localMedia.setHeight(iArrM70514i[1]);
                    }
                } else if (C16867a.m84266j(localMedia.getMimeType())) {
                    int[] iArrM70522q = C13122h.m70522q(localMedia.getPath());
                    localMedia.setWidth(iArrM70522q[0]);
                    localMedia.setHeight(iArrM70522q[1]);
                } else if (C16867a.m84265i(localMedia.getMimeType())) {
                    int[] iArrM70515j = C13122h.m70515j(localMedia.getPath());
                    localMedia.setWidth(iArrM70515j[0]);
                    localMedia.setHeight(iArrM70515j[1]);
                }
            }
            this.f77481u.add(localMedia);
            localMedia.setNum(this.f77481u.size());
            C13130p.m70582a().m70585d();
            C13116b.m70489c(bVar.f77485G, this.f77482v.zoomAnim);
            bVar.f77486H.startAnimation(AnimationUtils.loadAnimation(this.f77477q, R$anim.picture_anim_modal_in));
        }
        PictureSelectionConfig pictureSelectionConfig3 = this.f77482v;
        if (pictureSelectionConfig3.isMaxSelectEnabledMask) {
            int i24 = pictureSelectionConfig3.chooseMode;
            int iM84270n = C16867a.m84270n();
            PictureSelectionConfig pictureSelectionConfig4 = this.f77482v;
            if (i24 == iM84270n) {
                if (!pictureSelectionConfig4.isWithVideoImage || pictureSelectionConfig4.maxVideoSelectNum <= 0) {
                    if (!zIsSelected && m73889q() == 1) {
                        z10 = true;
                    }
                    if (zIsSelected && m73889q() == 0) {
                        z10 = true;
                    }
                } else {
                    z10 = m73889q() >= this.f77482v.maxSelectNum;
                    if (zIsSelected && m73889q() == this.f77482v.maxSelectNum - 1) {
                        z10 = true;
                    }
                }
            } else if (pictureSelectionConfig4.chooseMode != C16867a.m84275s() || this.f77482v.maxVideoSelectNum <= 0) {
                if (!zIsSelected && m73889q() == this.f77482v.maxSelectNum) {
                    z10 = true;
                }
                if (zIsSelected && m73889q() == this.f77482v.maxSelectNum - 1) {
                    z10 = true;
                }
            } else {
                if (!zIsSelected && m73889q() == this.f77482v.maxVideoSelectNum) {
                    z10 = true;
                }
                if (zIsSelected && m73889q() == this.f77482v.maxVideoSelectNum - 1) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            notifyDataSetChanged();
        } else {
            notifyItemChanged(bVar.getAdapterPosition());
        }
        m73898z(bVar, !zIsSelected);
        InterfaceC19522g interfaceC19522g = this.f77479s;
        if (interfaceC19522g != null) {
            interfaceC19522g.mo63422f(this.f77481u);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m73884l() {
        if (m73890r() > 0) {
            this.f77480t.clear();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m73885m(b bVar, LocalMedia localMedia) {
        PictureSelectionConfig pictureSelectionConfig = this.f77482v;
        if (pictureSelectionConfig.isWithVideoImage && pictureSelectionConfig.maxVideoSelectNum > 0) {
            if (m73889q() < this.f77482v.maxSelectNum) {
                localMedia.setMaxSelectEnabledMask(false);
                return;
            }
            boolean zIsSelected = bVar.f77486H.isSelected();
            bVar.f77485G.setColorFilter(C14715a.m76421b(this.f77477q, zIsSelected ? R$color.picture_color_80 : R$color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
            localMedia.setMaxSelectEnabledMask(!zIsSelected);
            return;
        }
        LocalMedia localMedia2 = this.f77481u.size() > 0 ? this.f77481u.get(0) : null;
        if (localMedia2 != null) {
            boolean zIsSelected2 = bVar.f77486H.isSelected();
            if (this.f77482v.chooseMode != C16867a.m84270n()) {
                if (this.f77482v.chooseMode != C16867a.m84275s() || this.f77482v.maxVideoSelectNum <= 0) {
                    if (!zIsSelected2 && m73889q() == this.f77482v.maxSelectNum) {
                        bVar.f77485G.setColorFilter(C14715a.m76421b(this.f77477q, R$color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                    }
                    localMedia.setMaxSelectEnabledMask(!zIsSelected2 && m73889q() == this.f77482v.maxSelectNum);
                    return;
                }
                if (!zIsSelected2 && m73889q() == this.f77482v.maxVideoSelectNum) {
                    bVar.f77485G.setColorFilter(C14715a.m76421b(this.f77477q, R$color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                }
                localMedia.setMaxSelectEnabledMask(!zIsSelected2 && m73889q() == this.f77482v.maxVideoSelectNum);
                return;
            }
            if (C16867a.m84265i(localMedia2.getMimeType())) {
                if (!zIsSelected2 && !C16867a.m84265i(localMedia.getMimeType())) {
                    bVar.f77485G.setColorFilter(C14715a.m76421b(this.f77477q, C16867a.m84266j(localMedia.getMimeType()) ? R$color.picture_color_half_white : R$color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                }
                localMedia.setMaxSelectEnabledMask(C16867a.m84266j(localMedia.getMimeType()));
                return;
            }
            if (C16867a.m84266j(localMedia2.getMimeType())) {
                if (!zIsSelected2 && !C16867a.m84266j(localMedia.getMimeType())) {
                    bVar.f77485G.setColorFilter(C14715a.m76421b(this.f77477q, C16867a.m84265i(localMedia.getMimeType()) ? R$color.picture_color_half_white : R$color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                }
                localMedia.setMaxSelectEnabledMask(C16867a.m84265i(localMedia.getMimeType()));
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public List<LocalMedia> m73886n() {
        List<LocalMedia> list = this.f77480t;
        return list == null ? new ArrayList() : list;
    }

    /* JADX INFO: renamed from: o */
    public LocalMedia m73887o(int i10) {
        if (m73890r() > 0) {
            return this.f77480t.get(i10);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(RecyclerView.AbstractC1122d0 abstractC1122d0, final int i10) {
        if (getItemViewType(i10) == 1) {
            ((a) abstractC1122d0).itemView.setOnClickListener(new View.OnClickListener() { // from class: gi.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77466a.m73894v(view);
                }
            });
            return;
        }
        final b bVar = (b) abstractC1122d0;
        final LocalMedia localMedia = this.f77480t.get(this.f77478r ? i10 - 1 : i10);
        localMedia.position = bVar.getAdapterPosition();
        String path = localMedia.getPath();
        final String mimeType = localMedia.getMimeType();
        if (this.f77482v.checkNumMode) {
            m73897y(bVar, localMedia);
        }
        if (this.f77482v.isSingleDirectReturn) {
            bVar.f77486H.setVisibility(8);
            bVar.f77491M.setVisibility(8);
        } else {
            m73898z(bVar, m73892t(localMedia));
            bVar.f77486H.setVisibility(0);
            bVar.f77491M.setVisibility(0);
            if (this.f77482v.isMaxSelectEnabledMask) {
                m73885m(bVar, localMedia);
            }
        }
        bVar.f77488J.setVisibility(C16867a.m84262f(mimeType) ? 0 : 8);
        if (C16867a.m84265i(localMedia.getMimeType())) {
            if (localMedia.loadLongImageStatus == -1) {
                localMedia.isLongImage = C13122h.m70524s(localMedia);
                localMedia.loadLongImageStatus = 0;
            }
            bVar.f77489K.setVisibility(localMedia.isLongImage ? 0 : 8);
        } else {
            localMedia.loadLongImageStatus = -1;
            bVar.f77489K.setVisibility(8);
        }
        boolean zM84266j = C16867a.m84266j(mimeType);
        if (zM84266j || C16867a.m84263g(mimeType)) {
            bVar.f77487I.setVisibility(0);
            bVar.f77487I.setText(C13119e.m70500b(localMedia.getDuration()));
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            bVar.f77487I.setCompoundDrawablesRelativeWithIntrinsicBounds(zM84266j ? R$drawable.picture_icon_video : R$drawable.picture_icon_audio, 0, 0, 0);
        } else {
            bVar.f77487I.setVisibility(8);
        }
        if (this.f77482v.chooseMode == C16867a.m84271o()) {
            bVar.f77485G.setImageResource(R$drawable.picture_audio_placeholder);
        } else {
            InterfaceC18148b interfaceC18148b = PictureSelectionConfig.imageEngine;
            if (interfaceC18148b != null) {
                interfaceC18148b.mo1262d(this.f77477q, path, bVar.f77485G);
            }
        }
        PictureSelectionConfig pictureSelectionConfig = this.f77482v;
        if (pictureSelectionConfig.enablePreview || pictureSelectionConfig.enPreviewVideo || pictureSelectionConfig.enablePreviewAudio) {
            bVar.f77491M.setOnClickListener(new View.OnClickListener() { // from class: gi.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    this.f77467a.m73895w(localMedia, bVar, mimeType, view);
                }
            });
        }
        bVar.f77490L.setOnClickListener(new View.OnClickListener() { // from class: gi.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                this.f77471a.m73896x(localMedia, mimeType, i10, bVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public RecyclerView.AbstractC1122d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Context context = this.f77477q;
        return i10 == 1 ? new a(LayoutInflater.from(context).inflate(R$layout.picture_item_camera, viewGroup, false)) : new b(LayoutInflater.from(context).inflate(R$layout.picture_image_grid_item, viewGroup, false));
    }

    /* JADX INFO: renamed from: p */
    public List<LocalMedia> m73888p() {
        List<LocalMedia> list = this.f77481u;
        return list == null ? new ArrayList() : list;
    }

    /* JADX INFO: renamed from: q */
    public int m73889q() {
        List<LocalMedia> list = this.f77481u;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: r */
    public int m73890r() {
        List<LocalMedia> list = this.f77480t;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: s */
    public boolean m73891s() {
        List<LocalMedia> list = this.f77480t;
        return list == null || list.size() == 0;
    }

    /* JADX INFO: renamed from: t */
    public boolean m73892t(LocalMedia localMedia) {
        int size = this.f77481u.size();
        for (int i10 = 0; i10 < size; i10++) {
            LocalMedia localMedia2 = this.f77481u.get(i10);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath()) && (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean m73893u() {
        return this.f77478r;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ void m73894v(View view) {
        InterfaceC19522g interfaceC19522g = this.f77479s;
        if (interfaceC19522g != null) {
            interfaceC19522g.mo63425h();
        }
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ void m73895w(LocalMedia localMedia, b bVar, String str, View view) throws Throwable {
        String strM70569b;
        PictureSelectionConfig pictureSelectionConfig = this.f77482v;
        if (pictureSelectionConfig.isMaxSelectEnabledMask) {
            if (pictureSelectionConfig.isWithVideoImage) {
                int iM73889q = m73889q();
                boolean z10 = false;
                int i10 = 0;
                for (int i11 = 0; i11 < iM73889q; i11++) {
                    if (C16867a.m84266j(this.f77481u.get(i11).getMimeType())) {
                        i10++;
                    }
                }
                if (C16867a.m84266j(localMedia.getMimeType())) {
                    if (!bVar.f77486H.isSelected() && i10 >= this.f77482v.maxVideoSelectNum) {
                        z10 = true;
                    }
                    strM70569b = C13127m.m70569b(this.f77477q, localMedia.getMimeType(), this.f77482v.maxVideoSelectNum);
                } else {
                    if (!bVar.f77486H.isSelected() && iM73889q >= this.f77482v.maxSelectNum) {
                        z10 = true;
                    }
                    strM70569b = C13127m.m70569b(this.f77477q, localMedia.getMimeType(), this.f77482v.maxSelectNum);
                }
                if (z10) {
                    m73878C(strM70569b);
                    return;
                }
            } else if (!bVar.f77486H.isSelected() && m73889q() >= this.f77482v.maxSelectNum) {
                m73878C(C13127m.m70569b(this.f77477q, localMedia.getMimeType(), this.f77482v.maxSelectNum));
                return;
            }
        }
        String realPath = localMedia.getRealPath();
        if (TextUtils.isEmpty(realPath) || new File(realPath).exists()) {
            Context context = this.f77477q;
            PictureSelectionConfig pictureSelectionConfig2 = this.f77482v;
            C13122h.m70526u(context, localMedia, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH, null);
            m73883k(bVar, localMedia);
        } else {
            Context context2 = this.f77477q;
            C13128n.m70576b(context2, C16867a.m84277u(context2, str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
    
        if (r5.selectionMode != 1) goto L38;
     */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void m73896x(LocalMedia localMedia, String str, int i10, b bVar, View view) throws Throwable {
        PictureSelectionConfig pictureSelectionConfig;
        if (this.f77482v.isMaxSelectEnabledMask && localMedia.isMaxSelectEnabledMask()) {
            return;
        }
        String realPath = localMedia.getRealPath();
        if (!TextUtils.isEmpty(realPath) && !new File(realPath).exists()) {
            Context context = this.f77477q;
            C13128n.m70576b(context, C16867a.m84277u(context, str));
            return;
        }
        if (this.f77478r) {
            i10--;
        }
        if (i10 == -1) {
            return;
        }
        Context context2 = this.f77477q;
        PictureSelectionConfig pictureSelectionConfig2 = this.f77482v;
        C13122h.m70526u(context2, localMedia, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH, null);
        if ((!C16867a.m84265i(str) || !this.f77482v.enablePreview) && !this.f77482v.isSingleDirectReturn) {
            if (!C16867a.m84266j(str)) {
                if (C16867a.m84263g(str)) {
                    pictureSelectionConfig = this.f77482v;
                    if (!pictureSelectionConfig.enablePreviewAudio) {
                    }
                }
                m73883k(bVar, localMedia);
                return;
            }
            PictureSelectionConfig pictureSelectionConfig3 = this.f77482v;
            if (!pictureSelectionConfig3.enPreviewVideo && pictureSelectionConfig3.selectionMode != 1) {
                if (C16867a.m84263g(str)) {
                    pictureSelectionConfig = this.f77482v;
                    if (!pictureSelectionConfig.enablePreviewAudio) {
                    }
                }
                m73883k(bVar, localMedia);
                return;
            }
        }
        if (C16867a.m84266j(localMedia.getMimeType())) {
            if (this.f77482v.videoMinSecond > 0) {
                long duration = localMedia.getDuration();
                int i11 = this.f77482v.videoMinSecond;
                if (duration < i11) {
                    m73878C(this.f77477q.getString(R$string.picture_choose_min_seconds, Integer.valueOf(i11 / 1000)));
                    return;
                }
            }
            if (this.f77482v.videoMaxSecond > 0) {
                long duration2 = localMedia.getDuration();
                int i12 = this.f77482v.videoMaxSecond;
                if (duration2 > i12) {
                    m73878C(this.f77477q.getString(R$string.picture_choose_max_seconds, Integer.valueOf(i12 / 1000)));
                    return;
                }
            }
        }
        this.f77479s.mo63419d(localMedia, i10);
    }

    /* JADX INFO: renamed from: y */
    public final void m73897y(b bVar, LocalMedia localMedia) {
        bVar.f77486H.setText("");
        int size = this.f77481u.size();
        for (int i10 = 0; i10 < size; i10++) {
            LocalMedia localMedia2 = this.f77481u.get(i10);
            if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                localMedia.setNum(localMedia2.getNum());
                localMedia2.setPosition(localMedia.getPosition());
                bVar.f77486H.setText(String.valueOf(localMedia.getNum()));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m73898z(b bVar, boolean z10) {
        bVar.f77486H.setSelected(z10);
        ImageView imageView = bVar.f77485G;
        if (z10) {
            imageView.setColorFilter(C14715a.m76421b(this.f77477q, R$color.picture_color_80), PorterDuff.Mode.SRC_ATOP);
        } else {
            imageView.setColorFilter(C14715a.m76421b(this.f77477q, R$color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
        }
    }
}
