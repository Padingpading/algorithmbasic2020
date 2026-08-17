package com.wanma.enums;


/**
 * 登录异常码
 * <p>
 * 码段：20000-29999 登录
 */
public enum LoginExceptionCodeEnum implements IExceptionCode {
    LOGIN_FAILED(20000, "LOGIN_FAILED", "登录失败"),
    ACCOUNT_NOT_EXIST(20001, "ACCOUNT_NOT_EXIST", "账号不存在"),
    PASSWORD_ERROR(20002, "PASSWORD_ERROR", "密码错误"),
    ACCOUNT_LOCKED(20003, "ACCOUNT_LOCKED", "账号已锁定"),
    ACCOUNT_DISABLED(20004, "ACCOUNT_DISABLED", "账号已禁用"),
    ACCOUNT_EXPIRED(20005, "ACCOUNT_EXPIRED", "账号已过期"),
    CAPTCHA_ERROR(20006, "CAPTCHA_ERROR", "验证码错误"),
    TOKEN_INVALID(20007, "TOKEN_INVALID", "令牌无效"),
    TOKEN_EXPIRED(20008, "TOKEN_EXPIRED", "令牌已过期"),
    NOT_LOGIN(20009, "NOT_LOGIN", "未登录"),
    PERMISSION_DENIED(20010, "PERMISSION_DENIED", "权限不足"),
    REPEAT_LOGIN(20011, "REPEAT_LOGIN", "重复登录"),
    LOGOUT_FAILED(20012, "LOGOUT_FAILED", "登出失败"),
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
    
    LoginExceptionCodeEnum(Integer code, String desc, String msg) {
        this.code = code;
        this.desc = desc;
        this.msg = msg;
    }
    
    public static LoginExceptionCodeEnum Code(int code) {
        for (LoginExceptionCodeEnum item : LoginExceptionCodeEnum.values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }
    
    public static LoginExceptionCodeEnum desc(String desc) {
        for (LoginExceptionCodeEnum item : LoginExceptionCodeEnum.values()) {
            if (item.getDesc().equals(desc)) {
                return item;
            }
        }
        return null;
    }
}
