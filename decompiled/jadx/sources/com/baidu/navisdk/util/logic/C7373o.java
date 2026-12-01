package com.baidu.navisdk.util.logic;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7293u0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p272d2.AbstractC12945a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.o */
/* JADX INFO: loaded from: classes3.dex */
public class C7373o {

    /* JADX INFO: renamed from: h */
    private static volatile C7373o f35192h;

    /* JADX INFO: renamed from: i */
    private static final String f35193i = Environment.getExternalStorageDirectory().getPath() + "/NaviTracker";

    /* JADX INFO: renamed from: a */
    private AbstractC12945a f35194a;

    /* JADX INFO: renamed from: b */
    private Context f35195b;

    /* JADX INFO: renamed from: c */
    private Thread f35196c;

    /* JADX INFO: renamed from: d */
    private List<Location> f35197d;

    /* JADX INFO: renamed from: e */
    private final String[] f35198e = {"1倍速", "2倍速", "4倍速"};

    /* JADX INFO: renamed from: f */
    private float f35199f = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: g */
    public long f35200g = 1000;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.o$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    boolean zIsVDREnabled = BNSettingManager.isVDREnabled();
                    int i10 = 0;
                    if (zIsVDREnabled) {
                        BNSettingManager.enableVDRg(false);
                    }
                    int size = C7373o.this.f35197d.size();
                    while (i10 < C7373o.this.f35197d.size()) {
                        if (C7373o.this.f35196c.isInterrupted()) {
                            Log.e("trackMock", "give point thread stop");
                            throw new InterruptedException();
                        }
                        if (C7373o.this.f35199f > LlmConfig.TEMPERATURE_MIN) {
                            i10 = (int) (C7373o.this.f35199f * size);
                            C7373o.this.f35199f = LlmConfig.TEMPERATURE_MIN;
                        }
                        Thread.sleep(C7373o.this.f35200g);
                        Location location = (Location) C7373o.this.f35197d.get(i10);
                        i10++;
                        C7369k.m38753r().m38762a(location, C7369k.g.SOURCE_RAW_GPS);
                    }
                    if (zIsVDREnabled) {
                        BNSettingManager.enableVDRg(true);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.o$b */
    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String[] f35202a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC12945a f35203b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC12945a[] f35204c;

        public b(String[] strArr, AbstractC12945a abstractC12945a, AbstractC12945a[] abstractC12945aArr) {
            this.f35202a = strArr;
            this.f35203b = abstractC12945a;
            this.f35204c = abstractC12945aArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C7373o.this.f35194a = i10 == this.f35202a.length + (-1) ? this.f35203b : this.f35204c[i10];
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.o$c */
    public class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.o$c$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                C7373o c7373o = C7373o.this;
                C7373o.this.m38800a((ArrayList<Location>) c7373o.m38795a(c7373o.f35194a), i10);
                Toast.makeText(C7373o.this.f35195b, "选中文件为：" + C7373o.this.f35194a.mo69847g() + "选中速度为" + C7373o.this.f35198e[i10] + "时间间隔为" + C7373o.this.f35200g, 1).show();
            }
        }

        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AlertDialog.Builder builder = new AlertDialog.Builder(C7373o.this.f35195b);
            builder.setItems(C7373o.this.f35198e, new a());
            builder.create().show();
        }
    }

    public C7373o(Context context) {
        this.f35195b = context;
        m38805c();
    }

    /* JADX INFO: renamed from: a */
    private static Location m38792a(String str) {
        int i10;
        String str2;
        float f10;
        float f11;
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        int length = strArrSplit.length;
        if (5 < length) {
            try {
                Location location = new Location("txt");
                location.setLongitude(Double.parseDouble(strArrSplit[1]));
                location.setLatitude(Double.parseDouble(strArrSplit[2]));
                location.setSpeed(Float.parseFloat(strArrSplit[3]));
                location.setBearing(Float.parseFloat(strArrSplit[4]));
                location.setAccuracy(Float.parseFloat(strArrSplit[5]));
                int i11 = length - 2;
                if (strArrSplit[i11].startsWith("F") || strArrSplit[i11].startsWith("B")) {
                    i10 = Integer.parseInt(strArrSplit[length - 3]);
                    str2 = strArrSplit[i11];
                } else {
                    i10 = 0;
                    str2 = null;
                }
                if (strArrSplit.length > 10) {
                    location.setTime(Long.parseLong(strArrSplit[strArrSplit.length - 5].replace(SystemInfoUtil.COLON, "")));
                    f10 = Float.parseFloat(strArrSplit[length - 4]);
                    f11 = Float.parseFloat(strArrSplit[length - 3]);
                } else {
                    location.setTime(Long.parseLong(strArrSplit[strArrSplit.length - 3].replace(SystemInfoUtil.COLON, "")));
                    f10 = LlmConfig.TEMPERATURE_MIN;
                    f11 = 0.0f;
                }
                Bundle bundle = new Bundle();
                bundle.putFloat("direction", f11);
                bundle.putFloat("locConfidence", f10);
                bundle.putInt("type", i10);
                if (!TextUtils.isEmpty(str2)) {
                    bundle.putString("floor", str2);
                }
                location.setExtras(bundle);
                return location;
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static ArrayList<Location> m38803b(String str) {
        ArrayList<Location> arrayList = new ArrayList<>();
        for (String str2 : str.split("\\r?\\n")) {
            arrayList.add(m38792a(str2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private void m38805c() {
        this.f35196c = new Thread(new a(), "TrackMock: givePoint");
        this.f35197d = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public void m38811b() {
        Thread thread = this.f35196c;
        if (thread == null || thread.isInterrupted()) {
            return;
        }
        this.f35196c.interrupt();
    }

    /* JADX INFO: renamed from: a */
    public static C7373o m38793a(Context context) {
        if (f35192h == null) {
            synchronized (C7373o.class) {
                try {
                    if (f35192h == null) {
                        f35192h = new C7373o(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        f35192h.f35195b = context;
        return f35192h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ArrayList<Location> m38795a(AbstractC12945a abstractC12945a) {
        if (abstractC12945a == null) {
            return null;
        }
        ArrayList<AbstractC12945a> arrayList = new ArrayList();
        if (abstractC12945a.mo69850j()) {
            arrayList.addAll(Arrays.asList(abstractC12945a.mo69852l()));
        } else {
            arrayList.add(abstractC12945a);
        }
        for (AbstractC12945a abstractC12945a2 : arrayList) {
            if (abstractC12945a2.mo69851k()) {
                return m38803b(C7293u0.m38308a(abstractC12945a2.mo69849i(), this.f35195b));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m38799a(ArrayList<Location> arrayList) {
        m38805c();
        this.f35197d = arrayList;
        this.f35196c.start();
    }

    /* JADX INFO: renamed from: a */
    private void m38797a(long j10) {
        this.f35200g = j10;
    }

    /* JADX INFO: renamed from: a */
    public void m38810a(Uri uri) {
        if (uri == null) {
            TipTool.onCreateDebugToast(this.f35195b, "地址找不到了，出错了");
        }
        AbstractC12945a abstractC12945aM69842f = AbstractC12945a.m69842f(this.f35195b, uri);
        AbstractC12945a[] abstractC12945aArrMo69852l = abstractC12945aM69842f.mo69852l();
        if (abstractC12945aArrMo69852l != null && abstractC12945aArrMo69852l.length != 0) {
            int length = abstractC12945aArrMo69852l.length;
            String[] strArr = new String[length + 1];
            for (int i10 = 0; i10 < abstractC12945aArrMo69852l.length; i10++) {
                strArr[i10] = abstractC12945aArrMo69852l[i10].mo69847g();
            }
            strArr[length] = "↑ 楼上全要了喵~";
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f35195b);
            builder.setTitle("选择复现轨迹");
            builder.setSingleChoiceItems(strArr, -1, new b(strArr, abstractC12945aM69842f, abstractC12945aArrMo69852l));
            builder.setNeutralButton("选择速度", new c());
            builder.create().show();
            return;
        }
        Toast.makeText(this.f35195b, "请先放置轨迹至:" + f35193i, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38800a(ArrayList<Location> arrayList, int i10) {
        if (i10 == 0) {
            m38797a(1000L);
        } else if (i10 == 1) {
            m38797a(500L);
        } else if (i10 == 2) {
            m38797a(250L);
        }
        JNIGuidanceControl.getInstance().setGetPointsFrequency((int) this.f35200g);
        m38799a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m38809a() {
        this.f35194a = null;
        this.f35195b = null;
        this.f35196c = null;
        this.f35197d = null;
        this.f35200g = 1000L;
        m38811b();
    }
}
