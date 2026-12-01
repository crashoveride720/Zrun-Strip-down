package fi;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.PictureCustomCameraActivity;
import com.luck.picture.lib.PictureSelectorActivity;
import com.luck.picture.lib.PictureSelectorCameraEmptyActivity;
import com.luck.picture.lib.PictureSelectorWeChatStyleActivity;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.config.PictureSelectionConfig;
import dj.C13120f;
import dj.C13126l;
import p608ri.InterfaceC18148b;

/* JADX INFO: renamed from: fi.v */
/* JADX INFO: loaded from: classes2.dex */
public class C13718v {

    /* JADX INFO: renamed from: a */
    public PictureSelectionConfig f76562a;

    /* JADX INFO: renamed from: b */
    public C13719w f76563b;

    public C13718v(C13719w c13719w, int i10) {
        this.f76563b = c13719w;
        PictureSelectionConfig cleanInstance = PictureSelectionConfig.getCleanInstance();
        this.f76562a = cleanInstance;
        cleanInstance.chooseMode = i10;
    }

    /* JADX INFO: renamed from: A */
    public C13718v m73063A(boolean z10) {
        this.f76562a.showCropFrame = z10;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C13718v m73064B(boolean z10) {
        this.f76562a.showCropGrid = z10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: C */
    public C13718v m73065C(float f10) {
        this.f76562a.sizeMultiplier = f10;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public C13718v m73066D(boolean z10) {
        this.f76562a.synOrAsy = z10;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public C13718v m73067E(int i10, int i11) {
        PictureSelectionConfig pictureSelectionConfig = this.f76562a;
        pictureSelectionConfig.aspect_ratio_x = i10;
        pictureSelectionConfig.aspect_ratio_y = i11;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C13718v m73068a(boolean z10) {
        this.f76562a.circleDimmedLayer = z10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public C13718v m73069b(boolean z10) {
        this.f76562a.enablePreviewAudio = z10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m73070c(int i10) {
        Activity activityM73099b;
        PictureSelectionConfig pictureSelectionConfig;
        Intent intent;
        Class cls;
        if (C13120f.m70503a() || (activityM73099b = this.f76563b.m73099b()) == null || (pictureSelectionConfig = this.f76562a) == null) {
            return;
        }
        if (pictureSelectionConfig.camera && pictureSelectionConfig.isUseCustomCamera) {
            intent = new Intent(activityM73099b, (Class<?>) PictureCustomCameraActivity.class);
        } else {
            PictureSelectionConfig pictureSelectionConfig2 = this.f76562a;
            if (pictureSelectionConfig2.camera) {
                cls = PictureSelectorCameraEmptyActivity.class;
            } else {
                cls = pictureSelectionConfig2.isWeChatStyle ? PictureSelectorWeChatStyleActivity.class : PictureSelectorActivity.class;
            }
            intent = new Intent(activityM73099b, (Class<?>) cls);
        }
        this.f76562a.isCallbackMode = false;
        Fragment fragmentM73100c = this.f76563b.m73100c();
        if (fragmentM73100c != null) {
            fragmentM73100c.startActivityForResult(intent, i10);
        } else {
            activityM73099b.startActivityForResult(intent, i10);
        }
        activityM73099b.overridePendingTransition(PictureSelectionConfig.windowAnimationStyle.activityEnterAnimation, R$anim.picture_anim_fade_in);
    }

    /* JADX INFO: renamed from: d */
    public C13718v m73071d(boolean z10) {
        this.f76562a.freeStyleCropEnabled = z10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public C13718v m73072e(int i10, int i11) {
        PictureSelectionConfig pictureSelectionConfig = this.f76562a;
        pictureSelectionConfig.overrideWidth = i10;
        pictureSelectionConfig.overrideHeight = i11;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C13718v m73073f(boolean z10) {
        this.f76562a.hideBottomControls = z10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C13718v m73074g(InterfaceC18148b interfaceC18148b) {
        if (PictureSelectionConfig.imageEngine != interfaceC18148b) {
            PictureSelectionConfig.imageEngine = interfaceC18148b;
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C13718v m73075h(String str) {
        if (C13126l.m70566a() || C13126l.m70567b()) {
            if (TextUtils.equals(str, ".png")) {
                str = "image/png";
            }
            if (TextUtils.equals(str, ".jpeg")) {
                str = "image/jpeg";
            }
            if (TextUtils.equals(str, ".mp4")) {
                str = "video/mp4";
            }
        }
        this.f76562a.suffixType = str;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C13718v m73076i(int i10) {
        this.f76562a.imageSpanCount = i10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C13718v m73077j(boolean z10) {
        this.f76562a.isCamera = z10;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C13718v m73078k(boolean z10) {
        this.f76562a.isCompress = z10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C13718v m73079l(boolean z10) {
        this.f76562a.isDragFrame = z10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C13718v m73080m(boolean z10) {
        this.f76562a.enableCrop = z10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C13718v m73081n(boolean z10) {
        this.f76562a.isGif = z10;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C13718v m73082o(boolean z10) {
        this.f76562a.zoomAnim = z10;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C13718v m73083p(int i10) {
        this.f76562a.maxSelectNum = i10;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C13718v m73084q(int i10) {
        this.f76562a.minSelectNum = i10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C13718v m73085r(int i10) {
        this.f76562a.minimumCompressSize = i10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    public C13718v m73086s(boolean z10) {
        PictureSelectionConfig pictureSelectionConfig = this.f76562a;
        pictureSelectionConfig.openClickSound = !pictureSelectionConfig.camera && z10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public C13718v m73087t(boolean z10) {
        this.f76562a.previewEggs = z10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public C13718v m73088u(boolean z10) {
        this.f76562a.enablePreview = z10;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: v */
    public C13718v m73089v(boolean z10) {
        this.f76562a.enPreviewVideo = z10;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C13718v m73090w(boolean z10) {
        this.f76562a.rotateEnabled = z10;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public C13718v m73091x(boolean z10) {
        this.f76562a.scaleEnabled = z10;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C13718v m73092y(int i10) {
        this.f76562a.selectionMode = i10;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C13718v m73093z(String str) {
        this.f76562a.outPutCameraPath = str;
        return this;
    }
}
