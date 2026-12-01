package com.baidu.navisdk.p159ui.widget.debug;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseExpandableListAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.behavrules.C4466c;
import com.baidu.navisdk.behavrules.C4490f;
import com.baidu.navisdk.behavrules.scene.C4500b;
import com.baidu.navisdk.behavrules.scene.InterfaceC4502d;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.brule.C4988b;
import com.baidu.navisdk.module.brule.business.util.C4992b;
import com.baidu.navisdk.module.cloudconfig.C5045g;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.navisdk.p159ui.widget.QARoutePlanDialog;
import com.baidu.navisdk.p159ui.widget.StatusButton;
import com.baidu.navisdk.util.common.C7252a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7293u0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7315b;
import com.baidu.navisdk.util.drivertool.C7317d;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7417b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comjni.engine.JNIEngine;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.baidu.location.BaiduLocationProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p272d2.AbstractC12945a;

/* JADX INFO: loaded from: classes3.dex */
public class BNDebugModelDialog extends Dialog {
    public static final boolean ANTI_CHEAT_DEBUG_SHOW = false;
    private ArrayAdapter<String> adapter;
    private CmdDebugModeGetURL cmdDebug;
    private final int[] hDivider;
    private final Activity mActivity;
    private DebugUrlAdapter mAdapter;
    private StatusButton mAntiCheatBtn;
    private View mAntiCheatView;
    private StatusButton mArRecordBox;
    private Button mBlueToothBlankBtn;
    private EditText mBlueToothBlankEt;
    private TextView mBuildTimeTv;
    private View mBuildView;
    private Button mCalcRoadVersionBtn;
    private EditText mCalcRoadVersionEt;
    private View mCalcRoadVersionView;
    private Button mCarPosDownBtn;
    private EditText mCarPosEt;
    private Button mCarPosUpBtn;
    private StatusButton mChallengeModeDebugBtn;
    private View mChallengeModeDebugView;
    protected ImageView mCloseIV;
    private Button mCloudConfigDecryptBtn;
    private StatusButton mCommuteDebugBtn;
    private View mCommuteDebugView;
    private Button mCreateRouteBtn;
    private StatusButton mCruiserDebugBtn;
    private View mCruiserDebugView;
    private StatusButton mDrivingToolOpenBtn;
    private Button mDrivingToolStartBtn;
    private ExpandableListView mELUrlDebugView;
    private Button mFutureTripEtaBtn;
    private EditText mFutureTripEtaEditText;
    private View mFutureTripEtaView;
    private StatusButton mGpsVdrBtn;
    private View mGpsVdrView;
    private List<DebugModeMessageBean> mGuideMsg;
    private final Handler mHandler;
    private StatusButton mHttpsDebugBtn;
    private View mHttpsDebugView;
    private StatusButton mIMEnvStatusButton;
    private StatusButton mImageLogBtn;
    private View mImageLogView;
    private EditText mInputEdt;
    private StatusButton mJavaLogBtn;
    private View mJavaLogView;
    private StatusButton mLaneLineStatus;
    private StatusButton mLargeScreenBox;
    private StatusButton mLeakBtn;
    private View mLeakView;
    private StatusButton mMockVdrBtn;
    private View mMockVdrView;
    private StatusButton mMonkeyBtn;
    private View mMonkeyView;
    private Button mMuitipleBtn;
    private StatusButton mNativeLogBtn;
    private View mNativeLogView;
    private StatusButton mNotificationDebugBtn;
    private View mNotificationDebugView;
    protected DialogInterface.OnCancelListener mOnCancelListener;
    private final View.OnClickListener mOnClickListener;
    private LinearLayout mPanelContainer;
    private RelativeLayout mRLGPSDebugView;
    private RelativeLayout mRLUrlDebugExpandView;
    private RelativeLayout mRLUrlDebugView;
    private View mRelaceMapRsBtn;
    private StatusButton mRootScreenBtn;
    private View mRootScreenView;
    private Button mRouteGuideVersionBtn;
    private EditText mRouteGuideVersionEt;
    private Spinner mRouteListSp;
    private LinearLayout mRouteLl;
    private StatusButton mSBGPSDebugView;
    private View mSceneGuideSelectBtn;
    private RelativeLayout mShowPullBtn;
    private Button mSingleDtBtn;
    private StatusButton.onStatusButtonClickListener mStatusButtonClickListener;
    private Button mStopDtBtn;
    private ImageView mTTSSpeedDownIv;
    private Button mTTSSpeedResetBtn;
    private TextView mTTSSpeedTv;
    private ImageView mTTSSpeedUpIv;
    private StatusButton mTTSVocoderBtn;
    private View mTTSVocoderView;
    private ImageView mTTSVolDownIv;
    private Button mTTSVolResetBtn;
    private TextView mTTSVolTv;
    private ImageView mTTSVolUpIv;
    private TextView mTVGPSDebugView;
    private TextView mTVUrlDebugColseView;
    private TextView mTVUrlDebugReverseView;
    private TextView mTVUrlDebugSaveColseView;
    private TextView mTVUrlDebugView;
    private Spinner mTaskListSp;
    private StatusButton mUseTextureBtn;
    private View mUseTextureView;
    private StatusButton mUserTestStatusButton;
    private TextView mUserTestTv;
    private RelativeLayout mUserTestView;
    private StatusButton mVDRBtn;
    private View mVDRView;
    private StatusButton mVmsrSwitchView;
    private StatusButton mVmsrVerifyView;
    private StatusButton qaCruiserBtn;
    private View qaCruiserView;
    private StatusButton rpNoUidDialogBtn;
    private View rpNoUidDialogView;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog$38 */
    public static /* synthetic */ class C718438 {

        /* JADX INFO: renamed from: $SwitchMap$com$baidu$navisdk$ui$widget$StatusButton$StatusButtonChild */
        static final /* synthetic */ int[] f34606x75aeabc4;

        static {
            int[] iArr = new int[StatusButton.StatusButtonChild.values().length];
            f34606x75aeabc4 = iArr;
            try {
                iArr[StatusButton.StatusButtonChild.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34606x75aeabc4[StatusButton.StatusButtonChild.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34606x75aeabc4[StatusButton.StatusButtonChild.MID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class DebugUrlAdapter extends BaseExpandableListAdapter {
        ViewHolder mViewHolder;

        public class ViewHolder {
            CheckBox mCb;
            TextView mTVUrl;

            private ViewHolder() {
            }
        }

        public DebugUrlAdapter() {
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getChild(int i10, int i11) {
            return ((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).serList.get(i11);
        }

        @Override // android.widget.ExpandableListAdapter
        public long getChildId(int i10, int i11) {
            return i11;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getChildView(int i10, int i11, boolean z10, View view, ViewGroup viewGroup) {
            DebugModeMessageSerBean debugModeMessageSerBean = ((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).serList.get(i11);
            if (view == null) {
                View viewInflate = JarUtils.inflate(BNDebugModelDialog.this.mActivity, C4662R.layout.nsdk_layout_debug_url_children, null);
                ViewHolder viewHolder = new ViewHolder();
                this.mViewHolder = viewHolder;
                viewHolder.mTVUrl = (TextView) viewInflate.findViewById(C4662R.id.second_textview);
                this.mViewHolder.mCb = (CheckBox) viewInflate.findViewById(C4662R.id.child_check_box);
                viewInflate.setTag(this.mViewHolder);
                view = viewInflate;
            } else {
                this.mViewHolder = (ViewHolder) view.getTag();
            }
            this.mViewHolder.mTVUrl.setText(debugModeMessageSerBean.key + HttpClient.ENDFLAG + debugModeMessageSerBean.value);
            this.mViewHolder.mCb.setFocusable(false);
            this.mViewHolder.mCb.setClickable(false);
            this.mViewHolder.mCb.setChecked(debugModeMessageSerBean.flag);
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public int getChildrenCount(int i10) {
            return ((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).serList.size();
        }

        @Override // android.widget.ExpandableListAdapter
        public Object getGroup(int i10) {
            return BNDebugModelDialog.this.mGuideMsg.get(i10);
        }

        @Override // android.widget.ExpandableListAdapter
        public int getGroupCount() {
            return BNDebugModelDialog.this.mGuideMsg.size();
        }

        @Override // android.widget.ExpandableListAdapter
        public long getGroupId(int i10) {
            return i10;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getGroupView(int i10, boolean z10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = JarUtils.inflate(BNDebugModelDialog.this.mActivity, C4662R.layout.nsdk_layout_debug_url_parent, null);
            }
            TextView textView = (TextView) view.findViewById(C4662R.id.parent_textview);
            if (i10 >= 0) {
                try {
                    if (i10 < BNDebugModelDialog.this.mGuideMsg.size()) {
                        textView.setText(((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).mSceneName);
                    }
                } catch (Exception unused) {
                }
            }
            return view;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean hasStableIds() {
            return true;
        }

        @Override // android.widget.ExpandableListAdapter
        public boolean isChildSelectable(int i10, int i11) {
            LogUtil.m37974e("wangyang", "selectable");
            return true;
        }
    }

    public class SpinnerSelectedListener implements AdapterView.OnItemSelectedListener {
        public SpinnerSelectedListener() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public class SpinnerURLSelectedListener implements AdapterView.OnItemSelectedListener {
        public SpinnerURLSelectedListener() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public BNDebugModelDialog(Activity activity) {
        super(activity);
        View viewOldInflate = null;
        this.mPanelContainer = null;
        this.mOnCancelListener = null;
        this.mJavaLogBtn = null;
        this.mNativeLogBtn = null;
        this.mBuildTimeTv = null;
        this.mBuildView = null;
        this.mJavaLogView = null;
        this.mNativeLogView = null;
        this.mMonkeyView = null;
        this.mMonkeyBtn = null;
        this.mAntiCheatView = null;
        this.mAntiCheatBtn = null;
        this.mGuideMsg = null;
        this.mOnClickListener = null;
        this.mStatusButtonClickListener = null;
        this.mTTSVocoderView = null;
        this.mTTSVocoderBtn = null;
        this.mTTSSpeedUpIv = null;
        this.mTTSSpeedDownIv = null;
        this.mTTSSpeedResetBtn = null;
        this.mTTSSpeedTv = null;
        this.mTTSVolTv = null;
        this.mTTSVolUpIv = null;
        this.mTTSVolDownIv = null;
        this.mTTSVolResetBtn = null;
        this.mNotificationDebugView = null;
        this.mNotificationDebugBtn = null;
        this.mRootScreenView = null;
        this.mRootScreenBtn = null;
        this.mImageLogView = null;
        this.mImageLogBtn = null;
        this.mCalcRoadVersionView = null;
        this.mCalcRoadVersionEt = null;
        this.mCalcRoadVersionBtn = null;
        this.mRouteGuideVersionEt = null;
        this.mRouteGuideVersionBtn = null;
        this.mBlueToothBlankEt = null;
        this.mBlueToothBlankBtn = null;
        this.mCloudConfigDecryptBtn = null;
        this.mHttpsDebugView = null;
        this.mHttpsDebugBtn = null;
        this.mVDRView = null;
        this.mVDRBtn = null;
        this.mLeakView = null;
        this.mLeakBtn = null;
        this.mGpsVdrView = null;
        this.mGpsVdrBtn = null;
        this.mCommuteDebugView = null;
        this.mCommuteDebugBtn = null;
        this.mCruiserDebugView = null;
        this.mCruiserDebugBtn = null;
        this.mChallengeModeDebugView = null;
        this.mChallengeModeDebugBtn = null;
        this.mFutureTripEtaView = null;
        this.mFutureTripEtaBtn = null;
        this.mFutureTripEtaEditText = null;
        this.mMockVdrView = null;
        this.mMockVdrBtn = null;
        this.mUseTextureView = null;
        this.mUseTextureBtn = null;
        this.qaCruiserView = null;
        this.qaCruiserBtn = null;
        this.rpNoUidDialogView = null;
        this.rpNoUidDialogBtn = null;
        this.mRelaceMapRsBtn = null;
        this.mSceneGuideSelectBtn = null;
        this.mLaneLineStatus = null;
        this.mArRecordBox = null;
        this.mLargeScreenBox = null;
        this.mCarPosEt = null;
        this.mCarPosUpBtn = null;
        this.mCarPosDownBtn = null;
        this.hDivider = new int[]{C4662R.id.bnav_rg_menu_h_divider_1, C4662R.id.bnav_rg_menu_h_divider_2, C4662R.id.bnav_rg_menu_h_divider_3, C4662R.id.bnav_rg_menu_h_divider_4, C4662R.id.bnav_rg_menu_h_divider_5, C4662R.id.bnav_rg_menu_h_divider_6, C4662R.id.bnav_rg_menu_h_divider_7, C4662R.id.bnav_rg_menu_h_divider_8, C4662R.id.bnav_rg_menu_h_divider_9};
        this.mHandler = new HandlerC7426a("DMD") { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.1
            @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
            public void onMessage(Message message) {
                if (1405 == message.what) {
                    int i10 = message.arg1;
                    BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                    if (i10 != 0) {
                        TipTool.onCreateToastDialog(bNDebugModelDialog.mActivity, "url配置请求失败 + error msg = " + message.arg1);
                        return;
                    }
                    bNDebugModelDialog.mGuideMsg = bNDebugModelDialog.cmdDebug.getGuideMsg();
                    if (BNDebugModelDialog.this.mGuideMsg == null || BNDebugModelDialog.this.mGuideMsg.size() <= 0) {
                        return;
                    }
                    if (BNDebugModelDialog.this.mAdapter == null) {
                        BNDebugModelDialog.this.mAdapter = BNDebugModelDialog.this.new DebugUrlAdapter();
                        BNDebugModelDialog.this.mELUrlDebugView.setAdapter(BNDebugModelDialog.this.mAdapter);
                    }
                    BNDebugModelDialog.this.mRLUrlDebugExpandView.setVisibility(0);
                }
            }
        };
        this.mActivity = activity;
        Window window = getWindow();
        requestWindowFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        window.getAttributes().gravity = 17;
        try {
            viewOldInflate = JarUtils.oldInflate(activity, C4662R.layout.nsdk_layout_debug_mode_dialog, null);
        } catch (Exception unused) {
        }
        if (viewOldInflate == null) {
            return;
        }
        setContentView(viewOldInflate);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        getWindow().getAttributes().gravity = 17;
        this.cmdDebug = new CmdDebugModeGetURL();
        findView();
        setCloseIVListener();
        initListener();
        initButtonStatus();
    }

    private void addNewSwitchBtnItem(String str, boolean z10, String str2, StatusButton.onStatusButtonClickListener onstatusbuttonclicklistener) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_debug_mode_switch_item, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C4662R.id.text);
        StatusButton statusButton = (StatusButton) viewInflate.findViewById(C4662R.id.btn);
        statusButton.setAllBtnClickListener(onstatusbuttonclicklistener);
        if (BNSettingManager.getBoolean(str, z10)) {
            statusButton.setLeftBtnChecked();
        } else {
            statusButton.setRightBtnChecked();
        }
        statusButton.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
        statusButton.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
        statusButton.setMidBtnGone(true);
        textView.setText(str2);
        this.mPanelContainer.addView(viewInflate, new ViewGroup.LayoutParams(-2, getContext().getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_menu_item_height)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decryptCloudConfigFile() {
        C7418c.m39119a().mo39123a((AbstractC7417b) new AbstractC7417b<String, Boolean>("decryptCloudConfigFile", null) { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.34
            @Override // com.baidu.navisdk.util.worker.AbstractC7417b
            public void callback(final Boolean bool) {
                C7418c.m39119a().mo18732a((AbstractC7421f) new AbstractC7421f<Boolean, String>("BNImageLoaderEngine-submit-2", bool) { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.34.1
                    @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                    public String execute() {
                        if (bool.booleanValue() && C4665a.m20958c().m20959a() != null) {
                            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "解码成功！请在/BaiduMap/bnav/cache/中查看");
                        }
                        return null;
                    }
                }, new C7420e(99, 0));
            }

            /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[Catch: IOException -> 0x0081, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0081, blocks: (B:23:0x007d, B:46:0x00a8), top: B:71:0x0029 }] */
            /* JADX WARN: Code duplicated, block: B:68:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:73:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:75:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:83:? A[SYNTHETIC] */
            @Override // com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public Boolean execute() throws Throwable {
                FileWriter fileWriter;
                FileWriter fileWriter2;
                String strM37976a;
                StringBuffer stringBuffer = new StringBuffer();
                C5045g c5045g = new C5045g();
                File fileM23267g = c5045g.m23267g();
                File file = new File(fileM23267g.getParent(), "initConfig_decrypt");
                if (file.exists()) {
                    file.delete();
                }
                char[] cArr = new char[1024];
                InputStreamReader inputStreamReader = null;
                FileWriter fileWriter3 = null;
                InputStreamReader inputStreamReader2 = null;
                try {
                    try {
                        file.createNewFile();
                        InputStreamReader inputStreamReader3 = new InputStreamReader(new FileInputStream(fileM23267g));
                        try {
                            try {
                                while (true) {
                                    try {
                                        int i10 = inputStreamReader3.read(cArr);
                                        if (i10 == -1) {
                                            break;
                                        }
                                        stringBuffer.append(cArr, 0, i10);
                                    } catch (Exception e10) {
                                        e = e10;
                                        fileWriter2 = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileWriter = fileWriter3;
                                        inputStreamReader = inputStreamReader3;
                                        if (inputStreamReader != null) {
                                            try {
                                                inputStreamReader.close();
                                            } catch (IOException e11) {
                                                e11.printStackTrace();
                                            }
                                        }
                                        if (fileWriter != null) {
                                            throw th;
                                        }
                                        try {
                                            fileWriter.close();
                                            throw th;
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                            throw th;
                                        }
                                    }
                                    inputStreamReader2 = inputStreamReader3;
                                    try {
                                        LogUtil.m37974e("EncryptData", e.toString());
                                        if (inputStreamReader2 != null) {
                                            try {
                                                inputStreamReader2.close();
                                            } catch (IOException e13) {
                                                e13.printStackTrace();
                                            }
                                        }
                                        if (fileWriter2 != null) {
                                            fileWriter2.close();
                                        }
                                        return Boolean.TRUE;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        inputStreamReader3 = inputStreamReader2;
                                        fileWriter3 = fileWriter2;
                                        fileWriter = fileWriter3;
                                        inputStreamReader = inputStreamReader3;
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (fileWriter != null) {
                                            throw th;
                                        }
                                        fileWriter.close();
                                        throw th;
                                    }
                                }
                                inputStreamReader3.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                            fileWriter2.write(strM37976a);
                            fileWriter2.close();
                            fileWriter2.close();
                        } catch (Exception e15) {
                            e = e15;
                            inputStreamReader2 = inputStreamReader3;
                            LogUtil.m37974e("EncryptData", e.toString());
                            if (inputStreamReader2 != null) {
                                inputStreamReader2.close();
                            }
                            if (fileWriter2 != null) {
                                fileWriter2.close();
                            }
                            return Boolean.TRUE;
                        } catch (Throwable th4) {
                            th = th4;
                            fileWriter3 = fileWriter2;
                            fileWriter = fileWriter3;
                            inputStreamReader = inputStreamReader3;
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileWriter != null) {
                                throw th;
                            }
                            fileWriter.close();
                            throw th;
                        }
                        strM37976a = C7252a.m37976a(c5045g.m23269i(), stringBuffer.toString());
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("EncryptData", "decrypt content: " + strM37976a);
                        }
                        fileWriter2 = new FileWriter(file);
                    } catch (IOException e16) {
                        e16.printStackTrace();
                    }
                } catch (Exception e17) {
                    e = e17;
                    fileWriter2 = null;
                } catch (Throwable th5) {
                    th = th5;
                    fileWriter = null;
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileWriter != null) {
                        throw th;
                    }
                    fileWriter.close();
                    throw th;
                }
                return Boolean.TRUE;
            }
        }, new C7420e(99, 0));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    private int getSpeIndexFromUrl(String str) {
        int i10;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.startsWith(BNWebViewClient.URL_HTTP_PREFIX)) {
            i10 = 7;
            if (str.length() > 7) {
                str = str.substring(7);
            } else if (str.startsWith(BNWebViewClient.URL_HTTPS_PREFIX)) {
                i10 = 8;
                if (str.length() > 8) {
                    str = str.substring(8);
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
        } else if (str.startsWith(BNWebViewClient.URL_HTTPS_PREFIX)) {
            i10 = 8;
            if (str.length() > 8) {
                str = str.substring(8);
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        return str.indexOf(WatchConstant.FAT_FS_ROOT) + i10;
    }

    private String getUrlHost(String str) {
        int speIndexFromUrl = getSpeIndexFromUrl(str);
        if (speIndexFromUrl >= 0 && str != null && str.length() > speIndexFromUrl + 1) {
            return str.substring(0, speIndexFromUrl);
        }
        return null;
    }

    private String getUrlWithNoHost(String str) {
        int i10;
        int speIndexFromUrl = getSpeIndexFromUrl(str);
        if (speIndexFromUrl >= 0 && str != null && str.length() > (i10 = speIndexFromUrl + 1)) {
            return str.substring(i10);
        }
        return null;
    }

    private void initListener() {
        initStatusButtonClickListener();
        StatusButton statusButton = this.mJavaLogBtn;
        if (statusButton != null) {
            statusButton.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton2 = this.mNotificationDebugBtn;
        if (statusButton2 != null) {
            statusButton2.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton3 = this.mRootScreenBtn;
        if (statusButton3 != null) {
            statusButton3.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton4 = this.mImageLogBtn;
        if (statusButton4 != null) {
            statusButton4.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton5 = this.mHttpsDebugBtn;
        if (statusButton5 != null) {
            statusButton5.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton6 = this.mNativeLogBtn;
        if (statusButton6 != null) {
            statusButton6.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton7 = this.mMonkeyBtn;
        if (statusButton7 != null) {
            statusButton7.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton8 = this.mTTSVocoderBtn;
        if (statusButton8 != null) {
            statusButton8.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton9 = this.mSBGPSDebugView;
        if (statusButton9 != null) {
            statusButton9.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton10 = this.mUserTestStatusButton;
        if (statusButton10 != null) {
            statusButton10.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton11 = this.mDrivingToolOpenBtn;
        if (statusButton11 != null) {
            statusButton11.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton12 = this.mVmsrSwitchView;
        if (statusButton12 != null) {
            statusButton12.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton13 = this.mVmsrVerifyView;
        if (statusButton13 != null) {
            statusButton13.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        ImageView imageView = this.mTTSSpeedUpIv;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.21
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mTTSSpeedTv != null) {
                        int i10 = Integer.parseInt(BNDebugModelDialog.this.mTTSSpeedTv.getText().toString());
                        BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                        if (i10 >= 9) {
                            TipTool.onCreateToastDialog(bNDebugModelDialog.mActivity, "当前为最高语速");
                            return;
                        }
                        int i11 = i10 + 1;
                        bNDebugModelDialog.mTTSSpeedTv.setText(String.valueOf(i11));
                        BNSettingManager.setTTSSpeedParam(i11);
                    }
                }
            });
        }
        ImageView imageView2 = this.mTTSSpeedDownIv;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.22
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mTTSSpeedTv != null) {
                        int i10 = Integer.parseInt(BNDebugModelDialog.this.mTTSSpeedTv.getText().toString());
                        BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                        if (i10 <= 0) {
                            TipTool.onCreateToastDialog(bNDebugModelDialog.mActivity, "当前为最低语速");
                            return;
                        }
                        int i11 = i10 - 1;
                        bNDebugModelDialog.mTTSSpeedTv.setText(String.valueOf(i11));
                        BNSettingManager.setTTSSpeedParam(i11);
                    }
                }
            });
        }
        Button button = this.mTTSSpeedResetBtn;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.23
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mTTSSpeedTv != null) {
                        BNDebugModelDialog.this.mTTSSpeedTv.setText(String.valueOf(5));
                    }
                    BNSettingManager.setTTSSpeedParam(5);
                }
            });
        }
        ImageView imageView3 = this.mTTSVolUpIv;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.24
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mTTSVolTv != null) {
                        int i10 = Integer.parseInt(BNDebugModelDialog.this.mTTSVolTv.getText().toString());
                        BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                        if (i10 >= 15) {
                            TipTool.onCreateToastDialog(bNDebugModelDialog.mActivity, "当前为最高音量");
                            return;
                        }
                        int i11 = i10 + 1;
                        bNDebugModelDialog.mTTSVolTv.setText(String.valueOf(i11));
                        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
                        if (voiceInterfaceImplProxyM21165o != null) {
                            voiceInterfaceImplProxyM21165o.setTTSVolParam(i11);
                        }
                    }
                }
            });
        }
        ImageView imageView4 = this.mTTSVolDownIv;
        if (imageView4 != null) {
            imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.25
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mTTSVolTv != null) {
                        int i10 = Integer.parseInt(BNDebugModelDialog.this.mTTSVolTv.getText().toString());
                        BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                        if (i10 <= 0) {
                            TipTool.onCreateToastDialog(bNDebugModelDialog.mActivity, "当前为最低音量");
                            return;
                        }
                        int i11 = i10 - 1;
                        bNDebugModelDialog.mTTSVolTv.setText(String.valueOf(i11));
                        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
                        if (voiceInterfaceImplProxyM21165o != null) {
                            voiceInterfaceImplProxyM21165o.setTTSVolParam(i11);
                        }
                    }
                }
            });
        }
        Button button2 = this.mTTSVolResetBtn;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.26
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mTTSVolTv != null) {
                        BNDebugModelDialog.this.mTTSVolTv.setText(String.valueOf(9));
                    }
                    VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
                    if (voiceInterfaceImplProxyM21165o != null) {
                        voiceInterfaceImplProxyM21165o.setTTSVolParam(9);
                    }
                }
            });
        }
        Button button3 = this.mCalcRoadVersionBtn;
        if (button3 != null && this.mCalcRoadVersionEt != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.27
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String string = BNDebugModelDialog.this.mCalcRoadVersionEt.getText().toString();
                    if ("100".equals(string)) {
                        try {
                            Thread.currentThread();
                            Thread.sleep(BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS);
                        } catch (Exception unused) {
                        }
                    }
                    if (C7283p0.m38228d(string)) {
                        string = "0";
                    }
                    JNIGuidanceControl.getInstance().loadUrlAddrConfigParams("AndroidRpVer", string);
                    BNSettingManager.setDebugModeCalcRoadVersion(string);
                }
            });
        }
        Button button4 = this.mRouteGuideVersionBtn;
        if (button4 != null && this.mRouteGuideVersionEt != null) {
            button4.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.28
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String string = BNDebugModelDialog.this.mRouteGuideVersionEt.getText().toString();
                    if (C7283p0.m38228d(string)) {
                        string = "0";
                    }
                    JNIGuidanceControl.getInstance().loadUrlAddrConfigParams("RgDicVer", string);
                    BNSettingManager.setDebugModeRouteGuideVersion(string);
                }
            });
        }
        Button button5 = this.mBlueToothBlankBtn;
        if (button5 != null) {
            button5.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.29
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String string = BNDebugModelDialog.this.mBlueToothBlankEt.getText().toString();
                    if (C7283p0.m38228d(string)) {
                        string = "-1";
                    }
                    int iIntValue = Integer.valueOf(string).intValue();
                    if (iIntValue < -1 || iIntValue > 7) {
                        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "请输入-1到7之间的数字");
                    } else {
                        BNSettingManager.putInt("BlueToothBlankRate", iIntValue);
                    }
                }
            });
        }
        Button button6 = this.mCloudConfigDecryptBtn;
        if (button6 != null) {
            button6.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.30
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BNDebugModelDialog.this.decryptCloudConfigFile();
                }
            });
        }
        StatusButton statusButton14 = this.mVDRBtn;
        if (statusButton14 != null) {
            statusButton14.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton15 = this.mLeakBtn;
        if (statusButton15 != null) {
            statusButton15.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton16 = this.mGpsVdrBtn;
        if (statusButton16 != null) {
            statusButton16.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton17 = this.mCommuteDebugBtn;
        if (statusButton17 != null) {
            statusButton17.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton18 = this.mCruiserDebugBtn;
        if (statusButton18 != null) {
            statusButton18.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton19 = this.mChallengeModeDebugBtn;
        if (statusButton19 != null) {
            statusButton19.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton20 = this.mMockVdrBtn;
        if (statusButton20 != null) {
            statusButton20.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton21 = this.mUseTextureBtn;
        if (statusButton21 != null) {
            statusButton21.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton22 = this.qaCruiserBtn;
        if (statusButton22 != null) {
            statusButton22.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton23 = this.rpNoUidDialogBtn;
        if (statusButton23 != null) {
            statusButton23.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton24 = this.mLaneLineStatus;
        if (statusButton24 != null) {
            statusButton24.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton25 = this.mIMEnvStatusButton;
        if (statusButton25 != null) {
            statusButton25.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        Button button7 = this.mFutureTripEtaBtn;
        if (button7 != null) {
            button7.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.31
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (BNDebugModelDialog.this.mFutureTripEtaEditText == null || BNDebugModelDialog.this.mFutureTripEtaEditText.getText() == null || TextUtils.isEmpty(BNDebugModelDialog.this.mFutureTripEtaEditText.getText().toString())) {
                        TipTool.onCreateDebugToast(BNDebugModelDialog.this.getContext(), "what's your problem ?");
                    } else {
                        BNSettingManager.setFutureTripEtaDebugUrl(BNDebugModelDialog.this.mFutureTripEtaEditText.getText().toString());
                    }
                }
            });
        }
        StatusButton statusButton26 = this.mArRecordBox;
        if (statusButton26 != null) {
            statusButton26.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        StatusButton statusButton27 = this.mLargeScreenBox;
        if (statusButton27 != null) {
            statusButton27.setAllBtnClickListener(this.mStatusButtonClickListener);
        }
        Button button8 = this.mCarPosDownBtn;
        if (button8 != null && this.mCarPosEt != null) {
            button8.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.32
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String string = BNDebugModelDialog.this.mCarPosEt.getText().toString();
                    if (TextUtils.isEmpty(string)) {
                        BNDebugUtils.sHdCarLogoOffsetY = 0;
                        return;
                    }
                    try {
                        BNDebugUtils.sHdCarLogoOffsetY = -Integer.parseInt(string);
                    } catch (NumberFormatException e10) {
                        e10.printStackTrace();
                    }
                }
            });
        }
        Button button9 = this.mCarPosUpBtn;
        if (button9 == null || this.mCarPosEt == null) {
            return;
        }
        button9.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.33
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String string = BNDebugModelDialog.this.mCarPosEt.getText().toString();
                if (TextUtils.isEmpty(string)) {
                    BNDebugUtils.sHdCarLogoOffsetY = 0;
                    return;
                }
                try {
                    BNDebugUtils.sHdCarLogoOffsetY = Integer.parseInt(string);
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
            }
        });
    }

    private void initStatusButtonClickListener() {
        this.mStatusButtonClickListener = new StatusButton.onStatusButtonClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.20
            /* JADX WARN: Code duplicated, block: B:313:0x046d  */
            @Override // com.baidu.navisdk.ui.widget.StatusButton.onStatusButtonClickListener
            public void onClick(StatusButton statusButton, StatusButton.StatusButtonChild statusButtonChild) {
                int i10 = 2;
                if (statusButton == BNDebugModelDialog.this.mJavaLogBtn && BNDebugModelDialog.this.mJavaLogBtn != null) {
                    int i11 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i11 == 1) {
                        BNSettingManager.setShowJavaLog(true);
                        C4666b.m21049e(true);
                        return;
                    } else {
                        if (i11 != 2) {
                            return;
                        }
                        BNSettingManager.setShowJavaLog(false);
                        C4666b.m21049e(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mNotificationDebugBtn && BNDebugModelDialog.this.mNotificationDebugBtn != null) {
                    int i12 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    return;
                }
                if (statusButton == BNDebugModelDialog.this.mRootScreenBtn && BNDebugModelDialog.this.mRootScreenBtn != null) {
                    int i13 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i13 == 1) {
                        BNSettingManager.setRootScreenOpen(true);
                        return;
                    } else {
                        if (i13 != 2) {
                            return;
                        }
                        BNSettingManager.setRootScreenOpen(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mImageLogBtn && BNDebugModelDialog.this.mImageLogBtn != null) {
                    int i14 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i14 == 1) {
                        JNIGuidanceControl.getInstance().setMapLoggerOpen(true);
                        return;
                    } else {
                        if (i14 != 2) {
                            return;
                        }
                        JNIGuidanceControl.getInstance().setMapLoggerOpen(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mHttpsDebugBtn && BNDebugModelDialog.this.mHttpsDebugBtn != null) {
                    int i15 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i15 == 1) {
                        BNSettingManager.setUseHttpsOfflineURL(true);
                        return;
                    } else {
                        if (i15 != 2) {
                            return;
                        }
                        BNSettingManager.setUseHttpsOfflineURL(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mNativeLogBtn && BNDebugModelDialog.this.mNativeLogBtn != null) {
                    int i16 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i16 == 1) {
                        BNSettingManager.setShowNativeLog(true);
                        JNIEngine.setOpenLog(true);
                        return;
                    } else {
                        if (i16 != 2) {
                            return;
                        }
                        BNSettingManager.setShowNativeLog(false);
                        JNIEngine.setOpenLog(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mMonkeyBtn && BNDebugModelDialog.this.mMonkeyBtn != null) {
                    int i17 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i17 == 1) {
                        BNSettingManager.setMonkey(true);
                        return;
                    } else {
                        if (i17 != 2) {
                            return;
                        }
                        BNSettingManager.setMonkey(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mTTSVocoderBtn && BNDebugModelDialog.this.mTTSVocoderBtn != null) {
                    int i18 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i18 == 1) {
                        BNSettingManager.setTTSVocoderParam("0");
                        return;
                    } else if (i18 == 2) {
                        BNSettingManager.setTTSVocoderParam(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                        return;
                    } else {
                        if (i18 != 3) {
                            return;
                        }
                        BNSettingManager.setTTSVocoderParam("1");
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mSBGPSDebugView && BNDebugModelDialog.this.mSBGPSDebugView != null) {
                    int i19 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i19 == 1) {
                        BNSettingManager.setGPSDebug(true);
                        return;
                    } else {
                        if (i19 != 2) {
                            return;
                        }
                        BNSettingManager.setGPSDebug(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mDrivingToolOpenBtn && BNDebugModelDialog.this.mDrivingToolOpenBtn != null) {
                    if (C718438.f34606x75aeabc4[statusButtonChild.ordinal()] != 1) {
                        return;
                    }
                    if (!C7317d.m38471a()) {
                        BNSettingManager.setShowingDrivingTool(false);
                        BNDebugModelDialog.this.mDrivingToolOpenBtn.setRightBtnChecked();
                        return;
                    }
                    BNDebugModelDialog.this.mDrivingToolOpenBtn.setVisibility(8);
                    BNDebugModelDialog.this.mSingleDtBtn.setVisibility(0);
                    BNDebugModelDialog.this.mShowPullBtn.setVisibility(0);
                    BNDebugModelDialog.this.mRouteLl.setVisibility(8);
                    BNDebugModelDialog.this.mMuitipleBtn.setVisibility(0);
                    C7315b.m38433n().f34892F = true;
                    C7315b.m38433n().f34912q = "0";
                    return;
                }
                if (statusButton == BNDebugModelDialog.this.mUserTestStatusButton && BNDebugModelDialog.this.mUserTestTv != null) {
                    int i20 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i20 == 1) {
                        BNSettingManager.setVirtualManOpen(true);
                        return;
                    } else {
                        if (i20 != 2) {
                            return;
                        }
                        BNSettingManager.setVirtualManOpen(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mVmsrSwitchView) {
                    int i21 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i21 == 1) {
                        C5381c.f26314h = true;
                        return;
                    } else {
                        if (i21 != 2) {
                            return;
                        }
                        C5381c.f26314h = false;
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mVmsrVerifyView) {
                    int i22 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i22 == 1) {
                        C5381c.f26315i = true;
                        return;
                    } else {
                        if (i22 != 2) {
                            return;
                        }
                        C5381c.f26315i = false;
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mVDRBtn && BNDebugModelDialog.this.mVDRBtn != null) {
                    int i23 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i23 == 1) {
                        BNSettingManager.enableVDRg(true);
                        return;
                    } else {
                        if (i23 != 2) {
                            return;
                        }
                        BNSettingManager.enableVDRg(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mLeakBtn && BNDebugModelDialog.this.mLeakBtn != null) {
                    int i24 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i24 == 1) {
                        BNSettingManager.enableLeak(true);
                        return;
                    } else {
                        if (i24 != 2) {
                            return;
                        }
                        BNSettingManager.enableLeak(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mGpsVdrBtn && BNDebugModelDialog.this.mGpsVdrBtn != null) {
                    int i25 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i25 == 1) {
                        BNSettingManager.setGpsCloseVdrFunctionNormal(1);
                        return;
                    } else {
                        if (i25 != 2) {
                            return;
                        }
                        BNSettingManager.setGpsCloseVdrFunctionNormal(0);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mCommuteDebugBtn && BNDebugModelDialog.this.mCommuteDebugBtn != null) {
                    int i26 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i26 == 1) {
                        BNSettingManager.putBoolean(SettingParams.Key.COMMUTE_DEBUG, true);
                        return;
                    } else {
                        if (i26 != 2) {
                            return;
                        }
                        BNSettingManager.putBoolean(SettingParams.Key.COMMUTE_DEBUG, false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mCruiserDebugBtn && BNDebugModelDialog.this.mCruiserDebugBtn != null) {
                    int i27 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i27 == 1) {
                        BNSettingManager.putBoolean(SettingParams.Key.SYNC_EDOG_TRAJECTORY_TO_MAP, true);
                        return;
                    } else {
                        if (i27 != 2) {
                            return;
                        }
                        BNSettingManager.putBoolean(SettingParams.Key.SYNC_EDOG_TRAJECTORY_TO_MAP, false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mChallengeModeDebugBtn && BNDebugModelDialog.this.mChallengeModeDebugBtn != null) {
                    int i28 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i28 == 1) {
                        BNSettingManager.putBoolean(SettingParams.Key.CHALLENGE_MODE_DEBUG, true);
                        return;
                    } else {
                        if (i28 != 2) {
                            return;
                        }
                        BNSettingManager.putBoolean(SettingParams.Key.CHALLENGE_MODE_DEBUG, false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mMockVdrBtn && BNDebugModelDialog.this.mMockVdrBtn != null) {
                    int i29 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i29 != 1) {
                        if (i29 != 2) {
                            return;
                        }
                        BNSettingManager.enableVDRMockForDebug(false);
                        return;
                    } else {
                        BNSettingManager.enableVDRMockForDebug(true);
                        if (BNSettingManager.isVDREnabled()) {
                            return;
                        }
                        TipTool.onCreateToastDialog(BNDebugModelDialog.this.mMockVdrBtn.getContext(), "请同时开启VDR");
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mUseTextureBtn && BNDebugModelDialog.this.mUseTextureBtn != null) {
                    int i30 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i30 == 1) {
                        BNSettingManager.setUseTextureViewDebugEnabled(true);
                        return;
                    } else {
                        if (i30 != 2) {
                            return;
                        }
                        BNSettingManager.setUseTextureViewDebugEnabled(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.qaCruiserBtn && BNDebugModelDialog.this.qaCruiserBtn != null) {
                    if (C718438.f34606x75aeabc4[statusButtonChild.ordinal()] != 1) {
                        return;
                    }
                    new QARoutePlanDialog(C4665a.m20958c().m20961b()).show();
                    return;
                }
                if (statusButton == BNDebugModelDialog.this.rpNoUidDialogBtn && BNDebugModelDialog.this.rpNoUidDialogBtn != null) {
                    int i31 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i31 == 1) {
                        BNSettingManager.setRpNoUidDialogDebugEnabled(true);
                        return;
                    } else {
                        if (i31 != 2) {
                            return;
                        }
                        BNSettingManager.setRpNoUidDialogDebugEnabled(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mLaneLineStatus && BNDebugModelDialog.this.mLaneLineStatus != null) {
                    int i32 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i32 == 1) {
                        BNSettingManager.setLaneLineDebugEnabled(true);
                        return;
                    } else {
                        if (i32 != 2) {
                            return;
                        }
                        BNSettingManager.setLaneLineDebugEnabled(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mArRecordBox && BNDebugModelDialog.this.mArRecordBox != null) {
                    int i33 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i33 == 1) {
                        BNSettingManager.setArRecord(true);
                        return;
                    } else {
                        if (i33 != 2) {
                            return;
                        }
                        BNSettingManager.setArRecord(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mLargeScreenBox && BNDebugModelDialog.this.mLargeScreenBox != null) {
                    int i34 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i34 == 1) {
                        BNSettingManager.setLargeScreenDebugEnabled(true);
                        return;
                    } else {
                        if (i34 != 2) {
                            return;
                        }
                        BNSettingManager.setLargeScreenDebugEnabled(false);
                        return;
                    }
                }
                if (statusButton == BNDebugModelDialog.this.mIMEnvStatusButton) {
                    SharedPreferences sharedPreferences = BNDebugModelDialog.this.mActivity.getSharedPreferences("map_pref", 0);
                    int i35 = sharedPreferences.getInt("im_env", 0);
                    int i36 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                    if (i36 == 1) {
                        i10 = 0;
                    } else if (i36 != 2) {
                        if (i36 != 3) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                    }
                    if (i10 != i35) {
                        BNDebugModelDialog.this.mActivity.getSharedPreferences("blcp_sp", 0).edit().putString("blcp_token", "").apply();
                        sharedPreferences.edit().putInt("im_env", i10).apply();
                        TipTool.toast("IM环境重启生效");
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mapReplaceChangeVersion() {
        String str = this.mActivity.getFilesDir().getAbsoluteFile() + "/cfg/a/DVVersion.cfg";
        try {
            JSONObject jSONObject = new JSONObject(C7294v.m38317d(str));
            JSONArray jSONArray = jSONObject.getJSONArray("assets");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                jSONArray.getJSONObject(i10).put("version", 9999);
            }
            C7294v.m38314b(str, jSONObject.toString());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceMap() {
        ActivityResultUtil.getInstance().startActivityForResult(C4665a.m20958c().m20961b(), new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), 4112, new ActivityResultUtil.Callback() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.37
            @Override // com.baidu.navisdk.ui.widget.debug.ActivityResultUtil.Callback
            public void onActivityForResult(int i10, int i11, Intent intent) {
                if (i10 == 4112 && i11 == -1) {
                    if (!C7293u0.m38310a(AbstractC12945a.m69842f(BNDebugModelDialog.this.mActivity, intent.getData()), AbstractC12945a.m69841e(new File(BNDebugModelDialog.this.mActivity.getFilesDir().getAbsolutePath() + "/cfg/a/")), BNDebugModelDialog.this.mActivity)) {
                        TipTool.toast("替换失败");
                    } else {
                        BNDebugModelDialog.this.mapReplaceChangeVersion();
                        TipTool.toast("替换成功，重启生效");
                    }
                }
            }
        });
    }

    public static void resetDebugStatus() {
        String debugModeCalcRoadVersion = BNSettingManager.getDebugModeCalcRoadVersion();
        if (!"0".equals(debugModeCalcRoadVersion)) {
            JNIGuidanceControl.getInstance().loadUrlAddrConfigParams("AndroidRpVer", debugModeCalcRoadVersion);
        }
        BNSettingManager.setShowJavaLog(false);
        if (JNIGuidanceControl.getInstance().isMapLoggerOpen()) {
            JNIGuidanceControl.getInstance().setMapLoggerOpen(false);
        }
        if (BNSettingManager.isRootScreenOpen()) {
            BNSettingManager.setRootScreenOpen(false);
        }
        if (BNSettingManager.isUseHttpsOfflineURL()) {
            BNSettingManager.setUseHttpsOfflineURL(false);
        }
        if (BNSettingManager.isShowNativeLog()) {
            BNSettingManager.setShowNativeLog(false);
        }
        if (BNSettingManager.isMonkey()) {
            BNSettingManager.setMonkey(false);
        }
        if (BNSettingManager.isGPSDebug()) {
            BNSettingManager.setGPSDebug(false);
        }
        if (BNSettingManager.isShowingDrivingTool()) {
            BNSettingManager.setShowingDrivingTool(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void synUrlHostOneMoudlue(DebugModeMessageSerBean debugModeMessageSerBean) {
        if (debugModeMessageSerBean != null && debugModeMessageSerBean.key.equals("UGCEventUpload")) {
            if (!debugModeMessageSerBean.flag) {
                C7326b.m38528d().m38532a("UgcEventFeedback", C7326b.m38528d().m38531a("UgcEventFeedback"));
                C7326b.m38528d().m38532a("ugcRcEventCounts", C7326b.m38528d().m38531a("ugcRcEventCounts"));
                C7326b.m38528d().m38532a("UgcGetEventDetail", C7326b.m38528d().m38531a("UgcGetEventDetail"));
                C7326b.m38528d().m38532a("ugcGetEventCount", C7326b.m38528d().m38531a("ugcGetEventCount"));
                return;
            }
            String urlHost = getUrlHost(debugModeMessageSerBean.value);
            String urlWithNoHost = getUrlWithNoHost(C7326b.m38528d().m38531a("UgcEventFeedback"));
            if (urlHost == null) {
                return;
            }
            if (urlWithNoHost != null) {
                C7326b.m38528d().m38532a("UgcEventFeedback", urlHost + WatchConstant.FAT_FS_ROOT + urlWithNoHost);
            }
            String urlWithNoHost2 = getUrlWithNoHost(C7326b.m38528d().m38531a("ugcRcEventCounts"));
            if (urlWithNoHost2 != null) {
                C7326b.m38528d().m38532a("ugcRcEventCounts", urlHost + WatchConstant.FAT_FS_ROOT + urlWithNoHost2);
            }
            String urlWithNoHost3 = getUrlWithNoHost(C7326b.m38528d().m38531a("UgcGetEventDetail"));
            if (urlWithNoHost3 != null) {
                C7326b.m38528d().m38532a("UgcGetEventDetail", urlHost + WatchConstant.FAT_FS_ROOT + urlWithNoHost3);
            }
            String urlWithNoHost4 = getUrlWithNoHost(C7326b.m38528d().m38531a("ugcGetEventCount"));
            if (urlWithNoHost4 != null) {
                C7326b.m38528d().m38532a("ugcGetEventCount", urlHost + WatchConstant.FAT_FS_ROOT + urlWithNoHost4);
            }
        }
    }

    public void findView() {
        View view;
        View view2;
        View view3;
        RelativeLayout relativeLayout;
        StatusButton statusButton;
        this.mPanelContainer = (LinearLayout) findViewById(C4662R.id.bnav_rg_menu_func_panel);
        this.mCloseIV = (ImageView) findViewById(C4662R.id.iv_dialog_close);
        this.mBuildView = findViewById(C4662R.id.bnav_rg_menu_factory_build_item);
        this.mJavaLogView = findViewById(C4662R.id.bnav_rg_menu_factory_java_log);
        View viewFindViewById = findViewById(C4662R.id.bnav_rg_menu_factory_native_log);
        this.mNativeLogView = viewFindViewById;
        viewFindViewById.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view4) {
                BNMapController.getInstance().getMapController().m40039a(0, (ArrayList<Bundle>) null);
                return false;
            }
        });
        this.mMonkeyView = findViewById(C4662R.id.bnav_rg_menu_factory_monkey);
        this.mBuildTimeTv = (TextView) findViewById(C4662R.id.bnav_rg_menu_build_item_tv);
        this.mJavaLogBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_java_log_checkbox);
        this.mNativeLogBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_native_log_checkbox);
        this.mMonkeyBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_monkey_checkbox);
        this.mTTSVocoderView = findViewById(C4662R.id.bnav_rg_menu_factory_tts_vocoder_debug);
        this.mTTSVocoderBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_tts_vocoder_checkbox);
        this.mAntiCheatView = findViewById(C4662R.id.bnav_rg_menu_factory_antic);
        this.mAntiCheatBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_antic_checkbox);
        this.mTTSSpeedUpIv = (ImageView) findViewById(C4662R.id.bnav_rg_menu_tts_speed_debug_up_iv);
        this.mTTSSpeedDownIv = (ImageView) findViewById(C4662R.id.bnav_rg_menu_tts_speed_debug_down_iv);
        this.mTTSSpeedResetBtn = (Button) findViewById(C4662R.id.bnav_rg_menu_tts_speed_debug_reset_btn);
        this.mTTSSpeedTv = (TextView) findViewById(C4662R.id.bnav_rg_menu_tts_speed_num_debug_tv);
        this.mTTSVolTv = (TextView) findViewById(C4662R.id.bnav_rg_menu_tts_vol_num_debug_tv);
        this.mTTSVolUpIv = (ImageView) findViewById(C4662R.id.bnav_rg_menu_tts_vol_debug_up_iv);
        this.mTTSVolDownIv = (ImageView) findViewById(C4662R.id.bnav_rg_menu_tts_vol_debug_down_iv);
        this.mTTSVolResetBtn = (Button) findViewById(C4662R.id.bnav_rg_menu_tts_vol_debug_reset_btn);
        this.mVmsrSwitchView = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_vmsr_switch_checkbox);
        this.mVmsrVerifyView = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_vmsr_verify_checkbox);
        this.mRLGPSDebugView = (RelativeLayout) findViewById(C4662R.id.bnav_rg_menu_factory_gps_debug);
        this.mTVGPSDebugView = (TextView) findViewById(C4662R.id.bnav_rg_menu_gps_debug_tv);
        this.mSBGPSDebugView = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_gps_checkbox);
        this.mUserTestView = (RelativeLayout) findViewById(C4662R.id.bnav_rg_menu_performstat_user_test);
        this.mUserTestTv = (TextView) findViewById(C4662R.id.bnav_rg_menu_performstat_user_test_tv);
        this.mUserTestStatusButton = (StatusButton) findViewById(C4662R.id.bnav_rg_performstat_user_test_checkbox);
        this.mIMEnvStatusButton = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_im_env_status);
        this.mRLUrlDebugView = (RelativeLayout) findViewById(C4662R.id.bnav_rg_menu_factory_debug_url);
        this.mTVUrlDebugView = (TextView) findViewById(C4662R.id.bnav_rg_menu_factory_debug_url_tv);
        this.mRLUrlDebugExpandView = (RelativeLayout) findViewById(C4662R.id.bnav_rl_expandable_debug_url);
        this.mELUrlDebugView = (ExpandableListView) findViewById(C4662R.id.bnav_rg_expandable_debug_url);
        this.mNotificationDebugView = findViewById(C4662R.id.bnav_rg_menu_factory_notification_layout);
        this.mNotificationDebugBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_java_notification_checkbox);
        this.mRootScreenView = findViewById(C4662R.id.bnav_rg_menu_factory_root_switch);
        this.mRootScreenBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_root_screen_checkbox);
        this.mImageLogView = findViewById(C4662R.id.bnav_rg_menu_factory_image_switch);
        this.mImageLogBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_image_log_checkbox);
        this.mCalcRoadVersionView = findViewById(C4662R.id.bnav_rg_calc_road_version_rl);
        this.mCalcRoadVersionEt = (EditText) findViewById(C4662R.id.bnav_rg_calc_road_version_et);
        this.mCalcRoadVersionBtn = (Button) findViewById(C4662R.id.bnav_rg_calc_road_version_btn);
        this.mCalcRoadVersionEt.setText(BNSettingManager.getDebugModeCalcRoadVersion());
        this.mRouteGuideVersionEt = (EditText) findViewById(C4662R.id.bnav_rg_routeguide_version_et);
        this.mRouteGuideVersionBtn = (Button) findViewById(C4662R.id.bnav_rg_routeguide_version_btn);
        this.mRouteGuideVersionEt.setText(BNSettingManager.getDebugModeRouteGuideVersion());
        this.mBlueToothBlankEt = (EditText) findViewById(C4662R.id.bnav_rg_bluetooth_sample_level_et);
        this.mBlueToothBlankBtn = (Button) findViewById(C4662R.id.bnav_rg_bluetooth_sample_level_btn);
        this.mBlueToothBlankEt.setText(String.valueOf(BNSettingManager.getInt("BlueToothBlankRate", -1)));
        this.mCloudConfigDecryptBtn = (Button) findViewById(C4662R.id.bnav_rg_cloud_config_decrypt_btn);
        this.mHttpsDebugView = findViewById(C4662R.id.bnav_rg_menu_factory_https_layout);
        this.mHttpsDebugBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_java_https_checkbox);
        this.mVDRView = findViewById(C4662R.id.bnav_rg_menu_vdr_switch);
        this.mVDRBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_vdr_checkbox);
        this.mLeakView = findViewById(C4662R.id.bnav_rg_menu_leak_switch);
        this.mLeakBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_leak_checkbox);
        this.mGpsVdrView = findViewById(C4662R.id.bnav_rg_menu_vdr_gps_switch);
        this.mGpsVdrBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_vdr_gps_checkbox);
        this.mCommuteDebugView = findViewById(C4662R.id.bnav_rg_menu_commute_switch);
        this.mCommuteDebugBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_commute_checkbox);
        this.mCruiserDebugView = findViewById(C4662R.id.bnav_rg_menu_cruiser_trajectory_sync_switch);
        this.mCruiserDebugBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_cruiser_trajectory_sync_checkbox);
        this.mChallengeModeDebugView = findViewById(C4662R.id.bnav_rg_menu_challenge_mode_switch);
        this.mChallengeModeDebugBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_challenge_mode_checkbox);
        this.mFutureTripEtaView = findViewById(C4662R.id.bnav_rg_future_trip_eta_rl);
        this.mFutureTripEtaBtn = (Button) findViewById(C4662R.id.bnav_rg_future_trip_eta_btn);
        EditText editText = (EditText) findViewById(C4662R.id.bnav_rg_future_trip_eta_et);
        this.mFutureTripEtaEditText = editText;
        editText.setText(BNSettingManager.getFutureTripEtaDebugUrl());
        this.mMockVdrView = findViewById(C4662R.id.bnav_rg_menu_mock_vdr_switch);
        this.mMockVdrBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_mock_vdr_checkbox);
        this.mUseTextureView = findViewById(C4662R.id.bnav_rg_menu_use_textureview_switch);
        this.mUseTextureBtn = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_use_textureview_checkbox);
        this.qaCruiserView = findViewById(C4662R.id.QA_cruiser_switch);
        this.qaCruiserBtn = (StatusButton) findViewById(C4662R.id.QA_cruiser_checkbox);
        this.rpNoUidDialogView = findViewById(C4662R.id.rp_no_uid_switch);
        this.rpNoUidDialogBtn = (StatusButton) findViewById(C4662R.id.rp_no_uid_checkbox);
        this.mLaneLineStatus = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_laneline_checkbox);
        this.mLargeScreenBox = (StatusButton) findViewById(C4662R.id.large_screen_checkbox);
        this.mArRecordBox = (StatusButton) findViewById(C4662R.id.bnav_ar_record_checkbox);
        boolean zIsArRecordEnable = BNSettingManager.isArRecordEnable();
        StatusButton statusButton2 = this.mArRecordBox;
        if (zIsArRecordEnable) {
            statusButton2.setRightBtnChecked();
        } else {
            statusButton2.setLeftBtnChecked();
        }
        View viewFindViewById2 = findViewById(C4662R.id.bnav_rg_replace_maprs_btn);
        this.mRelaceMapRsBtn = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                BNDebugModelDialog.this.replaceMap();
            }
        });
        View viewFindViewById3 = findViewById(C4662R.id.bnav_rg_sceneguide_sd_btn);
        this.mSceneGuideSelectBtn = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view4) {
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("*/*");
                final Activity activityM20961b = C4665a.m20958c().m20961b();
                ActivityResultUtil.getInstance().startActivityForResult(C4665a.m20958c().m20961b(), intent, 4110, new ActivityResultUtil.Callback() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.4.1
                    @Override // com.baidu.navisdk.ui.widget.debug.ActivityResultUtil.Callback
                    public void onActivityForResult(int i10, int i11, Intent intent2) {
                        if (i10 == 4110 && i11 == -1) {
                            Iterator<C4500b> it = C4466c.m19769c().m19771a().iterator();
                            while (it.hasNext()) {
                                it.next().mo19788a();
                            }
                            C4992b.f23862a = true;
                            InterfaceC4502d interfaceC4502dM19815a = new C4490f().m19815a(C7293u0.m38308a(intent2.getData(), activityM20961b), C4988b.m22834a());
                            Activity activity = activityM20961b;
                            if (interfaceC4502dM19815a == null) {
                                Toast.makeText(activity, "配置文件设置失败", 0).show();
                            } else {
                                Toast.makeText(activity, "配置文件设置成功", 0).show();
                                interfaceC4502dM19815a.mo19789c();
                            }
                        }
                    }
                });
            }
        });
        this.mELUrlDebugView.setOnChildClickListener(new ExpandableListView.OnChildClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.5
            @Override // android.widget.ExpandableListView.OnChildClickListener
            public boolean onChildClick(ExpandableListView expandableListView, View view4, int i10, int i11, long j10) {
                if (BNDebugModelDialog.this.mGuideMsg == null) {
                    return false;
                }
                DebugModeMessageSerBean debugModeMessageSerBean = ((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).serList.get(i11);
                debugModeMessageSerBean.flag = !debugModeMessageSerBean.flag;
                BNDebugModelDialog.this.cmdDebug.changedSwitchStatusToSDCard(debugModeMessageSerBean);
                int i12 = debugModeMessageSerBean.type;
                boolean z10 = debugModeMessageSerBean.flag;
                if (i12 == 0) {
                    if (z10) {
                        C7326b.m38528d().m38532a(debugModeMessageSerBean.key, debugModeMessageSerBean.value);
                        JNIGuidanceControl.getInstance().loadUrlAddrConfigParams(debugModeMessageSerBean.key, C7326b.m38528d().m38534b(debugModeMessageSerBean.key));
                    } else {
                        JNIGuidanceControl.getInstance().resetUrlAddrConfigParams(debugModeMessageSerBean.key);
                    }
                } else if (z10) {
                    C7326b.m38528d().m38532a(debugModeMessageSerBean.key, debugModeMessageSerBean.value);
                } else {
                    C7326b.m38528d().m38532a(debugModeMessageSerBean.key, C7326b.m38528d().m38531a(debugModeMessageSerBean.key));
                }
                BNDebugModelDialog.this.synUrlHostOneMoudlue(debugModeMessageSerBean);
                BNDebugModelDialog.this.mAdapter.notifyDataSetChanged();
                BNDebugModelDialog.this.mELUrlDebugView.expandGroup(i10);
                return false;
            }
        });
        this.mInputEdt = (EditText) findViewById(C4662R.id.bnav_rg_expandable_debug_input);
        this.mTVUrlDebugColseView = (TextView) findViewById(C4662R.id.bnav_rg_expandable_close_tv);
        this.mTVUrlDebugSaveColseView = (TextView) findViewById(C4662R.id.bnav_rg_expandable_save_close);
        this.mTVUrlDebugReverseView = (TextView) findViewById(C4662R.id.bnav_rg_expandable_reverse);
        StatusButton statusButton3 = (StatusButton) findViewById(C4662R.id.bnav_rg_menu_driving_tool_checkbox);
        this.mDrivingToolOpenBtn = statusButton3;
        if (statusButton3 != null) {
            statusButton3.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mDrivingToolOpenBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mDrivingToolOpenBtn.setMidBtnGone(true);
            this.mDrivingToolOpenBtn.setRightBtnChecked();
        }
        this.mDrivingToolStartBtn = (Button) findViewById(C4662R.id.bnav_rg_menu_start_driving_btn);
        this.mShowPullBtn = (RelativeLayout) findViewById(C4662R.id.bnav_rg_menu_pull_list_rl);
        Button button = this.mDrivingToolStartBtn;
        if (button != null) {
            button.setVisibility(8);
            this.mDrivingToolStartBtn.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    BNDebugModelDialog.this.dismiss();
                    BNDebugModelDialog.this.setStartButtonState(false);
                    BNDebugModelDialog.this.mDrivingToolStartBtn.setVisibility(8);
                    BNDebugModelDialog.this.mDrivingToolOpenBtn.setVisibility(0);
                    if (BNDebugModelDialog.this.mShowPullBtn != null) {
                        BNDebugModelDialog.this.mShowPullBtn.setVisibility(8);
                    }
                    C7315b.m38433n().f34904i.clear();
                }
            });
        }
        setStartButtonState(false);
        RelativeLayout relativeLayout2 = this.mShowPullBtn;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        Button button2 = (Button) findViewById(C4662R.id.bnav_rg_menu_single_driving_btn);
        this.mSingleDtBtn = button2;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    BNDebugModelDialog.this.dismiss();
                }
            });
        }
        this.mRouteLl = (LinearLayout) findViewById(C4662R.id.bnav_menu_route_ll);
        Button button3 = (Button) findViewById(C4662R.id.bnav_rg_menu_multiple_btn);
        this.mMuitipleBtn = button3;
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    C7315b.m38433n().f34892F = false;
                    BNDebugModelDialog.this.mMuitipleBtn.setVisibility(8);
                    BNDebugModelDialog.this.mRouteLl.setVisibility(0);
                    BNDebugModelDialog.this.mDrivingToolStartBtn.setVisibility(0);
                    BNDebugModelDialog.this.mSingleDtBtn.setVisibility(8);
                    BNDebugModelDialog.this.mStopDtBtn.setVisibility(8);
                    C7315b.m38433n().m38448c();
                }
            });
        }
        Button button4 = (Button) findViewById(C4662R.id.bnav_rg_menu_stop_driving_btn);
        this.mStopDtBtn = button4;
        if (button4 != null) {
            button4.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    if (BNDebugModelDialog.this.mTaskListSp != null) {
                        BNDebugModelDialog.this.mTaskListSp.setSelection(0);
                    }
                }
            });
        }
        Spinner spinner = (Spinner) findViewById(C4662R.id.bnav_rg_menu_task_list_sp);
        this.mTaskListSp = spinner;
        if (spinner != null) {
            C7315b.m38433n().m38450d();
            this.mTaskListSp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.10
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view4, int i10, long j10) {
                    String str;
                    List<String> list = C7315b.m38433n().f34902g;
                    if (list != null) {
                        String str2 = list.get(i10);
                        C7315b.m38433n().f34889C = !"-  -  -  -  -  -  -  -  -  -  -  -  -  -  -".equals(str2);
                        if ("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -".equals(str2)) {
                            str = null;
                        } else {
                            str = C7315b.m38433n().f34907l.get(str2);
                            C7315b.m38433n().f34911p = str;
                        }
                        if (C7315b.m38433n().m38451e()) {
                            C7315b.m38433n().f34892F = false;
                            BNDebugModelDialog.this.setStartButtonState(true);
                            BNSettingManager.setShowingDrivingTool(true);
                            C7317d.m38479f();
                            C7317d.f34947b = true;
                        } else {
                            BNDebugModelDialog.this.setStartButtonState(false);
                            BNSettingManager.setShowingDrivingTool(false);
                            C7317d.f34947b = false;
                        }
                        if (BNDebugModelDialog.this.mSingleDtBtn.getVisibility() == 0) {
                            boolean z10 = C7315b.m38433n().f34889C;
                            BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                            if (z10) {
                                bNDebugModelDialog.setSingleButtonState(true);
                                BNSettingManager.setShowingDrivingTool(true);
                                C7317d.m38479f();
                                C7315b.m38433n().f34892F = true;
                                C7317d.f34947b = true;
                            } else {
                                bNDebugModelDialog.setSingleButtonState(false);
                                BNSettingManager.setShowingDrivingTool(false);
                                C7317d.f34947b = false;
                            }
                        }
                        if (!"-  -  -  -  -  -  -  -  -  -  -  -  -  -  -".equals(str2)) {
                            C7315b.m38433n().f34914s = "0";
                            if (!C7315b.m38433n().f34892F) {
                                C7315b.m38433n().m38448c();
                            }
                        }
                        LogUtil.m37974e("drivingTool", "taskId is + " + str);
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
        }
        Spinner spinner2 = (Spinner) findViewById(C4662R.id.bnav_rg_menu_road_line_sp);
        this.mRouteListSp = spinner2;
        if (spinner2 != null) {
            spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.11
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view4, int i10, long j10) {
                    List<String> list = C7315b.m38433n().f34903h;
                    if (list != null) {
                        String str = list.get(i10);
                        if ("-  -  -  -  -  -  -  -  -  -  -  -  -  -  -".equals(str)) {
                            C7315b.m38433n().f34890D = false;
                        } else {
                            C7315b.m38433n().f34890D = true;
                            C7315b.m38433n().f34913r = str;
                        }
                        boolean zM38451e = C7315b.m38433n().m38451e();
                        BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                        if (zM38451e) {
                            bNDebugModelDialog.setStartButtonState(true);
                            BNSettingManager.setShowingDrivingTool(true);
                            C7317d.m38479f();
                            C7315b.m38433n().f34892F = false;
                            C7317d.f34947b = true;
                        } else {
                            bNDebugModelDialog.setStartButtonState(false);
                            BNSettingManager.setShowingDrivingTool(false);
                            C7317d.f34947b = false;
                        }
                        List<String> list2 = C7315b.m38433n().f34904i;
                        if (list2 == null || list2.size() <= 0 || !list2.contains(str)) {
                            C7315b.m38433n().f34914s = "0";
                        } else {
                            C7315b.m38433n().f34914s = "1";
                        }
                        String str2 = C7315b.m38433n().f34908m.get(str);
                        C7315b.m38433n().f34912q = str2;
                        LogUtil.m37974e("drivingTool", "routeId is + " + str2);
                    }
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }
            });
        }
        Button button5 = (Button) findViewById(C4662R.id.bnav_rg_menu_new_road_btn);
        this.mCreateRouteBtn = button5;
        if (button5 != null) {
            button5.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    if (C7086h.m37840a(1500L)) {
                        return;
                    }
                    C7315b.m38433n().f34914s = "1";
                    C7315b.m38433n().m38448c();
                }
            });
        }
        RelativeLayout relativeLayout3 = this.mRLUrlDebugView;
        if (relativeLayout3 != null && this.mTVUrlDebugView != null) {
            relativeLayout3.setVisibility(0);
            this.mTVUrlDebugView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.13
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    if (BNDebugModelDialog.this.cmdDebug.getGuideMsg() == null || BNDebugModelDialog.this.cmdDebug.getGuideMsg().size() <= 0) {
                        boolean zM38017d = C7257c0.m38017d(BNDebugModelDialog.this.mActivity);
                        BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                        if (zM38017d) {
                            bNDebugModelDialog.cmdDebug.requestDebugModeUrl(BNDebugModelDialog.this.mHandler);
                            return;
                        } else {
                            TipTool.onCreateToastDialog(bNDebugModelDialog.mActivity, "网络未连接");
                            return;
                        }
                    }
                    BNDebugModelDialog bNDebugModelDialog2 = BNDebugModelDialog.this;
                    bNDebugModelDialog2.mGuideMsg = bNDebugModelDialog2.cmdDebug.getGuideMsg();
                    if (BNDebugModelDialog.this.mAdapter == null) {
                        BNDebugModelDialog.this.mAdapter = BNDebugModelDialog.this.new DebugUrlAdapter();
                        BNDebugModelDialog.this.mELUrlDebugView.setAdapter(BNDebugModelDialog.this.mAdapter);
                    }
                    BNDebugModelDialog.this.mRLUrlDebugExpandView.setVisibility(0);
                }
            });
            this.mTVUrlDebugColseView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.14
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    BNDebugModelDialog.this.mRLUrlDebugExpandView.setVisibility(8);
                }
            });
            this.mTVUrlDebugSaveColseView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.15
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    BNDebugModelDialog.this.cmdDebug.flush();
                    BNDebugModelDialog.this.mRLUrlDebugExpandView.setVisibility(8);
                }
            });
            this.mTVUrlDebugReverseView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.16
                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    BNDebugModelDialog.this.cmdDebug.reset();
                    C7326b.m38528d().m38535b();
                    JNIGuidanceControl.getInstance().resetAllUrlAddrConfigParams();
                    BNDebugModelDialog.this.mRLUrlDebugExpandView.setVisibility(8);
                }
            });
        }
        View view4 = this.mBuildView;
        if (view4 != null && this.mBuildTimeTv != null) {
            view4.setVisibility(0);
            this.mBuildTimeTv.setText("BuildTime:(" + C7261e0.m38051c() + ")");
        }
        View view5 = this.mJavaLogView;
        if (view5 != null && this.mJavaLogBtn != null) {
            view5.setVisibility(0);
            this.mJavaLogBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mJavaLogBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mJavaLogBtn.setMidBtnGone(true);
        }
        View view6 = this.mNotificationDebugView;
        if (view6 != null && this.mNotificationDebugBtn != null) {
            view6.setVisibility(0);
            this.mNotificationDebugBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mNotificationDebugBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mNotificationDebugBtn.setMidBtnGone(true);
        }
        View view7 = this.mRootScreenView;
        if (view7 != null && this.mRootScreenBtn != null) {
            view7.setVisibility(0);
            this.mRootScreenBtn.setLeftButtonText("开启");
            this.mRootScreenBtn.setRightButtonText("关闭");
            this.mRootScreenBtn.setMidBtnGone(true);
        }
        View view8 = this.mImageLogView;
        if (view8 != null && this.mImageLogBtn != null) {
            view8.setVisibility(0);
            this.mImageLogBtn.setLeftButtonText("开启");
            this.mImageLogBtn.setRightButtonText("关闭");
            this.mImageLogBtn.setMidBtnGone(true);
        }
        View view9 = this.mHttpsDebugView;
        if (view9 != null && this.mHttpsDebugBtn != null) {
            view9.setVisibility(0);
            this.mHttpsDebugBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mHttpsDebugBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mHttpsDebugBtn.setMidBtnGone(true);
        }
        View view10 = this.mNativeLogView;
        if (view10 != null && this.mNativeLogBtn != null) {
            view10.setVisibility(0);
            this.mNativeLogBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mNativeLogBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mNativeLogBtn.setMidBtnGone(true);
        }
        View view11 = this.mMonkeyView;
        if (view11 != null && this.mMonkeyBtn != null) {
            view11.setVisibility(0);
            this.mMonkeyBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mMonkeyBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mMonkeyBtn.setMidBtnGone(true);
        }
        if (this.mTTSVocoderView != null && (statusButton = this.mTTSVocoderBtn) != null) {
            statusButton.setLeftButtonText("0");
            this.mTTSVocoderBtn.setMidButtonText("1");
            this.mTTSVocoderBtn.setRightButtonText(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
        StatusButton statusButton4 = this.mVmsrSwitchView;
        if (statusButton4 != null) {
            statusButton4.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mVmsrSwitchView.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mVmsrSwitchView.setMidBtnGone(true);
        }
        StatusButton statusButton5 = this.mVmsrVerifyView;
        if (statusButton5 != null) {
            statusButton5.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mVmsrVerifyView.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mVmsrVerifyView.setMidBtnGone(true);
        }
        RelativeLayout relativeLayout4 = this.mRLGPSDebugView;
        if (relativeLayout4 != null && this.mSBGPSDebugView != null) {
            relativeLayout4.setVisibility(0);
            this.mSBGPSDebugView.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mSBGPSDebugView.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mSBGPSDebugView.setMidBtnGone(true);
        }
        if (this.mUserTestStatusButton != null && (relativeLayout = this.mUserTestView) != null) {
            relativeLayout.setVisibility(0);
            this.mUserTestStatusButton.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mUserTestStatusButton.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mUserTestStatusButton.setMidBtnGone(true);
        }
        StatusButton statusButton6 = this.mIMEnvStatusButton;
        if (statusButton6 != null) {
            statusButton6.setLeftButtonText("线上");
            this.mIMEnvStatusButton.setMidButtonText("RD");
            this.mIMEnvStatusButton.setRightButtonText("QA");
        }
        View view12 = this.mVDRView;
        if (view12 != null && this.mVDRBtn != null) {
            view12.setVisibility(0);
            this.mVDRBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mVDRBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mVDRBtn.setMidBtnGone(true);
        }
        View view13 = this.mLeakView;
        if (view13 != null && this.mLeakBtn != null) {
            view13.setVisibility(0);
            this.mLeakBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mLeakBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mLeakBtn.setMidBtnGone(true);
            boolean zIsLeakEnabled = BNSettingManager.isLeakEnabled();
            StatusButton statusButton7 = this.mLeakBtn;
            if (zIsLeakEnabled) {
                statusButton7.setLeftBtnChecked();
            } else {
                statusButton7.setRightBtnChecked();
            }
        }
        View view14 = this.mGpsVdrView;
        if (view14 != null && this.mGpsVdrBtn != null) {
            view14.setVisibility(0);
            this.mGpsVdrBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mGpsVdrBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mGpsVdrBtn.setMidBtnGone(true);
            int gpsCloseVdrFunctionNormal = BNSettingManager.getGpsCloseVdrFunctionNormal();
            StatusButton statusButton8 = this.mGpsVdrBtn;
            if (gpsCloseVdrFunctionNormal == 1) {
                statusButton8.setLeftBtnChecked();
            } else {
                statusButton8.setRightBtnChecked();
            }
        }
        View view15 = this.mCommuteDebugView;
        if (view15 != null && this.mCommuteDebugBtn != null) {
            view15.setVisibility(0);
            this.mCommuteDebugBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mCommuteDebugBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mCommuteDebugBtn.setMidBtnGone(true);
            boolean z10 = BNSettingManager.getBoolean(SettingParams.Key.COMMUTE_DEBUG, false);
            StatusButton statusButton9 = this.mCommuteDebugBtn;
            if (z10) {
                statusButton9.setLeftBtnChecked();
            } else {
                statusButton9.setRightBtnChecked();
            }
        }
        View view16 = this.mCruiserDebugView;
        if (view16 != null && this.mCruiserDebugBtn != null) {
            view16.setVisibility(0);
            this.mCruiserDebugBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mCruiserDebugBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mCruiserDebugBtn.setMidBtnGone(true);
            boolean z11 = BNSettingManager.getBoolean(SettingParams.Key.SYNC_EDOG_TRAJECTORY_TO_MAP, false);
            StatusButton statusButton10 = this.mCruiserDebugBtn;
            if (z11) {
                statusButton10.setLeftBtnChecked();
            } else {
                statusButton10.setRightBtnChecked();
            }
        }
        View view17 = this.mChallengeModeDebugView;
        if (view17 != null && this.mChallengeModeDebugBtn != null) {
            view17.setVisibility(0);
            this.mChallengeModeDebugBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mChallengeModeDebugBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mChallengeModeDebugBtn.setMidBtnGone(true);
            boolean z12 = BNSettingManager.getBoolean(SettingParams.Key.CHALLENGE_MODE_DEBUG, false);
            StatusButton statusButton11 = this.mChallengeModeDebugBtn;
            if (z12) {
                statusButton11.setLeftBtnChecked();
            } else {
                statusButton11.setRightBtnChecked();
            }
        }
        this.mInputEdt.addTextChangedListener(new TextWatcher() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.17
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String strTrim = editable.toString().trim();
                int size = BNDebugModelDialog.this.mGuideMsg.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (BNDebugModelDialog.this.mGuideMsg.get(i10) != null && !TextUtils.isEmpty(((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).mSceneName) && !TextUtils.isEmpty(strTrim) && ((DebugModeMessageBean) BNDebugModelDialog.this.mGuideMsg.get(i10)).mSceneName.contains(strTrim)) {
                        BNDebugModelDialog.this.mELUrlDebugView.smoothScrollToPositionFromTop(i10, 0);
                        return;
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
        View view18 = this.mMockVdrView;
        if (view18 != null && this.mMockVdrBtn != null) {
            view18.setVisibility(0);
            this.mMockVdrBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mMockVdrBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mMockVdrBtn.setMidBtnGone(true);
        }
        if (this.mUseTextureBtn != null && (view3 = this.mUseTextureView) != null) {
            view3.setVisibility(0);
            this.mUseTextureBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mUseTextureBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mUseTextureBtn.setMidBtnGone(true);
        }
        if (this.qaCruiserBtn != null && (view2 = this.qaCruiserView) != null) {
            view2.setVisibility(0);
            this.qaCruiserBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.qaCruiserBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.qaCruiserBtn.setMidBtnGone(true);
        }
        if (this.rpNoUidDialogBtn != null && (view = this.rpNoUidDialogView) != null) {
            view.setVisibility(0);
            this.rpNoUidDialogBtn.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.rpNoUidDialogBtn.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.rpNoUidDialogBtn.setMidBtnGone(true);
        }
        StatusButton statusButton12 = this.mLaneLineStatus;
        if (statusButton12 != null) {
            statusButton12.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mLaneLineStatus.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mLaneLineStatus.setMidBtnGone(true);
        }
        StatusButton statusButton13 = this.mLargeScreenBox;
        if (statusButton13 != null) {
            statusButton13.setLeftButtonText(C7080b.m37807g(C4662R.string.nsdk_string_open));
            this.mLargeScreenBox.setRightButtonText(C7080b.m37807g(C4662R.string.nsdk_string_close));
            this.mLargeScreenBox.setMidBtnGone(true);
        }
        this.mCarPosEt = (EditText) findViewById(C4662R.id.bnav_rg_routeguide_hd_carlogo_location_et);
        this.mCarPosUpBtn = (Button) findViewById(C4662R.id.bnav_rg_routeguide_hd_carlogo_location_up);
        this.mCarPosDownBtn = (Button) findViewById(C4662R.id.bnav_rg_routeguide_hd_carlogo_location_down);
        EditText editText2 = this.mCarPosEt;
        if (editText2 != null) {
            if (BNDebugUtils.sHdCarLogoOffsetY < 0) {
                editText2.setText((-BNDebugUtils.sHdCarLogoOffsetY) + "");
                return;
            }
            editText2.setText(BNDebugUtils.sHdCarLogoOffsetY + "");
        }
    }

    public void initButtonStatus() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o;
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o2;
        if (this.mJavaLogBtn != null) {
            boolean zIsShowJavaLog = BNSettingManager.isShowJavaLog();
            StatusButton statusButton = this.mJavaLogBtn;
            if (zIsShowJavaLog) {
                statusButton.setLeftBtnChecked();
            } else {
                statusButton.setRightBtnChecked();
            }
        }
        if (this.mImageLogBtn != null) {
            boolean zIsMapLoggerOpen = JNIGuidanceControl.getInstance().isMapLoggerOpen();
            StatusButton statusButton2 = this.mImageLogBtn;
            if (zIsMapLoggerOpen) {
                statusButton2.setLeftBtnChecked();
            } else {
                statusButton2.setRightBtnChecked();
            }
        }
        if (this.mRootScreenBtn != null) {
            boolean zIsRootScreenOpen = BNSettingManager.isRootScreenOpen();
            StatusButton statusButton3 = this.mRootScreenBtn;
            if (zIsRootScreenOpen) {
                statusButton3.setLeftBtnChecked();
            } else {
                statusButton3.setRightBtnChecked();
            }
        }
        if (this.mHttpsDebugBtn != null) {
            boolean zIsUseHttpsOfflineURL = BNSettingManager.isUseHttpsOfflineURL();
            StatusButton statusButton4 = this.mHttpsDebugBtn;
            if (zIsUseHttpsOfflineURL) {
                statusButton4.setLeftBtnChecked();
            } else {
                statusButton4.setRightBtnChecked();
            }
        }
        if (this.mNativeLogBtn != null) {
            boolean zIsShowNativeLog = BNSettingManager.isShowNativeLog();
            StatusButton statusButton5 = this.mNativeLogBtn;
            if (zIsShowNativeLog) {
                statusButton5.setLeftBtnChecked();
            } else {
                statusButton5.setRightBtnChecked();
            }
        }
        if (this.mMonkeyBtn != null) {
            boolean zIsMonkey = BNSettingManager.isMonkey();
            StatusButton statusButton6 = this.mMonkeyBtn;
            if (zIsMonkey) {
                statusButton6.setLeftBtnChecked();
            } else {
                statusButton6.setRightBtnChecked();
            }
        }
        if (this.mTTSVocoderBtn != null) {
            if (BNSettingManager.getTTSVocoderParam().equals("0")) {
                this.mTTSVocoderBtn.setLeftBtnChecked();
            } else {
                boolean zEquals = BNSettingManager.getTTSVocoderParam().equals("1");
                StatusButton statusButton7 = this.mTTSVocoderBtn;
                if (zEquals) {
                    statusButton7.setMidBtnChecked();
                } else {
                    statusButton7.setRightBtnChecked();
                }
            }
        }
        if (this.mSBGPSDebugView != null) {
            boolean zIsGPSDebug = BNSettingManager.isGPSDebug();
            StatusButton statusButton8 = this.mSBGPSDebugView;
            if (zIsGPSDebug) {
                statusButton8.setLeftBtnChecked();
            } else {
                statusButton8.setRightBtnChecked();
            }
        }
        if (this.mUserTestStatusButton != null) {
            boolean zCanShowVirtualMan = BNSettingManager.canShowVirtualMan();
            StatusButton statusButton9 = this.mUserTestStatusButton;
            if (zCanShowVirtualMan) {
                statusButton9.setLeftBtnChecked();
            } else {
                statusButton9.setRightBtnChecked();
            }
        }
        if (this.mDrivingToolOpenBtn != null) {
            boolean zIsShowingDrivingTool = BNSettingManager.isShowingDrivingTool();
            StatusButton statusButton10 = this.mDrivingToolOpenBtn;
            if (zIsShowingDrivingTool) {
                statusButton10.setLeftBtnChecked();
                updateDrivingToolView();
            } else {
                statusButton10.setRightBtnChecked();
            }
        }
        if (this.mTTSSpeedTv != null && (voiceInterfaceImplProxyM21165o2 = C4678c.m21147p().m21165o()) != null) {
            this.mTTSSpeedTv.setText(String.valueOf(voiceInterfaceImplProxyM21165o2.getTTSSpeedParam()));
        }
        if (this.mTTSVolTv != null && (voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o()) != null) {
            this.mTTSVolTv.setText(String.valueOf(voiceInterfaceImplProxyM21165o.getTTSVolParam()));
        }
        StatusButton statusButton11 = this.mVmsrSwitchView;
        if (statusButton11 != null) {
            if (C5381c.f26314h) {
                statusButton11.setLeftBtnChecked();
            } else {
                statusButton11.setRightBtnChecked();
            }
        }
        StatusButton statusButton12 = this.mVmsrVerifyView;
        if (statusButton12 != null) {
            if (C5381c.f26315i) {
                statusButton12.setLeftBtnChecked();
            } else {
                statusButton12.setRightBtnChecked();
            }
        }
        if (this.mVDRBtn != null) {
            boolean zIsVDREnabled = BNSettingManager.isVDREnabled();
            StatusButton statusButton13 = this.mVDRBtn;
            if (zIsVDREnabled) {
                statusButton13.setLeftBtnChecked();
            } else {
                statusButton13.setRightBtnChecked();
            }
        }
        if (this.mMockVdrBtn != null) {
            boolean zIsVDRMockForDebugEnabled = BNSettingManager.isVDRMockForDebugEnabled();
            StatusButton statusButton14 = this.mMockVdrBtn;
            if (zIsVDRMockForDebugEnabled) {
                statusButton14.setLeftBtnChecked();
            } else {
                statusButton14.setRightBtnChecked();
            }
        }
        if (this.mUseTextureBtn != null) {
            boolean zIsUseTextureViewDebugEnabled = BNSettingManager.isUseTextureViewDebugEnabled();
            StatusButton statusButton15 = this.mUseTextureBtn;
            if (zIsUseTextureViewDebugEnabled) {
                statusButton15.setLeftBtnChecked();
            } else {
                statusButton15.setRightBtnChecked();
            }
        }
        StatusButton statusButton16 = this.qaCruiserBtn;
        if (statusButton16 != null) {
            statusButton16.setRightBtnChecked();
        }
        if (this.rpNoUidDialogBtn != null) {
            boolean zIsRpNoUidDialogDebugEnabled = BNSettingManager.isRpNoUidDialogDebugEnabled();
            StatusButton statusButton17 = this.rpNoUidDialogBtn;
            if (zIsRpNoUidDialogDebugEnabled) {
                statusButton17.setLeftBtnChecked();
            } else {
                statusButton17.setRightBtnChecked();
            }
        }
        if (this.mLaneLineStatus != null) {
            boolean zIsLaneLineDebugEnabled = BNSettingManager.isLaneLineDebugEnabled();
            StatusButton statusButton18 = this.mLaneLineStatus;
            if (zIsLaneLineDebugEnabled) {
                statusButton18.setLeftBtnChecked();
            } else {
                statusButton18.setRightBtnChecked();
            }
        }
        if (this.mIMEnvStatusButton != null) {
            int i10 = this.mActivity.getSharedPreferences("map_pref", 0).getInt("im_env", 0);
            if (i10 == 1) {
                this.mIMEnvStatusButton.setMidBtnChecked();
            } else {
                StatusButton statusButton19 = this.mIMEnvStatusButton;
                if (i10 == 2) {
                    statusButton19.setRightBtnChecked();
                } else {
                    statusButton19.setLeftBtnChecked();
                }
            }
        }
        if (this.mLargeScreenBox != null) {
            boolean zIsLargeScreenDebugEnabled = BNSettingManager.isLargeScreenDebugEnabled();
            StatusButton statusButton20 = this.mLargeScreenBox;
            if (zIsLargeScreenDebugEnabled) {
                statusButton20.setLeftBtnChecked();
            } else {
                statusButton20.setRightBtnChecked();
            }
        }
        addNewSwitchBtnItem(SettingParams.Key.TRUCK_CHALLENGE_MODE_H5_USE_DEBUG_URL, false, "挑战模式h5-debug", new StatusButton.onStatusButtonClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.35
            @Override // com.baidu.navisdk.ui.widget.StatusButton.onStatusButtonClickListener
            public void onClick(StatusButton statusButton21, StatusButton.StatusButtonChild statusButtonChild) {
                int i11 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                if (i11 == 1) {
                    BNSettingManager.putBoolean(SettingParams.Key.TRUCK_CHALLENGE_MODE_H5_USE_DEBUG_URL, true);
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    BNSettingManager.putBoolean(SettingParams.Key.TRUCK_CHALLENGE_MODE_H5_USE_DEBUG_URL, false);
                }
            }
        });
        addNewSwitchBtnItem(SettingParams.Key.MOCK_NAVI_SUPPORT_HD_NAVI, false, "模拟导航车道级", new StatusButton.onStatusButtonClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.36
            @Override // com.baidu.navisdk.ui.widget.StatusButton.onStatusButtonClickListener
            public void onClick(StatusButton statusButton21, StatusButton.StatusButtonChild statusButtonChild) {
                int i11 = C718438.f34606x75aeabc4[statusButtonChild.ordinal()];
                if (i11 == 1) {
                    BNSettingManager.putBoolean(SettingParams.Key.MOCK_NAVI_SUPPORT_HD_NAVI, true);
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    BNSettingManager.putBoolean(SettingParams.Key.MOCK_NAVI_SUPPORT_HD_NAVI, false);
                }
            }
        });
    }

    public void setCloseGone() {
        this.mCloseIV.setVisibility(8);
    }

    public void setCloseIVListener() {
        this.mCloseIV.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.19
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BNDebugModelDialog bNDebugModelDialog = BNDebugModelDialog.this;
                DialogInterface.OnCancelListener onCancelListener = bNDebugModelDialog.mOnCancelListener;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(bNDebugModelDialog);
                }
                BNDebugModelDialog.this.dismiss();
            }
        });
    }

    public void setCloseVisible() {
        this.mCloseIV.setVisibility(0);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mOnCancelListener = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    public void setRouteSpinnerCLickable(boolean z10) {
        Spinner spinner = this.mRouteListSp;
        if (spinner != null) {
            spinner.setClickable(z10);
        }
    }

    public void setSingleButtonState(boolean z10) {
        Button button = this.mSingleDtBtn;
        if (button == null) {
            return;
        }
        if (z10) {
            button.setBackgroundColor(-16711936);
            this.mSingleDtBtn.setClickable(true);
        } else {
            button.setBackgroundColor(-7829368);
            this.mSingleDtBtn.setClickable(false);
        }
    }

    public void setStartButtonState(boolean z10) {
        Button button = this.mDrivingToolStartBtn;
        if (button == null) {
            return;
        }
        if (z10) {
            button.setBackgroundColor(-16711936);
            this.mDrivingToolStartBtn.setClickable(true);
        } else {
            button.setBackgroundColor(-7829368);
            this.mDrivingToolStartBtn.setClickable(false);
        }
    }

    public void updatRouteListView() {
        List<String> list;
        if (this.mRouteListSp != null && (list = C7315b.m38433n().f34903h) != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(this.mActivity, R.layout.simple_spinner_item, list);
            arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            this.mRouteListSp.setAdapter((SpinnerAdapter) arrayAdapter);
            if (C7315b.m38433n().f34903h != null && C7315b.m38433n().f34914s.equals("1")) {
                this.mRouteListSp.setSelection(C7315b.m38433n().f34903h.size() - 1, true);
            }
        }
        setRouteSpinnerCLickable(true);
    }

    public void updateDrivingToolView() {
        this.mDrivingToolOpenBtn.setVisibility(8);
        this.mSingleDtBtn.setVisibility(0);
        this.mShowPullBtn.setVisibility(0);
        this.mRouteLl.setVisibility(8);
        this.mMuitipleBtn.setVisibility(0);
        C7315b.m38433n().f34892F = true;
        C7315b.m38433n().f34912q = "0";
    }

    public void updateTaskListView() {
        String str;
        Map<String, String> map;
        String[] strArrSplit;
        if (this.mTaskListSp == null || C7315b.m38433n().f34902g == null) {
            return;
        }
        String lastDrivingInfo = BNSettingManager.getLastDrivingInfo();
        String str2 = null;
        String str3 = (lastDrivingInfo == null || (strArrSplit = lastDrivingInfo.split(SystemInfoUtil.COMMA)) == null || strArrSplit.length <= 0) ? null : strArrSplit[0];
        if (!TextUtils.isEmpty(str3) && (map = C7315b.m38433n().f34907l) != null && map.size() > 0) {
            Iterator<String> it = map.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                } else if (str3.equals(it.next())) {
                    str = "ok";
                    break;
                }
            }
        } else {
            str = null;
            break;
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.mActivity, R.layout.simple_spinner_item, C7315b.m38433n().f34902g);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.mTaskListSp.setAdapter((SpinnerAdapter) arrayAdapter);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mTaskListSp.setSelection(0, true);
        C7418c.m39119a().mo18732a((AbstractC7421f) new AbstractC7421f<String, String>("updateTaskListView-".concat(BNDebugModelDialog.class.getSimpleName()), str2) { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugModelDialog.18
            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                BNDebugModelDialog.this.updateTaskSpinnerView();
                return null;
            }
        }, new C7420e(99, 0));
    }

    public void updateTaskSpinnerView() {
        int iM38455i;
        try {
            iM38455i = C7315b.m38433n().m38455i();
            try {
                Spinner spinner = this.mTaskListSp;
                if (spinner != null) {
                    spinner.setSelection(iM38455i);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            iM38455i = -1;
        }
        LogUtil.m37974e("drivingTool", "getSelectedTaskIndex index is " + iM38455i);
    }
}
