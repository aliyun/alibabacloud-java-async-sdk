// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dds20151201.models;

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
 * {@link ModifyNodeSpecRequest} extends {@link RequestModel}
 *
 * <p>ModifyNodeSpecRequest</p>
 */
public class ModifyNodeSpecRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AlignPrimaryZone")
    private Boolean alignPrimaryZone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessInfo")
    private String businessInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CouponNo")
    private String couponNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EffectiveTime")
    private String effectiveTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FromApp")
    private String fromApp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeClass")
    private String nodeClass;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nodeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeStorage")
    private Integer nodeStorage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderType")
    private String orderType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadonlyReplicas")
    @com.aliyun.core.annotation.Validation(maximum = 5)
    private Integer readonlyReplicas;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SwitchTime")
    private String switchTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetHiddenZoneId")
    private String targetHiddenZoneId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetSecondaryZoneId")
    private String targetSecondaryZoneId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetVswitchId")
    private String targetVswitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetZoneId")
    private String targetZoneId;

    private ModifyNodeSpecRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alignPrimaryZone = builder.alignPrimaryZone;
        this.autoPay = builder.autoPay;
        this.businessInfo = builder.businessInfo;
        this.clientToken = builder.clientToken;
        this.couponNo = builder.couponNo;
        this.DBInstanceId = builder.DBInstanceId;
        this.dryRun = builder.dryRun;
        this.effectiveTime = builder.effectiveTime;
        this.fromApp = builder.fromApp;
        this.nodeClass = builder.nodeClass;
        this.nodeId = builder.nodeId;
        this.nodeStorage = builder.nodeStorage;
        this.orderType = builder.orderType;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.readonlyReplicas = builder.readonlyReplicas;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.switchTime = builder.switchTime;
        this.targetHiddenZoneId = builder.targetHiddenZoneId;
        this.targetSecondaryZoneId = builder.targetSecondaryZoneId;
        this.targetVswitchId = builder.targetVswitchId;
        this.targetZoneId = builder.targetZoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyNodeSpecRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return alignPrimaryZone
     */
    public Boolean getAlignPrimaryZone() {
        return this.alignPrimaryZone;
    }

    /**
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    /**
     * @return businessInfo
     */
    public String getBusinessInfo() {
        return this.businessInfo;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return couponNo
     */
    public String getCouponNo() {
        return this.couponNo;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return effectiveTime
     */
    public String getEffectiveTime() {
        return this.effectiveTime;
    }

    /**
     * @return fromApp
     */
    public String getFromApp() {
        return this.fromApp;
    }

    /**
     * @return nodeClass
     */
    public String getNodeClass() {
        return this.nodeClass;
    }

    /**
     * @return nodeId
     */
    public String getNodeId() {
        return this.nodeId;
    }

    /**
     * @return nodeStorage
     */
    public Integer getNodeStorage() {
        return this.nodeStorage;
    }

    /**
     * @return orderType
     */
    public String getOrderType() {
        return this.orderType;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return readonlyReplicas
     */
    public Integer getReadonlyReplicas() {
        return this.readonlyReplicas;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return switchTime
     */
    public String getSwitchTime() {
        return this.switchTime;
    }

    /**
     * @return targetHiddenZoneId
     */
    public String getTargetHiddenZoneId() {
        return this.targetHiddenZoneId;
    }

    /**
     * @return targetSecondaryZoneId
     */
    public String getTargetSecondaryZoneId() {
        return this.targetSecondaryZoneId;
    }

    /**
     * @return targetVswitchId
     */
    public String getTargetVswitchId() {
        return this.targetVswitchId;
    }

    /**
     * @return targetZoneId
     */
    public String getTargetZoneId() {
        return this.targetZoneId;
    }

    public static final class Builder extends Request.Builder<ModifyNodeSpecRequest, Builder> {
        private String regionId; 
        private Boolean alignPrimaryZone; 
        private Boolean autoPay; 
        private String businessInfo; 
        private String clientToken; 
        private String couponNo; 
        private String DBInstanceId; 
        private Boolean dryRun; 
        private String effectiveTime; 
        private String fromApp; 
        private String nodeClass; 
        private String nodeId; 
        private Integer nodeStorage; 
        private String orderType; 
        private String ownerAccount; 
        private Long ownerId; 
        private Integer readonlyReplicas; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String switchTime; 
        private String targetHiddenZoneId; 
        private String targetSecondaryZoneId; 
        private String targetVswitchId; 
        private String targetZoneId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyNodeSpecRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alignPrimaryZone = request.alignPrimaryZone;
            this.autoPay = request.autoPay;
            this.businessInfo = request.businessInfo;
            this.clientToken = request.clientToken;
            this.couponNo = request.couponNo;
            this.DBInstanceId = request.DBInstanceId;
            this.dryRun = request.dryRun;
            this.effectiveTime = request.effectiveTime;
            this.fromApp = request.fromApp;
            this.nodeClass = request.nodeClass;
            this.nodeId = request.nodeId;
            this.nodeStorage = request.nodeStorage;
            this.orderType = request.orderType;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.readonlyReplicas = request.readonlyReplicas;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.switchTime = request.switchTime;
            this.targetHiddenZoneId = request.targetHiddenZoneId;
            this.targetSecondaryZoneId = request.targetSecondaryZoneId;
            this.targetVswitchId = request.targetVswitchId;
            this.targetZoneId = request.targetZoneId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies whether to automatically align the primary node to the primary zone after operations such as configuration changes for multi-zone instances. If you choose not to align the node, one primary/secondary switchover (transient disconnection) is reduced. Default value: true (aligned).</p>
         */
        public Builder alignPrimaryZone(Boolean alignPrimaryZone) {
            this.putQueryParameter("AlignPrimaryZone", alignPrimaryZone);
            this.alignPrimaryZone = alignPrimaryZone;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic payment. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables automatic payment. Make sure that your account has sufficient balance. This is the default value.</li>
         * <li><strong>false</strong>: disables automatic payment. You must manually pay the order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putQueryParameter("AutoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>The additional parameter for business information.</p>
         * 
         * <strong>example:</strong>
         * <p>{“ActivityId&quot;:&quot;000000000&quot;}</p>
         */
        public Builder businessInfo(String businessInfo) {
            this.putQueryParameter("BusinessInfo", businessInfo);
            this.businessInfo = businessInfo;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can use the client to generate the value, but you must make sure that the value is unique among different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>ETnLKlblzczshOTUbOCz****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to use a coupon. Valid values:</p>
         * <ul>
         * <li><strong>default</strong> or <strong>null</strong>: uses a coupon. This is the default value.</li>
         * <li><strong>youhuiquan_promotion_option_id_for_blank</strong>: does not use a coupon.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder couponNo(String couponNo) {
            this.putQueryParameter("CouponNo", couponNo);
            this.couponNo = couponNo;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dds-bp1c0b990184****</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run on the request. Valid values:</p>
         * <ul>
         * <li>true: performs a dry run without calling the operation. The system checks the request parameters, request format, service limits, and inventory. If the request fails the dry run, the corresponding error is returned. If the request passes the dry run, the DryRunOperation error code is returned.</li>
         * <li>false: sends a normal request. If the request passes the check, the operation is directly performed. This is the default value.</li>
         * </ul>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The effective period of the configuration change. Valid values: </p>
         * <ul>
         * <li><strong>Immediately</strong>: The configuration change immediately takes effect. This is the default value.</li>
         * <li><strong>MaintainTime</strong>: The configuration change takes effect within the maintenance window of the instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Immediately</p>
         */
        public Builder effectiveTime(String effectiveTime) {
            this.putQueryParameter("EffectiveTime", effectiveTime);
            this.effectiveTime = effectiveTime;
            return this;
        }

        /**
         * <p>The source of the request. Valid values:</p>
         * <ul>
         * <li><strong>OpenApi</strong>: The request is sent from OpenAPI Explorer.</li>
         * <li><strong>mongo_buy</strong>: The request is sent from the console.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OpenApi</p>
         */
        public Builder fromApp(String fromApp) {
            this.putQueryParameter("FromApp", fromApp);
            this.fromApp = fromApp;
            return this;
        }

        /**
         * <p>The specifications of the shard or mongos node. For more information, see <a href="https://help.aliyun.com/document_detail/57141.html">Instance types</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>dds.mongos.standard</p>
         */
        public Builder nodeClass(String nodeClass) {
            this.putQueryParameter("NodeClass", nodeClass);
            this.nodeClass = nodeClass;
            return this;
        }

        /**
         * <p>The ID of the shard or mongos node in the sharded cluster instance. You can call the <a href="https://help.aliyun.com/document_detail/62010.html">DescribeDBInstanceAttribute</a> operation to query the node ID.</p>
         * <blockquote>
         * <p>If you specify a shard node ID, you must also specify the <strong>NodeStorage</strong> parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>s-bp143e1b1637****</p>
         */
        public Builder nodeId(String nodeId) {
            this.putQueryParameter("NodeId", nodeId);
            this.nodeId = nodeId;
            return this;
        }

        /**
         * <p>The storage capacity of the shard node. The step size is 10 GB. Unit: GB.</p>
         * <ul>
         * <li>For local SSDs, valid values are <strong>10</strong> to <strong>2000</strong>.</li>
         * <li>For PL1 ESSDs, valid values are <strong>20</strong> to <strong>16000</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder nodeStorage(Integer nodeStorage) {
            this.putQueryParameter("NodeStorage", nodeStorage);
            this.nodeStorage = nodeStorage;
            return this;
        }

        /**
         * <p>The order type. Valid values:</p>
         * <ul>
         * <li><strong>UPGRADE</strong>: upgrade.</li>
         * <li><strong>DOWNGRADE</strong>: downgrade.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>UPGRADE</p>
         */
        public Builder orderType(String orderType) {
            this.putQueryParameter("OrderType", orderType);
            this.orderType = orderType;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The number of read-only nodes in the shard node.</p>
         * <p>Valid values: <strong>0</strong> to <strong>5</strong>. The value must be an integer.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder readonlyReplicas(Integer readonlyReplicas) {
            this.putQueryParameter("ReadonlyReplicas", readonlyReplicas);
            this.readonlyReplicas = readonlyReplicas;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The time when the configuration change is executed. Specify the time in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time must be in UTC.</p>
         * <blockquote>
         * <p><strong>[Deprecated]</strong> This parameter is deprecated. Use the EffectiveTime parameter instead.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-01-05T03:18:53Z</p>
         */
        public Builder switchTime(String switchTime) {
            this.putQueryParameter("SwitchTime", switchTime);
            this.switchTime = switchTime;
            return this;
        }

        /**
         * <p>The destination hidden zone for zone migration.</p>
         * <blockquote>
         * <p>Notice: This parameter is supported only for cloud disk instances.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-j</p>
         */
        public Builder targetHiddenZoneId(String targetHiddenZoneId) {
            this.putQueryParameter("TargetHiddenZoneId", targetHiddenZoneId);
            this.targetHiddenZoneId = targetHiddenZoneId;
            return this;
        }

        /**
         * <p>The destination secondary zone for zone migration.</p>
         * <blockquote>
         * <p>Notice: This parameter is supported only for cloud disk instances.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-e</p>
         */
        public Builder targetSecondaryZoneId(String targetSecondaryZoneId) {
            this.putQueryParameter("TargetSecondaryZoneId", targetSecondaryZoneId);
            this.targetSecondaryZoneId = targetSecondaryZoneId;
            return this;
        }

        /**
         * <p>The destination vSwitch ID for zone migration.</p>
         * <blockquote>
         * <p>Notice: This parameter is supported only for cloud disk instances.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>vsw-xxxxxxxx</p>
         */
        public Builder targetVswitchId(String targetVswitchId) {
            this.putQueryParameter("TargetVswitchId", targetVswitchId);
            this.targetVswitchId = targetVswitchId;
            return this;
        }

        /**
         * <p>The destination primary zone for zone migration.</p>
         * <blockquote>
         * <p>Notice: This parameter is supported only for cloud disk instances.</notice></p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        public Builder targetZoneId(String targetZoneId) {
            this.putQueryParameter("TargetZoneId", targetZoneId);
            this.targetZoneId = targetZoneId;
            return this;
        }

        @Override
        public ModifyNodeSpecRequest build() {
            return new ModifyNodeSpecRequest(this);
        } 

    } 

}
