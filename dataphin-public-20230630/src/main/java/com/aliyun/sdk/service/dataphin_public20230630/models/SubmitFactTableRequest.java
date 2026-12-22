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
 * {@link SubmitFactTableRequest} extends {@link RequestModel}
 *
 * <p>SubmitFactTableRequest</p>
 */
public class SubmitFactTableRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long modelId;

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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubmitComment")
    private String submitComment;

    private SubmitFactTableRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.modelId = builder.modelId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
        this.submitComment = builder.submitComment;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitFactTableRequest create() {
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
     * @return modelId
     */
    public Long getModelId() {
        return this.modelId;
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

    /**
     * @return submitComment
     */
    public String getSubmitComment() {
        return this.submitComment;
    }

    public static final class Builder extends Request.Builder<SubmitFactTableRequest, Builder> {
        private String regionId; 
        private Long modelId; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 
        private String submitComment; 

        private Builder() {
            super();
        } 

        private Builder(SubmitFactTableRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.modelId = request.modelId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
            this.submitComment = request.submitComment;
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
         * <p>必填，传事实表的 ModelId，可取自 CreateFactTable 或 ListLogicalTables 的 FACT 行。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        public Builder modelId(Long modelId) {
            this.putQueryParameter("ModelId", modelId);
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>必填，操作所在的租户 ID。项目、业务板块及引用的模型必须属于该租户。后续查询和提交使用同一租户。</p>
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
         * <p>选填，实际操作用户的 ID 字符串。操作后查询异步结果时，须保持操作用户一致。</p>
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
         * <p>必填，传目标项目的正整数 ID。基础模式操作生产环境，标准模式操作开发环境，无需另传 Env。</p>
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

        /**
         * <p>选填，提交原因或变更说明。最多 128 个字符，省略时使用空字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a</p>
         */
        public Builder submitComment(String submitComment) {
            this.putQueryParameter("SubmitComment", submitComment);
            this.submitComment = submitComment;
            return this;
        }

        @Override
        public SubmitFactTableRequest build() {
            return new SubmitFactTableRequest(this);
        } 

    } 

}
