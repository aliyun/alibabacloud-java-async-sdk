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
 * {@link GetUserGatewayInstancesResponseBody} extends {@link TeaModel}
 *
 * <p>GetUserGatewayInstancesResponseBody</p>
 */
public class GetUserGatewayInstancesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private AccessDeniedDetail accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("ErrorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("GatewayInstanceList")
    private java.util.List<GatewayInstanceList> gatewayInstanceList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetUserGatewayInstancesResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.errorMsg = builder.errorMsg;
        this.gatewayInstanceList = builder.gatewayInstanceList;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetUserGatewayInstancesResponseBody create() {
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
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return gatewayInstanceList
     */
    public java.util.List<GatewayInstanceList> getGatewayInstanceList() {
        return this.gatewayInstanceList;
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
        private String errorMsg; 
        private java.util.List<GatewayInstanceList> gatewayInstanceList; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetUserGatewayInstancesResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.errorMsg = model.errorMsg;
            this.gatewayInstanceList = model.gatewayInstanceList;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The details of the access denial.</p>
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
         * <p>The list of gateway node instances.</p>
         */
        public Builder gatewayInstanceList(java.util.List<GatewayInstanceList> gatewayInstanceList) {
            this.gatewayInstanceList = gatewayInstanceList;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>514F794F-7E30-5DAA-97C0-0B0D75DA0259</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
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

        public GetUserGatewayInstancesResponseBody build() {
            return new GetUserGatewayInstancesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetUserGatewayInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserGatewayInstancesResponseBody</p>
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
             * <p>dms-dg:GetUserGatewayInstances</p>
             */
            public Builder authAction(String authAction) {
                this.authAction = authAction;
                return this;
            }

            /**
             * <p>The identity identifier used for authentication in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>23894333884425****</p>
             */
            public Builder authPrincipalDisplayName(String authPrincipalDisplayName) {
                this.authPrincipalDisplayName = authPrincipalDisplayName;
                return this;
            }

            /**
             * <p>The ID of the principal owner.</p>
             * 
             * <strong>example:</strong>
             * <p>1218522260143***</p>
             */
            public Builder authPrincipalOwnerId(String authPrincipalOwnerId) {
                this.authPrincipalOwnerId = authPrincipalOwnerId;
                return this;
            }

            /**
             * <p>The type of the principal.</p>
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
             * <p>AQEAAAAAaKvGBjQwQzQ3OUI0LUVDNjQtNTIwQi1CRENDLTY5MDVDQ0Y3N0MxRA==</p>
             */
            public Builder encodedDiagnosticMessage(String encodedDiagnosticMessage) {
                this.encodedDiagnosticMessage = encodedDiagnosticMessage;
                return this;
            }

            /**
             * <p>The cause of the authentication failure.</p>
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
     * {@link GetUserGatewayInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserGatewayInstancesResponseBody</p>
     */
    public static class GatewayInstanceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectEndpointType")
        private String connectEndpointType;

        @com.aliyun.core.annotation.NameInMap("CurrentDaemonVersion")
        private String currentDaemonVersion;

        @com.aliyun.core.annotation.NameInMap("CurrentVersion")
        private String currentVersion;

        @com.aliyun.core.annotation.NameInMap("EndPoint")
        private String endPoint;

        @com.aliyun.core.annotation.NameInMap("GatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("GatewayInstanceId")
        private String gatewayInstanceId;

        @com.aliyun.core.annotation.NameInMap("GatewayInstanceStatus")
        private String gatewayInstanceStatus;

        @com.aliyun.core.annotation.NameInMap("LastUpdateTime")
        private Long lastUpdateTime;

        @com.aliyun.core.annotation.NameInMap("LocalIP")
        private String localIP;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("OutputIP")
        private String outputIP;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        private GatewayInstanceList(Builder builder) {
            this.connectEndpointType = builder.connectEndpointType;
            this.currentDaemonVersion = builder.currentDaemonVersion;
            this.currentVersion = builder.currentVersion;
            this.endPoint = builder.endPoint;
            this.gatewayId = builder.gatewayId;
            this.gatewayInstanceId = builder.gatewayInstanceId;
            this.gatewayInstanceStatus = builder.gatewayInstanceStatus;
            this.lastUpdateTime = builder.lastUpdateTime;
            this.localIP = builder.localIP;
            this.message = builder.message;
            this.outputIP = builder.outputIP;
            this.regionId = builder.regionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GatewayInstanceList create() {
            return builder().build();
        }

        /**
         * @return connectEndpointType
         */
        public String getConnectEndpointType() {
            return this.connectEndpointType;
        }

        /**
         * @return currentDaemonVersion
         */
        public String getCurrentDaemonVersion() {
            return this.currentDaemonVersion;
        }

        /**
         * @return currentVersion
         */
        public String getCurrentVersion() {
            return this.currentVersion;
        }

        /**
         * @return endPoint
         */
        public String getEndPoint() {
            return this.endPoint;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return gatewayInstanceId
         */
        public String getGatewayInstanceId() {
            return this.gatewayInstanceId;
        }

        /**
         * @return gatewayInstanceStatus
         */
        public String getGatewayInstanceStatus() {
            return this.gatewayInstanceStatus;
        }

        /**
         * @return lastUpdateTime
         */
        public Long getLastUpdateTime() {
            return this.lastUpdateTime;
        }

        /**
         * @return localIP
         */
        public String getLocalIP() {
            return this.localIP;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return outputIP
         */
        public String getOutputIP() {
            return this.outputIP;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        public static final class Builder {
            private String connectEndpointType; 
            private String currentDaemonVersion; 
            private String currentVersion; 
            private String endPoint; 
            private String gatewayId; 
            private String gatewayInstanceId; 
            private String gatewayInstanceStatus; 
            private Long lastUpdateTime; 
            private String localIP; 
            private String message; 
            private String outputIP; 
            private String regionId; 

            private Builder() {
            } 

            private Builder(GatewayInstanceList model) {
                this.connectEndpointType = model.connectEndpointType;
                this.currentDaemonVersion = model.currentDaemonVersion;
                this.currentVersion = model.currentVersion;
                this.endPoint = model.endPoint;
                this.gatewayId = model.gatewayId;
                this.gatewayInstanceId = model.gatewayInstanceId;
                this.gatewayInstanceStatus = model.gatewayInstanceStatus;
                this.lastUpdateTime = model.lastUpdateTime;
                this.localIP = model.localIP;
                this.message = model.message;
                this.outputIP = model.outputIP;
                this.regionId = model.regionId;
            } 

            /**
             * <p>The connection type.</p>
             * 
             * <strong>example:</strong>
             * <p>internet</p>
             */
            public Builder connectEndpointType(String connectEndpointType) {
                this.connectEndpointType = connectEndpointType;
                return this;
            }

            /**
             * <p>The version of the daemon process.</p>
             * 
             * <strong>example:</strong>
             * <p>3.0</p>
             */
            public Builder currentDaemonVersion(String currentDaemonVersion) {
                this.currentDaemonVersion = currentDaemonVersion;
                return this;
            }

            /**
             * <p>The version number.</p>
             * 
             * <strong>example:</strong>
             * <p>3.0</p>
             */
            public Builder currentVersion(String currentVersion) {
                this.currentVersion = currentVersion;
                return this;
            }

            /**
             * <p>The endpoint address.</p>
             * 
             * <strong>example:</strong>
             * <p>127.0.XX.XX</p>
             */
            public Builder endPoint(String endPoint) {
                this.endPoint = endPoint;
                return this;
            }

            /**
             * <p>The gateway ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dg-159t17m19ps0****</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The gateway node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dg-node-wJOb0tO-gaaWFCug****</p>
             */
            public Builder gatewayInstanceId(String gatewayInstanceId) {
                this.gatewayInstanceId = gatewayInstanceId;
                return this;
            }

            /**
             * <p>The status of the gateway node.</p>
             * 
             * <strong>example:</strong>
             * <p>STOPPED</p>
             */
            public Builder gatewayInstanceStatus(String gatewayInstanceStatus) {
                this.gatewayInstanceStatus = gatewayInstanceStatus;
                return this;
            }

            /**
             * <p>The timestamp when the gateway node was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1699330233000</p>
             */
            public Builder lastUpdateTime(Long lastUpdateTime) {
                this.lastUpdateTime = lastUpdateTime;
                return this;
            }

            /**
             * <p>The local IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>127.0.XX.XX</p>
             */
            public Builder localIP(String localIP) {
                this.localIP = localIP;
                return this;
            }

            /**
             * <p>The message.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The host.</p>
             * 
             * <strong>example:</strong>
             * <p>127.0.0.1</p>
             */
            public Builder outputIP(String outputIP) {
                this.outputIP = outputIP;
                return this;
            }

            /**
             * <p>The region where the gateway node is located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            public GatewayInstanceList build() {
                return new GatewayInstanceList(this);
            } 

        } 

    }
}
