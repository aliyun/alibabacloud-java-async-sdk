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
 * {@link DeleteBizConditionRequest} extends {@link RequestModel}
 *
 * <p>DeleteBizConditionRequest</p>
 */
public class DeleteBizConditionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizConditionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bizConditionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeleteComment")
    private String deleteComment;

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

    private DeleteBizConditionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizConditionId = builder.bizConditionId;
        this.deleteComment = builder.deleteComment;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteBizConditionRequest create() {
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
     * @return deleteComment
     */
    public String getDeleteComment() {
        return this.deleteComment;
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

    public static final class Builder extends Request.Builder<DeleteBizConditionRequest, Builder> {
        private String regionId; 
        private Long bizConditionId; 
        private String deleteComment; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteBizConditionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizConditionId = request.bizConditionId;
            this.deleteComment = request.deleteComment;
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
         * <p>Required. The ID of the basic or composite business filter. You can obtain the ID from the creation result or ListBizCondition.</p>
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
         * <p>Optional. The reason for deletion or change description. The maximum length is 128 characters. An empty string is used if omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        public Builder deleteComment(String deleteComment) {
            this.putQueryParameter("DeleteComment", deleteComment);
            this.deleteComment = deleteComment;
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
         * <p>Required. The positive integer ID of the target project. In basic mode, this operates on the production environment. In standard mode, this operates on the development environment. You do not need to specify Env.</p>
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
        public DeleteBizConditionRequest build() {
            return new DeleteBizConditionRequest(this);
        } 

    } 

}
