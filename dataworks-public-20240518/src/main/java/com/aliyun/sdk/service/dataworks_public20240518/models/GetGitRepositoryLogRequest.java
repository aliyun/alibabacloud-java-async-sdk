// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link GetGitRepositoryLogRequest} extends {@link RequestModel}
 *
 * <p>GetGitRepositoryLogRequest</p>
 */
public class GetGitRepositoryLogRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GitRepositoryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gitRepositoryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Length")
    @com.aliyun.core.annotation.Validation(maximum = 262144, minimum = 1)
    private Integer length;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Offset")
    @com.aliyun.core.annotation.Validation()
    private Long offset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private GetGitRepositoryLogRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.gitRepositoryId = builder.gitRepositoryId;
        this.length = builder.length;
        this.offset = builder.offset;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGitRepositoryLogRequest create() {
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
     * @return gitRepositoryId
     */
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    /**
     * @return length
     */
    public Integer getLength() {
        return this.length;
    }

    /**
     * @return offset
     */
    public Long getOffset() {
        return this.offset;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<GetGitRepositoryLogRequest, Builder> {
        private String regionId; 
        private String gitRepositoryId; 
        private Integer length; 
        private Long offset; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(GetGitRepositoryLogRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.gitRepositoryId = request.gitRepositoryId;
            this.length = request.length;
            this.offset = request.offset;
            this.projectId = request.projectId;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The Git repository configuration ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder gitRepositoryId(String gitRepositoryId) {
            this.putQueryParameter("GitRepositoryId", gitRepositoryId);
            this.gitRepositoryId = gitRepositoryId;
            return this;
        }

        /**
         * <p>The number of bytes to read, up to 256 KB.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder length(Integer length) {
            this.putQueryParameter("Length", length);
            this.length = length;
            return this;
        }

        /**
         * <p>The starting byte offset.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder offset(Long offset) {
            this.putQueryParameter("Offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p>The workspace ID, used for execution context and permission validation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public GetGitRepositoryLogRequest build() {
            return new GetGitRepositoryLogRequest(this);
        } 

    } 

}
