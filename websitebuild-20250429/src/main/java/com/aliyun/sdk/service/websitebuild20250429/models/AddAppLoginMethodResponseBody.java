// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link AddAppLoginMethodResponseBody} extends {@link TeaModel}
 *
 * <p>AddAppLoginMethodResponseBody</p>
 */
public class AddAppLoginMethodResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("AllowRetry")
    private Boolean allowRetry;

    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.NameInMap("DynamicCode")
    private String dynamicCode;

    @com.aliyun.core.annotation.NameInMap("DynamicMessage")
    private String dynamicMessage;

    @com.aliyun.core.annotation.NameInMap("ErrorArgs")
    private java.util.List<?> errorArgs;

    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RootErrorCode")
    private String rootErrorCode;

    @com.aliyun.core.annotation.NameInMap("RootErrorMsg")
    private String rootErrorMsg;

    @com.aliyun.core.annotation.NameInMap("Synchro")
    private Boolean synchro;

    private AddAppLoginMethodResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.allowRetry = builder.allowRetry;
        this.appName = builder.appName;
        this.dynamicCode = builder.dynamicCode;
        this.dynamicMessage = builder.dynamicMessage;
        this.errorArgs = builder.errorArgs;
        this.module = builder.module;
        this.requestId = builder.requestId;
        this.rootErrorCode = builder.rootErrorCode;
        this.rootErrorMsg = builder.rootErrorMsg;
        this.synchro = builder.synchro;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddAppLoginMethodResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return allowRetry
     */
    public Boolean getAllowRetry() {
        return this.allowRetry;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return dynamicCode
     */
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    /**
     * @return dynamicMessage
     */
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    /**
     * @return errorArgs
     */
    public java.util.List<?> getErrorArgs() {
        return this.errorArgs;
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rootErrorCode
     */
    public String getRootErrorCode() {
        return this.rootErrorCode;
    }

    /**
     * @return rootErrorMsg
     */
    public String getRootErrorMsg() {
        return this.rootErrorMsg;
    }

    /**
     * @return synchro
     */
    public Boolean getSynchro() {
        return this.synchro;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private Boolean allowRetry; 
        private String appName; 
        private String dynamicCode; 
        private String dynamicMessage; 
        private java.util.List<?> errorArgs; 
        private Module module; 
        private String requestId; 
        private String rootErrorCode; 
        private String rootErrorMsg; 
        private Boolean synchro; 

        private Builder() {
        } 

        private Builder(AddAppLoginMethodResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.allowRetry = model.allowRetry;
            this.appName = model.appName;
            this.dynamicCode = model.dynamicCode;
            this.dynamicMessage = model.dynamicMessage;
            this.errorArgs = model.errorArgs;
            this.module = model.module;
            this.requestId = model.requestId;
            this.rootErrorCode = model.rootErrorCode;
            this.rootErrorMsg = model.rootErrorMsg;
            this.synchro = model.synchro;
        } 

        /**
         * <p>The access denial details returned by the gateway, which is typically a JSON string. This is used only when authentication fails and the gateway provides details.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>Specifies whether retries are allowed for error responses. If true is returned, you can determine whether to retry based on the error message.</p>
         */
        public Builder allowRetry(Boolean allowRetry) {
            this.allowRetry = allowRetry;
            return this;
        }

        /**
         * <p>The application name returned in the response, which is used to locate the service that generated the response.</p>
         * 
         * <strong>example:</strong>
         * <p>msea-app-builder</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The dynamic error code returned in the response, which is used to supplement error diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_ARGUMENT</p>
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * <p>The dynamic error message returned in the response, which is used to supplement the error context.</p>
         * 
         * <strong>example:</strong>
         * <p>The BizId parameter is invalid</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The list of parameters for the error message. This is returned only when the error response contains parameters.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>The registered login method, which includes the login method ID, type, masked login identifier, and registration time.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The unique identifier of the API request, which is used to associate request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>6C6B99AC-39EC-5350-874C-204128C905E6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The root cause error code returned in the response for issue troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM.ERROR</p>
         */
        public Builder rootErrorCode(String rootErrorCode) {
            this.rootErrorCode = rootErrorCode;
            return this;
        }

        /**
         * <p>The root cause error description returned in the response for issue troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>System exception</p>
         */
        public Builder rootErrorMsg(String rootErrorMsg) {
            this.rootErrorMsg = rootErrorMsg;
            return this;
        }

        /**
         * <p>The synchronous execution flag in the common response. For the business processing result, see Module.</p>
         */
        public Builder synchro(Boolean synchro) {
            this.synchro = synchro;
            return this;
        }

        public AddAppLoginMethodResponseBody build() {
            return new AddAppLoginMethodResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link AddAppLoginMethodResponseBody} extends {@link TeaModel}
     *
     * <p>AddAppLoginMethodResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("LoginMethodId")
        private String loginMethodId;

        @com.aliyun.core.annotation.NameInMap("MaskedIdentifier")
        private String maskedIdentifier;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Module(Builder builder) {
            this.createdAt = builder.createdAt;
            this.loginMethodId = builder.loginMethodId;
            this.maskedIdentifier = builder.maskedIdentifier;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return loginMethodId
         */
        public String getLoginMethodId() {
            return this.loginMethodId;
        }

        /**
         * @return maskedIdentifier
         */
        public String getMaskedIdentifier() {
            return this.maskedIdentifier;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String createdAt; 
            private String loginMethodId; 
            private String maskedIdentifier; 
            private String type; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.createdAt = model.createdAt;
                this.loginMethodId = model.loginMethodId;
                this.maskedIdentifier = model.maskedIdentifier;
                this.type = model.type;
            } 

            /**
             * <p>The time when the login method was added, in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-06T08:40:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The application login method ID.</p>
             * 
             * <strong>example:</strong>
             * <p>45d2f3e5-e67c-4fa9-81b4-b475cb9e843e</p>
             */
            public Builder loginMethodId(String loginMethodId) {
                this.loginMethodId = loginMethodId;
                return this;
            }

            /**
             * <p>The masked login identifier. For mobile phone numbers, only the first three and last four digits are displayed.</p>
             * 
             * <strong>example:</strong>
             * <p>138****0000</p>
             */
            public Builder maskedIdentifier(String maskedIdentifier) {
                this.maskedIdentifier = maskedIdentifier;
                return this;
            }

            /**
             * <p>The login method type. The initial version supports PHONE_OTP.</p>
             * 
             * <strong>example:</strong>
             * <p>PHONE_OTP</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
