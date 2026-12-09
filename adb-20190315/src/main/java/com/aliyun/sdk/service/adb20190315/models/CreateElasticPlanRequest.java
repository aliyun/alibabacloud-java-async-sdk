// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20190315.models;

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
 * {@link CreateElasticPlanRequest} extends {@link RequestModel}
 *
 * <p>CreateElasticPlanRequest</p>
 */
public class CreateElasticPlanRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanEnable")
    private Boolean elasticPlanEnable;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanEndDay")
    private String elasticPlanEndDay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanMonthlyRepeat")
    private String elasticPlanMonthlyRepeat;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String elasticPlanName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanNodeNum")
    private Integer elasticPlanNodeNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanStartDay")
    private String elasticPlanStartDay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanTimeEnd")
    @com.aliyun.core.annotation.Validation(required = true)
    private String elasticPlanTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanTimeStart")
    @com.aliyun.core.annotation.Validation(required = true)
    private String elasticPlanTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanType")
    private String elasticPlanType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanWeeklyRepeat")
    private String elasticPlanWeeklyRepeat;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ElasticPlanWorkerSpec")
    private String elasticPlanWorkerSpec;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourcePoolName")
    private String resourcePoolName;

    private CreateElasticPlanRequest(Builder builder) {
        super(builder);
        this.DBClusterId = builder.DBClusterId;
        this.elasticPlanEnable = builder.elasticPlanEnable;
        this.elasticPlanEndDay = builder.elasticPlanEndDay;
        this.elasticPlanMonthlyRepeat = builder.elasticPlanMonthlyRepeat;
        this.elasticPlanName = builder.elasticPlanName;
        this.elasticPlanNodeNum = builder.elasticPlanNodeNum;
        this.elasticPlanStartDay = builder.elasticPlanStartDay;
        this.elasticPlanTimeEnd = builder.elasticPlanTimeEnd;
        this.elasticPlanTimeStart = builder.elasticPlanTimeStart;
        this.elasticPlanType = builder.elasticPlanType;
        this.elasticPlanWeeklyRepeat = builder.elasticPlanWeeklyRepeat;
        this.elasticPlanWorkerSpec = builder.elasticPlanWorkerSpec;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.resourcePoolName = builder.resourcePoolName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateElasticPlanRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return elasticPlanEnable
     */
    public Boolean getElasticPlanEnable() {
        return this.elasticPlanEnable;
    }

    /**
     * @return elasticPlanEndDay
     */
    public String getElasticPlanEndDay() {
        return this.elasticPlanEndDay;
    }

    /**
     * @return elasticPlanMonthlyRepeat
     */
    public String getElasticPlanMonthlyRepeat() {
        return this.elasticPlanMonthlyRepeat;
    }

    /**
     * @return elasticPlanName
     */
    public String getElasticPlanName() {
        return this.elasticPlanName;
    }

    /**
     * @return elasticPlanNodeNum
     */
    public Integer getElasticPlanNodeNum() {
        return this.elasticPlanNodeNum;
    }

    /**
     * @return elasticPlanStartDay
     */
    public String getElasticPlanStartDay() {
        return this.elasticPlanStartDay;
    }

    /**
     * @return elasticPlanTimeEnd
     */
    public String getElasticPlanTimeEnd() {
        return this.elasticPlanTimeEnd;
    }

    /**
     * @return elasticPlanTimeStart
     */
    public String getElasticPlanTimeStart() {
        return this.elasticPlanTimeStart;
    }

    /**
     * @return elasticPlanType
     */
    public String getElasticPlanType() {
        return this.elasticPlanType;
    }

    /**
     * @return elasticPlanWeeklyRepeat
     */
    public String getElasticPlanWeeklyRepeat() {
        return this.elasticPlanWeeklyRepeat;
    }

    /**
     * @return elasticPlanWorkerSpec
     */
    public String getElasticPlanWorkerSpec() {
        return this.elasticPlanWorkerSpec;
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
     * @return resourcePoolName
     */
    public String getResourcePoolName() {
        return this.resourcePoolName;
    }

    public static final class Builder extends Request.Builder<CreateElasticPlanRequest, Builder> {
        private String DBClusterId; 
        private Boolean elasticPlanEnable; 
        private String elasticPlanEndDay; 
        private String elasticPlanMonthlyRepeat; 
        private String elasticPlanName; 
        private Integer elasticPlanNodeNum; 
        private String elasticPlanStartDay; 
        private String elasticPlanTimeEnd; 
        private String elasticPlanTimeStart; 
        private String elasticPlanType; 
        private String elasticPlanWeeklyRepeat; 
        private String elasticPlanWorkerSpec; 
        private String ownerAccount; 
        private Long ownerId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String resourcePoolName; 

        private Builder() {
            super();
        } 

        private Builder(CreateElasticPlanRequest request) {
            super(request);
            this.DBClusterId = request.DBClusterId;
            this.elasticPlanEnable = request.elasticPlanEnable;
            this.elasticPlanEndDay = request.elasticPlanEndDay;
            this.elasticPlanMonthlyRepeat = request.elasticPlanMonthlyRepeat;
            this.elasticPlanName = request.elasticPlanName;
            this.elasticPlanNodeNum = request.elasticPlanNodeNum;
            this.elasticPlanStartDay = request.elasticPlanStartDay;
            this.elasticPlanTimeEnd = request.elasticPlanTimeEnd;
            this.elasticPlanTimeStart = request.elasticPlanTimeStart;
            this.elasticPlanType = request.elasticPlanType;
            this.elasticPlanWeeklyRepeat = request.elasticPlanWeeklyRepeat;
            this.elasticPlanWorkerSpec = request.elasticPlanWorkerSpec;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.resourcePoolName = request.resourcePoolName;
        } 

        /**
         * <p>The ID of the Data Warehouse Edition cluster.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/129857.html">DescribeDBClusters</a> operation to query the IDs of all Data Warehouse Edition clusters in the specified region.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>am-bp1d8lbdj22rx****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>Specifies whether the elastic plan takes effect. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong> (default): The elastic plan takes effect.</p>
         * </li>
         * <li><p><strong>false</strong>: The elastic plan does not take effect.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder elasticPlanEnable(Boolean elasticPlanEnable) {
            this.putQueryParameter("ElasticPlanEnable", elasticPlanEnable);
            this.elasticPlanEnable = elasticPlanEnable;
            return this;
        }

        /**
         * <p>The end date of the elastic plan. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-12-09</p>
         */
        public Builder elasticPlanEndDay(String elasticPlanEndDay) {
            this.putQueryParameter("ElasticPlanEndDay", elasticPlanEndDay);
            this.elasticPlanEndDay = elasticPlanEndDay;
            return this;
        }

        /**
         * <p>The monthly recurrence of the elastic plan. The value represents the day of the month. Separate multiple days with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>1,15,25</p>
         */
        public Builder elasticPlanMonthlyRepeat(String elasticPlanMonthlyRepeat) {
            this.putQueryParameter("ElasticPlanMonthlyRepeat", elasticPlanMonthlyRepeat);
            this.elasticPlanMonthlyRepeat = elasticPlanMonthlyRepeat;
            return this;
        }

        /**
         * <p>The name of the elastic plan. Valid values:</p>
         * <ul>
         * <li>The name must be 2 to 30 characters in length.</li>
         * <li>The name can contain uppercase letters, lowercase letters, digits, and underscores (_).</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder elasticPlanName(String elasticPlanName) {
            this.putQueryParameter("ElasticPlanName", elasticPlanName);
            this.elasticPlanName = elasticPlanName;
            return this;
        }

        /**
         * <p>The number of nodes in the elastic plan.</p>
         * <ul>
         * <li><p>If ElasticPlanType is set to <strong>worker</strong>, you can leave this parameter empty or set it to 0.</p>
         * </li>
         * <li><p>If ElasticPlanType is set to <strong>executorcombineworker</strong> or <strong>executor</strong>, you must set this parameter to a value greater than 0.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder elasticPlanNodeNum(Integer elasticPlanNodeNum) {
            this.putQueryParameter("ElasticPlanNodeNum", elasticPlanNodeNum);
            this.elasticPlanNodeNum = elasticPlanNodeNum;
            return this;
        }

        /**
         * <p>The start date of the elastic plan. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-12-02</p>
         */
        public Builder elasticPlanStartDay(String elasticPlanStartDay) {
            this.putQueryParameter("ElasticPlanStartDay", elasticPlanStartDay);
            this.elasticPlanStartDay = elasticPlanStartDay;
            return this;
        }

        /**
         * <p>The revert time of the elastic plan. Only time frame settings are supported. The interval between the scale-out time and the revert time cannot exceed 24 hours. Format: HH:mm:ss.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10:00:00</p>
         */
        public Builder elasticPlanTimeEnd(String elasticPlanTimeEnd) {
            this.putQueryParameter("ElasticPlanTimeEnd", elasticPlanTimeEnd);
            this.elasticPlanTimeEnd = elasticPlanTimeEnd;
            return this;
        }

        /**
         * <p>The start time of the scale-out for the elastic plan. Only time frame settings are supported. Format: HH:mm:ss.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>08:00:00</p>
         */
        public Builder elasticPlanTimeStart(String elasticPlanTimeStart) {
            this.putQueryParameter("ElasticPlanTimeStart", elasticPlanTimeStart);
            this.elasticPlanTimeStart = elasticPlanTimeStart;
            return this;
        }

        /**
         * <p>The resource type of the elastic plan. Valid values:</p>
         * <ul>
         * <li><strong>worker</strong>: Independent scaling of elastic I/O resources.</li>
         * <li><strong>executor</strong>: Independent scaling of compute resources.</li>
         * <li><strong>executorcombineworker</strong> (default): Joint scaling of compute and elastic I/O resources at the default ratio.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>To use <strong>executorcombineworker</strong>, the cluster Milvus version must be 3.1.3.2 or later.</li>
         * <li>To use <strong>worker</strong> or <strong>executor</strong>, the cluster Milvus version must be 3.1.6.1 or later, and you must submit a ticket to apply for the feature. You can use <strong>worker</strong> or <strong>executor</strong> only after the application is approved.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>worker</p>
         */
        public Builder elasticPlanType(String elasticPlanType) {
            this.putQueryParameter("ElasticPlanType", elasticPlanType);
            this.elasticPlanType = elasticPlanType;
            return this;
        }

        /**
         * <p>The weekly recurrence of the elastic plan. Valid values: 0 to 6, which represent Sunday to Saturday. Separate multiple days with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>1,2,3,4,5</p>
         */
        public Builder elasticPlanWeeklyRepeat(String elasticPlanWeeklyRepeat) {
            this.putQueryParameter("ElasticPlanWeeklyRepeat", elasticPlanWeeklyRepeat);
            this.elasticPlanWeeklyRepeat = elasticPlanWeeklyRepeat;
            return this;
        }

        /**
         * <p>The resource specification supported for scale-out in the elastic plan. Valid values:</p>
         * <ul>
         * <li>8 cores, 64 GB (default)</li>
         * <li>16 cores, 64 GB</li>
         * <li>32 cores, 64 GB</li>
         * <li>64 cores, 128 GB</li>
         * <li>12 cores, 96 GB</li>
         * <li>24 cores, 96 GB</li>
         * <li>52 cores, 86 GB</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>32 Core 64 GB</p>
         */
        public Builder elasticPlanWorkerSpec(String elasticPlanWorkerSpec) {
            this.putQueryParameter("ElasticPlanWorkerSpec", elasticPlanWorkerSpec);
            this.elasticPlanWorkerSpec = elasticPlanWorkerSpec;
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
         * <p>The name of the resource group.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/466685.html">DescribeDBResourceGroup</a> operation to query the name of the resource group.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>realtime</p>
         */
        public Builder resourcePoolName(String resourcePoolName) {
            this.putQueryParameter("ResourcePoolName", resourcePoolName);
            this.resourcePoolName = resourcePoolName;
            return this;
        }

        @Override
        public CreateElasticPlanRequest build() {
            return new CreateElasticPlanRequest(this);
        } 

    } 

}
