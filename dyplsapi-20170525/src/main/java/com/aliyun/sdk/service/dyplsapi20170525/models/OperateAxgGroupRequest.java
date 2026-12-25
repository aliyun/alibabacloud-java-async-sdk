// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dyplsapi20170525.models;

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
 * {@link OperateAxgGroupRequest} extends {@link RequestModel}
 *
 * <p>OperateAxgGroupRequest</p>
 */
public class OperateAxgGroupRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Numbers")
    @com.aliyun.core.annotation.Validation(required = true)
    private String numbers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperateType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String operateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String poolKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    private OperateAxgGroupRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
        this.numbers = builder.numbers;
        this.operateType = builder.operateType;
        this.ownerId = builder.ownerId;
        this.poolKey = builder.poolKey;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateAxgGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groupId
     */
    public Long getGroupId() {
        return this.groupId;
    }

    /**
     * @return numbers
     */
    public String getNumbers() {
        return this.numbers;
    }

    /**
     * @return operateType
     */
    public String getOperateType() {
        return this.operateType;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return poolKey
     */
    public String getPoolKey() {
        return this.poolKey;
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

    public static final class Builder extends Request.Builder<OperateAxgGroupRequest, Builder> {
        private Long groupId; 
        private String numbers; 
        private String operateType; 
        private Long ownerId; 
        private String poolKey; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 

        private Builder() {
            super();
        } 

        private Builder(OperateAxgGroupRequest request) {
            super(request);
            this.groupId = request.groupId;
            this.numbers = request.numbers;
            this.operateType = request.operateType;
            this.ownerId = request.ownerId;
            this.poolKey = request.poolKey;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
        } 

        /**
         * <p>The ID of the G group in AXG, which is the GID.</p>
         * <p>You can view the GID by using one of the following methods:</p>
         * <ul>
         * <li>To view the GID, log on to the Phone Number Privacy Protection console, go to the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page, filter for <strong>AXG Private Number</strong>, and then click <strong>G Number Group Management</strong> to view the GIDs of all G number groups.</li>
         * <li>If the G number group was created by calling the <a href="https://help.aliyun.com/document_detail/110250.html">CreateAxgGroup</a> operation, the <strong>GroupID</strong> response parameter of the operation is the <strong>GroupID</strong> request parameter here.</li>
         * </ul>
         * <blockquote>
         * <p>A G number group must contain at least one phone number.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>200001234****</p>
         */
        public Builder groupId(Long groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The phone numbers to be operated on.</p>
         * <p>Separate multiple phone numbers with commas (,). You can specify up to 200 phone numbers at a time.</p>
         * <blockquote>
         * <ul>
         * <li>If you set the <strong>OperateType</strong> parameter to <strong>addNumbers</strong>, the phone numbers specified by the <strong>Numbers</strong> parameter are <strong>added</strong> to the G number group.</li>
         * <li>If you set the <strong>OperateType</strong> parameter to <strong>deleteNumbers</strong>, the phone numbers specified by the <strong>Numbers</strong> parameter are <strong>deleted</strong> from the G number group.</li>
         * <li>If you set the <strong>OperateType</strong> parameter to <strong>overwriteNumbers</strong>, the existing phone numbers in the G number group are <strong>fully replaced</strong> with the phone numbers specified by the <strong>Numbers</strong> parameter.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1390000****,1380000****</p>
         */
        public Builder numbers(String numbers) {
            this.putQueryParameter("Numbers", numbers);
            this.numbers = numbers;
            return this;
        }

        /**
         * <p>The type of operation to perform on the G number group. Valid values:</p>
         * <ul>
         * <li><strong>addNumbers</strong>: adds phone numbers.</li>
         * <li><strong>deleteNumbers</strong>: deletes phone numbers.</li>
         * <li><strong>overwriteNumbers</strong>: fully replaces phone numbers. All existing phone numbers in the G number group are deleted and new phone numbers are added.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>You can add up to 200 phone numbers at a time.</li>
         * <li>When you fully replace phone numbers, the G number group can contain a maximum of 200 existing phone numbers.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>addNumbers</p>
         */
        public Builder operateType(String operateType) {
            this.putQueryParameter("OperateType", operateType);
            this.operateType = operateType;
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
         * <p>The key of the number pool.</p>
         * <p>You can obtain the <strong>number pool key</strong> on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number Privacy Protection console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FC10000012345****</p>
         */
        public Builder poolKey(String poolKey) {
            this.putQueryParameter("PoolKey", poolKey);
            this.poolKey = poolKey;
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

        @Override
        public OperateAxgGroupRequest build() {
            return new OperateAxgGroupRequest(this);
        } 

    } 

}
