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
 * {@link StartAppInstanceLoginForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>StartAppInstanceLoginForPartnerResponseBody</p>
 */
public class StartAppInstanceLoginForPartnerResponseBody extends TeaModel {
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

    private StartAppInstanceLoginForPartnerResponseBody(Builder builder) {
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

    public static StartAppInstanceLoginForPartnerResponseBody create() {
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

        private Builder(StartAppInstanceLoginForPartnerResponseBody model) {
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
         * <p>The access denial details returned by the gateway, typically a JSON string. Used only when authentication fails and the gateway provides details.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>Specifies whether the error response allows retries. If true is returned, you can determine whether to retry based on the error message.</p>
         */
        public Builder allowRetry(Boolean allowRetry) {
            this.allowRetry = allowRetry;
            return this;
        }

        /**
         * <p>The application name carried in the response, used to locate the service that generated the response.</p>
         * 
         * <strong>example:</strong>
         * <p>msea-app-builder</p>
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * <p>The dynamic error code carried in the response, used to supplement error diagnostics.</p>
         * 
         * <strong>example:</strong>
         * <p>INVALID_ARGUMENT</p>
         */
        public Builder dynamicCode(String dynamicCode) {
            this.dynamicCode = dynamicCode;
            return this;
        }

        /**
         * <p>The dynamic error message carried in the response, used to supplement the error context.</p>
         * 
         * <strong>example:</strong>
         * <p>The BizId parameter is invalid</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The list of parameters for the error message. Returned only when the error response carries parameters.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>The logon initiation result, which returns a flow or a challenge based on the selected mode.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The unique identifier of the API request, used to correlate request logs and troubleshoot issues.</p>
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
         * <p>The synchronous execution flag in the common response. Refer to Module for the business processing result.</p>
         */
        public Builder synchro(Boolean synchro) {
            this.synchro = synchro;
            return this;
        }

        public StartAppInstanceLoginForPartnerResponseBody build() {
            return new StartAppInstanceLoginForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link StartAppInstanceLoginForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>StartAppInstanceLoginForPartnerResponseBody</p>
     */
    public static class Challenge extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChallengeId")
        private String challengeId;

        @com.aliyun.core.annotation.NameInMap("ExpiresIn")
        private Integer expiresIn;

        @com.aliyun.core.annotation.NameInMap("ResendAfterSeconds")
        private Integer resendAfterSeconds;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Challenge(Builder builder) {
            this.challengeId = builder.challengeId;
            this.expiresIn = builder.expiresIn;
            this.resendAfterSeconds = builder.resendAfterSeconds;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Challenge create() {
            return builder().build();
        }

        /**
         * @return challengeId
         */
        public String getChallengeId() {
            return this.challengeId;
        }

        /**
         * @return expiresIn
         */
        public Integer getExpiresIn() {
            return this.expiresIn;
        }

        /**
         * @return resendAfterSeconds
         */
        public Integer getResendAfterSeconds() {
            return this.resendAfterSeconds;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String challengeId; 
            private Integer expiresIn; 
            private Integer resendAfterSeconds; 
            private String type; 

            private Builder() {
            } 

            private Builder(Challenge model) {
                this.challengeId = model.challengeId;
                this.expiresIn = model.expiresIn;
                this.resendAfterSeconds = model.resendAfterSeconds;
                this.type = model.type;
            } 

            /**
             * <p>The logon challenge ID.</p>
             * 
             * <strong>example:</strong>
             * <p>3ef1fb5b-ddcf-4050-b3e2-294cc8fa4538</p>
             */
            public Builder challengeId(String challengeId) {
                this.challengeId = challengeId;
                return this;
            }

            /**
             * <p>The validity period of the challenge in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>300</p>
             */
            public Builder expiresIn(Integer expiresIn) {
                this.expiresIn = expiresIn;
                return this;
            }

            /**
             * <p>The number of seconds to wait before resending the verification code.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder resendAfterSeconds(Integer resendAfterSeconds) {
                this.resendAfterSeconds = resendAfterSeconds;
                return this;
            }

            /**
             * <p>The logon method type. The initial version supports PHONE_OTP.</p>
             * 
             * <strong>example:</strong>
             * <p>PHONE_OTP</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Challenge build() {
                return new Challenge(this);
            } 

        } 

    }
    /**
     * 
     * {@link StartAppInstanceLoginForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>StartAppInstanceLoginForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Challenge")
        private Challenge challenge;

        @com.aliyun.core.annotation.NameInMap("Flow")
        private AppLoginFlow flow;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Module(Builder builder) {
            this.challenge = builder.challenge;
            this.flow = builder.flow;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return challenge
         */
        public Challenge getChallenge() {
            return this.challenge;
        }

        /**
         * @return flow
         */
        public AppLoginFlow getFlow() {
            return this.flow;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Challenge challenge; 
            private AppLoginFlow flow; 
            private String status; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.challenge = model.challenge;
                this.flow = model.flow;
                this.status = model.status;
            } 

            /**
             * <p>The instance logon challenge.</p>
             */
            public Builder challenge(Challenge challenge) {
                this.challenge = challenge;
                return this;
            }

            /**
             * <p>The logon flow returned when the v2 status is CONTINUE.</p>
             */
            public Builder flow(AppLoginFlow flow) {
                this.flow = flow;
                return this;
            }

            /**
             * <p>Returns CONTINUE for v2, and CHALLENGE_REQUIRED upon success in legacy mode.</p>
             * 
             * <strong>example:</strong>
             * <p>CONTINUE</p>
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
