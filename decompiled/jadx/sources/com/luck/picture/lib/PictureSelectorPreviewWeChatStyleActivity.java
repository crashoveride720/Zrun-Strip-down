package com.luck.picture.lib;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bj.C1608b;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.yalantis.ucrop.R$string;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13125k;
import gi.C14003m;
import java.util.List;
import p402j1.C14715a;
import p520oi.C16867a;
import p560pi.C17464a;

/* JADX INFO: loaded from: classes2.dex */
public class PictureSelectorPreviewWeChatStyleActivity extends PicturePreviewActivity {

    /* JADX INFO: renamed from: O */
    public RecyclerView f66019O;

    /* JADX INFO: renamed from: P */
    public View f66020P;

    /* JADX INFO: renamed from: Q */
    public TextView f66021Q;

    /* JADX INFO: renamed from: R */
    public C14003m f66022R;

    @Override // com.luck.picture.lib.PicturePreviewActivity
    /* JADX INFO: renamed from: A0 */
    public void mo63356A0(boolean z10) {
        m63472R0();
        List<LocalMedia> list = this.f65971y;
        if (list == null || list.size() == 0) {
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            this.f65961o.setText(getString(R$string.picture_send));
            this.f66019O.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.f66019O.setVisibility(8);
            this.f66020P.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.f66020P.setVisibility(8);
            return;
        }
        mo63365m0(this.f65971y.size());
        if (this.f66019O.getVisibility() == 8) {
            this.f66019O.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.f66019O.setVisibility(0);
            this.f66020P.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.f66020P.setVisibility(0);
            this.f66022R.m73921m(this.f65971y);
        }
        C1608b c1608b2 = PictureSelectionConfig.uiStyle;
        this.f65961o.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_white));
        this.f65961o.setBackgroundResource(R$drawable.picture_send_button_bg);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    /* JADX INFO: renamed from: B0 */
    public void mo63357B0(boolean z10, LocalMedia localMedia) {
        if (z10) {
            localMedia.setChecked(true);
            if (this.f76505a.selectionMode == 1) {
                this.f66022R.m73913c(localMedia);
            }
        } else {
            localMedia.setChecked(false);
            this.f66022R.m73919k(localMedia);
            if (this.f65969w) {
                List<LocalMedia> list = this.f65971y;
                if (list != null) {
                    int size = list.size();
                    int i10 = this.f65968v;
                    if (size > i10) {
                        this.f65971y.get(i10).setChecked(true);
                    }
                }
                if (this.f66022R.m73915g()) {
                    mo63363e();
                } else {
                    int currentItem = this.f65966t.getCurrentItem();
                    this.f65972z.m73910l(currentItem);
                    this.f65972z.m73911m(currentItem);
                    this.f65968v = currentItem;
                    this.f65963q.setText(getString(R$string.picture_preview_image_num, Integer.valueOf(currentItem + 1), Integer.valueOf(this.f65972z.m73907i())));
                    this.f65946B.setSelected(true);
                    this.f65972z.notifyDataSetChanged();
                }
            }
        }
        int itemCount = this.f66022R.getItemCount();
        if (itemCount > 5) {
            this.f66019O.smoothScrollToPosition(itemCount - 1);
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    /* JADX INFO: renamed from: C0 */
    public void mo63358C0(LocalMedia localMedia) {
        m63475U0(localMedia);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_wechat_style_preview;
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: O */
    public void mo63308O() {
        super.mo63308O();
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        this.f65961o.setBackgroundResource(R$drawable.picture_send_button_bg);
        this.f65961o.setTextColor(C14715a.m76421b(m73037G(), R$color.picture_color_white));
        this.f65952H.setBackgroundColor(C14715a.m76421b(m73037G(), R$color.picture_color_half_grey));
        this.f65946B.setBackgroundResource(R$drawable.picture_wechat_select_cb);
        this.f65960n.setImageResource(R$drawable.picture_icon_back);
        this.f65953I.setTextColor(C14715a.m76421b(this, R$color.picture_color_white));
        if (this.f76505a.isOriginalControl) {
            this.f65953I.setButtonDrawable(C14715a.m76423d(this, R$drawable.picture_original_wechat_checkbox));
        }
        mo63356A0(false);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        m63472R0();
        this.f66019O = (RecyclerView) findViewById(R$id.rv_gallery);
        this.f66020P = findViewById(R$id.bottomLine);
        this.f65961o.setVisibility(0);
        this.f65961o.setText(getString(R$string.picture_send));
        this.f65953I.setTextSize(16.0f);
        this.f66021Q = (TextView) findViewById(R$id.tv_selected);
        this.f65961o.setOnClickListener(this);
        this.f66022R = new C14003m(this.f76505a);
        WrapContentLinearLayoutManager wrapContentLinearLayoutManager = new WrapContentLinearLayoutManager(m73037G());
        wrapContentLinearLayoutManager.setOrientation(0);
        this.f66019O.setLayoutManager(wrapContentLinearLayoutManager);
        this.f66019O.addItemDecoration(new C17464a(Integer.MAX_VALUE, C13125k.m70562a(this, 8.0f), false));
        this.f66019O.setAdapter(this.f66022R);
        this.f66022R.m73920l(new C14003m.a() { // from class: fi.j0
            @Override // gi.C14003m.a
            /* JADX INFO: renamed from: a */
            public final void mo73062a(int i10, LocalMedia localMedia, View view) {
                this.f76544a.m63474T0(i10, localMedia, view);
            }
        });
        boolean z10 = this.f65969w;
        List<LocalMedia> list = this.f65971y;
        if (!z10) {
            int size = list != null ? list.size() : 0;
            for (int i10 = 0; i10 < size; i10++) {
                LocalMedia localMedia = this.f65971y.get(i10);
                if (m63473S0(localMedia.getParentFolderName(), this.f65955K)) {
                    boolean z11 = this.f65954J;
                    int i11 = localMedia.position;
                    localMedia.setChecked(!z11 ? i11 != this.f65968v : i11 + (-1) != this.f65968v);
                }
            }
            return;
        }
        if (list == null || list.size() <= this.f65968v) {
            return;
        }
        int size2 = this.f65971y.size();
        int i12 = 0;
        while (true) {
            List<LocalMedia> list2 = this.f65971y;
            if (i12 >= size2) {
                list2.get(this.f65968v).setChecked(true);
                return;
            } else {
                list2.get(i12).setChecked(false);
                i12++;
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m63472R0() {
        if (this.f65962p.getVisibility() == 0) {
            this.f65962p.setVisibility(8);
        }
        if (this.f65964r.getVisibility() == 0) {
            this.f65964r.setVisibility(8);
        }
        if (TextUtils.isEmpty(this.f65946B.getText())) {
            return;
        }
        this.f65946B.setText("");
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m63473S0(String str, String str2) {
        return this.f65969w || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.equals(getString(R$string.picture_camera_roll)) || str.equals(str2);
    }

    /* JADX INFO: renamed from: T0 */
    public final /* synthetic */ void m63474T0(int i10, LocalMedia localMedia, View view) {
        if (this.f65966t == null || localMedia == null || !m63473S0(localMedia.getParentFolderName(), this.f65955K)) {
            return;
        }
        if (!this.f65969w) {
            boolean z10 = this.f65954J;
            int i11 = localMedia.position;
            i10 = z10 ? i11 - 1 : i11;
        }
        this.f65966t.setCurrentItem(i10);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m63475U0(LocalMedia localMedia) {
        int itemCount;
        C14003m c14003m = this.f66022R;
        if (c14003m == null || (itemCount = c14003m.getItemCount()) <= 0) {
            return;
        }
        boolean z10 = false;
        for (int i10 = 0; i10 < itemCount; i10++) {
            LocalMedia localMediaM73914f = this.f66022R.m73914f(i10);
            if (localMediaM73914f != null && !TextUtils.isEmpty(localMediaM73914f.getPath())) {
                boolean zIsChecked = localMediaM73914f.isChecked();
                boolean z11 = localMediaM73914f.getPath().equals(localMedia.getPath()) || localMediaM73914f.getId() == localMedia.getId();
                if (!z10) {
                    z10 = (zIsChecked && !z11) || (!zIsChecked && z11);
                }
                localMediaM73914f.setChecked(z11);
            }
        }
        if (z10) {
            this.f66022R.notifyDataSetChanged();
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    /* JADX INFO: renamed from: m0 */
    public void mo63365m0(int i10) {
        int i11;
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.isWithVideoImage) {
            if (pictureSelectionConfig.selectionMode != 1) {
                this.f65961o.setText(getString(R$string.picture_send_num, Integer.valueOf(this.f65971y.size()), Integer.valueOf(this.f76505a.maxSelectNum)));
                return;
            } else if (i10 <= 0) {
                this.f65961o.setText(getString(R$string.picture_send));
                return;
            } else {
                this.f65961o.setText(getString(R$string.picture_send));
                return;
            }
        }
        if (!C16867a.m84266j(this.f65971y.get(0).getMimeType()) || (i11 = this.f76505a.maxVideoSelectNum) <= 0) {
            i11 = this.f76505a.maxSelectNum;
        }
        if (this.f76505a.selectionMode != 1) {
            this.f65961o.setText(getString(R$string.picture_send_num, Integer.valueOf(this.f65971y.size()), Integer.valueOf(i11)));
        } else if (i10 <= 0) {
            this.f65961o.setText(getString(R$string.picture_send));
        } else {
            this.f65961o.setText(getString(R$string.picture_send));
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        super.onClick(view);
        if (view.getId() == R$id.picture_right) {
            if (this.f65971y.size() != 0) {
                this.f65964r.performClick();
                return;
            }
            this.f65947C.performClick();
            if (this.f65971y.size() != 0) {
                this.f65964r.performClick();
            }
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    /* JADX INFO: renamed from: z0 */
    public void mo63378z0(LocalMedia localMedia) {
        super.mo63378z0(localMedia);
        m63472R0();
        if (this.f76505a.previewEggs) {
            return;
        }
        m63475U0(localMedia);
    }
}
