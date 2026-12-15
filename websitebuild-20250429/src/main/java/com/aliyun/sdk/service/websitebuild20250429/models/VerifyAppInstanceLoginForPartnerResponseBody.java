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
 * {@link VerifyAppInstanceLoginForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>VerifyAppInstanceLoginForPartnerResponseBody</p>
 */
public class VerifyAppInstanceLoginForPartnerResponseBody extends TeaModel {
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

    private VerifyAppInstanceLoginForPartnerResponseBody(Builder builder) {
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

    public static VerifyAppInstanceLoginForPartnerResponseBody create() {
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

        private Builder(VerifyAppInstanceLoginForPartnerResponseBody model) {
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
         * <p>The access denial details returned by the gateway, typically a JSON string. This parameter is used only when authentication fails and the gateway provides details.</p>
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
         * <p>The application name carried in the response, which is used to locate the service that generated the response.</p>
         * 
         * <strong>example:</strong>
         * <p>msea-app-builder</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The dynamic error code carried in the response, which is used to supplement error diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_ARGUMENT</p>
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * <p>The dynamic error message carried in the response, which is used to supplement the error context.</p>
         * 
         * <strong>example:</strong>
         * <p>The BizId parameter is invalid</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The list of parameters for the error message. This parameter is returned only when the error response carries parameters.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>The logon step result. Flow is returned when a code is sent or resent. Session information is returned when the code is verified.</p>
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
         * <p>The root cause error code carried in the response for issue troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM.ERROR</p>
         */
        public Builder rootErrorCode(String rootErrorCode) {
            this.rootErrorCode = rootErrorCode;
            return this;
        }

        /**
         * <p>The root cause error description carried in the response for issue troubleshooting.</p>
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

        public VerifyAppInstanceLoginForPartnerResponseBody build() {
            return new VerifyAppInstanceLoginForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link VerifyAppInstanceLoginForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>VerifyAppInstanceLoginForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthRevision")
        private Long authRevision;

        @com.aliyun.core.annotation.NameInMap("ExpiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("Flow")
        private AppLoginFlow flow;

        @com.aliyun.core.annotation.NameInMap("Scope")
        private String scope;

        @com.aliyun.core.annotation.NameInMap("SessionRef")
        private String sessionRef;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Module(Builder builder) {
            this.authRevision = builder.authRevision;
            this.expiresAt = builder.expiresAt;
            this.flow = builder.flow;
            this.scope = builder.scope;
            this.sessionRef = builder.sessionRef;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return authRevision
         */
        public Long getAuthRevision() {
            return this.authRevision;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return flow
         */
        public AppLoginFlow getFlow() {
            return this.flow;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        /**
         * @return sessionRef
         */
        public String getSessionRef() {
            return this.sessionRef;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Long authRevision; 
            private String expiresAt; 
            private AppLoginFlow flow; 
            private String scope; 
            private String sessionRef; 
            private String status; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.authRevision = model.authRevision;
                this.expiresAt = model.expiresAt;
                this.flow = model.flow;
                this.scope = model.scope;
                this.sessionRef = model.sessionRef;
                this.status = model.status;
            } 

            /**
             * <p>The member authorization revision number at the time of issuance. This parameter is returned only upon successful verification.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder authRevision(Long authRevision) {
                this.authRevision = authRevision;
                return this;
            }

            /**
             * <p>The expiration time in ISO 8601 UTC format. The latest expiration time is the time when the instance expires. This parameter is returned only upon successful verification.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-06T16:40:00Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The logon flow returned when the status is CONTINUE in v2.</p>
             */
            public Builder flow(AppLoginFlow flow) {
                this.flow = flow;
                return this;
            }

            /**
             * <p>The scope. The current value is CHAT_WORKBENCH. This parameter is returned only upon successful verification.</p>
             * 
             * <strong>example:</strong>
             * <p>CHAT_WORKBENCH</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            /**
             * <p>The session reference for the current site returned upon successful verification. Keep this reference secure.</p>
             * 
             * <strong>example:</strong>
             * <p>ws2.bm90LWEtcmVhbC1zZXNzaW9uLXRva2VuLWV4YW1wbGU</p>
             */
            public Builder sessionRef(String sessionRef) {
                this.sessionRef = sessionRef;
                return this;
            }

            /**
             * <p>The status. CONTINUE is returned when a code is sent or resent. AUTHENTICATED is returned when the code is successfully verified.</p>
             * 
             * <strong>example:</strong>
             * <p>AUTHENTICATED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
