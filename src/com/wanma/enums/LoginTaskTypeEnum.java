package com.wanma.enums;


/**
 * 登录任务类型
 */
public enum LoginTaskTypeEnum {
    LOGIN(0, "LOGIN", "登录"),
    LOGIN_OUT(1, "LOGIN_OUT", "登出"),
    DISCONNECT(2, "DISCONNECT", "掉线"),
    RELEASE_RESOURCE(3, "RELEASE_RESOURCE", "释放资源"),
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
    
    LoginTaskTypeEnum(Integer code, String desc, String msg) {
        this.code = code;
        this.desc = desc;
        this.msg = msg;
    }
    
    public static LoginTaskTypeEnum Code(int code) {
        for (LoginTaskTypeEnum item : LoginTaskTypeEnum.values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }
    
    public static LoginTaskTypeEnum desc(String desc) {
        for (LoginTaskTypeEnum item : LoginTaskTypeEnum.values()) {
            if (item.getDesc().equals(desc)) {
                return item;
            }
        }
        return null;
    }
}
