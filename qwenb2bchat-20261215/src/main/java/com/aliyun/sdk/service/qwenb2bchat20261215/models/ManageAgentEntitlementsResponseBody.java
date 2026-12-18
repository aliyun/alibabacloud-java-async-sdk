// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261215.models;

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
 * {@link ManageAgentEntitlementsResponseBody} extends {@link TeaModel}
 *
 * <p>ManageAgentEntitlementsResponseBody</p>
 */
public class ManageAgentEntitlementsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("edition")
    @com.aliyun.core.annotation.Validation(required = true)
    private String edition;

    @com.aliyun.core.annotation.NameInMap("effective")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean effective;

    @com.aliyun.core.annotation.NameInMap("error")
    private Error error;

    @com.aliyun.core.annotation.NameInMap("status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    private ManageAgentEntitlementsResponseBody(Builder builder) {
        this.edition = builder.edition;
        this.effective = builder.effective;
        this.error = builder.error;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ManageAgentEntitlementsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return effective
     */
    public Boolean getEffective() {
        return this.effective;
    }

    /**
     * @return error
     */
    public Error getError() {
        return this.error;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String edition; 
        private Boolean effective; 
        private Error error; 
        private String status; 

        private Builder() {
        } 

        private Builder(ManageAgentEntitlementsResponseBody model) {
            this.edition = model.edition;
            this.effective = model.effective;
            this.error = model.error;
            this.status = model.status;
        } 

        /**
         * <p>当前权益版本，NONE 表示没有当前版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>BASIC</p>
         */
        public Builder edition(String edition) {
            this.edition = edition;
            return this;
        }

        /**
         * <p>当前权益是否可用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder effective(Boolean effective) {
            this.effective = effective;
            return this;
        }

        /**
         * <p>失败时返回错误码、说明和请求关联号。</p>
         */
        public Builder error(Error error) {
            this.error = error;
            return this;
        }

        /**
         * <p>当前权益状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public ManageAgentEntitlementsResponseBody build() {
            return new ManageAgentEntitlementsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ManageAgentEntitlementsResponseBody} extends {@link TeaModel}
     *
     * <p>ManageAgentEntitlementsResponseBody</p>
     */
    public static class Error extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        @com.aliyun.core.annotation.Validation(required = true)
        private String code;

        @com.aliyun.core.annotation.NameInMap("message")
        @com.aliyun.core.annotation.Validation(required = true)
        private String message;

        @com.aliyun.core.annotation.NameInMap("requestId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String requestId;

        private Error(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
            this.requestId = builder.requestId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Error create() {
            return builder().build();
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

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        public static final class Builder {
            private String code; 
            private String message; 
            private String requestId; 

            private Builder() {
            } 

            private Builder(Error model) {
                this.code = model.code;
                this.message = model.message;
                this.requestId = model.requestId;
            } 

            /**
             * <p>可供程序识别的错误码。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>INVALID_REQUEST</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>可读的错误说明。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>invalid request</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>用于排查的请求关联号。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>entitlement-query-001</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            public Error build() {
                return new Error(this);
            } 

        } 

    }
}
