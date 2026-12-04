// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetAttackPathEventDetailResponseBody} extends {@link TeaModel}
 *
 * <p>GetAttackPathEventDetailResponseBody</p>
 */
public class GetAttackPathEventDetailResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AttackPathEvent")
    private AttackPathEvent attackPathEvent;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAttackPathEventDetailResponseBody(Builder builder) {
        this.attackPathEvent = builder.attackPathEvent;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAttackPathEventDetailResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attackPathEvent
     */
    public AttackPathEvent getAttackPathEvent() {
        return this.attackPathEvent;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AttackPathEvent attackPathEvent; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAttackPathEventDetailResponseBody model) {
            this.attackPathEvent = model.attackPathEvent;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The attack path event details.</p>
         */
        public Builder attackPathEvent(AttackPathEvent attackPathEvent) {
            this.attackPathEvent = attackPathEvent;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>7BC55C8F-226E-5AF5-9A2C-2EC43864****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAttackPathEventDetailResponseBody build() {
            return new GetAttackPathEventDetailResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAttackPathEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAttackPathEventDetailResponseBody</p>
     */
    public static class DstAsset extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("SensitiveAssetFlag")
        private Integer sensitiveAssetFlag;

        @com.aliyun.core.annotation.NameInMap("Vendor")
        private Integer vendor;

        private DstAsset(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.regionId = builder.regionId;
            this.sensitiveAssetFlag = builder.sensitiveAssetFlag;
            this.vendor = builder.vendor;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DstAsset create() {
            return builder().build();
        }

        /**
         * @return assetSubType
         */
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        /**
         * @return assetType
         */
        public Integer getAssetType() {
            return this.assetType;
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
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return sensitiveAssetFlag
         */
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        /**
         * @return vendor
         */
        public Integer getVendor() {
            return this.vendor;
        }

        public static final class Builder {
            private Integer assetSubType; 
            private Integer assetType; 
            private String instanceId; 
            private String instanceName; 
            private String regionId; 
            private Integer sensitiveAssetFlag; 
            private Integer vendor; 

            private Builder() {
            } 

            private Builder(DstAsset model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.regionId = model.regionId;
                this.sensitiveAssetFlag = model.sensitiveAssetFlag;
                this.vendor = model.vendor;
            } 

            /**
             * <p>The subtype of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The type of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder assetType(Integer assetType) {
                this.assetType = assetType;
                return this;
            }

            /**
             * <p>The ID of the cloud service asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>i-bp18ifsr1tu1dx39****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance name.</p>
             * 
             * <strong>example:</strong>
             * <p>db-server-01</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The region ID of the cloud service asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>Indicates whether the asset is a sensitive asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Non-sensitive asset.</li>
             * <li><strong>1</strong>: Sensitive asset.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sensitiveAssetFlag(Integer sensitiveAssetFlag) {
                this.sensitiveAssetFlag = sensitiveAssetFlag;
                return this;
            }

            /**
             * <p>The vendor of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vendor(Integer vendor) {
                this.vendor = vendor;
                return this;
            }

            public DstAsset build() {
                return new DstAsset(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAttackPathEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAttackPathEventDetailResponseBody</p>
     */
    public static class PathEventEdgeList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EdgeId")
        private Long edgeId;

        @com.aliyun.core.annotation.NameInMap("EdgeType")
        private String edgeType;

        @com.aliyun.core.annotation.NameInMap("ElementType")
        private String elementType;

        @com.aliyun.core.annotation.NameInMap("EndNodeUuid")
        private String endNodeUuid;

        @com.aliyun.core.annotation.NameInMap("RepairSuggestionDisplay")
        private String repairSuggestionDisplay;

        @com.aliyun.core.annotation.NameInMap("StartNodeUuid")
        private String startNodeUuid;

        private PathEventEdgeList(Builder builder) {
            this.edgeId = builder.edgeId;
            this.edgeType = builder.edgeType;
            this.elementType = builder.elementType;
            this.endNodeUuid = builder.endNodeUuid;
            this.repairSuggestionDisplay = builder.repairSuggestionDisplay;
            this.startNodeUuid = builder.startNodeUuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PathEventEdgeList create() {
            return builder().build();
        }

        /**
         * @return edgeId
         */
        public Long getEdgeId() {
            return this.edgeId;
        }

        /**
         * @return edgeType
         */
        public String getEdgeType() {
            return this.edgeType;
        }

        /**
         * @return elementType
         */
        public String getElementType() {
            return this.elementType;
        }

        /**
         * @return endNodeUuid
         */
        public String getEndNodeUuid() {
            return this.endNodeUuid;
        }

        /**
         * @return repairSuggestionDisplay
         */
        public String getRepairSuggestionDisplay() {
            return this.repairSuggestionDisplay;
        }

        /**
         * @return startNodeUuid
         */
        public String getStartNodeUuid() {
            return this.startNodeUuid;
        }

        public static final class Builder {
            private Long edgeId; 
            private String edgeType; 
            private String elementType; 
            private String endNodeUuid; 
            private String repairSuggestionDisplay; 
            private String startNodeUuid; 

            private Builder() {
            } 

            private Builder(PathEventEdgeList model) {
                this.edgeId = model.edgeId;
                this.edgeType = model.edgeType;
                this.elementType = model.elementType;
                this.endNodeUuid = model.endNodeUuid;
                this.repairSuggestionDisplay = model.repairSuggestionDisplay;
                this.startNodeUuid = model.startNodeUuid;
            } 

            /**
             * <p>The edge ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder edgeId(Long edgeId) {
                this.edgeId = edgeId;
                return this;
            }

            /**
             * <p>The edge type.</p>
             * 
             * <strong>example:</strong>
             * <p>role_trust_user</p>
             */
            public Builder edgeType(String edgeType) {
                this.edgeType = edgeType;
                return this;
            }

            /**
             * <p>The element type of the edge.</p>
             * 
             * <strong>example:</strong>
             * <p>branch</p>
             */
            public Builder elementType(String elementType) {
                this.elementType = elementType;
                return this;
            }

            /**
             * <p>The UUID of the end node of the edge.</p>
             * 
             * <strong>example:</strong>
             * <p>52d59cca9d1768bab5fe081317637990</p>
             */
            public Builder endNodeUuid(String endNodeUuid) {
                this.endNodeUuid = endNodeUuid;
                return this;
            }

            /**
             * <p>The description of the repair suggestion.</p>
             * 
             * <strong>example:</strong>
             * <p>The RAM role is granted the administrator permissions and trusts the user of another Alibaba Cloud account. In this case, the current Alibaba Cloud account may be fully controlled by the trusted Alibaba Cloud account. We recommend that you delete the trust relationship. If you need to trust another Alibaba Cloud account, we recommend that you split your business requirements and follow the principle of least privilege to grant permissions across accounts in a fine-grained manner. You can also use RAM.\n\nIf you confirm that the role does not need to trust an Alibaba Cloud account, perform the following operations: In the RAM console, click the required RAM role. On the page that appears, view the trust policy of the role. Then, edit the Service field to delete the trust relationship. If you confirm that permissions can be reduced, perform the following operations: In the RAM console, click the required RAM role. On the page that appears, view the permissions of the role. Then, find the policy that defines the administrator permissions and revoke the policy. Attach another policy to the role based on your business requirements.</p>
             */
            public Builder repairSuggestionDisplay(String repairSuggestionDisplay) {
                this.repairSuggestionDisplay = repairSuggestionDisplay;
                return this;
            }

            /**
             * <p>The UUID of the start node of the edge.</p>
             * 
             * <strong>example:</strong>
             * <p>b7e1bd42c4ca47f69020f4a27b47d2b4</p>
             */
            public Builder startNodeUuid(String startNodeUuid) {
                this.startNodeUuid = startNodeUuid;
                return this;
            }

            public PathEventEdgeList build() {
                return new PathEventEdgeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAttackPathEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAttackPathEventDetailResponseBody</p>
     */
    public static class PathEventNodeList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AiAssetFlag")
        private Integer aiAssetFlag;

        @com.aliyun.core.annotation.NameInMap("ElementType")
        private String elementType;

        @com.aliyun.core.annotation.NameInMap("NodeDetail")
        private String nodeDetail;

        @com.aliyun.core.annotation.NameInMap("NodeName")
        private String nodeName;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("NodeUuid")
        private String nodeUuid;

        @com.aliyun.core.annotation.NameInMap("SensitiveAssetFlag")
        private Integer sensitiveAssetFlag;

        private PathEventNodeList(Builder builder) {
            this.aiAssetFlag = builder.aiAssetFlag;
            this.elementType = builder.elementType;
            this.nodeDetail = builder.nodeDetail;
            this.nodeName = builder.nodeName;
            this.nodeType = builder.nodeType;
            this.nodeUuid = builder.nodeUuid;
            this.sensitiveAssetFlag = builder.sensitiveAssetFlag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PathEventNodeList create() {
            return builder().build();
        }

        /**
         * @return aiAssetFlag
         */
        public Integer getAiAssetFlag() {
            return this.aiAssetFlag;
        }

        /**
         * @return elementType
         */
        public String getElementType() {
            return this.elementType;
        }

        /**
         * @return nodeDetail
         */
        public String getNodeDetail() {
            return this.nodeDetail;
        }

        /**
         * @return nodeName
         */
        public String getNodeName() {
            return this.nodeName;
        }

        /**
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return nodeUuid
         */
        public String getNodeUuid() {
            return this.nodeUuid;
        }

        /**
         * @return sensitiveAssetFlag
         */
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        public static final class Builder {
            private Integer aiAssetFlag; 
            private String elementType; 
            private String nodeDetail; 
            private String nodeName; 
            private String nodeType; 
            private String nodeUuid; 
            private Integer sensitiveAssetFlag; 

            private Builder() {
            } 

            private Builder(PathEventNodeList model) {
                this.aiAssetFlag = model.aiAssetFlag;
                this.elementType = model.elementType;
                this.nodeDetail = model.nodeDetail;
                this.nodeName = model.nodeName;
                this.nodeType = model.nodeType;
                this.nodeUuid = model.nodeUuid;
                this.sensitiveAssetFlag = model.sensitiveAssetFlag;
            } 

            /**
             * <p>Indicates whether the asset is an AI asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Non-AI asset.</li>
             * <li><strong>1</strong>: AI asset.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder aiAssetFlag(Integer aiAssetFlag) {
                this.aiAssetFlag = aiAssetFlag;
                return this;
            }

            /**
             * <p>The element type of the node.</p>
             * 
             * <strong>example:</strong>
             * <p>branch</p>
             */
            public Builder elementType(String elementType) {
                this.elementType = elementType;
                return this;
            }

            /**
             * <p>The node details.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;assetId&quot;:0}</p>
             */
            public Builder nodeDetail(String nodeDetail) {
                this.nodeDetail = nodeDetail;
                return this;
            }

            /**
             * <p>The node name.</p>
             * 
             * <strong>example:</strong>
             * <p>hypermatch_uploader</p>
             */
            public Builder nodeName(String nodeName) {
                this.nodeName = nodeName;
                return this;
            }

            /**
             * <p>The node type.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>The node UUID.</p>
             * 
             * <strong>example:</strong>
             * <p>52d59cca9d1768bab5fe081317637990</p>
             */
            public Builder nodeUuid(String nodeUuid) {
                this.nodeUuid = nodeUuid;
                return this;
            }

            /**
             * <p>Indicates whether the asset is a sensitive asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Non-sensitive asset.</li>
             * <li><strong>1</strong>: Sensitive asset.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sensitiveAssetFlag(Integer sensitiveAssetFlag) {
                this.sensitiveAssetFlag = sensitiveAssetFlag;
                return this;
            }

            public PathEventNodeList build() {
                return new PathEventNodeList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAttackPathEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAttackPathEventDetailResponseBody</p>
     */
    public static class SrcAsset extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("SensitiveAssetFlag")
        private Integer sensitiveAssetFlag;

        @com.aliyun.core.annotation.NameInMap("Vendor")
        private Integer vendor;

        private SrcAsset(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.regionId = builder.regionId;
            this.sensitiveAssetFlag = builder.sensitiveAssetFlag;
            this.vendor = builder.vendor;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SrcAsset create() {
            return builder().build();
        }

        /**
         * @return assetSubType
         */
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        /**
         * @return assetType
         */
        public Integer getAssetType() {
            return this.assetType;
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
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return sensitiveAssetFlag
         */
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        /**
         * @return vendor
         */
        public Integer getVendor() {
            return this.vendor;
        }

        public static final class Builder {
            private Integer assetSubType; 
            private Integer assetType; 
            private String instanceId; 
            private String instanceName; 
            private String regionId; 
            private Integer sensitiveAssetFlag; 
            private Integer vendor; 

            private Builder() {
            } 

            private Builder(SrcAsset model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.regionId = model.regionId;
                this.sensitiveAssetFlag = model.sensitiveAssetFlag;
                this.vendor = model.vendor;
            } 

            /**
             * <p>The subtype of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The type of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>14</p>
             */
            public Builder assetType(Integer assetType) {
                this.assetType = assetType;
                return this;
            }

            /**
             * <p>The ID of the cloud service asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>i-25b24****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance name.</p>
             * 
             * <strong>example:</strong>
             * <p>web-server-01</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The region ID of the cloud service asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>Indicates whether the asset is a sensitive asset. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Non-sensitive asset.</li>
             * <li><strong>1</strong>: Sensitive asset.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sensitiveAssetFlag(Integer sensitiveAssetFlag) {
                this.sensitiveAssetFlag = sensitiveAssetFlag;
                return this;
            }

            /**
             * <p>The vendor of the cloud service asset.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vendor(Integer vendor) {
                this.vendor = vendor;
                return this;
            }

            public SrcAsset build() {
                return new SrcAsset(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAttackPathEventDetailResponseBody} extends {@link TeaModel}
     *
     * <p>GetAttackPathEventDetailResponseBody</p>
     */
    public static class AttackPathEvent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DstAsset")
        private DstAsset dstAsset;

        @com.aliyun.core.annotation.NameInMap("FirstTime")
        private Long firstTime;

        @com.aliyun.core.annotation.NameInMap("LastTime")
        private Long lastTime;

        @com.aliyun.core.annotation.NameInMap("PathDetailDesc")
        private String pathDetailDesc;

        @com.aliyun.core.annotation.NameInMap("PathEventEdgeList")
        private java.util.List<PathEventEdgeList> pathEventEdgeList;

        @com.aliyun.core.annotation.NameInMap("PathEventNodeList")
        private java.util.List<PathEventNodeList> pathEventNodeList;

        @com.aliyun.core.annotation.NameInMap("PathInterpretationStatus")
        private String pathInterpretationStatus;

        @com.aliyun.core.annotation.NameInMap("PathInterpretationUrl")
        private String pathInterpretationUrl;

        @com.aliyun.core.annotation.NameInMap("PathName")
        private String pathName;

        @com.aliyun.core.annotation.NameInMap("PathNameDesc")
        private String pathNameDesc;

        @com.aliyun.core.annotation.NameInMap("PathType")
        private String pathType;

        @com.aliyun.core.annotation.NameInMap("PathTypeDesc")
        private String pathTypeDesc;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private String riskLevel;

        @com.aliyun.core.annotation.NameInMap("SrcAsset")
        private SrcAsset srcAsset;

        private AttackPathEvent(Builder builder) {
            this.dstAsset = builder.dstAsset;
            this.firstTime = builder.firstTime;
            this.lastTime = builder.lastTime;
            this.pathDetailDesc = builder.pathDetailDesc;
            this.pathEventEdgeList = builder.pathEventEdgeList;
            this.pathEventNodeList = builder.pathEventNodeList;
            this.pathInterpretationStatus = builder.pathInterpretationStatus;
            this.pathInterpretationUrl = builder.pathInterpretationUrl;
            this.pathName = builder.pathName;
            this.pathNameDesc = builder.pathNameDesc;
            this.pathType = builder.pathType;
            this.pathTypeDesc = builder.pathTypeDesc;
            this.riskLevel = builder.riskLevel;
            this.srcAsset = builder.srcAsset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttackPathEvent create() {
            return builder().build();
        }

        /**
         * @return dstAsset
         */
        public DstAsset getDstAsset() {
            return this.dstAsset;
        }

        /**
         * @return firstTime
         */
        public Long getFirstTime() {
            return this.firstTime;
        }

        /**
         * @return lastTime
         */
        public Long getLastTime() {
            return this.lastTime;
        }

        /**
         * @return pathDetailDesc
         */
        public String getPathDetailDesc() {
            return this.pathDetailDesc;
        }

        /**
         * @return pathEventEdgeList
         */
        public java.util.List<PathEventEdgeList> getPathEventEdgeList() {
            return this.pathEventEdgeList;
        }

        /**
         * @return pathEventNodeList
         */
        public java.util.List<PathEventNodeList> getPathEventNodeList() {
            return this.pathEventNodeList;
        }

        /**
         * @return pathInterpretationStatus
         */
        public String getPathInterpretationStatus() {
            return this.pathInterpretationStatus;
        }

        /**
         * @return pathInterpretationUrl
         */
        public String getPathInterpretationUrl() {
            return this.pathInterpretationUrl;
        }

        /**
         * @return pathName
         */
        public String getPathName() {
            return this.pathName;
        }

        /**
         * @return pathNameDesc
         */
        public String getPathNameDesc() {
            return this.pathNameDesc;
        }

        /**
         * @return pathType
         */
        public String getPathType() {
            return this.pathType;
        }

        /**
         * @return pathTypeDesc
         */
        public String getPathTypeDesc() {
            return this.pathTypeDesc;
        }

        /**
         * @return riskLevel
         */
        public String getRiskLevel() {
            return this.riskLevel;
        }

        /**
         * @return srcAsset
         */
        public SrcAsset getSrcAsset() {
            return this.srcAsset;
        }

        public static final class Builder {
            private DstAsset dstAsset; 
            private Long firstTime; 
            private Long lastTime; 
            private String pathDetailDesc; 
            private java.util.List<PathEventEdgeList> pathEventEdgeList; 
            private java.util.List<PathEventNodeList> pathEventNodeList; 
            private String pathInterpretationStatus; 
            private String pathInterpretationUrl; 
            private String pathName; 
            private String pathNameDesc; 
            private String pathType; 
            private String pathTypeDesc; 
            private String riskLevel; 
            private SrcAsset srcAsset; 

            private Builder() {
            } 

            private Builder(AttackPathEvent model) {
                this.dstAsset = model.dstAsset;
                this.firstTime = model.firstTime;
                this.lastTime = model.lastTime;
                this.pathDetailDesc = model.pathDetailDesc;
                this.pathEventEdgeList = model.pathEventEdgeList;
                this.pathEventNodeList = model.pathEventNodeList;
                this.pathInterpretationStatus = model.pathInterpretationStatus;
                this.pathInterpretationUrl = model.pathInterpretationUrl;
                this.pathName = model.pathName;
                this.pathNameDesc = model.pathNameDesc;
                this.pathType = model.pathType;
                this.pathTypeDesc = model.pathTypeDesc;
                this.riskLevel = model.riskLevel;
                this.srcAsset = model.srcAsset;
            } 

            /**
             * <p>The destination asset.</p>
             */
            public Builder dstAsset(DstAsset dstAsset) {
                this.dstAsset = dstAsset;
                return this;
            }

            /**
             * <p>The timestamp when the event first occurred. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735956726000</p>
             */
            public Builder firstTime(Long firstTime) {
                this.firstTime = firstTime;
                return this;
            }

            /**
             * <p>The timestamp when the event was last detected. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1741832168000</p>
             */
            public Builder lastTime(Long lastTime) {
                this.lastTime = lastTime;
                return this;
            }

            /**
             * <p>The description of the path details.</p>
             * 
             * <strong>example:</strong>
             * <p>The system detects that the role that trusts another Alibaba Cloud account has administrator permissions. This can cause the system to be fully controlled. We recommend that you delete the trust relationship and review the permissions of the role.</p>
             */
            public Builder pathDetailDesc(String pathDetailDesc) {
                this.pathDetailDesc = pathDetailDesc;
                return this;
            }

            /**
             * <p>The list of path event edges.</p>
             */
            public Builder pathEventEdgeList(java.util.List<PathEventEdgeList> pathEventEdgeList) {
                this.pathEventEdgeList = pathEventEdgeList;
                return this;
            }

            /**
             * <p>The list of path nodes.</p>
             */
            public Builder pathEventNodeList(java.util.List<PathEventNodeList> pathEventNodeList) {
                this.pathEventNodeList = pathEventNodeList;
                return this;
            }

            /**
             * <p>The generation status of the attack path interpretation result.</p>
             * 
             * <strong>example:</strong>
             * <p>COMPLETED</p>
             */
            public Builder pathInterpretationStatus(String pathInterpretationStatus) {
                this.pathInterpretationStatus = pathInterpretationStatus;
                return this;
            }

            /**
             * <p>The URL to access the attack path interpretation result.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/attack-path/interpretation.html">https://example.com/attack-path/interpretation.html</a></p>
             */
            public Builder pathInterpretationUrl(String pathInterpretationUrl) {
                this.pathInterpretationUrl = pathInterpretationUrl;
                return this;
            }

            /**
             * <p>The path name.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs_get_credential_by_create_login_profile</p>
             */
            public Builder pathName(String pathName) {
                this.pathName = pathName;
                return this;
            }

            /**
             * <p>The description of the path name.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS Instance Can Obtain Long-term Access Credential by Enabling Console Logon for RAM User</p>
             */
            public Builder pathNameDesc(String pathNameDesc) {
                this.pathNameDesc = pathNameDesc;
                return this;
            }

            /**
             * <p>The path type.</p>
             * 
             * <strong>example:</strong>
             * <p>role_escalation</p>
             */
            public Builder pathType(String pathType) {
                this.pathType = pathType;
                return this;
            }

            /**
             * <p>The description of the path type.</p>
             * 
             * <strong>example:</strong>
             * <p>Privilege Escalation by Role</p>
             */
            public Builder pathTypeDesc(String pathTypeDesc) {
                this.pathTypeDesc = pathTypeDesc;
                return this;
            }

            /**
             * <p>The risk level.</p>
             * 
             * <strong>example:</strong>
             * <p>suspicious</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            /**
             * <p>The source asset.</p>
             */
            public Builder srcAsset(SrcAsset srcAsset) {
                this.srcAsset = srcAsset;
                return this;
            }

            public AttackPathEvent build() {
                return new AttackPathEvent(this);
            } 

        } 

    }
}
