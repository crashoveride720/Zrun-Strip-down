package com.luck.picture.lib;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bj.C1608b;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.yalantis.ucrop.R$string;
import dj.C13117c;
import java.util.List;
import p309ej.C13388b;
import p402j1.C14715a;
import p520oi.C16867a;

/* JADX INFO: loaded from: classes2.dex */
public class PictureSelectorWeChatStyleActivity extends PictureSelectorActivity {

    /* JADX INFO: renamed from: T */
    public RelativeLayout f66023T;

    /* JADX INFO: renamed from: B1 */
    public final void m63476B1() {
        this.f66001u.setVisibility(8);
        this.f65999s.setVisibility(8);
    }

    /* JADX INFO: renamed from: C1 */
    public void m63477C1(List<LocalMedia> list) {
        int i10;
        int size = list.size();
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isWithVideoImage) {
            if (pictureSelectionConfig.selectionMode != 1) {
                this.f65998r.setText(getString(R$string.picture_send_num, Integer.valueOf(size), Integer.valueOf(this.f76505a.maxSelectNum)));
                return;
            } else if (size <= 0) {
                this.f65998r.setText(getString(R$string.picture_send));
                return;
            } else {
                this.f65998r.setText(getString(R$string.picture_send));
                return;
            }
        }
        if (!C16867a.m84266j(list.get(0).getMimeType()) || (i10 = this.f76505a.maxVideoSelectNum) <= 0) {
            i10 = this.f76505a.maxSelectNum;
        }
        if (this.f76505a.selectionMode == 1) {
            this.f65998r.setText(getString(R$string.picture_send));
        } else {
            this.f65998r.setText(getString(R$string.picture_send_num, Integer.valueOf(size), Integer.valueOf(i10)));
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_wechat_style_selector;
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: O */
    public void mo63308O() {
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        this.f65998r.setBackgroundResource(R$drawable.picture_send_button_default_bg);
        this.f66023T.setBackgroundResource(R$drawable.picture_album_bg);
        this.f65998r.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_53575e));
        int iM70491b = C13117c.m70491b(m73037G(), R$attr.picture_bottom_bg);
        RelativeLayout relativeLayout = this.f65977D;
        if (iM70491b == 0) {
            iM70491b = C14715a.m76421b(m73037G(), R$color.picture_color_grey);
        }
        relativeLayout.setBackgroundColor(iM70491b);
        this.f65986M.setTextColor(C14715a.m76421b(this, R$color.picture_color_white));
        this.f65994n.setImageDrawable(C14715a.m76423d(this, R$drawable.picture_icon_wechat_down));
        if (this.f76505a.isOriginalControl) {
            this.f65986M.setButtonDrawable(C14715a.m76423d(this, R$drawable.picture_original_wechat_checkbox));
        }
        super.mo63308O();
        m63476B1();
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        this.f66023T = (RelativeLayout) findViewById(R$id.rlAlbum);
        this.f65998r.setOnClickListener(this);
        this.f65998r.setText(getString(R$string.picture_send));
        this.f66002v.setTextSize(16.0f);
        this.f65986M.setTextSize(16.0f);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        boolean z10 = pictureSelectionConfig.selectionMode == 1 && pictureSelectionConfig.isSingleDirectReturn;
        this.f65998r.setVisibility(z10 ? 8 : 0);
        this.f65998r.setOnClickListener(this);
        if (this.f66023T.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f66023T.getLayoutParams();
            if (z10) {
                layoutParams.addRule(14);
            } else {
                layoutParams.addRule(1, R$id.pictureLeftBack);
            }
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity
    /* JADX INFO: renamed from: g1 */
    public void mo63424g1(List<LocalMedia> list) {
        super.mo63424g1(list);
        m63477C1(list);
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R$id.picture_right) {
            super.onClick(view);
            return;
        }
        C13388b c13388b = this.f65979F;
        if (c13388b == null || !c13388b.isShowing()) {
            this.f65999s.performClick();
        } else {
            this.f65979F.dismiss();
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity
    /* JADX INFO: renamed from: t0 */
    public void mo63439t0(List<LocalMedia> list) {
        int size = list.size();
        TextView textView = this.f65998r;
        if (size != 0) {
            textView.setEnabled(true);
            this.f65998r.setSelected(true);
            this.f66002v.setEnabled(true);
            this.f66002v.setSelected(true);
            m63477C1(list);
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            this.f65998r.setBackgroundResource(R$drawable.picture_send_button_bg);
            this.f65998r.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_white));
            this.f66002v.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_white));
            this.f66002v.setText(getString(R$string.picture_preview_num, Integer.valueOf(size)));
            return;
        }
        textView.setEnabled(false);
        this.f65998r.setSelected(false);
        this.f66002v.setEnabled(false);
        this.f66002v.setSelected(false);
        C1608b c1608b2 = PictureSelectionConfig.uiStyle;
        this.f65998r.setBackgroundResource(R$drawable.picture_send_button_default_bg);
        this.f65998r.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_53575e));
        this.f66002v.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_9b));
        this.f66002v.setText(getString(R$string.picture_preview));
        this.f65998r.setText(getString(R$string.picture_send));
    }
}
