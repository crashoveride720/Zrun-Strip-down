package p707wi;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.luck.picture.lib.R$attr;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.yalantis.ucrop.C12158b;
import com.yalantis.ucrop.R$string;
import com.yalantis.ucrop.model.CutInfo;
import dj.C13117c;
import dj.C13119e;
import dj.C13120f;
import dj.C13123i;
import dj.C13126l;
import dj.C13127m;
import dj.C13128n;
import java.io.File;
import java.util.ArrayList;
import p520oi.C16867a;

/* JADX INFO: renamed from: wi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C19718a {
    /* JADX INFO: renamed from: a */
    public static C12158b.a m94224a(Context context) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        PictureSelectionConfig pictureSelectionConfig = PictureSelectionConfig.getInstance();
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.cropStyle;
        int iM70491b = 0;
        if (pictureCropParameterStyle != null) {
            i13 = pictureCropParameterStyle.cropNavBarColor;
            z10 = pictureCropParameterStyle.isChangeStatusBarFontColor;
            i10 = pictureCropParameterStyle.cropTitleBarBackgroundColor;
            if (i10 == 0) {
                i10 = 0;
            }
            i11 = pictureCropParameterStyle.cropStatusBarColorPrimaryDark;
            if (i11 == 0) {
                i11 = 0;
            }
            i12 = pictureCropParameterStyle.cropTitleColor;
            if (i12 != 0) {
                iM70491b = i12;
            }
        } else {
            boolean zM70490a = pictureSelectionConfig.isChangeStatusBarFontColor;
            if (!zM70490a) {
                zM70490a = C13117c.m70490a(context, R$attr.picture_statusFontColor);
            }
            z10 = zM70490a;
            int iM70491b2 = pictureSelectionConfig.cropTitleBarBackgroundColor;
            if (iM70491b2 == 0) {
                iM70491b2 = C13117c.m70491b(context, R$attr.picture_crop_toolbar_bg);
            }
            i10 = iM70491b2;
            int iM70491b3 = pictureSelectionConfig.cropStatusBarColorPrimaryDark;
            if (iM70491b3 == 0) {
                iM70491b3 = C13117c.m70491b(context, R$attr.picture_crop_status_color);
            }
            i11 = iM70491b3;
            i12 = pictureSelectionConfig.cropTitleColor;
            if (i12 != 0) {
                i13 = 0;
                iM70491b = i12;
            } else {
                iM70491b = C13117c.m70491b(context, R$attr.picture_crop_title_color);
                i13 = 0;
            }
        }
        C12158b.a aVar = pictureSelectionConfig.uCropOptions;
        if (aVar == null) {
            aVar = new C12158b.a();
        }
        aVar.isOpenWhiteStatusBar(z10);
        aVar.setToolbarColor(i10);
        aVar.setStatusBarColor(i11);
        aVar.setToolbarWidgetColor(iM70491b);
        aVar.setCircleDimmedLayer(pictureSelectionConfig.circleDimmedLayer);
        aVar.setDimmedLayerColor(pictureSelectionConfig.circleDimmedColor);
        aVar.setDimmedLayerBorderColor(pictureSelectionConfig.circleDimmedBorderColor);
        aVar.setCircleStrokeWidth(pictureSelectionConfig.circleStrokeWidth);
        aVar.setShowCropFrame(pictureSelectionConfig.showCropFrame);
        aVar.setDragFrameEnabled(pictureSelectionConfig.isDragFrame);
        aVar.setShowCropGrid(pictureSelectionConfig.showCropGrid);
        aVar.setScaleEnabled(pictureSelectionConfig.scaleEnabled);
        aVar.setRotateEnabled(pictureSelectionConfig.rotateEnabled);
        aVar.isMultipleSkipCrop(pictureSelectionConfig.isMultipleSkipCrop);
        aVar.setHideBottomControls(pictureSelectionConfig.hideBottomControls);
        aVar.setCompressionQuality(pictureSelectionConfig.cropCompressQuality);
        aVar.setRenameCropFileName(pictureSelectionConfig.renameCropFileName);
        aVar.isCamera(pictureSelectionConfig.camera);
        aVar.setNavBarColor(i13);
        aVar.isWithVideoImage(pictureSelectionConfig.isWithVideoImage);
        aVar.setFreeStyleCropEnabled(pictureSelectionConfig.freeStyleCropEnabled);
        aVar.setCropExitAnimation(PictureSelectionConfig.windowAnimationStyle.activityCropExitAnimation);
        aVar.withAspectRatio(pictureSelectionConfig.aspect_ratio_x, pictureSelectionConfig.aspect_ratio_y);
        aVar.isMultipleRecyclerAnimation(pictureSelectionConfig.isMultipleRecyclerAnimation);
        int i15 = pictureSelectionConfig.cropWidth;
        if (i15 > 0 && (i14 = pictureSelectionConfig.cropHeight) > 0) {
            aVar.withMaxResultSize(i15, i14);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static void m94225b(Activity activity, String str, String str2) {
        String str3;
        if (C13120f.m70503a()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C13128n.m70576b(activity.getApplicationContext(), activity.getString(R$string.picture_not_crop_data));
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = PictureSelectionConfig.getInstance();
        boolean zM84264h = C16867a.m84264h(str);
        String strReplace = str2.replace("image/", ".");
        String strM70544m = C13123i.m70544m(activity.getApplicationContext());
        if (TextUtils.isEmpty(pictureSelectionConfig.renameCropFileName)) {
            str3 = C13119e.m70502d("IMG_CROP_") + strReplace;
        } else {
            str3 = pictureSelectionConfig.renameCropFileName;
        }
        C12158b.m66682e((zM84264h || C13126l.m70566a()) ? Uri.parse(str) : Uri.fromFile(new File(str)), Uri.fromFile(new File(strM70544m, str3))).m66691l(m94224a(activity)).m66687h(activity, PictureSelectionConfig.windowAnimationStyle.activityCropEnterAnimation);
    }

    /* JADX INFO: renamed from: c */
    public static void m94226c(Activity activity, ArrayList<CutInfo> arrayList) {
        if (C13120f.m70503a()) {
            return;
        }
        if (arrayList == null || arrayList.size() == 0) {
            C13128n.m70576b(activity.getApplicationContext(), activity.getString(R$string.picture_not_crop_data));
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = PictureSelectionConfig.getInstance();
        C12158b.a aVarM94224a = m94224a(activity);
        aVarM94224a.setCutListData(arrayList);
        int size = arrayList.size();
        int i10 = 0;
        if (pictureSelectionConfig.chooseMode == C16867a.m84270n() && pictureSelectionConfig.isWithVideoImage) {
            if (C16867a.m84266j(size > 0 ? arrayList.get(0).getMimeType() : "")) {
                for (int i11 = 0; i11 < size; i11++) {
                    CutInfo cutInfo = arrayList.get(i11);
                    if (cutInfo != null && C16867a.m84265i(cutInfo.getMimeType())) {
                        i10 = i11;
                        break;
                    }
                }
            }
        }
        if (i10 < size) {
            CutInfo cutInfo2 = arrayList.get(i10);
            Uri uriFromFile = TextUtils.isEmpty(cutInfo2.getAndroidQToPath()) ? (C16867a.m84264h(cutInfo2.getPath()) || C13126l.m70566a()) ? Uri.parse(cutInfo2.getPath()) : Uri.fromFile(new File(cutInfo2.getPath())) : Uri.fromFile(new File(cutInfo2.getAndroidQToPath()));
            String strReplace = cutInfo2.getMimeType().replace("image/", ".");
            C12158b.m66682e(uriFromFile, Uri.fromFile(new File(C13123i.m70544m(activity), TextUtils.isEmpty(pictureSelectionConfig.renameCropFileName) ? C13119e.m70502d("IMG_CROP_") + strReplace : (pictureSelectionConfig.camera || size == 1) ? pictureSelectionConfig.renameCropFileName : C13127m.m70571d(pictureSelectionConfig.renameCropFileName)))).m66691l(aVarM94224a).m66688i(activity, PictureSelectionConfig.windowAnimationStyle.activityCropEnterAnimation);
        }
    }
}
