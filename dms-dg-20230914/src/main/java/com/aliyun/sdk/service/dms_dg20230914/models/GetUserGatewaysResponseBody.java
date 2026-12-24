// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_dg20230914.models;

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
 * {@link GetUserGatewaysResponseBody} extends {@link TeaModel}
 *
 * <p>GetUserGatewaysResponseBody</p>
 */
public class GetUserGatewaysResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private AccessDeniedDetail accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("ErrorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("GatewayList")
    private GatewayList gatewayList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetUserGatewaysResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.count = builder.count;
        this.errorMsg = builder.errorMsg;
        this.gatewayList = builder.gatewayList;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetUserGatewaysResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public AccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return gatewayList
     */
    public GatewayList getGatewayList() {
        return this.gatewayList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private AccessDeniedDetail accessDeniedDetail; 
        private String code; 
        private Integer count; 
        private String errorMsg; 
        private GatewayList gatewayList; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetUserGatewaysResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.count = model.count;
            this.errorMsg = model.errorMsg;
            this.gatewayList = model.gatewayList;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The access denial details.</p>
         */
        public Builder accessDeniedDetail(AccessDeniedDetail accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The response code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The number of gateways created.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Gateway exception, please launch local dg first</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * GatewayList.
         */
        public Builder gatewayList(GatewayList gatewayList) {
            this.gatewayList = gatewayList;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>41FC4DFE-EA8A-5A56-A16C-F607C3409C79</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the request is successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request is successful.                                 </li>
         * <li><strong>false</strong>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetUserGatewaysResponseBody build() {
            return new GetUserGatewaysResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetUserGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserGatewaysResponseBody</p>
     */
    public static class AccessDeniedDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthAction")
        private String authAction;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalDisplayName")
        private String authPrincipalDisplayName;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalOwnerId")
        private String authPrincipalOwnerId;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalType")
        private String authPrincipalType;

        @com.aliyun.core.annotation.NameInMap("EncodedDiagnosticMessage")
        private String encodedDiagnosticMessage;

        @com.aliyun.core.annotation.NameInMap("NoPermissionType")
        private String noPermissionType;

        @com.aliyun.core.annotation.NameInMap("PolicyType")
        private String policyType;

        private AccessDeniedDetail(Builder builder) {
            this.authAction = builder.authAction;
            this.authPrincipalDisplayName = builder.authPrincipalDisplayName;
            this.authPrincipalOwnerId = builder.authPrincipalOwnerId;
            this.authPrincipalType = builder.authPrincipalType;
            this.encodedDiagnosticMessage = builder.encodedDiagnosticMessage;
            this.noPermissionType = builder.noPermissionType;
            this.policyType = builder.policyType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessDeniedDetail create() {
            return builder().build();
        }

        /**
         * @return authAction
         */
        public String getAuthAction() {
            return this.authAction;
        }

        /**
         * @return authPrincipalDisplayName
         */
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        /**
         * @return authPrincipalOwnerId
         */
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        /**
         * @return authPrincipalType
         */
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        /**
         * @return encodedDiagnosticMessage
         */
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        /**
         * @return noPermissionType
         */
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        /**
         * @return policyType
         */
        public String getPolicyType() {
            return this.policyType;
        }

        public static final class Builder {
            private String authAction; 
            private String authPrincipalDisplayName; 
            private String authPrincipalOwnerId; 
            private String authPrincipalType; 
            private String encodedDiagnosticMessage; 
            private String noPermissionType; 
            private String policyType; 

            private Builder() {
            } 

            private Builder(AccessDeniedDetail model) {
                this.authAction = model.authAction;
                this.authPrincipalDisplayName = model.authPrincipalDisplayName;
                this.authPrincipalOwnerId = model.authPrincipalOwnerId;
                this.authPrincipalType = model.authPrincipalType;
                this.encodedDiagnosticMessage = model.encodedDiagnosticMessage;
                this.noPermissionType = model.noPermissionType;
                this.policyType = model.policyType;
            } 

            /**
             * <p>The API operation name.</p>
             * 
             * <strong>example:</strong>
             * <p>dms-dg:GetUserGateways</p>
             */
            public Builder authAction(String authAction) {
                this.authAction = authAction;
                return this;
            }

            /**
             * <p>The identity used for authentication in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>23894333884425****</p>
             */
            public Builder authPrincipalDisplayName(String authPrincipalDisplayName) {
                this.authPrincipalDisplayName = authPrincipalDisplayName;
                return this;
            }

            /**
             * <p>The owner ID of the authenticated principal.</p>
             * 
             * <strong>example:</strong>
             * <p>1218522260143***</p>
             */
            public Builder authPrincipalOwnerId(String authPrincipalOwnerId) {
                this.authPrincipalOwnerId = authPrincipalOwnerId;
                return this;
            }

            /**
             * <p>The type of the authenticated principal.</p>
             * 
             * <strong>example:</strong>
             * <p>SubUser</p>
             */
            public Builder authPrincipalType(String authPrincipalType) {
                this.authPrincipalType = authPrincipalType;
                return this;
            }

            /**
             * <p>The encoded complete diagnostic message.</p>
             * 
             * <strong>example:</strong>
             * <p>AQFprivgaa4r4EEyRDc1QjgxLUY2QkMtNTZDNS1BMkFELTQ5NEUzNURBMjQwNQ==</p>
             */
            public Builder encodedDiagnosticMessage(String encodedDiagnosticMessage) {
                this.encodedDiagnosticMessage = encodedDiagnosticMessage;
                return this;
            }

            /**
             * <p>The reason for the authentication failure.</p>
             * 
             * <strong>example:</strong>
             * <p>ExplicitDeny</p>
             */
            public Builder noPermissionType(String noPermissionType) {
                this.noPermissionType = noPermissionType;
                return this;
            }

            /**
             * <p>The type of the policy that caused the authentication failure.</p>
             * 
             * <strong>example:</strong>
             * <p>COST_OPTIMIZED</p>
             */
            public Builder policyType(String policyType) {
                this.policyType = policyType;
                return this;
            }

            public AccessDeniedDetail build() {
                return new AccessDeniedDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserGatewaysResponseBody</p>
     */
    public static class Gateway extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private String creatorId;

        @com.aliyun.core.annotation.NameInMap("DgVersion")
        private String dgVersion;

        @com.aliyun.core.annotation.NameInMap("ExceptionMsg")
        private String exceptionMsg;

        @com.aliyun.core.annotation.NameInMap("GatewayDesc")
        private String gatewayDesc;

        @com.aliyun.core.annotation.NameInMap("GatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("GatewayName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String gatewayName;

        @com.aliyun.core.annotation.NameInMap("NumOfExceptionInstance")
        private Integer numOfExceptionInstance;

        @com.aliyun.core.annotation.NameInMap("NumOfRunningInstance")
        private Integer numOfRunningInstance;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        private Gateway(Builder builder) {
            this.creatorId = builder.creatorId;
            this.dgVersion = builder.dgVersion;
            this.exceptionMsg = builder.exceptionMsg;
            this.gatewayDesc = builder.gatewayDesc;
            this.gatewayId = builder.gatewayId;
            this.gatewayName = builder.gatewayName;
            this.numOfExceptionInstance = builder.numOfExceptionInstance;
            this.numOfRunningInstance = builder.numOfRunningInstance;
            this.regionId = builder.regionId;
            this.status = builder.status;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Gateway create() {
            return builder().build();
        }

        /**
         * @return creatorId
         */
        public String getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return dgVersion
         */
        public String getDgVersion() {
            return this.dgVersion;
        }

        /**
         * @return exceptionMsg
         */
        public String getExceptionMsg() {
            return this.exceptionMsg;
        }

        /**
         * @return gatewayDesc
         */
        public String getGatewayDesc() {
            return this.gatewayDesc;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return gatewayName
         */
        public String getGatewayName() {
            return this.gatewayName;
        }

        /**
         * @return numOfExceptionInstance
         */
        public Integer getNumOfExceptionInstance() {
            return this.numOfExceptionInstance;
        }

        /**
         * @return numOfRunningInstance
         */
        public Integer getNumOfRunningInstance() {
            return this.numOfRunningInstance;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String creatorId; 
            private String dgVersion; 
            private String exceptionMsg; 
            private String gatewayDesc; 
            private String gatewayId; 
            private String gatewayName; 
            private Integer numOfExceptionInstance; 
            private Integer numOfRunningInstance; 
            private String regionId; 
            private String status; 
            private String userId; 

            private Builder() {
            } 

            private Builder(Gateway model) {
                this.creatorId = model.creatorId;
                this.dgVersion = model.dgVersion;
                this.exceptionMsg = model.exceptionMsg;
                this.gatewayDesc = model.gatewayDesc;
                this.gatewayId = model.gatewayId;
                this.gatewayName = model.gatewayName;
                this.numOfExceptionInstance = model.numOfExceptionInstance;
                this.numOfRunningInstance = model.numOfRunningInstance;
                this.regionId = model.regionId;
                this.status = model.status;
                this.userId = model.userId;
            } 

            /**
             * <p>创建用户id</p>
             */
            public Builder creatorId(String creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * <p>网关版本</p>
             */
            public Builder dgVersion(String dgVersion) {
                this.dgVersion = dgVersion;
                return this;
            }

            /**
             * <p>网关异常信息</p>
             */
            public Builder exceptionMsg(String exceptionMsg) {
                this.exceptionMsg = exceptionMsg;
                return this;
            }

            /**
             * <p>网关的描述</p>
             */
            public Builder gatewayDesc(String gatewayDesc) {
                this.gatewayDesc = gatewayDesc;
                return this;
            }

            /**
             * <p>网关的编号</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>网关的名称</p>
             * <p>This parameter is required.</p>
             */
            public Builder gatewayName(String gatewayName) {
                this.gatewayName = gatewayName;
                return this;
            }

            /**
             * <p>异常实例数量</p>
             */
            public Builder numOfExceptionInstance(Integer numOfExceptionInstance) {
                this.numOfExceptionInstance = numOfExceptionInstance;
                return this;
            }

            /**
             * <p>运行中实例数量</p>
             */
            public Builder numOfRunningInstance(Integer numOfRunningInstance) {
                this.numOfRunningInstance = numOfRunningInstance;
                return this;
            }

            /**
             * <p>地域的编号</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>网关的状态</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>用户的编号</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public Gateway build() {
                return new Gateway(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserGatewaysResponseBody</p>
     */
    public static class GatewayList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Gateway")
        private java.util.List<Gateway> gateway;

        private GatewayList(Builder builder) {
            this.gateway = builder.gateway;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GatewayList create() {
            return builder().build();
        }

        /**
         * @return gateway
         */
        public java.util.List<Gateway> getGateway() {
            return this.gateway;
        }

        public static final class Builder {
            private java.util.List<Gateway> gateway; 

            private Builder() {
            } 

            private Builder(GatewayList model) {
                this.gateway = model.gateway;
            } 

            /**
             * Gateway.
             */
            public Builder gateway(java.util.List<Gateway> gateway) {
                this.gateway = gateway;
                return this;
            }

            public GatewayList build() {
                return new GatewayList(this);
            } 

        } 

    }
}
