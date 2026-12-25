// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link AlertTargetConflictFailure} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictFailure</p>
 */
public class AlertTargetConflictFailure extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    private AlertTargetConflictFailure(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictFailure create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    public static final class Builder {
        private String code; 
        private String message; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictFailure model) {
            this.code = model.code;
            this.message = model.message;
        } 

        /**
         * <p>检测阶段的安全失败码，不是接口调用错误码。</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>安全通用失败说明，不包含客户配置、SQL、URL 或凭证。</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public AlertTargetConflictFailure build() {
            return new AlertTargetConflictFailure(this);
        } 

    } 

}
