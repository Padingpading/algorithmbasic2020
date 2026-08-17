package com.wanma.enums;

/**
 * 异常码
 * <p>
 * 按业务拆分异常码枚举，统一实现本接口，便于后续扩展其它模块。
 * 码段约定：
 * 0        成功
 * 10000+   系统
 * 20000+   登录
 */
public interface IExceptionCode {

    Integer getCode();

    String getDesc();

    String getMsg();
}
