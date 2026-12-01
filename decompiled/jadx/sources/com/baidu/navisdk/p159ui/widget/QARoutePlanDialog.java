package com.baidu.navisdk.p159ui.widget;

import android.R;
import android.app.Activity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4585b;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comjni.tools.JNITools;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class QARoutePlanDialog extends DialogC4521a {
    private static final String TAG = "QACruiser";

    /* JADX INFO: renamed from: br */
    private BufferedReader f34601br;
    private int cancelCount;
    private int engineFailCount;
    private Activity mActivity;
    private ViewGroup mRootView;
    private AbstractC4584a mSingleRPListenerV2;
    private MyTask mTask;
    private ArrayList<RoutePlanNode> nodeList;
    private int normalFailCount;
    private int poiListCount;
    private File resultFile;
    private SimpleDateFormat sDF;
    private int successCount;

    public class MyTask extends AsyncTask<String, Integer, String> {
        private MyTask() {
        }

        @Override // android.os.AsyncTask
        public String doInBackground(String... strArr) {
            LogUtil.m37974e(QARoutePlanDialog.TAG, "开始执行任务");
            QARoutePlanDialog.this.successCount = 0;
            QARoutePlanDialog.this.engineFailCount = 0;
            QARoutePlanDialog.this.normalFailCount = 0;
            QARoutePlanDialog.this.cancelCount = 0;
            QARoutePlanDialog.this.poiListCount = 0;
            File file = new File(Environment.getExternalStorageDirectory().toString() + "/Android/data/com.baidu.BaiduMap/BaiduMap/bnav/QARouteplanTestFile.txt");
            QARoutePlanDialog.this.resultFile = new File(Environment.getExternalStorageDirectory().toString() + "/Android/data/com.baidu.BaiduMap/BaiduMap/bnav/QARouteplanResultFile.txt");
            try {
                QARoutePlanDialog.this.f34601br = new BufferedReader(new FileReader(file));
                if (QARoutePlanDialog.this.resultFile.exists()) {
                    QARoutePlanDialog.this.resultFile.delete();
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "删除文件");
                }
                QARoutePlanDialog.this.resultFile.createNewFile();
                LogUtil.m37974e(QARoutePlanDialog.TAG, "创建文件");
            } catch (Exception e10) {
                LogUtil.m37974e(QARoutePlanDialog.TAG, "读文件或创建文件出现异常");
                e10.printStackTrace();
            }
            QARoutePlanDialog.this.calRoute();
            return null;
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            ((Button) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_button)).setText("已取消");
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            ((Button) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_button)).setText("算路中");
        }
    }

    public QARoutePlanDialog(Activity activity) {
        super(activity);
        this.nodeList = new ArrayList<>();
        this.successCount = 0;
        this.engineFailCount = 0;
        this.normalFailCount = 0;
        this.cancelCount = 0;
        this.poiListCount = 0;
        this.sDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");
        this.mSingleRPListenerV2 = new AbstractC4584a() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.2
            @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
            public String getName() {
                return null;
            }

            @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
            public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
                LogUtil.m37974e(QARoutePlanDialog.TAG, "返回算路结果类型" + i10);
                LogUtil.m37974e(QARoutePlanDialog.TAG, "返回算路结果子类型" + i11);
                if (i10 == 49) {
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "算路多结果一次");
                    QARoutePlanDialog.this.mActivity.runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.2.5
                        @Override // java.lang.Runnable
                        public void run() {
                            TextView textView = (TextView) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_POIlist);
                            QARoutePlanDialog.access$708(QARoutePlanDialog.this);
                            textView.setText("算路多结果" + QARoutePlanDialog.this.poiListCount + "次");
                            QARoutePlanDialog.this.writeRoutePlanResult(QARoutePlanDialog.this.sDF.format(new Date()) + " 算路多结果次数：" + QARoutePlanDialog.this.poiListCount);
                        }
                    });
                    QARoutePlanDialog.this.calRoute();
                } else if (i10 == 2) {
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "算路成功一次");
                    QARoutePlanDialog.this.mActivity.runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TextView textView = (TextView) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_success);
                            QARoutePlanDialog.access$308(QARoutePlanDialog.this);
                            LogUtil.m37974e(QARoutePlanDialog.TAG, "成功次数" + QARoutePlanDialog.this.successCount);
                            textView.setText("算路成功" + QARoutePlanDialog.this.successCount + "次");
                            QARoutePlanDialog.this.writeRoutePlanResult(QARoutePlanDialog.this.sDF.format(new Date()) + " 算路成功次数：" + QARoutePlanDialog.this.successCount);
                        }
                    });
                    QARoutePlanDialog.this.calRoute();
                } else if (i10 == 3) {
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "算路通用失败一次");
                    QARoutePlanDialog.this.mActivity.runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            TextView textView = (TextView) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_normal_fail);
                            QARoutePlanDialog.access$508(QARoutePlanDialog.this);
                            textView.setText("算路通用失败" + QARoutePlanDialog.this.normalFailCount + "次");
                            QARoutePlanDialog.this.writeRoutePlanResult(QARoutePlanDialog.this.sDF.format(new Date()) + " 算路通用失败次数：" + QARoutePlanDialog.this.normalFailCount);
                        }
                    });
                    QARoutePlanDialog.this.calRoute();
                } else if (i10 == 4) {
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "算路引擎失败一次");
                    QARoutePlanDialog.this.mActivity.runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.2.3
                        @Override // java.lang.Runnable
                        public void run() {
                            TextView textView = (TextView) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_engine_fail);
                            QARoutePlanDialog.access$408(QARoutePlanDialog.this);
                            textView.setText("算路引擎失败" + QARoutePlanDialog.this.engineFailCount + "次");
                            QARoutePlanDialog.this.writeRoutePlanResult(QARoutePlanDialog.this.sDF.format(new Date()) + " 算路引擎失败次数：" + QARoutePlanDialog.this.engineFailCount);
                        }
                    });
                    QARoutePlanDialog.this.calRoute();
                } else if (i10 != 5) {
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "未知结果");
                } else {
                    LogUtil.m37974e(QARoutePlanDialog.TAG, "算路取消一次");
                    QARoutePlanDialog.this.mActivity.runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.2.4
                        @Override // java.lang.Runnable
                        public void run() {
                            TextView textView = (TextView) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_cancle);
                            QARoutePlanDialog.access$608(QARoutePlanDialog.this);
                            textView.setText("算路取消" + QARoutePlanDialog.this.cancelCount + "次");
                            QARoutePlanDialog.this.writeRoutePlanResult(QARoutePlanDialog.this.sDF.format(new Date()) + " 算路取消次数：" + QARoutePlanDialog.this.cancelCount);
                        }
                    });
                    QARoutePlanDialog.this.calRoute();
                }
                LogUtil.m37974e(QARoutePlanDialog.TAG, "switch结束");
            }
        };
        this.mActivity = activity;
        Window window = getWindow();
        requestWindowFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        window.getAttributes().gravity = 17;
        setCarLifeDialogGravity(17);
        View viewOldInflate = null;
        try {
            viewOldInflate = JarUtils.oldInflate(activity, C4662R.layout.nsdk_layout_qa_routeplan_tool, null);
        } catch (Exception unused) {
        }
        if (viewOldInflate == null) {
            return;
        }
        setContentView(viewOldInflate);
        this.mRootView = (ViewGroup) viewOldInflate;
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        getWindow().getAttributes().gravity = 17;
        setCarLifeDialogGravity(17);
    }

    public static /* synthetic */ int access$308(QARoutePlanDialog qARoutePlanDialog) {
        int i10 = qARoutePlanDialog.successCount;
        qARoutePlanDialog.successCount = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$408(QARoutePlanDialog qARoutePlanDialog) {
        int i10 = qARoutePlanDialog.engineFailCount;
        qARoutePlanDialog.engineFailCount = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$508(QARoutePlanDialog qARoutePlanDialog) {
        int i10 = qARoutePlanDialog.normalFailCount;
        qARoutePlanDialog.normalFailCount = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$608(QARoutePlanDialog qARoutePlanDialog) {
        int i10 = qARoutePlanDialog.cancelCount;
        qARoutePlanDialog.cancelCount = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$708(QARoutePlanDialog qARoutePlanDialog) {
        int i10 = qARoutePlanDialog.poiListCount;
        qARoutePlanDialog.poiListCount = i10 + 1;
        return i10;
    }

    public static RoutePlanNode getNode(String[] strArr) {
        if ("Point".equals(strArr[0])) {
            RoutePlanNode routePlanNode = new RoutePlanNode();
            routePlanNode.setNodeType(1);
            routePlanNode.setFrom(1);
            Bundle bundleBd09mcToGcj02 = JNITools.Bd09mcToGcj02((int) Double.parseDouble(strArr[1]), (int) Double.parseDouble(strArr[2]));
            routePlanNode.setGeoPoint(new GeoPoint((int) (bundleBd09mcToGcj02.getDouble("LLx") * 100000.0d), (int) (bundleBd09mcToGcj02.getDouble("LLy") * 100000.0d)));
            if (!"".equals(strArr[3])) {
                routePlanNode.setUID(strArr[3]);
            }
            routePlanNode.setDistrictID(Integer.parseInt(strArr[4]));
            if (!"".equals(strArr[6])) {
                routePlanNode.setDescription(strArr[6]);
            }
            return routePlanNode;
        }
        if (!"Keyword".equals(strArr[0])) {
            return null;
        }
        RoutePlanNode routePlanNode2 = new RoutePlanNode();
        routePlanNode2.setNodeType(2);
        routePlanNode2.setFrom(2);
        if (!"".equals(strArr[2])) {
            routePlanNode2.setUID(strArr[2]);
        }
        routePlanNode2.setDistrictID(Integer.parseInt(strArr[4]));
        routePlanNode2.setName(strArr[5]);
        if (!"".equals(strArr[6])) {
            routePlanNode2.setDescription(strArr[6]);
        }
        return routePlanNode2;
    }

    public void calRoute() {
        if (getNodeInfo()) {
            routeplan(this.nodeList);
        } else {
            this.mActivity.runOnUiThread(new Runnable() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.3
                @Override // java.lang.Runnable
                public void run() {
                    ((Button) QARoutePlanDialog.this.mRootView.findViewById(C4662R.id.calc_button)).setText("算路完成");
                }
            });
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
        MyTask myTask = this.mTask;
        if (myTask == null || myTask.getStatus() != AsyncTask.Status.RUNNING) {
            return;
        }
        this.mTask.cancel(true);
        this.mTask = null;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public boolean getNodeInfo() {
        try {
            String line = this.f34601br.readLine();
            if (line == null) {
                return false;
            }
            LogUtil.m37974e(TAG, "整行信息".concat(line));
            writeRoutePlanResult(this.sDF.format(new Date()) + line);
            String[] strArrSplit = line.split(";");
            String[] strArrSplit2 = strArrSplit[0].split(SystemInfoUtil.COMMA, -1);
            String[] strArrSplit3 = strArrSplit[1].split(SystemInfoUtil.COMMA, -1);
            strArrSplit[2].split(SystemInfoUtil.COMMA);
            RoutePlanNode node = getNode(strArrSplit2);
            RoutePlanNode node2 = getNode(strArrSplit3);
            LogUtil.m37974e(TAG, node.toString());
            LogUtil.m37974e(TAG, node2.toString());
            if (!this.nodeList.isEmpty()) {
                this.nodeList.remove(0);
                this.nodeList.remove(0);
            }
            this.nodeList.add(node);
            this.nodeList.add(node2);
            return true;
        } catch (Exception e10) {
            LogUtil.m37974e(TAG, "读文件并解析出现异常");
            e10.printStackTrace();
            return false;
        }
    }

    public boolean isRouteCruiseBegin() {
        return true;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, Activity activity) {
        this.mActivity = activity;
        LogUtil.m37974e(TAG, "进入onCreateView()");
        ViewGroup viewGroup2 = (ViewGroup) JarUtils.inflate(activity, C4662R.layout.nsdk_layout_qa_routeplan_tool, null);
        this.mRootView = viewGroup2;
        return viewGroup2;
    }

    @Override // android.app.Dialog
    public void onStart() {
        LogUtil.m37974e(TAG, "进入onStart()");
        Button button = (Button) this.mRootView.findViewById(C4662R.id.calc_button);
        LogUtil.m37974e(TAG, "算路button");
        LogUtil.m37974e(TAG, button.toString());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.QARoutePlanDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LogUtil.m37974e(QARoutePlanDialog.TAG, "点击开始算路");
                if (QARoutePlanDialog.this.mTask != null && QARoutePlanDialog.this.mTask.getStatus() == AsyncTask.Status.RUNNING) {
                    QARoutePlanDialog.this.mTask.cancel(true);
                    QARoutePlanDialog.this.mTask = null;
                } else {
                    QARoutePlanDialog.this.mTask = new MyTask();
                    QARoutePlanDialog.this.mTask.execute(new String[0]);
                }
            }
        });
    }

    public boolean routeplan(ArrayList<RoutePlanNode> arrayList) {
        if (arrayList == null) {
            LogUtil.out(TAG, "routeplan() return for the origin nodes is null.");
            return false;
        }
        C4585b c4585b = new C4585b();
        c4585b.f21868a = arrayList.get(0);
        c4585b.f21869b = arrayList.get(1);
        c4585b.f21871d = 1;
        c4585b.f21873f = 4;
        c4585b.f21874g = 0;
        c4585b.f21875h = 0;
        c4585b.f21883p = this.mSingleRPListenerV2;
        if (c4585b.f21885r == null) {
            c4585b.f21885r = new Bundle();
        }
        c4585b.f21885r.putBoolean("extra_key_enter_routeguide", false);
        LogUtil.m37974e(TAG, "calcRouteForPBDataV2() start to calcRouteV2.");
        BNRoutePlaner.getInstance().m20484a(c4585b);
        return true;
    }

    public void writeRoutePlanResult(String str) {
        try {
            FileWriter fileWriter = new FileWriter(this.resultFile, true);
            fileWriter.write(str);
            fileWriter.append((CharSequence) " \r\n");
            fileWriter.flush();
            fileWriter.close();
        } catch (Exception e10) {
            LogUtil.m37974e(TAG, e10.toString());
        }
    }
}
