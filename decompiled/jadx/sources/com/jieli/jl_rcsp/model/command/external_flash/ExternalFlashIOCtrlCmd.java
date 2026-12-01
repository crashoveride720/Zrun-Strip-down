package com.jieli.jl_rcsp.model.command.external_flash;

import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.model.parameter.flash.CreateFlashFileParam;
import com.jieli.jl_rcsp.model.parameter.flash.DeleteFlashFileParam;
import com.jieli.jl_rcsp.model.parameter.flash.EraseDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.GetFlashFileInfoParam;
import com.jieli.jl_rcsp.model.parameter.flash.GetFlashFreeSpaceParam;
import com.jieli.jl_rcsp.model.parameter.flash.GetResourceSpaceParam;
import com.jieli.jl_rcsp.model.parameter.flash.QueryWriteResultParam;
import com.jieli.jl_rcsp.model.parameter.flash.ReadDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.RestoreSystemParam;
import com.jieli.jl_rcsp.model.parameter.flash.SetUpdateDialFlagParam;
import com.jieli.jl_rcsp.model.parameter.flash.SetUpdateResourceFlagParam;
import com.jieli.jl_rcsp.model.parameter.flash.WriteDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.WriteProtectionParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.EnableCustomDialBgParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.GetDialBgParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.GetDialExternalInfoParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.GetUsingDialParam;
import com.jieli.jl_rcsp.model.parameter.flash.action.SetUsingDialParam;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalFlashIOCtrlCmd extends CommandBase<ExternalFlashIOCtrlParam, ExternalFlashIOCtrlResponse> {
    public static final String DEFAULT_CUSTOM_BG_PATH = "/null";
    public static final int FLAG_END = 0;
    public static final int FLAG_START = 1;
    public static final int OP_CREATE_FILE = 2;
    public static final int OP_DELETE_FILE = 5;
    public static final int OP_DIAL_ACTION = 3;
    public static final int OP_ERASE_DATA = 4;
    public static final int OP_GET_FILE_INFO = 11;
    public static final int OP_GET_FREE_SPACE = 12;
    public static final int OP_GET_RESOURCE_SPACE = 13;
    public static final int OP_QUERY_WRITE_RESULT = 8;
    public static final int OP_READ_DATA = 1;
    public static final int OP_RESTORE_SYSTEM = 10;
    public static final int OP_UPDATE_DIAL_FLAG = 7;
    public static final int OP_UPDATE_RESOURCE_FLAG = 9;
    public static final int OP_WRITE_DATA = 0;
    public static final int OP_WRITE_PROTECTION = 6;

    public ExternalFlashIOCtrlCmd(int i10, ExternalFlashIOCtrlParam externalFlashIOCtrlParam) {
        super(26, ExternalFlashIOCtrlCmd.class.getSimpleName(), i10);
        setParam(externalFlashIOCtrlParam);
    }

    public static ExternalFlashIOCtrlCmd buildCreateFileStartCmd(int i10, String str) {
        return new ExternalFlashIOCtrlCmd(new CreateFlashFileParam(i10, str));
    }

    public static ExternalFlashIOCtrlCmd buildCreateFileStopCmd() {
        return new ExternalFlashIOCtrlCmd(new CreateFlashFileParam());
    }

    public static ExternalFlashIOCtrlCmd buildDeleteFileStartCmd(String str) {
        return new ExternalFlashIOCtrlCmd(new DeleteFlashFileParam(str));
    }

    public static ExternalFlashIOCtrlCmd buildDeleteFileStopCmd() {
        return new ExternalFlashIOCtrlCmd(new DeleteFlashFileParam());
    }

    public static ExternalFlashIOCtrlCmd buildEnableCustomDialBgCmd(String str) {
        return new ExternalFlashIOCtrlCmd(new EnableCustomDialBgParam(str));
    }

    public static ExternalFlashIOCtrlCmd buildErasureDataCmd(int i10, int i11) {
        return new ExternalFlashIOCtrlCmd(new EraseDataParam(i10, i11));
    }

    public static ExternalFlashIOCtrlCmd buildGetDialBgInfoCmd(String str) {
        return new ExternalFlashIOCtrlCmd(new GetDialBgParam(str));
    }

    public static ExternalFlashIOCtrlCmd buildGetDialExternalInfoCmd(String str) {
        return new ExternalFlashIOCtrlCmd(new GetDialExternalInfoParam(str));
    }

    public static ExternalFlashIOCtrlCmd buildGetFileInfoCmd(String str) {
        return new ExternalFlashIOCtrlCmd(new GetFlashFileInfoParam(str));
    }

    public static ExternalFlashIOCtrlCmd buildGetFlashFreeSpaceCmd() {
        return new ExternalFlashIOCtrlCmd(new GetFlashFreeSpaceParam());
    }

    public static ExternalFlashIOCtrlCmd buildGetResourceSpaceCmd() {
        return new ExternalFlashIOCtrlCmd(new GetResourceSpaceParam());
    }

    public static ExternalFlashIOCtrlCmd buildGetUsingDialInfoCmd() {
        return new ExternalFlashIOCtrlCmd(new GetUsingDialParam());
    }

    public static ExternalFlashIOCtrlCmd buildQueryWriteResultCmd(int i10, short s10) {
        return new ExternalFlashIOCtrlCmd(new QueryWriteResultParam(i10, s10));
    }

    public static ExternalFlashIOCtrlCmd buildReadDataCmd(int i10, int i11, int i12) {
        return new ExternalFlashIOCtrlCmd(new ReadDataParam(i10, i11, i12));
    }

    public static ExternalFlashIOCtrlCmd buildRestoreSystemCmd() {
        return new ExternalFlashIOCtrlCmd(new RestoreSystemParam());
    }

    public static ExternalFlashIOCtrlCmd buildSetUpdateDialFlagCmd(int i10) {
        return new ExternalFlashIOCtrlCmd(new SetUpdateDialFlagParam(i10));
    }

    public static ExternalFlashIOCtrlCmd buildSetUpdateResourceFlagCmd(int i10) {
        return new ExternalFlashIOCtrlCmd(new SetUpdateResourceFlagParam(i10));
    }

    public static ExternalFlashIOCtrlCmd buildSetWriteProtectFlagCmd(int i10) {
        return new ExternalFlashIOCtrlCmd(new WriteProtectionParam(i10));
    }

    public static ExternalFlashIOCtrlCmd buildSwitchUsingDialCmd(String str) {
        return new ExternalFlashIOCtrlCmd(new SetUsingDialParam(str));
    }

    public static ExternalFlashIOCtrlCmd buildWriteDataCmd(int i10, int i11, byte[] bArr) {
        return new ExternalFlashIOCtrlCmd(new WriteDataParam(i10, i11, bArr));
    }

    public static String printFlashOpString(int i10) {
        switch (i10) {
            case 0:
                return "OP_WRITE_DATA(0)";
            case 1:
                return "OP_READ_DATA(1)";
            case 2:
                return "OP_CREATE_FILE(2)";
            case 3:
                return "OP_CREATE_FILE(3)";
            case 4:
                return "OP_ERASE_DATA(4)";
            case 5:
                return "OP_DELETE_FILE(5)";
            case 6:
                return "OP_WRITE_PROTECTION(6)";
            case 7:
                return "OP_UPDATE_DIAL_FLAG(7)";
            case 8:
                return "OP_QUERY_WRITE_RESULT(8)";
            case 9:
                return "OP_UPDATE_RESOURCE_FLAG(9)";
            case 10:
                return "OP_RESTORE_SYSTEM(10)";
            case 11:
                return "OP_GET_FILE_INFO(11)";
            case 12:
                return "OP_GET_FREE_SPACE(12)";
            case 13:
                return "OP_GET_RESOURCE_SPACE(13)";
            default:
                return "UNKNOWN_OP : " + i10;
        }
    }

    public ExternalFlashIOCtrlCmd(ExternalFlashIOCtrlParam externalFlashIOCtrlParam) {
        this(2, externalFlashIOCtrlParam);
    }
}
