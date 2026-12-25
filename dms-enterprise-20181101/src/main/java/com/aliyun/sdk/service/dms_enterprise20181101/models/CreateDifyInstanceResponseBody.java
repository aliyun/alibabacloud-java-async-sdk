// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link CreateDifyInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDifyInstanceResponseBody</p>
 */
public class CreateDifyInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateDifyInstanceResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDifyInstanceResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String errorCode; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateDifyInstanceResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * Code.
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * ErrorCode.
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * HttpStatusCode.
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateDifyInstanceResponseBody build() {
            return new CreateDifyInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateDifyInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>CreateDifyInstanceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppUuid")
        private String appUuid;

        @com.aliyun.core.annotation.NameInMap("DbManageType")
        private String dbManageType;

        @com.aliyun.core.annotation.NameInMap("DbResourceQuota")
        private String dbResourceQuota;

        @com.aliyun.core.annotation.NameInMap("DifyInstanceId")
        private String difyInstanceId;

        @com.aliyun.core.annotation.NameInMap("DifyInstanceName")
        private String difyInstanceName;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("Replicas")
        private Integer replicas;

        @com.aliyun.core.annotation.NameInMap("ResourceQuota")
        private String resourceQuota;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        @com.aliyun.core.annotation.NameInMap("WorkspaceId")
        private String workspaceId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Data(Builder builder) {
            this.appUuid = builder.appUuid;
            this.dbManageType = builder.dbManageType;
            this.dbResourceQuota = builder.dbResourceQuota;
            this.difyInstanceId = builder.difyInstanceId;
            this.difyInstanceName = builder.difyInstanceName;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.replicas = builder.replicas;
            this.resourceQuota = builder.resourceQuota;
            this.securityGroupId = builder.securityGroupId;
            this.status = builder.status;
            this.vSwitchId = builder.vSwitchId;
            this.vpcId = builder.vpcId;
            this.workspaceId = builder.workspaceId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return appUuid
         */
        public String getAppUuid() {
            return this.appUuid;
        }

        /**
         * @return dbManageType
         */
        public String getDbManageType() {
            return this.dbManageType;
        }

        /**
         * @return dbResourceQuota
         */
        public String getDbResourceQuota() {
            return this.dbResourceQuota;
        }

        /**
         * @return difyInstanceId
         */
        public String getDifyInstanceId() {
            return this.difyInstanceId;
        }

        /**
         * @return difyInstanceName
         */
        public String getDifyInstanceName() {
            return this.difyInstanceName;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return replicas
         */
        public Integer getReplicas() {
            return this.replicas;
        }

        /**
         * @return resourceQuota
         */
        public String getResourceQuota() {
            return this.resourceQuota;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String appUuid; 
            private String dbManageType; 
            private String dbResourceQuota; 
            private String difyInstanceId; 
            private String difyInstanceName; 
            private String instanceId; 
            private String instanceName; 
            private Integer replicas; 
            private String resourceQuota; 
            private String securityGroupId; 
            private String status; 
            private String vSwitchId; 
            private String vpcId; 
            private String workspaceId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.appUuid = model.appUuid;
                this.dbManageType = model.dbManageType;
                this.dbResourceQuota = model.dbResourceQuota;
                this.difyInstanceId = model.difyInstanceId;
                this.difyInstanceName = model.difyInstanceName;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.replicas = model.replicas;
                this.resourceQuota = model.resourceQuota;
                this.securityGroupId = model.securityGroupId;
                this.status = model.status;
                this.vSwitchId = model.vSwitchId;
                this.vpcId = model.vpcId;
                this.workspaceId = model.workspaceId;
                this.zoneId = model.zoneId;
            } 

            /**
             * AppUuid.
             */
            public Builder appUuid(String appUuid) {
                this.appUuid = appUuid;
                return this;
            }

            /**
             * DbManageType.
             */
            public Builder dbManageType(String dbManageType) {
                this.dbManageType = dbManageType;
                return this;
            }

            /**
             * DbResourceQuota.
             */
            public Builder dbResourceQuota(String dbResourceQuota) {
                this.dbResourceQuota = dbResourceQuota;
                return this;
            }

            /**
             * DifyInstanceId.
             */
            public Builder difyInstanceId(String difyInstanceId) {
                this.difyInstanceId = difyInstanceId;
                return this;
            }

            /**
             * DifyInstanceName.
             */
            public Builder difyInstanceName(String difyInstanceName) {
                this.difyInstanceName = difyInstanceName;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * InstanceName.
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * Replicas.
             */
            public Builder replicas(Integer replicas) {
                this.replicas = replicas;
                return this;
            }

            /**
             * ResourceQuota.
             */
            public Builder resourceQuota(String resourceQuota) {
                this.resourceQuota = resourceQuota;
                return this;
            }

            /**
             * SecurityGroupId.
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * VSwitchId.
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * VpcId.
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            /**
             * WorkspaceId.
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            /**
             * ZoneId.
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
