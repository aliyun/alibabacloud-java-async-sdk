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
 * {@link OfflineAtomicIndexRequest} extends {@link RequestModel}
 *
 * <p>OfflineAtomicIndexRequest</p>
 */
public class OfflineAtomicIndexRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long atomicIndexId;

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

    private OfflineAtomicIndexRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.atomicIndexId = builder.atomicIndexId;
        this.offlineComment = builder.offlineComment;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OfflineAtomicIndexRequest create() {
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
     * @return atomicIndexId
     */
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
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

    public static final class Builder extends Request.Builder<OfflineAtomicIndexRequest, Builder> {
        private String regionId; 
        private Long atomicIndexId; 
        private String offlineComment; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(OfflineAtomicIndexRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.atomicIndexId = request.atomicIndexId;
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
         * <p>Required. The ID of the native or derived atomic metric. You can obtain the ID from ListAtomicIndex. Do not pass a derived metric ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        public Builder atomicIndexId(Long atomicIndexId) {
            this.putQueryParameter("AtomicIndexId", atomicIndexId);
            this.atomicIndexId = atomicIndexId;
            return this;
        }

        /**
         * <p>Optional. The reason for taking the metric offline or the change description. Maximum 128 characters. If omitted, an empty string is used.</p>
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
         * <p>Required. The positive integer ID of the target project. In basic mode, the operation is performed in the production environment. In standard mode, the operation is performed in the development environment. You do not need to specify Env.</p>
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
        public OfflineAtomicIndexRequest build() {
            return new OfflineAtomicIndexRequest(this);
        } 

    } 

}
