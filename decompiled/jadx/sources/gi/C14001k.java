package gi;

import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.AbstractC1259a;
import bj.C1608b;
import com.jieli.jl_rcsp.constant.Command;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13121g;
import dj.C13122h;
import fj.C13727e;
import fj.C13728f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p014aj.InterfaceC0245j;
import p520oi.C16867a;
import p608ri.InterfaceC18148b;

/* JADX INFO: renamed from: gi.k */
/* JADX INFO: loaded from: classes2.dex */
public class C14001k extends AbstractC1259a {

    /* JADX INFO: renamed from: e */
    public List<LocalMedia> f77497e;

    /* JADX INFO: renamed from: f */
    public a f77498f;

    /* JADX INFO: renamed from: g */
    public PictureSelectionConfig f77499g;

    /* JADX INFO: renamed from: h */
    public SparseArray<View> f77500h = new SparseArray<>();

    /* JADX INFO: renamed from: gi.k$a */
    public interface a {
        /* JADX INFO: renamed from: e */
        void mo63363e();
    }

    public C14001k(PictureSelectionConfig pictureSelectionConfig, a aVar) {
        this.f77499g = pictureSelectionConfig;
        this.f77498f = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m73901c(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isExternalPreviewVideo", true);
        bundle.putString("videoPath", str);
        intent.putExtras(bundle);
        C13121g.m70505b(viewGroup.getContext(), bundle, Command.CMD_SPORTS_INFO_STATUS_SYNC);
    }

    /* JADX INFO: renamed from: d */
    public void m73902d(List<LocalMedia> list) {
        this.f77497e = list;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        viewGroup.removeView((View) obj);
        if (this.f77500h.size() > 20) {
            this.f77500h.remove(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m73903e() {
        SparseArray<View> sparseArray = this.f77500h;
        if (sparseArray != null) {
            sparseArray.clear();
            this.f77500h = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m73904f(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setQuickScaleEnabled(true);
        subsamplingScaleImageView.setZoomEnabled(true);
        subsamplingScaleImageView.setDoubleTapZoomDuration(100);
        subsamplingScaleImageView.setMinimumScaleType(2);
        subsamplingScaleImageView.setDoubleTapZoomDpi(2);
        subsamplingScaleImageView.m63567D0(C13727e.m73111n(uri), new C13728f(LlmConfig.TEMPERATURE_MIN, new PointF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), 0));
    }

    /* JADX INFO: renamed from: g */
    public List<LocalMedia> m73905g() {
        List<LocalMedia> list = this.f77497e;
        return list == null ? new ArrayList() : list;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getCount() {
        List<LocalMedia> list = this.f77497e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getItemPosition(Object obj) {
        return -2;
    }

    /* JADX INFO: renamed from: h */
    public LocalMedia m73906h(int i10) {
        if (m73907i() <= 0 || i10 >= m73907i()) {
            return null;
        }
        return this.f77497e.get(i10);
    }

    /* JADX INFO: renamed from: i */
    public int m73907i() {
        List<LocalMedia> list = this.f77497e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public Object instantiateItem(final ViewGroup viewGroup, int i10) {
        final String compressPath;
        InterfaceC18148b interfaceC18148b;
        InterfaceC18148b interfaceC18148b2;
        View viewInflate = this.f77500h.get(i10);
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.picture_image_preview, viewGroup, false);
            this.f77500h.put(i10, viewInflate);
        }
        PhotoView photoView = (PhotoView) viewInflate.findViewById(R$id.preview_image);
        SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewInflate.findViewById(R$id.longImg);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_play);
        final LocalMedia localMediaM73906h = m73906h(i10);
        if (localMediaM73906h != null) {
            String mimeType = localMediaM73906h.getMimeType();
            if (!localMediaM73906h.isCut() || localMediaM73906h.isCompressed()) {
                compressPath = (localMediaM73906h.isCompressed() || (localMediaM73906h.isCut() && localMediaM73906h.isCompressed())) ? localMediaM73906h.getCompressPath() : localMediaM73906h.getPath();
            } else {
                compressPath = localMediaM73906h.getCutPath();
            }
            boolean zM84262f = C16867a.m84262f(mimeType);
            int i11 = 8;
            imageView.setVisibility(C16867a.m84266j(mimeType) ? 0 : 8);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: gi.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C14001k.m73901c(localMediaM73906h, compressPath, viewGroup, view);
                }
            });
            boolean zM70524s = C13122h.m70524s(localMediaM73906h);
            photoView.setVisibility((!zM70524s || zM84262f) ? 0 : 8);
            photoView.setOnViewTapListener(new InterfaceC0245j() { // from class: gi.i
                @Override // p014aj.InterfaceC0245j
                /* JADX INFO: renamed from: a */
                public final void mo1166a(View view, float f10, float f11) {
                    this.f77495a.m73908j(view, f10, f11);
                }
            });
            if (zM70524s && !zM84262f) {
                i11 = 0;
            }
            subsamplingScaleImageView.setVisibility(i11);
            subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: gi.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77496a.m73909k(view);
                }
            });
            if (!zM84262f || localMediaM73906h.isCompressed()) {
                if (this.f77499g != null && (interfaceC18148b = PictureSelectionConfig.imageEngine) != null) {
                    if (zM70524s) {
                        m73904f(C16867a.m84261e(compressPath) ? Uri.parse(compressPath) : Uri.fromFile(new File(compressPath)), subsamplingScaleImageView);
                    } else {
                        interfaceC18148b.mo1261c(viewInflate.getContext(), compressPath, photoView);
                    }
                }
            } else if (this.f77499g != null && (interfaceC18148b2 = PictureSelectionConfig.imageEngine) != null) {
                interfaceC18148b2.mo1263e(viewInflate.getContext(), compressPath, photoView);
            }
        }
        viewGroup.addView(viewInflate, 0);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m73908j(View view, float f10, float f11) {
        a aVar = this.f77498f;
        if (aVar != null) {
            aVar.mo63363e();
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m73909k(View view) {
        a aVar = this.f77498f;
        if (aVar != null) {
            aVar.mo63363e();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m73910l(int i10) {
        if (m73907i() > i10) {
            this.f77497e.remove(i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m73911m(int i10) {
        SparseArray<View> sparseArray = this.f77500h;
        if (sparseArray == null || i10 >= sparseArray.size()) {
            return;
        }
        this.f77500h.removeAt(i10);
    }
}
