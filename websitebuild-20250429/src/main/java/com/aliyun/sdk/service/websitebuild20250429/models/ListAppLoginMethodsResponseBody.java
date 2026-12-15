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
 * {@link ListAppLoginMethodsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAppLoginMethodsResponseBody</p>
 */
public class ListAppLoginMethodsResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RootErrorCode")
    private String rootErrorCode;

    @com.aliyun.core.annotation.NameInMap("RootErrorMsg")
    private String rootErrorMsg;

    @com.aliyun.core.annotation.NameInMap("Synchro")
    private Boolean synchro;

    private ListAppLoginMethodsResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.allowRetry = builder.allowRetry;
        this.appName = builder.appName;
        this.dynamicCode = builder.dynamicCode;
        this.dynamicMessage = builder.dynamicMessage;
        this.errorArgs = builder.errorArgs;
        this.maxResults = builder.maxResults;
        this.module = builder.module;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.rootErrorCode = builder.rootErrorCode;
        this.rootErrorMsg = builder.rootErrorMsg;
        this.synchro = builder.synchro;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAppLoginMethodsResponseBody create() {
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
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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
        private Integer maxResults; 
        private Module module; 
        private String nextToken; 
        private String requestId; 
        private String rootErrorCode; 
        private String rootErrorMsg; 
        private Boolean synchro; 

        private Builder() {
        } 

        private Builder(ListAppLoginMethodsResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.allowRetry = model.allowRetry;
            this.appName = model.appName;
            this.dynamicCode = model.dynamicCode;
            this.dynamicMessage = model.dynamicMessage;
            this.errorArgs = model.errorArgs;
            this.maxResults = model.maxResults;
            this.module = model.module;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.rootErrorCode = model.rootErrorCode;
            this.rootErrorMsg = model.rootErrorMsg;
            this.synchro = model.synchro;
        } 

        /**
         * <p>The access denial details returned by the gateway, typically a JSON string. This field is used only when authentication fails and the gateway provides details.</p>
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
         * <p>Invalid BizId parameter</p>
         */
        public Builder dynamicMessage(String dynamicMessage) {
            this.dynamicMessage = dynamicMessage;
            return this;
        }

        /**
         * <p>The list of parameters for the error message. This field is returned only when the error response contains parameters.</p>
         */
        public Builder errorArgs(java.util.List<?> errorArgs) {
            this.errorArgs = errorArgs;
            return this;
        }

        /**
         * <p>The reserved pagination field. The current implementation does not return results by page, so this field is typically not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The list of currently valid logon methods and allowed registration types for the instance.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The reserved pagination cursor field. The current implementation does not have subsequent pages, so this field is typically not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>page-cursor-example-001</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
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
         * <p>System error</p>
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

        public ListAppLoginMethodsResponseBody build() {
            return new ListAppLoginMethodsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAppLoginMethodsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAppLoginMethodsResponseBody</p>
     */
    public static class LoginMethods extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("LoginMethodId")
        private String loginMethodId;

        @com.aliyun.core.annotation.NameInMap("MaskedIdentifier")
        private String maskedIdentifier;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private LoginMethods(Builder builder) {
            this.createdAt = builder.createdAt;
            this.loginMethodId = builder.loginMethodId;
            this.maskedIdentifier = builder.maskedIdentifier;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LoginMethods create() {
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

            private Builder(LoginMethods model) {
                this.createdAt = model.createdAt;
                this.loginMethodId = model.loginMethodId;
                this.maskedIdentifier = model.maskedIdentifier;
                this.type = model.type;
            } 

            /**
             * <p>The time when the logon method was added, in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-06T08:40:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The application logon method ID, which can be passed to RemoveAppLoginMethod.</p>
             * 
             * <strong>example:</strong>
             * <p>45d2f3e5-e67c-4fa9-81b4-b475cb9e843e</p>
             */
            public Builder loginMethodId(String loginMethodId) {
                this.loginMethodId = loginMethodId;
                return this;
            }

            /**
             * <p>The masked logon identifier. For phone numbers, only the first three and last four digits are displayed.</p>
             * 
             * <strong>example:</strong>
             * <p>138****0000</p>
             */
            public Builder maskedIdentifier(String maskedIdentifier) {
                this.maskedIdentifier = maskedIdentifier;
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

            public LoginMethods build() {
                return new LoginMethods(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAppLoginMethodsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAppLoginMethodsResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LoginMethods")
        private java.util.List<LoginMethods> loginMethods;

        @com.aliyun.core.annotation.NameInMap("SupportedTypes")
        private java.util.List<String> supportedTypes;

        private Module(Builder builder) {
            this.loginMethods = builder.loginMethods;
            this.supportedTypes = builder.supportedTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return loginMethods
         */
        public java.util.List<LoginMethods> getLoginMethods() {
            return this.loginMethods;
        }

        /**
         * @return supportedTypes
         */
        public java.util.List<String> getSupportedTypes() {
            return this.supportedTypes;
        }

        public static final class Builder {
            private java.util.List<LoginMethods> loginMethods; 
            private java.util.List<String> supportedTypes; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.loginMethods = model.loginMethods;
                this.supportedTypes = model.supportedTypes;
            } 

            /**
             * <p>The list of valid logon methods. An empty array is returned if no methods are currently available.</p>
             */
            public Builder loginMethods(java.util.List<LoginMethods> loginMethods) {
                this.loginMethods = loginMethods;
                return this;
            }

            /**
             * <p>The registration types allowed for the instance. The formal logon mode supports PHONE_OTP.</p>
             */
            public Builder supportedTypes(java.util.List<String> supportedTypes) {
                this.supportedTypes = supportedTypes;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
