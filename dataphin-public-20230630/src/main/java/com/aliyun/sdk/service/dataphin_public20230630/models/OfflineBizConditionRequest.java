// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link OfflineBizConditionRequest} extends {@link RequestModel}
 *
 * <p>OfflineBizConditionRequest</p>
 */
public class OfflineBizConditionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizConditionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bizConditionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfflineComment")
    private String offlineComment;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private OfflineBizConditionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizConditionId = builder.bizConditionId;
        this.offlineComment = builder.offlineComment;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OfflineBizConditionRequest create() {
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
     * @return bizConditionId
     */
    public Long getBizConditionId() {
        return this.bizConditionId;
    }

    /**
     * @return offlineComment
     */
    public String getOfflineComment() {
        return this.offlineComment;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<OfflineBizConditionRequest, Builder> {
        private String regionId; 
        private Long bizConditionId; 
        private String offlineComment; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(OfflineBizConditionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizConditionId = request.bizConditionId;
            this.offlineComment = request.offlineComment;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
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
         * <p>Required. The ID of the basic or composite business condition. You can obtain the ID from the creation result or by calling ListBizCondition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223532</p>
         */
        public Builder bizConditionId(Long bizConditionId) {
            this.putQueryParameter("BizConditionId", bizConditionId);
            this.bizConditionId = bizConditionId;
            return this;
        }

        /**
         * <p>Optional. The reason for taking the business condition offline or the change description. The value can be up to 128 characters in length. If this parameter is not specified, an empty string is used.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        public Builder offlineComment(String offlineComment) {
            this.putQueryParameter("OfflineComment", offlineComment);
            this.offlineComment = offlineComment;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operating user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The positive integer ID of the target project. In basic mode, this parameter specifies the production environment. In standard mode, this parameter specifies the development environment. You do not need to specify Env.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public OfflineBizConditionRequest build() {
            return new OfflineBizConditionRequest(this);
        } 

    } 

}
