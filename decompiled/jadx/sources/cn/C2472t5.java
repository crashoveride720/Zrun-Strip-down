package cn;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1645a6;
import bm.AbstractC1759i8;
import bm.AbstractC1919u9;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.platform.comapi.UIMsg;
import com.github.gzuliyujiang.imagepicker.AbstractC8517g;
import com.github.gzuliyujiang.imagepicker.C8511a;
import com.github.gzuliyujiang.imagepicker.CropImageView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.qix.library.bean.BadgeInfoReturn;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import jo.C15098b;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16505e;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p009a8.C0154h;
import p009a8.C0162p;
import p016an.AbstractC0359d;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p300e7.C13290a;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
import p363h7.C14177a;
import p402j1.C14715a;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17762r;
import p585ql.C17774x;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.InterfaceC18164a;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;
import p789zl.C21306n0;
import p789zl.C21307o;
import pk.EnumC17471d;
import za.C21124d;

/* JADX INFO: renamed from: cn.t5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2472t5 extends AbstractC1636e<AbstractC1645a6> {

    /* JADX INFO: renamed from: o */
    public static final b f11523o = new b(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f11524i;

    /* JADX INFO: renamed from: j */
    public C2427o0 f11525j;

    /* JADX INFO: renamed from: k */
    public C2368g6 f11526k;

    /* JADX INFO: renamed from: l */
    public Bitmap f11527l;

    /* JADX INFO: renamed from: m */
    public Runnable f11528m;

    /* JADX INFO: renamed from: n */
    public final AbstractC13451b<Intent> f11529n;

    /* JADX INFO: renamed from: cn.t5$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f11530a;

        /* JADX INFO: renamed from: b */
        public final int f11531b;

        /* JADX INFO: renamed from: c */
        public final int f11532c;

        /* JADX INFO: renamed from: d */
        public final int f11533d;

        public a(int i10, int i11, int i12, int i13) {
            this.f11530a = i10;
            this.f11531b = i11;
            this.f11532c = i12;
            this.f11533d = i13;
        }

        /* JADX INFO: renamed from: a */
        public final int m10540a() {
            return this.f11533d;
        }

        /* JADX INFO: renamed from: b */
        public final int m10541b() {
            return this.f11532c;
        }

        /* JADX INFO: renamed from: c */
        public final int m10542c() {
            return this.f11531b;
        }

        /* JADX INFO: renamed from: d */
        public final int m10543d() {
            return this.f11530a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11530a == aVar.f11530a && this.f11531b == aVar.f11531b && this.f11532c == aVar.f11532c && this.f11533d == aVar.f11533d;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.f11530a) * 31) + Integer.hashCode(this.f11531b)) * 31) + Integer.hashCode(this.f11532c)) * 31) + Integer.hashCode(this.f11533d);
        }

        public String toString() {
            return "BadgeTargetSize(requestedWidth=" + this.f11530a + ", requestedHeight=" + this.f11531b + ", alignedWidth=" + this.f11532c + ", alignedHeight=" + this.f11533d + ")";
        }
    }

    /* JADX INFO: renamed from: cn.t5$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11534a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11535b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f11536c;

        static {
            int[] iArr = new int[C2504x5.b.values().length];
            try {
                iArr[C2504x5.b.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2504x5.b.PUSHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2504x5.b.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2504x5.b.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11534a = iArr;
            int[] iArr2 = new int[C2427o0.c.values().length];
            try {
                iArr2[C2427o0.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C2427o0.c.FETCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C2427o0.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C2427o0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[C2427o0.c.TIMEOUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            f11535b = iArr2;
            int[] iArr3 = new int[C2427o0.h.values().length];
            try {
                iArr3[C2427o0.h.ACTIVE_SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[C2427o0.h.INACTIVE_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[C2427o0.h.ACTIVE_ADD_DEVICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            f11536c = iArr3;
        }
    }

    /* JADX INFO: renamed from: cn.t5$d */
    public static final class d implements OnPermissionCallback {
        public d() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            Toast.makeText(C2472t5.this.requireContext(), C2472t5.this.getString(R.string.badge_error_storage_permission), 0).show();
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C2472t5.this.m10526Q0();
            }
        }
    }

    /* JADX INFO: renamed from: cn.t5$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$composeFinalImageWithStickers$2", m71961f = "SingleImageFragment.kt", m71962l = {653, 670, 687}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11538h;

        /* JADX INFO: renamed from: i */
        public Object f11539i;

        /* JADX INFO: renamed from: j */
        public Object f11540j;

        /* JADX INFO: renamed from: k */
        public Object f11541k;

        /* JADX INFO: renamed from: l */
        public Object f11542l;

        /* JADX INFO: renamed from: m */
        public Object f11543m;

        /* JADX INFO: renamed from: n */
        public Object f11544n;

        /* JADX INFO: renamed from: o */
        public long f11545o;

        /* JADX INFO: renamed from: p */
        public boolean f11546p;

        /* JADX INFO: renamed from: q */
        public int f11547q;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2472t5.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:113:0x031d A[Catch: Exception -> 0x0033, TryCatch #7 {Exception -> 0x0033, blocks: (B:8:0x002c, B:105:0x02e1, B:110:0x02f1, B:111:0x0317, B:113:0x031d, B:115:0x0329, B:117:0x032f, B:92:0x02a2, B:96:0x02ab, B:98:0x02b3, B:100:0x02ba, B:102:0x02c2), top: B:136:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x032f A[Catch: Exception -> 0x0033, TRY_LEAVE, TryCatch #7 {Exception -> 0x0033, blocks: (B:8:0x002c, B:105:0x02e1, B:110:0x02f1, B:111:0x0317, B:113:0x031d, B:115:0x0329, B:117:0x032f, B:92:0x02a2, B:96:0x02ab, B:98:0x02b3, B:100:0x02ba, B:102:0x02c2), top: B:136:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:119:0x036b A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:140:0x0329 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:142:0x0317 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x01ea A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:147:0x01d8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:0x015d  */
        /* JADX WARN: Code duplicated, block: B:52:0x0163  */
        /* JADX WARN: Code duplicated, block: B:65:0x01de A[Catch: Exception -> 0x01ee, TryCatch #0 {Exception -> 0x01ee, blocks: (B:59:0x018d, B:62:0x01c1, B:63:0x01d8, B:65:0x01de, B:67:0x01ea, B:72:0x01f6, B:89:0x0287, B:90:0x028a, B:60:0x01b8, B:87:0x0285), top: B:124:0x018d, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x01f6 A[Catch: Exception -> 0x01ee, TRY_LEAVE, TryCatch #0 {Exception -> 0x01ee, blocks: (B:59:0x018d, B:62:0x01c1, B:63:0x01d8, B:65:0x01de, B:67:0x01ea, B:72:0x01f6, B:89:0x0287, B:90:0x028a, B:60:0x01b8, B:87:0x0285), top: B:124:0x018d, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0224  */
        /* JADX WARN: Code duplicated, block: B:78:0x022c A[Catch: Exception -> 0x0268, TryCatch #4 {Exception -> 0x0268, blocks: (B:76:0x0225, B:78:0x022c, B:82:0x026a), top: B:131:0x0225 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x026a A[Catch: Exception -> 0x0268, TRY_LEAVE, TryCatch #4 {Exception -> 0x0268, blocks: (B:76:0x0225, B:78:0x022c, B:82:0x026a), top: B:131:0x0225 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x0281  */
        /* JADX WARN: Code duplicated, block: B:94:0x02a8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:96:0x02ab A[Catch: Exception -> 0x0033, TryCatch #7 {Exception -> 0x0033, blocks: (B:8:0x002c, B:105:0x02e1, B:110:0x02f1, B:111:0x0317, B:113:0x031d, B:115:0x0329, B:117:0x032f, B:92:0x02a2, B:96:0x02ab, B:98:0x02b3, B:100:0x02ba, B:102:0x02c2), top: B:136:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x02b3 A[Catch: Exception -> 0x0033, TryCatch #7 {Exception -> 0x0033, blocks: (B:8:0x002c, B:105:0x02e1, B:110:0x02f1, B:111:0x0317, B:113:0x031d, B:115:0x0329, B:117:0x032f, B:92:0x02a2, B:96:0x02ab, B:98:0x02b3, B:100:0x02ba, B:102:0x02c2), top: B:136:0x0014 }] */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x02de, code lost:
        
            if (r3 == r6) goto L104;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:117:0x032f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:78:0x022c, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String value;
            long jCurrentTimeMillis;
            File file;
            a aVarM10524D0;
            long j10;
            a aVar;
            Bitmap bitmapDecodeFile;
            Object objM9966s;
            File file2;
            Bitmap bitmap;
            a aVar2;
            String str;
            long j11;
            long j12;
            File file3;
            Bitmap bitmap2;
            Bitmap bitmapM10536o0;
            File file4;
            FileOutputStream fileOutputStream;
            boolean zCompress;
            File file5;
            Object objM10528W0;
            Bitmap bitmapDecodeFile2;
            C2368g6 c2368g6;
            C2368g6 c2368g7;
            Object objM9966s2;
            File file6;
            File file7;
            a aVar3;
            Bitmap bitmap3;
            boolean zM10505m0;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11547q;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    value = C2472t5.this.m10537q0().m10669W().getValue();
                    if (value == null || value.length() == 0) {
                        C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80959n("Image path is empty", new Object[0]);
                        return null;
                    }
                    jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
                    file = new File(C2472t5.this.requireContext().getFilesDir(), "my_images/f_" + jCurrentTimeMillis + ".jpg");
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        C13431b.m71954a(parentFile.mkdirs());
                    }
                    aVarM10524D0 = C2472t5.this.m10524D0();
                    try {
                        bitmapDecodeFile = BitmapFactory.decodeFile(value);
                        if (bitmapDecodeFile == null) {
                            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80954b("Cannot read original image: " + value, new Object[0]);
                            aVar2 = aVarM10524D0;
                            str = value;
                            j11 = jCurrentTimeMillis;
                            file3 = file;
                            bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                            if (bitmapDecodeFile2 == null) {
                                return null;
                            }
                            c2368g6 = C2472t5.this.f11526k;
                            if (c2368g6 == null) {
                            }
                            file7 = file3;
                            aVar3 = aVar2;
                            bitmap3 = bitmapDecodeFile2;
                        } else {
                            C2368g6 c2368g8 = C2472t5.this.f11526k;
                            if (c2368g8 == null || !c2368g8.m9967t()) {
                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("No stickers, using original image", new Object[0]);
                            } else {
                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Composing stickers over image", new Object[0]);
                                C2368g6 c2368g9 = C2472t5.this.f11526k;
                                if (c2368g9 != null) {
                                    this.f11538h = value;
                                    this.f11539i = file;
                                    this.f11540j = aVarM10524D0;
                                    this.f11541k = bitmapDecodeFile;
                                    this.f11545o = jCurrentTimeMillis;
                                    this.f11547q = 1;
                                    objM9966s = c2368g9.m9966s(bitmapDecodeFile, this);
                                    if (objM9966s != objM10689f) {
                                        file2 = file;
                                        bitmap = bitmapDecodeFile;
                                        bitmap2 = (Bitmap) objM9966s;
                                        if (bitmap2 == null) {
                                            File file8 = file2;
                                            bitmapDecodeFile = bitmap;
                                            file = file8;
                                        } else {
                                            j12 = jCurrentTimeMillis;
                                            aVar = aVarM10524D0;
                                            str = value;
                                            file3 = file2;
                                        }
                                        j11 = j12;
                                        bitmapM10536o0 = C2472t5.this.m10536o0(bitmap2);
                                        file4 = new File(C2472t5.this.requireContext().getFilesDir(), "my_images/tmp_f_" + j11 + ".png");
                                        fileOutputStream = new FileOutputStream(file4);
                                        zCompress = bitmapM10536o0.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                        C15099c.m78093a(fileOutputStream, null);
                                        for (Bitmap bitmap4 : C20771a0.m97526R(C20803r.m97728o(bitmapM10536o0, bitmap2, bitmap))) {
                                            if (!bitmap4.isRecycled()) {
                                                bitmap4.recycle();
                                            }
                                        }
                                        if (zCompress) {
                                            C2472t5 c2472t5 = C2472t5.this;
                                            this.f11538h = str;
                                            this.f11539i = file3;
                                            this.f11540j = aVar;
                                            this.f11541k = C13441l.m71974a(bitmap);
                                            this.f11542l = C13441l.m71974a(bitmap2);
                                            this.f11543m = C13441l.m71974a(bitmapM10536o0);
                                            this.f11544n = file4;
                                            this.f11545o = j11;
                                            this.f11546p = zCompress;
                                            this.f11547q = 2;
                                            file5 = file4;
                                            objM10528W0 = c2472t5.m10528W0(file5, file3, aVar, true, this);
                                            if (objM10528W0 != objM10689f) {
                                                file = file3;
                                                file6 = (File) objM10528W0;
                                                file5.delete();
                                                if (file6 != null) {
                                                    C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Sticker image saved(ffmpeg): " + aVar.m10541b() + "x" + aVar.m10540a() + " -> " + file.getPath(), new Object[0]);
                                                    return file6;
                                                }
                                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80959n("ffmpeg 转码失败，回退 Bitmap 管线", new Object[0]);
                                                aVar2 = aVar;
                                                file3 = file;
                                                bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                                if (bitmapDecodeFile2 == null) {
                                                    return null;
                                                }
                                                c2368g6 = C2472t5.this.f11526k;
                                                if (c2368g6 == null) {
                                                }
                                                file7 = file3;
                                                aVar3 = aVar2;
                                                bitmap3 = bitmapDecodeFile2;
                                            }
                                        } else {
                                            aVar2 = aVar;
                                            bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                            if (bitmapDecodeFile2 == null) {
                                                return null;
                                            }
                                            c2368g6 = C2472t5.this.f11526k;
                                            if (c2368g6 == null) {
                                            }
                                            file7 = file3;
                                            aVar3 = aVar2;
                                            bitmap3 = bitmapDecodeFile2;
                                        }
                                    }
                                }
                            }
                            bitmap2 = bitmapDecodeFile;
                            j12 = jCurrentTimeMillis;
                            file3 = file;
                            aVar = aVarM10524D0;
                            str = value;
                            bitmap = bitmap2;
                            j11 = j12;
                            bitmapM10536o0 = C2472t5.this.m10536o0(bitmap2);
                            file4 = new File(C2472t5.this.requireContext().getFilesDir(), "my_images/tmp_f_" + j11 + ".png");
                            fileOutputStream = new FileOutputStream(file4);
                            zCompress = bitmapM10536o0.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            C15099c.m78093a(fileOutputStream, null);
                            while (r10.hasNext()) {
                                if (!bitmap4.isRecycled()) {
                                    bitmap4.recycle();
                                }
                            }
                            if (zCompress) {
                                C2472t5 c2472t6 = C2472t5.this;
                                this.f11538h = str;
                                this.f11539i = file3;
                                this.f11540j = aVar;
                                this.f11541k = C13441l.m71974a(bitmap);
                                this.f11542l = C13441l.m71974a(bitmap2);
                                this.f11543m = C13441l.m71974a(bitmapM10536o0);
                                this.f11544n = file4;
                                this.f11545o = j11;
                                this.f11546p = zCompress;
                                this.f11547q = 2;
                                file5 = file4;
                                objM10528W0 = c2472t6.m10528W0(file5, file3, aVar, true, this);
                                if (objM10528W0 != objM10689f) {
                                    file = file3;
                                    file6 = (File) objM10528W0;
                                    file5.delete();
                                    if (file6 != null) {
                                        C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Sticker image saved(ffmpeg): " + aVar.m10541b() + "x" + aVar.m10540a() + " -> " + file.getPath(), new Object[0]);
                                        return file6;
                                    }
                                    C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80959n("ffmpeg 转码失败，回退 Bitmap 管线", new Object[0]);
                                    aVar2 = aVar;
                                    file3 = file;
                                    bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                    if (bitmapDecodeFile2 == null) {
                                        return null;
                                    }
                                    c2368g6 = C2472t5.this.f11526k;
                                    if (c2368g6 == null) {
                                    }
                                    file7 = file3;
                                    aVar3 = aVar2;
                                    bitmap3 = bitmapDecodeFile2;
                                }
                            } else {
                                aVar2 = aVar;
                                bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                if (bitmapDecodeFile2 == null) {
                                    return null;
                                }
                                c2368g6 = C2472t5.this.f11526k;
                                if (c2368g6 == null) {
                                }
                                file7 = file3;
                                aVar3 = aVar2;
                                bitmap3 = bitmapDecodeFile2;
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        j10 = jCurrentTimeMillis;
                        aVar = aVarM10524D0;
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    j10 = this.f11545o;
                    bitmap = (Bitmap) this.f11541k;
                    a aVar4 = (a) this.f11540j;
                    file2 = (File) this.f11539i;
                    String str2 = (String) this.f11538h;
                    try {
                        C20234p.m95621b(obj);
                        jCurrentTimeMillis = j10;
                        aVarM10524D0 = aVar4;
                        value = str2;
                        objM9966s = obj;
                        try {
                            bitmap2 = (Bitmap) objM9966s;
                            if (bitmap2 == null) {
                                File file9 = file2;
                                bitmapDecodeFile = bitmap;
                                file = file9;
                                bitmap2 = bitmapDecodeFile;
                                j12 = jCurrentTimeMillis;
                                file3 = file;
                                aVar = aVarM10524D0;
                                str = value;
                                bitmap = bitmap2;
                            } else {
                                j12 = jCurrentTimeMillis;
                                aVar = aVarM10524D0;
                                str = value;
                                file3 = file2;
                            }
                            j11 = j12;
                            try {
                                bitmapM10536o0 = C2472t5.this.m10536o0(bitmap2);
                                file4 = new File(C2472t5.this.requireContext().getFilesDir(), "my_images/tmp_f_" + j11 + ".png");
                                fileOutputStream = new FileOutputStream(file4);
                                try {
                                    zCompress = bitmapM10536o0.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                    C15099c.m78093a(fileOutputStream, null);
                                    while (r10.hasNext()) {
                                        if (!bitmap4.isRecycled()) {
                                            bitmap4.recycle();
                                        }
                                    }
                                    if (zCompress) {
                                        C2472t5 c2472t7 = C2472t5.this;
                                        this.f11538h = str;
                                        this.f11539i = file3;
                                        this.f11540j = aVar;
                                        this.f11541k = C13441l.m71974a(bitmap);
                                        this.f11542l = C13441l.m71974a(bitmap2);
                                        this.f11543m = C13441l.m71974a(bitmapM10536o0);
                                        this.f11544n = file4;
                                        this.f11545o = j11;
                                        this.f11546p = zCompress;
                                        this.f11547q = 2;
                                        file5 = file4;
                                        objM10528W0 = c2472t7.m10528W0(file5, file3, aVar, true, this);
                                        if (objM10528W0 != objM10689f) {
                                            file = file3;
                                            file6 = (File) objM10528W0;
                                            file5.delete();
                                            if (file6 != null) {
                                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Sticker image saved(ffmpeg): " + aVar.m10541b() + "x" + aVar.m10540a() + " -> " + file.getPath(), new Object[0]);
                                                return file6;
                                            }
                                            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80959n("ffmpeg 转码失败，回退 Bitmap 管线", new Object[0]);
                                            aVar2 = aVar;
                                            file3 = file;
                                            bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                            if (bitmapDecodeFile2 == null) {
                                                return null;
                                            }
                                            c2368g6 = C2472t5.this.f11526k;
                                            if (c2368g6 == null) {
                                            }
                                            file7 = file3;
                                            aVar3 = aVar2;
                                            bitmap3 = bitmapDecodeFile2;
                                        }
                                    } else {
                                        aVar2 = aVar;
                                        bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                        if (bitmapDecodeFile2 == null) {
                                            return null;
                                        }
                                        c2368g6 = C2472t5.this.f11526k;
                                        if (c2368g6 == null) {
                                        }
                                        file7 = file3;
                                        aVar3 = aVar2;
                                        bitmap3 = bitmapDecodeFile2;
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        C15099c.m78093a(fileOutputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                file = file3;
                                j10 = j11;
                                value = str;
                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e, "composeFinalImageWithStickers ffmpeg path failed, fallback", new Object[0]);
                                str = value;
                                j11 = j10;
                                aVar2 = aVar;
                                file3 = file;
                                bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                                if (bitmapDecodeFile2 == null) {
                                    return null;
                                }
                                c2368g6 = C2472t5.this.f11526k;
                                if (c2368g6 == null) {
                                }
                                file7 = file3;
                                aVar3 = aVar2;
                                bitmap3 = bitmapDecodeFile2;
                                Bitmap bitmapM10522B0 = C2472t5.this.m10522B0(bitmapDecodeFile2, aVar3);
                                zM10505m0 = C2472t5.this.m10505m0(bitmapM10522B0, file7, C2490w.f11666a.m10578c());
                                for (Bitmap bitmap5 : C20771a0.m97526R(C20803r.m97728o(bitmapM10522B0, bitmapDecodeFile2, bitmap3))) {
                                    if (!bitmap5.isRecycled()) {
                                        bitmap5.recycle();
                                    }
                                }
                                if (zM10505m0) {
                                    return null;
                                }
                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Sticker image saved: " + aVar3.m10541b() + "x" + aVar3.m10540a() + " -> " + file7.getPath(), new Object[0]);
                                return file7;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            j10 = jCurrentTimeMillis;
                            aVar = aVarM10524D0;
                            file = file2;
                            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e, "composeFinalImageWithStickers ffmpeg path failed, fallback", new Object[0]);
                            str = value;
                            j11 = j10;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        aVar = aVar4;
                        file = file2;
                        value = str2;
                    }
                    return objM10689f;
                }
                if (i10 == 2) {
                    j10 = this.f11545o;
                    File file10 = (File) this.f11544n;
                    aVar = (a) this.f11540j;
                    file = (File) this.f11539i;
                    value = (String) this.f11538h;
                    try {
                        C20234p.m95621b(obj);
                        str = value;
                        j11 = j10;
                        file5 = file10;
                        objM10528W0 = obj;
                        try {
                            file6 = (File) objM10528W0;
                            file5.delete();
                            if (file6 != null) {
                                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Sticker image saved(ffmpeg): " + aVar.m10541b() + "x" + aVar.m10540a() + " -> " + file.getPath(), new Object[0]);
                                return file6;
                            }
                            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80959n("ffmpeg 转码失败，回退 Bitmap 管线", new Object[0]);
                            aVar2 = aVar;
                            file3 = file;
                            bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                            if (bitmapDecodeFile2 == null) {
                                return null;
                            }
                            c2368g6 = C2472t5.this.f11526k;
                            if (c2368g6 == null && c2368g6.m9967t() && (c2368g7 = C2472t5.this.f11526k) != null) {
                                this.f11538h = C13441l.m71974a(str);
                                this.f11539i = file3;
                                this.f11540j = aVar2;
                                this.f11541k = bitmapDecodeFile2;
                                this.f11542l = null;
                                this.f11543m = null;
                                this.f11544n = null;
                                this.f11545o = j11;
                                this.f11547q = 3;
                                objM9966s2 = c2368g7.m9966s(bitmapDecodeFile2, this);
                            } else {
                                file7 = file3;
                                aVar3 = aVar2;
                                bitmap3 = bitmapDecodeFile2;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            j10 = j11;
                            value = str;
                            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e, "composeFinalImageWithStickers ffmpeg path failed, fallback", new Object[0]);
                            str = value;
                            j11 = j10;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e, "composeFinalImageWithStickers ffmpeg path failed, fallback", new Object[0]);
                        str = value;
                        j11 = j10;
                    }
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bitmapDecodeFile2 = (Bitmap) this.f11541k;
                    aVar2 = (a) this.f11540j;
                    file3 = (File) this.f11539i;
                    C20234p.m95621b(obj);
                    objM9966s2 = obj;
                }
                Bitmap bitmap6 = (Bitmap) objM9966s2;
                if (bitmap6 == null) {
                    file7 = file3;
                    aVar3 = aVar2;
                    bitmap3 = bitmapDecodeFile2;
                } else {
                    a aVar5 = aVar2;
                    bitmap3 = bitmapDecodeFile2;
                    bitmapDecodeFile2 = bitmap6;
                    file7 = file3;
                    aVar3 = aVar5;
                }
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e, "composeFinalImageWithStickers ffmpeg path failed, fallback", new Object[0]);
                str = value;
                j11 = j10;
                aVar2 = aVar;
                file3 = file;
                bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                if (bitmapDecodeFile2 == null) {
                    return null;
                }
                c2368g6 = C2472t5.this.f11526k;
                if (c2368g6 == null) {
                }
                file7 = file3;
                aVar3 = aVar2;
                bitmap3 = bitmapDecodeFile2;
                Bitmap bitmapM10522B1 = C2472t5.this.m10522B0(bitmapDecodeFile2, aVar3);
                zM10505m0 = C2472t5.this.m10505m0(bitmapM10522B1, file7, C2490w.f11666a.m10578c());
                while (r0.hasNext()) {
                    if (!bitmap5.isRecycled()) {
                        bitmap5.recycle();
                    }
                }
                if (zM10505m0) {
                    return null;
                }
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("Sticker image saved: " + aVar3.m10541b() + "x" + aVar3.m10540a() + " -> " + file7.getPath(), new Object[0]);
                return file7;
            } catch (Exception e16) {
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e16, "composeFinalImageWithStickers failed", new Object[0]);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: cn.t5$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment", m71961f = "SingleImageFragment.kt", m71962l = {1377}, m71963m = "ensureBadgeParamsReady")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f11549h;

        /* JADX INFO: renamed from: i */
        public int f11550i;

        /* JADX INFO: renamed from: j */
        public int f11551j;

        /* JADX INFO: renamed from: k */
        public int f11552k;

        /* JADX INFO: renamed from: l */
        public int f11553l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f11554m;

        /* JADX INFO: renamed from: o */
        public int f11556o;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f11554m = obj;
            this.f11556o |= Integer.MIN_VALUE;
            return C2472t5.this.m10535n0(this);
        }
    }

    /* JADX INFO: renamed from: cn.t5$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$handleDeleteItem$1", m71961f = "SingleImageFragment.kt", m71962l = {1170, 1176}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11557h;

        /* JADX INFO: renamed from: i */
        public int f11558i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11559j;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C16505e f11561l;

        /* JADX INFO: renamed from: cn.t5$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$handleDeleteItem$1$3", m71961f = "SingleImageFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11562h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2472t5 f11563i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2472t5 c2472t5, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11563i = c2472t5;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11563i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f11562h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                String strM10466F0 = this.f11563i.m10466F0(R.string.badge_delete_fail);
                if (strM10466F0 == null) {
                    return C20221e0.f100007a;
                }
                PopTip.show(strM10466F0).iconError();
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C16505e c16505e, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11561l = c16505e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            g gVar = C2472t5.this.new g(this.f11561l, interfaceC2014e);
            gVar.f11559j = obj;
            return gVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0134, code lost:
        
            if (p766yo.C20842g.m97842g(r0, r1, r11) == r3) goto L35;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f11559j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11558i;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("开始删除历史记录：id=" + this.f11561l.m82956a() + ", previewPath=" + this.f11561l.m82959d(), new Object[0]);
                C16505e c16505e = this.f11561l;
                try {
                    C20233o.a aVar = C20233o.f100018b;
                    C20233o.m95611b(C13431b.m71954a(new File(c16505e.m82959d()).delete()));
                } catch (Throwable th2) {
                    C20233o.a aVar2 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th2));
                }
                C16505e c16505e2 = this.f11561l;
                try {
                    if (!C15526s.m79938b(c16505e2.m82960e(), c16505e2.m82959d())) {
                        new File(c16505e2.m82960e()).delete();
                    }
                    C20233o.m95611b(C20221e0.f100007a);
                } catch (Throwable th3) {
                    C20233o.a aVar3 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th3));
                }
                C17774x c17774x = new C17774x();
                int iM82956a = this.f11561l.m82956a();
                this.f11559j = C13441l.m71974a(interfaceC20877n0);
                this.f11558i = 1;
                if (c17774x.m86983a(iM82956a, this) == objM10689f) {
                    return objM10689f;
                }
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("历史记录删除成功：id=" + this.f11561l.m82956a(), new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e10, "删除历史记录失败：id=" + this.f11561l.m82956a(), new Object[0]);
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar4 = new a(C2472t5.this, null);
                this.f11559j = C13441l.m71974a(interfaceC20877n0);
                this.f11557h = C13441l.m71974a(e10);
                this.f11558i = 2;
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.t5$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$observe$1", m71961f = "SingleImageFragment.kt", m71962l = {112}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11564h;

        /* JADX INFO: renamed from: cn.t5$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$observe$1$1", m71961f = "SingleImageFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11566h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f11567i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2472t5 f11568j;

            /* JADX INFO: renamed from: cn.t5$h$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$observe$1$1$1", m71961f = "SingleImageFragment.kt", m71962l = {115}, m71963m = "invokeSuspend")
            public static final class C21485a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11569h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2472t5 f11570i;

                /* JADX INFO: renamed from: cn.t5$h$a$a$a, reason: collision with other inner class name */
                public static final class C21486a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2472t5 f11571a;

                    public C21486a(C2472t5 c2472t5) {
                        this.f11571a = c2472t5;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m10545a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11571a.m10530b1(z10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m10545a(((Boolean) obj).booleanValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21485a(C2472t5 c2472t5, InterfaceC2014e<? super C21485a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11570i = c2472t5;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21485a(this.f11570i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21485a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11569h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Boolean> interfaceC2041k0M10673a0 = this.f11570i.m10537q0().m10673a0();
                        C21486a c21486a = new C21486a(this.f11570i);
                        this.f11569h = 1;
                        if (interfaceC2041k0M10673a0.mo1397a(c21486a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    C19620j0.m93943a();
                    return null;
                }
            }

            /* JADX INFO: renamed from: cn.t5$h$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$observe$1$1$2", m71961f = "SingleImageFragment.kt", m71962l = {UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11572h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2472t5 f11573i;

                /* JADX INFO: renamed from: cn.t5$h$a$b$a, reason: collision with other inner class name */
                public static final class C21487a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2472t5 f11574a;

                    public C21487a(C2472t5 c2472t5) {
                        this.f11574a = c2472t5;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m10546a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11574a.m10493Z0(i10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m10546a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C2472t5 c2472t5, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11573i = c2472t5;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f11573i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11572h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M10670X = this.f11573i.m10537q0().m10670X();
                        C21487a c21487a = new C21487a(this.f11573i);
                        this.f11572h = 1;
                        if (interfaceC2041k0M10670X.mo1397a(c21487a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    C19620j0.m93943a();
                    return null;
                }
            }

            /* JADX INFO: renamed from: cn.t5$h$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$observe$1$1$3", m71961f = "SingleImageFragment.kt", m71962l = {129}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11575h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2472t5 f11576i;

                /* JADX INFO: renamed from: cn.t5$h$a$c$a, reason: collision with other inner class name */
                public static final class C21488a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2472t5 f11577a;

                    public C21488a(C2472t5 c2472t5) {
                        this.f11577a = c2472t5;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C2504x5.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11577a.m10529a1(bVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C2472t5 c2472t5, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11576i = c2472t5;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f11576i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11575h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C2504x5.b> interfaceC2041k0M10671Y = this.f11576i.m10537q0().m10671Y();
                        C21488a c21488a = new C21488a(this.f11576i);
                        this.f11575h = 1;
                        if (interfaceC2041k0M10671Y.mo1397a(c21488a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    C19620j0.m93943a();
                    return null;
                }
            }

            /* JADX INFO: renamed from: cn.t5$h$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$observe$1$1$4", m71961f = "SingleImageFragment.kt", m71962l = {136}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11578h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2472t5 f11579i;

                /* JADX INFO: renamed from: cn.t5$h$a$d$a, reason: collision with other inner class name */
                public static final class C21489a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2472t5 f11580a;

                    public C21489a(C2472t5 c2472t5) {
                        this.f11580a = c2472t5;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C2504x5.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11580a.m10539x0(cVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(C2472t5 c2472t5, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11579i = c2472t5;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f11579i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11578h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<C2504x5.c> uiEvents = this.f11579i.m10537q0().getUiEvents();
                        C21489a c21489a = new C21489a(this.f11579i);
                        this.f11578h = 1;
                        if (uiEvents.mo1397a(c21489a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    C19620j0.m93943a();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2472t5 c2472t5, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11568j = c2472t5;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f11568j, interfaceC2014e);
                aVar.f11567i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f11567i;
                C2524c.m10689f();
                if (this.f11566h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21485a(this.f11568j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f11568j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f11568j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f11568j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2472t5.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11564h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C2472t5.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C2472t5.this, null);
                this.f11564h = 1;
                if (C1030g0.m5278b(viewLifecycleOwner, bVar, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.t5$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$performNormalSync$1", m71961f = "SingleImageFragment.kt", m71962l = {954, 959, 968}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f11581h;

        /* JADX INFO: renamed from: i */
        public int f11582i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2427o0 f11584k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f11585l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C2427o0 c2427o0, String str, InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11584k = c2427o0;
            this.f11585l = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2472t5.this.new i(this.f11584k, this.f11585l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0079 A[Catch: all -> 0x001b, Exception -> 0x001e, Merged into TryCatch #1 {all -> 0x001b, Exception -> 0x001e, blocks: (B:8:0x0016, B:47:0x00b4, B:16:0x0028, B:38:0x0075, B:40:0x0079, B:43:0x009f, B:45:0x00a9, B:17:0x002c, B:26:0x004d, B:29:0x0057, B:31:0x005f, B:32:0x0066, B:35:0x006c, B:23:0x0042), top: B:53:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:43:0x009f A[Catch: all -> 0x001b, Exception -> 0x001e, Merged into TryCatch #1 {all -> 0x001b, Exception -> 0x001e, blocks: (B:8:0x0016, B:47:0x00b4, B:16:0x0028, B:38:0x0075, B:40:0x0079, B:43:0x009f, B:45:0x00a9, B:17:0x002c, B:26:0x004d, B:29:0x0057, B:31:0x005f, B:32:0x0066, B:35:0x006c, B:23:0x0042), top: B:53:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[Catch: all -> 0x001b, Exception -> 0x001e, Merged into TryCatch #1 {all -> 0x001b, Exception -> 0x001e, blocks: (B:8:0x0016, B:47:0x00b4, B:16:0x0028, B:38:0x0075, B:40:0x0079, B:43:0x009f, B:45:0x00a9, B:17:0x002c, B:26:0x004d, B:29:0x0057, B:31:0x005f, B:32:0x0066, B:35:0x006c, B:23:0x0042), top: B:53:0x000a }, TRY_LEAVE] */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
        
            if (r1.m10240C0(r4, r6) == r0) goto L42;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            File file;
            String strM10466F0;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11582i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String strM10466F1 = C2472t5.this.m10466F0(R.string.badge_processing);
                    if (strM10466F1 == null) {
                        strM10466F1 = "";
                    }
                    WaitDialog.show(strM10466F1);
                    C2472t5 c2472t5 = C2472t5.this;
                    this.f11582i = 1;
                    obj = c2472t5.m10535n0(this);
                    if (obj == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    C20234p.m95621b(obj);
                    file = (File) obj;
                    if (file != null) {
                        C2427o0 c2427o0 = this.f11584k;
                        String str = this.f11585l;
                        String absolutePath = file.getAbsolutePath();
                        absolutePath.getClass();
                        c2427o0.m10241D0(0, str, absolutePath);
                        C2427o0 c2427o1 = this.f11584k;
                        String absolutePath2 = file.getAbsolutePath();
                        absolutePath2.getClass();
                        this.f11581h = C13441l.m71974a(file);
                        this.f11582i = 3;
                    } else {
                        strM10466F0 = C2472t5.this.m10466F0(R.string.badge_error_processing_failed);
                        if (strM10466F0 != null) {
                            PopTip.show(strM10466F0).iconError();
                        }
                    }
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C2472t5 c2472t6 = C2472t5.this;
                if (!zBooleanValue) {
                    String strM10466F2 = c2472t6.m10466F0(R.string.badge_params_not_synced);
                    if (strM10466F2 != null) {
                        PopTip.show(strM10466F2).iconError();
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    WaitDialog.dismiss();
                    return c20221e0;
                }
                this.f11582i = 2;
                obj = c2472t6.m10534l0(this);
                if (obj != objM10689f) {
                    file = (File) obj;
                    if (file != null) {
                        C2427o0 c2427o2 = this.f11584k;
                        String str2 = this.f11585l;
                        String absolutePath3 = file.getAbsolutePath();
                        absolutePath3.getClass();
                        c2427o2.m10241D0(0, str2, absolutePath3);
                        C2427o0 c2427o3 = this.f11584k;
                        String absolutePath4 = file.getAbsolutePath();
                        absolutePath4.getClass();
                        this.f11581h = C13441l.m71974a(file);
                        this.f11582i = 3;
                    } else {
                        strM10466F0 = C2472t5.this.m10466F0(R.string.badge_error_processing_failed);
                        if (strM10466F0 != null) {
                            PopTip.show(strM10466F0).iconError();
                        }
                    }
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e10, "图片合成过程中发生错误", new Object[0]);
                PopTip.show(C2472t5.this.m10466F0(R.string.badge_error_processing_failed)).iconError();
            } finally {
                WaitDialog.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: cn.t5$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$saveHiResPreviewImage$2", m71961f = "SingleImageFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11586h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f11588j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Uri uri, InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11588j = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2472t5.this.new j(this.f11588j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f11586h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                File file = new File(C2472t5.this.requireContext().getFilesDir(), "my_images");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, "h_" + (System.currentTimeMillis() / ((long) 1000)) + ".jpg");
                InputStream inputStreamOpenInputStream = C2472t5.this.requireContext().getContentResolver().openInputStream(this.f11588j);
                if (inputStreamOpenInputStream == null) {
                    file2.delete();
                    return null;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                        C15099c.m78093a(fileOutputStream, null);
                        C15099c.m78093a(inputStreamOpenInputStream, null);
                        return file2;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C15099c.m78093a(inputStreamOpenInputStream, th4);
                        throw th5;
                    }
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80955c(e10, "保存高清预览图失败", new Object[0]);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: cn.t5$k */
    public static final class k extends AbstractC8517g {

        /* JADX INFO: renamed from: cn.t5$k$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$selectImage$1$onCropImage$1", m71961f = "SingleImageFragment.kt", m71962l = {466}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11590h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2472t5 f11591i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f11592j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2472t5 c2472t5, Uri uri, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11591i = c2472t5;
                this.f11592j = uri;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11591i, this.f11592j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11590h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C2472t5 c2472t5 = this.f11591i;
                    Uri uri = this.f11592j;
                    this.f11590h = 1;
                    obj = c2472t5.m10525N0(uri, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                File file = (File) obj;
                if (file != null) {
                    C15836a.f84054a.m80962q(this.f11591i.m8332m()).mo80953a("高清预览图保存完成：" + file.getPath(), new Object[0]);
                    C2504x5 c2504x5M10537q0 = this.f11591i.m10537q0();
                    Context contextRequireContext = this.f11591i.requireContext();
                    contextRequireContext.getClass();
                    Uri uriFromFile = Uri.fromFile(file);
                    uriFromFile.getClass();
                    String path = file.getPath();
                    path.getClass();
                    c2504x5M10537q0.m10675c0(contextRequireContext, uriFromFile, path);
                    ImageView imageView = ((AbstractC1645a6) this.f11591i.m8331l()).f7448F;
                    imageView.getClass();
                    String path2 = file.getPath();
                    InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
                    C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(path2), imageView);
                    C1527h.m8089b(aVarM8114r, true);
                    aVarM8114r.m8051m(UIMsg.MSG_MAP_PANO_DATA);
                    C1527h.m8096i(aVarM8114r, new C13290a());
                    C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
                    C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
                    interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
                    ((AbstractC1645a6) this.f11591i.m8331l()).f7448F.setVisibility(0);
                    PopTip.show(this.f11591i.getString(R.string.badge_success_image_crop));
                } else {
                    PopTip.show(this.f11591i.getString(R.string.badge_error_processing_failed)).iconError();
                }
                return C20221e0.f100007a;
            }
        }

        public k() {
        }

        @Override // com.github.gzuliyujiang.imagepicker.AbstractC8517g
        /* JADX INFO: renamed from: a */
        public void mo10549a(C8511a c8511a) {
            a aVarM10524D0 = C2472t5.this.m10524D0();
            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("图片裁剪配置: 请求=" + aVarM10524D0.m10543d() + "x" + aVarM10524D0.m10542c() + ", 对齐后=" + aVarM10524D0.m10541b() + "x" + aVarM10524D0.m10540a(), new Object[0]);
            if (c8511a != null) {
                c8511a.m44858j(false);
                c8511a.m44854f(CropImageView.EnumC8503d.ON_TOUCH);
                c8511a.m44852d(CropImageView.EnumC8502c.RECTANGLE);
                c8511a.m44850b(aVarM10524D0.m10541b(), aVarM10524D0.m10540a());
                c8511a.m44853e(true);
                c8511a.m44861m(aVarM10524D0.m10541b() * 4, aVarM10524D0.m10540a() * 4);
                c8511a.m44857i(aVarM10524D0.m10541b(), aVarM10524D0.m10540a());
                c8511a.m44856h(2);
                c8511a.m44855g(0.05f);
                c8511a.m44863o(1.0f);
                c8511a.m44859k(Bitmap.CompressFormat.JPEG);
                c8511a.m44860l(100);
            }
        }

        @Override // com.github.gzuliyujiang.imagepicker.AbstractC8517g
        /* JADX INFO: renamed from: d */
        public void mo10550d(Uri uri) {
            if (uri == null) {
                return;
            }
            C20852i.m97865d(C1049q.m5330a(C2472t5.this), null, null, new a(C2472t5.this, uri, null), 3, null);
        }

        @Override // com.github.gzuliyujiang.imagepicker.AbstractC8517g
        /* JADX INFO: renamed from: f */
        public void mo10551f(Uri uri) {
        }
    }

    /* JADX INFO: renamed from: cn.t5$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$setupBadgeObservers$1", m71961f = "SingleImageFragment.kt", m71962l = {222}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11593h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11594i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2472t5 f11595j;

        /* JADX INFO: renamed from: cn.t5$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2472t5 f11596a;

            public a(C2472t5 c2472t5) {
                this.f11596a = c2472t5;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10552a(C2472t5 c2472t5, AbstractC0359d abstractC0359d) {
                c2472t5.m10497c1(abstractC0359d);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2472t5 c2472t5 = this.f11596a;
                c2472t5.m10471J0("updateSyncButtonByDeviceState", new InterfaceC16556a() { // from class: cn.u5
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2472t5.l.a.m10552a(c2472t5, abstractC0359d);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C2427o0 c2427o0, C2472t5 c2472t5, InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11594i = c2427o0;
            this.f11595j = c2472t5;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new l(this.f11594i, this.f11595j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11593h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M10254n0 = this.f11594i.m10254n0();
                a aVar = new a(this.f11595j);
                this.f11593h = 1;
                if (interfaceC2041k0M10254n0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: cn.t5$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$setupBadgeObservers$2", m71961f = "SingleImageFragment.kt", m71962l = {231}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11597h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11598i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2472t5 f11599j;

        /* JADX INFO: renamed from: cn.t5$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2472t5 f11600a;

            public a(C2472t5 c2472t5) {
                this.f11600a = c2472t5;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10554a(C2472t5 c2472t5, C2427o0.c cVar) {
                c2472t5.m10499d1(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2472t5 c2472t5 = this.f11600a;
                c2472t5.m10471J0("updateSyncButtonForFetchState", new InterfaceC16556a() { // from class: cn.v5
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2472t5.m.a.m10554a(c2472t5, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C2427o0 c2427o0, C2472t5 c2472t5, InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11598i = c2427o0;
            this.f11599j = c2472t5;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new m(this.f11598i, this.f11599j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11597h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0 = this.f11598i.m10251k0();
                a aVar = new a(this.f11599j);
                this.f11597h = 1;
                if (interfaceC2041k0M10251k0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: cn.t5$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$setupBadgeObservers$3", m71961f = "SingleImageFragment.kt", m71962l = {240}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11601h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11602i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2472t5 f11603j;

        /* JADX INFO: renamed from: cn.t5$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2472t5 f11604a;

            public a(C2472t5 c2472t5) {
                this.f11604a = c2472t5;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10556a(C2472t5 c2472t5, C2427o0.h hVar) {
                c2472t5.m10531e1(hVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.h hVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2472t5 c2472t5 = this.f11604a;
                c2472t5.m10471J0("updateSyncButtonState", new InterfaceC16556a() { // from class: cn.w5
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2472t5.n.a.m10556a(c2472t5, hVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C2427o0 c2427o0, C2472t5 c2472t5, InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11602i = c2427o0;
            this.f11603j = c2472t5;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new n(this.f11602i, this.f11603j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11601h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.h> interfaceC2041k0M10258r0 = this.f11602i.m10258r0();
                a aVar = new a(this.f11603j);
                this.f11601h = 1;
                if (interfaceC2041k0M10258r0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: cn.t5$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$setupHistoryList$2", m71961f = "SingleImageFragment.kt", m71962l = {914}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11605h;

        /* JADX INFO: renamed from: cn.t5$o$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageFragment$setupHistoryList$2$1", m71961f = "SingleImageFragment.kt", m71962l = {915}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11607h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2472t5 f11608i;

            /* JADX INFO: renamed from: cn.t5$o$a$a, reason: collision with other inner class name */
            public static final class C21490a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C2472t5 f11609a;

                public C21490a(C2472t5 c2472t5) {
                    this.f11609a = c2472t5;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<C16505e> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    RecyclerView recyclerView = ((AbstractC1645a6) this.f11609a.m8331l()).f7446D;
                    recyclerView.getClass();
                    C1571b.m8230o(recyclerView, list);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2472t5 c2472t5, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11608i = c2472t5;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11608i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11607h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<List<C16505e>> historyList = this.f11608i.m10537q0().getHistoryList();
                    C21490a c21490a = new C21490a(this.f11608i);
                    this.f11607h = 1;
                    if (historyList.mo1397a(c21490a, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C19620j0.m93943a();
                return null;
            }
        }

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2472t5.this.new o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11605h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C2472t5.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C2472t5.this, null);
                this.f11605h = 1;
                if (C1030g0.m5278b(viewLifecycleOwner, bVar, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.t5$p */
    public static final class p extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11610f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Fragment fragment) {
            super(0);
            this.f11610f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f11610f;
        }
    }

    /* JADX INFO: renamed from: cn.t5$q */
    public static final class q extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11611f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f11611f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f11611f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.t5$r */
    public static final class r extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f11612f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11612f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f11612f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.t5$s */
    public static final class s extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11613f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11614g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11613f = interfaceC16556a;
            this.f11614g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f11613f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11614g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: cn.t5$t */
    public static final class t extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11615f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11616g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11615f = fragment;
            this.f11616g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11616g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f11615f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: cn.t5$u */
    public static final class u implements InterfaceC18164a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f11618b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ File f11619c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC20867l<File> f11620d;

        /* JADX WARN: Multi-variable type inference failed */
        public u(int i10, File file, InterfaceC20867l<? super File> interfaceC20867l) {
            this.f11618b = i10;
            this.f11619c = file;
            this.f11620d = interfaceC20867l;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80959n("FFmpeg 图片转码被取消", new Object[0]);
            if (this.f11620d.isActive()) {
                this.f11620d.resumeWith(C20233o.m95611b(null));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C15836a.b bVarM80962q = C15836a.f84054a.m80962q(C2472t5.this.m8332m());
            if (str == null) {
                str = th2 != null ? th2.getMessage() : null;
                if (str == null) {
                    str = "";
                }
            }
            bVarM80962q.mo80954b("FFmpeg 图片转码失败: ".concat(str), new Object[0]);
            if (this.f11620d.isActive()) {
                this.f11620d.resumeWith(C20233o.m95611b(null));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C15836a.f84054a.m80962q(C2472t5.this.m8332m()).mo80953a("FFmpeg 图片转码完成: q:v=" + this.f11618b + " -> " + this.f11619c.getPath(), new Object[0]);
            if (this.f11620d.isActive()) {
                InterfaceC20867l<File> interfaceC20867l = this.f11620d;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(this.f11619c));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            super.onStatistics(c0162p);
        }
    }

    public C2472t5() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new q(new p(this)));
        this.f11524i = C1004v0.m5166b(this, C15512k0.m79893b(C2504x5.class), new r(interfaceC20227iM95604b), new s(null, interfaceC20227iM95604b), new t(this, interfaceC20227iM95604b));
        AbstractC13451b<Intent> abstractC13451bRegisterForActivityResult = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: cn.j5
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2472t5.m10461C((ActivityResult) obj);
            }
        });
        abstractC13451bRegisterForActivityResult.getClass();
        this.f11529n = abstractC13451bRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: A */
    public static C20221e0 m10458A(final C2472t5 c2472t5, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.e5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2472t5.m10517x((C2315a7.b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2315a7.b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2315a7.b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2315a7.b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: cn.f5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2472t5.m10473M((C16505e) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16505e.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16505e.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.g5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2472t5.m10470J((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.badge_item, new InterfaceC16571p() { // from class: cn.h5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2472t5.m10510t(this.f10937a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.delete_iv, new InterfaceC16571p() { // from class: cn.i5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2472t5.m10462D(this.f10972a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.videoSelectionArea, new InterfaceC16571p() { // from class: cn.k5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2472t5.m10467G(this.f11078a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A0 */
    private final void m10459A0() {
        C2427o0 c2427o0 = this.f11525j;
        if (c2427o0 == null) {
            return;
        }
        String value = m10537q0().m10669W().getValue();
        if (value == null || value.length() == 0) {
            PopTip.show(m10466F0(R.string.badge_error_image_crop_required)).iconError();
        } else {
            C20852i.m97865d(C1049q.m5330a(this), null, null, new i(c2427o0, value, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m10460B(C2472t5 c2472t5, View view) {
        c2472t5.m10516w0();
    }

    /* JADX INFO: renamed from: C */
    public static void m10461C(ActivityResult activityResult) {
        activityResult.getClass();
    }

    /* JADX INFO: renamed from: D */
    public static C20221e0 m10462D(C2472t5 c2472t5, C19275e.a aVar, int i10) {
        aVar.getClass();
        try {
            c2472t5.m10538u0((C16505e) aVar.m93082k(), aVar.m93083l());
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80955c(e10, "删除按钮点击处理失败", new Object[0]);
            String strM10466F0 = c2472t5.m10466F0(R.string.badge_delete_fail);
            if (strM10466F0 == null) {
                strM10466F0 = "";
            }
            PopTip.show(strM10466F0).iconError();
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static void m10463E(C2472t5 c2472t5) {
        Context context = c2472t5.getContext();
        if (!c2472t5.isAdded() || context == null || c2472t5.f7346e == 0) {
            C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80959n("Fragment已销毁，跳过贴纸容器边界绑定", new Object[0]);
            return;
        }
        try {
            float f10 = context.getResources().getDisplayMetrics().density * 9.0f;
            C2368g6 c2368g6 = c2472t5.f11526k;
            if (c2368g6 != null) {
                ImageView imageView = ((AbstractC1645a6) c2472t5.m8331l()).f7448F;
                imageView.getClass();
                c2368g6.m9962o(imageView, f10);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80955c(e10, "绑定贴纸容器边界时发生异常", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E0 */
    private final void m10464E0() {
        C2427o0 c2427o0 = this.f11525j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
            ((AbstractC1645a6) m8331l()).f7451I.setText(m10509s0());
        } else {
            if (!(value instanceof AbstractC0359d.b) && !(value instanceof AbstractC0359d.c)) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
            String strM10466F0 = m10466F0(R.string.device_add);
            if (strM10466F0 == null) {
                return;
            }
            ((AbstractC1645a6) m8331l()).f7451I.setText(strM10466F0);
        }
    }

    /* JADX INFO: renamed from: F */
    public static C20221e0 m10465F(C19275e.a aVar) {
        aVar.getClass();
        int iIntValue = ((Number) aVar.m93082k()).intValue();
        ImageView imageView = (ImageView) aVar.m93080f(R.id.image);
        C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(Integer.valueOf(iIntValue)), imageView).m8039a());
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final String m10466F0(int i10) {
        if (!isAdded() || getContext() == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("Fragment未attached，无法获取字符串资源", new Object[0]);
            return null;
        }
        try {
            return getString(i10);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取字符串资源失败", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: G */
    public static C20221e0 m10467G(C2472t5 c2472t5, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2472t5.m10523C0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: H */
    public static C20221e0 m10468H(C2472t5 c2472t5) {
        c2472t5.m10532h0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: I */
    public static void m10469I(C2472t5 c2472t5, View view) {
        c2472t5.m10523C0();
    }

    /* JADX INFO: renamed from: J */
    public static C20221e0 m10470J(C19275e.a aVar) throws IllegalAccessException {
        ImageView imageView;
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        AbstractC1759i8 abstractC1759i8 = null;
        AbstractC1919u9 abstractC1919u9 = null;
        if (itemViewType == R.layout.item_head_badge) {
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1919u9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1919u9)) {
                        objInvoke = null;
                    }
                    AbstractC1919u9 abstractC1919u10 = (AbstractC1919u9) objInvoke;
                    aVar.m93086o(abstractC1919u10);
                    abstractC1919u9 = abstractC1919u10;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1919u9 = (AbstractC1919u9) (interfaceC18964aM93084m instanceof AbstractC1919u9 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1919u9 != null && (imageView = abstractC1919u9.f8868A) != null) {
                C16402c0.m82562a(imageView.getContext()).mo82643d(C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(Integer.valueOf(R.drawable.ic_image_placeholder)), imageView).m8039a());
            }
        } else if (itemViewType == R.layout.item_badge_history) {
            C16505e c16505e = (C16505e) aVar.m93082k();
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke2 = AbstractC1759i8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke2 instanceof AbstractC1759i8)) {
                        objInvoke2 = null;
                    }
                    AbstractC1759i8 abstractC1759i9 = (AbstractC1759i8) objInvoke2;
                    aVar.m93086o(abstractC1759i9);
                    abstractC1759i8 = abstractC1759i9;
                } catch (InvocationTargetException unused2) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                abstractC1759i8 = (AbstractC1759i8) (interfaceC18964aM93084m2 instanceof AbstractC1759i8 ? interfaceC18964aM93084m2 : null);
            }
            if (abstractC1759i8 != null) {
                ImageView imageView2 = abstractC1759i8.f8155C;
                imageView2.getClass();
                String strM82959d = c16505e.m82959d();
                InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView2.getContext());
                C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView2.getContext()).m8040b(strM82959d), imageView2);
                if (c16505e.m82958c() == 1) {
                    C14177a.m74607f(aVarM8114r, 1000L);
                }
                C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
                C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
                C1527h.m8096i(aVarM8114r, new C13290a());
                interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
                abstractC1759i8.f8154B.setTag(c16505e);
                abstractC1759i8.m4557s().setTag(c16505e);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public final void m10471J0(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (!isAdded() || getContext() == null || this.f7346e == 0) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("Fragment状态不正确，跳过UI更新: " + str, new Object[0]);
            return;
        }
        try {
            interfaceC16556a.invoke();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "UI更新失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m10472K(C2472t5 c2472t5, View view) {
        c2472t5.m10523C0();
    }

    /* JADX INFO: renamed from: M */
    public static int m10473M(C16505e c16505e, int i10) {
        c16505e.getClass();
        return R.layout.item_badge_history;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m10474N(C2472t5 c2472t5, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2472t5.m10533i0(((Number) aVar.m93082k()).intValue());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R0 */
    private final void m10479R0() {
        C2427o0 c2427o0 = this.f11525j;
        if (c2427o0 == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80954b("BadgeViewModel未初始化，跳过BadgeViewModel观察者设置", new Object[0]);
            return;
        }
        try {
            C20852i.m97865d(C1049q.m5330a(this), null, null, new l(c2427o0, this, null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new m(c2427o0, this, null), 3, null);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new n(c2427o0, this, null), 3, null);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel观察者设置完成", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "设置BadgeViewModel观察者失败", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S0 */
    private final void m10481S0() {
        RecyclerView recyclerView = ((AbstractC1645a6) m8331l()).f7446D;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.y4
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2472t5.m10458A(this.f11868a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView2 = ((AbstractC1645a6) m8331l()).f7446D;
        recyclerView2.getClass();
        C19275e.m93035o(C1571b.m8221f(recyclerView2), new C2315a7.b(), 0, false, 6, null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new o(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U0 */
    private final void m10484U0() {
        ((AbstractC1645a6) m8331l()).f7445C.setOnClickListener(new View.OnClickListener() { // from class: cn.o5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2472t5.m10472K(this.f11416a, view);
            }
        });
        ((AbstractC1645a6) m8331l()).f7448F.setOnClickListener(new View.OnClickListener() { // from class: cn.p5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2472t5.m10512u(this.f11483a, view);
            }
        });
        ((AbstractC1645a6) m8331l()).f7451I.setOnClickListener(new View.OnClickListener() { // from class: cn.q5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2472t5.m10460B(this.f11491a, view);
            }
        });
        RecyclerView recyclerView = ((AbstractC1645a6) m8331l()).f7449G;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.r5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2472t5.m10520z(this.f11500a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(m10537q0().m10672Z());
    }

    /* JADX INFO: renamed from: V0 */
    private final byte[] m10486V0(Bitmap bitmap) {
        int i10;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int i12 = (i11 * 3) / 2;
        byte[] bArr = new byte[i12];
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i13 = 0;
        for (int i14 = 0; i14 < height; i14++) {
            int i15 = 0;
            while (i15 < width) {
                int i16 = iArr[(i14 * width) + i15];
                int i17 = (i16 >> 16) & 255;
                int i18 = (i16 >> 8) & 255;
                int i19 = i16 & 255;
                int i20 = (((((i17 * 66) + (i18 * 129)) + (i19 * 25)) + 128) >> 8) + 16;
                int i21 = (((((i17 * (-38)) - (i18 * 74)) + (i19 * 112)) + 128) >> 8) + 128;
                int i22 = (((((i17 * 112) - (i18 * 94)) - (i19 * 18)) + 128) >> 8) + 128;
                int i23 = i13 + 1;
                bArr[i13] = m10504k0(i20);
                if (i14 % 2 == 0 && i15 % 2 == 0 && (i10 = i11 + 1) < i12) {
                    bArr[i11] = m10504k0(i22);
                    i11 += 2;
                    bArr[i10] = m10504k0(i21);
                }
                i15++;
                i13 = i23;
            }
        }
        return bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    private final void m10489X0(final C2427o0.h hVar) {
        final int i10 = R.drawable.button_gradient_bg;
        ViewPropertyAnimator duration = ((AbstractC1645a6) m8331l()).f7451I.animate().alpha(0.3f).setDuration(150L);
        duration.getClass();
        duration.withEndAction(new Runnable() { // from class: cn.z4
            @Override // java.lang.Runnable
            public final void run() {
                C2472t5.m10508s(this.f11875a, hVar, i10);
            }
        });
        duration.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Y0 */
    private final void m10491Y0(final C2427o0.h hVar) {
        ((AbstractC1645a6) m8331l()).f7451I.setOnClickListener(new View.OnClickListener() { // from class: cn.s5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2472t5.m10518y(hVar, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public final void m10493Z0(int i10) {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("更新进度: " + i10 + "%", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c1 */
    public final void m10497c1(AbstractC0359d abstractC0359d) {
        InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0;
        C2427o0 c2427o0 = this.f11525j;
        if (((c2427o0 == null || (interfaceC2041k0M10251k0 = c2427o0.m10251k0()) == null) ? null : interfaceC2041k0M10251k0.getValue()) == C2427o0.c.FETCHING) {
            return;
        }
        if (abstractC0359d instanceof AbstractC0359d.a) {
            String strM10466F0 = m10466F0(R.string.badge_sync);
            if (strM10466F0 == null) {
                return;
            }
            ((AbstractC1645a6) m8331l()).f7451I.setText(strM10466F0);
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("设备已连接，使用正常同步功能", new Object[0]);
            return;
        }
        if (!(abstractC0359d instanceof AbstractC0359d.b) && !(abstractC0359d instanceof AbstractC0359d.c)) {
            C16666h.m83504a();
            return;
        }
        String strM10466F1 = m10466F0(R.string.device_add);
        if (strM10466F1 == null) {
            return;
        }
        ((AbstractC1645a6) m8331l()).f7451I.setText(strM10466F1);
        ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("设备未连接，切换到添加设备模式", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d1 */
    public final void m10499d1(C2427o0.c cVar) {
        int i10 = c.f11535b[cVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                ((AbstractC1645a6) m8331l()).f7451I.setEnabled(false);
                C15836a.f84054a.m80962q(m8332m()).mo80953a("正在获取设备信息，按钮禁用", new Object[0]);
                return;
            }
            if (i10 == 3) {
                m10464E0();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("设备信息获取成功，按钮恢复", new Object[0]);
            } else if (i10 == 4) {
                m10464E0();
                C15836a.f84054a.m80962q(m8332m()).mo80959n("设备信息获取失败", new Object[0]);
            } else if (i10 != 5) {
                C16666h.m83504a();
            } else {
                m10464E0();
                C15836a.f84054a.m80962q(m8332m()).mo80959n("设备信息获取超时", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    private final int m10503j0(int i10) {
        return ((i10 + 15) / 16) * 16;
    }

    /* JADX INFO: renamed from: k0 */
    private final byte m10504k0(int i10) {
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 > 255) {
            i10 = 255;
        }
        return (byte) i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final boolean m10505m0(Bitmap bitmap, File file, int i10) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width % 2 == 0 && height % 2 == 0) {
                YuvImage yuvImage = new YuvImage(m10486V0(bitmap), 17, width, height, null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    if (!yuvImage.compressToJpeg(new Rect(0, 0, width, height), i10, byteArrayOutputStream)) {
                        C15836a.f84054a.m80962q(m8332m()).mo80954b("compressToJpeg returned false", new Object[0]);
                        C15099c.m78093a(byteArrayOutputStream, null);
                        return false;
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C15099c.m78093a(byteArrayOutputStream, null);
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(byteArray);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        C15099c.m78093a(fileOutputStream, null);
                        C15836a.f84054a.m80962q(m8332m()).mo80953a("Encoded JPEG420 " + width + "x" + height + " q=" + i10 + " -> " + file.getPath(), new Object[0]);
                        return true;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C15099c.m78093a(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C15099c.m78093a(byteArrayOutputStream, th4);
                        throw th5;
                    }
                }
            }
            C15836a.f84054a.m80962q(m8332m()).mo80954b("NV21 requires even dimensions, got " + width + "x" + height, new Object[0]);
            return false;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "encodeAsJpeg420 failed", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: p0 */
    private final String m10506p0() {
        C2427o0 c2427o0 = this.f11525j;
        if (c2427o0 == null) {
            String string = getString(R.string.badge_sync);
            string.getClass();
            return string;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            if (((AbstractC0359d.a) value).m1288d()) {
                String string2 = getString(R.string.badge_connecting);
                string2.getClass();
                return string2;
            }
            String string3 = getString(R.string.badge_sync);
            string3.getClass();
            return string3;
        }
        if (value instanceof AbstractC0359d.b) {
            String string4 = getString(R.string.badge_sync);
            string4.getClass();
            return string4;
        }
        String string5 = getString(R.string.badge_sync);
        string5.getClass();
        return string5;
    }

    /* JADX INFO: renamed from: r0 */
    private final String m10507r0() {
        boolean zBooleanValue = m10537q0().m10668V().getValue().booleanValue();
        String value = m10537q0().m10669W().getValue();
        boolean z10 = value == null || value.length() == 0;
        if (zBooleanValue || !z10) {
            String string = getString(R.string.badge_sync);
            string.getClass();
            return string;
        }
        String string2 = getString(R.string.badge_select_image);
        string2.getClass();
        return string2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static void m10508s(C2472t5 c2472t5, C2427o0.h hVar, int i10) {
        if (!c2472t5.isAdded() || c2472t5.getContext() == null || c2472t5.f7346e == 0) {
            C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80959n("Fragment已销毁，跳过按钮外观更新", new Object[0]);
            return;
        }
        try {
            int i11 = c.f11536c[hVar.ordinal()];
            if (i11 == 1) {
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setBackgroundResource(i10);
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setTextColor(C14715a.m76421b(c2472t5.requireContext(), android.R.color.white));
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setEnabled(true);
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setText(c2472t5.m10507r0());
            } else if (i11 == 2) {
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setBackgroundResource(R.drawable.gray_button_bg);
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setTextColor(C14715a.m76421b(c2472t5.requireContext(), R.color.gray_text));
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setEnabled(false);
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setText(c2472t5.m10506p0());
            } else {
                if (i11 != 3) {
                    throw new C20230l();
                }
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setBackgroundResource(i10);
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setTextColor(C14715a.m76421b(c2472t5.requireContext(), android.R.color.white));
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setEnabled(true);
                ((AbstractC1645a6) c2472t5.m8331l()).f7451I.setText(c2472t5.m10466F0(R.string.device_add));
            }
            ((AbstractC1645a6) c2472t5.m8331l()).f7451I.animate().alpha(1.0f).setDuration(150L).start();
        } catch (IllegalStateException e10) {
            C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80955c(e10, "动画回调中更新按钮外观失败，Fragment可能已销毁", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s0 */
    private final String m10509s0() {
        String string = getString(R.string.badge_sync);
        string.getClass();
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static C20221e0 m10510t(C2472t5 c2472t5, C19275e.a aVar, int i10) {
        aVar.getClass();
        try {
            C16505e c16505e = (C16505e) aVar.m93082k();
            if (c16505e.m82959d().length() > 0) {
                ImageView imageView = ((AbstractC1645a6) c2472t5.m8331l()).f7448F;
                imageView.getClass();
                String strM82959d = c16505e.m82959d();
                InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
                C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM82959d), imageView);
                C1527h.m8089b(aVarM8114r, true);
                aVarM8114r.m8051m((int) C21307o.m99311b(100.0f));
                C1527h.m8096i(aVarM8114r, new C13290a());
                C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
                C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
                interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
                ((AbstractC1645a6) c2472t5.m8331l()).f7448F.setVisibility(0);
                c2472t5.m10537q0().m10674b0(c16505e.m82959d());
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80955c(e10, "选择历史失败", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: t0 */
    private final void m10511t0() {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        String strM10466F0 = m10466F0(R.string.badge_error_device_not_connected);
        if (strM10466F0 == null) {
            return;
        }
        PopTip.show(strM10466F0).iconWarning();
    }

    /* JADX INFO: renamed from: u */
    public static void m10512u(C2472t5 c2472t5, View view) {
        c2472t5.m10523C0();
    }

    /* JADX INFO: renamed from: v */
    public static C20221e0 m10513v(C2472t5 c2472t5, C2368g6 c2368g6) {
        C15836a.f84054a.m80962q(c2472t5.m8332m()).mo80953a("贴纸发生变化，当前数量: " + c2368g6.getStickerCount(), new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: v0 */
    private final void m10514v0() {
        boolean zBooleanValue = m10537q0().m10668V().getValue().booleanValue();
        String value = m10537q0().m10669W().getValue();
        boolean z10 = value == null || value.length() == 0;
        boolean z11 = !z10;
        if (zBooleanValue || !z10) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("开始单图同步：hasImage=" + zBooleanValue + ", hasImagePath=" + z11, new Object[0]);
            m10459A0();
            return;
        }
        String strM10466F0 = m10466F0(R.string.badge_select_image);
        if (strM10466F0 == null) {
            return;
        }
        PopTip.show(strM10466F0).iconError();
        C15836a.f84054a.m80962q(m8332m()).mo80959n("单图同步失败：hasImage=" + zBooleanValue + ", hasImagePath=" + z11, new Object[0]);
    }

    /* JADX INFO: renamed from: w */
    public static int m10515w(int i10, int i11) {
        return R.layout.item_image;
    }

    /* JADX INFO: renamed from: w0 */
    private final void m10516w0() {
        C2427o0 c2427o0 = this.f11525j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            m10459A0();
        } else if ((value instanceof AbstractC0359d.b) || (value instanceof AbstractC0359d.c)) {
            m10521z0();
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: x */
    public static int m10517x(C2315a7.b bVar, int i10) {
        bVar.getClass();
        return R.layout.item_head_badge;
    }

    /* JADX INFO: renamed from: y */
    public static void m10518y(C2427o0.h hVar, C2472t5 c2472t5, View view) {
        int i10 = c.f11536c[hVar.ordinal()];
        if (i10 == 1) {
            c2472t5.m10514v0();
        } else if (i10 != 2) {
            if (i10 == 3) {
                c2472t5.m10511t0();
            } else {
                C16666h.m83504a();
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    private final void m10519y0() {
        try {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof C2434p) {
                this.f11525j = ((C2434p) parentFragment).m10432Q();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel获取成功", new Object[0]);
                return;
            }
            C15836a.f84054a.m80962q(m8332m()).mo80954b("parentFragment不是BadgeFragment类型: " + (parentFragment != null ? parentFragment.getClass().getSimpleName() : null), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取BadgeViewModel失败", new Object[0]);
            this.f11525j = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public static C20221e0 m10520z(final C2472t5 c2472t5, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.a5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2472t5.m10515w(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        };
        boolean zIsInterface = Modifier.isInterface(Integer.class.getModifiers());
        Class cls = Integer.TYPE;
        if (zIsInterface) {
            c19275e.m93039A().put(C15512k0.m79901j(cls), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(cls), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.b5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2472t5.m10465F((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.image, new InterfaceC16571p() { // from class: cn.c5
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2472t5.m10474N(this.f10711a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z0 */
    private final void m10521z0() {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("跳转到设备连接页面", new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        PopTip.show(m10466F0(R.string.badge_error_device_not_connected)).iconWarning();
    }

    /* JADX INFO: renamed from: B0 */
    public final Bitmap m10522B0(Bitmap bitmap, a aVar) {
        Bitmap bitmapM10536o0 = m10536o0(bitmap);
        if (bitmapM10536o0.getWidth() != aVar.m10543d() || bitmapM10536o0.getHeight() != aVar.m10542c()) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM10536o0, aVar.m10543d(), aVar.m10542c(), true);
            if (bitmapM10536o0 != bitmap) {
                bitmapM10536o0.recycle();
            }
            bitmapM10536o0 = bitmapCreateScaledBitmap;
        }
        if (bitmapM10536o0.getWidth() == aVar.m10541b() && bitmapM10536o0.getHeight() == aVar.m10540a()) {
            return bitmapM10536o0;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(aVar.m10541b(), aVar.m10540a(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmapM10536o0, (aVar.m10541b() - bitmapM10536o0.getWidth()) / 2.0f, (aVar.m10540a() - bitmapM10536o0.getHeight()) / 2.0f, (Paint) null);
        if (bitmapM10536o0 != bitmap) {
            bitmapM10536o0.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m10523C0() {
        if (C21295i.f103124a.m99219e()) {
            m10526Q0();
        } else if (XXPermissions.isGrantedPermissions(requireContext(), Permission.READ_MEDIA_IMAGES)) {
            m10526Q0();
        } else {
            C21306n0.m99305b(C21306n0.f103217a, this, C21306n0.a.IMAGE, new InterfaceC16556a() { // from class: cn.d5
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2472t5.m10468H(this.f10721a);
                }
            }, null, 8, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX INFO: renamed from: D0 */
    public final a m10524D0() {
        int iIntValue;
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        int iIntValue2 = 368;
        if (value != null) {
            Integer numValueOf = Integer.valueOf(value.getPictureWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 368;
            }
        } else {
            iIntValue = 368;
        }
        if (value != null) {
            Integer numValueOf2 = Integer.valueOf(value.getPictureHeigh());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            if (num != null) {
                iIntValue2 = num.intValue();
            }
        }
        int iM10503j0 = m10503j0(iIntValue);
        int iM10503j1 = m10503j0(iIntValue2);
        if (iM10503j0 != iIntValue || iM10503j1 != iIntValue2) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("Target size not MCU aligned, adjust to " + iM10503j0 + "x" + iM10503j1 + " from " + iIntValue + "x" + iIntValue2, new Object[0]);
        }
        return new a(iIntValue, iIntValue2, iM10503j0, iM10503j1);
    }

    /* JADX INFO: renamed from: N0 */
    public final Object m10525N0(Uri uri, InterfaceC2014e<? super File> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new j(uri, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m10526Q0() {
        C21124d.m98653a().m98666n(this, true, new k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T0 */
    public final void m10527T0() {
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        final C2368g6 c2368g6 = new C2368g6(contextRequireContext, null, 0, 6, null);
        c2368g6.setOnStickersChanged(new InterfaceC16556a() { // from class: cn.l5
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2472t5.m10513v(this.f11088a, c2368g6);
            }
        });
        this.f11526k = c2368g6;
        ((AbstractC1645a6) m8331l()).f7445C.addView(this.f11526k, new FrameLayout.LayoutParams(-1, -1));
        C2368g6 c2368g7 = this.f11526k;
        if (c2368g7 != null) {
            c2368g7.setOnClickListener(new View.OnClickListener() { // from class: cn.m5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2472t5.m10469I(this.f11096a, view);
                }
            });
        }
        this.f11528m = new Runnable() { // from class: cn.n5
            @Override // java.lang.Runnable
            public final void run() {
                C2472t5.m10463E(this.f11180a);
            }
        };
        ((AbstractC1645a6) m8331l()).f7445C.post(this.f11528m);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("贴纸容器设置完成", new Object[0]);
    }

    /* JADX INFO: renamed from: W0 */
    public final Object m10528W0(File file, File file2, a aVar, boolean z10, InterfaceC2014e<? super File> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        C2490w c2490w = C2490w.f11666a;
        String strM10576a = c2490w.m10576a(aVar.m10541b(), aVar.m10540a(), z10);
        int iM10579d = c2490w.m10579d();
        C18166c c18166c = new C18166c();
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        C18166c c18166cM88481b = c18166c.m88481b("-i", absolutePath).m88481b("-vf", strM10576a).m88481b("-q:v", String.valueOf(iM10579d)).m88481b("-pix_fmt", "yuvj420p");
        String absolutePath2 = file2.getAbsolutePath();
        absolutePath2.getClass();
        C18166c c18166cM88481b2 = c18166cM88481b.m88481b("-y", absolutePath2);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("FFmpeg 图片命令: " + C20796n.m97686b0(c18166cM88481b2.m88482c(), " ", null, null, 0, null, null, 62, null), new Object[0]);
        C18170g.f93269a.m88487d(c18166cM88481b2, new u(iM10579d, file2, c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a1 */
    public final void m10529a1(C2504x5.b bVar) {
        int i10 = c.f11534a[bVar.ordinal()];
        if (i10 == 1) {
            ((AbstractC1645a6) m8331l()).f7451I.setText(getString(R.string.badge_sync));
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
            return;
        }
        if (i10 == 2) {
            ((AbstractC1645a6) m8331l()).f7451I.setText(getString(R.string.badge_pushing));
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(false);
        } else if (i10 == 3) {
            ((AbstractC1645a6) m8331l()).f7451I.setText(getString(R.string.badge_push_success));
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
        } else if (i10 != 4) {
            C16666h.m83504a();
        } else {
            ((AbstractC1645a6) m8331l()).f7451I.setText(getString(R.string.badge_push_failed));
            ((AbstractC1645a6) m8331l()).f7451I.setEnabled(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b1 */
    public final void m10530b1(boolean z10) {
        ((AbstractC1645a6) m8331l()).f7451I.setEnabled(!z10);
        ((AbstractC1645a6) m8331l()).f7451I.setText(z10 ? getString(R.string.badge_syncing) : getString(R.string.badge_sync));
    }

    /* JADX INFO: renamed from: e1 */
    public void m10531e1(C2427o0.h hVar) {
        hVar.getClass();
        if (!isAdded() || this.f7346e == 0) {
            return;
        }
        m10489X0(hVar);
        m10491Y0(hVar);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m10532h0() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_IMAGES, Permission.READ_MEDIA_VISUAL_USER_SELECTED).request(new d());
    }

    /* JADX INFO: renamed from: i0 */
    public final void m10533i0(int i10) {
        String value = m10537q0().m10669W().getValue();
        if (value == null || value.length() == 0) {
            PopTip.show(getString(R.string.badge_error_image_crop_required)).iconError();
            return;
        }
        C2368g6 c2368g6 = this.f11526k;
        if (c2368g6 == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("贴纸容器未初始化", new Object[0]);
            return;
        }
        c2368g6.m9961n(i10);
        PopTip.show(getString(R.string.badge_success_sticker_added)).iconSuccess();
        C15836a.f84054a.m80962q(m8332m()).mo80953a("添加贴纸: resourceId=" + i10, new Object[0]);
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_single_image;
    }

    /* JADX INFO: renamed from: l0 */
    public final Object m10534l0(InterfaceC2014e<? super File> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new e(null), interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a3 -> B:29:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: n0 */
    public final java.lang.Object m10535n0(bo.InterfaceC2014e<? super java.lang.Boolean> r10) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.C2472t5.m10535n0(bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: o0 */
    public final Bitmap m10536o0(Bitmap bitmap) {
        Bitmap bitmapCopy;
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2 || (bitmapCopy = bitmap.copy(config2, false)) == null) {
            bitmapCopy = bitmap;
        }
        if (!bitmapCopy.hasAlpha()) {
            return bitmapCopy;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), config2);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmapCopy, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, (Paint) null);
        if (bitmapCopy != bitmap) {
            bitmapCopy.recycle();
        }
        return bitmapCreateBitmap;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        C21124d.m98653a().m98658f(this, i10, i11, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f7346e != 0 && this.f11528m != null) {
            ((AbstractC1645a6) m8331l()).f7445C.removeCallbacks(this.f11528m);
            this.f11528m = null;
        }
        C2368g6 c2368g6 = this.f11526k;
        if (c2368g6 != null) {
            c2368g6.m9965r();
        }
        WaitDialog.dismiss();
        if (this.f7346e != 0) {
            ((AbstractC1645a6) m8331l()).f7451I.animate().cancel();
        }
        super.onDestroyView();
        C2368g6 c2368g7 = this.f11526k;
        if (c2368g7 != null) {
            c2368g7.m9964q();
        }
        this.f11526k = null;
        Bitmap bitmap = this.f11527l;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        this.f11527l = null;
        C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment销毁，资源已清理", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i10, strArr, iArr);
        C21124d.m98653a().m98661i(this, i10, strArr, iArr);
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        m10519y0();
        m10479R0();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m10484U0();
        m10527T0();
        m10481S0();
    }

    /* JADX INFO: renamed from: q0 */
    public final C2504x5 m10537q0() {
        return (C2504x5) this.f11524i.getValue();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new h(null), 3, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m10538u0(C16505e c16505e, int i10) {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new g(c16505e, null), 3, null);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m10539x0(C2504x5.c cVar) {
        if (cVar instanceof C2504x5.c.e) {
            PopTip.show(((C2504x5.c.e) cVar).m10678a());
            return;
        }
        if (cVar instanceof C2504x5.c.d) {
            PopTip.show(((C2504x5.c.d) cVar).m10677a()).iconError();
            return;
        }
        if (C15526s.m79938b(cVar, C2504x5.c.a.f11847a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("图片选择成功", new Object[0]);
            return;
        }
        if (C15526s.m79938b(cVar, C2504x5.c.b.f11848a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("单图推送完成", new Object[0]);
        } else if (C15526s.m79938b(cVar, C2504x5.c.C21494c.f11849a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("重置操作完成", new Object[0]);
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: cn.t5$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2472t5 m10544a() {
            return new C2472t5();
        }

        public b() {
        }
    }
}
