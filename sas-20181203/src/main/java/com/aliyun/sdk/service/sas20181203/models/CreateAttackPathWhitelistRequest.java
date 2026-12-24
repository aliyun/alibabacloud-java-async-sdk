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
 * {@link CreateAttackPathWhitelistRequest} extends {@link RequestModel}
 *
 * <p>CreateAttackPathWhitelistRequest</p>
 */
public class CreateAttackPathWhitelistRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttackPathAssetList")
    private java.util.List<AttackPathAssetList> attackPathAssetList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PathName")
    private String pathName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PathType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String pathType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WhitelistName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String whitelistName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WhitelistType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String whitelistType;

    private CreateAttackPathWhitelistRequest(Builder builder) {
        super(builder);
        this.attackPathAssetList = builder.attackPathAssetList;
        this.pathName = builder.pathName;
        this.pathType = builder.pathType;
        this.remark = builder.remark;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.whitelistName = builder.whitelistName;
        this.whitelistType = builder.whitelistType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAttackPathWhitelistRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attackPathAssetList
     */
    public java.util.List<AttackPathAssetList> getAttackPathAssetList() {
        return this.attackPathAssetList;
    }

    /**
     * @return pathName
     */
    public String getPathName() {
        return this.pathName;
    }

    /**
     * @return pathType
     */
    public String getPathType() {
        return this.pathType;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return whitelistName
     */
    public String getWhitelistName() {
        return this.whitelistName;
    }

    /**
     * @return whitelistType
     */
    public String getWhitelistType() {
        return this.whitelistType;
    }

    public static final class Builder extends Request.Builder<CreateAttackPathWhitelistRequest, Builder> {
        private java.util.List<AttackPathAssetList> attackPathAssetList; 
        private String pathName; 
        private String pathType; 
        private String remark; 
        private Long resourceDirectoryAccountId; 
        private String whitelistName; 
        private String whitelistType; 

        private Builder() {
            super();
        } 

        private Builder(CreateAttackPathWhitelistRequest request) {
            super(request);
            this.attackPathAssetList = request.attackPathAssetList;
            this.pathName = request.pathName;
            this.pathType = request.pathType;
            this.remark = request.remark;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.whitelistName = request.whitelistName;
            this.whitelistType = request.whitelistType;
        } 

        /**
         * <p>The list of cloud service assets in the attack path.</p>
         */
        public Builder attackPathAssetList(java.util.List<AttackPathAssetList> attackPathAssetList) {
            this.putQueryParameter("AttackPathAssetList", attackPathAssetList);
            this.attackPathAssetList = attackPathAssetList;
            return this;
        }

        /**
         * <p>The path name.</p>
         * <blockquote>
         * <p>You can call <a href="~~ListAvailableAttackPath~~">ListAvailableAttackPath</a> to query the path name.
         * This parameter is required. If you do not specify this parameter, the API returns a 400 InvalidParam error.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ecs_get_credential_by_create_login_profile</p>
         */
        public Builder pathName(String pathName) {
            this.putQueryParameter("PathName", pathName);
            this.pathName = pathName;
            return this;
        }

        /**
         * <p>The path type.</p>
         * <blockquote>
         * <p>You can call <a href="~~ListAvailableAttackPath~~">ListAvailableAttackPath</a> to query the path type.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>role_escalation</p>
         */
        public Builder pathType(String pathType) {
            this.putQueryParameter("PathType", pathType);
            this.pathType = pathType;
            return this;
        }

        /**
         * <p>The remarks.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The whitelist name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder whitelistName(String whitelistName) {
            this.putQueryParameter("WhitelistName", whitelistName);
            this.whitelistName = whitelistName;
            return this;
        }

        /**
         * <p>The whitelist type. Valid values:</p>
         * <ul>
         * <li><strong>ALL_ASSET</strong>: All assets.</li>
         * <li><strong>PART_ASSET</strong>: Partial assets.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL_ASSET</p>
         */
        public Builder whitelistType(String whitelistType) {
            this.putQueryParameter("WhitelistType", whitelistType);
            this.whitelistType = whitelistType;
            return this;
        }

        @Override
        public CreateAttackPathWhitelistRequest build() {
            return new CreateAttackPathWhitelistRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateAttackPathWhitelistRequest} extends {@link TeaModel}
     *
     * <p>CreateAttackPathWhitelistRequest</p>
     */
    public static class AttackPathAssetList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSubType")
        private Integer assetSubType;

        @com.aliyun.core.annotation.NameInMap("AssetType")
        private Integer assetType;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("NodeType")
        private String nodeType;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Vendor")
        private Integer vendor;

        private AttackPathAssetList(Builder builder) {
            this.assetSubType = builder.assetSubType;
            this.assetType = builder.assetType;
            this.instanceId = builder.instanceId;
            this.nodeType = builder.nodeType;
            this.regionId = builder.regionId;
            this.vendor = builder.vendor;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttackPathAssetList create() {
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
         * @return nodeType
         */
        public String getNodeType() {
            return this.nodeType;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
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
            private String nodeType; 
            private String regionId; 
            private Integer vendor; 

            private Builder() {
            } 

            private Builder(AttackPathAssetList model) {
                this.assetSubType = model.assetSubType;
                this.assetType = model.assetType;
                this.instanceId = model.instanceId;
                this.nodeType = model.nodeType;
                this.regionId = model.regionId;
                this.vendor = model.vendor;
            } 

            /**
             * <p>The subtype of the cloud service asset.</p>
             * <blockquote>
             * <p>You can call <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> to query the subtype of the cloud service asset.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder assetSubType(Integer assetSubType) {
                this.assetSubType = assetSubType;
                return this;
            }

            /**
             * <p>The type of the cloud service asset.</p>
             * <blockquote>
             * <p>You can call <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> to query the type of the cloud service asset.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder assetType(Integer assetType) {
                this.assetType = assetType;
                return this;
            }

            /**
             * <p>Instance ID of the cloud service asset instance.</p>
             * <blockquote>
             * <p>You can call <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> to query instance ID of the cloud service asset instance.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>i-8vb0e8qdaj0yyxjo****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The node type. Valid values:</p>
             * <ul>
             * <li><strong>start</strong>: Start node.</li>
             * <li><strong>end</strong>: End node.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>start</p>
             */
            public Builder nodeType(String nodeType) {
                this.nodeType = nodeType;
                return this;
            }

            /**
             * <p>The region ID of the cloud service asset instance.</p>
             * <blockquote>
             * <p>You can call <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> to query the region ID of the cloud service asset instance.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The vendor of the cloud service asset.</p>
             * <blockquote>
             * <p>You can call <a href="~~ListCloudAssetInstances~~">ListCloudAssetInstances</a> to query the vendor of the cloud service asset.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder vendor(Integer vendor) {
                this.vendor = vendor;
                return this;
            }

            public AttackPathAssetList build() {
                return new AttackPathAssetList(this);
            } 

        } 

    }
}
