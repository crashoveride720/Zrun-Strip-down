package fi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActivityC0509d;
import bj.C1608b;
import com.hjq.permissions.Permission;
import com.luck.picture.lib.PictureCustomCameraActivity;
import com.luck.picture.lib.PictureSelectorActivity;
import com.luck.picture.lib.PictureSelectorCameraEmptyActivity;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$attr;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.yalantis.ucrop.R$string;
import dj.C13115a;
import dj.C13117c;
import dj.C13122h;
import dj.C13123i;
import dj.C13126l;
import dj.C13127m;
import dj.C13128n;
import dj.C13130p;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import ni.C16488g;
import ni.InterfaceC16490i;
import p050cj.C2199a;
import p396ii.C14631b;
import p520oi.C16867a;
import p582qi.DialogC17700b;
import p582qi.DialogC17701c;
import p642ti.C18889a;
import p661ui.C19086b;
import p734xi.C20200d;
import p786zi.C21254a;

/* JADX INFO: renamed from: fi.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractActivityC13690c extends ActivityC0509d {

    /* JADX INFO: renamed from: a */
    public PictureSelectionConfig f76505a;

    /* JADX INFO: renamed from: b */
    public boolean f76506b;

    /* JADX INFO: renamed from: c */
    public boolean f76507c;

    /* JADX INFO: renamed from: d */
    public int f76508d;

    /* JADX INFO: renamed from: e */
    public int f76509e;

    /* JADX INFO: renamed from: f */
    public DialogC17701c f76510f;

    /* JADX INFO: renamed from: g */
    public List<LocalMedia> f76511g;

    /* JADX INFO: renamed from: h */
    public Handler f76512h;

    /* JADX INFO: renamed from: i */
    public View f76513i;

    /* JADX INFO: renamed from: j */
    public boolean f76514j = true;

    /* JADX INFO: renamed from: k */
    public int f76515k = 1;

    /* JADX INFO: renamed from: l */
    public boolean f76516l;

    /* JADX INFO: renamed from: fi.c$a */
    public class a extends C2199a.c<List<File>> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ List f76517f;

        public a(List list) {
            this.f76517f = list;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<File> mo9326b() throws Exception {
            return C16488g.m82830l(AbstractActivityC13690c.this.m73037G()).m82858u(this.f76517f).m82855r(AbstractActivityC13690c.this.f76505a.camera).m82863z(AbstractActivityC13690c.this.f76505a.compressSavePath).m82860w(AbstractActivityC13690c.this.f76505a.compressQuality).m82861x(AbstractActivityC13690c.this.f76505a.focusAlpha).m82862y(AbstractActivityC13690c.this.f76505a.renameCompressFileName).m82854q(AbstractActivityC13690c.this.f76505a.minimumCompressSize).m82853p();
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(List<File> list) {
            if (list == null || list.size() <= 0 || list.size() != this.f76517f.size()) {
                AbstractActivityC13690c.this.m73045U(this.f76517f);
            } else {
                AbstractActivityC13690c.this.m73039J(this.f76517f, list);
            }
        }
    }

    /* JADX INFO: renamed from: fi.c$b */
    public class b implements InterfaceC16490i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f76519a;

        public b(List list) {
            this.f76519a = list;
        }

        @Override // ni.InterfaceC16490i
        public void onError(Throwable th2) {
            AbstractActivityC13690c.this.m73045U(this.f76519a);
        }

        @Override // ni.InterfaceC16490i
        public void onStart() {
        }

        @Override // ni.InterfaceC16490i
        public void onSuccess(List<LocalMedia> list) {
            AbstractActivityC13690c.this.m73045U(list);
        }
    }

    /* JADX INFO: renamed from: fi.c$c */
    public class c extends C2199a.c<List<LocalMedia>> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ List f76521f;

        public c(List list) {
            this.f76521f = list;
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<LocalMedia> mo9326b() {
            int size = this.f76521f.size();
            int i10 = 0;
            while (true) {
                List<LocalMedia> list = this.f76521f;
                if (i10 >= size) {
                    return list;
                }
                LocalMedia localMedia = list.get(i10);
                if (localMedia != null && !TextUtils.isEmpty(localMedia.getPath())) {
                    if (localMedia.isCut() || localMedia.isCompressed() || !TextUtils.isEmpty(localMedia.getAndroidQToPath()) || !C16867a.m84261e(localMedia.getPath())) {
                        if (localMedia.isCut() && localMedia.isCompressed()) {
                            localMedia.setAndroidQToPath(localMedia.getCompressPath());
                        }
                    } else if (!C16867a.m84264h(localMedia.getPath())) {
                        localMedia.setAndroidQToPath(C13115a.m70485a(AbstractActivityC13690c.this.m73037G(), localMedia.getPath(), localMedia.getWidth(), localMedia.getHeight(), localMedia.getMimeType(), AbstractActivityC13690c.this.f76505a.cameraFileName));
                    }
                    if (AbstractActivityC13690c.this.f76505a.isCheckOriginalImage) {
                        localMedia.setOriginal(true);
                        localMedia.setOriginalPath(localMedia.getAndroidQToPath());
                    }
                }
                i10++;
            }
        }

        @Override // p050cj.C2199a.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9329g(List<LocalMedia> list) {
            AbstractActivityC13690c.this.m73034D();
            if (list != null) {
                AbstractActivityC13690c abstractActivityC13690c = AbstractActivityC13690c.this;
                PictureSelectionConfig pictureSelectionConfig = abstractActivityC13690c.f76505a;
                if (pictureSelectionConfig.camera && pictureSelectionConfig.selectionMode == 2 && abstractActivityC13690c.f76511g != null) {
                    list.addAll(list.size() > 0 ? list.size() - 1 : 0, AbstractActivityC13690c.this.f76511g);
                }
                C1608b c1608b = PictureSelectionConfig.uiStyle;
                AbstractActivityC13690c.this.setResult(-1, C13719w.m73097g(list));
                AbstractActivityC13690c.this.m73035E();
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ int m73029y(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.getData() == null || localMediaFolder2.getData() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.getImageNum(), localMediaFolder.getImageNum());
    }

    /* JADX INFO: renamed from: A */
    public void m73031A(List<LocalMedia> list) {
        m73049Y();
        m73032B(list);
    }

    /* JADX INFO: renamed from: B */
    public final void m73032B(List<LocalMedia> list) {
        if (this.f76505a.synOrAsy) {
            C2199a.m9315h(new a(list));
        } else {
            C16488g.m82830l(this).m82858u(list).m82854q(this.f76505a.minimumCompressSize).m82855r(this.f76505a.camera).m82860w(this.f76505a.compressQuality).m82863z(this.f76505a.compressSavePath).m82861x(this.f76505a.focusAlpha).m82862y(this.f76505a.renameCompressFileName).m82859v(new b(list)).m82856s();
        }
    }

    /* JADX INFO: renamed from: C */
    public void m73033C(List<LocalMediaFolder> list) {
        if (list.size() == 0) {
            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
            localMediaFolder.setName(getString(this.f76505a.chooseMode == C16867a.m84271o() ? R$string.picture_all_audio : R$string.picture_camera_roll));
            localMediaFolder.setFirstImagePath("");
            localMediaFolder.setCameraFolder(true);
            localMediaFolder.setBucketId(-1L);
            localMediaFolder.setChecked(true);
            list.add(localMediaFolder);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m73034D() {
        if (isFinishing()) {
            return;
        }
        try {
            DialogC17701c dialogC17701c = this.f76510f;
            if (dialogC17701c == null || !dialogC17701c.isShowing()) {
                return;
            }
            this.f76510f.dismiss();
        } catch (Exception e10) {
            this.f76510f = null;
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: E */
    public void m73035E() {
        finish();
        if (this.f76505a.camera) {
            overridePendingTransition(0, R$anim.picture_anim_fade_out);
            if ((m73037G() instanceof PictureSelectorCameraEmptyActivity) || (m73037G() instanceof PictureCustomCameraActivity)) {
                m73047W();
                return;
            }
            return;
        }
        overridePendingTransition(0, PictureSelectionConfig.windowAnimationStyle.activityExitAnimation);
        if (m73037G() instanceof PictureSelectorActivity) {
            m73047W();
            if (this.f76505a.openClickSound) {
                C13130p.m70582a().m70586e();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public String m73036F(Intent intent) {
        if (intent == null || this.f76505a.chooseMode != C16867a.m84271o()) {
            return "";
        }
        try {
            Uri data = intent.getData();
            return data != null ? C13122h.m70510e(m73037G(), data) : "";
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: G */
    public Context m73037G() {
        return this;
    }

    /* JADX INFO: renamed from: H */
    public LocalMediaFolder m73038H(String str, String str2, List<LocalMediaFolder> list) {
        if (!C16867a.m84261e(str)) {
            str2 = str;
        }
        File parentFile = new File(str2).getParentFile();
        for (LocalMediaFolder localMediaFolder : list) {
            if (parentFile != null && localMediaFolder.getName().equals(parentFile.getName())) {
                return localMediaFolder;
            }
        }
        LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
        localMediaFolder2.setName(parentFile != null ? parentFile.getName() : "");
        localMediaFolder2.setFirstImagePath(str);
        list.add(localMediaFolder2);
        return localMediaFolder2;
    }

    /* JADX INFO: renamed from: I */
    public abstract int mo63307I();

    /* JADX INFO: renamed from: J */
    public final void m73039J(List<LocalMedia> list, List<File> list2) {
        if (list == null || list2 == null) {
            m73035E();
            return;
        }
        boolean zM70566a = C13126l.m70566a();
        int size = list.size();
        if (list2.size() == size) {
            for (int i10 = 0; i10 < size; i10++) {
                File file = list2.get(i10);
                if (file != null) {
                    String absolutePath = file.getAbsolutePath();
                    LocalMedia localMedia = list.get(i10);
                    boolean z10 = !TextUtils.isEmpty(absolutePath) && C16867a.m84264h(absolutePath);
                    boolean zM84266j = C16867a.m84266j(localMedia.getMimeType());
                    localMedia.setCompressed((zM84266j || z10) ? false : true);
                    if (zM84266j || z10) {
                        absolutePath = null;
                    }
                    localMedia.setCompressPath(absolutePath);
                    if (zM70566a) {
                        localMedia.setAndroidQToPath(localMedia.getCompressPath());
                    }
                }
            }
        }
        m73045U(list);
    }

    /* JADX INFO: renamed from: K */
    public void m73040K(List<LocalMedia> list) {
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (!pictureSelectionConfig.isCompress || pictureSelectionConfig.isCheckOriginalImage) {
            m73045U(list);
        } else {
            m73031A(list);
        }
    }

    /* JADX INFO: renamed from: M */
    public void mo63464M() {
        C18889a.m91831a(this, this.f76509e, this.f76508d, this.f76506b);
    }

    /* JADX INFO: renamed from: N */
    public final void m73041N() {
        List<LocalMedia> arrayList = this.f76505a.selectionMedias;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f76511g = arrayList;
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        boolean z10 = this.f76505a.isChangeStatusBarFontColor;
        this.f76506b = z10;
        if (!z10) {
            this.f76506b = C13117c.m70490a(this, R$attr.picture_statusFontColor);
        }
        boolean z11 = this.f76505a.isOpenStyleNumComplete;
        this.f76507c = z11;
        if (!z11) {
            this.f76507c = C13117c.m70490a(this, R$attr.picture_style_numComplete);
        }
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        boolean z12 = pictureSelectionConfig.isOpenStyleCheckNumMode;
        pictureSelectionConfig.checkNumMode = z12;
        if (!z12) {
            pictureSelectionConfig.checkNumMode = C13117c.m70490a(this, R$attr.picture_style_checkNumMode);
        }
        int i10 = this.f76505a.titleBarBackgroundColor;
        if (i10 != 0) {
            this.f76508d = i10;
        } else {
            this.f76508d = C13117c.m70491b(this, androidx.appcompat.R$attr.colorPrimary);
        }
        int i11 = this.f76505a.pictureStatusBarColor;
        if (i11 != 0) {
            this.f76509e = i11;
        } else {
            this.f76509e = C13117c.m70491b(this, androidx.appcompat.R$attr.colorPrimaryDark);
        }
        if (this.f76505a.openClickSound) {
            C13130p.m70582a().m70583b(m73037G());
        }
    }

    /* JADX INFO: renamed from: O */
    public void mo63308O() {
    }

    /* JADX INFO: renamed from: P */
    public void mo63309P() {
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo63479Q() {
        return true;
    }

    /* JADX INFO: renamed from: R */
    public final /* synthetic */ void m73042R(DialogC17700b dialogC17700b, View view) {
        if (isFinishing()) {
            return;
        }
        dialogC17700b.dismiss();
    }

    /* JADX INFO: renamed from: S */
    public final void m73043S() {
        if (PictureSelectionConfig.imageEngine == null) {
            C14631b.m76174b().mo76173a();
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m73044T() {
        if (this.f76505a.isCallbackMode) {
            C1608b c1608b = PictureSelectionConfig.uiStyle;
            C14631b.m76174b().mo76173a();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m73045U(List<LocalMedia> list) {
        if (C13126l.m70566a() && this.f76505a.isAndroidQTransform) {
            m73049Y();
            m73046V(list);
            return;
        }
        m73034D();
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig.camera && pictureSelectionConfig.selectionMode == 2 && this.f76511g != null) {
            list.addAll(list.size() > 0 ? list.size() - 1 : 0, this.f76511g);
        }
        if (this.f76505a.isCheckOriginalImage) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                LocalMedia localMedia = list.get(i10);
                localMedia.setOriginal(true);
                localMedia.setOriginalPath(localMedia.getPath());
            }
        }
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        setResult(-1, C13719w.m73097g(list));
        m73035E();
    }

    /* JADX INFO: renamed from: V */
    public final void m73046V(List<LocalMedia> list) {
        C2199a.m9315h(new c(list));
    }

    /* JADX INFO: renamed from: W */
    public final void m73047W() {
        if (this.f76505a != null) {
            PictureSelectionConfig.destroy();
            C20200d.m95487I();
            C2199a.m9312e(C2199a.m9317j());
        }
    }

    /* JADX INFO: renamed from: X */
    public void m73048X() {
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig == null || pictureSelectionConfig.camera) {
            return;
        }
        setRequestedOrientation(pictureSelectionConfig.requestedOrientation);
    }

    /* JADX INFO: renamed from: Y */
    public void m73049Y() {
        try {
            if (isFinishing()) {
                return;
            }
            if (this.f76510f == null) {
                this.f76510f = new DialogC17701c(m73037G());
            }
            if (this.f76510f.isShowing()) {
                this.f76510f.dismiss();
            }
            this.f76510f.show();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m73050Z(String str) {
        if (isFinishing()) {
            return;
        }
        final DialogC17700b dialogC17700b = new DialogC17700b(m73037G(), R$layout.picture_prompt_dialog);
        TextView textView = (TextView) dialogC17700b.findViewById(R$id.btnOk);
        ((TextView) dialogC17700b.findViewById(R$id.tv_content)).setText(str);
        textView.setOnClickListener(new View.OnClickListener() { // from class: fi.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76500a.m73042R(dialogC17700b, view);
            }
        });
        dialogC17700b.show();
    }

    /* JADX INFO: renamed from: a0 */
    public void m73051a0(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: fi.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractActivityC13690c.m73029y((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    @Override // androidx.appcompat.app.ActivityC0509d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig == null) {
            super.attachBaseContext(context);
        } else {
            super.attachBaseContext(C13692d.m73059a(context, pictureSelectionConfig.language));
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m73052b0() {
        String strM70571d;
        Uri uriM70553v;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            PictureSelectionConfig pictureSelectionConfig = this.f76505a;
            int i10 = pictureSelectionConfig.chooseMode;
            if (i10 == 0) {
                i10 = 1;
            }
            if (TextUtils.isEmpty(pictureSelectionConfig.cameraFileName)) {
                strM70571d = null;
            } else {
                boolean zM84269m = C16867a.m84269m(this.f76505a.cameraFileName);
                PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
                pictureSelectionConfig2.cameraFileName = !zM84269m ? C13127m.m70572e(pictureSelectionConfig2.cameraFileName, ".jpeg") : pictureSelectionConfig2.cameraFileName;
                PictureSelectionConfig pictureSelectionConfig3 = this.f76505a;
                boolean z10 = pictureSelectionConfig3.camera;
                strM70571d = pictureSelectionConfig3.cameraFileName;
                if (!z10) {
                    strM70571d = C13127m.m70571d(strM70571d);
                }
            }
            boolean zM70566a = C13126l.m70566a();
            PictureSelectionConfig pictureSelectionConfig4 = this.f76505a;
            if (zM70566a) {
                boolean zIsEmpty = TextUtils.isEmpty(pictureSelectionConfig4.outPutCameraPath);
                PictureSelectionConfig pictureSelectionConfig5 = this.f76505a;
                if (zIsEmpty) {
                    uriM70553v = C13122h.m70506a(this, pictureSelectionConfig5.cameraFileName, pictureSelectionConfig5.suffixType);
                } else {
                    File fileM70537f = C13123i.m70537f(this, i10, strM70571d, pictureSelectionConfig5.suffixType, pictureSelectionConfig5.outPutCameraPath);
                    this.f76505a.cameraPath = fileM70537f.getAbsolutePath();
                    uriM70553v = C13123i.m70553v(this, fileM70537f);
                }
                if (uriM70553v != null) {
                    this.f76505a.cameraPath = uriM70553v.toString();
                }
            } else {
                File fileM70537f2 = C13123i.m70537f(this, i10, strM70571d, pictureSelectionConfig4.suffixType, pictureSelectionConfig4.outPutCameraPath);
                this.f76505a.cameraPath = fileM70537f2.getAbsolutePath();
                uriM70553v = C13123i.m70553v(this, fileM70537f2);
            }
            if (uriM70553v == null) {
                C13128n.m70576b(m73037G(), "open is camera error，the uri is empty ");
                if (this.f76505a.camera) {
                    m73035E();
                    return;
                }
                return;
            }
            this.f76505a.cameraMimeType = C16867a.m84273q();
            if (this.f76505a.isCameraAroundState) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
            intent.putExtra("output", uriM70553v);
            startActivityForResult(intent, 909);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m73053c0() {
        if (!C21254a.m99093a(this, Permission.RECORD_AUDIO)) {
            C21254a.m99096d(this, new String[]{Permission.RECORD_AUDIO}, 3);
            return;
        }
        Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
        if (intent.resolveActivity(getPackageManager()) != null) {
            this.f76505a.cameraMimeType = C16867a.m84271o();
            startActivityForResult(intent, 909);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m73054d0() {
        String strM70571d;
        Uri uriM70553v;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            PictureSelectionConfig pictureSelectionConfig = this.f76505a;
            int i10 = pictureSelectionConfig.chooseMode;
            if (i10 == 0) {
                i10 = 2;
            }
            if (TextUtils.isEmpty(pictureSelectionConfig.cameraFileName)) {
                strM70571d = null;
            } else {
                boolean zM84269m = C16867a.m84269m(this.f76505a.cameraFileName);
                PictureSelectionConfig pictureSelectionConfig2 = this.f76505a;
                pictureSelectionConfig2.cameraFileName = zM84269m ? C13127m.m70572e(pictureSelectionConfig2.cameraFileName, ".mp4") : pictureSelectionConfig2.cameraFileName;
                PictureSelectionConfig pictureSelectionConfig3 = this.f76505a;
                boolean z10 = pictureSelectionConfig3.camera;
                strM70571d = pictureSelectionConfig3.cameraFileName;
                if (!z10) {
                    strM70571d = C13127m.m70571d(strM70571d);
                }
            }
            boolean zM70566a = C13126l.m70566a();
            PictureSelectionConfig pictureSelectionConfig4 = this.f76505a;
            if (zM70566a) {
                boolean zIsEmpty = TextUtils.isEmpty(pictureSelectionConfig4.outPutCameraPath);
                PictureSelectionConfig pictureSelectionConfig5 = this.f76505a;
                if (zIsEmpty) {
                    uriM70553v = C13122h.m70508c(this, pictureSelectionConfig5.cameraFileName, pictureSelectionConfig5.suffixType);
                } else {
                    File fileM70537f = C13123i.m70537f(this, i10, strM70571d, pictureSelectionConfig5.suffixType, pictureSelectionConfig5.outPutCameraPath);
                    this.f76505a.cameraPath = fileM70537f.getAbsolutePath();
                    uriM70553v = C13123i.m70553v(this, fileM70537f);
                }
                if (uriM70553v != null) {
                    this.f76505a.cameraPath = uriM70553v.toString();
                }
            } else {
                File fileM70537f2 = C13123i.m70537f(this, i10, strM70571d, pictureSelectionConfig4.suffixType, pictureSelectionConfig4.outPutCameraPath);
                this.f76505a.cameraPath = fileM70537f2.getAbsolutePath();
                uriM70553v = C13123i.m70553v(this, fileM70537f2);
            }
            if (uriM70553v == null) {
                C13128n.m70576b(m73037G(), "open is camera error，the uri is empty ");
                if (this.f76505a.camera) {
                    m73035E();
                    return;
                }
                return;
            }
            this.f76505a.cameraMimeType = C16867a.m84275s();
            intent.putExtra("output", uriM70553v);
            if (this.f76505a.isCameraAroundState) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
            intent.putExtra("android.intent.extra.quickCapture", this.f76505a.isQuickCapture);
            intent.putExtra("android.intent.extra.durationLimit", this.f76505a.recordVideoSecond);
            intent.putExtra("android.intent.extra.videoQuality", this.f76505a.videoQuality);
            startActivityForResult(intent, 909);
        }
    }

    @Override // android.app.Activity
    public boolean isImmersive() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f76505a = PictureSelectionConfig.getInstance();
        C19086b.m92509d(m73037G(), this.f76505a.language);
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (!pictureSelectionConfig.camera) {
            int i10 = pictureSelectionConfig.themeStyleId;
            if (i10 == 0) {
                i10 = R$style.picture_default_style;
            }
            setTheme(i10);
        }
        super.onCreate(bundle);
        m73043S();
        m73044T();
        if (mo63479Q()) {
            m73048X();
        }
        this.f76512h = new Handler(Looper.getMainLooper());
        m73041N();
        if (isImmersive()) {
            mo63464M();
        }
        int iMo63307I = mo63307I();
        if (iMo63307I != 0) {
            setContentView(iMo63307I);
        }
        mo63309P();
        mo63308O();
        this.f76516l = false;
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DialogC17701c dialogC17701c = this.f76510f;
        if (dialogC17701c != null) {
            dialogC17701c.dismiss();
            this.f76510f = null;
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 3) {
            if (iArr[0] != 0) {
                C13128n.m70576b(m73037G(), getString(R$string.picture_audio));
                return;
            }
            Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(intent, 909);
            }
        }
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f76516l = true;
        bundle.putParcelable("PictureSelectorConfig", this.f76505a);
    }
}
