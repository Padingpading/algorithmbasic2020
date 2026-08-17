package com.wanma.enums;


/**
 * 系统异常码
 * <p>
 * 码段：0 成功，10000-19999 系统
 */
public enum SystemExceptionCodeEnum implements IExceptionCode {
    SUCCESS(0, "SUCCESS", "成功"),
    SYSTEM_ERROR(10000, "SYSTEM_ERROR", "系统异常"),
    PARAM_ERROR(10001, "PARAM_ERROR", "参数错误"),
    DATA_NOT_FOUND(10002, "DATA_NOT_FOUND", "数据不存在"),
    OPERATION_FAILED(10003, "OPERATION_FAILED", "操作失败"),
    TIMEOUT(10004, "TIMEOUT", "请求超时"),
    NETWORK_ERROR(10005, "NETWORK_ERROR", "网络异常"),
    DB_ERROR(10006, "DB_ERROR", "数据库异常"),
    SERVICE_UNAVAILABLE(10007, "SERVICE_UNAVAILABLE", "服务不可用"),
    UNKNOWN_ERROR(10008, "UNKNOWN_ERROR", "未知异常"),
    ;
    
    public final Integer code;
    
    public final String desc;
    
    public final String msg;
    
    public Integer getCode() {
        return code;
    }
    
    public String getDesc() {
        return desc;
    }
    
    public String getMsg() {
        return msg;
    }
    
    SystemExceptionCodeEnum(Integer code, String desc, String msg) {
        this.code = code;
        this.desc = desc;
        this.msg = msg;
    }
    
    public static SystemExceptionCodeEnum Code(int code) {
        for (SystemExceptionCodeEnum item : SystemExceptionCodeEnum.values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }
    
    public static SystemExceptionCodeEnum desc(String desc) {
        for (SystemExceptionCodeEnum item : SystemExceptionCodeEnum.values()) {
            if (item.getDesc().equals(desc)) {
                return item;
            }
        }
        return null;
    }
}
