// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starrocks20221019.models;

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
 * {@link GetInstanceFeatureGateResponseBody} extends {@link TeaModel}
 *
 * <p>GetInstanceFeatureGateResponseBody</p>
 */
public class GetInstanceFeatureGateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrCode")
    private String errCode;

    @com.aliyun.core.annotation.NameInMap("ErrMessage")
    private String errMessage;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    private GetInstanceFeatureGateResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.data = builder.data;
        this.errCode = builder.errCode;
        this.errMessage = builder.errMessage;
        this.httpStatusCode = builder.httpStatusCode;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInstanceFeatureGateResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errCode
     */
    public String getErrCode() {
        return this.errCode;
    }

    /**
     * @return errMessage
     */
    public String getErrMessage() {
        return this.errMessage;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private Data data; 
        private String errCode; 
        private String errMessage; 
        private Integer httpStatusCode; 
        private String requestId; 
        private Boolean success; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(GetInstanceFeatureGateResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.data = model.data;
            this.errCode = model.errCode;
            this.errMessage = model.errMessage;
            this.httpStatusCode = model.httpStatusCode;
            this.requestId = model.requestId;
            this.success = model.success;
            this.total = model.total;
        } 

        /**
         * <p>AccessDeniedDetail</p>
         * 
         * <strong>example:</strong>
         * <p>{     &quot;PolicyType&quot;: &quot;AccountLevelIdentityBasedPolicy&quot;,     &quot;AuthPrincipalOwnerId&quot;: &quot;xxx&quot;,     &quot;EncodedDiagnosticMessage&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalType&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalDisplayName&quot;: &quot;xxx&quot;,     &quot;NoPermissionType&quot;: &quot;ImplicitDeny&quot;,     &quot;AuthAction&quot;: &quot;sr:xxx&quot;   }</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParams</p>
         */
        public Builder errCode(String errCode) {
            this.errCode = errCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Invalid params: [instance not exists].</p>
         */
        public Builder errMessage(String errMessage) {
            this.errMessage = errMessage;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>B67D142D-D54E-184F-A306-22BDC01B2XXX</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of instances.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public GetInstanceFeatureGateResponseBody build() {
            return new GetInstanceFeatureGateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetInstanceFeatureGateResponseBody} extends {@link TeaModel}
     *
     * <p>GetInstanceFeatureGateResponseBody</p>
     */
    public static class ManagedKvVolumeSets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataVolume")
        private String dataVolume;

        @com.aliyun.core.annotation.NameInMap("setId")
        private String setId;

        @com.aliyun.core.annotation.NameInMap("walVolume")
        private String walVolume;

        @com.aliyun.core.annotation.NameInMap("warehouseName")
        private String warehouseName;

        private ManagedKvVolumeSets(Builder builder) {
            this.dataVolume = builder.dataVolume;
            this.setId = builder.setId;
            this.walVolume = builder.walVolume;
            this.warehouseName = builder.warehouseName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManagedKvVolumeSets create() {
            return builder().build();
        }

        /**
         * @return dataVolume
         */
        public String getDataVolume() {
            return this.dataVolume;
        }

        /**
         * @return setId
         */
        public String getSetId() {
            return this.setId;
        }

        /**
         * @return walVolume
         */
        public String getWalVolume() {
            return this.walVolume;
        }

        /**
         * @return warehouseName
         */
        public String getWarehouseName() {
            return this.warehouseName;
        }

        public static final class Builder {
            private String dataVolume; 
            private String setId; 
            private String walVolume; 
            private String warehouseName; 

            private Builder() {
            } 

            private Builder(ManagedKvVolumeSets model) {
                this.dataVolume = model.dataVolume;
                this.setId = model.setId;
                this.walVolume = model.walVolume;
                this.warehouseName = model.warehouseName;
            } 

            /**
             * <p>The name of the data storage volume in the volume set.</p>
             * 
             * <strong>example:</strong>
             * <p>example_data_volume</p>
             */
            public Builder dataVolume(String dataVolume) {
                this.dataVolume = dataVolume;
                return this;
            }

            /**
             * <p>The ID of the reserved volume set.</p>
             * 
             * <strong>example:</strong>
             * <p>example-volume-set</p>
             */
            public Builder setId(String setId) {
                this.setId = setId;
                return this;
            }

            /**
             * <p>The name of the write-ahead log storage volume in the volume set.</p>
             * 
             * <strong>example:</strong>
             * <p>example_wal_volume</p>
             */
            public Builder walVolume(String walVolume) {
                this.walVolume = walVolume;
                return this;
            }

            /**
             * <p>The name of the compute group associated with the volume set.</p>
             * 
             * <strong>example:</strong>
             * <p>analytics</p>
             */
            public Builder warehouseName(String warehouseName) {
                this.warehouseName = warehouseName;
                return this;
            }

            public ManagedKvVolumeSets build() {
                return new ManagedKvVolumeSets(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetInstanceFeatureGateResponseBody} extends {@link TeaModel}
     *
     * <p>GetInstanceFeatureGateResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConsoleControlRestart")
        private Boolean consoleControlRestart;

        @com.aliyun.core.annotation.NameInMap("EnableManageMv")
        private Boolean enableManageMv;

        @com.aliyun.core.annotation.NameInMap("FullManagedSecurityGroup")
        private Boolean fullManagedSecurityGroup;

        @com.aliyun.core.annotation.NameInMap("MountDlfMetaToken")
        private Boolean mountDlfMetaToken;

        @com.aliyun.core.annotation.NameInMap("SupportAddConfigTypes")
        private java.util.List<String> supportAddConfigTypes;

        @com.aliyun.core.annotation.NameInMap("SupportBackup")
        private Boolean supportBackup;

        @com.aliyun.core.annotation.NameInMap("SupportConvertComputeFreeToPostPaid")
        private Boolean supportConvertComputeFreeToPostPaid;

        @com.aliyun.core.annotation.NameInMap("SupportCreateAgent")
        private Boolean supportCreateAgent;

        @com.aliyun.core.annotation.NameInMap("SupportCreateNonStandardNodeGroup")
        private Boolean supportCreateNonStandardNodeGroup;

        @com.aliyun.core.annotation.NameInMap("SupportEed")
        private Boolean supportEed;

        @com.aliyun.core.annotation.NameInMap("SupportEnableAi")
        private Boolean supportEnableAi;

        @com.aliyun.core.annotation.NameInMap("SupportEnableSSL")
        private Boolean supportEnableSSL;

        @com.aliyun.core.annotation.NameInMap("SupportFastModeModifyConfig")
        private Boolean supportFastModeModifyConfig;

        @com.aliyun.core.annotation.NameInMap("SupportFastModeModifyResource")
        private Boolean supportFastModeModifyResource;

        @com.aliyun.core.annotation.NameInMap("SupportFastRestart")
        private Boolean supportFastRestart;

        @com.aliyun.core.annotation.NameInMap("SupportFeGateway")
        private Boolean supportFeGateway;

        @com.aliyun.core.annotation.NameInMap("SupportHostAlias")
        private Boolean supportHostAlias;

        @com.aliyun.core.annotation.NameInMap("SupportModifyTimezone")
        private Boolean supportModifyTimezone;

        @com.aliyun.core.annotation.NameInMap("SupportMultiAZ")
        private Boolean supportMultiAZ;

        @com.aliyun.core.annotation.NameInMap("UseComputeNode")
        private Boolean useComputeNode;

        @com.aliyun.core.annotation.NameInMap("kvComputeGroupUnavailableReason")
        private String kvComputeGroupUnavailableReason;

        @com.aliyun.core.annotation.NameInMap("managedKvVolumeSets")
        private java.util.List<ManagedKvVolumeSets> managedKvVolumeSets;

        @com.aliyun.core.annotation.NameInMap("multimodalComputeGroupUnavailableReason")
        private String multimodalComputeGroupUnavailableReason;

        @com.aliyun.core.annotation.NameInMap("supportCompactionService")
        private Boolean supportCompactionService;

        @com.aliyun.core.annotation.NameInMap("supportCompactionServiceWhiteList")
        private Boolean supportCompactionServiceWhiteList;

        @com.aliyun.core.annotation.NameInMap("supportKvComputeGroup")
        private Boolean supportKvComputeGroup;

        @com.aliyun.core.annotation.NameInMap("supportLoadBasedAutoScaling")
        private Boolean supportLoadBasedAutoScaling;

        @com.aliyun.core.annotation.NameInMap("supportMultimodalComputeGroup")
        private Boolean supportMultimodalComputeGroup;

        @com.aliyun.core.annotation.NameInMap("supportSplitKvDisks")
        private Boolean supportSplitKvDisks;

        @com.aliyun.core.annotation.NameInMap("supportedWarehouseTypes")
        private java.util.List<String> supportedWarehouseTypes;

        private Data(Builder builder) {
            this.consoleControlRestart = builder.consoleControlRestart;
            this.enableManageMv = builder.enableManageMv;
            this.fullManagedSecurityGroup = builder.fullManagedSecurityGroup;
            this.mountDlfMetaToken = builder.mountDlfMetaToken;
            this.supportAddConfigTypes = builder.supportAddConfigTypes;
            this.supportBackup = builder.supportBackup;
            this.supportConvertComputeFreeToPostPaid = builder.supportConvertComputeFreeToPostPaid;
            this.supportCreateAgent = builder.supportCreateAgent;
            this.supportCreateNonStandardNodeGroup = builder.supportCreateNonStandardNodeGroup;
            this.supportEed = builder.supportEed;
            this.supportEnableAi = builder.supportEnableAi;
            this.supportEnableSSL = builder.supportEnableSSL;
            this.supportFastModeModifyConfig = builder.supportFastModeModifyConfig;
            this.supportFastModeModifyResource = builder.supportFastModeModifyResource;
            this.supportFastRestart = builder.supportFastRestart;
            this.supportFeGateway = builder.supportFeGateway;
            this.supportHostAlias = builder.supportHostAlias;
            this.supportModifyTimezone = builder.supportModifyTimezone;
            this.supportMultiAZ = builder.supportMultiAZ;
            this.useComputeNode = builder.useComputeNode;
            this.kvComputeGroupUnavailableReason = builder.kvComputeGroupUnavailableReason;
            this.managedKvVolumeSets = builder.managedKvVolumeSets;
            this.multimodalComputeGroupUnavailableReason = builder.multimodalComputeGroupUnavailableReason;
            this.supportCompactionService = builder.supportCompactionService;
            this.supportCompactionServiceWhiteList = builder.supportCompactionServiceWhiteList;
            this.supportKvComputeGroup = builder.supportKvComputeGroup;
            this.supportLoadBasedAutoScaling = builder.supportLoadBasedAutoScaling;
            this.supportMultimodalComputeGroup = builder.supportMultimodalComputeGroup;
            this.supportSplitKvDisks = builder.supportSplitKvDisks;
            this.supportedWarehouseTypes = builder.supportedWarehouseTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return consoleControlRestart
         */
        public Boolean getConsoleControlRestart() {
            return this.consoleControlRestart;
        }

        /**
         * @return enableManageMv
         */
        public Boolean getEnableManageMv() {
            return this.enableManageMv;
        }

        /**
         * @return fullManagedSecurityGroup
         */
        public Boolean getFullManagedSecurityGroup() {
            return this.fullManagedSecurityGroup;
        }

        /**
         * @return mountDlfMetaToken
         */
        public Boolean getMountDlfMetaToken() {
            return this.mountDlfMetaToken;
        }

        /**
         * @return supportAddConfigTypes
         */
        public java.util.List<String> getSupportAddConfigTypes() {
            return this.supportAddConfigTypes;
        }

        /**
         * @return supportBackup
         */
        public Boolean getSupportBackup() {
            return this.supportBackup;
        }

        /**
         * @return supportConvertComputeFreeToPostPaid
         */
        public Boolean getSupportConvertComputeFreeToPostPaid() {
            return this.supportConvertComputeFreeToPostPaid;
        }

        /**
         * @return supportCreateAgent
         */
        public Boolean getSupportCreateAgent() {
            return this.supportCreateAgent;
        }

        /**
         * @return supportCreateNonStandardNodeGroup
         */
        public Boolean getSupportCreateNonStandardNodeGroup() {
            return this.supportCreateNonStandardNodeGroup;
        }

        /**
         * @return supportEed
         */
        public Boolean getSupportEed() {
            return this.supportEed;
        }

        /**
         * @return supportEnableAi
         */
        public Boolean getSupportEnableAi() {
            return this.supportEnableAi;
        }

        /**
         * @return supportEnableSSL
         */
        public Boolean getSupportEnableSSL() {
            return this.supportEnableSSL;
        }

        /**
         * @return supportFastModeModifyConfig
         */
        public Boolean getSupportFastModeModifyConfig() {
            return this.supportFastModeModifyConfig;
        }

        /**
         * @return supportFastModeModifyResource
         */
        public Boolean getSupportFastModeModifyResource() {
            return this.supportFastModeModifyResource;
        }

        /**
         * @return supportFastRestart
         */
        public Boolean getSupportFastRestart() {
            return this.supportFastRestart;
        }

        /**
         * @return supportFeGateway
         */
        public Boolean getSupportFeGateway() {
            return this.supportFeGateway;
        }

        /**
         * @return supportHostAlias
         */
        public Boolean getSupportHostAlias() {
            return this.supportHostAlias;
        }

        /**
         * @return supportModifyTimezone
         */
        public Boolean getSupportModifyTimezone() {
            return this.supportModifyTimezone;
        }

        /**
         * @return supportMultiAZ
         */
        public Boolean getSupportMultiAZ() {
            return this.supportMultiAZ;
        }

        /**
         * @return useComputeNode
         */
        public Boolean getUseComputeNode() {
            return this.useComputeNode;
        }

        /**
         * @return kvComputeGroupUnavailableReason
         */
        public String getKvComputeGroupUnavailableReason() {
            return this.kvComputeGroupUnavailableReason;
        }

        /**
         * @return managedKvVolumeSets
         */
        public java.util.List<ManagedKvVolumeSets> getManagedKvVolumeSets() {
            return this.managedKvVolumeSets;
        }

        /**
         * @return multimodalComputeGroupUnavailableReason
         */
        public String getMultimodalComputeGroupUnavailableReason() {
            return this.multimodalComputeGroupUnavailableReason;
        }

        /**
         * @return supportCompactionService
         */
        public Boolean getSupportCompactionService() {
            return this.supportCompactionService;
        }

        /**
         * @return supportCompactionServiceWhiteList
         */
        public Boolean getSupportCompactionServiceWhiteList() {
            return this.supportCompactionServiceWhiteList;
        }

        /**
         * @return supportKvComputeGroup
         */
        public Boolean getSupportKvComputeGroup() {
            return this.supportKvComputeGroup;
        }

        /**
         * @return supportLoadBasedAutoScaling
         */
        public Boolean getSupportLoadBasedAutoScaling() {
            return this.supportLoadBasedAutoScaling;
        }

        /**
         * @return supportMultimodalComputeGroup
         */
        public Boolean getSupportMultimodalComputeGroup() {
            return this.supportMultimodalComputeGroup;
        }

        /**
         * @return supportSplitKvDisks
         */
        public Boolean getSupportSplitKvDisks() {
            return this.supportSplitKvDisks;
        }

        /**
         * @return supportedWarehouseTypes
         */
        public java.util.List<String> getSupportedWarehouseTypes() {
            return this.supportedWarehouseTypes;
        }

        public static final class Builder {
            private Boolean consoleControlRestart; 
            private Boolean enableManageMv; 
            private Boolean fullManagedSecurityGroup; 
            private Boolean mountDlfMetaToken; 
            private java.util.List<String> supportAddConfigTypes; 
            private Boolean supportBackup; 
            private Boolean supportConvertComputeFreeToPostPaid; 
            private Boolean supportCreateAgent; 
            private Boolean supportCreateNonStandardNodeGroup; 
            private Boolean supportEed; 
            private Boolean supportEnableAi; 
            private Boolean supportEnableSSL; 
            private Boolean supportFastModeModifyConfig; 
            private Boolean supportFastModeModifyResource; 
            private Boolean supportFastRestart; 
            private Boolean supportFeGateway; 
            private Boolean supportHostAlias; 
            private Boolean supportModifyTimezone; 
            private Boolean supportMultiAZ; 
            private Boolean useComputeNode; 
            private String kvComputeGroupUnavailableReason; 
            private java.util.List<ManagedKvVolumeSets> managedKvVolumeSets; 
            private String multimodalComputeGroupUnavailableReason; 
            private Boolean supportCompactionService; 
            private Boolean supportCompactionServiceWhiteList; 
            private Boolean supportKvComputeGroup; 
            private Boolean supportLoadBasedAutoScaling; 
            private Boolean supportMultimodalComputeGroup; 
            private Boolean supportSplitKvDisks; 
            private java.util.List<String> supportedWarehouseTypes; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.consoleControlRestart = model.consoleControlRestart;
                this.enableManageMv = model.enableManageMv;
                this.fullManagedSecurityGroup = model.fullManagedSecurityGroup;
                this.mountDlfMetaToken = model.mountDlfMetaToken;
                this.supportAddConfigTypes = model.supportAddConfigTypes;
                this.supportBackup = model.supportBackup;
                this.supportConvertComputeFreeToPostPaid = model.supportConvertComputeFreeToPostPaid;
                this.supportCreateAgent = model.supportCreateAgent;
                this.supportCreateNonStandardNodeGroup = model.supportCreateNonStandardNodeGroup;
                this.supportEed = model.supportEed;
                this.supportEnableAi = model.supportEnableAi;
                this.supportEnableSSL = model.supportEnableSSL;
                this.supportFastModeModifyConfig = model.supportFastModeModifyConfig;
                this.supportFastModeModifyResource = model.supportFastModeModifyResource;
                this.supportFastRestart = model.supportFastRestart;
                this.supportFeGateway = model.supportFeGateway;
                this.supportHostAlias = model.supportHostAlias;
                this.supportModifyTimezone = model.supportModifyTimezone;
                this.supportMultiAZ = model.supportMultiAZ;
                this.useComputeNode = model.useComputeNode;
                this.kvComputeGroupUnavailableReason = model.kvComputeGroupUnavailableReason;
                this.managedKvVolumeSets = model.managedKvVolumeSets;
                this.multimodalComputeGroupUnavailableReason = model.multimodalComputeGroupUnavailableReason;
                this.supportCompactionService = model.supportCompactionService;
                this.supportCompactionServiceWhiteList = model.supportCompactionServiceWhiteList;
                this.supportKvComputeGroup = model.supportKvComputeGroup;
                this.supportLoadBasedAutoScaling = model.supportLoadBasedAutoScaling;
                this.supportMultimodalComputeGroup = model.supportMultimodalComputeGroup;
                this.supportSplitKvDisks = model.supportSplitKvDisks;
                this.supportedWarehouseTypes = model.supportedWarehouseTypes;
            } 

            /**
             * <p>Specifies whether controlling the restart process from the console is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder consoleControlRestart(Boolean consoleControlRestart) {
                this.consoleControlRestart = consoleControlRestart;
                return this;
            }

            /**
             * <p>Specifies whether managing materialized views is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableManageMv(Boolean enableManageMv) {
                this.enableManageMv = enableManageMv;
                return this;
            }

            /**
             * <p>Specifies whether fully managed security groups are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder fullManagedSecurityGroup(Boolean fullManagedSecurityGroup) {
                this.fullManagedSecurityGroup = fullManagedSecurityGroup;
                return this;
            }

            /**
             * <p>Specifies whether mounting DLF meta tokens is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder mountDlfMetaToken(Boolean mountDlfMetaToken) {
                this.mountDlfMetaToken = mountDlfMetaToken;
                return this;
            }

            /**
             * <p>The list of added configuration types.</p>
             */
            public Builder supportAddConfigTypes(java.util.List<String> supportAddConfigTypes) {
                this.supportAddConfigTypes = supportAddConfigTypes;
                return this;
            }

            /**
             * <p>Specifies whether data backup is supported. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Data backup is supported.</li>
             * <li><strong>2</strong>: Data backup is not supported.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportBackup(Boolean supportBackup) {
                this.supportBackup = supportBackup;
                return this;
            }

            /**
             * <p>Specifies whether instances with free compute resources can be converted to pay-as-you-go instances. A value of true indicates that the conversion is supported. A value of false indicates that the conversion is not supported.</p>
             */
            public Builder supportConvertComputeFreeToPostPaid(Boolean supportConvertComputeFreeToPostPaid) {
                this.supportConvertComputeFreeToPostPaid = supportConvertComputeFreeToPostPaid;
                return this;
            }

            /**
             * <p>Specifies whether creating agents is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportCreateAgent(Boolean supportCreateAgent) {
                this.supportCreateAgent = supportCreateAgent;
                return this;
            }

            /**
             * <p>Specifies whether creating compute groups of instance types other than standard is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportCreateNonStandardNodeGroup(Boolean supportCreateNonStandardNodeGroup) {
                this.supportCreateNonStandardNodeGroup = supportCreateNonStandardNodeGroup;
                return this;
            }

            /**
             * <p>Specifies whether elastic ephemeral disks are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportEed(Boolean supportEed) {
                this.supportEed = supportEed;
                return this;
            }

            /**
             * <p>Specifies whether AI functions are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportEnableAi(Boolean supportEnableAi) {
                this.supportEnableAi = supportEnableAi;
                return this;
            }

            /**
             * <p>Specifies whether enabling SSL is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportEnableSSL(Boolean supportEnableSSL) {
                this.supportEnableSSL = supportEnableSSL;
                return this;
            }

            /**
             * <p>Specifies whether fast restart is supported during configuration changes.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportFastModeModifyConfig(Boolean supportFastModeModifyConfig) {
                this.supportFastModeModifyConfig = supportFastModeModifyConfig;
                return this;
            }

            /**
             * <p>Specifies whether modifying resources by using fast restart is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportFastModeModifyResource(Boolean supportFastModeModifyResource) {
                this.supportFastModeModifyResource = supportFastModeModifyResource;
                return this;
            }

            /**
             * <p>Specifies whether fast restart is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportFastRestart(Boolean supportFastRestart) {
                this.supportFastRestart = supportFastRestart;
                return this;
            }

            /**
             * <p>Specifies whether FE gateways are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportFeGateway(Boolean supportFeGateway) {
                this.supportFeGateway = supportFeGateway;
                return this;
            }

            /**
             * <p>Specifies whether custom domain names are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportHostAlias(Boolean supportHostAlias) {
                this.supportHostAlias = supportHostAlias;
                return this;
            }

            /**
             * <p>Specifies whether modifying the time zone is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportModifyTimezone(Boolean supportModifyTimezone) {
                this.supportModifyTimezone = supportModifyTimezone;
                return this;
            }

            /**
             * <p>Specifies whether deploying Observers across multiple zones is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportMultiAZ(Boolean supportMultiAZ) {
                this.supportMultiAZ = supportMultiAZ;
                return this;
            }

            /**
             * <p>Specifies whether using compute nodes is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder useComputeNode(Boolean useComputeNode) {
                this.useComputeNode = useComputeNode;
                return this;
            }

            /**
             * <p>The reason code for why KV compute groups cannot be created. This parameter is empty if KV compute groups are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>UNSUPPORTED_VERSION</p>
             */
            public Builder kvComputeGroupUnavailableReason(String kvComputeGroupUnavailableReason) {
                this.kvComputeGroupUnavailableReason = kvComputeGroupUnavailableReason;
                return this;
            }

            /**
             * <p>The list of reserved managed KV volume sets. This list is not returned in the current version.</p>
             */
            public Builder managedKvVolumeSets(java.util.List<ManagedKvVolumeSets> managedKvVolumeSets) {
                this.managedKvVolumeSets = managedKvVolumeSets;
                return this;
            }

            /**
             * <p>The reason code for why multimodal compute groups cannot be created. This parameter is empty if multimodal compute groups are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>UNSUPPORTED_VERSION</p>
             */
            public Builder multimodalComputeGroupUnavailableReason(String multimodalComputeGroupUnavailableReason) {
                this.multimodalComputeGroupUnavailableReason = multimodalComputeGroupUnavailableReason;
                return this;
            }

            /**
             * <p>Specifies whether Compaction Service is supported.</p>
             */
            public Builder supportCompactionService(Boolean supportCompactionService) {
                this.supportCompactionService = supportCompactionService;
                return this;
            }

            /**
             * <p>Specifies whether the Compaction Service whitelist feature is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportCompactionServiceWhiteList(Boolean supportCompactionServiceWhiteList) {
                this.supportCompactionServiceWhiteList = supportCompactionServiceWhiteList;
                return this;
            }

            /**
             * <p>Specifies whether the current instance supports creating KV compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder supportKvComputeGroup(Boolean supportKvComputeGroup) {
                this.supportKvComputeGroup = supportKvComputeGroup;
                return this;
            }

            /**
             * <p>Specifies whether load-based auto scaling rules are supported.</p>
             */
            public Builder supportLoadBasedAutoScaling(Boolean supportLoadBasedAutoScaling) {
                this.supportLoadBasedAutoScaling = supportLoadBasedAutoScaling;
                return this;
            }

            /**
             * <p>Specifies whether the current instance supports creating multimodal compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder supportMultimodalComputeGroup(Boolean supportMultimodalComputeGroup) {
                this.supportMultimodalComputeGroup = supportMultimodalComputeGroup;
                return this;
            }

            /**
             * <p>Specifies whether the software version of the current instance supports configuring separate data disks and write-ahead log disks for KV compute groups.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportSplitKvDisks(Boolean supportSplitKvDisks) {
                this.supportSplitKvDisks = supportSplitKvDisks;
                return this;
            }

            /**
             * <p>The types of compute groups that can be created in the current DPI engine version.</p>
             */
            public Builder supportedWarehouseTypes(java.util.List<String> supportedWarehouseTypes) {
                this.supportedWarehouseTypes = supportedWarehouseTypes;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
